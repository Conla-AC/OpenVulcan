package me.frep.vulcan.spigot.check.impl.movement.speed;

import com.github.retrooper.packetevents.event.PacketEvent;
import java.util.UUID;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.data.processor.VelocityProcessor;
import me.frep.vulcan.spigot.data.processor.ActionProcessor;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Speed", type = 'D', complexType = "Ground", description = "Moving too quickly on the ground.")
public class SpeedD extends AbstractCheck {
   public final UUID Vulcan_S;
   private static final long b = 89829126139677L;

   public SpeedD(PlayerData playerData) {
      super(playerData);

      this.Vulcan_S = UUID.fromString("662a6b8d-da3e-4c1c-8813-96ea6097278d");
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;

      if ((!(this.isPositionEvent((Long)xorValue2, packetEvent)) || this.isTeleporting()) || this.fuckedPosition()
         || this.data.getActionProcessor().getJumpBoostAmplifier() > 50
         || this.data.getActionProcessor().method_63922237cd48() > 50) { return; }

      double deltaXZ = this.data.getPositionProcessor().getDeltaXZ();

      double deltaY2 = this.data.getPositionProcessor().getDeltaY();

      boolean var198 = (this.data.getPositionProcessor().isFullyStuck()) || ((this.data.getPositionProcessor().isPartiallyStuck()));

      boolean var22 = var198;

      int serverGroundTicks = this.data.getPositionProcessor().getServerGroundTicks();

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

      boolean var219 = (this.data.getPositionProcessor().isNearStair()) || (!(this.data.getPositionProcessor().getSinceNearStairTicks() >= 20));

      boolean var34 = var219;
      boolean var35 = sinceNearSlimeTicks < 30;
      boolean var36 = sinceTrapdoorTicks < 40;

      boolean var37 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.DEPTH_STRIDER});

      boolean nearSlab = this.data.getPositionProcessor().isNearSlab();
      boolean var39 = sinceNearFenceTicks < 20;

      boolean var40 = this.data.getPositionProcessor().getSinceSoulSpeedTicks() < 30;

      boolean var41 = this.data.getPositionProcessor().getSinceNearSlimeTicks() < 30;
      double var42 = 0.2975;

      double var46 = this.data.getActionProcessor().getGenericMovementSpeed() / 0.1;
      double var183 = var42 * var46;
      switch (serverGroundTicks) {
         case 0:
         var183 += 0.323;
         if (var31 && !var22) {
            var183 += 0.076;
         }

         if (var32) {
            var183 += 0.08;
         }

         if (var34) {
            var183 += 0.35;
         }

         if (var31 && var32) {
            var183 += 0.35;
         }

         if (var35) {
            var183 += 0.05;
         }

         if (var36 && var32) {
            var183 += 0.6;
         }

         if (nearSlab) {
            var183 += 0.04;
         }

         if (sinceIceTicks == 0 && nearSlab) {
            var183 += 0.1;
         }

         if (var36) {
            var183 += 0.1;
         }

         if (var39) {
            var183 += 0.1;
         }

         if (deltaY2 == 0.42F) {
            var183 += 0.03;
         }
         break;
         case 1:
         var183 += 0.025;
         if (var31 && !var22) {
            var183 += 0.0728;
         }

         if (var32) {
            var183 += 0.1;
         }

         if (var34) {
            var183 += 0.35;
         }

         if (var31 && var32) {
            var183 += 0.45;
         }

         if (var35) {
            var183 += 0.05;
         }

         if (var36 && var32) {
            var183 += 0.55;
         }

         if (nearSlab) {
            var183 += 0.15;
         }

         if (var36) {
            var183 += 0.1;
         }

         if (var39) {
            var183 += 0.1;
         }
         break;
         case 2:
         var183 += 0.134;
         if (var31 && !var22) {
            var183 += 0.06694;
         }

         if (var32) {
            var183 += 0.08;
         }

         if (var33) {
            var183 += 0.04;
         }

         if (var34) {
            var183 += 0.35;
         }

         if (var31 && var32) {
            var183 += 0.4;
         }

         if (var36 && var32) {
            var183 += 0.55;
         }

         if (nearSlab) {
            var183 += 0.05;
         }

         if (var36) {
            var183 += 0.1;
         }

         if (sinceIceTicks == 0 && nearSlab) {
            var183 += 0.005;
         }

         if (var39) {
            var183 += 0.1;
         }
         break;
         case 3:
         var183 += 0.0693;
         if (var31 && !var22) {
            var183 += 0.036;
         }

         if (var32) {
            var183 += 0.045;
         }

         if (var34) {
            var183 += 0.35;
         }

         if (var36 && var32) {
            var183 += 0.35;
         }

         if (var31 && var32) {
            var183 += 0.35;
         }

         if (nearSlab) {
            var183 += 0.04;
         }

         if (var33) {
            var183 += 0.04;
         }

         if (var39) {
            var183 += 0.1;
         }

         if (var36) {
            var183 += 0.1;
         }
         break;
         case 4:
         var183 += 0.035;
         if (var31 && !var22) {
            var183 += 0.0411;
         }

         if (var32) {
            var183 += 0.03;
         }

         if (var34) {
            var183 += 0.35;
         }

         if (var36) {
            var183 += 0.1;
         }

         if (var36 && var32) {
            var183 += 0.35;
         }

         if (var31 && var32) {
            var183 += 0.35;
         }

         if (nearSlab) {
            var183 += 0.04;
         }
         break;
         case 5:
         var183 += 0.0205;
         if (var31 && !var22) {
            var183 += 0.0431;
         }

         if (var32) {
            var183 += 0.03;
         }

         if (var34) {
            var183 += 0.35;
         }

         if (var36 && var32) {
            var183 += 0.35;
         }

         if (nearSlab) {
            var183 += 0.04;
         }
         break;
         case 6:
         var183 += 0.009;
         if (var31 && !var22) {
            var183 += 0.0527;
         }

         if (var32) {
            var183 += 0.02;
         }

         if (var36 && var32) {
            var183 += 0.35;
         }

         if (nearSlab) {
            var183 += 0.04;
         }
         break;
         case 7:
         var183 += 0.005;
         if (var32) {
            var183 += 0.02;
         }

         if (var36 && var32) {
            var183 += 0.1;
         }
         break;
         case 8:
         var183 += 0.003;
         if (var32) {
            var183 += 0.02;
         }

         if (sinceIceTicks == 0 && nearSlab) {
            var183 += 0.02;
         }
         break;
         case 9:
         var183 += 0.0025;
         if (var32) {
            var183 += 0.02;
         }
      }

      if (sinceIceTicks == 0) {
         if (serverGroundTicks > 2 && serverGroundTicks < 9) {
            var183 += 0.09;
         } else if (serverGroundTicks >= 9 && serverGroundTicks < 15) {
            var183 += 0.09;
         } else if (serverGroundTicks >= 15) {
            var183 += 0.09;
         }
      }

      if (this.data.getPositionProcessor().getSinceCollidingVerticallyTicks() < 5) {
         var183 += 0.1;
      }

      if (sinceCollidingVerticallyTicks < 20 && serverGroundTicks < 15 && !var22) {
         var183 += 0.1;
      }

      if (nearSlab) {
         var183 += 0.1;
      }

      if (sinceIceTicks < 30 && serverGroundTicks >= 5 && serverGroundTicks <= 25 && var31) {
         var183 += 0.15;
      }

      if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.CANCELLED_PLACE})) {
         var183 += 0.08;
      }

      if (this.data.getPositionProcessor().getSinceNearSlabTicks() < 20) {
         var183 += 0.075;
      }

      if (sinceIceTicks < 30 && serverGroundTicks > 8) {
         var183 += 0.15;
      }

      if (this.data.getActionProcessor().method_a266db105403() > 0.2) {
         var183 += 0.025;
      }

      if (var37) {
         var183 += 0.1;
      }

      if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.FARMLAND})) {
         var183 += 0.05;
      }

      if (ServerUtil.isHigherThan1_16() && var40) {
         var183 += 0.5;
      }

      if (var32 && var41) {
         var183 += 0.35;
      }

      if (var41 && var31) {
         var183 += 0.1;
      }

      VelocityProcessor velocityProcessor2 = this.data.getVelocityProcessor();

      double var184 = var183 + velocityProcessor2.getMaxQueuedVelocityXZ() * Math.pow(0.915F, sinceVelocityTicks);

      if (this.data.getPositionProcessor().getSinceNearIceTicks() < 40) {
         var184 += 0.125;
      }

      if (this.data.getPositionProcessor().isNearTrapdoor()) {
         var184 += 0.125;
      }

      if (this.data.getPositionProcessor().getSinceAroundSlimeTicks() < 15) {
         var184 += 0.6;
      }

      if (ServerUtil.isHigherThan1_9() && Config.ENTITY_COLLISION_FIX
         && this.data.getPositionProcessor().getSinceEntityCollisionTicks() < 20) {
         var184 += 0.1;
      }

      if (this.data.getActionProcessor().getSinceIcePlaceTicks() < 40) {
         var184 += 0.2;
      }

      if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.PISTON})) {
         var184 += 0.325;
      }

      if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.CAKE})) {
         var184 += 0.1;
      }

      if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.STAIRS, ExemptType.SLAB})) {
         var184 += 0.45;
      }

      if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.BED})) {
         var184 += 0.25;
      }

      if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.FENCE})) {
         var184 += 0.225;
      }

      if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.SNOW})) {
         var184 += 0.1;
      }

      if (this.data.getPositionProcessor().isNearAmethyst()) {
         var184 += 0.05F;
         if (deltaY2 == 0.4375 || deltaY2 == 0.5625) {
            var184 += 0.25;
         }
      }

      final java.lang.Long var129Arg0 = xorValue;
      final me.frep.vulcan.spigot.exempt.type.ExemptType[] exemptTypeArray = new ExemptType[]{ExemptType.SNOW};
      if (this.isAnyExempt(var129Arg0, exemptTypeArray) && deltaY2 == 0.5) {
         var184 += 0.15F;
      }

      if (this.data.getActionProcessor().getSinceRavagerDamageTicks() < 30) {
         var184 += 2.0;
      }

      if (this.data.getActionProcessor().getSinceCrystalDamageTicks() < 5) {
         var184++;
      } else {
         if (this.data.getActionProcessor().getSinceCrystalDamageTicks() > 5
            && this.data.getActionProcessor().getSinceCrystalDamageTicks() < 25) {
            var184 += 0.5;
         }
      }

      if (this.data.getPositionProcessor().isNearPressurePlate()) {
         var184 += 0.08;
      }

      if (this.data.getPositionProcessor().method_15e979a5ad00()) {
         var184 += 0.125;
      }

      if (this.data.getPositionProcessor().isNearDoor()
         && this.data.getPositionProcessor().getSinceCollidingVerticallyTicks() < 10) {
         var184 += 0.15;
      }

      if (this.data.getPositionProcessor().isNearLantern()) {
         var184 += 0.075;
      }

      if (this.data.getPositionProcessor().isNearChain()) {
         var184 += 0.05;
         if (deltaY2 == 0.59375) {
            var184 += 0.2;
         }
      }

      int sinceExplosionTicks = this.data.getVelocityProcessor().getSinceExplosionTicks();

      VelocityProcessor velocityProcessor3 = this.data.getVelocityProcessor();

      double var185 = var184 + velocityProcessor3.getRetainedPositiveExplosionXZ() * Math.pow(0.915F, sinceExplosionTicks);

      if (this.data.getPositionProcessor().getSinceCollidingVerticallyTicks() < 10
         && this.data.getPositionProcessor().getSinceIceTicks() < 10) {
         var185 += 0.55;
      }

      if (this.data.getPositionProcessor().isNearPane()) {
         var185 += 0.075;
      }

      if (this.data.getActionProcessor().getGenericMovementSpeed() < 0.1 && serverGroundTicks <= 1) {
         ActionProcessor actionProcessor2 = this.data.getActionProcessor();

         double var50 = 0.1 - actionProcessor2.getGenericMovementSpeed();
         var185 += var50 + 0.01;
      }

      if (this.data.getActionProcessor().isHasSlowness() && serverGroundTicks <= 1) {
         ActionProcessor actionProcessor4 = this.data.getActionProcessor();

         var185 += actionProcessor4.method_4f4cbdfa69f6() * 0.05;
      }

      if (this.data.getPositionProcessor().method_14c033c546c7()) {
         var185 += 0.25;
      }

      if (this.data.getPositionProcessor().getSinceSpeedTicks() < 15
         && this.data.getPositionProcessor().getSinceSpeedTicks() < 0) {
         ActionProcessor actionProcessor5 = this.data.getActionProcessor();

         var185 += actionProcessor5.method_ce52dff5259f() * 0.075;
      }

      if (var185 < 0.295) {
         var185 = 0.295;
      }

      double var186 = deltaXZ - var185;

      boolean var52 = this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.FLIGHT,
            ExemptType.JOINED,
            ExemptType.CREATIVE,
            ExemptType.SHULKER,
            ExemptType.SHULKER_BOX,
            ExemptType.DOLPHINS_GRACE,
            ExemptType.TELEPORT,
            ExemptType.ILLEGAL_BLOCK,
            ExemptType.GLIDING,
            ExemptType.CANCELLED_MOVE,
            ExemptType.RIPTIDE,
            ExemptType.VEHICLE,
            ExemptType.BOAT,
            ExemptType.FISHING_ROD,
            ExemptType.ELYTRA,
            ExemptType.CHUNK,
            ExemptType.DEATH,
            ExemptType.SLEEPING,
            ExemptType.ENDER_PEARL,
            ExemptType.FROZEN,
            ExemptType.CHORUS_FRUIT,
            ExemptType.ENTITY_CRAM_FIX,
            ExemptType.SPECTATOR,
            ExemptType.WORLD_CHANGE,
            ExemptType.ANVIL,
            ExemptType.DRAGON_DAMAGE
      });
      boolean var53 = var186 > Config.SPEED_D_MIN_DIFFERENCE && serverGroundTicks >= 0;

      int sinceTeleportTicks = this.data.getActionProcessor().getSinceTeleportTicks();
      if (var53 && !var52) {
         if (!(this.increaseBuffer() > this.MAX_BUFFER)
            && (!(var186 > 0.5) || !(var186 < 100.0)
            || this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.SERVER_POSITION}))) {
            return;
         }

         this.fail((Long)xorValue3, ("speed=" + deltaXZ + " max=" + var185 + " diff=" + var186 + " ticks=" + serverGroundTicks + " deltaY=" + deltaY2 + " tp=" + sinceTeleportTicks));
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
