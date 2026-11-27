package me.frep.vulcan.spigot.check.impl.movement.elytra;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Elytra", type = 'M', complexType = "Ascending", description = "Invalid ascension pattern.")
public class ElytraM extends AbstractCheck {
   public ElytraM(PlayerData playerData) {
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

      double deltaY = this.data.getPositionProcessor().getDeltaY();
      if (!(Math.abs(deltaY) > 0.01)) { return; }

      double var20 = 0.01 % (deltaY % 0.01);

      boolean var22 = this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.FLIGHT,
            ExemptType.SLIME,
            ExemptType.SLOW_FALLING,
            ExemptType.LEVITATION,
            ExemptType.LIQUID,
            ExemptType.BUBBLE_COLUMN,
            ExemptType.LIQUID,
            ExemptType.RIPTIDE,
            ExemptType.CLIMBABLE
      });
      if ((!(var20 < 1.0E-8) || var22)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("deltaY=" + deltaY + " m=" + var20));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
