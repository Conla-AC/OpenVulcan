package me.frep.vulcan.spigot.check.impl.combat.aim;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.event.Event;

@CheckInfo(name = "Aim", type = 'S', complexType = "Divisor Y", experimental = false, description = "Subtle aim assist modifications.")
public class AimS extends AbstractCheck {
   public AimS(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 120988089379106L;
      long xorValue2 = xorInput ^ 114738834047160L;
      long xorValue3 = xorInput ^ 40146742852912L;

      if (((!(this.isRotationEvent(packetEvent, (Long)xorValue)) || !(this.hitTicks() < 3)) || !(this.data.getRotationProcessor().hasValidSensitivity((Long)xorValue2)))) { return; }

      double mcpSensitivity = this.data.getRotationProcessor().getMcpSensitivity();
      if (mcpSensitivity < 0.01) {
         return;
      }

      float var21 = (float)mcpSensitivity * 0.6F + 0.2F;
      float var22 = var21 * var21 * var21 * 1.2F;
      if (var22 < 1.0E-4) {
         return;
      }

      float deltaYaw = this.data.getRotationProcessor().getDeltaYaw();

      float deltaPitch = this.data.getRotationProcessor().getDeltaPitch();
      double var25 = deltaYaw / var22;
      double var27 = deltaPitch / var22;
      double var29 = Math.abs(Math.round(var25) - var25);
      double var31 = Math.abs(Math.round(var27) - var27);
      if ((!(var31 > 0.03) || !(var29 < 1.0E-4))) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("divisorX=" + var29 + " divisorY=" + var31));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
