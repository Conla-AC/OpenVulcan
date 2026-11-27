package me.frep.vulcan.spigot.check.impl.player.improbable;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.event.Event;

@CheckInfo(name = "Improbable", type = 'B', complexType = "Movement", experimental = false, description = "Too many combined movement violations.")
public class ImprobableB extends AbstractCheck {
   private long lastFlag;
   private static final String b = "movementViolations=";

   public ImprobableB(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 75826602220648L;
      long xorValue2 = xorInput ^ 40146742852912L;

      if (!(this.isPositionEvent((Long)xorValue, packetEvent))) { return; }

      int movementViolations = this.data.getMovementViolations();
      if ((!(System.currentTimeMillis() - this.lastFlag >= 60000L) || !(movementViolations > Config.IMPROBABLE_B_MAX_VIOLATIONS))) { return; }

      this.fail((Long)xorValue2, ("movementViolations=" + movementViolations));
      this.lastFlag = System.currentTimeMillis();
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
