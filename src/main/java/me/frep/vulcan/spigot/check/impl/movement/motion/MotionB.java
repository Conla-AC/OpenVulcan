package me.frep.vulcan.spigot.check.impl.movement.motion;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Motion", type = 'B', complexType = "Inverse", description = "Repeated vertical motions.")
public class MotionB extends AbstractCheck {
   private static final String b = "deltaY=";

   public MotionB(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;

      if (((!(this.isPositionEvent((Long)xorValue2, packetEvent)) || this.isTeleporting()) || this.fuckedPosition())) { return; }

      double deltaY2 = this.data.getPositionProcessor().getDeltaY();

      double lastDeltaY = this.data.getPositionProcessor().getLastDeltaY();

      boolean var22 = this.data.getActionProcessor().getSinceChorusFruitTeleportTicks() < 50;

      boolean var52 = (this.data.getPositionProcessor().isNearLectern() || this.data.getPositionProcessor().isNearRepeater());

      boolean var23 = var52;

      boolean var24 = this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.WEB,
            ExemptType.LILY_PAD,
            ExemptType.JOINED,
            ExemptType.ELYTRA,
            ExemptType.SIGN,
            ExemptType.ANVIL,
            ExemptType.SHULKER,
            ExemptType.SHULKER_BOX,
            ExemptType.PLACED_WEB,
            ExemptType.TELEPORT,
            ExemptType.RIPTIDE,
            ExemptType.CREATIVE,
            ExemptType.SPECTATOR,
            ExemptType.BOAT,
            ExemptType.WORLD_CHANGE,
            ExemptType.GLIDING,
            ExemptType.ENDER_PEARL,
            ExemptType.LIQUID,
            ExemptType.CHORUS_FRUIT,
            ExemptType.TRAPDOOR,
            ExemptType.CHUNK,
            ExemptType.PISTON,
            ExemptType.ILLEGAL_BLOCK,
            ExemptType.VELOCITY,
            ExemptType.LENIENT_SCAFFOLDING,
            ExemptType.CHORUS_FRUIT,
            ExemptType.FARMLAND,
            ExemptType.COLLIDING_VERTICALLY,
            ExemptType.TRAPDOOR,
            ExemptType.STAIRS,
            ExemptType.SLAB,
            ExemptType.SLOW_FALLING,
            ExemptType.BED
      });
      boolean var25 = deltaY2 > 0.0 && deltaY2 == -lastDeltaY;
      if ((((!(var25) || var24) || var22) || var23)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("deltaY=" + deltaY2));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
