package me.frep.vulcan.spigot.event;
import me.frep.vulcan.spigot.Vulcan;
import me.frep.vulcan.spigot.event.EventEntitySwitchTable;

import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.data.processor.RotationProcessor;
import me.frep.vulcan.spigot.data.manager.PlayerDataManager;
import me.frep.vulcan.spigot.tick.TickManager;
import me.frep.vulcan.spigot.util.MathUtil;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.data.Waterlogged;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Boat;
import org.bukkit.entity.Egg;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Player;
import org.bukkit.entity.Snowball;
import org.bukkit.entity.ThrownExpBottle;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockDamageEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntitySpawnEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.event.entity.EntityDamageEvent.DamageCause;
import org.bukkit.event.player.PlayerBedEnterEvent;
import org.bukkit.event.player.PlayerBedLeaveEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerFishEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.event.player.PlayerKickEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerPickupItemEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;
import org.bukkit.util.NumberConversions;
import me.frep.vulcan.spigot.data.processor.ActionProcessor;
import me.frep.vulcan.spigot.data.processor.ClickProcessor;
import me.frep.vulcan.spigot.data.processor.PositionProcessor;
import me.frep.vulcan.spigot.util.BlockUtil;
import me.frep.vulcan.spigot.util.ColorUtil;
import me.frep.vulcan.spigot.util.PlayerUtil;
import me.frep.vulcan.spigot.util.ServerUtil;

public class EventProcessor implements Listener {
   public final UUID Vulcan_x = UUID.fromString("662a6b8d-da3e-4c1c-8813-96ea6097278d");
   private static String Vulcan__ = "OL65Fc";
   private static final long a = 18229882039894L;

