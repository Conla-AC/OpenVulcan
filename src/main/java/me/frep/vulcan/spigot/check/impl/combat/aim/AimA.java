package me.frep.vulcan.spigot.check.impl.combat.aim;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.util.MathUtil;
import org.bukkit.event.Event;

@CheckInfo(name = "Aim", type = 'A', complexType = "Slope", description = "Invalid pitch change.")
public class AimA extends AbstractCheck {
   public AimA(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 120988089379106L;
      long xorValue2 = xorInput ^ 40146742852912L;
      long xorValue3 = xorInput ^ 56691086143305L;

      if ((!(this.isRotationEvent(packetEvent, (Long)xorValue)) || !(this.hitTicks() < 3))) { return; }

      float deltaYaw = this.data.getRotationProcessor().getDeltaYaw();

      float deltaPitch = this.data.getRotationProcessor().getDeltaPitch();
      final java.lang.Float deltaPitch2 = deltaPitch;
      final java.lang.Long var27Arg1 = xorValue3;

      if ((!(MathUtil.isExponentiallySmall((Number)((java.lang.Object) deltaPitch2), var27Arg1)) || !(deltaYaw > 0.5F))) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue2, ("deltaYaw=" + deltaYaw + " deltaPitch=" + deltaPitch));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
