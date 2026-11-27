package me.frep.vulcan.spigot.check.impl.player.badpackets;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Bad Packets", type = 'M', complexType = "Post BlockPlace", description = "Post BlockPlace packets.")
public class BadPacketsM extends AbstractCheck {
   private long lastFlying = 0L;
   private boolean sent = false;

   public BadPacketsM(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      boolean var41;

      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 111015475079261L;
      long xorValue3 = xorInput ^ 40146742852912L;
      long xorValue4 = xorInput ^ 5100603201526L;

      if (this.isMovementEvent(packetEvent, (Long)xorValue4)) {
         long var20 = System.currentTimeMillis() - this.lastFlying;

         boolean var22 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.CREATIVE, ExemptType.SPECTATOR, ExemptType.WEB, ExemptType.LIQUID, ExemptType.EMPTIED_BUCKET});

         if (this.data.getPlayer() == null) {
            return;
         }

         var41 = !(this.data.getActionProcessor().getSinceStupidBucketEmptyTicks() >= 50) || ((this.data.getPlayer().getItemInHand().getType().toString().contains("BUCKET")) || ((ServerUtil.isHigherThan1_9()) && ((this.data.getPlayer().getInventory().getItemInOffHand().getType().toString().contains("BUCKET")))));

         boolean var23 = var41;
         if (this.sent && !var22 && !var23) {
            if ((!(var20 > 40L) || !(var20 < 100L))) {
               this.decayBuffer();
            } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue3, ("delay=" + var20));
               } }

            this.sent = false;
         }

         this.lastFlying = System.currentTimeMillis();
      } else {
         if (this.isBlockPlacementEvent((Long)xorValue2, packetEvent)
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
