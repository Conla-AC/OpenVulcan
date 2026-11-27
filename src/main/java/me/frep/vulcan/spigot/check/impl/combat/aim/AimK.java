package me.frep.vulcan.spigot.check.impl.combat.aim;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import me.frep.vulcan.spigot.util.MathUtil;
import org.bukkit.event.Event;

@CheckInfo(name = "Aim", type = 'K', complexType = "Linear", experimental = false, description = "Not constant rotations.")
public class AimK extends AbstractCheck {
   public AimK(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 58828348368762L;
      long xorValue3 = xorInput ^ 120988089379106L;
      long xorValue4 = xorInput ^ 40146742852912L;

      if ((!(this.isRotationEvent(packetEvent, (Long)xorValue3)) || !(this.hitTicks() < 3))) { return; }

      float deltaYaw = this.data.getRotationProcessor().getDeltaYaw();

      float deltaPitch = this.data.getRotationProcessor().getDeltaPitch();

      float lastDeltaYaw = this.data.getRotationProcessor().getLastDeltaYaw();

      float lastDeltaPitch = this.data.getRotationProcessor().getLastDeltaPitch();
      long var79 = (long)(deltaYaw * MathUtil.EXPANDER);
      long var10001 = (long)(lastDeltaYaw * MathUtil.EXPANDER);

      java.lang.Long var10004Slot2 = xorValue2;
      java.lang.Long var10004Slot1 = var10001;
      java.lang.Long var10004Slot0 = var79;

      double var24 = MathUtil.method_a9e757888658(var10004Slot0, var10004Slot1, var10004Slot2);
      long var80 = (long)(deltaPitch * MathUtil.EXPANDER);
      var10001 = (long)(lastDeltaPitch * MathUtil.EXPANDER);

      java.lang.Long var10004Slot2_ = xorValue2;
      java.lang.Long var10004Slot1_ = var10001;
      java.lang.Long var10004Slot0_ = var80;

      double var26 = MathUtil.method_a9e757888658(var10004Slot0_, var10004Slot1_, var10004Slot2_);
      double var28 = var24 / MathUtil.EXPANDER;
      double var30 = var26 / MathUtil.EXPANDER;
      double var32 = deltaYaw / var28;
      double var34 = deltaPitch / var30;
      double var36 = lastDeltaYaw / var28;
      double var38 = lastDeltaPitch / var30;
      if ((((!(deltaYaw > 0.1F) || !(deltaPitch > 0.1F)) || !(deltaYaw < 20.0F)) || !(deltaPitch < 20.0F))) { return; }

      double var40 = var32 % var36;
      double var42 = var34 % var38;
      double var44 = Math.abs(Math.floor(var40) - var40);
      double var46 = Math.abs(Math.floor(var42) - var42);
      boolean var48 = var40 > 60.0 && var44 > 0.1;
      boolean var49 = var42 > 60.0 && var46 > 0.1;

      double sensitivity = this.data.getRotationProcessor().getSensitivity();
      boolean var52 = sensitivity < 100.0 && sensitivity > -1.0;

      boolean var53 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.CINEMATIC});
      if ((((!(var48) || !(var49)) || var53) || var52)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue4, ("deltaYaw=" + deltaYaw + " deltaPitch=" + deltaPitch));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
