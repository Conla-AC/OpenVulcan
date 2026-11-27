package me.frep.vulcan.spigot.check.impl.movement.noslow;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.PlayerUtil;
import me.frep.vulcan.spigot.data.processor.ActionProcessor;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "No Slow", type = 'B', complexType = "Soul Sand", description = "Moving too quickly on Soul Sand.")
public class NoSlowB extends AbstractCheck {
   public NoSlowB(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 38413083474165L;
      long xorValue3 = xorInput ^ 49301144583010L;
      long xorValue4 = xorInput ^ 75826602220648L;
      long xorValue5 = xorInput ^ 40146742852912L;

      if (!(this.isPositionEvent((Long)xorValue4, packetEvent))) { return; }

      double deltaXZ = this.data.getPositionProcessor().getDeltaXZ();

      final java.lang.Float var10004Arg2 = 0.2F;
      java.lang.Long var10004Arg1 = xorValue2;

      float baseSpeed = PlayerUtil.getBaseSpeed(this.data, var10004Arg1, var10004Arg2);

      ActionProcessor actionProcessor = this.data.getActionProcessor();

      double var24 = baseSpeed + actionProcessor.getSpeedAmplifier() * 0.0625F;

      if (!this.data.getActionProcessor().isHasSpeed()
         && this.data.getActionProcessor().method_74546ed9c1f6()
         && this.data.getActionProcessor().method_d9c87e547811() > 0) {
         ActionProcessor actionProcessor2 = this.data.getActionProcessor();

         var24 += actionProcessor2.method_d9c87e547811() * 0.0625F;
      }

      boolean onSoulSand = this.data.getPositionProcessor().isOnSoulSand((Long)xorValue3);

      boolean mathematicallyOnGround = this.data.getPositionProcessor().isMathematicallyOnGround();

      boolean var28 = this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.FLIGHT,
            ExemptType.CREATIVE,
            ExemptType.VELOCITY,
            ExemptType.TELEPORT,
            ExemptType.ENDER_PEARL,
            ExemptType.CHORUS_FRUIT,
            ExemptType.SOUL_SPEED,
            ExemptType.ELYTRA,
            ExemptType.RIPTIDE,
            ExemptType.HIGH_SPEED,
            ExemptType.DEPTH_STRIDER
      });
      boolean var29 = onSoulSand && deltaXZ > var24 && mathematicallyOnGround;

      boolean var74 = (this.data.getPositionProcessor().getWalkSpeed() > 0.11F) || ((this.data.getActionProcessor().getGenericMovementSpeed() > 0.11F));

      boolean var30 = var74;
      if (((!(var29) || var28) || var30)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue5, ("deltaXZ=" + deltaXZ + " max=" + var24));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
