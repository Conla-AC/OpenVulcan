package me.frep.vulcan.spigot.check.impl.player.badpackets;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Bad Packets", type = 'R', complexType = "Post HeldItemSlot", experimental = false, description = "Post HeldItemSlot packets.")
public class BadPacketsR extends AbstractCheck {
   private long lastFlying = 0L;
   private boolean sent = false;
   private static final String b = "delay=";

   public BadPacketsR(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;

      long xorValue2 = xorInput ^ 40146742852912L;
      long xorValue3 = xorInput ^ 5100603201526L;

      if (this.isMovementEvent(packetEvent, (Long)xorValue3)) {
         long var20 = System.currentTimeMillis() - this.lastFlying;

         boolean var22 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.CREATIVE, ExemptType.SPECTATOR});
         if (this.sent && !var22) {
            if ((!(var20 > 40L) || !(var20 < 100L))) {
               this.decayBuffer();
            } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue2, ("delay=" + var20));
               } }

            this.sent = false;
         }

         this.lastFlying = System.currentTimeMillis();
      } else {
         if (this.isHeldItemChangeEvent(packetEvent)
            && ((System.currentTimeMillis() - this.lastFlying) < 5L)) {
            this.sent = true;
         }
      }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
