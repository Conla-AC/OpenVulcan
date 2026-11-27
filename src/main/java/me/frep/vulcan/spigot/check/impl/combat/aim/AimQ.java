package me.frep.vulcan.spigot.check.impl.combat.aim;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Aim", type = 'Q', complexType = "GCD Modulo", description = "GCD bypass flaw detected.")
public class AimQ extends AbstractCheck {
   public AimQ(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 120988089379106L;
      long xorValue3 = xorInput ^ 114738834047160L;
      long xorValue4 = xorInput ^ 40146742852912L;

      if (((!(this.isRotationEvent(packetEvent, (Long)xorValue2)) || !(this.hitTicks() < 3)) || !(this.data.getRotationProcessor().hasValidSensitivity((Long)xorValue3)))) { return; }

      double mcpSensitivity = this.data.getRotationProcessor().getMcpSensitivity();
      if (mcpSensitivity < 0.01) {
         return;
      }

      float var23 = (float)mcpSensitivity * 0.6F + 0.2F;
      float var24 = var23 * var23 * var23 * 1.2F;

      float yaw = this.data.getRotationProcessor().getYaw();

      float pitch = this.data.getRotationProcessor().getPitch();
      float var27 = yaw - yaw % var24;
      float var28 = pitch - pitch % var24;
      float var29 = Math.abs(yaw - var27);
      float var30 = Math.abs(pitch - var28);

      float deltaYaw = this.data.getRotationProcessor().getDeltaYaw();

      float deltaPitch = this.data.getRotationProcessor().getDeltaPitch();
      float var33 = deltaYaw + deltaPitch;

      double distance = this.data.getCombatProcessor().getDistance();
      boolean var36 = (var29 == 0.0F || var30 == 0.0F) && var33 > 0.75F;

      boolean var37 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.CREATIVE, ExemptType.SPECTATOR});
      if (((!(var36) || !(distance > 1.0)) || var37)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue4, ("yawDifference=" + var29 + " pitchDifference=" + var30 + " combined=" + var33));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
