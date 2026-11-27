package me.frep.vulcan.spigot.check.impl.player.badpackets;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.event.Event;

@CheckInfo(name = "Bad Packets", type = 'G', complexType = "Hotbar", description = "Invalid HeldItemSlot packet.")
public class BadPacketsG extends AbstractCheck {
   private int lastSlot = -1;

   public BadPacketsG(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 40146742852912L;

      if (!(this.isHeldItemChangeEvent(packetEvent))) { return; }

      int slot = this.data.getHeldItemSlotWrapper().getSlot();
      if (slot == this.lastSlot) {
         this.fail((Long)xorValue, ("slot=" + slot + " lastSlot=" + this.lastSlot));
      }

      this.lastSlot = slot;
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
