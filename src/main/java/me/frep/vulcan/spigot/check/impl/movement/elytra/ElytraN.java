package me.frep.vulcan.spigot.check.impl.movement.elytra;

import com.github.retrooper.packetevents.event.PacketEvent;
import java.util.UUID;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.data.processor.PositionProcessor;
import me.frep.vulcan.spigot.data.processor.ActionProcessor;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Elytra", type = 'N', experimental = true, complexType = "Ground", description = "Moving too quickly on the ground.")
public class ElytraN extends AbstractCheck {
   public final UUID Vulcan_g;
   private static AbstractCheck[] Vulcan_d = new AbstractCheck[1];
   private static final long b = 42788568679480L;

   public ElytraN(PlayerData playerData) {
      this(prepareConstructorState53_0(playerData), playerData);
   }

   private ElytraN(ConstructorState53_0 state, PlayerData playerData) {
      super(state.argument0);

      this.Vulcan_g = UUID.fromString("662a6b8d-da3e-4c1c-8813-96ea6097278d");
   }

   private static ConstructorState53_0 prepareConstructorState53_0(PlayerData playerData) {
      ElytraN.getElytraNControlState();

      return new ConstructorState53_0(playerData);
   }

   private static final class ConstructorState53_0 {
      final me.frep.vulcan.spigot.data.PlayerData argument0;
      ConstructorState53_0(me.frep.vulcan.spigot.data.PlayerData argument0) {
         this.argument0 = argument0;
      }
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      boolean var159;

      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;
      getElytraNControlState();

      { if (((!(this.isPositionEvent((Long)xorValue2, packetEvent)) || this.isTeleporting()) || this.fuckedPosition())) { return; }
         {
            if (this.data.getActionProcessor().getJumpBoostAmplifier() > 50
               || this.data.getActionProcessor().method_63922237cd48() > 50) {
               return;
            }

            var159 = (this.data.getPositionProcessor().isFullyStuck()) || ((this.data.getPositionProcessor().isPartiallyStuck()));

            boolean var18 = var159;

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
            double var151 = var42 * var46;
            switch (clientGroundTicks) {
               case 0:
               var151 += 0.323;
               if (var31 && !var18) {
                  var151 += 0.076;
               }

               if (var32) {
                  var151 += 0.08;
               }

               if (nearStair) {
                  var151 += 0.35;
               }

               if (var31 && var32) {
                  var151 += 0.35;
               }

               if (var35) {
                  var151 += 0.05;
               }

               if (var36 && var32) {
                  var151 += 0.6;
               }

               if (nearSlab) {
                  var151 += 0.04;
               }

               if (sinceIceTicks == 0 && nearSlab) {
                  var151 += 0.1;
               }

               if (var36) {
                  var151 += 0.1;
               }

               if (var39) {
                  var151 += 0.1;
               }

               if (deltaY == 0.42F) {
                  var151 += 0.03;
               }
               break;
               case 1:
               var151 += 0.025;
               if (var31 && !var18) {
                  var151 += 0.0728;
               }

               if (var32) {
                  var151 += 0.1;
               }

               if (nearStair) {
                  var151 += 0.35;
               }

               if (var31 && var32) {
                  var151 += 0.45;
               }

               if (var35) {
                  var151 += 0.05;
               }

               if (var36 && var32) {
                  var151 += 0.55;
               }

               if (nearSlab) {
                  var151 += 0.15;
               }

               if (var36) {
                  var151 += 0.1;
               }

               if (var39) {
                  var151 += 0.1;
               }
               break;
               case 2:
               var151 += 0.134;
               if (var31 && !var18) {
                  var151 += 0.06694;
               }

               if (var32) {
                  var151 += 0.08;
               }

               if (var33) {
                  var151 += 0.04;
               }

               if (nearStair) {
                  var151 += 0.35;
               }

               if (var31 && var32) {
                  var151 += 0.4;
               }

               if (var36 && var32) {
                  var151 += 0.55;
               }

               if (nearSlab) {
                  var151 += 0.15;
               }

               if (var36) {
                  var151 += 0.1;
               }

               if (sinceIceTicks == 0 && nearSlab) {
                  var151 += 0.005;
               }

               if (var39) {
                  var151 += 0.1;
               }
               break;
               case 3:
               var151 += 0.0693;
               if (var31 && !var18) {
                  var151 += 0.036;
               }

               if (var32) {
                  var151 += 0.045;
               }

               if (nearStair) {
                  var151 += 0.35;
               }

               if (var36 && var32) {
                  var151 += 0.35;
               }

               if (var31 && var32) {
                  var151 += 0.35;
               }

               if (nearSlab) {
                  var151 += 0.04;
               }

               if (var33) {
                  var151 += 0.04;
               }

               if (var39) {
                  var151 += 0.1;
               }

               if (var36) {
                  var151 += 0.1;
               }
               break;
               case 4:
               var151 += 0.035;
               if (var31 && !var18) {
                  var151 += 0.0211;
               }

               if (var32) {
                  var151 += 0.03;
               }

               if (nearStair) {
                  var151 += 0.35;
               }

               if (var36) {
                  var151 += 0.1;
               }

               if (var36 && var32) {
                  var151 += 0.35;
               }

               if (var31 && var32) {
                  var151 += 0.35;
               }

               if (nearSlab) {
                  var151 += 0.04;
               }
               break;
               case 5:
               var151 += 0.0205;
               if (var31 && !var18) {
                  var151 += 0.0231;
               }

               if (var32) {
                  var151 += 0.03;
               }

               if (nearStair) {
                  var151 += 0.35;
               }

               if (var36 && var32) {
                  var151 += 0.35;
               }

               if (nearSlab) {
                  var151 += 0.04;
               }
               break;
               case 6:
               var151 += 0.009;
               if (var31 && !var18) {
                  var151 += 0.0027;
               }

               if (var32) {
                  var151 += 0.02;
               }

               if (var36 && var32) {
                  var151 += 0.35;
               }

               if (nearSlab) {
                  var151 += 0.04;
               }
               break;
               case 7:
               var151 += 0.005;
               if (var32) {
                  var151 += 0.02;
               }

               if (var36 && var32) {
                  var151 += 0.1;
               }
               break;
               case 8:
               var151 += 0.003;
               if (var32) {
                  var151 += 0.02;
               }

               if (sinceIceTicks == 0 && nearSlab) {
                  var151 += 0.02;
               }
               break;
               case 9:
               var151 += 0.0025;
               if (var32) {
                  var151 += 0.02;
               }
            }

            if (sinceIceTicks == 0) {
               if (clientGroundTicks > 2 && clientGroundTicks < 9) {
                  var151 += 0.09;
               } else if (clientGroundTicks >= 9 && clientGroundTicks < 15) {
                  var151 += 0.09;
               } else if (clientGroundTicks >= 15) {
                  var151 += 0.09;
               }
            }

            if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.FARMLAND})) {
               var151 += 0.05;
            }

