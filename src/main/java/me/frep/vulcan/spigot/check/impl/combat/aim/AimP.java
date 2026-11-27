package me.frep.vulcan.spigot.check.impl.combat.aim;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.event.Event;

@CheckInfo(name = "Aim", type = 'P', complexType = "Yaw Acceleration", experimental = false, description = "Large yaw acceleration.")
public class AimP extends AbstractCheck {
   public AimP(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 120988089379106L;
      long xorValue2 = xorInput ^ 40146742852912L;
      long xorValue3 = xorInput ^ 18125915273048L;

      if (!(this.isRotationEvent(packetEvent, (Long)xorValue))) { return; }

      final java.lang.Integer var10004Arg1 = 3;
      java.lang.Long var10004Arg0 = xorValue3;

      if (!(this.attacking(var10004Arg0, var10004Arg1))) { return; }

      float pitch = this.data.getRotationProcessor().getPitch();

      float yawAccel = this.data.getRotationProcessor().getYawAccel();

      float pitchAccel = this.data.getRotationProcessor().getPitchAccel();

      double complexDistance = this.data.getCombatProcessor().getComplexDistance();

      if ((((!(yawAccel > 20.0F) || !(pitchAccel < 0.05)) || !(Math.abs(pitch) < 60.0F)) || !(complexDistance > 1.0))) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue2, ("yawAccel=" + yawAccel + " pitchAccel=" + pitchAccel));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
