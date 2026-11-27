package me.frep.vulcan.spigot.check.impl.movement.speed;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.data.processor.VelocityProcessor;
import me.frep.vulcan.spigot.data.processor.PositionProcessor;
import me.frep.vulcan.spigot.data.processor.ActionProcessor;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Speed", type = 'E', complexType = "Prediction", experimental = true, description = "Invalid friction.")
public class SpeedE extends AbstractCheck {
   private static boolean Vulcan_X = true;

   public SpeedE(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;

      if (((!(this.isPositionEvent((Long)xorValue2, packetEvent)) || this.isTeleporting()) || this.fuckedPosition())) { return; }

      double deltaXZ = this.data.getPositionProcessor().getDeltaXZ();

      double lastDeltaXZ = this.data.getPositionProcessor().getLastDeltaXZ();
      double var22 = 1.0E-4;
      double var24 = lastDeltaXZ * 0.91F;

      if (this.data.getPositionProcessor().getSinceLiquidTicks() < 20) {
         var22 += 0.1;

         if (this.data.getPositionProcessor().getSinceDolphinsGraceTicks() < 20) {
            var22 += 0.75;
         }

         if ((this.data.getPositionProcessor().getSinceDolphinsGraceTicks() < 20) && this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.DEPTH_STRIDER})) {
            var22++;
         }

