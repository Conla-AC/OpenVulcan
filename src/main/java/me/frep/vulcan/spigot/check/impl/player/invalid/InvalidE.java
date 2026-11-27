package me.frep.vulcan.spigot.check.impl.player.invalid;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Invalid", type = 'E', complexType = "X/Z", description = "Too large X/Z-Axis movement.")
public class InvalidE extends AbstractCheck {
   private static final String b = "deltaXZ=";

   public InvalidE(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 75826602220648L;
      long xorValue3 = xorInput ^ 40146742852912L;

      if (((!(this.isPositionEvent((Long)xorValue2, packetEvent)) || this.isTeleporting()) || this.fuckedPosition())) { return; }

      double deltaXZ2 = this.data.getPositionProcessor().getDeltaXZ();

      boolean var20 = this.isAnyExempt((Long)xorValue, new ExemptType[]{
            ExemptType.TELEPORT,
            ExemptType.RIPTIDE,
            ExemptType.GLIDING,
            ExemptType.VELOCITY,
            ExemptType.JOINED,
            ExemptType.FLIGHT,
            ExemptType.CREATIVE,
            ExemptType.VEHICLE,
            ExemptType.WORLD_CHANGE,
            ExemptType.DOLPHINS_GRACE,
            ExemptType.SOUL_SPEED,
            ExemptType.CHORUS_FRUIT,
            ExemptType.RIPTIDE,
            ExemptType.SLEEPING,
            ExemptType.LEVITATION,
            ExemptType.ENDER_PEARL,
            ExemptType.ENTITY_CRAM_FIX,
            ExemptType.HIGH_SPEED,
            ExemptType.SHULKER_BOX,
            ExemptType.SHULKER,
            ExemptType.CHUNK
      });
      boolean var36 = ((deltaXZ2 > 3.5 && deltaXZ2 < 100.0) && ((this.data.getActionProcessor().getGenericMovementSpeed() < 0.25)));

      boolean var21 = var36;
      if ((!(var21) || var20)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("deltaXZ=" + deltaXZ2));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
