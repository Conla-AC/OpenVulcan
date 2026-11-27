package me.frep.vulcan.spigot.check.impl.movement.elytra;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Elytra", type = 'B', complexType = "Acceleration", description = "Invalid Y-Axis change.")
public class ElytraB extends AbstractCheck {
   public ElytraB(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;
      ElytraN.getElytraNControlState();

      if (!(this.isPositionEvent((Long)xorValue2, packetEvent))
         || ServerUtil.isLowerThan1_9() || !this.data.getActionProcessor().isBukkitGliding()) { return; }

      int glidingTicks = this.data.getPositionProcessor().getGlidingTicks();

      double deltaXZ = this.data.getPositionProcessor().getDeltaXZ();

      double lastDeltaXZ = this.data.getPositionProcessor().getLastDeltaXZ();
      double var23 = Math.abs(deltaXZ - lastDeltaXZ);

      double deltaY = this.data.getPositionProcessor().getDeltaY();

      double lastDeltaY = this.data.getPositionProcessor().getLastDeltaY();
      double var29 = Math.abs(deltaY - lastDeltaY);

      boolean var31 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.FIREWORK, ExemptType.LIQUID});
      boolean var32 = glidingTicks > 5 && glidingTicks < 400 && var23 < 1.0E-10 && var29 < 1.0E-10 && deltaXZ > 1.0;
      if ((!(var32) || var31)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("ticks=" + glidingTicks + " deltaXZ=" + deltaXZ + " deltaY=" + deltaY + " accelXZ=" + var23 + " accelY=" + var29));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
