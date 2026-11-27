package me.frep.vulcan.spigot.check.impl.movement.motion;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Motion", type = 'A', complexType = "Constant", description = "Repeated vertical motions.")
public class MotionA extends AbstractCheck {
   private static final String b = "deltaY=";

   public MotionA(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;

      if (((!(this.isPositionEvent((Long)xorValue2, packetEvent)) || this.isTeleporting()) || this.fuckedPosition())) { return; }

      double deltaY = this.data.getPositionProcessor().getDeltaY();

      double lastDeltaY = this.data.getPositionProcessor().getLastDeltaY();

      if ((Math.abs(deltaY - 0.11760000228882461) <= 0.001)) {
         return;
      }

      boolean var23 = this.data.getPositionProcessor().getSinceNearClimbableTicks() < 20;

      boolean var52 = (this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.HALF_BLOCK,
            ExemptType.CLIMBABLE,
            ExemptType.FLIGHT,
            ExemptType.BED,
            ExemptType.LIQUID,
            ExemptType.TELEPORT,
            ExemptType.VELOCITY,
            ExemptType.ILLEGAL_BLOCK,
            ExemptType.SLEEPING,
            ExemptType.SOUL_SAND,
            ExemptType.HONEY,
            ExemptType.SLIME,
            ExemptType.LEVITATION,
            ExemptType.SPECTATOR,
            ExemptType.SCAFFOLDING,
            ExemptType.FENCE,
            ExemptType.BUBBLE_COLUMN,
            ExemptType.CREATIVE,
            ExemptType.SHULKER,
            ExemptType.SHULKER_BOX,
            ExemptType.ELYTRA,
            ExemptType.GLIDING,
            ExemptType.CANCELLED_PLACE,
            ExemptType.LENIENT_SCAFFOLDING,
            ExemptType.PLACED_CLIMBABLE,
            ExemptType.KELP,
            ExemptType.BOAT,
            ExemptType.CHUNK,
            ExemptType.TRAPDOOR,
            ExemptType.POWDER_SNOW,
            ExemptType.EMPTIED_BUCKET,
            ExemptType.CAKE
      })) || ((this.data.getPositionProcessor().method_14c033c546c7()) || ((this.data.getPositionProcessor().isNearFlowerPot())));

      boolean var24 = var52;
      boolean var25 = deltaY > 0.0 && deltaY == lastDeltaY;
      if (((!(var25) || var24) || var23)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("deltaY=" + deltaY));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
