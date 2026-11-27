package me.frep.vulcan.spigot.check.impl.combat.autoclicker;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.google.common.collect.Lists;
import java.util.Deque;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import me.frep.vulcan.spigot.util.MathUtil;
import org.bukkit.event.Event;

@CheckInfo(name = "Auto Clicker", type = 'A', complexType = "Limit", description = "Left clicking too quickly.")
public class AutoClickerA extends AbstractCheck {
   private final Deque<Long> samples;
   private long lastSwing;
   private static final long b = 62974954690932L;
   private static final String d = "cps=";

   public AutoClickerA(PlayerData playerData) {
      super(playerData);

      this.samples = Lists.newLinkedList();
      this.lastSwing = 0L;
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long exemptionKey = xorInput ^ 117490626550657L;
      long cpsKey = xorInput ^ 30239524106553L;
      long failureKey = xorInput ^ 40146742852912L;
      long animationKey = xorInput ^ 71336752885461L;

      if ((!(this.isAnimationEvent(packetEvent, animationKey)) || this.isAnyExempt(exemptionKey, new ExemptType[]{ExemptType.AUTOCLICKER_NON_DIG}))) { return; }

      long now = System.currentTimeMillis();
      long delay = now - this.lastSwing;
      this.samples.add(delay);
      if (this.samples.size() == 20) {
         double cps = MathUtil.getCps(cpsKey, this.samples);
         if (cps > Config.AUTOCLICKER_A_MAX_CPS && cps > 5.0) {
            this.fail(failureKey, ("cps=" + cps));
         }

         this.samples.clear();
      }

      this.lastSwing = now;
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
