package me.frep.vulcan.spigot.check.impl.combat.aim;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.event.Event;

@CheckInfo(name = "Aim", type = 'C', complexType = "Repeated", description = "Repeated yaw values.")
public class AimC extends AbstractCheck {
   private static final String b = "deltaYaw=";

   public AimC(PlayerData playerData) {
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

      float deltaYaw = this.data.getRotationProcessor().getDeltaYaw();

      float lastDeltaYaw = this.data.getRotationProcessor().getLastDeltaYaw();

      if (((!(deltaYaw > 1.25F) || !(lastDeltaYaw > 1.25F)) || deltaYaw != lastDeltaYaw)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue2, ("deltaYaw=" + deltaYaw));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
