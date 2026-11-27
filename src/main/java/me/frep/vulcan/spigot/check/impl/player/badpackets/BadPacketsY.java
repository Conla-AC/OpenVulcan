package me.frep.vulcan.spigot.check.impl.player.badpackets;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.event.Event;

@CheckInfo(name = "Bad Packets", type = 'Y', complexType = "Invalid Position", description = "NaN X/Y/Z values.")
public class BadPacketsY extends AbstractCheck {
   public BadPacketsY(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 75826602220648L;
      long xorValue2 = xorInput ^ 40146742852912L;

      if (!(this.isPositionEvent((Long)xorValue, packetEvent))) { return; }

      double var16 = this.data.getPositionProcessor().getX();

      double var18 = this.data.getPositionProcessor().getY();

      double var20 = this.data.getPositionProcessor().getZ();
      if (Double.isNaN(var16) || Double.isNaN(var18) || Double.isNaN(var20) || var16 >= 2.147483647E9 || var18 >= 2.147483647E9 || var20 >= 2.147483647E9) {
         this.fail((Long)xorValue2, ("x=" + var16 + " y=" + var18 + " z=" + var20));
      }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
