package me.frep.vulcan.spigot.check.impl.combat.aim;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.event.Event;

@CheckInfo(name = "Aim", type = 'L', complexType = "Direction", description = "Switching directions too quickly.")
public class AimL extends AbstractCheck {
   private float lastDeltaPitch;
   private int ticksSinceSwitchedDirection;
   private static final String b = "deltaPitch=";

   public AimL(PlayerData playerData) {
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

      float lastPitch = this.data.getRotationProcessor().getLastPitch();
      float lastDeltaPitch2 = pitch - lastPitch;
      if ((!(lastDeltaPitch2 < 0.0F) || !(this.lastDeltaPitch > 0.0F)) && (!(lastDeltaPitch2 > 0.0F) || !(this.lastDeltaPitch < 0.0F))) {
         this.ticksSinceSwitchedDirection++;
      } else {
         this.ticksSinceSwitchedDirection = 0;
      }

      if ((this.ticksSinceSwitchedDirection != 0 || !(Math.abs(lastDeltaPitch2) > 5.0F))) {
         this.resetBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue2, ("deltaPitch=" + lastDeltaPitch2));
         } }

      this.lastDeltaPitch = lastDeltaPitch2;
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
