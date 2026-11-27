package me.frep.vulcan.spigot.check.impl.player.groundspoof;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Ground Spoof", type = 'A', complexType = "Spoof", description = "Spoofed onGround value.")
public class GroundSpoofA extends AbstractCheck {
   public GroundSpoofA(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 40146742852912L;
      long xorValue3 = xorInput ^ 5100603201526L;

      if (((!(this.isMovementEvent(packetEvent, (Long)xorValue3)) || this.isTeleporting()) || this.fuckedPosition())) { return; }

      boolean clientOnGround = this.data.getPositionProcessor().isClientOnGround();

      boolean touchingAir = this.data.getPositionProcessor().isTouchingAir();

      double deltaY = this.data.getPositionProcessor().getDeltaY();
      if (Math.abs(deltaY) - 0.3116 <= 0.005) {
         return;
      }

      boolean var22 = this.data.getActionProcessor().getSinceTeleportTicks() < 20;

      int clientGroundTicks = this.data.getPositionProcessor().getClientGroundTicks();

      boolean var24 = this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.JOINED,
            ExemptType.STAIRS,
            ExemptType.CHUNK,
            ExemptType.SHULKER,
            ExemptType.STAIRS,
            ExemptType.RIPTIDE,
            ExemptType.LIQUID,
            ExemptType.TELEPORT,
            ExemptType.VOID,
            ExemptType.WORLD_CHANGE,
            ExemptType.SCAFFOLDING,
            ExemptType.RIPTIDE,
            ExemptType.SWIMMING,
            ExemptType.BOAT,
            ExemptType.GLIDING,
            ExemptType.WATERLOGGED,
            ExemptType.HONEY,
            ExemptType.SLOW_FALLING,
            ExemptType.BLOCK_PLACE,
            ExemptType.SNOW,
            ExemptType.WEB,
            ExemptType.FLIGHT,
            ExemptType.SLIME,
            ExemptType.PLACED_SLIME,
            ExemptType.HAPPY_GHAST,
            ExemptType.SHULKER_BOX,
            ExemptType.NEAR_GROUND,
            ExemptType.CANCELLED_PLACE,
            ExemptType.LEVITATION
      });
      boolean var25 = touchingAir && clientOnGround && deltaY < -0.2F;
      if (((!(var25) || var24) || var22)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue2, ("deltaY=" + deltaY + " ticks=" + clientGroundTicks));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
