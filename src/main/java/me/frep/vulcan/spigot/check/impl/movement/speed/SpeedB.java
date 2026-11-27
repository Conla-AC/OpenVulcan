package me.frep.vulcan.spigot.check.impl.movement.speed;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.data.processor.VelocityProcessor;
import me.frep.vulcan.spigot.data.processor.PositionProcessor;
import me.frep.vulcan.spigot.data.processor.ActionProcessor;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Speed", type = 'B', complexType = "Ground", description = "Moving too quickly on the ground.")
public class SpeedB extends AbstractCheck {
   public SpeedB(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;

      if ((!(this.isPositionEvent((Long)xorValue2, packetEvent)) || this.isTeleporting()) || this.fuckedPosition()
         || this.data.getActionProcessor().getJumpBoostAmplifier() > 50
         || this.data.getActionProcessor().method_63922237cd48() > 50) { return; }

      boolean var177 = (this.data.getPositionProcessor().isFullyStuck()) || ((this.data.getPositionProcessor().isPartiallyStuck()));

      boolean var18 = var177;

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
      double var166 = var42 * var46;
      switch (clientGroundTicks) {
         case 0:
         var166 += 0.323;
         if (var31 && !var18) {
            var166 += 0.076;
         }

         if (var32) {
            var166 += 0.08;
         }

         if (nearStair) {
            var166 += 0.35;
         }

         if (var31 && var32) {
            var166 += 0.35;
         }

         if (var35) {
            var166 += 0.05;
         }

         if (var36 && var32) {
            var166 += 0.6;
         }

         if (nearSlab) {
            var166 += 0.04;
         }

         if (sinceIceTicks == 0 && nearSlab) {
            var166 += 0.1;
         }

         if (var36) {
            var166 += 0.1;
         }

         if (var39) {
            var166 += 0.1;
         }

         if (deltaY == 0.42F) {
            var166 += 0.03;
         }
         break;
         case 1:
         var166 += 0.025;
         if (var31 && !var18) {
            var166 += 0.0728;
         }

         if (var32) {
            var166 += 0.1;
         }

         if (nearStair) {
            var166 += 0.35;
         }

         if (var31 && var32) {
            var166 += 0.45;
         }

         if (var35) {
            var166 += 0.05;
         }

         if (var36 && var32) {
            var166 += 0.55;
         }

         if (nearSlab) {
            var166 += 0.15;
         }

         if (var36) {
            var166 += 0.1;
         }

         if (var39) {
            var166 += 0.1;
         }
         break;
         case 2:
         var166 += 0.134;
         if (var31 && !var18) {
            var166 += 0.06694;
         }

         if (var32) {
            var166 += 0.08;
         }

         if (var33) {
            var166 += 0.04;
         }

         if (nearStair) {
            var166 += 0.35;
         }

         if (var31 && var32) {
            var166 += 0.4;
         }

         if (var36 && var32) {
            var166 += 0.55;
         }

         if (nearSlab) {
            var166 += 0.15;
         }

         if (var36) {
            var166 += 0.1;
         }

         if (sinceIceTicks == 0 && nearSlab) {
            var166 += 0.005;
         }

         if (var39) {
            var166 += 0.1;
         }
         break;
         case 3:
         var166 += 0.0693;
         if (var31 && !var18) {
            var166 += 0.036;
         }

         if (var32) {
            var166 += 0.045;
         }

         if (nearStair) {
            var166 += 0.35;
         }

         if (var36 && var32) {
            var166 += 0.35;
         }

         if (var31 && var32) {
            var166 += 0.35;
         }

         if (nearSlab) {
            var166 += 0.04;
         }

         if (var33) {
            var166 += 0.04;
         }

         if (var39) {
            var166 += 0.1;
         }

         if (var36) {
            var166 += 0.1;
         }
         break;
         case 4:
         var166 += 0.035;
         if (var31 && !var18) {
            var166 += 0.0211;
         }

         if (var32) {
            var166 += 0.03;
         }

         if (nearStair) {
            var166 += 0.35;
         }

         if (var36) {
            var166 += 0.1;
         }

         if (var36 && var32) {
            var166 += 0.35;
         }

         if (var31 && var32) {
            var166 += 0.35;
         }

         if (nearSlab) {
            var166 += 0.04;
         }
         break;
         case 5:
         var166 += 0.0205;
         if (var31 && !var18) {
            var166 += 0.0231;
         }

         if (var32) {
            var166 += 0.03;
         }

         if (nearStair) {
            var166 += 0.35;
         }

         if (var36 && var32) {
            var166 += 0.35;
         }

         if (nearSlab) {
            var166 += 0.04;
         }
         break;
         case 6:
         var166 += 0.009;
         if (var31 && !var18) {
            var166 += 0.0027;
         }

         if (var32) {
            var166 += 0.02;
         }

         if (var36 && var32) {
            var166 += 0.35;
         }

         if (nearSlab) {
            var166 += 0.04;
         }
         break;
         case 7:
         var166 += 0.005;
         if (var32) {
            var166 += 0.02;
         }

         if (var36 && var32) {
            var166 += 0.1;
         }
         break;
         case 8:
         var166 += 0.003;
         if (var32) {
            var166 += 0.02;
         }

         if (sinceIceTicks == 0 && nearSlab) {
            var166 += 0.02;
         }
         break;
         case 9:
         var166 += 0.0025;
         if (var32) {
            var166 += 0.02;
         }
      }

      if (sinceIceTicks == 0) {
         if (clientGroundTicks > 2 && clientGroundTicks < 9) {
            var166 += 0.09;
         } else if (clientGroundTicks >= 9 && clientGroundTicks < 15) {
            var166 += 0.09;
         } else if (clientGroundTicks >= 15) {
            var166 += 0.09;
         }
      }

      if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.FARMLAND})) {
         var166 += 0.05;
      }

      if (sinceIceTicks < 30 && clientGroundTicks >= 5 && clientGroundTicks <= 25 && var31) {
         var166 += 0.15;
      }

      if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.CANCELLED_PLACE})) {
         var166 += 0.08;
      }

      if (sinceIceTicks < 30 && clientGroundTicks > 8) {
         var166 += 0.15;
      }

      if (var37) {
         var166 += 0.1;
      }

      if (ServerUtil.isHigherThan1_16() && var40) {
         var166 += 0.5;
      }

      if (var32 && var41) {
         var166 += 0.35;
      }

      if (var41 && var31) {
         var166 += 0.1;
      }

      if (this.data.getPositionProcessor().getSinceAroundSlimeTicks() < 25) {
         var166 += 1.5;
      }

      if (ServerUtil.isHigherThan1_9() && Config.ENTITY_COLLISION_FIX
         && this.data.getPositionProcessor().getSinceEntityCollisionTicks() < 20) {
         var166 += 0.1;
      }

      if (this.data.getActionProcessor().getSinceIcePlaceTicks() < 35) {
         var166 += 0.2;
      }

      if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.PISTON})) {
         var166 += 0.325;
      }

      if (this.data.getPositionProcessor().getSinceAroundSlabTicks() < 5) {
         var166 += 0.025;
      }

      if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.SNOW})) {
         var166 += 0.05;
      }

      if (this.data.getActionProcessor().getSinceRavagerDamageTicks() < 30) {
         var166 += 2.0;
      }

      if (this.data.getActionProcessor().getSinceCrystalDamageTicks() < 5) {
         var166++;
      } else {
         if (this.data.getActionProcessor().getSinceCrystalDamageTicks() > 5
            && this.data.getActionProcessor().getSinceCrystalDamageTicks() < 25) {
            var166 += 0.75;
         }
      }

      if (this.data.getPositionProcessor().isNearLantern()) {
         var166 += 0.02;
      }

      if (this.data.getPositionProcessor().isNearPressurePlate()) {
         var166 += 0.08;
      }

      if (this.data.getPositionProcessor().isNearDoor()
         && this.data.getPositionProcessor().getSinceCollidingVerticallyTicks() < 10) {
         var166 += 0.1;
      }

      int sinceExplosionTicks = this.data.getVelocityProcessor().getSinceExplosionTicks();

      VelocityProcessor velocityProcessor = this.data.getVelocityProcessor();

      double var167 = var166 + velocityProcessor.getRetainedPositiveExplosionXZ() * Math.pow(0.915F, sinceExplosionTicks);

      if (this.data.getPositionProcessor().getSinceCollidingVerticallyTicks() < 10
         && this.data.getPositionProcessor().getSinceIceTicks() < 10) {
         var167 += 0.55;
      }

      PositionProcessor positionProcessor = this.data.getPositionProcessor();

      if (positionProcessor.getSinceCollidingVerticallyTicks() < 10) {
         if (!this.data.getPositionProcessor().isNearChain()) {
            if (this.data.getPositionProcessor().isNearConduit()) {
               var167 += 0.1;
            } else { if (this.data.getPositionProcessor().isNearLantern()) {
                  var167 += 0.1;
               } }
         } else {
            var167 += 0.1;
         }
      }

      if (this.data.getPositionProcessor().isNearPane()) {
         var167 += 0.075;
      }

      if (this.data.getActionProcessor().method_a266db105403() > 0.2) {
         var167 += 0.025;
      }

      if (this.data.getActionProcessor().getGenericMovementSpeed() < 0.1 && clientGroundTicks <= 1) {
         ActionProcessor actionProcessor2 = this.data.getActionProcessor();

         double var49 = 0.1 - actionProcessor2.getGenericMovementSpeed();
         var167 += var49 + 0.01;
      }

      if (this.data.getActionProcessor().isHasSlowness() && clientGroundTicks <= 1) {
         ActionProcessor actionProcessor4 = this.data.getActionProcessor();

         var167 += actionProcessor4.method_4f4cbdfa69f6() * 0.05;
      }

      if (this.data.getPositionProcessor().getSinceSpeedTicks() < 15
         && this.data.getPositionProcessor().getSinceSpeedTicks() < 0) {
         ActionProcessor actionProcessor5 = this.data.getActionProcessor();

         var167 += actionProcessor5.method_ce52dff5259f() * 0.075;
      }

      VelocityProcessor velocityProcessor2 = this.data.getVelocityProcessor();

      double var168 = var167 + velocityProcessor2.getMaxQueuedVelocityXZ() * Math.pow(0.915F, sinceVelocityTicks);
      if (var168 < 0.295) {
         var168 = 0.295;
      }

      double var169 = deltaXZ - var168;

      boolean var51 = this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.FLIGHT,
            ExemptType.JOINED,
            ExemptType.CREATIVE,
            ExemptType.SHULKER,
            ExemptType.SHULKER_BOX,
            ExemptType.DOLPHINS_GRACE,
            ExemptType.TELEPORT,
            ExemptType.ILLEGAL_BLOCK,
            ExemptType.CHUNK,
            ExemptType.ELYTRA,
            ExemptType.GLIDING,
            ExemptType.RIPTIDE,
            ExemptType.VEHICLE,
            ExemptType.BOAT,
            ExemptType.FISHING_ROD,
            ExemptType.ENTITY_CRAM_FIX,
            ExemptType.DRAGON_DAMAGE,
            ExemptType.DEATH,
            ExemptType.SLEEPING,
            ExemptType.ENDER_PEARL,
            ExemptType.FROZEN,
            ExemptType.CHORUS_FRUIT,
            ExemptType.SPECTATOR,
            ExemptType.WORLD_CHANGE,
            ExemptType.ANVIL,
            ExemptType.CANCELLED_MOVE
      });
      boolean var52 = var169 > Config.SPEED_B_MIN_DIFFERENCE && clientGroundTicks >= 0;
      if (var52 && !var51) {
         if (!(this.increaseBuffer() > this.MAX_BUFFER)
            && (!(var169 > 0.5) || !(var169 < 100.0)
            || this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.SERVER_POSITION, ExemptType.CHORUS_FRUIT}))) {
            return;
         }

         this.fail((Long)xorValue3, ("speed=" + deltaXZ + " max=" + var168 + " diff=" + var169 + " ticks=" + clientGroundTicks + " deltaY=" + deltaY));
      } else {
         this.decayBuffer();
      }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
