package me.frep.vulcan.spigot.check.impl.player.improbable;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Improbable", type = 'D', complexType = "Auto Clicker", description = "Too many combined autoclicker violations.")
public class ImprobableD extends AbstractCheck {
   private long lastFlag;
   private static final String b = "autoClickerViolations=";

   public ImprobableD(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 40146742852912L;
      long xorValue3 = xorInput ^ 71336752885461L;

      if ((!(this.isAnimationEvent(packetEvent, (Long)xorValue3)) || this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.AUTOCLICKER}))) { return; }

      int autoClickerViolations = this.data.getAutoClickerViolations();
      if ((!(System.currentTimeMillis() - this.lastFlag >= 60000L) || !(autoClickerViolations > Config.IMPROBABLE_D_MAX_VIOLATIONS))) { return; }

      this.fail((Long)xorValue2, ("autoClickerViolations=" + autoClickerViolations));
      this.lastFlag = System.currentTimeMillis();
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
