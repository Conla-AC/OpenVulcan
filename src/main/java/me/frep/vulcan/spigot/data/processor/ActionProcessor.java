package me.frep.vulcan.spigot.data.processor;
import me.frep.vulcan.spigot.MovementFrame;
import me.frep.vulcan.spigot.ConfirmationProcessor;
import me.frep.vulcan.spigot.AttributeValueUtil;
import me.frep.vulcan.spigot.Vulcan;
import me.frep.vulcan.spigot.data.processor.PositionProcessor;
import me.frep.vulcan.spigot.data.processor.ActionSwitchTable;

import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.protocol.attribute.Attributes;
import com.github.retrooper.packetevents.protocol.entity.data.EntityData;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.protocol.potion.PotionTypes;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientClientStatus;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientEntityAction;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerDigging;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerFlying;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientClientStatus.Action;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity.InteractAction;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerChangeGameState;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityEffect;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityMetadata;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerAbilities;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerPositionAndLook;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerRemoveEntityEffect;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerUpdateAttributes;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerChangeGameState.Reason;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerUpdateAttributes.Property;
import java.util.LinkedList;
import java.util.List;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.tick.TickManager;
import me.frep.vulcan.spigot.util.MathUtil;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.EntityType;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDamageEvent.DamageCause;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;
import me.frep.vulcan.spigot.util.PlayerUtil;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.util.type.EvictingList;

public class ActionProcessor {
   private final PlayerData data;
   private boolean sprinting;
   private boolean sneaking;
   private boolean sendingAction;
   private boolean placing;
   private boolean digging;
   private boolean blocking;
   private boolean sendingDig;
   private boolean teleporting;
   private boolean hasSpeed;
   private boolean hasJumpBoost;
   private boolean hasLevitation;
   private boolean hasSlowFalling;
   private boolean hasDolphinsGrace;
   private boolean sitting;
   private boolean hasConduitsPower;
   private boolean crawling;
   private boolean hasSlowness;
   private boolean wearingDepthStrider;
   private boolean wearingElytra;
   private boolean bukkitGliding;
   private boolean packetSwimming;
   private boolean updateSwim;
   private boolean Vulcan_Fi;
   private boolean bridging;
   private boolean Vulcan_n;
   private boolean Vulcan_R;
   private boolean Vulcan_Je;
   private boolean Vulcan_J;
   private boolean Vulcan_Jz;
   private boolean Vulcan_Fn;
   private boolean Vulcan_Ff;
   private boolean Vulcan_Jb;
   private boolean packetGliding;
   private boolean Vulcan_Jv;
   private boolean Vulcan_h;
   private boolean Vulcan_m = false;
   private double genericMovementSpeed = 0.1;
   private double Vulcan_FP = 0.6;
   private double Vulcan_FM = 0.42;
   private double Vulcan_N = 0.08;
   private double Vulcan_Fa = 0.42;
   private double Vulcan_J8 = 0.08;
   private double Vulcan_C = 3.0;
   final LinkedList<Vector> Vulcan_L = new LinkedList<>();
   private boolean berserking;
   private int lastBukkitDiggingTick;
   private int lastDropItemTick;
   private int lastDiggingTick;
   private int sinceSprintingTicks;
   private int positionTicksExisted = 0;
   private int lastWindowClick;
   private int amount;
   private int lastAmount;
   private int slot;
   private int lastSlot;
   private int sinceTeleportTicks = 100;
   private int lastBedEnter;
   private int lastBedLeave;
   private int lastItemPickup;
   private int lastCancelledBreak;
   private int lastChorusFruitTeleport;
   private int lastDamage;
   private int sinceDragonDamageTicks = 100;
   private int sprintingTicks;
   private int lastRespawn;
   private int lastLowHealth;
   private int lastProjectileThrow;
   private int lastFishEvent;
   private int sinceFireDamageTicks = 100;
   private int sinceAttackDamageTicks = 100;
   private int sinceFallDamageTicks = 100;
   private int sinceMagicDamageTicks;
   private int sincePoisonDamageTicks;
   private int sinceContactDamageTicks;
   private int sinceProjectileDamageTicks;
   private int lastLavaDamage;
   private int sinceLavaDamageTicks;
   private int sinceBucketEmptyTicks = 100;
   private int sinceBlockPlaceTicks = 100;
   private int sinceClimbablePlaceTicks = 100;
   private int sinceSlimePlaceTicks = 150;
   private int sinceCancelledPlaceTicks = 100;
   private int sinceWorldChangeTicks = 100;
   private int sinceRessurectTicks;
   private int sinceBukkitTeleportTicks = 100;
   private int sinceDeathTicks = 100;
   private int sinceNonFallDamageTicks = 100;
   private int sinceIronGolemDamageTicks;
   private int lastScaffoldPlaceX;
   private int lastScaffoldPlaceY;
   private int lastScaffoldPlaceZ;
   private int sinceBerserkTicks;
   private int sinceCrackshotDamageTicks;
   private int sinceGlassBottleFillTicks = 100;
   private int sinceFireballDamageTicks = 100;
   private int speedAmplifier = 0;
   private int jumpBoostAmplifier = 0;
   private int levitationAmplifier = 0;
   private int slowFallingAmplifier = 0;
   private int dolphinsGraceAmplifier = 0;
   private int sinceChorusFruitTeleportTicks = 100;
   private int sinceWebPlaceTicks = 100;
   private int sinceEnderPearlTicks = 100;
   private int sinceBukkitVelocityTicks = 100;
   private int sinceDamageTicks = 100;
   private int sinceIcePlaceTicks = 100;
   private int sinceBlockBreakTicks = 100;
   private int ticksExisted = 0;
   private int sinceHoglinDamageTicks;
   private int sinceAbilitiesTicks = 0;
   private int sincePushTicks = 100;
   private int sinceMythicMobTicks = 500;
   private int sinceCancelledMoveTicks = 1000;
   private int sinceRavagerDamageTicks = 1000;
   private int sinceWitherDamageTicks = 100;
   private int sinceCrystalDamageTicks = 100;
   private int sinceSuffociationDamageTicks = 100;
   private int sinceStupidBucketEmptyTicks = 100;
   private int sinceNetherrackBreakTicks = 100;
   private int sinceBowBoostTicks = 100;
   private int Vulcan_E = 100;
   private int Vulcan_FE = 0;
   private int Vulcan_Jj = 0;
   private int Vulcan_g = 0;
   private int Vulcan_G = 100;
   private int Vulcan_Fy = 0;
   private int Vulcan_FK;
   private int Vulcan_B;
   private int Vulcan_Jo = 0;
   private int ticksSincePacketGliding = 100;
   private int Vulcan_JP = 100;
   private double lastAbortX;
   private double lastAbortZ;
   private double distanceFromLastAbort;
   private double lastBreakX;
   private double lastBreakY;
   private double lastBreakZ;
   private double distanceFromLastBreak;
   private double health;
   private double distanceFromLastScaffoldPlace;
   private double lastTeleportX;
   private double lastTeleportY;
   private double lastTeleportZ;
   private double distanceFromLastTeleport;
   private double lastGlidingDeltaXZ;
   private long lastStartDestroy;
   private long lastStopDestroy;
   private long lastAbort;
   private GameMode gameMode = GameMode.SURVIVAL;
   private ItemStack helmet;
   private ItemStack chestplate;
   private ItemStack leggings;
   private ItemStack boots;
   private ItemStack itemInMainHand;
   private ItemStack itemInOffHand;
   private long Vulcan_F7;
   private long Vulcan_Z;
   final EvictingList teleports = new EvictingList(15);
   private static String[] Vulcan_S = new String[]{null, null, null, null};
   private static final long a = 42490470997950L;

   public ActionProcessor(PlayerData playerData) {
      this.data = playerData;
   }

   public void handleEntityAction(WrapperPlayClientEntityAction wrapperPlayClientEntityAction, long var2) {
      this.sendingAction = true;

      // Preserve original synthetic switch-table initialization order.
      final int[] enumSwitchInitialization44_5 = ActionSwitchTable.Vulcan_i;
      switch (wrapperPlayClientEntityAction.getAction()) {
         case START_SPRINTING:
         this.sprinting = true;
         break;
         case STOP_SPRINTING:
         this.sprinting = false;
         break;
         case START_SNEAKING:
         this.sneaking = true;
         break;
         case STOP_SNEAKING:
         this.sneaking = false;
         break;
         case START_FLYING_WITH_ELYTRA:

         Object[] objectArray = new Object[0];
         if ((this.data.getPlayer() != null)
            && (!ServerUtil.isLowerThan1_9())
            && (!this.data.getClientVersion().isOlderThan(ClientVersion.V_1_15))) {
            if (this.data.getPositionProcessor().isClientOnGround()
               || this.data.getPositionProcessor().isLastClientOnGround()) {
               return;
            }

            ItemStack chestplate2 = this.data.getPlayer().getInventory().getChestplate();

            if ((chestplate2 != null && chestplate2.getType() == Material.ELYTRA)) {
               this.packetGliding = true;
            }
         }
      }
   }

