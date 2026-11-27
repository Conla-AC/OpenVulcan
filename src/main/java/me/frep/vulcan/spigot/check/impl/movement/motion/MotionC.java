package me.frep.vulcan.spigot.check.impl.movement.motion;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Motion", type = 'C', complexType = "Jump", description = "Invalid jump motion.")
public class MotionC extends AbstractCheck {
   private static final String b = "deltaY=";

   public MotionC(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;

      if ((!(this.isPositionEvent((Long)xorValue2, packetEvent)) || this.isTeleporting())) { return; }

      double var18 = Math.abs(this.data.getPositionProcessor().getDeltaY());
      double var20 = Math.abs(var18 - 0.42F);

      boolean var22 = this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.JUMP_BOOST,
            ExemptType.VELOCITY,
            ExemptType.FLIGHT,
            ExemptType.ILLEGAL_BLOCK,
            ExemptType.CREATIVE,
            ExemptType.SLIME,
            ExemptType.GLIDING,
            ExemptType.WEB,
            ExemptType.VEHICLE,
            ExemptType.TELEPORT,
            ExemptType.SCAFFOLDING,
            ExemptType.LIQUID,
            ExemptType.SLAB,
            ExemptType.STAIRS,
            ExemptType.ELYTRA
      });
      boolean var23 = var20 < 1.0E-5 && var20 > 0.0 && var18 > 0.1;
      if ((!(var23) || var22)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("deltaY=" + var18));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
