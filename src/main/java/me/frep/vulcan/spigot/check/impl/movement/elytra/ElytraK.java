package me.frep.vulcan.spigot.check.impl.movement.elytra;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Elytra", type = 'K', complexType = "Acceleration", description = "Accelerating while ascending.")
public class ElytraK extends AbstractCheck {
   public ElytraK(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;
      ElytraN.getElytraNControlState();

      if (!(this.isPositionEvent((Long)xorValue2, packetEvent)) || this.isTeleporting()
         || ServerUtil.isLowerThan1_9() || !this.data.getActionProcessor().isBukkitGliding()) { return; }

      double deltaY = this.data.getPositionProcessor().getDeltaY();

      double deltaXZ = this.data.getPositionProcessor().getDeltaXZ();

      double lastDeltaXZ = this.data.getPositionProcessor().getLastDeltaXZ();
      double var24 = deltaXZ - lastDeltaXZ;

      int glidingTicks = this.data.getPositionProcessor().getGlidingTicks();
      boolean var27 = deltaY > 0.0;
      boolean var28 = var24 > 0.005;

      boolean var29 = this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.FIREWORK,
            ExemptType.EXPLOSION,
            ExemptType.RIPTIDE,
            ExemptType.DRAGON_DAMAGE,
            ExemptType.FLIGHT,
            ExemptType.VELOCITY,
            ExemptType.SLIME,
            ExemptType.DOLPHINS_GRACE,
            ExemptType.LIQUID
      });
      if (((((!(deltaXZ > 0.3) || !(var27)) || !(var28)) || var29) || !(glidingTicks > 5))) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("deltaXZ=" + deltaXZ + " accel=" + var28 + " ticks=" + glidingTicks));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
