package me.frep.vulcan.spigot.check.impl.player.badpackets;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.protocol.player.DiggingAction;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.event.Event;

@CheckInfo(name = "Bad Packets", type = '6', complexType = "Nuker", description = "Invalid Block Dig packets.")
public class BadPackets6 extends AbstractCheck {
   private int digs = 0;
   private static final String b = "digs=";

   public BadPackets6(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 40146742852912L;
      long xorValue2 = xorInput ^ 71336752885461L;
      long xorValue3 = xorInput ^ 12300339057493L;

      if (this.isDiggingEvent((Long)xorValue3, packetEvent)) {
         if (this.data.getBlockDigWrapper().getAction() == DiggingAction.START_DIGGING) {
            if (this.digs <= 3) {
               this.decayBuffer();
            } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue, ("digs=" + this.digs));
               } }
         }
      } else {
         if (this.isAnimationEvent(packetEvent, (Long)xorValue2)) {
            this.digs = 0;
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
