package me.frep.vulcan.spigot.check.impl.player.badpackets;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Bad Packets", type = 'X', complexType = "Post ArmAnimation", experimental = false, description = "Post ArmAnimation packets.")
public class BadPacketsX extends AbstractCheck {
   private long lastFlying = 0L;
   private boolean sent = false;

   public BadPacketsX(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 132317080445479L;
      long xorValue3 = xorInput ^ 5100603201526L;
      long xorValue4 = xorInput ^ 71336752885461L;

      if (this.isMovementEvent(packetEvent, (Long)xorValue3)) {
         long var20 = System.currentTimeMillis() - this.lastFlying;

         if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.CLIENT_VERSION, ExemptType.SERVER_VERSION})) {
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
         if (this.isAnimationEvent(packetEvent, (Long)xorValue4)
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
