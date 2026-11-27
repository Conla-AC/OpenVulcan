package me.frep.vulcan.spigot.data.processor;
import me.frep.vulcan.spigot.MovementFrame;
import me.frep.vulcan.spigot.ConfirmationProcessor;
import me.frep.vulcan.spigot.SchedulerUtil;
import me.frep.vulcan.spigot.Vulcan;

import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.protocol.player.DiggingAction;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerDigging;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerFlying;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientVehicleMove;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerAbilities;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.logging.Level;
import java.util.logging.Logger;
import me.frep.vulcan.api.event.VulcanGhostBlockEvent;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import me.frep.vulcan.spigot.alert.AlertManager;
import me.frep.vulcan.spigot.tick.TickManager;
import me.frep.vulcan.spigot.util.MathUtil;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.WeatherType;
import org.bukkit.World;
import org.bukkit.WorldBorder;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Boat;
import org.bukkit.entity.EnderDragon;
import org.bukkit.entity.EnderDragonPart;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Firework;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;
import org.bukkit.util.NumberConversions;
import me.frep.vulcan.spigot.exempt.ExemptProcessor;
import me.frep.vulcan.spigot.util.BlockUtil;
import me.frep.vulcan.spigot.util.ColorUtil;
import me.frep.vulcan.spigot.util.EntityUtil;
import me.frep.vulcan.spigot.util.PlayerUtil;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.util.StreamUtil;

public class PositionProcessor {
   private final PlayerData data;
   private boolean nearFence;
   private boolean nearLiquid;
   private boolean nearSlime;
   private boolean nearSoulSand;
   private boolean nearClimbable;
   private boolean nearWeb;
   private boolean nearLilyPad;
   private boolean nearDaylightSensor;
   private boolean nearBrewingStand;
   private boolean nearWall;
   private boolean nearStair;
   private boolean nearSlab;
   private boolean nearHoney;
   private boolean nearScaffolding;
   private boolean nearTrapdoor;
   private boolean nearSkull;
   private boolean nearPortalFrame;
   private boolean nearCampfire;
   private boolean nearSweetBerries;
   private boolean nearShulkerBox;
   private boolean vehicleNearBubbleColumn;
   private boolean nearSnow;
   private boolean nearAnvil;
   private boolean nearEndRod;
   private boolean nearChain;
   private boolean nearPiston;
   private boolean nearDoor;
   private boolean touchingAir;
   private boolean nearCauldron;
   private boolean nearLava;
   private boolean nearHopper;
   private boolean nearFenceGate;
   private boolean nearFlowerPot;
   private boolean onClimbable;
   private boolean inWeb;
   private boolean inBubbleColumn;
   private boolean fullySubmerged;
   private boolean inLiquid;
   private boolean collidingVertically;
   private boolean nearKelp;
   private boolean fullyStuck;
   private boolean partiallyStuck;
   private boolean onIce;
   private boolean clientOnGround;
   private boolean mathematicallyOnGround;
   private boolean nearShulker;
   private boolean nearBoat;
   private boolean nearBell;
   private boolean nearBed;
   private boolean nearCarpet;
   private boolean nearLectern;
   private boolean nearTurtleEgg;
   private boolean nearSeaPickle;
   private boolean nearIce;
   private boolean nearConduit;
   private boolean collidingHorizontally;
   private boolean nearRepeater;
   private boolean nearSolid;
   private boolean nearPane;
   private boolean vehicleNearIce;
   private boolean vehicleNearLiquid;
   private boolean vehicleNearSlime;
   private boolean vehicleInAir;
   private boolean moving;
   private boolean nearFrostedIce;
   private boolean nearBubbleColumn;
   private boolean nearFarmland;
   private boolean lastClientOnGround;
   private boolean allowFlight;
   private boolean nearSeaGrass;
   private boolean nearChest;
   private boolean vehicleNearPiston;
   private boolean nearCake;
   private boolean vehicleNearBed;
   private boolean nearAmethyst;
   private boolean nearDripstone;
   private boolean nearPowderSnow;
   private boolean setbackGround;
   private boolean collidingEntity;
   private boolean lastLastClientOnGround;
   private boolean vehicleNearEntity;
   private boolean nearPath;
   private boolean nearLantern;
   private boolean nearBorder;
   private boolean nearRail;
   private boolean Vulcan_r1;
   private boolean nearSign;
   private boolean nearBamboo;
   private boolean nearPressurePlate;
   private boolean fuckedPosition;
   private boolean nearEnchantmentTable;
   private boolean Vulcan_z4;
   private boolean Vulcan_ZV;
   private boolean Vulcan_Zv;
   private boolean onLiquid;
   private boolean Vulcan_m;
   private boolean Vulcan_zk;
   private boolean Vulcan_z6;
   private boolean Vulcan_rO;
   private boolean Vulcan_zC;
   private boolean position;
   private boolean Vulcan_zn;
   private boolean Vulcan_U;
   private boolean Vulcan_d;
   private boolean Vulcan_v;
   private boolean Vulcan_g;
   private boolean Vulcan_A;
   private Location from;
   private Location to;
   private final Map queuedAbilities = new HashMap();
   public boolean frozen;
   public List nearbyEntities;
   private Material blockBelow;
   private Material blockBelow2;
   private Material blockBelow3;
   private List<Material> nearbyBlocks;
   private List blocksBelow;
   private List blocksAbove;
   private List blocksAround;
   private List glitchedBlocksAbove;
   public List<Material> nearbyBlocksModern;
   public List<Material> vehicleBlocks;
   public List blocksUnderModern;
   public Material blockBelowModern;
   public Material blockBelow2Modern;
   public Material blockBelow3Modern;
   private double x;
   private double y;
   private double z;
   private double lastX;
   private double lastY;
   private double lastZ;
   private double deltaX;
   private double deltaY;
   private double deltaZ;
   private double deltaXZ;
   private double deltaXYZ;
   private double lastDeltaX;
   private double lastDeltaZ;
   private double lastDeltaY;
   private double lastDeltaXZ;
   private double Vulcan_z9;
   private double vehicleX;
   private double vehicleY;
   private double vehicleZ;
   private double lastVehicleX;
   private double lastVehicleY;
   private double lastVehicleZ;
   private double lastVehicleDeltaX;
   private double lastVehicleDeltaY;
   private double lastVehicleDeltaZ;
   private double vehicleDeltaX;
   private double vehicleDeltaY;
   private double vehicleDeltaZ;
   private double vehicleDeltaXZ;
   private double lastOnGroundX;
   private double lastOnGroundY;
   private double lastOnGroundZ;
   private double setbackX;
   private double setbackY;
   private double setbackZ;
   private double ghostBlockBuffer;
   private double lastLegitX;
   private double lastLegitY;
   private double lastLegitZ;
   private double lastLastX;
   private double lastLastY;
   private double lastLastZ;
   private double firstJoinX;
   private double firstJoinY;
   private double firstJoinZ;
   private double unloadedChunkBuffer;
   private double lastGlidingDeltaXZ;
   private int sinceVehicleTicks = 100;
   private int sinceFlyingTicks = 100;
   private int sinceTrapdoorTicks = 100;
   private int clientAirTicks;
   private int clientGroundTicks;
   private int Vulcan_rQ = 1000;
   private int sinceSwimmingTicks = 100;
   private int sinceRiptideTicks = 200;
   private int sinceGlidingTicks = 100;
   private int sinceIceTicks;
   private int sinceDolphinsGraceTicks = 100;
   private int sinceLevitationTicks = 100;
   private int sinceBubbleColumnTicks = 100;
   private int glidingTicks;
   private int sinceSlowFallingTicks = 100;
   private int serverAirTicks;
   private int serverGroundTicks;
   private int sinceWebTicks = 100;
   private int sinceLiquidTicks = 100;
   private int climbableTicks;
   private int sinceJumpBoostTicks = 100;
   private int sinceNearSlimeTicks = 100;
   private int sinceHoneyTicks = 100;
   private int sinceCollidingVerticallyTicks = 100;
   private int sinceNearFenceTicks = 100;
   private int sinceSoulSpeedTicks = 100;
   private int sinceNearBedTicks = 100;
   private int lastPulledByFishingRod;
   private int vehicleTicks;
   private int sinceFireworkTicks = 200;
   private int sinceNearIceTicks = 100;
   private int sinceNearPistonTicks = 100;
   private int lastWaterLogged;
   private int sinceSpeedTicks = 100;
   private int lastAttributeModifier;
   private int sinceAroundSlimeTicks = 500;
   private int sinceAroundPistonTicks = 500;
   private int sinceVehicleNearIceTicks = 500;
   private int sinceVehicleNearLiquidTicks = 150;
   private int sinceVehicleNearSlimeTicks = 150;
   private int sinceVehicleNearBubbleColumnTicks = 150;
   private int blockX;
   private int blockY;
   private int blockZ;
   private int sinceNearFrostedIceTicks;
   private int sinceNearScaffoldingTicks = 100;
   private int ticksSinceGhostBlockSetback = 500;
   private int lastServerAbilities;
   private int vehicleAirTicks;
   private int sinceNearShulkerBoxTicks = 100;
   private int sinceElytraTicks = 100;
   private int lastGhostBlockSetback;
   private int sinceNearFarmlandTicks = 100;
   private int sinceNearStairTicks;
   private int sinceNearSlabTicks;
   private int sinceEntityCollisionTicks = 100;
   private int sinceVehicleNearPistonTicks = 100;
   private int sinceFishingRodTicks = 1000;
   private int sinceAttributeModifierTicks = 100;
   private int sinceHighFlySpeedTicks = 200;
   private int sinceAroundSlabTicks = 100;
   private int sinceVehicleNearBedTicks = 1000;
   private int sinceWaterLogTicks = 1000;
   private int sinceGroundSpeedFailTicks = 1000;
   private int sinceNearClimbableTicks = 1000;
   private int boatsAround = 0;
   private int sinceSetbackTicks = 1000;
   private int sinceCollidingHorizontallyTicks = 100;
   private int sinceFlagTicks = 1000;
   private int sinceFuckingEntityTicks = 100;
   private int sinceSpectatorTicks = 100;
   private int Vulcan_dt = 100;
   private int Vulcan_D = 100;
   private int Vulcan_dJ = 100;
   private int Vulcan_G = 100;
   private int Vulcan_R = 1000;
   private int Vulcan_d9 = 100;
   private int Vulcan_ZL = 0;
   private World world;
   private Entity bukkitVehicle;
   private Entity lastBukkitVehicle;
   private float walkSpeed = 0.2F;
   private float flySpeed = 0.2F;
   private List<Runnable> Vulcan_rf = new ArrayList<>();
   private LinkedList<MovementFrame> positions = new LinkedList<>();
   private boolean exemptFlight;
   private boolean exemptCreative;
   private boolean exemptJoined;
   private boolean exemptLiquid;
   private boolean exemptLevitation;
   private boolean exemptSlowFalling;
   private boolean exemptRiptide;
   private boolean exemptVehicle;
   private boolean exemptLenientScaffolding;
   private boolean exemptGliding;
   private boolean exemptElytra;
   private boolean exemptTeleport;
   private boolean exemptEnderPearl;
   private boolean exemptChunk;
   private boolean exemptComboMode;
   private boolean exemptMythicMob;
   private boolean exemptClimbable;
   private static int Vulcan_S = 0;
   private static final long a = 7691103638379L;

   public PositionProcessor(PlayerData playerData) {
      this.data = playerData;
   }

   public void handleFlying(long var1, WrapperPlayClientPlayerFlying wrapperPlayClientPlayerFlying) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue = var9 ^ 87053873195534L;
      long xorValue2 = var9 ^ 97318493230748L;
      long xorValue3 = var9 ^ 126223122436766L;
      long xorValue4 = var9 ^ 35374026157692L;
      long xorValue5 = var9 ^ 116300361538852L;
      long xorValue6 = var9 ^ 55067962266769L;
      long xorValue7 = var9 ^ 59000691285368L;
      long xorValue8 = var9 ^ 24645369103653L;

      this.lastLastClientOnGround = this.lastClientOnGround;
      this.lastClientOnGround = this.clientOnGround;
      this.clientOnGround = wrapperPlayClientPlayerFlying.isOnGround();
      this.Vulcan_U = this.Vulcan_zn;
      this.Vulcan_zn = this.position;
      this.position = wrapperPlayClientPlayerFlying.hasPositionChanged();

      if (this.data.getActionProcessor().getTicksExisted() % 100 == 0) {
         this.Vulcan_ZL = 0;
      }

      if (wrapperPlayClientPlayerFlying.hasPositionChanged()) {
         if (this.positions.size() == 5) {
            this.positions.pollLast();
         }

         double var28 = wrapperPlayClientPlayerFlying.getLocation().getX();
         double var30 = wrapperPlayClientPlayerFlying.getLocation().getY();
         double var32 = wrapperPlayClientPlayerFlying.getLocation().getZ();
         boolean onGround = wrapperPlayClientPlayerFlying.isOnGround();
         MovementFrame movementFrame = new MovementFrame(var28, var30, var32);

         java.lang.Integer var10004Slot1 = 0;
         java.lang.Long var10004Slot0 = xorValue4;

         MovementFrame movementFrame2 = this.method_df25d5897df2(var10004Slot0, var10004Slot1);

         movementFrame.setOnGround((Boolean)onGround);

         double var10001 = movementFrame.getX();

         movementFrame.setDeltaX((Double)(var10001 - movementFrame2.getX()));

         var10001 = movementFrame.getY();

         movementFrame.setDeltaY((Double)(var10001 - movementFrame2.getY()));

         var10001 = movementFrame.getZ();

         movementFrame.setDeltaZ((Double)(var10001 - movementFrame2.getZ()));

         var10001 = movementFrame.getDeltaX();

         java.lang.Double deltaZ2 = movementFrame.getDeltaZ();
         java.lang.Double var10004Slot0_ = var10001;

         movementFrame.setDeltaXZ((Double)MathUtil.hypot(var10004Slot0_, deltaZ2));
         this.positions.addFirst(movementFrame);
      }

      if (wrapperPlayClientPlayerFlying.hasPositionChanged()) {
         this.fuckedPosition = this.blockX == 0 && this.blockY == 0 && this.blockZ == 0;

         World world2;
         if (this.data.getPlayer() == null) {
            world2 = null;
         } else {
            world2 = this.data.getPlayer().getWorld();
         }

         this.world = world2;
         this.lastLastX = this.lastX;
         this.lastLastY = this.lastY;
         this.lastLastZ = this.lastZ;
         this.lastX = this.x;
         this.lastY = this.y;
         this.lastZ = this.z;
         this.x = wrapperPlayClientPlayerFlying.getLocation().getX();
         this.y = wrapperPlayClientPlayerFlying.getLocation().getY();
         this.z = wrapperPlayClientPlayerFlying.getLocation().getZ();
         this.from = this.to == null ? new Location(this.world, this.x, this.y, this.z) : this.to;
         this.to = new Location(this.world, this.x, this.y, this.z);
         this.Vulcan_z9 = this.lastDeltaY;
         this.lastDeltaX = this.deltaX;
         this.lastDeltaY = this.deltaY;
         this.lastDeltaZ = this.deltaZ;
         this.lastDeltaXZ = this.deltaXZ;
         this.deltaX = this.x - this.lastX;
         this.deltaY = this.y - this.lastY;
         this.deltaZ = this.z - this.lastZ;
         double deltaX2 = this.deltaX;

         final java.lang.Double deltaZ3 = this.deltaZ;
         java.lang.Double var96Arg0 = deltaX2;

         this.deltaXZ = MathUtil.hypot(var96Arg0, deltaZ3);
         double deltaX3 = this.deltaX;
         double deltaY2 = this.deltaY;

         final java.lang.Double deltaZ4 = this.deltaZ;
         java.lang.Double var10005Arg1 = deltaY2;
         java.lang.Double var10005Arg0 = deltaX3;

         this.deltaXYZ = MathUtil.magnitude(var10005Arg0, var10005Arg1, deltaZ4);
         this.moving = Math.abs(this.deltaX) > 0.0 || Math.abs(this.deltaZ) > 0.0 || Math.abs(this.deltaY) > 0.0;
         this.mathematicallyOnGround = this.y % 0.015625 == 0.0;

         if ((this.data.getPlayer() != null)
            && (this.data.getPlayer().getVehicle() == null)) {
            this.vehicleTicks = 0;
         }

         if (ServerUtil.isHigherThan1_13()) {
            this.cacheBlocksModern((Long)xorValue8);
         } else {
            this.cacheBlocksLegacy((Long)xorValue6);
         }

         this.handleGhostBlock((Long)xorValue5);

         this.handleUnloadedChunk((Long)xorValue2);

         this.handlePositionTicks((Long)xorValue3);

         if (this.data.getActionProcessor().getGenericMovementSpeed() > 0.11) {
            this.sinceAttributeModifierTicks = 0;
         }

         this.cacheExemptions((Long)xorValue7);
         if (Config.VELOCITY_WORLD_BORDER
            && ServerUtil.isHigherThan1_8()) {
            WorldBorder worldBorder = this.world.getWorldBorder();
            double var29 = worldBorder.getCenter().getX();
            double var31 = worldBorder.getCenter().getZ();
            double var33 = worldBorder.getSize() / 2.0;
            double var80 = this.x - var29 - var33;
            double var37 = this.x - var29 + var33;
            double var39 = this.z - var31 - var33;
            double var41 = this.z - var31 + var33;
            if (var80 < 0.0) {
               var80 *= -1.0;
            }

            if (var37 < 0.0) {
               var37 *= -1.0;
            }

            if (var39 < 0.0) {
               var39 *= -1.0;
            }

            if (var41 < 0.0) {
               var41 *= -1.0;
            }

            double[] doubleArray = new double[]{var80, var37, var39, var41};
            Arrays.sort(doubleArray);
            this.nearBorder = doubleArray[0] < 1.0;
         }
      }