   @EventHandler(priority = EventPriority.MONITOR)
   public void onSpawn(EntitySpawnEvent entitySpawnEvent) { if (!(entitySpawnEvent.getEntity() instanceof Firework)) { return; }

      Firework firework = (Firework)entitySpawnEvent.getEntity();
      if (!(firework.getShooter() instanceof Player)) { return; }

      Player player2 = (Player)firework.getShooter();

      PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player2));
      if (playerData == null) {
         return;
      }

      playerData.getPositionProcessor().setSinceFireworkTicks((Integer)0);
   }

   @EventHandler(priority = EventPriority.MONITOR)
   public void onPlace(BlockPlaceEvent blockPlaceEvent) {
      long var4 = 0x7FF056BFE749L;
      long var6 = 0x41BDD23273D9L;
      long var8 = 0x56D0B86FA2B1L;
      long var10 = 0x7707155DA97DL;
      long var12 = 0x6EACCF7274B0L;

      Player player2 = blockPlaceEvent.getPlayer();

      PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player2));
      if (playerData == null) { return; }

      playerData.getActionProcessor().handleCancelledBlockPlace((Long)var4);

      if (BlockUtil.isSlime(blockPlaceEvent.getBlock())) {
         playerData.getActionProcessor().handleSlimePlace();
      }

      if (blockPlaceEvent.isCancelled()) {
         playerData.getActionProcessor().handleCancelledPlace();
      }

      if (BlockUtil.isIce(blockPlaceEvent.getBlock().getType(), (Long)var8)) {
         playerData.getActionProcessor().handleIcePlace();
      }

      if (BlockUtil.isClimbable(blockPlaceEvent.getBlock().getType(), (Long)var6)) {
         playerData.getActionProcessor().handleClimbablePlace();
      }

      if (BlockUtil.isCobweb((org.bukkit.Material)(blockPlaceEvent.getBlock().getType()), (long)((Long)var12))) {
         playerData.getActionProcessor().handleWebPlace();
      }

      if (playerData.getPositionProcessor().isFrozen()) {
         if (player2.getVehicle() != null) {
            player2.leaveVehicle();
         }

         blockPlaceEvent.setCancelled(true);
      }

      if (BlockUtil.isScaffolding(blockPlaceEvent.getBlock().getType())) {
         playerData.getActionProcessor().handleScaffoldingPlace(blockPlaceEvent);
      }

      if (blockPlaceEvent.getBlock().getType().toString().contains("SOUL")) {
         playerData.getActionProcessor().method_aa1ca376e087((Integer)0);
      }

      playerData.getActionProcessor().handleBukkitPlace();

      boolean bridging = PlayerUtil.isBridging(blockPlaceEvent, (Long)var10);

      playerData.getActionProcessor().setBridging((Boolean)bridging);

      playerData.getChecks().forEach(((java.util.function.Consumer<me.frep.vulcan.spigot.check.AbstractCheck>) (var1x -> {
            long var4x = 0x391A1251A6F1L;

            var1x.handleBukkitEvent((Long)var4x, (Event)blockPlaceEvent);
      })));
   }

   @EventHandler(priority = EventPriority.LOWEST)
   public void onBreak(BlockBreakEvent blockBreakEvent) {
      long var4 = 0x65DA0E0F328FL;

      Player player2 = blockBreakEvent.getPlayer();

      PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player2));
      if (playerData == null) { return; }

      ActionProcessor actionProcessor = playerData.getActionProcessor();
      double var26 = blockBreakEvent.getBlock().getX();
      double var10002 = blockBreakEvent.getBlock().getY();

      final java.lang.Double var10006Arg3 = (double)blockBreakEvent.getBlock().getZ();
      java.lang.Long var10006Arg2 = var4;
      java.lang.Double var10006Arg1 = var10002;
      java.lang.Double var10006Arg0 = var26;

      actionProcessor.handleBlockBreak(var10006Arg0, var10006Arg1, var10006Arg2, var10006Arg3);
      if (blockBreakEvent.isCancelled()) {
         playerData.getActionProcessor().handleCancelledBreak();
      }

      if (playerData.getPositionProcessor().isFrozen()) {
         blockBreakEvent.setCancelled(true);
      }

      if (blockBreakEvent.getBlock().getType().toString().equals("NETHERRACK")) {
         playerData.getActionProcessor().setSinceNetherrackBreakTicks((Integer)0);
      }

      playerData.getChecks().forEach(((java.util.function.Consumer<me.frep.vulcan.spigot.check.AbstractCheck>) (var1x -> {
            long var4x = 0x391A1251A6F1L;

            var1x.handleBukkitEvent((Long)var4x, (Event)blockBreakEvent);
      })));

      playerData.getActionProcessor().method_12edca2bcf15((Boolean)false);
   }

   @EventHandler(priority = EventPriority.MONITOR)
   public void onItemPickup(PlayerPickupItemEvent playerPickupItemEvent) {
      Player player2 = playerPickupItemEvent.getPlayer();

      PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player2));
      if (playerData != null) {
         playerData.getActionProcessor().handleItemPickup();
      }
   }

   @EventHandler(priority = EventPriority.MONITOR)
   public void onConsume(PlayerItemConsumeEvent playerItemConsumeEvent) {
      Player player2 = playerItemConsumeEvent.getPlayer();

      PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player2));
      if ((playerData != null)
         && playerItemConsumeEvent.getItem().toString().contains("CHORUS")) {
         playerData.getActionProcessor().handleChorusEat();
      }
   }

   @EventHandler(priority = EventPriority.MONITOR)
   public void onBedEnter(PlayerBedEnterEvent playerBedEnterEvent) {
      Player player2 = playerBedEnterEvent.getPlayer();

      PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player2));
      if (playerData != null) {
         playerData.getActionProcessor().handleBedEnter();
      }
   }

   @EventHandler(priority = EventPriority.MONITOR)
   public void onBedLeave(PlayerBedLeaveEvent playerBedLeaveEvent) {
      Player player2 = playerBedLeaveEvent.getPlayer();

      PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player2));
      if (playerData != null) {
         playerData.getActionProcessor().handleBedLeave();
      }
   }

   @EventHandler(priority = EventPriority.MONITOR)
   public void onInteract(PlayerInteractEvent playerInteractEvent) {
      Player player2 = playerInteractEvent.getPlayer();

      PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player2));
      if (playerData == null) { return; }

      if (playerInteractEvent.getAction() == Action.LEFT_CLICK_BLOCK) {
         playerData.getChecks().forEach(((java.util.function.Consumer<me.frep.vulcan.spigot.check.AbstractCheck>) (var1x -> {
               long var4 = 0x391A1251A6F1L;

               var1x.handleBukkitEvent((Long)var4, (Event)playerInteractEvent);
         })));
      }

      if (((playerInteractEvent.getAction() == Action.RIGHT_CLICK_AIR || playerInteractEvent.getAction() == Action.RIGHT_CLICK_BLOCK) && playerInteractEvent.getItem() != null)
         && BlockUtil.isGlassBottle(playerInteractEvent.getItem().getType())) {
         playerData.getActionProcessor().setSinceGlassBottleFillTicks((Integer)0);
      }

      if ((playerInteractEvent.getClickedBlock() != null && playerInteractEvent.getAction() == Action.RIGHT_CLICK_BLOCK)
         && BlockUtil.isNoteBlock((org.bukkit.Material)(playerInteractEvent.getClickedBlock().getType()))) {
         playerData.getClickProcessor().method_4ed6ced0fe11((Long)System.currentTimeMillis());
      }

      if ((playerInteractEvent.getAction() != Action.LEFT_CLICK_BLOCK && playerInteractEvent.getAction() != Action.RIGHT_CLICK_BLOCK)) { return; }

      if (playerInteractEvent.getAction() == Action.RIGHT_CLICK_BLOCK && playerInteractEvent.getItem() != null && playerInteractEvent.getItem().getType().toString().contains("BUCKET")) {
         playerData.getActionProcessor().setSinceStupidBucketEmptyTicks((Integer)0);
      }

      if (playerInteractEvent.getAction() == Action.RIGHT_CLICK_BLOCK
         && playerInteractEvent.getItem() != null
         && playerInteractEvent.getItem().getType().toString().contains("_BUCKET")
         && playerInteractEvent.getClickedBlock() != null
         && !BlockUtil.isAir(playerInteractEvent.getClickedBlock().getType())) {
         double var7 = playerInteractEvent.getClickedBlock().getX();
         double var9 = playerInteractEvent.getClickedBlock().getY();
         double var11 = playerInteractEvent.getClickedBlock().getZ();
         double var13 = player2.getLocation().getX();
         double var15 = player2.getLocation().getY();
         double var17 = player2.getLocation().getZ();
         double var39 = Math.abs(var7 - var13);
         double var42 = Math.abs(var9 - var15);

         final java.lang.Double var10004Arg2 = Math.abs(var11 - var17);
         java.lang.Double var10004Arg1 = var42;
         java.lang.Double var10004Arg0 = var39;

         if (MathUtil.magnitude(var10004Arg0, var10004Arg1, var10004Arg2) < 2.25) {
            playerData.getActionProcessor().setSinceBucketEmptyTicks((Integer)0);
         }
      }

      playerData.getActionProcessor().handleBukkitDig();
   }

   @EventHandler(priority = EventPriority.MONITOR)
   public void onDeath(PlayerDeathEvent playerDeathEvent) {
      Player entity2 = playerDeathEvent.getEntity();

      PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(entity2));
      if (playerData != null) {
         playerData.getActionProcessor().handleDeath();
      }
   }

   @EventHandler(priority = EventPriority.MONITOR)
   public void onDamage(EntityDamageEvent entityDamageEvent) {
      long var4 = 0x681AAFB49556L;
      if ((!(entityDamageEvent.getEntity() instanceof Player) || entityDamageEvent.isCancelled())) { return; }

      Player player2 = (Player)entityDamageEvent.getEntity();

      PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player2));
      if (playerData == null) { return; }

      if (playerData.getPositionProcessor().isFrozen()) {
         entityDamageEvent.setCancelled(true);
      }

      playerData.getActionProcessor().handleDamage(entityDamageEvent.getCause(), (Long)var4);
   }

   @EventHandler(priority = EventPriority.MONITOR)
   public void onInteract(PlayerInteractEntityEvent playerInteractEntityEvent) {
      Player player2 = playerInteractEntityEvent.getPlayer();

      PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player2));
      if (playerData != null) {
         switch (EventEntitySwitchTable.Vulcan_A[playerInteractEntityEvent.getRightClicked().getType().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            Object[] objectArray = new Object[0];
            ClickProcessor clickProcessor = playerData.getClickProcessor();
            final java.lang.Long currentTimeMillis2 = System.currentTimeMillis();
            clickProcessor.setLastInteractEntity(currentTimeMillis2);
            break;
            case 5:
            Object[] objectArray2 = new Object[0];
            ClickProcessor clickProcessor2 = playerData.getClickProcessor();
            final java.lang.Long currentTimeMillis3 = System.currentTimeMillis();
            clickProcessor2.method_06ebb690ab46(currentTimeMillis3);
         }
      }
   }

   @EventHandler(priority = EventPriority.MONITOR)
   public void onLaunch(ProjectileLaunchEvent projectileLaunchEvent) {
      if (projectileLaunchEvent.getEntity() instanceof Arrow) {
         Arrow arrow = (Arrow)projectileLaunchEvent.getEntity();
         if (arrow.getShooter() != null && arrow.getShooter() instanceof Player) {
            Player player2 = (Player)arrow.getShooter();

            PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player2));
            if (playerData == null || playerData.getPlayer() == null) {
               return;
            }

            playerData.getChecks().forEach(((java.util.function.Consumer<me.frep.vulcan.spigot.check.AbstractCheck>) (var1x -> {
                  long var4 = 0x391A1251A6F1L;

                  var1x.handleBukkitEvent((Long)var4, (Event)projectileLaunchEvent);
            })));
         }
      } else if (projectileLaunchEvent.getEntity() instanceof Snowball) {
         Snowball snowball = (Snowball)projectileLaunchEvent.getEntity();
         if (snowball.getShooter() != null && snowball.getShooter() instanceof Player) {
            Player player3 = (Player)snowball.getShooter();

            PlayerData playerData2 = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player3));
            if (playerData2 == null) {
               return;
            }

            playerData2.getActionProcessor().handleProjectileThrow();
         }
      } else if (projectileLaunchEvent.getEntity() instanceof Egg) {
         Egg egg = (Egg)projectileLaunchEvent.getEntity();
         if (egg.getShooter() != null && egg.getShooter() instanceof Player) {
            Player player4 = (Player)egg.getShooter();

            PlayerData playerData3 = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player4));
            if (playerData3 == null) {
               return;
            }

            playerData3.getActionProcessor().handleProjectileThrow();
         }
      } else if (projectileLaunchEvent.getEntity() instanceof ThrownExpBottle) {
         ThrownExpBottle thrownExpBottle = (ThrownExpBottle)projectileLaunchEvent.getEntity();
         if (thrownExpBottle.getShooter() != null && thrownExpBottle.getShooter() instanceof Player) {
            Player player5 = (Player)thrownExpBottle.getShooter();

            PlayerData playerData4 = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player5));
            if (playerData4 == null) {
               return;
            }

            playerData4.getActionProcessor().handleProjectileThrow();
         }
      }
   }

   @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
   public void onTeleport(PlayerTeleportEvent playerTeleportEvent) {
      long var4 = 0x20B0F04CB760L;

      Player player2 = playerTeleportEvent.getPlayer();

      PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player2));
      if ((playerData == null || playerTeleportEvent.getTo() == null)) { return; }

      if (playerTeleportEvent.getCause() == TeleportCause.ENDER_PEARL) {
         playerData.getActionProcessor().handleEnderPearl();

         if (playerData.getPositionProcessor().isFrozen()) {
            playerTeleportEvent.setCancelled(true);
         }
      }

      if (playerTeleportEvent.getCause() != TeleportCause.UNKNOWN && playerTeleportEvent.getCause() != TeleportCause.ENDER_PEARL) {
         playerData.getActionProcessor().handleTeleport();
      }

      if (!(ServerUtil.isHigherThan1_13())) { return; }

      int var9 = NumberConversions.floor(playerTeleportEvent.getTo().getX());
      int var10 = NumberConversions.floor(playerTeleportEvent.getTo().getY());
      int var11 = NumberConversions.floor(playerTeleportEvent.getTo().getZ());
      if ((playerTeleportEvent.getTo().getWorld() == null || !(playerTeleportEvent.getTo().getWorld().isChunkLoaded(var9 >> 4, var11 >> 4)))) { return; }

      World world = playerTeleportEvent.getTo().getWorld();

      final java.lang.Long var10007Arg5 = var4;
      java.lang.Integer var10007Arg4 = 1;
      java.lang.Integer var10007Arg3 = var11;
      java.lang.Integer var10007Arg2 = var10;
      java.lang.Integer var10007Arg1 = var9;

      List<Material> nearbyBlocks = BlockUtil.getNearbyBlocks(
         world, var10007Arg1, var10007Arg2, var10007Arg3, var10007Arg4, var10007Arg5
      );

      playerData.getPositionProcessor().setNearbyBlocksModern(nearbyBlocks);

      playerData.getPositionProcessor().setServerAirTicks((Integer)0);
   }

   @EventHandler(priority = EventPriority.MONITOR)
   public void onWorldChange(PlayerChangedWorldEvent playerChangedWorldEvent) {
      Player player2 = playerChangedWorldEvent.getPlayer();

      PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player2));
      if (playerData != null) {
         playerData.getActionProcessor().handleWorldChange();
      }
   }

   @EventHandler(priority = EventPriority.MONITOR)
   public void onFish(PlayerFishEvent playerFishEvent) {
      if (playerFishEvent.getCaught() instanceof Player) {
         Player player2 = (Player)playerFishEvent.getCaught();

         PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player2));
         if (playerData == null) {
            return;
         }

         playerData.getPositionProcessor().handleFishingRod();
      } else if (playerFishEvent.getCaught() instanceof Boat) {
         Boat boat = (Boat)playerFishEvent.getCaught();
         Map<Integer, Integer> fishingRodPulledBoats = Vulcan.INSTANCE.getFishingRodPulledBoats();
         Integer entityId = boat.getEntityId();
         TickManager tickManager = Vulcan.INSTANCE.getTickManager();

         fishingRodPulledBoats.put(entityId, tickManager.getTicks());
      }

      Player player3 = playerFishEvent.getPlayer();

      PlayerData playerData2 = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player3));
      if (playerData2 != null) {
         playerData2.getActionProcessor().handleFishEvent();
      }
   }

   @EventHandler
   public void method_435cfeee8a38(BlockDamageEvent blockDamageEvent) {
      Player player2 = blockDamageEvent.getPlayer();

      PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player2));
      if ((playerData != null)
         && blockDamageEvent.getInstaBreak()) {
         playerData.getActionProcessor().method_12edca2bcf15((Boolean)true);
      }
   }

   @EventHandler(priority = EventPriority.MONITOR)
   public void onEntityDamageByEntity(EntityDamageByEntityEvent entityDamageByEntityEvent) {
      long var4 = 0x353103F0A6DEL;
      if (entityDamageByEntityEvent.getEntity() instanceof Player) {
         Player player2 = (Player)entityDamageByEntityEvent.getEntity();
         if (player2.hasMetadata("NPC") || player2.hasMetadata("npc")) {
            return;
         }

         PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player2));
         if (playerData == null) {
            return;
         }

         EntityType type = entityDamageByEntityEvent.getDamager().getType();

         playerData.getActionProcessor().handleBukkitAttackDamage((Long)var4, type);
      }

      if (((!(entityDamageByEntityEvent.getEntity() instanceof Player) || !(entityDamageByEntityEvent.getDamager() instanceof Player)) || entityDamageByEntityEvent.isCancelled())) { return; }

      Player player3 = (Player)entityDamageByEntityEvent.getDamager();
      Player player4 = (Player)entityDamageByEntityEvent.getEntity();
      PlayerDataManager playerDataManager2 = Vulcan.INSTANCE.getPlayerDataManager();

      PlayerData playerData2 = playerDataManager2.getPlayerData((org.bukkit.entity.Player)(player3));
      playerDataManager2 = Vulcan.INSTANCE.getPlayerDataManager();

      PlayerData playerData3 = playerDataManager2.getPlayerData((org.bukkit.entity.Player)(player4));
      if ((playerData2 == null || playerData3 == null)) { return; }

      if ((playerData3.getPositionProcessor().isFrozen() || playerData2.getPositionProcessor().isFrozen())) {
         entityDamageByEntityEvent.setCancelled(true);
      }

      if (entityDamageByEntityEvent.getCause() != DamageCause.ENTITY_ATTACK) { return; }

      playerData2.getCombatProcessor().handleBukkitAttack();

      playerData3.getCombatProcessor().handleBukkitAttackDamage();
   }

   @EventHandler(priority = EventPriority.MONITOR)
   public void onMove(PlayerMoveEvent playerMoveEvent) {
      long var4 = 0x20B0F04CB760L;
      long var6 = 0x6E963DF81BECL;
      long var10001 = 0xB240449D5C6L;
      int var8 = (int)((0xB240449D5C6L) >>> 32);
      int var9 = (int)(var10001 << 32 >>> 48);
      int var10 = (int)(var10001 << 48 >>> 48);
      if (((playerMoveEvent.getFrom().getX() == playerMoveEvent.getTo().getX() && playerMoveEvent.getFrom().getY() == playerMoveEvent.getTo().getY()) && playerMoveEvent.getFrom().getZ() == playerMoveEvent.getTo().getZ())) { return; }

      Player player2 = playerMoveEvent.getPlayer();

      PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player2));
      if (playerData == null) { return; }

      if (playerMoveEvent.isCancelled()) {
         playerData.getActionProcessor().setSinceCancelledMoveTicks((Integer)0);
      }

      PositionProcessor positionProcessor = playerData.getPositionProcessor();

      ActionProcessor actionProcessor2 = playerData.getActionProcessor();

      if (ServerUtil.isHigherThan1_9() && player2.isGliding()) {
         positionProcessor.setSinceGlidingTicks((Integer)0);
      }

      if (positionProcessor.isFrozen()) {
         short var10002 = (short)var9;

         final java.lang.String frozen = Config.FROZEN;
         final java.lang.Integer var10006Arg3_ = Integer.valueOf((short)var10);
         java.lang.Integer var10006Arg1_ = Integer.valueOf(var10002);
         java.lang.Integer var10006Arg0_ = var8;

         player2.sendMessage(ColorUtil.translate(var10006Arg0_, var10006Arg1_, frozen, var10006Arg3_));
         World world = player2.getWorld();

         double setbackX = playerData.getPositionProcessor().getSetbackX();

         double setbackY = playerData.getPositionProcessor().getSetbackY();

         double setbackZ = playerData.getPositionProcessor().getSetbackZ();

         float yaw = playerData.getRotationProcessor().getYaw();

         RotationProcessor rotationProcessor = playerData.getRotationProcessor();

         playerMoveEvent.setTo(new Location(world, setbackX, setbackY, setbackZ, yaw, rotationProcessor.getPitch()));
      }

      if (ServerUtil.isHigherThan1_9()
         && playerData.getUser().getClientVersion().isOlderThanOrEquals(ClientVersion.V_1_9)
         && actionProcessor2.method_ccbb08cd3b3d()) {
         actionProcessor2.method_bada8d4d4918((Boolean)false);
         player2.setGliding(true);
      }

      if (ServerUtil.isHigherThan1_13()) {
         if (playerData.getUser().getClientVersion().isNewerThanOrEquals(ClientVersion.V_1_13)
            && playerData.getActionProcessor().isUpdateSwim()) {
            playerData.getActionProcessor().setUpdateSwim((Boolean)false);
            player2.setSwimming(true);
         }

         int var16 = NumberConversions.floor(playerMoveEvent.getTo().getX());
         int var17 = NumberConversions.floor(playerMoveEvent.getTo().getY());
         int var18 = NumberConversions.floor(playerMoveEvent.getTo().getZ());
         World world2 = playerMoveEvent.getTo().getWorld();

         final java.lang.Long var105Arg5 = var4;
         java.lang.Integer var105Arg4 = 1;
         java.lang.Integer var105Arg3 = var18;
         java.lang.Integer var105Arg2 = var17;
         java.lang.Integer var105Arg1 = var16;

         List<Material> nearbyBlocks2 = BlockUtil.getNearbyBlocks(
            world2, var105Arg1, var105Arg2, var105Arg3, var105Arg4, var105Arg5
         );

         playerData.getPositionProcessor().setNearbyBlocksModern(nearbyBlocks2);
         World world3 = playerMoveEvent.getTo().getWorld();

         final java.lang.Integer var103Arg4 = var18;
         java.lang.Long var103Arg3 = var6;
         java.lang.Integer var103Arg2 = var17;
         java.lang.Integer var103Arg1 = var16;

         List nearbyBlocksBelow = BlockUtil.getNearbyBlocksBelow(world3, var103Arg1, var103Arg2, var103Arg3, var103Arg4);

         playerData.getPositionProcessor().setBlocksUnderModern(nearbyBlocksBelow);
         Block block2 = playerMoveEvent.getTo().getBlock();
         Block block3 = playerMoveEvent.getTo().clone().subtract(0.0, 1.0, 0.0).getBlock();
         Block block4 = playerMoveEvent.getTo().clone().subtract(0.0, 2.0, 0.0).getBlock();
         Block block5 = playerMoveEvent.getTo().clone().subtract(0.0, 3.0, 0.0).getBlock();
         Block block6 = playerMoveEvent.getTo().clone().add(0.0, 1.0, 0.0).getBlock();
         Block block7 = playerMoveEvent.getTo().clone().add(0.0, 2.0, 0.0).getBlock();
         if ((block3.getBlockData() instanceof Waterlogged)
            && ((Waterlogged)block3.getBlockData()).isWaterlogged()) {
            playerData.getPositionProcessor().handleWaterlogged();
         }

         if ((block2.getBlockData() instanceof Waterlogged)
            && ((Waterlogged)block2.getBlockData()).isWaterlogged()) {
            playerData.getPositionProcessor().handleWaterlogged();
         }

         if ((block6.getBlockData() instanceof Waterlogged)
            && ((Waterlogged)block6.getBlockData()).isWaterlogged()) {
            playerData.getPositionProcessor().handleWaterlogged();
         }

         if ((block7.getBlockData() instanceof Waterlogged)
            && ((Waterlogged)block7.getBlockData()).isWaterlogged()) {
            playerData.getPositionProcessor().handleWaterlogged();
         }

         playerData.getPositionProcessor().setBlockBelowModern(block3.getType());

         playerData.getPositionProcessor().setBlockBelow2Modern(block4.getType());

         playerData.getPositionProcessor().setBlockBelow3Modern(block5.getType());
         if (player2.getVehicle() != null) {
            playerData.getPositionProcessor().setVehicleBlocks(nearbyBlocks2);
         }
      }

      List nearbyEntities = player2.getNearbyEntities(1.5, 2.0, 1.5);

      positionProcessor.setNearbyEntities(nearbyEntities);
   }

   @EventHandler
   public void onKick(PlayerKickEvent playerKickEvent) {
      Player player2 = playerKickEvent.getPlayer();

      PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player2));
      if (playerData != null
         && playerData.getPositionProcessor().isFrozen() && playerKickEvent.getReason().toLowerCase().contains("not enabled")) {
         playerKickEvent.setCancelled(true);
      }
   }

   public static void setEventProcessorControlState(String var0) {
      Vulcan__ = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_f29a1f23b3f3(String var0) {
      setEventProcessorControlState(var0);
   }

   public static String getEventProcessorControlState() {
      return Vulcan__;
   }

   // Legacy entry retained for reflective and external callers.
   public static String method_4276dc556841() {
      return getEventProcessorControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
