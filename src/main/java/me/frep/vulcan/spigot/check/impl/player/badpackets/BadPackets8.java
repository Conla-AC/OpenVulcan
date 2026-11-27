package me.frep.vulcan.spigot.check.impl.player.badpackets;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerDigging;
import me.frep.vulcan.spigot.data.processor.ConnectionProcessor;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.event.Event;

@CheckInfo(name = "Bad Packets", type = '8', complexType = "Nuker", description = "Invalid Block Dig packets.")
public class BadPackets8 extends AbstractCheck {
   private int digs;
   private int Vulcan_Z;
   private boolean reset;
   private long Vulcan_X;
   private static AbstractCheck[] Vulcan_U = null;
   private static final long b = 112198470655361L;

   public BadPackets8(PlayerData playerData) {
      super(playerData);

      this.digs = 0;
      this.Vulcan_Z = -1;
      this.reset = false;
      this.Vulcan_X = -1L;
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 101929547339296L;
      long xorValue2 = xorInput ^ 40146742852912L;
      long xorValue3 = xorInput ^ 132225481332350L;
      long xorValue4 = xorInput ^ 12300339057493L;

      if (this.data.method_3b0264c2e8d0((Long)xorValue3)) {
         if (this.isDiggingEvent((Long)xorValue4, packetEvent)) {
            WrapperPlayClientPlayerDigging blockDigWrapper = this.data.getBlockDigWrapper();

            // Preserve original synthetic switch-table initialization order.
            final int[] enumSwitchInitialization44_0 = BadPackets8$1.Vulcan_p;
            switch (blockDigWrapper.getAction()) {
               case DROP_ITEM:
               case DROP_ITEM_STACK:
               case RELEASE_USE_ITEM:
               case SWAP_ITEM_WITH_OFFHAND:
               case CANCELLED_DIGGING:
               return;
               default:
               if (++this.digs <= 3) {
                  this.decayBuffer();
               } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
                     this.fail((Long)xorValue2, ("digs=" + this.digs));
                  } }
            }
         } else {
            if (this.isClientTickEndEvent(packetEvent, (Long)xorValue)) {
               this.digs = 0;
            }
         }
      } else {
         if (this.isDiggingEvent((Long)xorValue4, packetEvent)) {
            WrapperPlayClientPlayerDigging blockDigWrapper2 = this.data.getBlockDigWrapper();

            // Preserve original synthetic switch-table initialization order.
            final int[] enumSwitchInitialization44_1 = BadPackets8$1.Vulcan_p;
            switch (blockDigWrapper2.getAction()) {
               case DROP_ITEM:
               case DROP_ITEM_STACK:
               case RELEASE_USE_ITEM:
               case SWAP_ITEM_WITH_OFFHAND:
               case CANCELLED_DIGGING:
               return;
               default:
               long currentTimeMillis2 = System.currentTimeMillis();
               long var23 = currentTimeMillis2 - this.Vulcan_X;

               Object[] objectArray = new Object[0];
               ConnectionProcessor connectionProcessor = this.data.getConnectionProcessor();
               Object[] objectArray2 = new Object[0];
               boolean var25 = currentTimeMillis2 - connectionProcessor.getLastFast() < 1000L;
               if ((!(var23 < 10L) || var25)) {
                  this.decayBuffer();
               } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
                     this.fail((Long)xorValue2, ("delay=" + var23));
                  } }

               this.Vulcan_X = System.currentTimeMillis();
            }
         }
      }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   public static void setBadPackets8ControlState(AbstractCheck[] abstractCheckArray) {
      Vulcan_U = abstractCheckArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_3130643bd753(AbstractCheck[] abstractCheckArray) {
      setBadPackets8ControlState(abstractCheckArray);
   }

   public static AbstractCheck[] getBadPackets8ControlState() {
      return Vulcan_U;
   }

   // Legacy entry retained for reflective and external callers.
   public static AbstractCheck[] method_2e2d8233d11f() {
      return getBadPackets8ControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
