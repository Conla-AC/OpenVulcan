package me.frep.vulcan.spigot.check.impl.player.badpackets;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Bad Packets", type = 'P', complexType = "Post Entity Action", description = "Post EntityAction packets.")
public class BadPacketsP extends AbstractCheck {
   private long lastFlying = 0L;
   private boolean sent = false;

   public BadPacketsP(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 132317080445479L;
      long xorValue3 = xorInput ^ 63832412935191L;
      long xorValue4 = xorInput ^ 5100603201526L;

      if (this.isMovementEvent(packetEvent, (Long)xorValue4)) {
         long var20 = System.currentTimeMillis() - this.lastFlying;

         if (ServerUtil.isHigherThan1_9()
            || this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.CREATIVE, ExemptType.SPECTATOR})) {
            return;
         }

         if (this.sent) {
            if ((!(var20 > 40L) || !(var20 < 100L))) {
               this.decayBuffer();
            } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.failWithoutDetails((Long)xorValue2);
               } }

            this.sent = false;
         }

         this.lastFlying = System.currentTimeMillis();
      } else {
         if (this.isEntityActionEvent((Long)xorValue3, packetEvent)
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