      this.handleFlyingTicks((Long)xorValue);
   }

   public MovementFrame method_df25d5897df2(long var1, int var3) {
      int var12 = 0;

      MovementFrame movementFrame3 = new MovementFrame(0.0, 0.0, 0.0);

      for (MovementFrame movementFrame4 : ((java.lang.Iterable<MovementFrame>) (java.lang.Iterable<?>) this.positions)) {
         movementFrame3 = movementFrame4;
         if (var12 == var3) {
            break;
         }

         var12++;
      }

      return movementFrame3;
   }

   private void cacheExemptions(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue9 = var7 ^ 79672567967800L;

      ExemptProcessor exemptProcessor = this.data.getExemptProcessor();
      ExemptType exemptType = ExemptType.FLIGHT;
      final java.lang.Long var13Arg0 = xorValue9;
      final me.frep.vulcan.spigot.exempt.type.ExemptType exemptType2 = exemptType;
      this.exemptFlight = exemptProcessor.isExempt(var13Arg0, exemptType2);
      exemptType = ExemptType.CREATIVE;
      final java.lang.Long var14Arg0 = xorValue9;
      final me.frep.vulcan.spigot.exempt.type.ExemptType exemptType3 = exemptType;
      this.exemptCreative = exemptProcessor.isExempt(var14Arg0, exemptType3);
      exemptType = ExemptType.JOINED;
      final java.lang.Long var15Arg0 = xorValue9;
      final me.frep.vulcan.spigot.exempt.type.ExemptType exemptType4 = exemptType;
      this.exemptJoined = exemptProcessor.isExempt(var15Arg0, exemptType4);
      exemptType = ExemptType.LIQUID;
      final java.lang.Long var16Arg0 = xorValue9;
      final me.frep.vulcan.spigot.exempt.type.ExemptType exemptType5 = exemptType;
      this.exemptLiquid = exemptProcessor.isExempt(var16Arg0, exemptType5);
      exemptType = ExemptType.LEVITATION;
      final java.lang.Long var17Arg0 = xorValue9;
      final me.frep.vulcan.spigot.exempt.type.ExemptType exemptType6 = exemptType;
      this.exemptLevitation = exemptProcessor.isExempt(var17Arg0, exemptType6);
      exemptType = ExemptType.SLOW_FALLING;
      final java.lang.Long var18Arg0 = xorValue9;
      final me.frep.vulcan.spigot.exempt.type.ExemptType exemptType7 = exemptType;
      this.exemptSlowFalling = exemptProcessor.isExempt(var18Arg0, exemptType7);
      exemptType = ExemptType.RIPTIDE;
      final java.lang.Long var19Arg0 = xorValue9;
      final me.frep.vulcan.spigot.exempt.type.ExemptType exemptType8 = exemptType;
      this.exemptRiptide = exemptProcessor.isExempt(var19Arg0, exemptType8);
      exemptType = ExemptType.VEHICLE;
      final java.lang.Long var20Arg0 = xorValue9;
      final me.frep.vulcan.spigot.exempt.type.ExemptType exemptType9 = exemptType;
      this.exemptVehicle = exemptProcessor.isExempt(var20Arg0, exemptType9);
      exemptType = ExemptType.LENIENT_SCAFFOLDING;
      final java.lang.Long var21Arg0 = xorValue9;
      final me.frep.vulcan.spigot.exempt.type.ExemptType exemptType10 = exemptType;
      this.exemptLenientScaffolding = exemptProcessor.isExempt(var21Arg0, exemptType10);
      exemptType = ExemptType.GLIDING;
      final java.lang.Long var22Arg0 = xorValue9;
      final me.frep.vulcan.spigot.exempt.type.ExemptType exemptType11 = exemptType;
      this.exemptGliding = exemptProcessor.isExempt(var22Arg0, exemptType11);
      exemptType = ExemptType.ELYTRA;
      final java.lang.Long var23Arg0 = xorValue9;
      final me.frep.vulcan.spigot.exempt.type.ExemptType exemptType12 = exemptType;
      this.exemptElytra = exemptProcessor.isExempt(var23Arg0, exemptType12);
      exemptType = ExemptType.TELEPORT;
      final java.lang.Long var24Arg0 = xorValue9;
      final me.frep.vulcan.spigot.exempt.type.ExemptType exemptType13 = exemptType;
      this.exemptTeleport = exemptProcessor.isExempt(var24Arg0, exemptType13);
      exemptType = ExemptType.ENDER_PEARL;
      final java.lang.Long var25Arg0 = xorValue9;
      final me.frep.vulcan.spigot.exempt.type.ExemptType exemptType14 = exemptType;
      this.exemptEnderPearl = exemptProcessor.isExempt(var25Arg0, exemptType14);
      exemptType = ExemptType.CHUNK;
      final java.lang.Long var26Arg0 = xorValue9;
      final me.frep.vulcan.spigot.exempt.type.ExemptType exemptType15 = exemptType;
      this.exemptChunk = exemptProcessor.isExempt(var26Arg0, exemptType15);
      exemptType = ExemptType.COMBO_MODE;
      final java.lang.Long var27Arg0 = xorValue9;
      final me.frep.vulcan.spigot.exempt.type.ExemptType exemptType16 = exemptType;
      this.exemptComboMode = exemptProcessor.isExempt(var27Arg0, exemptType16);
      exemptType = ExemptType.MYTHIC_MOB;
      final java.lang.Long var28Arg0 = xorValue9;
      final me.frep.vulcan.spigot.exempt.type.ExemptType exemptType17 = exemptType;
      this.exemptMythicMob = exemptProcessor.isExempt(var28Arg0, exemptType17);
      exemptType = ExemptType.CLIMBABLE;
      final java.lang.Long var29Arg0 = xorValue9;
      final me.frep.vulcan.spigot.exempt.type.ExemptType exemptType18 = exemptType;
      this.exemptClimbable = exemptProcessor.isExempt(var29Arg0, exemptType18);
   }

   private void cacheBlocksModern(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue10 = var7 ^ 41742615988033L;
      long xorValue11 = var7 ^ 121837925913235L;
      long xorValue12 = var7 ^ 74346934399946L;
      long xorValue13 = var7 ^ 71751414752368L;
      long xorValue14 = var7 ^ 27724076599618L;
      int var17 = (int)((var7 ^ 27724076599618L) >>> 48);
      int var18 = (int)(xorValue14 << 16 >>> 32);
      int var19 = (int)(xorValue14 << 48 >>> 48);
      long xorValue15 = var7 ^ 30364594447212L;
      long xorValue16 = var7 ^ 122931094265350L;
      long xorValue17 = var7 ^ 127203352333668L;
      long xorValue18 = var7 ^ 7288559110439L;
      if ((((this.nearbyBlocksModern == null || this.blockBelowModern == null) || this.blockBelow2Modern == null) || this.blockBelow3Modern == null)) { return; }

      this.blockX = NumberConversions.floor(this.x);
      this.blockY = NumberConversions.floor(this.y);
      this.blockZ = NumberConversions.floor(this.z);

      final java.lang.Long var28Arg0_ = xorValue13;

      this.blocksBelow = PlayerUtil.getBlocksBelowModern(var28Arg0_, this.data);

      final java.lang.Long var29Arg0_ = xorValue11;

      this.blocksAbove = PlayerUtil.getBlocksAboveModern(var29Arg0_, this.data);

      final java.lang.Long var30Arg1 = xorValue15;
      this.blocksAround = PlayerUtil.getBlocksAroundModern(this.data, var30Arg1);

      final java.lang.Long var31Arg0 = xorValue10;

      this.glitchedBlocksAbove = PlayerUtil.getBlocksAboveGlitchedModern(var31Arg0, this.data);

      final java.lang.Long var32Arg1 = xorValue16;
      this.onIce = PlayerUtil.isOnIceModern(this.data, var32Arg1);
      short var42 = (short)var17;
      char var10005 = (char)var19;

      java.lang.Integer var10006Slot2 = Integer.valueOf(var10005);
      java.lang.Integer var10006Slot1 = var18;
      java.lang.Integer var10006Slot0 = Integer.valueOf(var42);

      this.fullyStuck = PlayerUtil.isFullyStuckModern(var10006Slot0, var10006Slot1, var10006Slot2, this.data);
      short var43 = (short)var17;
      var10005 = (char)var19;

      java.lang.Integer var10006Slot2_ = Integer.valueOf(var10005);
      java.lang.Integer var10006Slot1_ = var18;
      java.lang.Integer var10006Slot0_ = Integer.valueOf(var43);

      this.partiallyStuck = PlayerUtil.isFullyStuckModern(var10006Slot0_, var10006Slot1_, var10006Slot2_, this.data);
      final java.util.List blocksAbove2 = this.blocksAbove;
      final java.util.function.Predicate predicate = ((java.util.function.Predicate<org.bukkit.Material>) (BlockUtil::isAir));
      final java.lang.Long var35Arg2 = xorValue12;
      this.collidingVertically = !StreamUtil.allMatch((Collection)((java.lang.Object) blocksAbove2), predicate, var35Arg2);
      final java.util.List blocksAround2 = this.blocksAround;
      final java.util.function.Predicate predicate2 = ((java.util.function.Predicate<org.bukkit.Material>) (BlockUtil::isAir));
      final java.lang.Long var36Arg2 = xorValue12;
      this.collidingHorizontally = !StreamUtil.allMatch((Collection)((java.lang.Object) blocksAround2), predicate2, var36Arg2);
      final java.util.List<Material> nearbyBlocksModern2 = this.nearbyBlocksModern;
      final java.util.function.Predicate predicate3 = ((java.util.function.Predicate<org.bukkit.Material>) (BlockUtil::isSolid));
      final java.lang.Long var37Arg2 = xorValue18;
      this.nearSolid = StreamUtil.anyMatch((Collection)((java.lang.Object) nearbyBlocksModern2), predicate3, var37Arg2);

      boolean touchingAir2 = (StreamUtil.allMatch((Collection)this.blocksAround, (Predicate)(((java.util.function.Predicate<org.bukkit.Material>) (BlockUtil::isAir))), (Long)xorValue12)
         && StreamUtil.allMatch((Collection)this.blocksBelow, (Predicate)(((java.util.function.Predicate<org.bukkit.Material>) (BlockUtil::isAir))), (Long)xorValue12));

      this.touchingAir = touchingAir2;

      this.handleCollisionsModern((Long)xorValue17);
   }

   private void handleCollisionsModern(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue19 = var7 ^ 11846874440510L;
      long xorValue20 = var7 ^ 130765725478565L;
      long xorValue21 = var7 ^ 130264252381225L;
      long xorValue22 = var7 ^ 73486830050414L;
      long xorValue23 = var7 ^ 14641831134746L;
      long xorValue24 = var7 ^ 32621264630358L;
      long xorValue25 = var7 ^ 58503767933171L;
      long xorValue26 = var7 ^ 134044745440025L;
      long xorValue27 = var7 ^ 41553240677417L;
      long xorValue28 = var7 ^ 81256348924299L;
      long xorValue29 = var7 ^ 97183354443881L;
      long xorValue30 = var7 ^ 32479366439193L;
      long xorValue31 = var7 ^ 50622488281931L;
      long xorValue32 = var7 ^ 5958746661304L;
      long xorValue33 = var7 ^ 106726463851516L;
      long xorValue34 = var7 ^ 91153263222649L;
      long xorValue35 = var7 ^ 97413052997792L;
      if (this.blocksAbove != null) {
         this.Vulcan_zk = false;

         for (Material material : ((java.lang.Iterable<Material>) (java.lang.Iterable<?>) this.blocksAbove)) {
            this.Vulcan_zk = this.Vulcan_zk | BlockUtil.isSlab(material);
         }
      }

      this.onIce = false;
      if (this.blocksBelow != null) {
         for (Material material2 : ((java.lang.Iterable<Material>) (java.lang.Iterable<?>) this.blocksBelow)) {
            boolean onIce2 = this.onIce;

            final java.lang.Long var46Arg1 = xorValue24;
            this.onIce = onIce2 | BlockUtil.isIce(material2, var46Arg1);
         }
      }

      if (this.nearbyBlocksModern != null && this.nearbyEntities != null) {
         this.nearSlime = this.nearFence = this.nearLiquid = this.nearCarpet = this.nearSoulSand = this.nearClimbable = this.nearWeb = this.nearFlowerPot = this.nearTrapdoor = this.nearPortalFrame = this.nearPath = this.Vulcan_r1 = this.nearDaylightSensor = this.nearBrewingStand = this.nearWall = this.nearCauldron = this.nearStair = this.nearIce = this.nearFenceGate = this.nearSnow = this.nearAnvil = this.nearRepeater = this.nearRail = this.Vulcan_z6 = this.nearSlab = this.nearHopper = this.nearDoor = this.nearLilyPad = this.nearPiston = this.nearPane = this.nearSkull = this.nearBed = this.nearCampfire = this.nearSweetBerries = this.nearConduit = this.nearLantern = this.Vulcan_Zv = this.nearBamboo = this.nearLectern = this.nearBell = this.nearSeaPickle = this.nearShulkerBox = this.nearKelp = this.nearTurtleEgg = this.nearEndRod = this.nearChain = this.nearScaffolding = this.nearHoney = this.Vulcan_z4 = this.Vulcan_ZV = this.nearAmethyst = this.nearEnchantmentTable = this.nearPressurePlate = this.nearSign = this.nearFrostedIce = this.nearBubbleColumn = this.nearFarmland = this.nearLava = this.nearSeaGrass = this.nearChest = this.nearCake = this.nearDripstone = this.nearPowderSnow = this.Vulcan_rO = this.Vulcan_zC = this.Vulcan_g = this.Vulcan_A = false;

         for (Material material3 : ((java.lang.Iterable<Material>) (java.lang.Iterable<?>) this.nearbyBlocksModern)) {
            this.nearSlime = this.nearSlime | material3 == Material.SLIME_BLOCK;
            this.nearLiquid = this.nearLiquid | (material3 == Material.WATER || material3 == Material.LAVA);
            this.nearWeb = this.nearWeb | material3 == Material.COBWEB;
            this.nearFlowerPot = this.nearFlowerPot | material3 == Material.FLOWER_POT;
            this.nearPortalFrame = this.nearPortalFrame | material3 == Material.END_PORTAL_FRAME;
            this.nearDaylightSensor = this.nearDaylightSensor | material3 == Material.DAYLIGHT_DETECTOR;
            this.nearBrewingStand = this.nearBrewingStand | material3 == Material.BREWING_STAND;
            this.nearIce = this.nearIce
            | (material3 == Material.ICE || material3 == Material.PACKED_ICE || material3 == Material.FROSTED_ICE || material3.toString().equals("BLUE_ICE"));
            this.nearSnow = this.nearSnow | material3 == Material.SNOW;
            this.nearAnvil = this.nearAnvil | (material3 == Material.ANVIL || material3 == Material.CHIPPED_ANVIL || material3 == Material.DAMAGED_ANVIL);
            this.nearRepeater = this.nearRepeater | material3 == Material.REPEATER;
            this.nearHopper = this.nearHopper | material3 == Material.HOPPER;
            this.nearLilyPad = this.nearLilyPad | material3 == Material.LILY_PAD;
            this.nearPiston = this.nearPiston
            | (material3 == Material.PISTON || material3 == Material.PISTON_HEAD || material3 == Material.MOVING_PISTON || material3 == Material.STICKY_PISTON);
            this.nearConduit = this.nearConduit | material3 == Material.CONDUIT;
            this.nearSeaPickle = this.nearSeaPickle | material3 == Material.SEA_PICKLE;
            this.nearKelp = this.nearKelp | (material3 == Material.KELP || material3 == Material.KELP_PLANT);
            this.nearTurtleEgg = this.nearTurtleEgg | material3 == Material.TURTLE_EGG;
            this.nearEndRod = this.nearEndRod | material3 == Material.END_ROD;
            boolean var109 = this.nearScaffolding;

            this.nearScaffolding = var109 | BlockUtil.isScaffolding(material3);
            var109 = this.nearHoney;

            this.nearHoney = var109 | BlockUtil.isHoneyBlock((org.bukkit.Material)(material3));
            this.nearCauldron = this.nearCauldron | material3 == Material.CAULDRON;
            this.nearCake = this.nearCake | material3 == Material.CAKE;
            var109 = this.Vulcan_Zv;

            this.Vulcan_Zv = var109 | BlockUtil.isIronBars((org.bukkit.Material)(material3));
            var109 = this.nearEnchantmentTable;

            this.nearEnchantmentTable = var109 | BlockUtil.isEnchantmentTable(material3);
            var109 = this.nearAmethyst;

            this.nearAmethyst = var109 | BlockUtil.isAmethyst(material3);
            var109 = this.nearRail;

            this.nearRail = var109 | BlockUtil.isRail(material3);
            var109 = this.nearLantern;

            this.nearLantern = var109 | BlockUtil.isLantern(material3);
            var109 = this.nearPowderSnow;

            this.nearPowderSnow = var109 | BlockUtil.isPowderSnow(material3);
            var109 = this.nearDripstone;

            this.nearDripstone = var109 | BlockUtil.isDripstone(material3);
            var109 = this.nearChest;
            final java.lang.Long var56Arg0 = xorValue34;

            this.nearChest = var109 | BlockUtil.isChest(var56Arg0, material3);
            var109 = this.nearSeaGrass;
            final java.lang.Long var57Arg0 = xorValue31;

            this.nearSeaGrass = var109 | BlockUtil.isSeaGrass(var57Arg0, material3);
            var109 = this.nearBell;

            this.nearBell = var109 | BlockUtil.isBell(material3);
            var109 = this.nearChain;

            this.nearChain = var109 | BlockUtil.isChain((org.bukkit.Material)(material3));
            var109 = this.nearLectern;

            this.nearLectern = var109 | BlockUtil.isLectern(material3);
            var109 = this.nearSweetBerries;

            this.nearSweetBerries = var109 | BlockUtil.isSweetBerryBush((org.bukkit.Material)(material3));
            var109 = this.nearBubbleColumn;

            this.nearBubbleColumn = var109 | BlockUtil.isBubbleColumn((org.bukkit.Material)(material3));
            var109 = this.nearFrostedIce;

            this.nearFrostedIce = var109 | BlockUtil.isFrostedIce(material3);
            var109 = this.nearSoulSand;
            final java.lang.Long var64Arg0 = xorValue25;

            this.nearSoulSand = var109 | BlockUtil.isSoulSand(var64Arg0, material3);
            var109 = this.nearCarpet;

            this.nearCarpet = var109 | BlockUtil.isCarpet(material3);
            var109 = this.nearTrapdoor;
            final java.lang.Long var66Arg0 = xorValue32;

            this.nearTrapdoor = var109 | BlockUtil.isTrapdoor(var66Arg0, material3);
            var109 = this.nearWall;
            final java.lang.Long var67Arg0 = xorValue23;

            this.nearWall = var109 | BlockUtil.isWall(var67Arg0, material3);
            var109 = this.nearFarmland;

            this.nearFarmland = var109 | BlockUtil.isFarmland((org.bukkit.Material)(material3));
            var109 = this.nearStair;

            this.nearStair = var109 | BlockUtil.isStairMaterial((org.bukkit.Material)(material3));
            var109 = this.nearPressurePlate;

            this.nearPressurePlate = var109 | BlockUtil.isPressurePlate(material3);
            var109 = this.nearFence;

            this.nearFence = var109 | BlockUtil.isFenceMaterial((org.bukkit.Material)(material3));
            var109 = this.nearClimbable;

            final java.lang.Long var72Arg1 = xorValue19;
            this.nearClimbable = var109 | BlockUtil.isClimbable(material3, var72Arg1);
            var109 = this.nearFenceGate;

            this.nearFenceGate = var109 | BlockUtil.isFenceGate(material3);
            this.nearSlab = this.nearSlab | BlockUtil.isSlab(material3);
            var109 = this.nearDoor;

            this.nearDoor = var109 | BlockUtil.isDoor(material3);
            var109 = this.nearPane;

            this.nearPane = var109 | BlockUtil.isPane(material3);
            var109 = this.nearSkull;
            final java.lang.Long var76Arg0 = xorValue30;

            this.nearSkull = var109 | BlockUtil.isSkull(var76Arg0, material3);
            var109 = this.nearBed;
            final java.lang.Long var77Arg0 = xorValue20;

            this.nearBed = var109 | BlockUtil.isBed(var77Arg0, material3);
            var109 = this.nearCampfire;

            final java.lang.Long var78Arg1 = xorValue33;
            this.nearCampfire = var109 | BlockUtil.isCampfire((org.bukkit.Material)(material3), (long)(var78Arg1));
            var109 = this.nearShulkerBox;

            this.nearShulkerBox = var109 | BlockUtil.isShulkerBox(material3);
            var109 = this.nearPath;

            this.nearPath = var109 | BlockUtil.isPath(material3);
            var109 = this.nearSign;

            this.nearSign = var109 | BlockUtil.isSign(material3);
            var109 = this.nearBamboo;

            this.nearBamboo = var109 | BlockUtil.isBamboo(material3);
            var109 = this.Vulcan_z4;

            this.Vulcan_z4 = var109 | BlockUtil.isSculkMaterial((org.bukkit.Material)(material3));
            var109 = this.Vulcan_ZV;

            this.Vulcan_ZV = var109 | BlockUtil.isSculkSensor((org.bukkit.Material)(material3));
            var109 = this.Vulcan_r1;

            this.Vulcan_r1 = var109 | BlockUtil.isCandleMaterial((org.bukkit.Material)(material3));
            var109 = this.Vulcan_z6;
            final java.lang.Long var86Arg0 = xorValue29;

            this.Vulcan_z6 = var109 | BlockUtil.isDripleafMaterial((long)(var86Arg0), (org.bukkit.Material)(material3));
            var109 = this.Vulcan_rO;

            this.Vulcan_rO = var109 | BlockUtil.isCactus(material3);
            var109 = this.Vulcan_zC;

            this.Vulcan_zC = var109 | BlockUtil.isHeavyCore((org.bukkit.Material)(material3));
            var109 = this.Vulcan_g;

            this.Vulcan_g = var109 | BlockUtil.isDriedGhast((org.bukkit.Material)(material3));
            var109 = this.Vulcan_A;

            this.Vulcan_A = var109 | BlockUtil.isBlueIce((org.bukkit.Material)(material3));
         }

         this.nearBoat = this.nearShulker = this.collidingEntity = this.Vulcan_d = false;

         for (Entity entity2 : ((java.lang.Iterable<Entity>) (java.lang.Iterable<?>) this.nearbyEntities)) {
            boolean var153 = this.nearBoat;
            final java.lang.Long var91Arg0 = xorValue26;

            this.nearBoat = var153 | EntityUtil.isBoat(var91Arg0, entity2);
            var153 = this.nearShulker;

            this.nearShulker = var153 | EntityUtil.isShulker(entity2);
            var153 = this.Vulcan_d;

            this.Vulcan_d = var153 | EntityUtil.isHappyGhast((org.bukkit.entity.Entity)(entity2));
            if (entity2 instanceof LivingEntity) {
               this.collidingEntity = true;
            }

            if (entity2 instanceof Firework) {
               this.sinceFireworkTicks = 0;
            }

            if (entity2 instanceof EnderDragon || entity2 instanceof EnderDragonPart) {
               this.data.getActionProcessor().setSinceDragonDamageTicks((Integer)0);
            }
         }

         if (this.nearbyEntities.size() > Config.ENTITY_CRAM_FIX_AMOUNT) {
            this.sinceFuckingEntityTicks = 0;
         }

         final java.lang.Long var96Arg1_ = xorValue21;
         this.inBubbleColumn = PlayerUtil.isInBubbleColumnModern(this.data, var96Arg1_);

         final java.lang.Long var97Arg0 = xorValue28;

         this.onClimbable = PlayerUtil.isOnClimbableModern(var97Arg0, this.data);

         final java.lang.Long var98Arg1 = xorValue27;
         this.inWeb = PlayerUtil.isInWebModern(this.data, var98Arg1);

         final java.lang.Long var99Arg0 = xorValue35;

         this.inLiquid = PlayerUtil.isInLiquidModern(var99Arg0, this.data);

         final java.lang.Long var100Arg1 = xorValue22;
         this.fullySubmerged = PlayerUtil.isFullySubmergedModern(this.data, var100Arg1);
      }

      if (this.nearBoat
         || this.nearShulker
         || this.nearTrapdoor
         || this.nearCarpet
         || this.nearCampfire
         || this.nearBrewingStand
         || this.nearRepeater
         || this.nearDaylightSensor
         || this.nearSkull
         || this.nearLilyPad
         || this.nearShulkerBox
         || this.nearFlowerPot
         || this.Vulcan_d) {
         this.serverAirTicks = 0;
      }
   }

   private void cacheBlocksLegacy(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue37 = var7 ^ 19335519114060L;
      long xorValue38 = var7 ^ 66329750038899L;
      long xorValue39 = var7 ^ 118208149220372L;
      long xorValue40 = var7 ^ 114218459308670L;
      long xorValue36 = var7 ^ 5104644242754L;
      long xorValue41 = var7 ^ 60856781264891L;
      long xorValue42 = var7 ^ 24981698216705L;
      long xorValue43 = var7 ^ 103922940290388L;
      long xorValue44 = var7 ^ 9083276296111L;
      long xorValue45 = var7 ^ 110002855178242L;
      long xorValue46 = var7 ^ 140282706879562L;
      long xorValue47 = var7 ^ 38342512531603L;
      this.blockX = NumberConversions.floor(this.x);
      this.blockY = NumberConversions.floor(this.y);
      this.blockZ = NumberConversions.floor(this.z);

      World world2 = this.world;
      int blockX2 = this.blockX;
      int var10005 = this.blockY;
      int blockZ2 = this.blockZ;

      final java.lang.Integer var10009Arg5 = 1;
      java.lang.Integer var10009Arg4 = blockZ2;
      java.lang.Integer var10009Arg3 = var10005;
      java.lang.Integer var10009Arg2 = blockX2;
      org.bukkit.World world22 = world2;
      java.lang.Long var10009Arg0 = xorValue37;

      this.nearbyBlocks = BlockUtil.getNearbyBlocksAsync(
         var10009Arg0, world22, var10009Arg2, var10009Arg3, var10009Arg4, var10009Arg5
      );

      final java.lang.Long var34Arg0 = xorValue42;

      this.blocksBelow = PlayerUtil.getBlocksBelow(var34Arg0, this.data);

      final java.lang.Long var35Arg0_ = xorValue39;

      this.blocksAbove = PlayerUtil.getBlocksAbove(var35Arg0_, this.data);

      final java.lang.Long var36Arg1_ = xorValue43;
      this.blocksAround = PlayerUtil.getBlocksAround(this.data, var36Arg1_);

      final java.lang.Long var37Arg0_ = xorValue46;

      this.glitchedBlocksAbove = PlayerUtil.getBlocksAboveGlitchedLegacy(var37Arg0_, this.data);
      world2 = this.world;
      blockX2 = this.blockX;
      var10005 = NumberConversions.floor(this.y - 1.0);

      java.lang.Integer blockZ3 = this.blockZ;
      java.lang.Integer var10008Slot3 = var10005;
      java.lang.Integer var10008Slot2 = blockX2;
      org.bukkit.World world23 = world2;
      java.lang.Long var10008Slot0 = xorValue41;

      this.blockBelow = BlockUtil.getBlockTypeASync(var10008Slot0, world23, var10008Slot2, var10008Slot3, blockZ3);
      world2 = this.world;
      blockX2 = this.blockX;
      var10005 = NumberConversions.floor(this.y - 2.0);

      java.lang.Integer blockZ4 = this.blockZ;
      java.lang.Integer var10008Slot3_ = var10005;
      java.lang.Integer var10008Slot2_ = blockX2;
      org.bukkit.World world24 = world2;
      java.lang.Long var10008Slot0_ = xorValue41;

      this.blockBelow2 = BlockUtil.getBlockTypeASync(var10008Slot0_, world24, var10008Slot2_, var10008Slot3_, blockZ4);
      world2 = this.world;
      blockX2 = this.blockX;
      var10005 = NumberConversions.floor(this.y - 3.0);

      java.lang.Integer blockZ5 = this.blockZ;
      java.lang.Integer var10008Slot3__ = var10005;
      java.lang.Integer var10008Slot2__ = blockX2;
      org.bukkit.World world25 = world2;
      java.lang.Long var10008Slot0__ = xorValue41;

      this.blockBelow3 = BlockUtil.getBlockTypeASync(var10008Slot0__, world25, var10008Slot2__, var10008Slot3__, blockZ5);

      final java.lang.Long var41Arg0 = xorValue45;

      this.onIce = PlayerUtil.isOnIce(var41Arg0, this.data);

      final java.lang.Long var42Arg0 = xorValue38;

      this.fullyStuck = PlayerUtil.isFullyStuck(var42Arg0, this.data);

      final java.lang.Long var43Arg0 = xorValue44;

      this.partiallyStuck = PlayerUtil.isPartiallyStuck(var43Arg0, this.data);
      final java.util.List blocksAbove3 = this.blocksAbove;
      final java.util.function.Predicate predicate4 = ((java.util.function.Predicate<org.bukkit.Material>) (BlockUtil::isAir));
      final java.lang.Long var44Arg2 = xorValue40;
      this.collidingVertically = !StreamUtil.allMatch((Collection)((java.lang.Object) blocksAbove3), predicate4, var44Arg2);
      final java.util.List blocksAround3 = this.blocksAround;
      final java.util.function.Predicate predicate5 = ((java.util.function.Predicate<org.bukkit.Material>) (BlockUtil::isAir));
      final java.lang.Long var45Arg2 = xorValue40;
      this.collidingHorizontally = !StreamUtil.allMatch((Collection)((java.lang.Object) blocksAround3), predicate5, var45Arg2);
      final java.util.List<Material> nearbyBlocks2 = this.nearbyBlocks;
      final java.util.function.Predicate predicate6 = ((java.util.function.Predicate<org.bukkit.Material>) (BlockUtil::isSolid));
      final java.lang.Long var46Arg2 = xorValue47;
      this.nearSolid = StreamUtil.anyMatch((Collection)((java.lang.Object) nearbyBlocks2), predicate6, var46Arg2);

      boolean touchingAir3 = (StreamUtil.allMatch((Collection)this.blocksAround, (Predicate)(((java.util.function.Predicate<org.bukkit.Material>) (BlockUtil::isAir))), (Long)xorValue40)
         && StreamUtil.allMatch((Collection)this.blocksBelow, (Predicate)(((java.util.function.Predicate<org.bukkit.Material>) (BlockUtil::isAir))), (Long)xorValue40));

      this.touchingAir = touchingAir3;

      this.handleCollisionsLegacy((Long)xorValue36);
   }

   private void handleCollisionsLegacy(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue48 = var7 ^ 98602562224812L;
      long xorValue49 = var7 ^ 41255955435319L;
      long xorValue50 = var7 ^ 22938198637775L;
      long xorValue51 = var7 ^ 103607280658312L;
      long xorValue52 = var7 ^ 86590180283332L;
      long xorValue53 = var7 ^ 61241528309821L;
      long xorValue54 = var7 ^ 112556501000545L;
      long xorValue55 = var7 ^ 46739367377547L;
      long xorValue56 = var7 ^ 33616726056067L;
      long xorValue57 = var7 ^ 128972087505500L;
      long xorValue58 = var7 ^ 78955684009741L;
      int var29 = (int)((var7 ^ 78955684009741L) >>> 32);
      int var30 = (int)(xorValue58 << 32 >>> 48);
      int var31 = (int)(xorValue58 << 48 >>> 48);
      long xorValue59 = var7 ^ 93510186632716L;
      long xorValue60 = var7 ^ 100853018119751L;
      long xorValue61 = var7 ^ 130552777803205L;
      long xorValue62 = var7 ^ 86731815993483L;
      long xorValue63 = var7 ^ 11143594925153L;
      long xorValue64 = var7 ^ 94560197165098L;
      long xorValue65 = var7 ^ 1703622737643L;

      this.nearSlime = this.nearFence = this.nearLiquid = this.nearCarpet = this.nearSoulSand = this.nearClimbable = this.nearWeb = this.nearFlowerPot = this.nearTrapdoor = this.nearPortalFrame = this.nearPath = this.nearLantern = this.nearDaylightSensor = this.nearBrewingStand = this.nearWall = this.nearCauldron = this.nearStair = this.nearIce = this.nearFenceGate = this.nearSnow = this.nearAnvil = this.nearRepeater = this.nearBoat = this.nearRail = this.nearSlab = this.nearHopper = this.nearDoor = this.nearLilyPad = this.nearPiston = this.nearPane = this.nearSkull = this.nearBed = this.nearFarmland = this.nearLava = this.nearChest = this.nearCake = this.nearSign = this.nearBamboo = this.nearPressurePlate = this.nearEnchantmentTable = this.nearAmethyst = this.Vulcan_Zv = this.Vulcan_z6 = this.Vulcan_rO = false;
      if (this.nearbyBlocks != null && this.nearbyEntities != null) {
         for (Material material : ((java.lang.Iterable<Material>) (java.lang.Iterable<?>) this.nearbyBlocks)) {
            this.nearSlime = this.nearSlime | BlockUtil.isSlime(material);
            boolean nearFence2 = this.nearFence;

            this.nearFence = nearFence2 | BlockUtil.isFenceMaterial((org.bukkit.Material)(material));
            this.nearLiquid = this.nearLiquid | BlockUtil.isLiquid(material);
            boolean nearCarpet2 = this.nearCarpet;

            this.nearCarpet = nearCarpet2 | BlockUtil.isCarpet(material);
            boolean nearSoulSand2 = this.nearSoulSand;
            final java.lang.Long var51Arg0_ = xorValue54;

            this.nearSoulSand = nearSoulSand2 | BlockUtil.isSoulSand(var51Arg0_, material);
            boolean nearClimbable2 = this.nearClimbable;

            final java.lang.Long var52Arg1 = xorValue48;
            this.nearClimbable = nearClimbable2 | BlockUtil.isClimbable(material, var52Arg1);
            boolean nearWeb2 = this.nearWeb;

            final java.lang.Long var53Arg1 = xorValue61;
            this.nearWeb = nearWeb2 | BlockUtil.isCobweb((org.bukkit.Material)(material), (long)(var53Arg1));
            boolean nearFlowerPot2 = this.nearFlowerPot;

            this.nearFlowerPot = nearFlowerPot2 | BlockUtil.isFlowerPot(material);
            boolean nearTrapdoor2 = this.nearTrapdoor;
            final java.lang.Long var55Arg0_ = xorValue64;

            this.nearTrapdoor = nearTrapdoor2 | BlockUtil.isTrapdoor(var55Arg0_, material);
            boolean nearPortalFrame2 = this.nearPortalFrame;

            final java.lang.Long var56Arg1_ = xorValue59;
            this.nearPortalFrame = nearPortalFrame2 | BlockUtil.isPortalFrame(material, var56Arg1_);
            boolean nearDaylightSensor2 = this.nearDaylightSensor;

            this.nearDaylightSensor = nearDaylightSensor2 | BlockUtil.isDaylightSensor(material);
            boolean nearBrewingStand2 = this.nearBrewingStand;

            this.nearBrewingStand = nearBrewingStand2 | BlockUtil.isBrewingStand(material);
            boolean nearWall2 = this.nearWall;
            final java.lang.Long var59Arg0_ = xorValue51;

            this.nearWall = nearWall2 | BlockUtil.isWall(var59Arg0_, material);
            boolean nearCauldron2 = this.nearCauldron;

            this.nearCauldron = nearCauldron2 | BlockUtil.isCauldron(material);
            boolean nearStair2 = this.nearStair;

            this.nearStair = nearStair2 | BlockUtil.isStairMaterial((org.bukkit.Material)(material));
            boolean nearIce2 = this.nearIce;

            final java.lang.Long var62Arg1 = xorValue52;
            this.nearIce = nearIce2 | BlockUtil.isIce(material, var62Arg1);
            boolean nearFenceGate2 = this.nearFenceGate;

            this.nearFenceGate = nearFenceGate2 | BlockUtil.isFenceGate(material);
            boolean nearSnow2 = this.nearSnow;

            this.nearSnow = nearSnow2 | BlockUtil.isSnow(material);
            boolean nearAnvil2 = this.nearAnvil;
            final java.lang.Long var65Arg0_ = xorValue53;

            this.nearAnvil = nearAnvil2 | BlockUtil.isAnvil(var65Arg0_, material);
            boolean nearRepeater2 = this.nearRepeater;
            final java.lang.Long var66Arg0_ = xorValue57;

            this.nearRepeater = nearRepeater2 | BlockUtil.isRepeater(var66Arg0_, material);
            this.nearSlab = this.nearSlab | BlockUtil.isSlab(material);
            boolean nearHopper2 = this.nearHopper;

            this.nearHopper = nearHopper2 | BlockUtil.isHopper(material);
            boolean nearDoor2 = this.nearDoor;

            this.nearDoor = nearDoor2 | BlockUtil.isDoor(material);
            boolean nearLilyPad2 = this.nearLilyPad;

            final java.lang.Long var69Arg1 = xorValue60;
            this.nearLilyPad = nearLilyPad2 | BlockUtil.isLilyPad(material, var69Arg1);
            this.nearPiston = this.nearPiston | BlockUtil.isPiston(material);
            boolean nearPane2 = this.nearPane;

            this.nearPane = nearPane2 | BlockUtil.isPane(material);
            boolean nearSkull2 = this.nearSkull;
            final java.lang.Long var71Arg0_ = xorValue62;

            this.nearSkull = nearSkull2 | BlockUtil.isSkull(var71Arg0_, material);
            boolean nearBed2 = this.nearBed;
            final java.lang.Long var72Arg0_ = xorValue49;

            this.nearBed = nearBed2 | BlockUtil.isBed(var72Arg0_, material);
            boolean nearFarmland2 = this.nearFarmland;

            this.nearFarmland = nearFarmland2 | BlockUtil.isFarmland((org.bukkit.Material)(material));
            boolean nearChest2 = this.nearChest;
            final java.lang.Long var74Arg0_ = xorValue65;

            this.nearChest = nearChest2 | BlockUtil.isChest(var74Arg0_, material);
            boolean nearCake2 = this.nearCake;

            this.nearCake = nearCake2 | BlockUtil.isCake(material);
            boolean nearPath2 = this.nearPath;

            this.nearPath = nearPath2 | BlockUtil.isPath(material);
            boolean nearLantern2 = this.nearLantern;

            this.nearLantern = nearLantern2 | BlockUtil.isLantern(material);
            boolean nearRail2 = this.nearRail;

            this.nearRail = nearRail2 | BlockUtil.isRail(material);
            boolean nearSign2 = this.nearSign;

            this.nearSign = nearSign2 | BlockUtil.isSign(material);
            boolean nearBamboo2 = this.nearBamboo;

            this.nearBamboo = nearBamboo2 | BlockUtil.isBamboo(material);
            boolean nearPressurePlate2 = this.nearPressurePlate;

            this.nearPressurePlate = nearPressurePlate2 | BlockUtil.isPressurePlate(material);
            boolean nearEnchantmentTable2 = this.nearEnchantmentTable;

            this.nearEnchantmentTable = nearEnchantmentTable2 | BlockUtil.isEnchantmentTable(material);
            boolean nearAmethyst2 = this.nearAmethyst;

            this.nearAmethyst = nearAmethyst2 | BlockUtil.isAmethyst(material);
            boolean var133 = this.Vulcan_Zv;

            this.Vulcan_Zv = var133 | BlockUtil.isIronBars((org.bukkit.Material)(material));
            boolean var134 = this.Vulcan_rO;

            this.Vulcan_rO = var134 | BlockUtil.isCactus(material);
         }

         for (Entity entity2 : ((java.lang.Iterable<Entity>) (java.lang.Iterable<?>) this.nearbyEntities)) {
            boolean nearBoat2 = this.nearBoat;
            final java.lang.Long var86Arg0_ = xorValue55;

            this.nearBoat = nearBoat2 | EntityUtil.isBoat(var86Arg0_, entity2);
            if (entity2 instanceof EnderDragon || entity2 instanceof EnderDragonPart) {
               this.data.getActionProcessor().setSinceDragonDamageTicks((Integer)0);
            }
         }

         final java.lang.Long var89Arg0_ = xorValue56;

         this.onClimbable = PlayerUtil.isOnClimbable(var89Arg0_, this.data);

         final java.lang.Long var90Arg0_ = xorValue63;

         this.inWeb = PlayerUtil.isInWeb(var90Arg0_, this.data);

         final java.lang.Long var91Arg1_ = xorValue50;
         this.inLiquid = PlayerUtil.isInLiquid(this.data, var91Arg1_);

         char var10003 = (char)var30;

         java.lang.Integer var10006Arg1 = null;
         java.lang.Integer var10006Arg2 = null;
         final java.lang.Integer var10006Arg3 = Integer.valueOf((short)var31);
         var10006Arg2 = Integer.valueOf(var10003);
         var10006Arg1 = var29;

         this.fullySubmerged = PlayerUtil.isFullySubmerged(this.data, var10006Arg1, var10006Arg2, var10006Arg3);
      }

      if (this.nearBoat
         || this.nearShulker
         || this.nearTrapdoor
         || this.nearCarpet
         || this.nearBrewingStand
         || this.nearRepeater
         || this.nearDaylightSensor
         || this.nearSkull
         || this.nearLilyPad
         || this.nearFlowerPot) {
         this.serverAirTicks = 0;
      }
   }

   public void handleVehicleMove(WrapperPlayClientVehicleMove wrapperPlayClientVehicleMove, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue66 = var9 ^ 56391348712045L;
      long xorValue67 = var9 ^ 5514190733375L;
      long xorValue68 = var9 ^ 76131688563551L;
      long xorValue69 = var9 ^ 121249629936844L;

      this.vehicleTicks++;
      this.lastBukkitVehicle = this.bukkitVehicle;

      if (this.data.getPlayer() != null) {
         this.bukkitVehicle = this.data.getPlayer().getVehicle();
      }

      if (this.lastBukkitVehicle != this.bukkitVehicle) {
         this.vehicleTicks = 0;
      }

      this.vehicleX = wrapperPlayClientVehicleMove.getPosition().getX();
      this.vehicleY = wrapperPlayClientVehicleMove.getPosition().getY();
      this.vehicleZ = wrapperPlayClientVehicleMove.getPosition().getZ();
      this.lastVehicleDeltaX = this.vehicleDeltaX;
      this.lastVehicleDeltaY = this.vehicleDeltaY;
      this.lastVehicleDeltaZ = this.vehicleDeltaZ;
      this.vehicleDeltaX = this.vehicleX - this.lastVehicleX;
      this.vehicleDeltaY = this.vehicleY - this.lastVehicleY;
      this.vehicleDeltaZ = this.vehicleZ - this.lastVehicleZ;
      double vehicleDeltaX2 = this.vehicleDeltaX;
      java.lang.Double var10004Arg0 = null;
      final java.lang.Double vehicleDeltaZ2 = this.vehicleDeltaZ;
      var10004Arg0 = vehicleDeltaX2;

      this.vehicleDeltaXZ = MathUtil.hypot(var10004Arg0, vehicleDeltaZ2);

      if (ServerUtil.isLowerThan1_13()
         && ServerUtil.isHigherThan1_9()) {
         World world2 = this.world;
         int var10003 = NumberConversions.floor(this.vehicleX);
         int var41 = NumberConversions.floor(this.vehicleY);
         int var10005 = NumberConversions.floor(this.vehicleZ);
         java.lang.Long var10008Arg0 = null;

         java.lang.Integer var10008Arg2 = null;
         java.lang.Integer var10008Arg3 = null;
         java.lang.Integer var10008Arg4 = null;
         final java.lang.Integer var10008Arg5 = 1;
         var10008Arg4 = var10005;
         var10008Arg3 = var41;
         var10008Arg2 = var10003;

         var10008Arg0 = xorValue66;

         this.vehicleBlocks = BlockUtil.getNearbyBlocksAsync(
            var10008Arg0, world2, var10008Arg2, var10008Arg3, var10008Arg4, var10008Arg5
         );
      }

      if (this.vehicleBlocks != null) {
         this.vehicleNearIce = this.vehicleNearLiquid = this.vehicleNearPiston = this.vehicleNearSlime = this.vehicleNearBubbleColumn = this.vehicleNearBed = false;

         for (Material material : ((java.lang.Iterable<Material>) (java.lang.Iterable<?>) this.vehicleBlocks)) {
            boolean vehicleNearIce2 = this.vehicleNearIce;

            final java.lang.Long var28Arg1__ = xorValue69;
            this.vehicleNearIce = vehicleNearIce2 | BlockUtil.isIce(material, var28Arg1__);
            this.vehicleNearLiquid = this.vehicleNearLiquid | BlockUtil.isLiquid(material);
            this.vehicleNearPiston = this.vehicleNearPiston | BlockUtil.isPiston(material);
            this.vehicleNearSlime = this.vehicleNearSlime | BlockUtil.isSlime(material);
            boolean vehicleNearBubbleColumn2 = this.vehicleNearBubbleColumn;

            this.vehicleNearBubbleColumn = vehicleNearBubbleColumn2 | BlockUtil.isBubbleColumn((org.bukkit.Material)(material));
            boolean vehicleNearBed2 = this.vehicleNearBed;
            final java.lang.Long var30Arg0_ = xorValue67;

            this.vehicleNearBed = vehicleNearBed2 | BlockUtil.isBed(var30Arg0_, material);
         }

         final java.util.List<Material> vehicleBlocks2 = this.vehicleBlocks;
         final java.util.function.Predicate predicate7 = ((java.util.function.Predicate<org.bukkit.Material>) (BlockUtil::isAir));
         final java.lang.Long var31Arg2 = xorValue68;
         this.vehicleInAir = StreamUtil.allMatch((Collection)((java.lang.Object) vehicleBlocks2), predicate7, var31Arg2);
      }

      this.boatsAround = 0;
      this.vehicleNearEntity = false;
      this.Vulcan_v = false;
      if (!Vulcan.INSTANCE.method_4e4356ff6d51() && this.nearbyEntities != null) {
         for (Entity entity2 : ((java.lang.Iterable<Entity>) (java.lang.Iterable<?>) this.nearbyEntities)) {
            if (entity2 instanceof Boat) {
               this.boatsAround++;
            }

            if ((this.bukkitVehicle == null || !this.bukkitVehicle.getPassengers().contains(entity2))
               && (this.bukkitVehicle == null || this.bukkitVehicle.getEntityId() != entity2.getEntityId())) {
               if (entity2 instanceof LivingEntity) {
                  this.vehicleNearEntity = true;
               }

               if (EntityUtil.isHappyGhast((org.bukkit.entity.Entity)(entity2))) {
                  this.Vulcan_v = true;
               }
            }
         }
      }

      if (this.vehicleNearIce) {
         this.sinceVehicleNearIceTicks = 0;
      } else {
         this.sinceVehicleNearIceTicks++;
      }

      if (this.vehicleNearPiston) {
         this.sinceVehicleNearPistonTicks = 0;
      } else {
         this.sinceVehicleNearPistonTicks++;
      }

      if (this.vehicleNearBed) {
         this.sinceVehicleNearBedTicks = 0;
      } else {
         this.sinceVehicleNearBedTicks++;
      }

      if (this.vehicleNearLiquid) {
         this.sinceVehicleNearLiquidTicks = 0;
      } else {
         this.sinceVehicleNearLiquidTicks++;
      }

      if (this.vehicleNearSlime) {
         this.sinceVehicleNearSlimeTicks = 0;
      } else {
         this.sinceVehicleNearSlimeTicks++;
      }

      if (this.vehicleNearBubbleColumn) {
         this.sinceVehicleNearBubbleColumnTicks = 0;
      } else {
         this.sinceVehicleNearBubbleColumnTicks++;
      }

      if (this.vehicleInAir) {
         this.vehicleAirTicks++;
      } else {
         this.vehicleAirTicks = 0;
      }

      if (this.Vulcan_v) {
         this.vehicleAirTicks = 0;
      }

      this.lastVehicleX = this.vehicleX;
      this.lastVehicleY = this.vehicleY;
      this.lastVehicleZ = this.vehicleZ;
   }

   public void handleFlyingTicks(long var1) {
      this.sinceGroundSpeedFailTicks++;
      this.ticksSinceGhostBlockSetback++;
      this.sinceFishingRodTicks++;
      this.sinceAttributeModifierTicks++;
      this.sinceSetbackTicks++;
      if (this.clientOnGround) {
         this.clientGroundTicks++;
      } else {
         this.clientGroundTicks = 0;
      }

      if (!this.clientOnGround) {
         this.clientAirTicks++;
      } else {
         this.clientAirTicks = 0;
      }
   }

   public void handlePositionTicks(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue70 = var7 ^ 43123896345713L;
      long xorValue71 = var7 ^ 7512986137200L;
      long xorValue72 = var7 ^ 100399245367215L;
      long xorValue73 = var7 ^ 105442103577934L;
      long xorValue74 = var7 ^ 50478195243065L;
      long xorValue75 = var7 ^ 107779283132060L;
      long xorValue76 = var7 ^ 68588571902301L;

      this.sinceFlagTicks++;
      this.sinceFuckingEntityTicks++;
      if (this.touchingAir) {
         this.serverAirTicks++;
      } else {
         this.serverAirTicks = 0;
      }

      if (this.mathematicallyOnGround) {
         this.serverGroundTicks++;
      } else {
         this.serverGroundTicks = 0;
      }

      if (ServerUtil.isHigherThan1_13()) {
         this.Vulcan_m = this.blockBelowModern != null && this.blockBelowModern.isSolid() && !BlockUtil.isLiquid(this.blockBelowModern);
      } else {
         this.Vulcan_m = this.blockBelow != null && this.blockBelow.isSolid() && !BlockUtil.isLiquid(this.blockBelow);
      }

      if (!this.Vulcan_m) {
         this.Vulcan_D++;
      } else {
         this.Vulcan_D = 0;
      }

      if (this.flySpeed > 0.11F) {
         this.sinceHighFlySpeedTicks = 0;
      } else {
         this.sinceHighFlySpeedTicks++;
      }

      if (!this.nearSlime
         && (this.blockBelow == null || !BlockUtil.isSlime(this.blockBelow))
         && (this.blockBelow2 == null || !BlockUtil.isSlime(this.blockBelow2))
         && (this.blockBelow3 == null || !BlockUtil.isSlime(this.blockBelow3))
         && (this.blockBelowModern == null || !BlockUtil.isSlime(this.blockBelowModern))
         && (this.blockBelow2Modern == null || !BlockUtil.isSlime(this.blockBelow2Modern))
         && (this.blockBelow3Modern == null || !BlockUtil.isSlime(this.blockBelow3Modern))) {
         this.sinceNearSlimeTicks++;
      } else {
         this.sinceNearSlimeTicks = 0;
      }

      this.sinceWaterLogTicks++;
      if (this.nearIce) {
         this.sinceNearIceTicks = 0;
      } else {
         this.sinceNearIceTicks++;
      }

      if (this.nearBoat) {
         this.Vulcan_dJ = 0;
      } else {
         this.Vulcan_dJ++;
      }

      if (this.nearShulker) {
         this.Vulcan_G = 0;
      } else {
         this.Vulcan_G++;
      }

      if ((!this.data.getActionProcessor().isHasSpeed())
         && (!this.data.getActionProcessor().method_74546ed9c1f6())) {
         this.sinceSpeedTicks++;
      } else {
         this.sinceSpeedTicks = 0;
      }

      if (ServerUtil.isHigherThan1_8()
         && (this.data.getPlayer() != null)
         && (this.data.getPlayer().getGameMode() == GameMode.SPECTATOR)) {
         this.sinceSpectatorTicks = 0;
      } else {
         this.sinceSpectatorTicks++;
      }

      if (this.nearBed) {
         this.sinceNearBedTicks = 0;
      } else {
         this.sinceNearBedTicks++;
      }

      if (this.nearFarmland) {
         this.sinceNearFarmlandTicks = 0;
      } else {
         this.sinceNearFarmlandTicks++;
      }

      if (this.nearSlab) {
         this.sinceNearSlabTicks = 0;
      } else {
         this.sinceNearSlabTicks++;
      }

      if (this.Vulcan_d) {
         this.Vulcan_d9 = 0;
      } else {
         this.Vulcan_d9++;
      }

      if (this.nearPiston) {
         this.sinceNearPistonTicks = 0;
      } else {
         this.sinceNearPistonTicks++;
      }

      if (this.collidingEntity) {
         this.sinceEntityCollisionTicks = 0;
      } else {
         this.sinceEntityCollisionTicks++;
      }

      if ((!this.data.getActionProcessor().isHasJumpBoost())
         && (!this.data.getActionProcessor().method_ae9e1c718b83())) {
         this.sinceJumpBoostTicks++;
      } else {
         this.sinceJumpBoostTicks = 0;
      }

      if (this.collidingVertically) {
         this.sinceCollidingVerticallyTicks = 0;
      } else {
         this.sinceCollidingVerticallyTicks++;
      }

      if (this.collidingHorizontally) {
         this.sinceCollidingHorizontallyTicks = 0;
      } else {
         this.sinceCollidingHorizontallyTicks++;
      }

      if (this.nearFrostedIce) {
         this.sinceNearFrostedIceTicks = 0;
      } else {
         this.sinceNearFrostedIceTicks++;
      }

      if (this.nearFence) {
         this.sinceNearFenceTicks = 0;
      } else {
         this.sinceNearFenceTicks++;
      }

      if (this.onIce) {
         this.sinceIceTicks = 0;
      } else {
         this.sinceIceTicks++;
      }

      if (this.nearTrapdoor) {
         this.sinceTrapdoorTicks = 0;
      } else {
         this.sinceTrapdoorTicks++;
      }

      if (this.nearWeb) {
         this.sinceWebTicks = 0;
      } else {
         this.sinceWebTicks++;
      }

      if (this.nearClimbable) {
         this.sinceNearClimbableTicks = 0;
      } else {
         this.sinceNearClimbableTicks++;
      }

      if (!this.nearShulker && !this.nearShulkerBox) {
         this.sinceNearShulkerBoxTicks++;
      } else {
         this.sinceNearShulkerBoxTicks = 0;
      }

      if (this.nearScaffolding) {
         this.sinceNearScaffoldingTicks = 0;
      } else {
         this.sinceNearScaffoldingTicks++;
      }

      if (!this.inLiquid && !this.nearLiquid && !this.inBubbleColumn && !this.nearBubbleColumn) {
         this.sinceLiquidTicks++;
      } else {
         this.sinceLiquidTicks = 0;
      }

      if (this.onClimbable) {
         this.climbableTicks++;
      } else {
         this.climbableTicks = 0;
      }

      if (this.nearStair) {
         this.sinceNearStairTicks = 0;
      } else {
         this.sinceNearStairTicks++;
      }

      if ((this.blocksAround != null)
         && StreamUtil.anyMatch((Collection)this.blocksAround, (Predicate)(((java.util.function.Predicate<org.bukkit.Material>) (BlockUtil::isSlime))), (Long)xorValue75)) {
         this.sinceAroundSlimeTicks = 0;
      } else {
         this.sinceAroundSlimeTicks++;
      }

      if ((this.blocksAround != null)
         && StreamUtil.anyMatch((Collection)this.blocksAround, (Predicate)(((java.util.function.Predicate<org.bukkit.Material>) (BlockUtil::isPiston))), (Long)xorValue75)) {
         this.sinceAroundPistonTicks = 0;
      } else {
         this.sinceAroundPistonTicks++;
      }

      if ((this.blocksAround != null)
         && StreamUtil.anyMatch((Collection)this.blocksAround, (Predicate)(((java.util.function.Predicate<org.bukkit.Material>) (BlockUtil::isSlab))), (Long)xorValue75)) {
         this.sinceAroundSlabTicks = 0;
      } else {
         this.sinceAroundSlabTicks++;
      }

      boolean onLiquid2 = ((this.blocksBelow != null)
         && StreamUtil.allMatch((Collection)this.blocksBelow, (Predicate)(((java.util.function.Predicate<org.bukkit.Material>) (BlockUtil::isLiquid))), (Long)xorValue70));

      this.onLiquid = onLiquid2;
      if (this.onLiquid) {
         this.Vulcan_dt++;
      } else {
         this.Vulcan_dt = 0;
      }

      if (this.data.getPlayer() != null) {
         if ((!this.data.getPlayer().isInsideVehicle())
            && (this.data.getPlayer().getVehicle() == null)) {
            this.sinceVehicleTicks++;
         } else {
            this.sinceVehicleTicks = 0;
         }
      }

      this.sinceFireworkTicks++;

      if (this.data.getPlayer() != null) {
         if (!this.data.getPlayer().getAllowFlight() && !this.allowFlight) {
            this.sinceFlyingTicks++;
         } else {
            this.sinceFlyingTicks = 0;
         }
      }

      if (!(ServerUtil.isHigherThan1_9())) { return; }

      if ((!this.data.getActionProcessor().isHasSlowFalling())
         && (!this.data.getActionProcessor().method_c25a68d47cdb())) {
         this.sinceSlowFallingTicks++;
      } else {
         this.sinceSlowFallingTicks = 0;
      }

      if ((!PlayerUtil.isSwimming((Long)xorValue71, this.data))
         && (!this.data.getActionProcessor().method_afaed3ece28f())) {
         this.sinceSwimmingTicks++;
      } else {
         this.sinceSwimmingTicks = 0;
      }

      if ((!this.data.getActionProcessor().isBukkitGliding())
         && (!this.data.getActionProcessor().isPacketGliding())) {
         this.sinceGlidingTicks++;
      } else {
         this.sinceGlidingTicks = 0;
      }

      if (PlayerUtil.isGliding((Long)xorValue72, this.data)) {
         this.glidingTicks++;
      } else {
         this.glidingTicks = 0;
      }

      if ((PlayerUtil.isGliding((Long)xorValue72, this.data) || this.data.getActionProcessor().isPacketGliding())) {
         this.lastGlidingDeltaXZ = this.deltaXZ;
      }

      if ((ServerUtil.isHigherThan1_16() && this.nearSoulSand)
         && (this.data.getActionProcessor().getBoots() != null)
         && (this.data.getActionProcessor().getBoots().getEnchantmentLevel(Enchantment.SOUL_SPEED) > 0)) {
         this.sinceSoulSpeedTicks = 0;
      } else {
         this.sinceSoulSpeedTicks++;
      }

      if (this.data.getActionProcessor().isWearingElytra()) {
         this.sinceElytraTicks = 0;
      } else {
         this.sinceElytraTicks++;
      }

      if ((!PlayerUtil.isRiptiding(this.data, (Long)xorValue76))
         && (!this.data.getActionProcessor().method_e10218415f2e())) {
         this.sinceRiptideTicks++;
      } else {
         this.sinceRiptideTicks = 0;
      }

      if (this.nearHoney) {
         this.sinceHoneyTicks = 0;
      } else {
         this.sinceHoneyTicks++;
      }

      if ((!this.data.getActionProcessor().isHasLevitation())
         && (!this.data.getActionProcessor().method_15e979a5ad00())) {
         this.sinceLevitationTicks++;
      } else {
         this.sinceLevitationTicks = 0;
      }

      if (PlayerUtil.hasDolphinsGrace(this.data, (Long)xorValue74)) {
         this.sinceDolphinsGraceTicks = 0;
      } else {
         this.sinceDolphinsGraceTicks++;
      }

      if (!this.inBubbleColumn && !this.nearBubbleColumn) {
         this.sinceBubbleColumnTicks++;
      } else {
         this.sinceBubbleColumnTicks = 0;
      }

      if (PlayerUtil.isHoldingTridentWithRiptide(this.data, (Long)xorValue73)) {
         this.Vulcan_R = 0;
      } else {
         this.Vulcan_R++;
      }
   }

   public void handleBlockDig(WrapperPlayClientPlayerDigging wrapperPlayClientPlayerDigging, long var2) { if ((this.data.getPlayer() == null || (!(ServerUtil.isHigherThan1_9()) || wrapperPlayClientPlayerDigging.getAction() != DiggingAction.RELEASE_USE_ITEM))) { return; }

      boolean var12 = this.sinceLiquidTicks < 30 || this.sinceWaterLogTicks < 30;

      boolean var13 = this.data.getPlayer().getPlayerWeather() == WeatherType.DOWNFALL;

      boolean hasStorm2 = this.data.getPlayer().getWorld().hasStorm();

      boolean var15 = this.data.getActionProcessor().getSinceBucketEmptyTicks() < 20;
      if (!var12 && !hasStorm2 && !var13 && !var15 && !this.data.getActionProcessor().method_e56a60eec665()) {
         return;
      }

      if (this.Vulcan_R < 20) {
         this.sinceRiptideTicks = 0;
      }
   }

   public boolean isNearGround(long var1) {
      if (ServerUtil.isHigherThan1_13()) {
         if (this.blockBelowModern != null && this.blockBelow2Modern != null) {
            return !BlockUtil.isAir(this.blockBelowModern) || !BlockUtil.isAir(this.blockBelow2Modern);
         }
      } else if (this.blockBelow != null && this.blockBelow2 != null) {
         return !BlockUtil.isAir(this.blockBelow) || !BlockUtil.isAir(this.blockBelow2);
      }

      return false;
   }

   public void handleArmAnimation(long var1) { if ((this.data.getPlayer() == null || !(ServerUtil.isHigherThan1_9()))) { return; }

      if (this.data.getPlayer().getInventory().getItemInMainHand().getType().toString().contains("FIREWORK")) {
         this.sinceFireworkTicks = 0;
      }

      if (this.data.getPlayer().getInventory().getItemInOffHand().getType().toString().contains("FIREWORK")) {
         this.sinceFireworkTicks = 0;
      }
   }

   public boolean isNearGroundModern(long var1) {
      return this.blockBelowModern != null && this.blockBelow2Modern != null && this.blockBelow3Modern != null
      ? !BlockUtil.isAir(this.blockBelowModern)
      || !BlockUtil.isAir(this.blockBelow2Modern)
      || !BlockUtil.isAir(this.blockBelow3Modern)
      : false;
   }

   public boolean isAirBelow(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue77 = var7 ^ 137737329323068L;

      if (ServerUtil.isHigherThan1_13()) {
         return (this.blocksBelow != null && this.blocksUnderModern != null)
         && StreamUtil.allMatch((Collection)this.blocksBelow, (Predicate)(((java.util.function.Predicate<org.bukkit.Material>) (BlockUtil::isAir))), (Long)xorValue77)
         && StreamUtil.allMatch((Collection)this.blocksUnderModern, (Predicate)(((java.util.function.Predicate<org.bukkit.Material>) (BlockUtil::isAir))), (Long)xorValue77);
      }

      return (this.blocksBelow != null)
      && StreamUtil.allMatch((Collection)this.blocksBelow, (Predicate)(((java.util.function.Predicate<org.bukkit.Material>) (BlockUtil::isAir))), (Long)xorValue77);
   }

   public double getAcceleration() {
      return Math.abs(this.deltaXZ - this.lastDeltaXZ);
   }

   public void handleFishingRod() {
      TickManager tickManager = Vulcan.INSTANCE.getTickManager();

      this.lastPulledByFishingRod = tickManager.getTicks();
      this.sinceFishingRodTicks = 0;
   }

   public void handleWaterlogged() {
      this.sinceWaterLogTicks = 0;
      TickManager tickManager = Vulcan.INSTANCE.getTickManager();

      this.lastWaterLogged = tickManager.getTicks();
   }

   private void handleGhostBlock(long var1) {
      boolean var59;
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue78 = var7 ^ 108764603886841L;
      long xorValue79 = var7 ^ 41019720381699L;
      long xorValue80 = var7 ^ 82178060895023L;
      int var13 = (int)((var7 ^ 82178060895023L) >>> 32);
      int var14 = (int)(xorValue80 << 32 >>> 48);
      int var15 = (int)(xorValue80 << 48 >>> 48);

      { if ((this.data.getPlayer() == null || !(Config.GHOST_BLOCK_FIX))) { return; }
         {
            final java.lang.Long var23Arg0_ = xorValue79;
            if (!(ServerUtil.getTPS(var23Arg0_) < Config.GHOST_BLOCK_MIN_TPS)) {
               if (this.data.getPlayer().hasPermission("vulcan.bypass.ghostblock")) {
               }

               if (this.data.getUser().getClientVersion().isOlderThan(ClientVersion.V_1_17) && (ServerUtil.isHigherThan1_17() && Config.Vulcan_gV) && (this.getY() < 5.0)) {
                  return;
               }

               boolean var17 = this.data.getExemptProcessor().isAnyExempt((Long)xorValue78, new ExemptType[]{
                     ExemptType.LAGGED_NEAR_GROUND,
                     ExemptType.BLOCK_PLACE_FAST,
                     ExemptType.NOT_MOVING,
                     ExemptType.LAGGED_NEAR_GROUND_MODERN,
                     ExemptType.FLIGHT,
                     ExemptType.TELEPORT,
                     ExemptType.SWIMMING,
                     ExemptType.DEATH
               });
               if (!Config.IGNORE_GEYSER_CLIENT_BRAND || !this.data.getClientBrand().toLowerCase().contains("geyser")) {
                  if (Config.IGNORE_GEYSER_PREFIXES) {
                     var59 = (this.data.getUsername().startsWith(Config.IGNORE_GEYSER_PREFIX)) || ((this.data.getPlayer() != null) && ((this.data.getUUID().toString().startsWith("00000"))));
                  } else {
                     var59 = (this.data.getPlayer() != null) && ((this.data.getUUID().toString().startsWith("00000")));
                  }
               } else {
                  var59 = true;
               }

               boolean var18 = var59;
               boolean var19 = this.serverAirTicks > Config.GHOST_BLOCK_MIN_TICKS && this.clientGroundTicks >= 1 && this.serverGroundTicks >= 1;
               if (var19 && !var17 && !var18) {
                  if (++this.ghostBlockBuffer > Config.GHOST_BLOCK_MAX_BUFFER) {
                     if (Config.ENABLE_API) {
                        VulcanGhostBlockEvent vulcanGhostBlockEvent = new VulcanGhostBlockEvent(this.data.getPlayer());
                        Bukkit.getPluginManager().callEvent(vulcanGhostBlockEvent);
                        if (vulcanGhostBlockEvent.isCancelled()) {
                           return;
                        }
                     }

                     if (Config.GHOST_BLOCK_SETBACK) {
                        if (this.data.getPositionProcessor().getSetbackX() == 0.0) {
                           if (this.data.getPositionProcessor().getSetbackY() != 0.0) {
                              this.data.method_0d39c1151111((Boolean)true);
                              this.ticksSinceGhostBlockSetback = 0;
                              this.Vulcan_ZL++;
                              TickManager tickManager = Vulcan.INSTANCE.getTickManager();
                              this.lastGhostBlockSetback = tickManager.getTicks();
                           } else { if (this.data.getPositionProcessor().getSetbackZ() != 0.0) {
                                 this.data.method_0d39c1151111((Boolean)true);
                                 this.ticksSinceGhostBlockSetback = 0;
                                 this.Vulcan_ZL++;
                                 TickManager tickManager = Vulcan.INSTANCE.getTickManager();
                                 this.lastGhostBlockSetback = tickManager.getTicks();
                              } }
                        } else {
                           this.data.method_0d39c1151111((Boolean)true);
                           this.ticksSinceGhostBlockSetback = 0;
                           this.Vulcan_ZL++;
                           TickManager tickManager = Vulcan.INSTANCE.getTickManager();
                           this.lastGhostBlockSetback = tickManager.getTicks();
                        }
                     }

                     if (Config.GHOST_BLOCK_MESSAGE_ENABLED) {
                        Player player2 = this.data.getPlayer();
                        short var75 = (short)var14;

                        final java.lang.String ghosT_BLOCK_MESSAGE = Config.GHOST_BLOCK_MESSAGE;
                        final java.lang.Integer var10006Arg3_ = Integer.valueOf((short)var15);
                        java.lang.Integer var10006Arg1_ = Integer.valueOf(var75);
                        java.lang.Integer var10006Arg0_ = var13;

                        player2.sendMessage(ColorUtil.translate(var10006Arg0_, var10006Arg1_, ghosT_BLOCK_MESSAGE, var10006Arg3_));
                     }

                     if (Config.GHOST_BLOCK_STAFF_MESSAGE_ENABLED) {
                        AlertManager alertManager = Vulcan.INSTANCE.getAlertManager();
                        String var72 = Config.GHOST_BLOCK_STAFF_MESSAGE
                        .replaceAll("%x%", Integer.toString(this.blockX))
                        .replaceAll("%y%", Integer.toString(this.blockY))
                        .replaceAll("%z%", Integer.toString(this.blockZ))
                        .replaceAll("%ticks%", Integer.toString(this.serverAirTicks));

                        String var73 = var72.replaceAll("%world%", this.data.getPlayer().getWorld().getName());

                        alertManager.sendMessage(var73.replaceAll("%player%", this.data.getUsername()));
                     }

                     if (Config.GHOST_BLOCK_PRINT_TO_CONSOLE) {
                        Logger logger = Vulcan.INSTANCE.getPlugin().getLogger();
                        Level info = Level.INFO;
                        String var76 = Config.GHOST_BLOCK_CONSOLE_MESSAGE.replaceAll("%ticks%", Integer.toString(this.serverAirTicks));

                        var76 = var76.replaceAll("%player%", this.data.getUsername());

                        String var79 = var76.replaceAll("%world%", this.data.getPlayer().getWorld().getName())
                        .replaceAll("%z%", Integer.toString(this.blockZ))
                        .replaceAll("%y%", Integer.toString(this.blockY))
                        .replaceAll("%x%", Integer.toString(this.blockX));
                        short var10005 = (short)var14;

                        final java.lang.Integer var10007Arg3 = Integer.valueOf((short)var15);
                        java.lang.Integer var10007Arg1 = Integer.valueOf(var10005);
                        java.lang.Integer var10007Arg0 = var13;

                        logger.log(info, ColorUtil.translate(var10007Arg0, var10007Arg1, var79, var10007Arg3));
                     }

                     this.serverAirTicks = 0;
                     this.ghostBlockBuffer = 0.0;
                  }
               } else if (this.ghostBlockBuffer > 0.0) {
                  this.ghostBlockBuffer = this.ghostBlockBuffer - Config.GHOST_BLOCK_BUFFER_DECAY;
               }

               return;
            }
         } }
   }

   public void handleAbilities(WrapperPlayServerPlayerAbilities wrapperPlayServerPlayerAbilities, long var2) {
      WrapperPlayServerPlayerAbilities wrapperPlayServerPlayerAbilities2 = wrapperPlayServerPlayerAbilities;
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue81 = var9 ^ 14587211883804L;

      ConfirmationProcessor confirmationProcessor = this.data.getConfirmationProcessor();
      final java.lang.Long var14Arg0_ = xorValue81;
      final java.lang.Runnable runnable = ((java.lang.Runnable) (() -> {
            this.sinceFlyingTicks = 0;
            TickManager tickManager = Vulcan.INSTANCE.getTickManager();

            this.lastServerAbilities = tickManager.getTicks();
            this.allowFlight = wrapperPlayServerPlayerAbilities2.isFlightAllowed();
            this.flySpeed = wrapperPlayServerPlayerAbilities2.getFlySpeed() * 2.0F;
      }));
      confirmationProcessor.runAfterLatestConfirmation((long)(var14Arg0_), (java.lang.Runnable)(runnable));
   }

   public boolean isOnSoulSand(long var1) { if (ServerUtil.isHigherThan1_13()) {
         return (this.nearbyBlocksModern != null && !this.nearbyBlocksModern.isEmpty())
         && BlockUtil.isSoulSandOnly((Material)((Material)this.nearbyBlocksModern.get(16)));
      }

      return (this.nearbyBlocks != null && !this.nearbyBlocks.isEmpty())
      && BlockUtil.isSoulSandOnly((Material)((Material)this.nearbyBlocks.get(16)));
   }

   public boolean isOnHoney(long var1) {
      long var7 = var1;
      var7 = a ^ var7;

      if (ServerUtil.isHigherThan1_13()) {
         List<Material> nearbyBlocksModern3 = this.nearbyBlocksModern;
         if (var7 >= 0L) {
            if (this.nearbyBlocksModern == null) {
               return false;
            }

            nearbyBlocksModern3 = this.nearbyBlocksModern;
         }

         boolean onHoney = nearbyBlocksModern3.isEmpty();
         if (var7 >= 0L) {
            if (onHoney) {
               return false;
            }

            onHoney = BlockUtil.isHoneyBlock((org.bukkit.Material)((Material)((Material)this.nearbyBlocksModern.get(16))));
         }

         return onHoney;
      }

      List<Material> nearbyBlocks3 = this.nearbyBlocks;
      if (var7 >= 0L) {
         if (this.nearbyBlocks == null) {
            return false;
         }

         nearbyBlocks3 = this.nearbyBlocks;
      }

      boolean onHoney2 = nearbyBlocks3.isEmpty();
      if (var7 > 0L) {
         if (onHoney2) {
            return false;
         }

         onHoney2 = BlockUtil.isHoneyBlock((org.bukkit.Material)((Material)((Material)this.nearbyBlocks.get(16))));
      }

      return onHoney2;
   }

   public void setback(long var1) {
      me.frep.vulcan.spigot.data.processor.PositionProcessor positionProcessor;
      int sinceSetbackTicks2;

      long var17;
      int var10000;
      {
         var17 = var1;
         var17 = a ^ var17;
         byte var9 = 40;
         if (this.y < this.setbackY) {
            var10000 = (Config.SETBACK_LOWER_POSITION ? 1 : 0);
            if (!(var17 <= 0L)) {
               if (Config.SETBACK_LOWER_POSITION) {
                  return;
               }
               PositionProcessor positionProcessor2 = this.data.getPositionProcessor();

               byte var10001 = 0;

               Object[] objectArray = new Object[var10001];
               double var25;
               var10000 = (var25 = positionProcessor2.getSetbackX() - 0.0) == 0.0 ? 0 : (var25 < 0.0 ? -1 : 1);
            }
         } else {
            PositionProcessor positionProcessor2 = this.data.getPositionProcessor();
            byte var10001 = var9;
            if (var17 > 0L) {
               var10001 = 0;
            }
            Object[] objectArray = new Object[var10001];
            double var25;
            var10000 = (var25 = positionProcessor2.getSetbackX() - 0.0) == 0.0 ? 0 : (var25 < 0.0 ? -1 : 1);
         }
      }

      Object[] objectArray2;

      if (var10000 == 0) {
         positionProcessor = this.data.getPositionProcessor();
         sinceSetbackTicks2 = 0;
         if (!(var17 < 0L)) {
            if (positionProcessor.getSetbackY() == 0.0) {
               objectArray2 = new Object[0];
               positionProcessor = this.data.getPositionProcessor();
               sinceSetbackTicks2 = 0;
               if (!(var17 <= 0L)) {
                  if (positionProcessor.getSetbackZ() == 0.0) {
                     return;
                  }
                  positionProcessor = this;
                  sinceSetbackTicks2 = 0;
               }
            } else {
               positionProcessor = this;
               sinceSetbackTicks2 = 0;
            }
         }
      } else {
         positionProcessor = this;
         sinceSetbackTicks2 = 0;
      }

      positionProcessor.sinceSetbackTicks = sinceSetbackTicks2;

      Object[] objectArray3 = new Object[1];
      objectArray2 = objectArray3;
      objectArray3[0] = true;

      Object[] objectArray4 = objectArray2;
      this.data.method_0d39c1151111((Boolean)objectArray4[0]);
   }

   public void handleUnloadedChunk(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue82 = var7 ^ 92012293433153L;
      if ((!(Config.UNLOADED_CHUNK_SETBACK) || this.data.getPlayer() == null)) { return; }

      boolean var40 = (this.data.getExemptProcessor().isAnyExempt((Long)xorValue82, new ExemptType[]{
            ExemptType.JOINED,
            ExemptType.TELEPORT,
            ExemptType.WORLD_CHANGE,
            ExemptType.LIQUID,
            ExemptType.CHUNK,
            ExemptType.WORLD_CHANGE,
            ExemptType.FLIGHT,
            ExemptType.ELYTRA,
            ExemptType.GLIDING,
            ExemptType.SLOW_FALLING
      })) || (!(this.data.getActionProcessor().getPositionTicksExisted() >= 20) || ((this.data.getActionProcessor().isTeleporting())));

      boolean var12 = var40;
      double var13 = Math.abs(Math.abs(this.deltaY) - 0.09800000190734881);
      if (this.deltaY < -0.09F && !this.clientOnGround && !var12 && var13 < 0.005) {
         if (++this.unloadedChunkBuffer > Config.MAX_UNLOADED_CHUNK_TICKS) {
            float yaw = this.data.getRotationProcessor().getYaw();

            float pitch = this.data.getRotationProcessor().getPitch();
            Location location = new Location(this.world, this.setbackX, this.setbackY, this.setbackZ, yaw, pitch);

            SchedulerUtil.runTask((Runnable)(((java.lang.Runnable) (() -> {
                  this.data.getPlayer().teleport(location, TeleportCause.UNKNOWN);
            }))));
            if (!Config.UNLOADED_CHUNK_SETBACK_MESSAGE.isEmpty()) {
               AlertManager alertManager = Vulcan.INSTANCE.getAlertManager();
               String var10001 = Config.UNLOADED_CHUNK_SETBACK_MESSAGE
               .replaceAll("%x%", Integer.toString(this.blockX))
               .replaceAll("%y%", Integer.toString(this.blockY))
               .replaceAll("%z%", Integer.toString(this.blockZ))
               .replaceAll("%ticks%", Integer.toString(this.serverAirTicks));

               var10001 = var10001.replaceAll("%world%", this.data.getPlayer().getWorld().getName());

               alertManager.sendMessage(var10001.replaceAll("%player%", this.data.getPlayer().getName()));
            }

            this.unloadedChunkBuffer = 0.0;
         } else if (this.unloadedChunkBuffer > 0.0) {
            this.unloadedChunkBuffer -= 0.025;
         }
      }

      return;
   }

   public void method_85779d812875(Runnable runnable2) {
      this.Vulcan_rf.add(runnable2);
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public void queuePositionTask(Runnable runnable2) {
      method_85779d812875(runnable2);
   }

   public void method_e8d21df51bbc() {
      this.Vulcan_rf.forEach(((java.util.function.Consumer<java.lang.Runnable>) (Runnable::run)));
      this.Vulcan_rf.clear();
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public void runQueuedPositionTasks() {
      method_e8d21df51bbc();
   }

   public PlayerData getData() {
      return this.data;
   }

   public boolean isNearFence() {
      return this.nearFence;
   }

   public boolean isNearLiquid() {
      return this.nearLiquid;
   }

   public boolean isNearSlime() {
      return this.nearSlime;
   }

   public boolean isNearSoulSand() {
      return this.nearSoulSand;
   }

   public boolean isNearClimbable() {
      return this.nearClimbable;
   }

   public boolean isNearWeb() {
      return this.nearWeb;
   }

   public boolean isNearLilyPad() {
      return this.nearLilyPad;
   }

   public boolean isNearDaylightSensor() {
      return this.nearDaylightSensor;
   }

   public boolean isNearBrewingStand() {
      return this.nearBrewingStand;
   }

   public boolean isNearWall() {
      return this.nearWall;
   }

   public boolean isNearStair() {
      return this.nearStair;
   }

   public boolean isNearSlab() {
      return this.nearSlab;
   }

   public boolean isNearHoney() {
      return this.nearHoney;
   }

   public boolean isNearScaffolding() {
      return this.nearScaffolding;
   }

   public boolean isNearTrapdoor() {
      return this.nearTrapdoor;
   }

   public boolean isNearSkull() {
      return this.nearSkull;
   }

   public boolean isNearPortalFrame() {
      return this.nearPortalFrame;
   }

   public boolean isNearCampfire() {
      return this.nearCampfire;
   }

   public boolean isNearSweetBerries() {
      return this.nearSweetBerries;
   }

   public boolean isNearShulkerBox() {
      return this.nearShulkerBox;
   }

   public boolean isVehicleNearBubbleColumn() {
      return this.vehicleNearBubbleColumn;
   }

   public boolean isNearSnow() {
      return this.nearSnow;
   }

   public boolean isNearAnvil() {
      return this.nearAnvil;
   }

   public boolean isNearEndRod() {
      return this.nearEndRod;
   }

   public boolean isNearChain() {
      return this.nearChain;
   }

   public boolean isNearPiston() {
      return this.nearPiston;
   }

   public boolean isNearDoor() {
      return this.nearDoor;
   }

   public boolean isTouchingAir() {
      return this.touchingAir;
   }

   public boolean isNearCauldron() {
      return this.nearCauldron;
   }

   public boolean isNearLava() {
      return this.nearLava;
   }

   public boolean isNearHopper() {
      return this.nearHopper;
   }

   public boolean isNearFenceGate() {
      return this.nearFenceGate;
   }

   public boolean isNearFlowerPot() {
      return this.nearFlowerPot;
   }

   public boolean isOnClimbable() {
      return this.onClimbable;
   }

   public boolean isInWeb() {
      return this.inWeb;
   }

   public boolean isInBubbleColumn() {
      return this.inBubbleColumn;
   }

   public boolean isFullySubmerged() {
      return this.fullySubmerged;
   }

   public boolean isInLiquid() {
      return this.inLiquid;
   }

   public boolean isCollidingVertically() {
      return this.collidingVertically;
   }

   public boolean isNearKelp() {
      return this.nearKelp;
   }

   public boolean isFullyStuck() {
      return this.fullyStuck;
   }

   public boolean isPartiallyStuck() {
      return this.partiallyStuck;
   }

   public boolean isOnIce() {
      return this.onIce;
   }

   public boolean isClientOnGround() {
      return this.clientOnGround;
   }

   public boolean isMathematicallyOnGround() {
      return this.mathematicallyOnGround;
   }

   public boolean isNearShulker() {
      return this.nearShulker;
   }

   public boolean isNearBoat() {
      return this.nearBoat;
   }

   public boolean isNearBell() {
      return this.nearBell;
   }

   public boolean isNearBed() {
      return this.nearBed;
   }

   public boolean isNearCarpet() {
      return this.nearCarpet;
   }

   public boolean isNearLectern() {
      return this.nearLectern;
   }

   public boolean isNearTurtleEgg() {
      return this.nearTurtleEgg;
   }

   public boolean isNearSeaPickle() {
      return this.nearSeaPickle;
   }

   public boolean isNearIce() {
      return this.nearIce;
   }

   public boolean isNearConduit() {
      return this.nearConduit;
   }

   public boolean isCollidingHorizontally() {
      return this.collidingHorizontally;
   }

   public boolean isNearRepeater() {
      return this.nearRepeater;
   }

   public boolean isNearSolid() {
      return this.nearSolid;
   }

   public boolean isNearPane() {
      return this.nearPane;
   }

   public boolean isVehicleNearIce() {
      return this.vehicleNearIce;
   }

   public boolean isVehicleNearLiquid() {
      return this.vehicleNearLiquid;
   }

   public boolean isVehicleNearSlime() {
      return this.vehicleNearSlime;
   }

   public boolean isVehicleInAir() {
      return this.vehicleInAir;
   }

   public boolean isMoving() {
      return this.moving;
   }

   public boolean isNearFrostedIce() {
      return this.nearFrostedIce;
   }

   public boolean isNearBubbleColumn() {
      return this.nearBubbleColumn;
   }

   public boolean isNearFarmland() {
      return this.nearFarmland;
   }

   public boolean isLastClientOnGround() {
      return this.lastClientOnGround;
   }

   public boolean isAllowFlight() {
      return this.allowFlight;
   }

   public boolean isNearSeaGrass() {
      return this.nearSeaGrass;
   }

   public boolean isNearChest() {
      return this.nearChest;
   }

   public boolean isVehicleNearPiston() {
      return this.vehicleNearPiston;
   }

   public boolean isNearCake() {
      return this.nearCake;
   }

   public boolean isVehicleNearBed() {
      return this.vehicleNearBed;
   }

   public boolean isNearAmethyst() {
      return this.nearAmethyst;
   }

   public boolean isNearDripstone() {
      return this.nearDripstone;
   }

   public boolean isNearPowderSnow() {
      return this.nearPowderSnow;
   }

   public boolean isSetbackGround() {
      return this.setbackGround;
   }

   public boolean isCollidingEntity() {
      return this.collidingEntity;
   }

   public boolean isLastLastClientOnGround() {
      return this.lastLastClientOnGround;
   }

   public boolean isVehicleNearEntity() {
      return this.vehicleNearEntity;
   }

   public boolean isNearPath() {
      return this.nearPath;
   }

   public boolean isNearLantern() {
      return this.nearLantern;
   }

   public boolean isNearBorder() {
      return this.nearBorder;
   }

   public boolean isNearRail() {
      return this.nearRail;
   }

   public boolean method_876b3faeaf1e() {
      return this.Vulcan_r1;
   }

   public boolean isNearSign() {
      return this.nearSign;
   }

   public boolean isNearBamboo() {
      return this.nearBamboo;
   }

   public boolean isNearPressurePlate() {
      return this.nearPressurePlate;
   }

   public boolean isFuckedPosition() {
      return this.fuckedPosition;
   }

   public boolean isNearEnchantmentTable() {
      return this.nearEnchantmentTable;
   }

   public boolean method_9d6fb3630ab1() {
      return this.Vulcan_z4;
   }

   public boolean method_15e979a5ad00() {
      return this.Vulcan_ZV;
   }

   public boolean method_08e5c2446d3c() {
      return this.Vulcan_Zv;
   }

   public boolean isOnLiquid() {
      return this.onLiquid;
   }

   public boolean method_7790f1e1264b() {
      return this.Vulcan_m;
   }

   public boolean method_b55f66e7abdc() {
      return this.Vulcan_zk;
   }

   public boolean method_825de05f7bed() {
      return this.Vulcan_z6;
   }

   public boolean method_29e11c4fd7e6() {
      return this.Vulcan_rO;
   }

   public boolean method_14c033c546c7() {
      return this.Vulcan_zC;
   }

   public boolean isPosition() {
      return this.position;
   }

   public boolean method_87a8fe88cd22() {
      return this.Vulcan_zn;
   }

   public boolean method_34897bac17f4() {
      return this.Vulcan_U;
   }

   public boolean method_75d26dee25ae() {
      return this.Vulcan_d;
   }

   public boolean method_23f2361c7955() {
      return this.Vulcan_v;
   }

   public boolean method_7ddaa33b0cae() {
      return this.Vulcan_g;
   }

   public boolean method_82cebd3ac47b() {
      return this.Vulcan_A;
   }

   public Location getFrom() {
      return this.from;
   }

   public Location getTo() {
      return this.to;
   }

   public Map getQueuedAbilities() {
      return this.queuedAbilities;
   }

   public boolean isFrozen() {
      return this.frozen;
   }

   public List getNearbyEntities() {
      return this.nearbyEntities;
   }

   public Material getBlockBelow() {
      return this.blockBelow;
   }

   public Material getBlockBelow2() {
      return this.blockBelow2;
   }

   public Material getBlockBelow3() {
      return this.blockBelow3;
   }

   public List<Material> getNearbyBlocks() {
      return this.nearbyBlocks;
   }

   public List getBlocksBelow() {
      return this.blocksBelow;
   }

   public List getBlocksAbove() {
      return this.blocksAbove;
   }

   public List getBlocksAround() {
      return this.blocksAround;
   }

   public List getGlitchedBlocksAbove() {
      return this.glitchedBlocksAbove;
   }

   public List<Material> getNearbyBlocksModern() {
      return this.nearbyBlocksModern;
   }

   public List<Material> getVehicleBlocks() {
      return this.vehicleBlocks;
   }

   public List getBlocksUnderModern() {
      return this.blocksUnderModern;
   }

   public Material getBlockBelowModern() {
      return this.blockBelowModern;
   }

   public Material getBlockBelow2Modern() {
      return this.blockBelow2Modern;
   }

   public Material getBlockBelow3Modern() {
      return this.blockBelow3Modern;
   }

   public double getX() {
      return this.x;
   }

   public double getY() {
      return this.y;
   }

   public double getZ() {
      return this.z;
   }

   public double getLastX() {
      return this.lastX;
   }

   public double getLastY() {
      return this.lastY;
   }

   public double getLastZ() {
      return this.lastZ;
   }

   public double getDeltaX() {
      return this.deltaX;
   }

   public double getDeltaY() {
      return this.deltaY;
   }

   public double getDeltaZ() {
      return this.deltaZ;
   }

   public double getDeltaXZ() {
      return this.deltaXZ;
   }

   public double getDeltaXYZ() {
      return this.deltaXYZ;
   }

   public double getLastDeltaX() {
      return this.lastDeltaX;
   }

   public double getLastDeltaZ() {
      return this.lastDeltaZ;
   }

   public double getLastDeltaY() {
      return this.lastDeltaY;
   }

   public double getLastDeltaXZ() {
      return this.lastDeltaXZ;
   }

   public double method_1824bde5c119() {
      return this.Vulcan_z9;
   }

   public double getVehicleX() {
      return this.vehicleX;
   }

   public double getVehicleY() {
      return this.vehicleY;
   }

   public double getVehicleZ() {
      return this.vehicleZ;
   }

   public double getLastVehicleX() {
      return this.lastVehicleX;
   }

   public double getLastVehicleY() {
      return this.lastVehicleY;
   }

   public double getLastVehicleZ() {
      return this.lastVehicleZ;
   }

   public double getLastVehicleDeltaX() {
      return this.lastVehicleDeltaX;
   }

   public double getLastVehicleDeltaY() {
      return this.lastVehicleDeltaY;
   }

   public double getLastVehicleDeltaZ() {
      return this.lastVehicleDeltaZ;
   }

   public double getVehicleDeltaX() {
      return this.vehicleDeltaX;
   }

   public double getVehicleDeltaY() {
      return this.vehicleDeltaY;
   }

   public double getVehicleDeltaZ() {
      return this.vehicleDeltaZ;
   }

   public double getVehicleDeltaXZ() {
      return this.vehicleDeltaXZ;
   }

   public double getLastOnGroundX() {
      return this.lastOnGroundX;
   }

   public double getLastOnGroundY() {
      return this.lastOnGroundY;
   }

   public double getLastOnGroundZ() {
      return this.lastOnGroundZ;
   }

   public double getSetbackX() {
      return this.setbackX;
   }

   public double getSetbackY() {
      return this.setbackY;
   }

   public double getSetbackZ() {
      return this.setbackZ;
   }

   public double getGhostBlockBuffer() {
      return this.ghostBlockBuffer;
   }

   public double getLastLegitX() {
      return this.lastLegitX;
   }

   public double getLastLegitY() {
      return this.lastLegitY;
   }

   public double getLastLegitZ() {
      return this.lastLegitZ;
   }

   public double getLastLastX() {
      return this.lastLastX;
   }

   public double getLastLastY() {
      return this.lastLastY;
   }

   public double getLastLastZ() {
      return this.lastLastZ;
   }

   public double getFirstJoinX() {
      return this.firstJoinX;
   }

   public double getFirstJoinY() {
      return this.firstJoinY;
   }

   public double getFirstJoinZ() {
      return this.firstJoinZ;
   }

   public double getUnloadedChunkBuffer() {
      return this.unloadedChunkBuffer;
   }

   public double getLastGlidingDeltaXZ() {
      return this.lastGlidingDeltaXZ;
   }

   public int getSinceVehicleTicks() {
      return this.sinceVehicleTicks;
   }

   public int getSinceFlyingTicks() {
      return this.sinceFlyingTicks;
   }

   public int getSinceTrapdoorTicks() {
      return this.sinceTrapdoorTicks;
   }

   public int getClientAirTicks() {
      return this.clientAirTicks;
   }

   public int getClientGroundTicks() {
      return this.clientGroundTicks;
   }

   public int method_1960af761545() {
      return this.Vulcan_rQ;
   }

   public int getSinceSwimmingTicks() {
      return this.sinceSwimmingTicks;
   }

   public int getSinceRiptideTicks() {
      return this.sinceRiptideTicks;
   }

   public int getSinceGlidingTicks() {
      return this.sinceGlidingTicks;
   }

   public int getSinceIceTicks() {
      return this.sinceIceTicks;
   }

   public int getSinceDolphinsGraceTicks() {
      return this.sinceDolphinsGraceTicks;
   }

   public int getSinceLevitationTicks() {
      return this.sinceLevitationTicks;
   }

   public int getSinceBubbleColumnTicks() {
      return this.sinceBubbleColumnTicks;
   }

   public int getGlidingTicks() {
      return this.glidingTicks;
   }

   public int getSinceSlowFallingTicks() {
      return this.sinceSlowFallingTicks;
   }

   public int getServerAirTicks() {
      return this.serverAirTicks;
   }

   public int getServerGroundTicks() {
      return this.serverGroundTicks;
   }

   public int getSinceWebTicks() {
      return this.sinceWebTicks;
   }

   public int getSinceLiquidTicks() {
      return this.sinceLiquidTicks;
   }

   public int getClimbableTicks() {
      return this.climbableTicks;
   }

   public int getSinceJumpBoostTicks() {
      return this.sinceJumpBoostTicks;
   }

   public int getSinceNearSlimeTicks() {
      return this.sinceNearSlimeTicks;
   }

   public int getSinceHoneyTicks() {
      return this.sinceHoneyTicks;
   }

   public int getSinceCollidingVerticallyTicks() {
      return this.sinceCollidingVerticallyTicks;
   }

   public int getSinceNearFenceTicks() {
      return this.sinceNearFenceTicks;
   }

   public int getSinceSoulSpeedTicks() {
      return this.sinceSoulSpeedTicks;
   }

   public int getSinceNearBedTicks() {
      return this.sinceNearBedTicks;
   }

   public int getLastPulledByFishingRod() {
      return this.lastPulledByFishingRod;
   }

   public int getVehicleTicks() {
      return this.vehicleTicks;
   }

   public int getSinceFireworkTicks() {
      return this.sinceFireworkTicks;
   }

   public int getSinceNearIceTicks() {
      return this.sinceNearIceTicks;
   }

   public int getSinceNearPistonTicks() {
      return this.sinceNearPistonTicks;
   }

   public int getLastWaterLogged() {
      return this.lastWaterLogged;
   }

   public int getSinceSpeedTicks() {
      return this.sinceSpeedTicks;
   }

   public int getLastAttributeModifier() {
      return this.lastAttributeModifier;
   }

   public int getSinceAroundSlimeTicks() {
      return this.sinceAroundSlimeTicks;
   }

   public int getSinceAroundPistonTicks() {
      return this.sinceAroundPistonTicks;
   }

   public int getSinceVehicleNearIceTicks() {
      return this.sinceVehicleNearIceTicks;
   }

   public int getSinceVehicleNearLiquidTicks() {
      return this.sinceVehicleNearLiquidTicks;
   }

   public int getSinceVehicleNearSlimeTicks() {
      return this.sinceVehicleNearSlimeTicks;
   }

   public int getSinceVehicleNearBubbleColumnTicks() {
      return this.sinceVehicleNearBubbleColumnTicks;
   }

   public int getBlockX() {
      return this.blockX;
   }

   public int getBlockY() {
      return this.blockY;
   }

   public int getBlockZ() {
      return this.blockZ;
   }

   public int getSinceNearFrostedIceTicks() {
      return this.sinceNearFrostedIceTicks;
   }

   public int getSinceNearScaffoldingTicks() {
      return this.sinceNearScaffoldingTicks;
   }

   public int getTicksSinceGhostBlockSetback() {
      return this.ticksSinceGhostBlockSetback;
   }

   public int getLastServerAbilities() {
      return this.lastServerAbilities;
   }

   public int getVehicleAirTicks() {
      return this.vehicleAirTicks;
   }

   public int getSinceNearShulkerBoxTicks() {
      return this.sinceNearShulkerBoxTicks;
   }

   public int getSinceElytraTicks() {
      return this.sinceElytraTicks;
   }

   public int getLastGhostBlockSetback() {
      return this.lastGhostBlockSetback;
   }

   public int getSinceNearFarmlandTicks() {
      return this.sinceNearFarmlandTicks;
   }

   public int getSinceNearStairTicks() {
      return this.sinceNearStairTicks;
   }

   public int getSinceNearSlabTicks() {
      return this.sinceNearSlabTicks;
   }

   public int getSinceEntityCollisionTicks() {
      return this.sinceEntityCollisionTicks;
   }

   public int getSinceVehicleNearPistonTicks() {
      return this.sinceVehicleNearPistonTicks;
   }

   public int getSinceFishingRodTicks() {
      return this.sinceFishingRodTicks;
   }

   public int getSinceAttributeModifierTicks() {
      return this.sinceAttributeModifierTicks;
   }

   public int getSinceHighFlySpeedTicks() {
      return this.sinceHighFlySpeedTicks;
   }

   public int getSinceAroundSlabTicks() {
      return this.sinceAroundSlabTicks;
   }

   public int getSinceVehicleNearBedTicks() {
      return this.sinceVehicleNearBedTicks;
   }

   public int getSinceWaterLogTicks() {
      return this.sinceWaterLogTicks;
   }

   public int getSinceGroundSpeedFailTicks() {
      return this.sinceGroundSpeedFailTicks;
   }

   public int getSinceNearClimbableTicks() {
      return this.sinceNearClimbableTicks;
   }

   public int getBoatsAround() {
      return this.boatsAround;
   }

   public int getSinceSetbackTicks() {
      return this.sinceSetbackTicks;
   }

   public int getSinceCollidingHorizontallyTicks() {
      return this.sinceCollidingHorizontallyTicks;
   }

   public int getSinceFlagTicks() {
      return this.sinceFlagTicks;
   }

   public int getSinceFuckingEntityTicks() {
      return this.sinceFuckingEntityTicks;
   }

   public int getSinceSpectatorTicks() {
      return this.sinceSpectatorTicks;
   }

   public int method_090b9fea2b14() {
      return this.Vulcan_dt;
   }

   public int method_fe328c4aed6b() {
      return this.Vulcan_D;
   }

   public int method_a0318c346b21() {
      return this.Vulcan_dJ;
   }

   public int method_80a2631231d2() {
      return this.Vulcan_G;
   }

   public int method_750700cdbf7b() {
      return this.Vulcan_R;
   }

   public int method_3f98cb9d3dfa() {
      return this.Vulcan_d9;
   }

   public int method_625af51d7162() {
      return this.Vulcan_ZL;
   }

   public World getWorld() {
      return this.world;
   }

   public Entity getBukkitVehicle() {
      return this.bukkitVehicle;
   }

   public Entity getLastBukkitVehicle() {
      return this.lastBukkitVehicle;
   }

   public float getWalkSpeed() {
      return this.walkSpeed;
   }

   public float getFlySpeed() {
      return this.flySpeed;
   }

   public List<Runnable> method_a16f4a9302db() {
      return this.Vulcan_rf;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public List<Runnable> getQueuedPositionTasks() {
      return method_a16f4a9302db();
   }

   public LinkedList<MovementFrame> getPositions() {
      return this.positions;
   }

   public boolean isExemptFlight() {
      return this.exemptFlight;
   }

   public boolean isExemptCreative() {
      return this.exemptCreative;
   }

   public boolean isExemptJoined() {
      return this.exemptJoined;
   }

   public boolean isExemptLiquid() {
      return this.exemptLiquid;
   }

   public boolean isExemptLevitation() {
      return this.exemptLevitation;
   }

   public boolean isExemptSlowFalling() {
      return this.exemptSlowFalling;
   }

   public boolean isExemptRiptide() {
      return this.exemptRiptide;
   }

   public boolean isExemptVehicle() {
      return this.exemptVehicle;
   }

   public boolean isExemptLenientScaffolding() {
      return this.exemptLenientScaffolding;
   }

   public boolean isExemptGliding() {
      return this.exemptGliding;
   }

   public boolean isExemptElytra() {
      return this.exemptElytra;
   }

   public boolean isExemptTeleport() {
      return this.exemptTeleport;
   }

   public boolean isExemptEnderPearl() {
      return this.exemptEnderPearl;
   }

   public boolean isExemptChunk() {
      return this.exemptChunk;
   }

   public boolean isExemptComboMode() {
      return this.exemptComboMode;
   }

   public boolean isExemptMythicMob() {
      return this.exemptMythicMob;
   }

   public boolean isExemptClimbable() {
      return this.exemptClimbable;
   }

   public void setNearFence(boolean nearFence) {
      this.nearFence = nearFence;
   }

   public void setNearLiquid(boolean nearLiquid) {
      this.nearLiquid = nearLiquid;
   }

   public void setNearSlime(boolean nearSlime) {
      this.nearSlime = nearSlime;
   }

   public void setNearSoulSand(boolean nearSoulSand) {
      this.nearSoulSand = nearSoulSand;
   }

   public void setNearClimbable(boolean nearClimbable) {
      this.nearClimbable = nearClimbable;
   }

   public void setNearWeb(boolean nearWeb) {
      this.nearWeb = nearWeb;
   }

   public void setNearLilyPad(boolean nearLilyPad) {
      this.nearLilyPad = nearLilyPad;
   }

   public void setNearDaylightSensor(boolean nearDaylightSensor) {
      this.nearDaylightSensor = nearDaylightSensor;
   }

   public void setNearBrewingStand(boolean nearBrewingStand) {
      this.nearBrewingStand = nearBrewingStand;
   }

   public void setNearWall(boolean nearWall) {
      this.nearWall = nearWall;
   }

   public void setNearStair(boolean nearStair) {
      this.nearStair = nearStair;
   }

   public void setNearSlab(boolean nearSlab) {
      this.nearSlab = nearSlab;
   }

   public void setNearHoney(boolean nearHoney) {
      this.nearHoney = nearHoney;
   }

   public void setNearScaffolding(boolean nearScaffolding) {
      this.nearScaffolding = nearScaffolding;
   }

   public void setNearTrapdoor(boolean nearTrapdoor) {
      this.nearTrapdoor = nearTrapdoor;
   }

   public void setNearSkull(boolean nearSkull) {
      this.nearSkull = nearSkull;
   }

   public void setNearPortalFrame(boolean nearPortalFrame) {
      this.nearPortalFrame = nearPortalFrame;
   }

   public void setNearCampfire(boolean nearCampfire) {
      this.nearCampfire = nearCampfire;
   }

   public void setNearSweetBerries(boolean nearSweetBerries) {
      this.nearSweetBerries = nearSweetBerries;
   }

   public void setNearShulkerBox(boolean nearShulkerBox) {
      this.nearShulkerBox = nearShulkerBox;
   }

   public void setVehicleNearBubbleColumn(boolean vehicleNearBubbleColumn) {
      this.vehicleNearBubbleColumn = vehicleNearBubbleColumn;
   }

   public void setNearSnow(boolean nearSnow) {
      this.nearSnow = nearSnow;
   }

   public void setNearAnvil(boolean nearAnvil) {
      this.nearAnvil = nearAnvil;
   }

   public void setNearEndRod(boolean nearEndRod) {
      this.nearEndRod = nearEndRod;
   }

   public void setNearChain(boolean nearChain) {
      this.nearChain = nearChain;
   }

   public void setNearPiston(boolean nearPiston) {
      this.nearPiston = nearPiston;
   }

   public void setNearDoor(boolean nearDoor) {
      this.nearDoor = nearDoor;
   }

   public void setTouchingAir(boolean touchingAir) {
      this.touchingAir = touchingAir;
   }

   public void setNearCauldron(boolean nearCauldron) {
      this.nearCauldron = nearCauldron;
   }

   public void setNearLava(boolean nearLava) {
      this.nearLava = nearLava;
   }

   public void setNearHopper(boolean nearHopper) {
      this.nearHopper = nearHopper;
   }

   public void setNearFenceGate(boolean nearFenceGate) {
      this.nearFenceGate = nearFenceGate;
   }

   public void setNearFlowerPot(boolean nearFlowerPot) {
      this.nearFlowerPot = nearFlowerPot;
   }

   public void setOnClimbable(boolean onClimbable) {
      this.onClimbable = onClimbable;
   }

   public void setInWeb(boolean inWeb) {
      this.inWeb = inWeb;
   }

   public void setInBubbleColumn(boolean inBubbleColumn) {
      this.inBubbleColumn = inBubbleColumn;
   }

   public void setFullySubmerged(boolean fullySubmerged) {
      this.fullySubmerged = fullySubmerged;
   }

   public void setInLiquid(boolean inLiquid) {
      this.inLiquid = inLiquid;
   }

   public void setCollidingVertically(boolean collidingVertically) {
      this.collidingVertically = collidingVertically;
   }

   public void setNearKelp(boolean nearKelp) {
      this.nearKelp = nearKelp;
   }

   public void setFullyStuck(boolean fullyStuck) {
      this.fullyStuck = fullyStuck;
   }

   public void setPartiallyStuck(boolean partiallyStuck) {
      this.partiallyStuck = partiallyStuck;
   }

   public void setOnIce(boolean onIce) {
      this.onIce = onIce;
   }

   public void setClientOnGround(boolean clientOnGround) {
      this.clientOnGround = clientOnGround;
   }

   public void setMathematicallyOnGround(boolean mathematicallyOnGround) {
      this.mathematicallyOnGround = mathematicallyOnGround;
   }

   public void setNearShulker(boolean nearShulker) {
      this.nearShulker = nearShulker;
   }

   public void setNearBoat(boolean nearBoat) {
      this.nearBoat = nearBoat;
   }

   public void setNearBell(boolean nearBell) {
      this.nearBell = nearBell;
   }

   public void setNearBed(boolean nearBed) {
      this.nearBed = nearBed;
   }

   public void setNearCarpet(boolean nearCarpet) {
      this.nearCarpet = nearCarpet;
   }

   public void setNearLectern(boolean nearLectern) {
      this.nearLectern = nearLectern;
   }

   public void setNearTurtleEgg(boolean nearTurtleEgg) {
      this.nearTurtleEgg = nearTurtleEgg;
   }

   public void setNearSeaPickle(boolean nearSeaPickle) {
      this.nearSeaPickle = nearSeaPickle;
   }

   public void setNearIce(boolean nearIce) {
      this.nearIce = nearIce;
   }

   public void setNearConduit(boolean nearConduit) {
      this.nearConduit = nearConduit;
   }

   public void setCollidingHorizontally(boolean collidingHorizontally) {
      this.collidingHorizontally = collidingHorizontally;
   }

   public void setNearRepeater(boolean nearRepeater) {
      this.nearRepeater = nearRepeater;
   }

   public void setNearSolid(boolean nearSolid) {
      this.nearSolid = nearSolid;
   }

   public void setNearPane(boolean nearPane) {
      this.nearPane = nearPane;
   }

   public void setVehicleNearIce(boolean vehicleNearIce) {
      this.vehicleNearIce = vehicleNearIce;
   }

   public void setVehicleNearLiquid(boolean vehicleNearLiquid) {
      this.vehicleNearLiquid = vehicleNearLiquid;
   }

   public void setVehicleNearSlime(boolean vehicleNearSlime) {
      this.vehicleNearSlime = vehicleNearSlime;
   }

   public void setVehicleInAir(boolean vehicleInAir) {
      this.vehicleInAir = vehicleInAir;
   }

   public void setMoving(boolean moving) {
      this.moving = moving;
   }

   public void setNearFrostedIce(boolean nearFrostedIce) {
      this.nearFrostedIce = nearFrostedIce;
   }

   public void setNearBubbleColumn(boolean nearBubbleColumn) {
      this.nearBubbleColumn = nearBubbleColumn;
   }

   public void setNearFarmland(boolean nearFarmland) {
      this.nearFarmland = nearFarmland;
   }

   public void setLastClientOnGround(boolean lastClientOnGround) {
      this.lastClientOnGround = lastClientOnGround;
   }

   public void setAllowFlight(boolean allowFlight) {
      this.allowFlight = allowFlight;
   }

   public void setNearSeaGrass(boolean nearSeaGrass) {
      this.nearSeaGrass = nearSeaGrass;
   }

   public void setNearChest(boolean nearChest) {
      this.nearChest = nearChest;
   }

   public void setVehicleNearPiston(boolean vehicleNearPiston) {
      this.vehicleNearPiston = vehicleNearPiston;
   }

   public void setNearCake(boolean nearCake) {
      this.nearCake = nearCake;
   }

   public void setVehicleNearBed(boolean vehicleNearBed) {
      this.vehicleNearBed = vehicleNearBed;
   }

   public void setNearAmethyst(boolean nearAmethyst) {
      this.nearAmethyst = nearAmethyst;
   }

   public void setNearDripstone(boolean nearDripstone) {
      this.nearDripstone = nearDripstone;
   }

   public void setNearPowderSnow(boolean nearPowderSnow) {
      this.nearPowderSnow = nearPowderSnow;
   }

   public void setSetbackGround(boolean setbackGround) {
      this.setbackGround = setbackGround;
   }

   public void setCollidingEntity(boolean collidingEntity) {
      this.collidingEntity = collidingEntity;
   }

   public void setLastLastClientOnGround(boolean lastLastClientOnGround) {
      this.lastLastClientOnGround = lastLastClientOnGround;
   }

   public void setVehicleNearEntity(boolean vehicleNearEntity) {
      this.vehicleNearEntity = vehicleNearEntity;
   }

   public void setNearPath(boolean nearPath) {
      this.nearPath = nearPath;
   }

   public void setNearLantern(boolean nearLantern) {
      this.nearLantern = nearLantern;
   }

   public void setNearBorder(boolean nearBorder) {
      this.nearBorder = nearBorder;
   }

   public void setNearRail(boolean nearRail) {
      this.nearRail = nearRail;
   }

   public void method_e27988213d1e(boolean var1) {
      this.Vulcan_r1 = var1;
   }

   public void setNearSign(boolean nearSign) {
      this.nearSign = nearSign;
   }

   public void setNearBamboo(boolean nearBamboo) {
      this.nearBamboo = nearBamboo;
   }

   public void setNearPressurePlate(boolean nearPressurePlate) {
      this.nearPressurePlate = nearPressurePlate;
   }

   public void setFuckedPosition(boolean fuckedPosition) {
      this.fuckedPosition = fuckedPosition;
   }

   public void setNearEnchantmentTable(boolean nearEnchantmentTable) {
      this.nearEnchantmentTable = nearEnchantmentTable;
   }

   public void method_5bc641eca51d(boolean var1) {
      this.Vulcan_z4 = var1;
   }

   public void method_ab6766b51b4e(boolean var1) {
      this.Vulcan_ZV = var1;
   }

   public void method_f5a26585436b(boolean var1) {
      this.Vulcan_Zv = var1;
   }

   public void setOnLiquid(boolean onLiquid) {
      this.onLiquid = onLiquid;
   }

   public void method_7c7538289bdb(boolean var1) {
      this.Vulcan_m = var1;
   }

   public void method_98d317ec46fe(boolean var1) {
      this.Vulcan_zk = var1;
   }

   public void method_b5ea5bd79bd2(boolean var1) {
      this.Vulcan_z6 = var1;
   }

   public void method_39ba07ae0b4a(boolean var1) {
      this.Vulcan_rO = var1;
   }

   public void method_62c873040d5c(boolean var1) {
      this.Vulcan_zC = var1;
   }

   public void setPosition(boolean position) {
      this.position = position;
   }

   public void method_066a792c37e5(boolean var1) {
      this.Vulcan_zn = var1;
   }

   public void method_d0a7918e136c(boolean var1) {
      this.Vulcan_U = var1;
   }

   public void method_4d6580510538(boolean var1) {
      this.Vulcan_d = var1;
   }

   public void method_14b8b9740f3a(boolean var1) {
      this.Vulcan_v = var1;
   }

   public void method_faf46c35252c(boolean var1) {
      this.Vulcan_g = var1;
   }

   public void method_ea145fbdd188(boolean var1) {
      this.Vulcan_A = var1;
   }

   public void setFrom(Location location) {
      this.from = location;
   }

   public void setTo(Location location) {
      this.to = location;
   }

   public void setBlockBelow(Material material) {
      this.blockBelow = material;
   }

   public void setBlockBelow2(Material material) {
      this.blockBelow2 = material;
   }

   public void setBlockBelow3(Material material) {
      this.blockBelow3 = material;
   }

   public void setNearbyBlocks(List<Material> nearbyBlocks4) {
      this.nearbyBlocks = nearbyBlocks4;
   }

   public void setBlocksBelow(List blocksBelow2) {
      this.blocksBelow = blocksBelow2;
   }

   public void setBlocksAbove(List blocksAbove4) {
      this.blocksAbove = blocksAbove4;
   }

   public void setBlocksAround(List blocksAround4) {
      this.blocksAround = blocksAround4;
   }

   public void setGlitchedBlocksAbove(List glitchedBlocksAbove2) {
      this.glitchedBlocksAbove = glitchedBlocksAbove2;
   }

   public void setX(double x) {
      this.x = x;
   }

   public void setY(double y) {
      this.y = y;
   }

   public void setZ(double z) {
      this.z = z;
   }

   public void setLastX(double lastX) {
      this.lastX = lastX;
   }

   public void setLastY(double lastY) {
      this.lastY = lastY;
   }

   public void setLastZ(double lastZ) {
      this.lastZ = lastZ;
   }

   public void setDeltaX(double deltaX) {
      this.deltaX = deltaX;
   }

   public void setDeltaY(double deltaY) {
      this.deltaY = deltaY;
   }

   public void setDeltaZ(double deltaZ) {
      this.deltaZ = deltaZ;
   }

   public void setDeltaXZ(double deltaXZ) {
      this.deltaXZ = deltaXZ;
   }

   public void setDeltaXYZ(double deltaXYZ) {
      this.deltaXYZ = deltaXYZ;
   }

   public void setLastDeltaX(double lastDeltaX) {
      this.lastDeltaX = lastDeltaX;
   }

   public void setLastDeltaZ(double lastDeltaZ) {
      this.lastDeltaZ = lastDeltaZ;
   }

   public void setLastDeltaY(double lastDeltaY) {
      this.lastDeltaY = lastDeltaY;
   }

   public void setLastDeltaXZ(double lastDeltaXZ) {
      this.lastDeltaXZ = lastDeltaXZ;
   }

   public void method_5fe07ba0f29b(double var1) {
      this.Vulcan_z9 = var1;
   }

   public void setVehicleX(double vehicleX) {
      this.vehicleX = vehicleX;
   }

   public void setVehicleY(double vehicleY) {
      this.vehicleY = vehicleY;
   }

   public void setVehicleZ(double vehicleZ) {
      this.vehicleZ = vehicleZ;
   }

   public void setLastVehicleX(double lastVehicleX) {
      this.lastVehicleX = lastVehicleX;
   }

   public void setLastVehicleY(double lastVehicleY) {
      this.lastVehicleY = lastVehicleY;
   }

   public void setLastVehicleZ(double lastVehicleZ) {
      this.lastVehicleZ = lastVehicleZ;
   }

   public void setLastVehicleDeltaX(double lastVehicleDeltaX) {
      this.lastVehicleDeltaX = lastVehicleDeltaX;
   }

   public void setLastVehicleDeltaY(double lastVehicleDeltaY) {
      this.lastVehicleDeltaY = lastVehicleDeltaY;
   }

   public void setLastVehicleDeltaZ(double lastVehicleDeltaZ) {
      this.lastVehicleDeltaZ = lastVehicleDeltaZ;
   }

   public void setVehicleDeltaX(double vehicleDeltaX) {
      this.vehicleDeltaX = vehicleDeltaX;
   }

   public void setVehicleDeltaY(double vehicleDeltaY) {
      this.vehicleDeltaY = vehicleDeltaY;
   }

   public void setVehicleDeltaZ(double vehicleDeltaZ) {
      this.vehicleDeltaZ = vehicleDeltaZ;
   }

   public void setVehicleDeltaXZ(double vehicleDeltaXZ) {
      this.vehicleDeltaXZ = vehicleDeltaXZ;
   }

   public void setLastOnGroundX(double lastOnGroundX) {
      this.lastOnGroundX = lastOnGroundX;
   }

   public void setLastOnGroundY(double lastOnGroundY) {
      this.lastOnGroundY = lastOnGroundY;
   }

   public void setLastOnGroundZ(double lastOnGroundZ) {
      this.lastOnGroundZ = lastOnGroundZ;
   }

   public void setSetbackX(double setbackX) {
      this.setbackX = setbackX;
   }

   public void setSetbackY(double setbackY) {
      this.setbackY = setbackY;
   }

   public void setSetbackZ(double setbackZ) {
      this.setbackZ = setbackZ;
   }

   public void setGhostBlockBuffer(double ghostBlockBuffer) {
      this.ghostBlockBuffer = ghostBlockBuffer;
   }

   public void setLastLegitX(double lastLegitX) {
      this.lastLegitX = lastLegitX;
   }

   public void setLastLegitY(double lastLegitY) {
      this.lastLegitY = lastLegitY;
   }

   public void setLastLegitZ(double lastLegitZ) {
      this.lastLegitZ = lastLegitZ;
   }

   public void setLastLastX(double lastLastX) {
      this.lastLastX = lastLastX;
   }

   public void setLastLastY(double lastLastY) {
      this.lastLastY = lastLastY;
   }

   public void setLastLastZ(double lastLastZ) {
      this.lastLastZ = lastLastZ;
   }

   public void setFirstJoinX(double firstJoinX) {
      this.firstJoinX = firstJoinX;
   }

   public void setFirstJoinY(double firstJoinY) {
      this.firstJoinY = firstJoinY;
   }

   public void setFirstJoinZ(double firstJoinZ) {
      this.firstJoinZ = firstJoinZ;
   }

   public void setUnloadedChunkBuffer(double unloadedChunkBuffer) {
      this.unloadedChunkBuffer = unloadedChunkBuffer;
   }

   public void setLastGlidingDeltaXZ(double lastGlidingDeltaXZ) {
      this.lastGlidingDeltaXZ = lastGlidingDeltaXZ;
   }

   public void setSinceVehicleTicks(int sinceVehicleTicks) {
      this.sinceVehicleTicks = sinceVehicleTicks;
   }

   public void setSinceFlyingTicks(int sinceFlyingTicks) {
      this.sinceFlyingTicks = sinceFlyingTicks;
   }

   public void setSinceTrapdoorTicks(int sinceTrapdoorTicks) {
      this.sinceTrapdoorTicks = sinceTrapdoorTicks;
   }

   public void setClientAirTicks(int clientAirTicks) {
      this.clientAirTicks = clientAirTicks;
   }

   public void setClientGroundTicks(int clientGroundTicks) {
      this.clientGroundTicks = clientGroundTicks;
   }

   public void method_e0a4c7f40d4b(int var1) {
      this.Vulcan_rQ = var1;
   }

   public void setSinceSwimmingTicks(int sinceSwimmingTicks) {
      this.sinceSwimmingTicks = sinceSwimmingTicks;
   }

   public void setSinceRiptideTicks(int sinceRiptideTicks) {
      this.sinceRiptideTicks = sinceRiptideTicks;
   }

   public void setSinceGlidingTicks(int sinceGlidingTicks) {
      this.sinceGlidingTicks = sinceGlidingTicks;
   }

   public void setSinceIceTicks(int sinceIceTicks) {
      this.sinceIceTicks = sinceIceTicks;
   }

   public void setSinceDolphinsGraceTicks(int sinceDolphinsGraceTicks) {
      this.sinceDolphinsGraceTicks = sinceDolphinsGraceTicks;
   }

   public void setSinceLevitationTicks(int sinceLevitationTicks) {
      this.sinceLevitationTicks = sinceLevitationTicks;
   }

   public void setSinceBubbleColumnTicks(int sinceBubbleColumnTicks) {
      this.sinceBubbleColumnTicks = sinceBubbleColumnTicks;
   }

   public void setGlidingTicks(int glidingTicks) {
      this.glidingTicks = glidingTicks;
   }

   public void setSinceSlowFallingTicks(int sinceSlowFallingTicks) {
      this.sinceSlowFallingTicks = sinceSlowFallingTicks;
   }

   public void setServerAirTicks(int serverAirTicks) {
      this.serverAirTicks = serverAirTicks;
   }

   public void setServerGroundTicks(int serverGroundTicks) {
      this.serverGroundTicks = serverGroundTicks;
   }

   public void setSinceWebTicks(int sinceWebTicks) {
      this.sinceWebTicks = sinceWebTicks;
   }

   public void setSinceLiquidTicks(int sinceLiquidTicks) {
      this.sinceLiquidTicks = sinceLiquidTicks;
   }

   public void setClimbableTicks(int climbableTicks) {
      this.climbableTicks = climbableTicks;
   }

   public void setSinceJumpBoostTicks(int sinceJumpBoostTicks) {
      this.sinceJumpBoostTicks = sinceJumpBoostTicks;
   }

   public void setSinceNearSlimeTicks(int sinceNearSlimeTicks) {
      this.sinceNearSlimeTicks = sinceNearSlimeTicks;
   }

   public void setSinceHoneyTicks(int sinceHoneyTicks) {
      this.sinceHoneyTicks = sinceHoneyTicks;
   }

   public void setSinceCollidingVerticallyTicks(int sinceCollidingVerticallyTicks) {
      this.sinceCollidingVerticallyTicks = sinceCollidingVerticallyTicks;
   }

   public void setSinceNearFenceTicks(int sinceNearFenceTicks) {
      this.sinceNearFenceTicks = sinceNearFenceTicks;
   }

   public void setSinceSoulSpeedTicks(int sinceSoulSpeedTicks) {
      this.sinceSoulSpeedTicks = sinceSoulSpeedTicks;
   }

   public void setSinceNearBedTicks(int sinceNearBedTicks) {
      this.sinceNearBedTicks = sinceNearBedTicks;
   }

   public void setLastPulledByFishingRod(int lastPulledByFishingRod) {
      this.lastPulledByFishingRod = lastPulledByFishingRod;
   }

   public void setVehicleTicks(int vehicleTicks) {
      this.vehicleTicks = vehicleTicks;
   }

   public void setSinceFireworkTicks(int sinceFireworkTicks) {
      this.sinceFireworkTicks = sinceFireworkTicks;
   }

   public void setSinceNearIceTicks(int sinceNearIceTicks) {
      this.sinceNearIceTicks = sinceNearIceTicks;
   }

   public void setSinceNearPistonTicks(int sinceNearPistonTicks) {
      this.sinceNearPistonTicks = sinceNearPistonTicks;
   }

   public void setLastWaterLogged(int lastWaterLogged) {
      this.lastWaterLogged = lastWaterLogged;
   }

   public void setSinceSpeedTicks(int sinceSpeedTicks) {
      this.sinceSpeedTicks = sinceSpeedTicks;
   }

   public void setLastAttributeModifier(int lastAttributeModifier) {
      this.lastAttributeModifier = lastAttributeModifier;
   }

   public void setSinceAroundSlimeTicks(int sinceAroundSlimeTicks) {
      this.sinceAroundSlimeTicks = sinceAroundSlimeTicks;
   }

   public void setSinceAroundPistonTicks(int sinceAroundPistonTicks) {
      this.sinceAroundPistonTicks = sinceAroundPistonTicks;
   }

   public void setSinceVehicleNearIceTicks(int sinceVehicleNearIceTicks) {
      this.sinceVehicleNearIceTicks = sinceVehicleNearIceTicks;
   }

   public void setSinceVehicleNearLiquidTicks(int sinceVehicleNearLiquidTicks) {
      this.sinceVehicleNearLiquidTicks = sinceVehicleNearLiquidTicks;
   }

   public void setSinceVehicleNearSlimeTicks(int sinceVehicleNearSlimeTicks) {
      this.sinceVehicleNearSlimeTicks = sinceVehicleNearSlimeTicks;
   }

   public void setSinceVehicleNearBubbleColumnTicks(int sinceVehicleNearBubbleColumnTicks) {
      this.sinceVehicleNearBubbleColumnTicks = sinceVehicleNearBubbleColumnTicks;
   }

   public void setBlockX(int blockX) {
      this.blockX = blockX;
   }

   public void setBlockY(int blockY) {
      this.blockY = blockY;
   }

   public void setBlockZ(int blockZ) {
      this.blockZ = blockZ;
   }

   public void setSinceNearFrostedIceTicks(int sinceNearFrostedIceTicks) {
      this.sinceNearFrostedIceTicks = sinceNearFrostedIceTicks;
   }

   public void setSinceNearScaffoldingTicks(int sinceNearScaffoldingTicks) {
      this.sinceNearScaffoldingTicks = sinceNearScaffoldingTicks;
   }

   public void setTicksSinceGhostBlockSetback(int ticksSinceGhostBlockSetback) {
      this.ticksSinceGhostBlockSetback = ticksSinceGhostBlockSetback;
   }

   public void setLastServerAbilities(int lastServerAbilities) {
      this.lastServerAbilities = lastServerAbilities;
   }

   public void setVehicleAirTicks(int vehicleAirTicks) {
      this.vehicleAirTicks = vehicleAirTicks;
   }

   public void setSinceNearShulkerBoxTicks(int sinceNearShulkerBoxTicks) {
      this.sinceNearShulkerBoxTicks = sinceNearShulkerBoxTicks;
   }

   public void setSinceElytraTicks(int sinceElytraTicks) {
      this.sinceElytraTicks = sinceElytraTicks;
   }

   public void setLastGhostBlockSetback(int lastGhostBlockSetback) {
      this.lastGhostBlockSetback = lastGhostBlockSetback;
   }

   public void setSinceNearFarmlandTicks(int sinceNearFarmlandTicks) {
      this.sinceNearFarmlandTicks = sinceNearFarmlandTicks;
   }

   public void setSinceNearStairTicks(int sinceNearStairTicks) {
      this.sinceNearStairTicks = sinceNearStairTicks;
   }

   public void setSinceNearSlabTicks(int sinceNearSlabTicks) {
      this.sinceNearSlabTicks = sinceNearSlabTicks;
   }

   public void setSinceEntityCollisionTicks(int sinceEntityCollisionTicks) {
      this.sinceEntityCollisionTicks = sinceEntityCollisionTicks;
   }

   public void setSinceVehicleNearPistonTicks(int sinceVehicleNearPistonTicks) {
      this.sinceVehicleNearPistonTicks = sinceVehicleNearPistonTicks;
   }

   public void setSinceFishingRodTicks(int sinceFishingRodTicks) {
      this.sinceFishingRodTicks = sinceFishingRodTicks;
   }

   public void setSinceAttributeModifierTicks(int sinceAttributeModifierTicks) {
      this.sinceAttributeModifierTicks = sinceAttributeModifierTicks;
   }

   public void setSinceHighFlySpeedTicks(int sinceHighFlySpeedTicks) {
      this.sinceHighFlySpeedTicks = sinceHighFlySpeedTicks;
   }

   public void setSinceAroundSlabTicks(int sinceAroundSlabTicks) {
      this.sinceAroundSlabTicks = sinceAroundSlabTicks;
   }

   public void setSinceVehicleNearBedTicks(int sinceVehicleNearBedTicks) {
      this.sinceVehicleNearBedTicks = sinceVehicleNearBedTicks;
   }

   public void setSinceWaterLogTicks(int sinceWaterLogTicks) {
      this.sinceWaterLogTicks = sinceWaterLogTicks;
   }

   public void setSinceGroundSpeedFailTicks(int sinceGroundSpeedFailTicks) {
      this.sinceGroundSpeedFailTicks = sinceGroundSpeedFailTicks;
   }

   public void setSinceNearClimbableTicks(int sinceNearClimbableTicks) {
      this.sinceNearClimbableTicks = sinceNearClimbableTicks;
   }

   public void setBoatsAround(int boatsAround) {
      this.boatsAround = boatsAround;
   }

   public void setSinceSetbackTicks(int sinceSetbackTicks) {
      this.sinceSetbackTicks = sinceSetbackTicks;
   }

   public void setSinceCollidingHorizontallyTicks(int sinceCollidingHorizontallyTicks) {
      this.sinceCollidingHorizontallyTicks = sinceCollidingHorizontallyTicks;
   }

   public void setSinceFlagTicks(int sinceFlagTicks) {
      this.sinceFlagTicks = sinceFlagTicks;
   }

   public void setSinceFuckingEntityTicks(int sinceFuckingEntityTicks) {
      this.sinceFuckingEntityTicks = sinceFuckingEntityTicks;
   }

   public void setSinceSpectatorTicks(int sinceSpectatorTicks) {
      this.sinceSpectatorTicks = sinceSpectatorTicks;
   }

   public void method_19c205d8860d(int var1) {
      this.Vulcan_dt = var1;
   }

   public void method_0e8f02ec4666(int var1) {
      this.Vulcan_D = var1;
   }

   public void method_8ea46bcca95f(int var1) {
      this.Vulcan_dJ = var1;
   }

   public void method_bedf6ee754da(int var1) {
      this.Vulcan_G = var1;
   }

   public void method_5128a30b364e(int var1) {
      this.Vulcan_R = var1;
   }

   public void method_98d05d341c3b(int var1) {
      this.Vulcan_d9 = var1;
   }

   public void method_ff4c3e1d5f91(int var1) {
      this.Vulcan_ZL = var1;
   }

   public void setWorld(World world2) {
      this.world = world2;
   }

   public void setBukkitVehicle(Entity entity2) {
      this.bukkitVehicle = entity2;
   }

   public void setLastBukkitVehicle(Entity entity2) {
      this.lastBukkitVehicle = entity2;
   }

   public void setWalkSpeed(float walkSpeed) {
      this.walkSpeed = walkSpeed;
   }

   public void setFlySpeed(float flySpeed) {
      this.flySpeed = flySpeed;
   }

   public void method_46f60eca5c74(List<Runnable> list) {
      this.Vulcan_rf = list;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public void setQueuedPositionTasks(List<Runnable> list) {
      method_46f60eca5c74(list);
   }

   public void setPositions(LinkedList<MovementFrame> positions2) {
      this.positions = positions2;
   }

   public void setExemptFlight(boolean exemptFlight) {
      this.exemptFlight = exemptFlight;
   }

   public void setExemptCreative(boolean exemptCreative) {
      this.exemptCreative = exemptCreative;
   }

   public void setExemptJoined(boolean exemptJoined) {
      this.exemptJoined = exemptJoined;
   }

   public void setExemptLiquid(boolean exemptLiquid) {
      this.exemptLiquid = exemptLiquid;
   }

   public void setExemptLevitation(boolean exemptLevitation) {
      this.exemptLevitation = exemptLevitation;
   }

   public void setExemptSlowFalling(boolean exemptSlowFalling) {
      this.exemptSlowFalling = exemptSlowFalling;
   }

   public void setExemptRiptide(boolean exemptRiptide) {
      this.exemptRiptide = exemptRiptide;
   }

   public void setExemptVehicle(boolean exemptVehicle) {
      this.exemptVehicle = exemptVehicle;
   }

   public void setExemptLenientScaffolding(boolean exemptLenientScaffolding) {
      this.exemptLenientScaffolding = exemptLenientScaffolding;
   }

   public void setExemptGliding(boolean exemptGliding) {
      this.exemptGliding = exemptGliding;
   }

   public void setExemptElytra(boolean exemptElytra) {
      this.exemptElytra = exemptElytra;
   }

   public void setExemptTeleport(boolean exemptTeleport) {
      this.exemptTeleport = exemptTeleport;
   }

   public void setExemptEnderPearl(boolean exemptEnderPearl) {
      this.exemptEnderPearl = exemptEnderPearl;
   }

   public void setExemptChunk(boolean exemptChunk) {
      this.exemptChunk = exemptChunk;
   }

   public void setExemptComboMode(boolean exemptComboMode) {
      this.exemptComboMode = exemptComboMode;
   }

   public void setExemptMythicMob(boolean exemptMythicMob) {
      this.exemptMythicMob = exemptMythicMob;
   }

   public void setExemptClimbable(boolean exemptClimbable) {
      this.exemptClimbable = exemptClimbable;
   }

   public void setFrozen(boolean frozen) {
      this.frozen = frozen;
   }

   public void setNearbyEntities(List nearbyEntities2) {
      this.nearbyEntities = nearbyEntities2;
   }

   public void setNearbyBlocksModern(List<Material> nearbyBlocksModern4) {
      this.nearbyBlocksModern = nearbyBlocksModern4;
   }

   public void setVehicleBlocks(List<Material> vehicleBlocks3) {
      this.vehicleBlocks = vehicleBlocks3;
   }

   public void setBlocksUnderModern(List blocksUnderModern2) {
      this.blocksUnderModern = blocksUnderModern2;
   }

   public void setBlockBelowModern(Material material) {
      this.blockBelowModern = material;
   }

   public void setBlockBelow2Modern(Material material) {
      this.blockBelow2Modern = material;
   }

   public void setBlockBelow3Modern(Material material) {
      this.blockBelow3Modern = material;
   }

   public static void setPositionProcessorControlState(int var0) {
      Vulcan_S = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_bae9a62fdc1b(int var0) {
      setPositionProcessorControlState(var0);
   }

   public static int getPositionProcessorControlState() {
      return Vulcan_S;
   }

   // Legacy entry retained for reflective and external callers.
   public static int method_1eeb18ec93f8() {
      return getPositionProcessorControlState();
   }

   public static int method_1a7b42fa3c41() {
      return 40;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
