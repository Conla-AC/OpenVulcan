package me.frep.vulcan.spigot.check.impl.combat.aim;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import me.frep.vulcan.spigot.util.MathUtil;
import org.bukkit.event.Event;

@CheckInfo(name = "Aim", type = 'E', complexType = "Ratio", experimental = false, description = "Invalid yaw change.")
public class AimE extends AbstractCheck {
   public AimE(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 120988089379106L;
      long xorValue3 = xorInput ^ 40146742852912L;
      long xorValue4 = xorInput ^ 56691086143305L;

      if ((!(this.isRotationEvent(packetEvent, (Long)xorValue2)) || !(this.hitTicks() < 3))) { return; }

      float deltaYaw = this.data.getRotationProcessor().getDeltaYaw();

      float deltaPitch = this.data.getRotationProcessor().getDeltaPitch();
      final java.lang.Float deltaYaw2 = deltaYaw;
      final java.lang.Long var30Arg1 = xorValue4;
      boolean var22 = MathUtil.isExponentiallySmall((Number)((java.lang.Object) deltaYaw2), var30Arg1) && deltaPitch > 0.125F;

      boolean var23 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.VEHICLE});
      if ((!(var22) || var23)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("deltaYaw=" + deltaYaw + " deltaPitch=" + deltaPitch));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
