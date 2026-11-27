package me.frep.vulcan.spigot.check.impl.player.invalid;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.data.processor.ActionProcessor;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Invalid", type = 'J', complexType = "Motion", description = "Moving too quickly.", experimental = true)
public class InvalidJ extends AbstractCheck {
   private static boolean Vulcan_d = false;

   public InvalidJ(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;

      if ((!(this.isPositionEvent((Long)xorValue2, packetEvent)) || this.isTeleporting())) { return; }

      boolean var147 = (this.data.getPositionProcessor().isFullyStuck() || this.data.getPositionProcessor().isPartiallyStuck());

      boolean var18 = var147;
      if (!var18 || this.data.getActionProcessor().getJumpBoostAmplifier() > 50
         || this.data.getPositionProcessor().isNearDripstone() || this.data.getPositionProcessor().isNearChain()
         || this.data.getPositionProcessor().isNearLantern()) {
         return;
      }

      double deltaXZ = this.data.getPositionProcessor().getDeltaXZ();

      double deltaY = this.data.getPositionProcessor().getDeltaY();

      int clientGroundTicks = this.data.getPositionProcessor().getClientGroundTicks();

      int sinceCollidingVerticallyTicks = this.data.getPositionProcessor().getSinceCollidingVerticallyTicks();

      int sinceIceTicks = this.data.getPositionProcessor().getSinceIceTicks();

      int sinceNearSlimeTicks = this.data.getPositionProcessor().getSinceNearSlimeTicks();

      int sinceVelocityTicks = this.data.getVelocityProcessor().getSinceVelocityTicks();

      int sinceTrapdoorTicks = this.data.getPositionProcessor().getSinceTrapdoorTicks();

      int sinceNearFenceTicks = this.data.getPositionProcessor().getSinceNearFenceTicks();

      int sinceNearBedTicks = this.data.getPositionProcessor().getSinceNearBedTicks();
      boolean var31 = sinceCollidingVerticallyTicks < 45;
      boolean var32 = sinceIceTicks < 60;
      boolean var33 = sinceNearBedTicks < 30;

      boolean nearStair = this.data.getPositionProcessor().isNearStair();
      boolean var35 = sinceNearSlimeTicks < 30;
      boolean var36 = sinceTrapdoorTicks < 40;

      boolean var37 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.DEPTH_STRIDER});

      boolean nearSlab = this.data.getPositionProcessor().isNearSlab();
      boolean var39 = sinceNearFenceTicks < 20;

      boolean var40 = this.data.getPositionProcessor().getSinceSoulSpeedTicks() < 30;

      boolean var41 = this.data.getPositionProcessor().getSinceNearSlimeTicks() < 30;
      double var42 = 0.2975;

      double var46 = this.data.getActionProcessor().getGenericMovementSpeed() / 0.1;
      double var143 = var42 * var46;
      switch (clientGroundTicks) {
         case 0:
         var143 += 0.03;
         if (var32) {
            var143 += 0.08;
         }

         if (nearStair) {
            var143 += 0.35;
         }

         if (var31 && var32) {
            var143 += 0.35;
         }

         if (var35) {
            var143 += 0.05;
         }

         if (var36 && var32) {
            var143 += 0.6;
         }

         if (nearSlab) {
            var143 += 0.04;
         }

         if (sinceIceTicks == 0 && nearSlab) {
            var143 += 0.1;
         }

         if (var36) {
            var143 += 0.1;
         }

         if (var39) {
            var143 += 0.1;
         }

         if (deltaY == 0.42F) {
            var143 += 0.03;
         }
         break;
         case 1:
         var143 += 0.025;
         if (var32) {
            var143 += 0.1;
         }

         if (nearStair) {
            var143 += 0.35;
         }

         if (var31 && var32) {
            var143 += 0.45;
         }

         if (var35) {
            var143 += 0.05;
         }

         if (var36 && var32) {
            var143 += 0.55;
         }

         if (nearSlab) {
            var143 += 0.15;
         }

         if (var36) {
            var143 += 0.1;
         }

         if (var39) {
            var143 += 0.1;
         }
         break;
         case 2:
         var143 += 0.134;
         ;

         if (var32) {
            var143 += 0.08;
         }

         if (var33) {
            var143 += 0.04;
         }

         if (nearStair) {
            var143 += 0.35;
         }

         if (var31 && var32) {
            var143 += 0.4;
         }

         if (var36 && var32) {
            var143 += 0.55;
         }

         if (nearSlab) {
            var143 += 0.15;
         }

         if (var36) {
            var143 += 0.1;
         }

         if (sinceIceTicks == 0 && nearSlab) {
            var143 += 0.005;
         }

         if (var39) {
            var143 += 0.1;
         }
         break;
         case 3:
         var143 += 0.0693;
         ;

         if (var32) {
            var143 += 0.045;
         }

         if (nearStair) {
            var143 += 0.35;
         }

         if (var36 && var32) {
            var143 += 0.35;
         }

         if (var31 && var32) {
            var143 += 0.35;
         }

         if (nearSlab) {
            var143 += 0.04;
         }

         if (var33) {
            var143 += 0.04;
         }

         if (var39) {
            var143 += 0.1;
         }

         if (var36) {
            var143 += 0.1;
         }
         break;
         case 4:
         var143 += 0.035;
         ;

         if (var32) {
            var143 += 0.03;
         }

         if (nearStair) {
            var143 += 0.35;
         }

         if (var36) {
            var143 += 0.1;
         }

         if (var36 && var32) {
            var143 += 0.35;
         }

         if (var31 && var32) {
            var143 += 0.35;
         }

         if (nearSlab) {
            var143 += 0.04;
         }
         break;
         case 5:
         var143 += 0.0205;
         ;

         if (var32) {
            var143 += 0.03;
         }

         if (nearStair) {
            var143 += 0.35;
         }

         if (var36 && var32) {
            var143 += 0.35;
         }

         if (nearSlab) {
            var143 += 0.04;
         }
         break;
         case 6:
         var143 += 0.009;
         ;

         if (var32) {
            var143 += 0.02;
         }

         if (var36 && var32) {
            var143 += 0.35;
         }

         if (nearSlab) {
            var143 += 0.04;
         }
         break;
         case 7:
         var143 += 0.005;
         if (var32) {
            var143 += 0.02;
         }

         if (var36 && var32) {
            var143 += 0.1;
         }
         break;
         case 8:
         var143 += 0.003;
         if (var32) {
            var143 += 0.02;
         }

         if (sinceIceTicks == 0 && nearSlab) {
            var143 += 0.02;
         }
         break;
         case 9:
         var143 += 0.0025;
         if (var32) {
            var143 += 0.02;
         }
      }

      if (sinceIceTicks == 0) {
         if (clientGroundTicks > 2 && clientGroundTicks < 9) {
            var143 += 0.09;
         } else if (clientGroundTicks >= 9 && clientGroundTicks < 15) {
            var143 += 0.09;
         } else if (clientGroundTicks >= 15) {
            var143 += 0.09;
         }
      }

      if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.FARMLAND})) {
         var143 += 0.05;
      }

      if (sinceIceTicks < 30 && clientGroundTicks >= 5 && clientGroundTicks <= 25 && var31) {
         var143 += 0.15;
      }

      if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.CANCELLED_PLACE})) {
         var143 += 0.08;
      }

      if (sinceIceTicks < 30 && clientGroundTicks > 8) {
         var143 += 0.15;
      }

      if (var37) {
         var143 += 0.1;
      }

      if ((ServerUtil.isHigherThan1_16() && var40) && (this.data.getActionProcessor().getSpeedAmplifier() > 3)) {
         var143 += 1.25;
      }

      if (ServerUtil.isHigherThan1_16() && var40) {
         var143 += 0.5;
      }

      if (var32 && var41) {
         var143 += 0.35;
      }

      if (var41 && var31) {
         var143 += 0.1;
      }

      if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.SLAB})) {
         var143 += 0.3;
      }

      if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.STAIRS})) {
         var143 += 0.5;
      }

      double maxQueuedVelocityXZ = this.data.getVelocityProcessor().getMaxQueuedVelocityXZ();
      switch (sinceVelocityTicks) {
         case 0:
         case 1:
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         var143 += maxQueuedVelocityXZ + 0.05;
         break;
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
         case 15:
         var143 += maxQueuedVelocityXZ * 0.75;
         break;
         case 16:
         case 17:
         case 18:
         case 19:
         case 20:
         var143 += maxQueuedVelocityXZ * 0.6;
         break;
         case 21:
         case 22:
         case 23:
         case 24:
         case 25:
         var143 += maxQueuedVelocityXZ * 0.5;
         break;
         case 26:
         case 27:
         case 28:
         case 29:
         case 30:
         var143 += maxQueuedVelocityXZ * 0.35;
         break;
         case 31:
         case 32:
         case 33:
         case 34:
         case 35:
         var143 += maxQueuedVelocityXZ * 0.25;
         break;
         case 36:
         case 37:
         case 38:
         case 39:
         case 40:
         var143 += maxQueuedVelocityXZ * 0.1;
      }

      if (this.data.getPositionProcessor().getSinceAroundSlimeTicks() < 15) {
         var143 += 0.7;
      }

      if ((ServerUtil.isHigherThan1_9() && Config.ENTITY_COLLISION_FIX) && (this.data.getPositionProcessor().getSinceEntityCollisionTicks() < 20)) {
         var143 += 0.1;
      }

      if (this.data.getActionProcessor().getSinceIcePlaceTicks() < 35) {
         var143 += 0.2;
      }

      if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.PISTON})) {
         var143 += 0.325;
      }

      if (this.data.getPositionProcessor().getSinceAroundSlabTicks() < 5) {
         var143 += 0.025;
      }

      if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.SNOW})) {
         var143 += 0.05;
      }

      if (this.data.getActionProcessor().getSinceRavagerDamageTicks() < 30) {
         var143 += 2.0;
      }

      if (this.data.getActionProcessor().getSinceCrystalDamageTicks() < 5) {
         var143 += 0.65;
      } else {
         if ((this.data.getActionProcessor().getSinceCrystalDamageTicks() > 5) && (this.data.getActionProcessor().getSinceCrystalDamageTicks() < 25)) {
            var143 += 0.3;
         }
      }

      if (this.data.getPositionProcessor().getSinceSpeedTicks() < 10) {
         ActionProcessor actionProcessor = this.data.getActionProcessor();

         var143 += actionProcessor.method_ce52dff5259f() * 0.075;
      }

      double var50 = deltaXZ - var143;

      var147 = (this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.FLIGHT,
            ExemptType.JOINED,
            ExemptType.CREATIVE,
            ExemptType.SHULKER,
            ExemptType.SHULKER_BOX,
            ExemptType.BAMBOO,
            ExemptType.CAKE,
            ExemptType.PRESSURE_PLATE,
            ExemptType.CHUNK,
            ExemptType.DOLPHINS_GRACE,
            ExemptType.TELEPORT,
            ExemptType.ILLEGAL_BLOCK,
            ExemptType.GLIDING,
            ExemptType.DOOR,
            ExemptType.RIPTIDE,
            ExemptType.VEHICLE,
            ExemptType.BOAT,
            ExemptType.FISHING_ROD,
            ExemptType.ELYTRA,
            ExemptType.SIGN,
            ExemptType.DEATH,
            ExemptType.SLEEPING,
            ExemptType.ENDER_PEARL,
            ExemptType.FROZEN,
            ExemptType.CHORUS_FRUIT,
            ExemptType.SPECTATOR,
            ExemptType.WORLD_CHANGE,
            ExemptType.ANVIL,
            ExemptType.CANCELLED_MOVE,
            ExemptType.GLASS_PANE,
            ExemptType.FENCE,
            ExemptType.BED
      }) || ((this.data.getPositionProcessor().method_9d6fb3630ab1() || ((this.data.getPositionProcessor().method_08e5c2446d3c() || this.data.getPositionProcessor().isNearDaylightSensor())))));

      boolean var52 = var147;
      boolean var53 = var50 > Config.SPEED_B_MIN_DIFFERENCE && clientGroundTicks >= 0;
      if (var53 && !var52) {
         if (!(this.increaseBuffer() > this.MAX_BUFFER)
            && (!(var50 > 0.5) || !(var50 < 100.0)
            || this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.SERVER_POSITION, ExemptType.CHORUS_FRUIT}))) {
            return;
         }

         this.fail((Long)xorValue3, ("speed=" + deltaXZ + " max=" + var143 + " diff=" + var50 + " ticks=" + clientGroundTicks + " deltaY=" + deltaY));
      } else {
         this.decayBuffer();
      }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   public static void setInvalidJControlState(boolean var0) {
      Vulcan_d = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_97fd4a721feb(boolean var0) {
      setInvalidJControlState(var0);
   }

   public static boolean getInvalidJControlState() {
      return Vulcan_d;
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_14091fb9c2c4() {
      return getInvalidJControlState();
   }

   public static boolean method_445d4cfff84b() {
      return true;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
