package me.frep.vulcan.spigot.check.impl.player.improbable;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.event.Event;

@CheckInfo(name = "Improbable", type = 'C', complexType = "Player", description = "Too many combined player violations.")
public class ImprobableC extends AbstractCheck {
   private long lastFlag;
   private static final String b = "playerViolations=";

   public ImprobableC(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 75826602220648L;
      long xorValue2 = xorInput ^ 40146742852912L;

      if (!(this.isPositionEvent((Long)xorValue, packetEvent))) { return; }

      int playerViolations = this.data.getPlayerViolations();
      if ((!(System.currentTimeMillis() - this.lastFlag >= 60000L) || !(playerViolations > Config.IMPROBABLE_C_MAX_VIOLATIONS))) { return; }

      this.fail((Long)xorValue2, ("playerViolations=" + playerViolations));
      this.lastFlag = System.currentTimeMillis();
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
