package me.frep.vulcan.spigot.check.impl.combat.aim;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.event.Event;

@CheckInfo(name = "Aim", type = 'U', complexType = "GCD Flaw", description = "GCD bypass.")
public class AimU extends AbstractCheck {
   public AimU(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 120988089379106L;
      long xorValue2 = xorInput ^ 114738834047160L;
      long xorValue3 = xorInput ^ 40146742852912L;

      if (((!(this.isRotationEvent(packetEvent, (Long)xorValue)) || !(this.hitTicks() < 3)) || !(this.data.getRotationProcessor().hasValidSensitivity((Long)xorValue2)))) { return; }

      float var21 = (float)this.data.getRotationProcessor().getMcpSensitivity() * 0.6F + 0.2F;
      float var22 = var21 * var21 * var21 * 1.2F;

      float yaw = this.data.getRotationProcessor().getYaw();

      float pitch = this.data.getRotationProcessor().getPitch();
      float var25 = yaw - yaw % var22;
      float var26 = pitch - pitch % var22;
      float var27 = Math.abs(yaw - var25);
      float var28 = Math.abs(pitch - var26);
      if (var27 == 0.01F || var28 == 0.01F) {
         this.fail((Long)xorValue3, ("[I] yawDiff=" + var27 + " pitchDiff=" + var28));
      }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
