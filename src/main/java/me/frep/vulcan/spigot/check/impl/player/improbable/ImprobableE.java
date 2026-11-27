package me.frep.vulcan.spigot.check.impl.player.improbable;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.event.Event;

@CheckInfo(name = "Improbable", type = 'E', complexType = "Total", description = "Too many combined violations.")
public class ImprobableE extends AbstractCheck {
   private long lastFlag;
   private static final String b = "totalViolations=";

   public ImprobableE(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 40146742852912L;
      long xorValue2 = xorInput ^ 5100603201526L;

      if (!(this.isMovementEvent(packetEvent, (Long)xorValue2))) { return; }

      int totalViolations = this.data.getTotalViolations();
      if ((!(System.currentTimeMillis() - this.lastFlag >= 60000L) || !(totalViolations > Config.IMPROBABLE_E_MAX_VIOLATIONS))) { return; }

      this.fail((Long)xorValue, ("totalViolations=" + totalViolations));
      this.lastFlag = System.currentTimeMillis();
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
