package me.frep.vulcan.spigot.check.impl.player.invalid;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.data.processor.VelocityProcessor;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Invalid", type = 'C', complexType = "Y", description = "Too large Y-Axis movement.")
public class InvalidC extends AbstractCheck {
   private static final String b = "deltaY=";

   public InvalidC(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;

      if (((!(this.isPositionEvent((Long)xorValue2, packetEvent)) || this.isTeleporting()) || this.fuckedPosition())) { return; }

      double deltaY = this.data.getPositionProcessor().getDeltaY();

      if (this.data.getActionProcessor().getLevitationAmplifier() > 100) {
         return;
      }

      boolean var20 = this.data.getActionProcessor().getSinceBukkitTeleportTicks() < 80;

      boolean var21 = this.data.getActionProcessor().getSinceDeathTicks() < 40;
      boolean var22 = System.currentTimeMillis() - this.data.getJoinTime() < 10000L;

      boolean var23 = this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.TELEPORT,
            ExemptType.RIPTIDE,
            ExemptType.GLIDING,
            ExemptType.FISHING_ROD,
            ExemptType.VELOCITY,
            ExemptType.JOINED,
            ExemptType.FLIGHT,
            ExemptType.CREATIVE,
            ExemptType.VEHICLE,
            ExemptType.WORLD_CHANGE,
            ExemptType.DOLPHINS_GRACE,
            ExemptType.SOUL_SPEED,
            ExemptType.DEATH,
            ExemptType.RIPTIDE,
            ExemptType.SLEEPING,
            ExemptType.ENDER_PEARL,
            ExemptType.HIGH_JUMP_BOOST,
            ExemptType.HIGH_LEVITATION
      });
      double var24 = 3.921F;

      boolean hasQueuedExplosion2 = this.data.getVelocityProcessor().hasQueuedExplosion();

      int sinceExplosionTicks = this.data.getVelocityProcessor().getSinceExplosionTicks();
      if (hasQueuedExplosion2) {
         VelocityProcessor velocityProcessor = this.data.getVelocityProcessor();

         var24 += 0.1 + velocityProcessor.getTotalExplosionY();
      } else if (sinceExplosionTicks < 40) {
         VelocityProcessor velocityProcessor2 = this.data.getVelocityProcessor();

         var24 += velocityProcessor2.getRetainedPositiveExplosionY() * Math.pow(0.98F, sinceExplosionTicks);
      }

      boolean var28 = Math.abs(deltaY) > var24;
      if (var28 && !var23 && !var20 && !var21 && !var22) {
         if (!(this.increaseBuffer() > this.MAX_BUFFER)
            && (!(deltaY > 4.0) || !this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.SERVER_POSITION}))) {
            return;
         }

         this.fail((Long)xorValue3, ("deltaY=" + deltaY));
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
