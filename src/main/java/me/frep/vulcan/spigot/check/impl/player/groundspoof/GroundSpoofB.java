package me.frep.vulcan.spigot.check.impl.player.groundspoof;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Ground Spoof", type = 'B', complexType = "Spoof", description = "Spoofed OnGround value.")
public class GroundSpoofB extends AbstractCheck {
   public GroundSpoofB(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;

      if (!(this.isPositionEvent((Long)xorValue2, packetEvent))) { return; }

      boolean mathematicallyOnGround = this.data.getPositionProcessor().isMathematicallyOnGround();

      boolean clientOnGround = this.data.getPositionProcessor().isClientOnGround();

      boolean touchingAir = this.data.getPositionProcessor().isTouchingAir();

      boolean var21 = this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.FLIGHT,
            ExemptType.CREATIVE,
            ExemptType.BOAT,
            ExemptType.TELEPORT,
            ExemptType.SHULKER,
            ExemptType.SHULKER_BOX,
            ExemptType.CHUNK,
            ExemptType.CARPET,
            ExemptType.VEHICLE,
            ExemptType.SCAFFOLDING,
            ExemptType.DEAD,
            ExemptType.HAPPY_GHAST,
            ExemptType.GLIDING
      });

      double var22 = this.data.getPositionProcessor().getY();
      boolean var24 = var22 % 1.0 == 0.6 || var22 % 0.1 == 0.5625;
      if (((((!(clientOnGround) || mathematicallyOnGround) || var21) || !(touchingAir)) || var24)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("client=" + clientOnGround + " server=" + mathematicallyOnGround));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
