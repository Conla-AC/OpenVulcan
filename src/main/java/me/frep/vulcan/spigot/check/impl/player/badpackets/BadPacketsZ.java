package me.frep.vulcan.spigot.check.impl.player.badpackets;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.GameMode;
import org.bukkit.event.Event;

@CheckInfo(name = "Bad Packets", type = 'Z', complexType = "Spectate", description = "Invalid Spectate Packets.")
public class BadPacketsZ extends AbstractCheck {
   public BadPacketsZ(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 132317080445479L;
      long xorValue2 = xorInput ^ 7726125248911L;

      if (!(this.isSpectateEvent(packetEvent, (Long)xorValue2))
         || ServerUtil.isLowerThan1_8() || this.data.getPlayer() == null) { return; }

      boolean var27 = (this.data.getPlayer().getGameMode() != GameMode.SPECTATOR) && ((this.data.getActionProcessor().getGameMode() != GameMode.SPECTATOR));

      if (var27) {
         this.failWithoutDetails((Long)xorValue);
      }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
