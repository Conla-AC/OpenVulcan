package me.frep.vulcan.spigot.check.impl.combat.velocity;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.data.processor.VelocityProcessor;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import me.frep.vulcan.spigot.util.MathUtil;
import org.bukkit.event.Event;

@CheckInfo(name = "Velocity", type = 'B', complexType = "Horizontal", description = "Horizontal velocity modifications.")
public class VelocityB extends AbstractCheck {
   public VelocityB(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 40146742852912L;
      long xorValue3 = xorInput ^ 5100603201526L;

      if (!(this.isMovementEvent(packetEvent, (Long)xorValue3)) || this.data.getPositionProcessor().isNearBorder()) { return; }

      boolean collidingHorizontally = this.data.getPositionProcessor().isCollidingHorizontally();

      boolean collidingVertically = this.data.getPositionProcessor().isCollidingVertically();
      if (((collidingHorizontally || collidingVertically) || !(this.data.getVelocityProcessor().hasQueuedVelocity()))) { return; }

      double deltaXZ = this.data.getPositionProcessor().getDeltaXZ();

      double deltaY = this.data.getPositionProcessor().getDeltaY();

      double velocityX = this.data.getVelocityProcessor().getVelocityX();

      VelocityProcessor velocityProcessor = this.data.getVelocityProcessor();

      final java.lang.Double velocityZ = velocityProcessor.getVelocityZ();
      java.lang.Double velocityX2 = velocityX;

      double var24 = MathUtil.hypot(velocityX2, velocityZ);
      if (var24 < 0.01 || deltaY == 0.42F) {
         return;
      }

      double var26 = deltaXZ / var24;

      if (!this.data.getVelocityProcessor().getQueuedVelocities().isEmpty()) {
         return;
      }

      boolean var28 = this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.COLLIDING_VERTICALLY,
            ExemptType.LIQUID,
            ExemptType.FROZEN,
            ExemptType.CHUNK,
            ExemptType.FALL_DAMAGE,
            ExemptType.ENDER_PEARL,
            ExemptType.WEB,
            ExemptType.VOID,
            ExemptType.SLOW_FALLING,
            ExemptType.PLACED_WEB,
            ExemptType.ENDER_PEARL,
            ExemptType.TRAPDOOR,
            ExemptType.SOUL_SAND,
            ExemptType.SLIME,
            ExemptType.COMBO_MODE,
            ExemptType.FLIGHT,
            ExemptType.NETHERITE_ARMOR,
            ExemptType.VEHICLE,
            ExemptType.WALL,
            ExemptType.MYTHIC_MOB,
            ExemptType.ELYTRA,
            ExemptType.SWEET_BERRIES,
            ExemptType.FENCE
      });
      if ((!(var26 < 0.21) || var28)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue2, ("percent=" + var26 * 100.0 + "% deltaXZ=" + deltaXZ + " velocityXZ=" + var24));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
