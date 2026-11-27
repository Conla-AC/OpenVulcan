package me.frep.vulcan.spigot.check.impl.player.badpackets;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.util.Vector3f;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Bad Packets", type = '5', complexType = "Scaffold", description = "Invalid Block place.")
public class BadPackets5 extends AbstractCheck {
   public BadPackets5(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 111015475079261L;
      long xorValue3 = xorInput ^ 40146742852912L;

      if (!(this.isBlockPlacementEvent((Long)xorValue2, packetEvent))) { return; }

      Vector3f cursorPosition = this.data.getLastBlockPlacementPacket().getCursorPosition();

      if (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.CREATIVE, ExemptType.CLIENT_VERSION})) {
         return;
      }

      float var21 = cursorPosition.getX();
      float var22 = cursorPosition.getY();
      float var23 = cursorPosition.getZ();
      if (var21 > 1.0F || var22 > 1.0F || var23 > 1.0F || var21 < 0.0F || var22 < 0.0F || var23 < 0.0F) {
         this.fail((Long)xorValue3, ("x=" + var21 + " y=" + var22 + " z=" + var23));
      }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
