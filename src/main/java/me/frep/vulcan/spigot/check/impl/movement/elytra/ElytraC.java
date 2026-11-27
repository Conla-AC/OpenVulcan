package me.frep.vulcan.spigot.check.impl.movement.elytra;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.PlayerUtil;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Elytra", type = 'C', complexType = "Acceleration", description = "Invalid acceleration.")
public class ElytraC extends AbstractCheck {
   public ElytraC(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;
      long xorValue4 = xorInput ^ 66955974680450L;
      ElytraN.getElytraNControlState();

      if (!(this.isPositionEvent((Long)xorValue2, packetEvent))
         || ServerUtil.isLowerThan1_9() || !this.data.getActionProcessor().isBukkitGliding()) { return; }

      int glidingTicks = this.data.getPositionProcessor().getGlidingTicks();

      int serverAirTicks = this.data.getPositionProcessor().getServerAirTicks();

      double deltaY = this.data.getPositionProcessor().getDeltaY();

      double deltaXZ = this.data.getPositionProcessor().getDeltaXZ();

      double lastDeltaXZ = this.data.getPositionProcessor().getLastDeltaXZ();

      boolean gliding = PlayerUtil.isGliding((Long)xorValue4, this.data);

      boolean var29 = this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.FIREWORK, ExemptType.EXPLOSION, ExemptType.RIPTIDE, ExemptType.CHUNK, ExemptType.DRAGON_DAMAGE, ExemptType.FLIGHT, ExemptType.SLIME
      });
      double var30 = deltaXZ - lastDeltaXZ;
      if ((((((!(glidingTicks > 3) || !(serverAirTicks > 3)) || !(gliding)) || var29) || !(var30 > 0.035)) || !(deltaY > -0.6))) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("accel=" + var30 + " deltaXZ=" + deltaXZ + " deltaY=" + deltaY));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
