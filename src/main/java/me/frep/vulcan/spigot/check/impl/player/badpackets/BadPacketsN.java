package me.frep.vulcan.spigot.check.impl.player.badpackets;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.event.Event;

@CheckInfo(name = "Bad Packets", type = 'N', complexType = "Post BlockDig", description = "Post BlockDig packets.")
public class BadPacketsN extends AbstractCheck {
   private long lastFlying = 0L;
   private boolean sent = false;
   private static final String b = "delay=";

   public BadPacketsN(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 40146742852912L;
      long xorValue2 = xorInput ^ 5100603201526L;
      long xorValue3 = xorInput ^ 12300339057493L;

      if (this.isMovementEvent(packetEvent, (Long)xorValue2)) {
         long var18 = System.currentTimeMillis() - this.lastFlying;
         if (this.sent) {
            if ((!(var18 > 40L) || !(var18 < 100L))) {
               this.decayBuffer();
            } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue, ("delay=" + var18));
               } }

            this.sent = false;
         }

         this.lastFlying = System.currentTimeMillis();
      } else {
         if (this.isDiggingEvent((Long)xorValue3, packetEvent)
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