   public void handleUpdateAttributes(long var1, WrapperPlayServerUpdateAttributes wrapperPlayServerUpdateAttributes) {
      long var9 = var1;
      WrapperPlayServerUpdateAttributes wrapperPlayServerUpdateAttributes2 = wrapperPlayServerUpdateAttributes;
      var9 = a ^ var9;
      long xorValue = var9 ^ 42442204316898L;

      ConfirmationProcessor confirmationProcessor = this.data.getConfirmationProcessor();
      final java.lang.Long var14Arg0 = xorValue;
      final java.lang.Runnable runnable = ((java.lang.Runnable) (() -> {
            long var4 = 0x339F9825C216L;
            long var6 = 0x1AF70D382415L;

            for (Property property : wrapperPlayServerUpdateAttributes2.getProperties()) {
               if (property.getAttribute() == Attributes.STEP_HEIGHT) {
                  final com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerUpdateAttributes.Property property2 = property;
                  final java.lang.Long var11xArg1 = var4;
                  this.Vulcan_FP = AttributeValueUtil.method_b893f4b949d0(property2, var11xArg1);
            }

               if (property.getAttribute() == Attributes.JUMP_STRENGTH) {
                  this.Vulcan_Fa = this.Vulcan_FM;
                  final com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerUpdateAttributes.Property property3 = property;
                  final java.lang.Long var12Arg1 = var4;
                  this.Vulcan_FM = AttributeValueUtil.method_b893f4b949d0(property3, var12Arg1);
                  if (this.Vulcan_FM != this.Vulcan_Fa) {
                     this.Vulcan_FK = 0;
               }
            }

               if (property.getAttribute() == Attributes.GRAVITY) {
                  this.Vulcan_J8 = this.Vulcan_N;
                  final com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerUpdateAttributes.Property property4 = property;
                  final java.lang.Long var13xArg1 = var4;
                  this.Vulcan_N = AttributeValueUtil.method_b893f4b949d0(property4, var13xArg1);
                  if (this.Vulcan_N != this.Vulcan_J8) {
                     this.Vulcan_B = 0;
               }
            }

               if (property.getAttribute() == Attributes.MOVEMENT_SPEED) {
                  final com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerUpdateAttributes.Property property5 = property;
                  final java.lang.Long var14xArg1 = var6;
                  this.genericMovementSpeed = AttributeValueUtil.method_9ee3a36c73d8(property5, var14xArg1);
            }

               if (property.getAttribute() == Attributes.ENTITY_INTERACTION_RANGE) {
                  final com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerUpdateAttributes.Property property6 = property;
                  final java.lang.Long var15xArg1 = var4;
                  this.Vulcan_C = AttributeValueUtil.method_b893f4b949d0(property6, var15xArg1);
            }
         }
      }));
      confirmationProcessor.runAfterLatestConfirmation((long)(var14Arg0), (java.lang.Runnable)(runnable));
   }

