package me.frep.vulcan.spigot.check.impl.movement.elytra;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.data.processor.VelocityProcessor;
import me.frep.vulcan.spigot.data.processor.ActionProcessor;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Elytra", type = 'L', complexType = "Ascending", description = "Moving up wrongly.")
public class ElytraL extends AbstractCheck {
   public ElytraL(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;
      ElytraN.getElytraNControlState();

      if (!(this.isPositionEvent((Long)xorValue2, packetEvent)) || this.isTeleporting()
         || !this.data.getActionProcessor().isBukkitGliding()) { return; }

      double deltaY2 = this.data.getPositionProcessor().getDeltaY();

      float pitch2 = this.data.getRotationProcessor().getPitch();

      boolean var66 = (this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.DRAGON_DAMAGE,
            ExemptType.EXPLOSION,
            ExemptType.FIREWORK,
            ExemptType.TELEPORT,
            ExemptType.FISHING_ROD,
            ExemptType.RIPTIDE,
            ExemptType.BUBBLE_COLUMN,
            ExemptType.LIQUID,
            ExemptType.SLIME,
            ExemptType.PISTON,
            ExemptType.WORLD_CHANGE,
            ExemptType.SWIMMING,
            ExemptType.BED,
            ExemptType.LEVITATION,
            ExemptType.FLIGHT
      })) || (!(this.data.getPositionProcessor().getSinceFuckingEntityTicks() >= 200));

      boolean var21 = var66;
      double var22 = 1.45;

      if (this.data.getVelocityProcessor().getSinceVelocityEnqueueTicks() < 30) {
         VelocityProcessor velocityProcessor = this.data.getVelocityProcessor();

         var22 += velocityProcessor.getMaxQueuedVelocityY();
      }

      if (this.data.getVelocityProcessor().getSinceExplosionTicks() < 30) {
         VelocityProcessor velocityProcessor2 = this.data.getVelocityProcessor();

         var22 += velocityProcessor2.getRetainedPositiveExplosionY();
      }

      if (this.data.getActionProcessor().getJumpBoostAmplifier() > 0) {
         ActionProcessor actionProcessor = this.data.getActionProcessor();

         var22 += actionProcessor.getJumpBoostAmplifier() * 0.125;
      }

      if (this.data.getActionProcessor().method_63922237cd48() > 0) {
         ActionProcessor actionProcessor2 = this.data.getActionProcessor();

         var22 += actionProcessor2.getJumpBoostAmplifier() * 0.125;
      }

      int sinceRiptideTicks = this.data.getPositionProcessor().getSinceRiptideTicks();
      boolean var25 = sinceRiptideTicks < 400;
      boolean var26 = deltaY2 > var22 && pitch2 > -20.0F;
      if (((!(var26) || var21) || var25)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("deltaY=" + deltaY2 + " pitch=" + pitch2 + " rt=" + sinceRiptideTicks));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
