package me.frep.vulcan.spigot.check.impl.movement.elytra;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Elytra", type = 'G', complexType = "Acceleration", description = "Invalid acceleration.")
public class ElytraG extends AbstractCheck {
   public ElytraG(PlayerData playerData) {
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

      double deltaY = this.data.getPositionProcessor().getDeltaY();

      double deltaXZ = this.data.getPositionProcessor().getDeltaXZ();

      double lastDeltaXZ = this.data.getPositionProcessor().getLastDeltaXZ();
      double var24 = deltaXZ - lastDeltaXZ;
      boolean var26 = var24 > 0.031 && deltaY > -0.5 && deltaXZ > 0.65;

      boolean var27 = this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.FIREWORK,
            ExemptType.EXPLOSION,
            ExemptType.RIPTIDE,
            ExemptType.CHUNK,
            ExemptType.DRAGON_DAMAGE,
            ExemptType.FLIGHT,
            ExemptType.VELOCITY,
            ExemptType.SLIME,
            ExemptType.DOLPHINS_GRACE
      });
      if ((!(var26) || var27)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("accel=" + var24 + " deltaXZ=" + deltaXZ + " deltaY=" + deltaY));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
