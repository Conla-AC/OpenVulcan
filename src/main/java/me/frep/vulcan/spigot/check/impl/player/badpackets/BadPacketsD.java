package me.frep.vulcan.spigot.check.impl.player.badpackets;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.event.Event;

@CheckInfo(name = "Bad Packets", type = 'D', complexType = "Elytra", description = ".")
public class BadPacketsD extends AbstractCheck {
   public BadPacketsD(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long var2) {
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }
}