   public void method_975077290400(WrapperPlayClientInteractEntity wrapperPlayClientInteractEntity, long var2) { if (wrapperPlayClientInteractEntity.getAction() != InteractAction.ATTACK) { return; }

      this.digging = false;
      this.distanceFromLastAbort = 1000.0;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public void handleInteractEntity(WrapperPlayClientInteractEntity wrapperPlayClientInteractEntity, long var2) {
      method_975077290400(wrapperPlayClientInteractEntity, var2);
   }

   public void handleItemPickup() {
      TickManager tickManager = Vulcan.INSTANCE.getTickManager();

      this.lastItemPickup = tickManager.getTicks();
   }

   public void handleBukkitDig() {
      TickManager tickManager = Vulcan.INSTANCE.getTickManager();

      this.lastBukkitDiggingTick = tickManager.getTicks();
   }

   public void handleBlockDig(WrapperPlayClientPlayerDigging wrapperPlayClientPlayerDigging, long var2) {
      this.sendingDig = true;

      // Preserve original synthetic switch-table initialization order.
      final int[] enumSwitchInitialization44_6 = ActionSwitchTable.Vulcan_I;
      switch (wrapperPlayClientPlayerDigging.getAction()) {
         case START_DIGGING:
         this.digging = true;
         this.lastStartDestroy = System.currentTimeMillis();
         break;
         case FINISHED_DIGGING:
         this.lastStopDestroy = System.currentTimeMillis();
         this.lastAbortX = wrapperPlayClientPlayerDigging.getBlockPosition().getX();
         this.lastAbortZ = wrapperPlayClientPlayerDigging.getBlockPosition().getZ();
         this.digging = false;
         break;
         case CANCELLED_DIGGING:
         this.lastAbort = System.currentTimeMillis();
         this.lastAbortX = wrapperPlayClientPlayerDigging.getBlockPosition().getX();
         this.lastAbortZ = wrapperPlayClientPlayerDigging.getBlockPosition().getZ();
         this.digging = false;
         break;
         case RELEASE_USE_ITEM:
         this.blocking = true;
         break;
         case DROP_ITEM:
         case DROP_ITEM_STACK:
         TickManager tickManager = Vulcan.INSTANCE.getTickManager();
         Object[] objectArray2 = new Object[0];
         this.lastDropItemTick = tickManager.getTicks();
      }
   }

   public void handleBukkitAttackDamage(long var1, EntityType entityType) {
      // Preserve original synthetic switch-table initialization order.
      final int[] enumSwitchInitialization44_7 = ActionSwitchTable.Vulcan_R;
      switch (entityType) {
         case ENDER_DRAGON:
         this.sinceDragonDamageTicks = 0;
         break;
         case IRON_GOLEM:
         this.sinceIronGolemDamageTicks = 0;
         break;
         case FIREBALL:
         case SMALL_FIREBALL:
         case DRAGON_FIREBALL:
         this.sinceFireballDamageTicks = 0;
         break;
         case WITHER:
         case WITHER_SKULL:
         this.sinceWitherDamageTicks = 0;
         break;
         case ENDER_CRYSTAL:
         this.sinceCrystalDamageTicks = 0;
      }

      if (ServerUtil.isHigherThan1_16() && entityType == EntityType.HOGLIN) {
         this.sinceHoglinDamageTicks = 0;
      }

      if (ServerUtil.isHigherThan1_14() && entityType == EntityType.RAVAGER) {
         this.sinceRavagerDamageTicks = 0;
      }
   }

   public void handleCancelledBreak() {
      TickManager tickManager = Vulcan.INSTANCE.getTickManager();

      this.lastCancelledBreak = tickManager.getTicks();
   }

   public void handleClientCommand(WrapperPlayClientClientStatus wrapperPlayClientClientStatus, long var2) { if (wrapperPlayClientClientStatus.getAction() != Action.PERFORM_RESPAWN) { return; }

      TickManager tickManager = Vulcan.INSTANCE.getTickManager();

      this.lastRespawn = tickManager.getTicks();
   }

   public void handleBlockPlace(long var1) {
      this.placing = true;

      if (!(ServerUtil.isHigherThan1_9())
         || this.data.getPlayer() == null
         || !this.data.getPlayer().getInventory().getItemInMainHand().getType().toString().contains("FIREWORK")
         && !this.data.getPlayer().getInventory().getItemInOffHand().getType().toString().contains("FIREWORK")) { return; }

      this.data.getPositionProcessor().setSinceFireworkTicks((Integer)0);
   }

   public void handleWindowClick() {
      TickManager tickManager = Vulcan.INSTANCE.getTickManager();

      this.lastWindowClick = tickManager.getTicks();
   }

   public void handleArmAnimation(long var1) {
      if (this.digging) {
         TickManager tickManager = Vulcan.INSTANCE.getTickManager();

         this.lastDiggingTick = tickManager.getTicks();
      }

      if ((this.lastAbortX == 0.0 || this.lastAbortZ == 0.0)) { return; }

      double var10 = this.data.getPositionProcessor().getX();

      double var12 = this.data.getPositionProcessor().getZ();
      double var24 = Math.abs(var10 - this.lastAbortX);

      final java.lang.Double var10004Arg1 = Math.abs(var12 - this.lastAbortZ);
      java.lang.Double var10004Arg0 = var24;

      this.distanceFromLastAbort = MathUtil.hypot(var10004Arg0, var10004Arg1);
      if (this.distanceFromLastAbort > 12.0) {
         this.lastAbortX = this.lastAbortZ = this.distanceFromLastAbort = 0.0;
      }
   }

   public void handleBukkitPlace() {
      this.sinceBlockPlaceTicks = 0;
   }

   public void handleCancelledBlockPlace(long var1) {
      int amount2;
      if (this.data.getPlayer() == null) {
         amount2 = 0;
      } else {
         amount2 = this.data.getPlayer().getItemInHand().getAmount();
      }

      this.amount = amount2;

      int slot2;
      if (this.data.getPlayer() == null) {
         slot2 = 0;
      } else {
         slot2 = this.data.getPlayer().getInventory().getHeldItemSlot();
      }

      this.slot = slot2;
      if (this.amount == this.lastAmount && this.slot == this.lastSlot) {
         this.sinceCancelledPlaceTicks = 0;
      }

      this.lastSlot = this.slot;
      this.lastAmount = this.amount;
   }

   public void handleBlockBreak(double var1, double var3, long var5, double var7) {
      if (this.digging) {
         this.digging = false;
      }

      this.sinceBlockBreakTicks = 0;
      this.lastBreakX = var1;
      this.lastBreakY = var3;
      this.lastBreakZ = var7;
   }

   public void handleTeleport() {
      this.sinceBukkitTeleportTicks = 0;
   }

   public void handleServerPosition(WrapperPlayServerPlayerPositionAndLook wrapperPlayServerPlayerPositionAndLook, PacketSendEvent packetSendEvent, long var3) {
      WrapperPlayServerPlayerPositionAndLook wrapperPlayServerPlayerPositionAndLook2 = wrapperPlayServerPlayerPositionAndLook;

      long var9 = var3;
      var9 = a ^ var9;
      long xorValue2 = var9 ^ 16912659250881L;

      this.data.getConfirmationProcessor().runAfterLatestConfirmation((long)((Long)xorValue2), (java.lang.Runnable)((Runnable)(((java.lang.Runnable) (() -> {
            Vector vector2 = new Vector(wrapperPlayServerPlayerPositionAndLook2.getX(), wrapperPlayServerPlayerPositionAndLook2.getY(), wrapperPlayServerPlayerPositionAndLook2.getZ());
            this.Vulcan_L.add(vector2);
      })))));
      packetSendEvent.getTasksAfterSend().add(((java.lang.Runnable) (() -> {
            long var3x = 0x355023D13BE2L;

            ConfirmationProcessor confirmationProcessor2 = this.data.getConfirmationProcessor();
            java.lang.Long var10004Arg0_ = null;
            final java.lang.Boolean var10004Arg1_ = false;
            var10004Arg0_ = var3x;

            confirmationProcessor2.sendConfirmation(var10004Arg0_, var10004Arg1_);
      })));

      this.data.getConfirmationProcessor().queueConfirmationTask((java.lang.Runnable)((Runnable)(((java.lang.Runnable) (this.Vulcan_L::poll)))));
   }

   public void handleEntityEffect(long var1, WrapperPlayServerEntityEffect wrapperPlayServerEntityEffect) {
      long var9 = var1;
      WrapperPlayServerEntityEffect wrapperPlayServerEntityEffect2 = wrapperPlayServerEntityEffect;
      var9 = a ^ var9;
      long xorValue3 = var9 ^ 131936883790806L;

      ConfirmationProcessor confirmationProcessor3 = this.data.getConfirmationProcessor();
      final java.lang.Long var14Arg0_ = xorValue3;
      final java.lang.Runnable runnable2 = ((java.lang.Runnable) (() -> {
            int var5 = wrapperPlayServerEntityEffect2.getEffectAmplifier() + 1;
            if (wrapperPlayServerEntityEffect2.getPotionType() == PotionTypes.SPEED) {
               this.hasSpeed = true;
               this.speedAmplifier = var5;
               this.Vulcan_FE = this.speedAmplifier;
         }

            if (wrapperPlayServerEntityEffect2.getPotionType() == PotionTypes.HASTE) {
               this.Vulcan_R = true;
         }

            if (wrapperPlayServerEntityEffect2.getPotionType() == PotionTypes.SLOWNESS) {
               this.hasSlowness = true;
               this.Vulcan_Fy = var5;
         }

            if (wrapperPlayServerEntityEffect2.getPotionType() == PotionTypes.JUMP_BOOST) {
               this.hasJumpBoost = true;
               this.jumpBoostAmplifier = var5;
         }

            if (wrapperPlayServerEntityEffect2.getPotionType() == PotionTypes.LEVITATION) {
               this.hasLevitation = true;
               this.levitationAmplifier = var5;
         }

            if (wrapperPlayServerEntityEffect2.getPotionType() == PotionTypes.SLOW_FALLING) {
               this.hasSlowFalling = true;
               this.slowFallingAmplifier = var5;
         }

            if (wrapperPlayServerEntityEffect2.getPotionType() == PotionTypes.CONDUIT_POWER) {
               this.hasConduitsPower = true;
         }

            if (wrapperPlayServerEntityEffect2.getPotionType() == PotionTypes.DOLPHINS_GRACE) {
               this.hasDolphinsGrace = true;
               this.dolphinsGraceAmplifier = var5;
         }
      }));
      confirmationProcessor3.runAfterLatestConfirmation((long)(var14Arg0_), (java.lang.Runnable)(runnable2));
   }

   public void handleRemoveEntityEffect(WrapperPlayServerRemoveEntityEffect wrapperPlayServerRemoveEntityEffect, long var2) {
      WrapperPlayServerRemoveEntityEffect wrapperPlayServerRemoveEntityEffect2 = wrapperPlayServerRemoveEntityEffect;
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue4 = var8 ^ 125668499936377L;

      ConfirmationProcessor confirmationProcessor4 = this.data.getConfirmationProcessor();
      final java.lang.Long var14Arg0__ = xorValue4;
      final java.lang.Runnable runnable3 = ((java.lang.Runnable) (() -> {
            if (wrapperPlayServerRemoveEntityEffect2.getPotionType() == PotionTypes.SPEED) {
               this.speedAmplifier = 0;
               this.hasSpeed = false;

               this.data.getPositionProcessor().setSinceSpeedTicks((Integer)0);
         }

            if (wrapperPlayServerRemoveEntityEffect2.getPotionType() == PotionTypes.SLOWNESS) {
               this.hasSlowness = false;
               this.Vulcan_Fy = 0;
         }

            if (wrapperPlayServerRemoveEntityEffect2.getPotionType() == PotionTypes.HASTE) {
               this.Vulcan_R = false;
         }

            if (wrapperPlayServerRemoveEntityEffect2.getPotionType() == PotionTypes.JUMP_BOOST) {
               this.jumpBoostAmplifier = 0;
               this.hasJumpBoost = false;
         }

            if (wrapperPlayServerRemoveEntityEffect2.getPotionType() == PotionTypes.LEVITATION) {
               this.levitationAmplifier = 0;
               this.hasLevitation = false;
         }

            if (wrapperPlayServerRemoveEntityEffect2.getPotionType() == PotionTypes.SLOW_FALLING) {
               this.hasSlowFalling = false;
               this.slowFallingAmplifier = 0;
         }

            if (wrapperPlayServerRemoveEntityEffect2.getPotionType() == PotionTypes.CONDUIT_POWER) {
               this.hasConduitsPower = false;
         }

            if (wrapperPlayServerRemoveEntityEffect2.getPotionType() == PotionTypes.DOLPHINS_GRACE) {
               this.dolphinsGraceAmplifier = 0;
               this.hasDolphinsGrace = false;
         }
      }));
      confirmationProcessor4.runAfterLatestConfirmation((long)(var14Arg0__), (java.lang.Runnable)(runnable3));
   }

   public void handleGameStateChange(WrapperPlayServerChangeGameState wrapperPlayServerChangeGameState, long var2) {
      WrapperPlayServerChangeGameState wrapperPlayServerChangeGameState2 = wrapperPlayServerChangeGameState;
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue5 = var9 ^ 67246083700080L;

      ConfirmationProcessor confirmationProcessor5 = this.data.getConfirmationProcessor();
      final java.lang.Long var14Arg0___ = xorValue5;
      final java.lang.Runnable runnable4 = ((java.lang.Runnable) (() -> {
            if (wrapperPlayServerChangeGameState2.getReason() == Reason.CHANGE_GAME_MODE) {
               switch ((int)wrapperPlayServerChangeGameState2.getValue()) {
                  case 0:
                  this.gameMode = GameMode.SURVIVAL;
                  break;
                  case 1:
                  this.gameMode = GameMode.CREATIVE;
                  break;
                  case 2:
                  this.gameMode = GameMode.ADVENTURE;
                  break;
                  case 3:
                  Object[] objectArray3 = new Object[0];
                  if (ServerUtil.isHigherThan1_7()) {
                     this.gameMode = GameMode.SPECTATOR;
               }
            }
         }

            if (wrapperPlayServerChangeGameState2.getReason() == Reason.BEGIN_RAINING) {
               this.Vulcan_Ff = true;
         }

            if (wrapperPlayServerChangeGameState2.getReason() == Reason.END_RAINING) {
               this.Vulcan_Ff = false;
         }
      }));
      confirmationProcessor5.runAfterLatestConfirmation((long)(var14Arg0___), (java.lang.Runnable)(runnable4));
   }

   public void handleWorldChange() {
      this.sinceWorldChangeTicks = 0;

      this.data.getPositionProcessor().setServerAirTicks((Integer)0);
   }

   public void handleDeath() {
      this.sinceDeathTicks = 0;
   }

   public void handleDamage(DamageCause damageCause, long var2) {
      if (damageCause != null) {
         TickManager tickManager = Vulcan.INSTANCE.getTickManager();

         this.lastDamage = tickManager.getTicks();
         this.sinceDamageTicks = 0;
         if (damageCause != DamageCause.FALL && damageCause != DamageCause.SUFFOCATION) {
            this.sinceNonFallDamageTicks = 0;
         }

         // Preserve original synthetic switch-table initialization order.
         final int[] enumSwitchInitialization44_8 = ActionSwitchTable.Vulcan_O;
         switch (damageCause) {
            case ENTITY_ATTACK:
            this.sinceAttackDamageTicks = 0;
            break;
            case FIRE:
            case FIRE_TICK:
            this.sinceFireDamageTicks = 0;
            break;
            case FALL:
            this.sinceFallDamageTicks = 0;
            break;
            case MAGIC:
            this.sinceMagicDamageTicks = 0;
            break;
            case POISON:
            this.sincePoisonDamageTicks = 0;
            break;
            case CONTACT:
            this.sinceContactDamageTicks = 0;
            break;
            case PROJECTILE:
            this.sinceProjectileDamageTicks = 0;
            break;
            case LAVA:
            this.sinceLavaDamageTicks = 0;
         }
      }
   }

   public void handleEnderPearl() {
      this.sinceEnderPearlTicks = 0;
   }

   public void handleBedEnter() {
      TickManager tickManager = Vulcan.INSTANCE.getTickManager();

      this.lastBedEnter = tickManager.getTicks();
   }

   public void handleBedLeave() {
      TickManager tickManager = Vulcan.INSTANCE.getTickManager();

      this.lastBedLeave = tickManager.getTicks();
   }

   public void handleFlying(long var1, WrapperPlayClientPlayerFlying wrapperPlayClientPlayerFlying) {
      boolean bukkitGliding2;
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue6 = var8 ^ 131830324704791L;
      long xorValue7 = var8 ^ 132663676816945L;

      this.teleporting = false;
      if (wrapperPlayClientPlayerFlying.hasPositionChanged() && wrapperPlayClientPlayerFlying.hasRotationChanged() && !wrapperPlayClientPlayerFlying.isOnGround()) {
         for (Vector vector : ((java.lang.Iterable<Vector>) (java.lang.Iterable<?>) this.Vulcan_L)) {
            double var18 = vector.getX() - wrapperPlayClientPlayerFlying.getLocation().getX();
            double var20 = vector.getY() - wrapperPlayClientPlayerFlying.getLocation().getY();
            double var22 = vector.getZ() - wrapperPlayClientPlayerFlying.getLocation().getZ();
            if (var18 < 1.0E-8 && var20 < 1.0E-8 && var22 < 1.0E-8) {
               this.teleporting = true;
            }
         }
      }

      if (this.teleporting) {
         PositionProcessor positionProcessor = this.data.getPositionProcessor();
         java.lang.Long var10004Slot0 = null;
         java.lang.Integer var10004Slot1 = 0;
         var10004Slot0 = xorValue6;

         MovementFrame movementFrame = positionProcessor.method_df25d5897df2(var10004Slot0, var10004Slot1);

         PositionProcessor positionProcessor2 = this.data.getPositionProcessor();
         java.lang.Long var10004Slot0_ = null;
         java.lang.Integer var10004Slot1_ = 1;
         var10004Slot0_ = xorValue6;

         MovementFrame movementFrame2 = positionProcessor2.method_df25d5897df2(var10004Slot0_, var10004Slot1_);

         movementFrame.setDeltaX((Double)0.0);

         movementFrame.setDeltaY((Double)0.0);

         movementFrame.setDeltaZ((Double)0.0);

         movementFrame.setDeltaXZ((Double)0.0);

         movementFrame.setTeleport((Boolean)true);

         movementFrame.setOnGround((Boolean)movementFrame2.isOnGround());
      }

      if (this.teleporting) {
         this.sinceTeleportTicks = 0;
      } else {
         this.sinceTeleportTicks++;
      }

      this.blocking = false;
      this.sendingDig = false;
      this.sendingAction = false;
      this.placing = false;
      this.Vulcan_JP++;
      this.Vulcan_B++;
      this.Vulcan_FK++;
      this.ticksExisted++;
      this.sinceFireDamageTicks++;
      this.sinceMagicDamageTicks++;
      this.sinceFallDamageTicks++;
      this.sinceAttackDamageTicks++;
      this.sinceNonFallDamageTicks++;
      this.sinceContactDamageTicks++;
      this.sinceWitherDamageTicks++;
      this.sincePoisonDamageTicks++;
      this.sinceSuffociationDamageTicks++;
      this.sinceProjectileDamageTicks++;
      this.sinceLavaDamageTicks++;
      this.sinceDragonDamageTicks++;
      this.sinceHoglinDamageTicks++;
      this.sinceStupidBucketEmptyTicks++;
      this.sinceMythicMobTicks++;
      this.sinceBucketEmptyTicks++;
      this.sinceBlockPlaceTicks++;
      this.sinceIronGolemDamageTicks++;
      this.sinceGlassBottleFillTicks++;
      this.sinceClimbablePlaceTicks++;
      this.Vulcan_E++;
      this.sinceSlimePlaceTicks++;
      this.sinceCrystalDamageTicks++;
      this.sinceWorldChangeTicks++;
      this.sinceRessurectTicks++;
      this.sinceBukkitTeleportTicks++;
      this.sinceDeathTicks++;
      this.sinceBerserkTicks++;
      this.sinceCrackshotDamageTicks++;
      this.sinceFireballDamageTicks++;
      this.sinceWebPlaceTicks++;
      this.sinceBukkitVelocityTicks++;
      this.sinceChorusFruitTeleportTicks++;
      this.sinceBowBoostTicks++;
      this.sinceEnderPearlTicks++;
      this.sinceCancelledPlaceTicks++;
      this.sinceAbilitiesTicks++;
      this.sinceDamageTicks++;
      this.sinceIcePlaceTicks++;
      this.sinceBlockBreakTicks++;
      this.sinceRavagerDamageTicks++;
      this.sinceNetherrackBreakTicks++;
      if (this.bridging) {
         this.Vulcan_G = 0;
      } else {
         this.Vulcan_G++;
      }

      if (!(wrapperPlayClientPlayerFlying.hasPositionChanged())) { return; }

      this.positionTicksExisted++;

      if (this.data.getPlayer() != null) {
         this.helmet = this.data.getPlayer().getInventory().getHelmet();

         this.chestplate = this.data.getPlayer().getInventory().getChestplate();

         this.leggings = this.data.getPlayer().getInventory().getLeggings();

         this.boots = this.data.getPlayer().getInventory().getBoots();

         if (ServerUtil.isHigherThan1_9()) {
            this.itemInOffHand = this.data.getPlayer().getInventory().getItemInOffHand();
         }

         this.wearingDepthStrider = ServerUtil.isHigherThan1_7()
         && this.boots != null
         && this.boots.containsEnchantment(Enchantment.DEPTH_STRIDER);
         this.Vulcan_Jb = this.helmet != null && this.helmet.containsEnchantment(Enchantment.WATER_WORKER);

         this.Vulcan_Fi = ServerUtil.isHigherThan1_19()
         && this.leggings != null
         && this.leggings.containsEnchantment(Enchantment.SWIFT_SNEAK);

         this.wearingElytra = ServerUtil.isHigherThan1_9() && this.chestplate != null && this.chestplate.getType().toString().equals("ELYTRA");
         bukkitGliding2 = (this.wearingElytra) && (PlayerUtil.isGliding((Long)xorValue7, this.data));

         this.bukkitGliding = bukkitGliding2;
      }

      if (this.packetGliding) {
         this.ticksSincePacketGliding = 0;
      } else {
         this.ticksSincePacketGliding++;
      }

      if (this.bukkitGliding) {
         PositionProcessor positionProcessor3 = this.data.getPositionProcessor();

         this.lastGlidingDeltaXZ = positionProcessor3.getDeltaXZ();
      }

      if (this.bukkitGliding) {
         this.Vulcan_Jo = 0;
      } else {
         this.Vulcan_Jo++;
      }

      double var52 = wrapperPlayClientPlayerFlying.getLocation().getX();
      double var54 = wrapperPlayClientPlayerFlying.getLocation().getY();
      double var55 = wrapperPlayClientPlayerFlying.getLocation().getZ();
      if (this.sprinting) {
         this.sprintingTicks++;
      } else {
         this.sprintingTicks = 0;
      }

      if (!this.sprinting) {
         this.sinceSprintingTicks++;
      } else {
         this.sinceSprintingTicks = 0;
      }

      if (this.lastBreakX != 0.0 && this.lastBreakZ != 0.0) {
         double var68 = Math.abs(var52 - this.lastBreakX);
         double var70 = Math.abs(var54 - this.lastBreakY);
         java.lang.Double var10005Arg0 = null;
         java.lang.Double var10005Arg1 = null;
         final java.lang.Double var10005Arg2 = Math.abs(var55 - this.lastBreakZ);
         var10005Arg1 = var70;
         var10005Arg0 = var68;

         this.distanceFromLastBreak = MathUtil.magnitude(var10005Arg0, var10005Arg1, var10005Arg2);
         if (this.distanceFromLastBreak > 8.0) {
            this.lastBreakX = this.lastBreakZ = this.distanceFromLastBreak = 0.0;
         }
      }

      if (((this.lastScaffoldPlaceX == 0 || this.lastScaffoldPlaceY == 0) || this.lastScaffoldPlaceZ == 0)) { return; }

      double var69 = Math.abs(var52 - this.lastScaffoldPlaceX);
      double var71 = Math.abs(var54 - this.lastScaffoldPlaceY);
      java.lang.Double var73Arg0 = null;
      java.lang.Double var73Arg1 = null;
      final java.lang.Double var73Arg2 = Math.abs(var55 - this.lastScaffoldPlaceZ);
      var73Arg1 = var71;
      var73Arg0 = var69;

      this.distanceFromLastScaffoldPlace = MathUtil.magnitude(var73Arg0, var73Arg1, var73Arg2);
      if (this.distanceFromLastScaffoldPlace > 12.0) {
         this.lastScaffoldPlaceX = this.lastScaffoldPlaceY = this.lastScaffoldPlaceZ = 0;
      }
   }

   public void handleSlimePlace() {
      this.sinceSlimePlaceTicks = 0;
   }

   public void handleCancelledPlace() {
      this.sinceCancelledPlaceTicks = 0;
   }

   public void handleIcePlace() {
      this.sinceIcePlaceTicks = 0;
   }

   public void handleClimbablePlace() {
      this.sinceClimbablePlaceTicks = 0;
   }

   public void handleWebPlace() {
      this.sinceWebPlaceTicks = 0;
   }

   public void handleProjectileThrow() {
      TickManager tickManager = Vulcan.INSTANCE.getTickManager();

      this.lastProjectileThrow = tickManager.getTicks();
   }

   public void handleFishEvent() {
      TickManager tickManager = Vulcan.INSTANCE.getTickManager();

      this.lastFishEvent = tickManager.getTicks();
   }

   public void handleAbilities(WrapperPlayServerPlayerAbilities wrapperPlayServerPlayerAbilities) {
      this.sinceAbilitiesTicks = 0;
   }

   public void handleResurrect() {
      this.sinceRessurectTicks = 0;
   }

   public void handleScaffoldingPlace(BlockPlaceEvent blockPlaceEvent) {
      this.lastScaffoldPlaceX = blockPlaceEvent.getBlockPlaced().getX();
      this.lastScaffoldPlaceY = blockPlaceEvent.getBlockPlaced().getY();
      this.lastScaffoldPlaceZ = blockPlaceEvent.getBlockPlaced().getZ();
   }

   public void handleChorusEat() {
      this.sinceChorusFruitTeleportTicks = 0;
   }

   public void handleMetaData(long var1, WrapperPlayServerEntityMetadata wrapperPlayServerEntityMetadata) {
      long var8 = var1;
      WrapperPlayServerEntityMetadata wrapperPlayServerEntityMetadata2 = wrapperPlayServerEntityMetadata;
      var8 = a ^ var8;
      long xorValue8 = var8 ^ 88420405111731L;

      ConfirmationProcessor confirmationProcessor6 = this.data.getConfirmationProcessor();
      final java.lang.Long var14Arg0____ = xorValue8;
      final java.lang.Runnable runnable5 = ((java.lang.Runnable) (() -> {
            long var4 = 0x157FC80DF459L;

            java.lang.Long var10005Arg0_ = null;
            final java.util.List entityMetadata2 = wrapperPlayServerEntityMetadata2.getEntityMetadata();
            final java.lang.Integer var10005Arg2_ = 0;
            var10005Arg0_ = var4;

            EntityData entityData = getIndex(var10005Arg0_, entityMetadata2, var10005Arg2_);
            if (entityData != null) {
               Object value = entityData.getValue();
               if (value instanceof Byte) {
                  byte var9;
                  boolean packetGliding2;
                  {
                     var9 = (Byte)value;
                     packetGliding2 = (((var9 & 128) == 128)
                     && this.data.getClientVersion().isNewerThanOrEquals(ClientVersion.V_1_9));
               }

                  this.packetGliding = packetGliding2;
                  this.Vulcan_Jv = (var9 & 16) == 16;
            }
         }

            if (ServerUtil.isHigherThan1_13()
            && this.data.getClientVersion().isNewerThanOrEquals(ClientVersion.V_1_9)) {
               List entityMetadata = wrapperPlayServerEntityMetadata2.getEntityMetadata();

               java.lang.Long var10004Arg0__ = null;
               final java.util.List entityMetadata3 = entityMetadata;
               final java.lang.Object var10004Arg2 = ServerUtil.isHigherThan1_17() ? 8 : 7;
               var10004Arg0__ = var4;

               EntityData index = getIndex(var10004Arg0__, entityMetadata3, (Integer)var10004Arg2);
               if (index != null && index.getValue() instanceof Byte) {
                  byte value2 = (Byte)index.getValue();
                  this.Vulcan_h = (value2 & 4) == 4;
            }
         }
      }));
      confirmationProcessor6.runAfterLatestConfirmation((long)(var14Arg0____), (java.lang.Runnable)(runnable5));
   }

   public static EntityData getIndex(long var0, List list, int var3) {
      for (EntityData entityData : ((java.lang.Iterable<EntityData>) (java.lang.Iterable<?>) list)) {
         if (entityData.getIndex() == var3) {
            return entityData;
         }
      }

      return null;
   }

   public PlayerData getData() {
      return this.data;
   }

   public boolean isSprinting() {
      return this.sprinting;
   }

   public boolean isSneaking() {
      return this.sneaking;
   }

   public boolean isSendingAction() {
      return this.sendingAction;
   }

   public boolean isPlacing() {
      return this.placing;
   }

   public boolean isDigging() {
      return this.digging;
   }

   public boolean isBlocking() {
      return this.blocking;
   }

   public boolean isSendingDig() {
      return this.sendingDig;
   }

   public boolean isTeleporting() {
      return this.teleporting;
   }

   public boolean isHasSpeed() {
      return this.hasSpeed;
   }

   public boolean isHasJumpBoost() {
      return this.hasJumpBoost;
   }

   public boolean isHasLevitation() {
      return this.hasLevitation;
   }

   public boolean isHasSlowFalling() {
      return this.hasSlowFalling;
   }

   public boolean isHasDolphinsGrace() {
      return this.hasDolphinsGrace;
   }

   public boolean isSitting() {
      return this.sitting;
   }

   public boolean isHasConduitsPower() {
      return this.hasConduitsPower;
   }

   public boolean isCrawling() {
      return this.crawling;
   }

   public boolean isHasSlowness() {
      return this.hasSlowness;
   }

   public boolean isWearingDepthStrider() {
      return this.wearingDepthStrider;
   }

   public boolean isWearingElytra() {
      return this.wearingElytra;
   }

   public boolean isBukkitGliding() {
      return this.bukkitGliding;
   }

   public boolean isPacketSwimming() {
      return this.packetSwimming;
   }

   public boolean isUpdateSwim() {
      return this.updateSwim;
   }

   public boolean method_e212465aa809() {
      return this.Vulcan_Fi;
   }

   public boolean isBridging() {
      return this.bridging;
   }

   public boolean method_ccbb08cd3b3d() {
      return this.Vulcan_n;
   }

   public boolean method_d7cbd65813c8() {
      return this.Vulcan_R;
   }

   public boolean method_74546ed9c1f6() {
      return this.Vulcan_Je;
   }

   public boolean method_ae9e1c718b83() {
      return this.Vulcan_J;
   }

   public boolean method_15e979a5ad00() {
      return this.Vulcan_Jz;
   }

   public boolean method_c25a68d47cdb() {
      return this.Vulcan_Fn;
   }

   public boolean method_e56a60eec665() {
      return this.Vulcan_Ff;
   }

   public boolean method_d10541bb2803() {
      return this.Vulcan_Jb;
   }

   public boolean isPacketGliding() {
      return this.packetGliding;
   }

   public boolean method_afaed3ece28f() {
      return this.Vulcan_Jv;
   }

   public boolean method_e10218415f2e() {
      return this.Vulcan_h;
   }

   public boolean method_43036f9cf215() {
      return this.Vulcan_m;
   }

   public double getGenericMovementSpeed() {
      return this.genericMovementSpeed;
   }

   public double method_b893f4b949d0() {
      return this.Vulcan_FP;
   }

   public double method_902a0a341853() {
      return this.Vulcan_FM;
   }

   public double method_a266db105403() {
      return this.Vulcan_N;
   }

   public double method_a2db6cf3bad6() {
      return this.Vulcan_Fa;
   }

   public double method_f6a073c96902() {
      return this.Vulcan_J8;
   }

   public double method_4f3d52a76248() {
      return this.Vulcan_C;
   }

   public LinkedList<Vector> method_df644af8b8e1() {
      return this.Vulcan_L;
   }

   public boolean isBerserking() {
      return this.berserking;
   }

   public int getLastBukkitDiggingTick() {
      return this.lastBukkitDiggingTick;
   }

   public int getLastDropItemTick() {
      return this.lastDropItemTick;
   }

   public int getLastDiggingTick() {
      return this.lastDiggingTick;
   }

   public int getSinceSprintingTicks() {
      return this.sinceSprintingTicks;
   }

   public int getPositionTicksExisted() {
      return this.positionTicksExisted;
   }

   public int getLastWindowClick() {
      return this.lastWindowClick;
   }

   public int getAmount() {
      return this.amount;
   }

   public int getLastAmount() {
      return this.lastAmount;
   }

   public int getSlot() {
      return this.slot;
   }

   public int getLastSlot() {
      return this.lastSlot;
   }

   public int getSinceTeleportTicks() {
      return this.sinceTeleportTicks;
   }

   public int getLastBedEnter() {
      return this.lastBedEnter;
   }

   public int getLastBedLeave() {
      return this.lastBedLeave;
   }

   public int getLastItemPickup() {
      return this.lastItemPickup;
   }

   public int getLastCancelledBreak() {
      return this.lastCancelledBreak;
   }

   public int getLastChorusFruitTeleport() {
      return this.lastChorusFruitTeleport;
   }

   public int getLastDamage() {
      return this.lastDamage;
   }

   public int getSinceDragonDamageTicks() {
      return this.sinceDragonDamageTicks;
   }

   public int getSprintingTicks() {
      return this.sprintingTicks;
   }

   public int getLastRespawn() {
      return this.lastRespawn;
   }

   public int getLastLowHealth() {
      return this.lastLowHealth;
   }

   public int getLastProjectileThrow() {
      return this.lastProjectileThrow;
   }

   public int getLastFishEvent() {
      return this.lastFishEvent;
   }

   public int getSinceFireDamageTicks() {
      return this.sinceFireDamageTicks;
   }

   public int getSinceAttackDamageTicks() {
      return this.sinceAttackDamageTicks;
   }

   public int getSinceFallDamageTicks() {
      return this.sinceFallDamageTicks;
   }

   public int getSinceMagicDamageTicks() {
      return this.sinceMagicDamageTicks;
   }

   public int getSincePoisonDamageTicks() {
      return this.sincePoisonDamageTicks;
   }

   public int getSinceContactDamageTicks() {
      return this.sinceContactDamageTicks;
   }

   public int getSinceProjectileDamageTicks() {
      return this.sinceProjectileDamageTicks;
   }

   public int getLastLavaDamage() {
      return this.lastLavaDamage;
   }

   public int getSinceLavaDamageTicks() {
      return this.sinceLavaDamageTicks;
   }

   public int getSinceBucketEmptyTicks() {
      return this.sinceBucketEmptyTicks;
   }

   public int getSinceBlockPlaceTicks() {
      return this.sinceBlockPlaceTicks;
   }

   public int getSinceClimbablePlaceTicks() {
      return this.sinceClimbablePlaceTicks;
   }

   public int getSinceSlimePlaceTicks() {
      return this.sinceSlimePlaceTicks;
   }

   public int getSinceCancelledPlaceTicks() {
      return this.sinceCancelledPlaceTicks;
   }

   public int getSinceWorldChangeTicks() {
      return this.sinceWorldChangeTicks;
   }

   public int getSinceRessurectTicks() {
      return this.sinceRessurectTicks;
   }

   public int getSinceBukkitTeleportTicks() {
      return this.sinceBukkitTeleportTicks;
   }

   public int getSinceDeathTicks() {
      return this.sinceDeathTicks;
   }

   public int getSinceNonFallDamageTicks() {
      return this.sinceNonFallDamageTicks;
   }

   public int getSinceIronGolemDamageTicks() {
      return this.sinceIronGolemDamageTicks;
   }

   public int getLastScaffoldPlaceX() {
      return this.lastScaffoldPlaceX;
   }

   public int getLastScaffoldPlaceY() {
      return this.lastScaffoldPlaceY;
   }

   public int getLastScaffoldPlaceZ() {
      return this.lastScaffoldPlaceZ;
   }

   public int getSinceBerserkTicks() {
      return this.sinceBerserkTicks;
   }

   public int getSinceCrackshotDamageTicks() {
      return this.sinceCrackshotDamageTicks;
   }

   public int getSinceGlassBottleFillTicks() {
      return this.sinceGlassBottleFillTicks;
   }

   public int getSinceFireballDamageTicks() {
      return this.sinceFireballDamageTicks;
   }

   public int getSpeedAmplifier() {
      return this.speedAmplifier;
   }

   public int getJumpBoostAmplifier() {
      return this.jumpBoostAmplifier;
   }

   public int getLevitationAmplifier() {
      return this.levitationAmplifier;
   }

   public int getSlowFallingAmplifier() {
      return this.slowFallingAmplifier;
   }

   public int getDolphinsGraceAmplifier() {
      return this.dolphinsGraceAmplifier;
   }

   public int getSinceChorusFruitTeleportTicks() {
      return this.sinceChorusFruitTeleportTicks;
   }

   public int getSinceWebPlaceTicks() {
      return this.sinceWebPlaceTicks;
   }

   public int getSinceEnderPearlTicks() {
      return this.sinceEnderPearlTicks;
   }

   public int getSinceBukkitVelocityTicks() {
      return this.sinceBukkitVelocityTicks;
   }

   public int getSinceDamageTicks() {
      return this.sinceDamageTicks;
   }

   public int getSinceIcePlaceTicks() {
      return this.sinceIcePlaceTicks;
   }

   public int getSinceBlockBreakTicks() {
      return this.sinceBlockBreakTicks;
   }

   public int getTicksExisted() {
      return this.ticksExisted;
   }

   public int getSinceHoglinDamageTicks() {
      return this.sinceHoglinDamageTicks;
   }

   public int getSinceAbilitiesTicks() {
      return this.sinceAbilitiesTicks;
   }

   public int getSincePushTicks() {
      return this.sincePushTicks;
   }

   public int getSinceMythicMobTicks() {
      return this.sinceMythicMobTicks;
   }

   public int getSinceCancelledMoveTicks() {
      return this.sinceCancelledMoveTicks;
   }

   public int getSinceRavagerDamageTicks() {
      return this.sinceRavagerDamageTicks;
   }

   public int getSinceWitherDamageTicks() {
      return this.sinceWitherDamageTicks;
   }

   public int getSinceCrystalDamageTicks() {
      return this.sinceCrystalDamageTicks;
   }

   public int getSinceSuffociationDamageTicks() {
      return this.sinceSuffociationDamageTicks;
   }

   public int getSinceStupidBucketEmptyTicks() {
      return this.sinceStupidBucketEmptyTicks;
   }

   public int getSinceNetherrackBreakTicks() {
      return this.sinceNetherrackBreakTicks;
   }

   public int getSinceBowBoostTicks() {
      return this.sinceBowBoostTicks;
   }

   public int method_1ce402f9f012() {
      return this.Vulcan_E;
   }

   public int method_ce52dff5259f() {
      return this.Vulcan_FE;
   }

   public int method_d9c87e547811() {
      return this.Vulcan_Jj;
   }

   public int method_63922237cd48() {
      return this.Vulcan_g;
   }

   public int method_b70c74d6b0b9() {
      return this.Vulcan_G;
   }

   public int method_4f4cbdfa69f6() {
      return this.Vulcan_Fy;
   }

   public int method_3884451ff7e2() {
      return this.Vulcan_FK;
   }

   public int method_3791941251f1() {
      return this.Vulcan_B;
   }

   public int method_7f3bfe6a3e3c() {
      return this.Vulcan_Jo;
   }

   public int getTicksSincePacketGliding() {
      return this.ticksSincePacketGliding;
   }

   public int method_bdd9fb3f0a0c() {
      return this.Vulcan_JP;
   }

   public double getLastAbortX() {
      return this.lastAbortX;
   }

   public double getLastAbortZ() {
      return this.lastAbortZ;
   }

   public double getDistanceFromLastAbort() {
      return this.distanceFromLastAbort;
   }

   public double getLastBreakX() {
      return this.lastBreakX;
   }

   public double getLastBreakY() {
      return this.lastBreakY;
   }

   public double getLastBreakZ() {
      return this.lastBreakZ;
   }

   public double getDistanceFromLastBreak() {
      return this.distanceFromLastBreak;
   }

   public double getHealth() {
      return this.health;
   }

   public double getDistanceFromLastScaffoldPlace() {
      return this.distanceFromLastScaffoldPlace;
   }

   public double getLastTeleportX() {
      return this.lastTeleportX;
   }

   public double getLastTeleportY() {
      return this.lastTeleportY;
   }

   public double getLastTeleportZ() {
      return this.lastTeleportZ;
   }

   public double getDistanceFromLastTeleport() {
      return this.distanceFromLastTeleport;
   }

   public double getLastGlidingDeltaXZ() {
      return this.lastGlidingDeltaXZ;
   }

   public long getLastStartDestroy() {
      return this.lastStartDestroy;
   }

   public long getLastStopDestroy() {
      return this.lastStopDestroy;
   }

   public long getLastAbort() {
      return this.lastAbort;
   }

   public GameMode getGameMode() {
      return this.gameMode;
   }

   public ItemStack getHelmet() {
      return this.helmet;
   }

   public ItemStack getChestplate() {
      return this.chestplate;
   }

   public ItemStack getLeggings() {
      return this.leggings;
   }

   public ItemStack getBoots() {
      return this.boots;
   }

   public ItemStack getItemInMainHand() {
      return this.itemInMainHand;
   }

   public ItemStack getItemInOffHand() {
      return this.itemInOffHand;
   }

   public long method_0c126507de0a() {
      return this.Vulcan_F7;
   }

   public long method_8d069e7b1a83() {
      return this.Vulcan_Z;
   }

   public EvictingList getTeleports() {
      return this.teleports;
   }

   public void setSprinting(boolean sprinting) {
      this.sprinting = sprinting;
   }

   public void setSneaking(boolean sneaking) {
      this.sneaking = sneaking;
   }

   public void setSendingAction(boolean sendingAction) {
      this.sendingAction = sendingAction;
   }

   public void setPlacing(boolean placing) {
      this.placing = placing;
   }

   public void setDigging(boolean digging) {
      this.digging = digging;
   }

   public void setBlocking(boolean blocking) {
      this.blocking = blocking;
   }

   public void setSendingDig(boolean sendingDig) {
      this.sendingDig = sendingDig;
   }

   public void setTeleporting(boolean teleporting) {
      this.teleporting = teleporting;
   }

   public void setHasSpeed(boolean hasSpeed) {
      this.hasSpeed = hasSpeed;
   }

   public void setHasJumpBoost(boolean hasJumpBoost) {
      this.hasJumpBoost = hasJumpBoost;
   }

   public void setHasLevitation(boolean hasLevitation) {
      this.hasLevitation = hasLevitation;
   }

   public void setHasSlowFalling(boolean hasSlowFalling) {
      this.hasSlowFalling = hasSlowFalling;
   }

   public void setHasDolphinsGrace(boolean hasDolphinsGrace) {
      this.hasDolphinsGrace = hasDolphinsGrace;
   }

   public void setSitting(boolean sitting) {
      this.sitting = sitting;
   }

   public void setHasConduitsPower(boolean hasConduitsPower) {
      this.hasConduitsPower = hasConduitsPower;
   }

   public void setCrawling(boolean crawling) {
      this.crawling = crawling;
   }

   public void setHasSlowness(boolean hasSlowness) {
      this.hasSlowness = hasSlowness;
   }

   public void setWearingDepthStrider(boolean wearingDepthStrider) {
      this.wearingDepthStrider = wearingDepthStrider;
   }

   public void setWearingElytra(boolean wearingElytra) {
      this.wearingElytra = wearingElytra;
   }

   public void setBukkitGliding(boolean bukkitGliding) {
      this.bukkitGliding = bukkitGliding;
   }

   public void setPacketSwimming(boolean packetSwimming) {
      this.packetSwimming = packetSwimming;
   }

   public void setUpdateSwim(boolean updateSwim) {
      this.updateSwim = updateSwim;
   }

   public void method_0d39c1151111(boolean var1) {
      this.Vulcan_Fi = var1;
   }

   public void setBridging(boolean bridging) {
      this.bridging = bridging;
   }

   public void method_bada8d4d4918(boolean var1) {
      this.Vulcan_n = var1;
   }

   public void method_ba51f3029a22(boolean var1) {
      this.Vulcan_R = var1;
   }

   public void method_c12f9b1db1d5(boolean var1) {
      this.Vulcan_Je = var1;
   }

   public void method_98d05d341c3b(boolean var1) {
      this.Vulcan_J = var1;
   }

   public void method_047b6d201701(boolean var1) {
      this.Vulcan_Jz = var1;
   }

   public void method_a3d397ef3c34(boolean var1) {
      this.Vulcan_Fn = var1;
   }

   public void method_2e9495423dc4(boolean var1) {
      this.Vulcan_Ff = var1;
   }

   public void method_7e0a6ae931a3(boolean var1) {
      this.Vulcan_Jb = var1;
   }

   public void method_02770f516353(boolean packetGliding) {
      this.packetGliding = packetGliding;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public void setPacketGliding(boolean packetGliding) {
      method_02770f516353(packetGliding);
   }

   public void method_8a7243aa1bdb(boolean var1) {
      this.Vulcan_Jv = var1;
   }

   public void method_f0d060076202(boolean var1) {
      this.Vulcan_h = var1;
   }

   public void method_12edca2bcf15(boolean var1) {
      this.Vulcan_m = var1;
   }

   public void setGenericMovementSpeed(double genericMovementSpeed) {
      this.genericMovementSpeed = genericMovementSpeed;
   }

   public void method_bc1f8c351c84(double var1) {
      this.Vulcan_FP = var1;
   }

   public void method_0664709dfd39(double var1) {
      this.Vulcan_FM = var1;
   }

   public void method_74b360f9b018(double var1) {
      this.Vulcan_N = var1;
   }

   public void method_92a421e2a44e(double var1) {
      this.Vulcan_Fa = var1;
   }

   public void method_d85c54730c0f(double var1) {
      this.Vulcan_J8 = var1;
   }

   public void method_810d82673540(double var1) {
      this.Vulcan_C = var1;
   }

   public void setLastBukkitDiggingTick(int lastBukkitDiggingTick) {
      this.lastBukkitDiggingTick = lastBukkitDiggingTick;
   }

   public void setLastDropItemTick(int lastDropItemTick) {
      this.lastDropItemTick = lastDropItemTick;
   }

   public void setLastDiggingTick(int lastDiggingTick) {
      this.lastDiggingTick = lastDiggingTick;
   }

   public void setSinceSprintingTicks(int sinceSprintingTicks) {
      this.sinceSprintingTicks = sinceSprintingTicks;
   }

   public void setPositionTicksExisted(int positionTicksExisted) {
      this.positionTicksExisted = positionTicksExisted;
   }

   public void setLastWindowClick(int lastWindowClick) {
      this.lastWindowClick = lastWindowClick;
   }

   public void setAmount(int amount) {
      this.amount = amount;
   }

   public void setLastAmount(int lastAmount) {
      this.lastAmount = lastAmount;
   }

   public void setSlot(int slot) {
      this.slot = slot;
   }

   public void setLastSlot(int lastSlot) {
      this.lastSlot = lastSlot;
   }

   public void setSinceTeleportTicks(int sinceTeleportTicks) {
      this.sinceTeleportTicks = sinceTeleportTicks;
   }

   public void setLastBedEnter(int lastBedEnter) {
      this.lastBedEnter = lastBedEnter;
   }

   public void setLastBedLeave(int lastBedLeave) {
      this.lastBedLeave = lastBedLeave;
   }

   public void setLastItemPickup(int lastItemPickup) {
      this.lastItemPickup = lastItemPickup;
   }

   public void setLastCancelledBreak(int lastCancelledBreak) {
      this.lastCancelledBreak = lastCancelledBreak;
   }

   public void setLastChorusFruitTeleport(int lastChorusFruitTeleport) {
      this.lastChorusFruitTeleport = lastChorusFruitTeleport;
   }

   public void setLastDamage(int lastDamage) {
      this.lastDamage = lastDamage;
   }

   public void setSinceDragonDamageTicks(int sinceDragonDamageTicks) {
      this.sinceDragonDamageTicks = sinceDragonDamageTicks;
   }

   public void setSprintingTicks(int sprintingTicks) {
      this.sprintingTicks = sprintingTicks;
   }

   public void setLastRespawn(int lastRespawn) {
      this.lastRespawn = lastRespawn;
   }

   public void setLastLowHealth(int lastLowHealth) {
      this.lastLowHealth = lastLowHealth;
   }

   public void setLastProjectileThrow(int lastProjectileThrow) {
      this.lastProjectileThrow = lastProjectileThrow;
   }

   public void setLastFishEvent(int lastFishEvent) {
      this.lastFishEvent = lastFishEvent;
   }

   public void setSinceFireDamageTicks(int sinceFireDamageTicks) {
      this.sinceFireDamageTicks = sinceFireDamageTicks;
   }

   public void setSinceAttackDamageTicks(int sinceAttackDamageTicks) {
      this.sinceAttackDamageTicks = sinceAttackDamageTicks;
   }

   public void setSinceFallDamageTicks(int sinceFallDamageTicks) {
      this.sinceFallDamageTicks = sinceFallDamageTicks;
   }

   public void setSinceMagicDamageTicks(int sinceMagicDamageTicks) {
      this.sinceMagicDamageTicks = sinceMagicDamageTicks;
   }

   public void setSincePoisonDamageTicks(int sincePoisonDamageTicks) {
      this.sincePoisonDamageTicks = sincePoisonDamageTicks;
   }

   public void setSinceContactDamageTicks(int sinceContactDamageTicks) {
      this.sinceContactDamageTicks = sinceContactDamageTicks;
   }

   public void setSinceProjectileDamageTicks(int sinceProjectileDamageTicks) {
      this.sinceProjectileDamageTicks = sinceProjectileDamageTicks;
   }

   public void setLastLavaDamage(int lastLavaDamage) {
      this.lastLavaDamage = lastLavaDamage;
   }

   public void setSinceLavaDamageTicks(int sinceLavaDamageTicks) {
      this.sinceLavaDamageTicks = sinceLavaDamageTicks;
   }

   public void setSinceBucketEmptyTicks(int sinceBucketEmptyTicks) {
      this.sinceBucketEmptyTicks = sinceBucketEmptyTicks;
   }

   public void setSinceBlockPlaceTicks(int sinceBlockPlaceTicks) {
      this.sinceBlockPlaceTicks = sinceBlockPlaceTicks;
   }

   public void setSinceClimbablePlaceTicks(int sinceClimbablePlaceTicks) {
      this.sinceClimbablePlaceTicks = sinceClimbablePlaceTicks;
   }

   public void setSinceSlimePlaceTicks(int sinceSlimePlaceTicks) {
      this.sinceSlimePlaceTicks = sinceSlimePlaceTicks;
   }

   public void setSinceCancelledPlaceTicks(int sinceCancelledPlaceTicks) {
      this.sinceCancelledPlaceTicks = sinceCancelledPlaceTicks;
   }

   public void setSinceWorldChangeTicks(int sinceWorldChangeTicks) {
      this.sinceWorldChangeTicks = sinceWorldChangeTicks;
   }

   public void setSinceRessurectTicks(int sinceRessurectTicks) {
      this.sinceRessurectTicks = sinceRessurectTicks;
   }

   public void setSinceBukkitTeleportTicks(int sinceBukkitTeleportTicks) {
      this.sinceBukkitTeleportTicks = sinceBukkitTeleportTicks;
   }

   public void setSinceDeathTicks(int sinceDeathTicks) {
      this.sinceDeathTicks = sinceDeathTicks;
   }

   public void setSinceNonFallDamageTicks(int sinceNonFallDamageTicks) {
      this.sinceNonFallDamageTicks = sinceNonFallDamageTicks;
   }

   public void setSinceIronGolemDamageTicks(int sinceIronGolemDamageTicks) {
      this.sinceIronGolemDamageTicks = sinceIronGolemDamageTicks;
   }

   public void setLastScaffoldPlaceX(int lastScaffoldPlaceX) {
      this.lastScaffoldPlaceX = lastScaffoldPlaceX;
   }

   public void setLastScaffoldPlaceY(int lastScaffoldPlaceY) {
      this.lastScaffoldPlaceY = lastScaffoldPlaceY;
   }

   public void setLastScaffoldPlaceZ(int lastScaffoldPlaceZ) {
      this.lastScaffoldPlaceZ = lastScaffoldPlaceZ;
   }

   public void setSinceBerserkTicks(int sinceBerserkTicks) {
      this.sinceBerserkTicks = sinceBerserkTicks;
   }

   public void setSinceCrackshotDamageTicks(int sinceCrackshotDamageTicks) {
      this.sinceCrackshotDamageTicks = sinceCrackshotDamageTicks;
   }

   public void setSinceGlassBottleFillTicks(int sinceGlassBottleFillTicks) {
      this.sinceGlassBottleFillTicks = sinceGlassBottleFillTicks;
   }

   public void setSinceFireballDamageTicks(int sinceFireballDamageTicks) {
      this.sinceFireballDamageTicks = sinceFireballDamageTicks;
   }

   public void setSpeedAmplifier(int speedAmplifier) {
      this.speedAmplifier = speedAmplifier;
   }

   public void setJumpBoostAmplifier(int jumpBoostAmplifier) {
      this.jumpBoostAmplifier = jumpBoostAmplifier;
   }

   public void setLevitationAmplifier(int levitationAmplifier) {
      this.levitationAmplifier = levitationAmplifier;
   }

   public void setSlowFallingAmplifier(int slowFallingAmplifier) {
      this.slowFallingAmplifier = slowFallingAmplifier;
   }

   public void setDolphinsGraceAmplifier(int dolphinsGraceAmplifier) {
      this.dolphinsGraceAmplifier = dolphinsGraceAmplifier;
   }

   public void setSinceChorusFruitTeleportTicks(int sinceChorusFruitTeleportTicks) {
      this.sinceChorusFruitTeleportTicks = sinceChorusFruitTeleportTicks;
   }

   public void setSinceWebPlaceTicks(int sinceWebPlaceTicks) {
      this.sinceWebPlaceTicks = sinceWebPlaceTicks;
   }

   public void setSinceEnderPearlTicks(int sinceEnderPearlTicks) {
      this.sinceEnderPearlTicks = sinceEnderPearlTicks;
   }

   public void setSinceBukkitVelocityTicks(int sinceBukkitVelocityTicks) {
      this.sinceBukkitVelocityTicks = sinceBukkitVelocityTicks;
   }

   public void setSinceDamageTicks(int sinceDamageTicks) {
      this.sinceDamageTicks = sinceDamageTicks;
   }

   public void setSinceIcePlaceTicks(int sinceIcePlaceTicks) {
      this.sinceIcePlaceTicks = sinceIcePlaceTicks;
   }

   public void setSinceBlockBreakTicks(int sinceBlockBreakTicks) {
      this.sinceBlockBreakTicks = sinceBlockBreakTicks;
   }

   public void setTicksExisted(int ticksExisted) {
      this.ticksExisted = ticksExisted;
   }

   public void setSinceHoglinDamageTicks(int sinceHoglinDamageTicks) {
      this.sinceHoglinDamageTicks = sinceHoglinDamageTicks;
   }

   public void setSinceAbilitiesTicks(int sinceAbilitiesTicks) {
      this.sinceAbilitiesTicks = sinceAbilitiesTicks;
   }

   public void setSincePushTicks(int sincePushTicks) {
      this.sincePushTicks = sincePushTicks;
   }

   public void setSinceMythicMobTicks(int sinceMythicMobTicks) {
      this.sinceMythicMobTicks = sinceMythicMobTicks;
   }

   public void setSinceCancelledMoveTicks(int sinceCancelledMoveTicks) {
      this.sinceCancelledMoveTicks = sinceCancelledMoveTicks;
   }

   public void setSinceRavagerDamageTicks(int sinceRavagerDamageTicks) {
      this.sinceRavagerDamageTicks = sinceRavagerDamageTicks;
   }

   public void setSinceWitherDamageTicks(int sinceWitherDamageTicks) {
      this.sinceWitherDamageTicks = sinceWitherDamageTicks;
   }

   public void setSinceCrystalDamageTicks(int sinceCrystalDamageTicks) {
      this.sinceCrystalDamageTicks = sinceCrystalDamageTicks;
   }

   public void setSinceSuffociationDamageTicks(int sinceSuffociationDamageTicks) {
      this.sinceSuffociationDamageTicks = sinceSuffociationDamageTicks;
   }

   public void setSinceStupidBucketEmptyTicks(int sinceStupidBucketEmptyTicks) {
      this.sinceStupidBucketEmptyTicks = sinceStupidBucketEmptyTicks;
   }

   public void setSinceNetherrackBreakTicks(int sinceNetherrackBreakTicks) {
      this.sinceNetherrackBreakTicks = sinceNetherrackBreakTicks;
   }

   public void setSinceBowBoostTicks(int sinceBowBoostTicks) {
      this.sinceBowBoostTicks = sinceBowBoostTicks;
   }

   public void method_268c598e7883(int var1) {
      this.Vulcan_E = var1;
   }

   public void method_e06d0f90c5c6(int var1) {
      this.Vulcan_FE = var1;
   }

   public void method_0be4f3fdc565(int var1) {
      this.Vulcan_Jj = var1;
   }

   public void method_4a228649428d(int var1) {
      this.Vulcan_g = var1;
   }

   public void method_fec6da444384(int var1) {
      this.Vulcan_G = var1;
   }

   public void method_8983566b14a7(int var1) {
      this.Vulcan_Fy = var1;
   }

   public void method_c0c4d75993d7(int var1) {
      this.Vulcan_FK = var1;
   }

   public void method_5f17fa06096e(int var1) {
      this.Vulcan_B = var1;
   }

   public void method_97c67c7733d9(int var1) {
      this.Vulcan_Jo = var1;
   }

   public void method_94294f768411(int ticksSincePacketGliding) {
      this.ticksSincePacketGliding = ticksSincePacketGliding;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public void setTicksSincePacketGliding(int ticksSincePacketGliding) {
      method_94294f768411(ticksSincePacketGliding);
   }

   public void method_aa1ca376e087(int var1) {
      this.Vulcan_JP = var1;
   }

   public void setLastAbortX(double lastAbortX) {
      this.lastAbortX = lastAbortX;
   }

   public void setLastAbortZ(double lastAbortZ) {
      this.lastAbortZ = lastAbortZ;
   }

   public void setDistanceFromLastAbort(double distanceFromLastAbort) {
      this.distanceFromLastAbort = distanceFromLastAbort;
   }

   public void setLastBreakX(double lastBreakX) {
      this.lastBreakX = lastBreakX;
   }

   public void setLastBreakY(double lastBreakY) {
      this.lastBreakY = lastBreakY;
   }

   public void setLastBreakZ(double lastBreakZ) {
      this.lastBreakZ = lastBreakZ;
   }

   public void setDistanceFromLastBreak(double distanceFromLastBreak) {
      this.distanceFromLastBreak = distanceFromLastBreak;
   }

   public void setHealth(double health) {
      this.health = health;
   }

   public void setDistanceFromLastScaffoldPlace(double distanceFromLastScaffoldPlace) {
      this.distanceFromLastScaffoldPlace = distanceFromLastScaffoldPlace;
   }

   public void setLastTeleportX(double lastTeleportX) {
      this.lastTeleportX = lastTeleportX;
   }

   public void setLastTeleportY(double lastTeleportY) {
      this.lastTeleportY = lastTeleportY;
   }

   public void setLastTeleportZ(double lastTeleportZ) {
      this.lastTeleportZ = lastTeleportZ;
   }

   public void setDistanceFromLastTeleport(double distanceFromLastTeleport) {
      this.distanceFromLastTeleport = distanceFromLastTeleport;
   }

   public void setLastGlidingDeltaXZ(double lastGlidingDeltaXZ) {
      this.lastGlidingDeltaXZ = lastGlidingDeltaXZ;
   }

   public void setLastStartDestroy(long lastStartDestroy) {
      this.lastStartDestroy = lastStartDestroy;
   }

   public void setLastStopDestroy(long lastStopDestroy) {
      this.lastStopDestroy = lastStopDestroy;
   }

   public void setLastAbort(long lastAbort) {
      this.lastAbort = lastAbort;
   }

   public void setGameMode(GameMode gameMode2) {
      this.gameMode = gameMode2;
   }

   public void setHelmet(ItemStack itemStack) {
      this.helmet = itemStack;
   }

   public void setChestplate(ItemStack itemStack) {
      this.chestplate = itemStack;
   }

   public void setLeggings(ItemStack itemStack) {
      this.leggings = itemStack;
   }

   public void setBoots(ItemStack itemStack) {
      this.boots = itemStack;
   }

   public void setItemInMainHand(ItemStack itemStack) {
      this.itemInMainHand = itemStack;
   }

   public void setItemInOffHand(ItemStack itemStack) {
      this.itemInOffHand = itemStack;
   }

   public void method_5c61d2c2b998(long var1) {
      this.Vulcan_F7 = var1;
   }

   public void method_4a905f21046a(long var1) {
      this.Vulcan_Z = var1;
   }

   public void setBerserking(boolean berserking) {
      this.berserking = berserking;
   }

   public static void setActionProcessorControlState(String[] stringArray) {
      Vulcan_S = stringArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_6a694951ca69(String[] stringArray) {
      setActionProcessorControlState(stringArray);
   }

   public static String[] getActionProcessorControlState() {
      return Vulcan_S;
   }

   // Legacy entry retained for reflective and external callers.
   public static String[] method_55ca42fdc892() {
      return getActionProcessorControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