         if (this.data.getVelocityProcessor().getSinceExplosionTicks() < 20) {
            VelocityProcessor velocityProcessor = this.data.getVelocityProcessor();

            var22 += velocityProcessor.getTotalExplosionXZ() + 0.05;
         }
      }

      if (this.data.getPositionProcessor().getSinceAroundSlimeTicks() < 10) {
         var24 += 0.35F;
      }

      if (this.data.getPositionProcessor().getSinceEntityCollisionTicks() < 20) {
         var22 += 0.155;
      }

      if (this.data.getPositionProcessor().isLastLastClientOnGround()) {
         var24 *= 0.6F;
      }

      if (this.data.getVelocityProcessor().hasQueuedVelocity()) {
         VelocityProcessor velocityProcessor2 = this.data.getVelocityProcessor();

         var24 += velocityProcessor2.getMaxQueuedVelocityXZ() + 0.025;
      }

      if (this.data.getVelocityProcessor().hasQueuedExplosion()) {
         VelocityProcessor velocityProcessor3 = this.data.getVelocityProcessor();

         var24 += velocityProcessor3.getTotalExplosionXZ() + 0.025;
      }

      if (this.data.getPositionProcessor().getSinceNearPistonTicks() < 20) {
         var24 += 0.3;
      }

      if (!this.data.getPositionProcessor().isLastClientOnGround()) {
         var24 += 0.025999999F;
      } else {
         if (!this.data.getPositionProcessor().isClientOnGround()) {
            if (this.data.getPositionProcessor().getDeltaY() >= 0.0) {
               var24 += 0.2F;
            } else { if (!(this.data.getActionProcessor().getJumpBoostAmplifier() >= 0)) {
                  var24 += 0.2F;
               } }
         } else {
            if (!(this.data.getActionProcessor().getJumpBoostAmplifier() >= 0)) {
               var24 += 0.2F;
            }
         }

         ActionProcessor actionProcessor = this.data.getActionProcessor();

         var24 += actionProcessor.getGenericMovementSpeed() * 1.3F * 0.16277136F / (float)Math.pow(0.54600006F, 3.0);
      }

      if (this.data.getActionProcessor().getTicksSincePacketGliding() < 20) {
         PositionProcessor positionProcessor = this.data.getPositionProcessor();

         var24 += positionProcessor.getLastGlidingDeltaXZ();
      }

      if (this.data.getPositionProcessor().getSinceNearIceTicks() < 20
         && this.data.getPositionProcessor().getSinceTrapdoorTicks() < 20) {
         var22 += 0.41;
      }

      if (this.data.getPositionProcessor().getSinceNearIceTicks() < 15) {
         var22 += 0.31;
      }

      if (this.data.getPositionProcessor().getSinceNearSlimeTicks() < 15) {
         var22 += 0.21;
      }

      if (this.data.getPositionProcessor().getSinceNearFarmlandTicks() < 15) {
         var22 += 0.31;
      }

      if (this.data.getActionProcessor().method_e212465aa809()
         && this.data.getActionProcessor().getSinceBlockPlaceTicks() < 20) {
         var22 += 0.1;
      }

      if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.FARMLAND})) {
         var22 += 0.05;
      }

      if (this.data.getPositionProcessor().getSinceNearIceTicks() < 15
         && this.data.getPositionProcessor().getSinceCollidingVerticallyTicks() < 15) {
         var22 += 0.35;
      }

      if (this.data.getPositionProcessor().getSinceSwimmingTicks() < 20
         && this.data.getActionProcessor().getSinceBlockPlaceTicks() < 20) {
         var22 += 0.15;
      }

      if (this.data.getVelocityProcessor().getSinceHighVelocityTicks() < 25
         && this.data.getPositionProcessor().getSinceIceTicks() < 25) {
         var22 += 0.525;
      }

      if (this.data.getActionProcessor().method_bdd9fb3f0a0c() < 20
         && this.data.getActionProcessor().method_e212465aa809()
         && this.data.getPositionProcessor().getSinceSoulSpeedTicks() < 20) {
         var22 += 0.05;
      }

      double var218;

      double var26 = deltaXZ - var24;

      double genericMovementSpeed = this.data.getActionProcessor().getGenericMovementSpeed();

      if (this.data.getPositionProcessor().isClientOnGround() && this.data.getPositionProcessor().isLastClientOnGround()) {
         var218 = 2.0;
      } else { var218 = 1.125; }

      double var28 = Math.max(0.2625, genericMovementSpeed * var218);
      boolean var30 = var26 > var22 && deltaXZ > var28;

      boolean var199 = (this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.FLIGHT,
            ExemptType.TELEPORT,
            ExemptType.SLEEPING,
            ExemptType.GLIDING,
            ExemptType.RIPTIDE,
            ExemptType.WEB,
            ExemptType.CREATIVE,
            ExemptType.ENDER_PEARL,
            ExemptType.VEHICLE,
            ExemptType.WORLD_CHANGE,
            ExemptType.CHUNK,
            ExemptType.TELEPORT,
            ExemptType.HONEY,
            ExemptType.CHORUS_FRUIT
      })) || (!(this.data.getPositionProcessor().getSinceNearPistonTicks() >= 20));

      boolean var31 = var199;
      if ((!(var30) || var31)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            StringBuilder stringBuilder = new StringBuilder()
            .append("dXZ=")
            .append(deltaXZ)
            .append(" diff=")
            .append(var26)
            .append(" min=")
            .append(var22)
            .append(" tp=");

            ActionProcessor actionProcessor3 = this.data.getActionProcessor();

            StringBuilder stringBuilder2 = stringBuilder.append(actionProcessor3.getSinceTeleportTicks()).append(" g=");

            ActionProcessor actionProcessor4 = this.data.getActionProcessor();

            StringBuilder stringBuilder3 = stringBuilder2.append(actionProcessor4.isPacketGliding()).append(" v=");

            VelocityProcessor velocityProcessor4 = this.data.getVelocityProcessor();

            this.fail((Long)xorValue3, stringBuilder3.append(velocityProcessor4.getSinceVelocityTicks()).toString());
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   public static void setSpeedEControlState(boolean var0) {
      Vulcan_X = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_545898ebd719(boolean var0) {
      setSpeedEControlState(var0);
   }

   public static boolean getSpeedEControlState() {
      return Vulcan_X;
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_f1549841a6a2() {
      return getSpeedEControlState();
   }

   public static boolean method_f3893703de8b() {
      return false;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
