package me.frep.vulcan.spigot.check.impl.player.badpackets;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.event.PacketReceiveEvent;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientKeepAlive;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Bad Packets", type = 'T', complexType = "Keep Alive", experimental = false, description = "Invalid KeepAlive packets.")
public class BadPacketsT extends AbstractCheck {
   private long lastId = -1L;

   public BadPacketsT(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 40146742852912L;
      long xorValue3 = xorInput ^ 72244050026047L;

      if (!(this.isKeepAliveEvent(packetEvent, (Long)xorValue3))) { return; }

      long id = new WrapperPlayClientKeepAlive((PacketReceiveEvent)packetEvent).getId();

      boolean var21 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.JOINED});
      if ((id == this.lastId || id == 0L) && !var21) {
         this.fail((Long)xorValue2, ("id=" + id + " lastId=" + this.lastId));
      }

      this.lastId = id;
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
