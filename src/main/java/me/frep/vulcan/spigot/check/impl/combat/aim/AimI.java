package me.frep.vulcan.spigot.check.impl.combat.aim;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import me.frep.vulcan.spigot.util.MathUtil;
import org.bukkit.event.Event;

@CheckInfo(name = "Aim", type = 'I', complexType = "Constant", experimental = false, description = "Not constant rotations.")
public class AimI extends AbstractCheck {
   public AimI(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 58828348368762L;
      long xorValue3 = xorInput ^ 120988089379106L;
      long xorValue4 = xorInput ^ 40146742852912L;
      long xorValue5 = xorInput ^ 79990170950161L;

      if ((!(this.isRotationEvent(packetEvent, (Long)xorValue3)) || !(this.hitTicks() < 3))) { return; }

      float deltaPitch = this.data.getRotationProcessor().getDeltaPitch();

      float lastDeltaPitch = this.data.getRotationProcessor().getLastDeltaPitch();

      float deltaYaw = this.data.getRotationProcessor().getDeltaYaw();
      long var25 = (long)(MathUtil.EXPANDER * deltaPitch);
      long var27 = (long)(MathUtil.EXPANDER * lastDeltaPitch);

      boolean var29 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.CINEMATIC});

      final java.lang.Long var10004Arg2 = xorValue2;
      java.lang.Long var10004Arg1 = var27;
      java.lang.Long var10004Arg0 = var25;

      long var30 = MathUtil.method_a9e757888658(var10004Arg0, var10004Arg1, var10004Arg2);

      boolean hasTooLowSensitivity2 = this.data.getRotationProcessor().hasTooLowSensitivity((Long)xorValue5);
      boolean var33 = deltaYaw > 0.25F && deltaPitch > 0.25F && deltaPitch < 20.0F && deltaYaw < 20.0F;
      boolean var34 = !var29 && var30 < 131072L;
      if (((!(var34) || !(var33)) || hasTooLowSensitivity2)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue4, ("rotation=" + var30 / 1000L + " deltaPitch=" + deltaPitch + " deltaYaw=" + deltaYaw));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