            if (sinceIceTicks < 30 && clientGroundTicks >= 5 && clientGroundTicks <= 25 && var31) {
               var151 += 0.15;
            }

            if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.CANCELLED_PLACE})) {
               var151 += 0.08;
            }

            if (sinceIceTicks < 30 && clientGroundTicks > 8) {
               var151 += 0.15;
            }

            if (var37) {
               var151 += 0.1;
            }

            if (ServerUtil.isHigherThan1_16() && var40 && this.data.getActionProcessor().getSpeedAmplifier() > 3) {
               var151 += 1.25;
            }

            if (ServerUtil.isHigherThan1_16() && var40) {
               var151 += 0.5;
            }

            if (var32 && var41) {
               var151 += 0.35;
            }

            if (var41 && var31) {
               var151 += 0.1;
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
               var151 += maxQueuedVelocityXZ + 0.05;
               break;
               case 8:
               case 9:
               case 10:
               case 11:
               case 12:
               case 13:
               case 14:
               case 15:
               var151 += maxQueuedVelocityXZ * 0.75;
               break;
               case 16:
               case 17:
               case 18:
               case 19:
               case 20:
               var151 += maxQueuedVelocityXZ * 0.6;
               break;
               case 21:
               case 22:
               case 23:
               case 24:
               case 25:
               var151 += maxQueuedVelocityXZ * 0.5;
               break;
               case 26:
               case 27:
               case 28:
               case 29:
               case 30:
               var151 += maxQueuedVelocityXZ * 0.35;
               break;
               case 31:
               case 32:
               case 33:
               case 34:
               case 35:
               var151 += maxQueuedVelocityXZ * 0.25;
               break;
               case 36:
               case 37:
               case 38:
               case 39:
               case 40:
               var151 += maxQueuedVelocityXZ * 0.1;
            }

            if (this.data.getPositionProcessor().getSinceAroundSlimeTicks() < 25) {
               var151 += 1.5;
            }

            if (ServerUtil.isHigherThan1_9() && Config.ENTITY_COLLISION_FIX
               && this.data.getPositionProcessor().getSinceEntityCollisionTicks() < 20) {
               var151 += 0.1;
            }

            if (this.data.getActionProcessor().getSinceIcePlaceTicks() < 35) {
               var151 += 0.2;
            }

            if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.PISTON})) {
               var151 += 0.325;
            }

            if (this.data.getPositionProcessor().getSinceAroundSlabTicks() < 5) {
               var151 += 0.025;
            }

            if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.SNOW})) {
               var151 += 0.05;
            }

            if (this.data.getActionProcessor().getSinceRavagerDamageTicks() < 30) {
               var151 += 2.0;
            }

            if (this.data.getActionProcessor().getSinceCrystalDamageTicks() < 5) {
               var151++;
            } else {
               if (this.data.getActionProcessor().getSinceCrystalDamageTicks() > 5
                  && this.data.getActionProcessor().getSinceCrystalDamageTicks() < 25) {
                  var151 += 0.75;
               }
            }

            if (this.data.getPositionProcessor().isNearPressurePlate()) {
               var151 += 0.08;
            }

            if (this.data.getPositionProcessor().isNearDoor()
               && this.data.getPositionProcessor().getSinceCollidingVerticallyTicks() < 10) {
               var151 += 0.1;
            }

            if (var151 < 0.295) {
               var151 = 0.295;
            }

            {
               if (this.data.getPositionProcessor().getSinceGlidingTicks() >= 20) {
                  if (!(this.data.getActionProcessor().getTicksSincePacketGliding() >= 20) && clientGroundTicks < 5) {
                     PositionProcessor positionProcessor = this.data.getPositionProcessor();

                     var151 += positionProcessor.getLastGlidingDeltaXZ();
                  }
               } else {
                  if (clientGroundTicks < 5) {
                     PositionProcessor positionProcessor = this.data.getPositionProcessor();

                     var151 += positionProcessor.getLastGlidingDeltaXZ();
                  }
               }
            }

            if (this.data.getPositionProcessor().getSinceSpeedTicks() < 10
               && this.data.getPositionProcessor().getSinceSpeedTicks() > 0) {
               ActionProcessor actionProcessor = this.data.getActionProcessor();

               var151 += actionProcessor.method_ce52dff5259f() * 0.075;
            }

            if (this.data.getPositionProcessor().getSinceFireworkTicks() < 20 && clientGroundTicks < 5) {
               var151 += 1.5;
            }

            double var50 = deltaXZ - var151;

            boolean var52 = this.isAnyExempt((Long)xorValue, new ExemptType[]{
                  ExemptType.FLIGHT,
                  ExemptType.JOINED,
                  ExemptType.CREATIVE,
                  ExemptType.SHULKER,
                  ExemptType.SHULKER_BOX,
                  ExemptType.DOLPHINS_GRACE,
                  ExemptType.TELEPORT,
                  ExemptType.ILLEGAL_BLOCK,
                  ExemptType.CHUNK,
                  ExemptType.RIPTIDE,
                  ExemptType.VEHICLE,
                  ExemptType.BOAT,
                  ExemptType.FISHING_ROD,
                  ExemptType.ENTITY_CRAM_FIX,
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
            boolean var53 = var50 > 0.01 && clientGroundTicks >= 0;

            boolean wearingElytra = this.data.getActionProcessor().isWearingElytra();
            if (var53 && !var52 && wearingElytra) {
               if (!(this.increaseBuffer() > this.MAX_BUFFER)
                  && (!(var50 > 0.5) || !(var50 < 100.0)
                  || this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.SERVER_POSITION, ExemptType.CHORUS_FRUIT}))) {
                  return;
               }

               this.fail((Long)xorValue3, ("speed=" + deltaXZ + " max=" + var151 + " diff=" + var50 + " ticks=" + clientGroundTicks + " deltaY=" + deltaY));
            } else {
               this.decayBuffer();
            }
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   public static void setElytraNControlState(AbstractCheck[] abstractCheckArray) {
      Vulcan_d = abstractCheckArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_db625c37bdee(AbstractCheck[] abstractCheckArray) {
      setElytraNControlState(abstractCheckArray);
   }

   public static AbstractCheck[] getElytraNControlState() {
      return Vulcan_d;
   }

   // Legacy entry retained for reflective and external callers.
   public static AbstractCheck[] method_2726cd55baab() {
      return getElytraNControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
