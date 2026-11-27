package me.frep.vulcan.spigot.check.impl.combat.autoclicker;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.google.common.collect.Lists;
import java.util.Deque;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import me.frep.vulcan.spigot.util.MathUtil;
import org.bukkit.event.Event;

@CheckInfo(name = "Auto Clicker", type = 'G', complexType = "Outliers", description = "Too low outliers.")
public class AutoClickerG extends AbstractCheck {
   private final Deque<Long> samples = Lists.newLinkedList();
   private static final long b = 31981340936361L;

   public AutoClickerG(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long exemptionKey = xorInput ^ 117490626550657L;
      long averageKey = xorInput ^ 100089118492684L;
      long failureKey = xorInput ^ 40146742852912L;
      long animationKey = xorInput ^ 71336752885461L;

      if ((!(this.isAnimationEvent(packetEvent, animationKey)) || this.isAnyExempt(exemptionKey, new ExemptType[]{ExemptType.AUTOCLICKER}))) { return; }

      long delay = this.data.getClickProcessor().getDelay();
      if (delay > 5000L) {
         this.samples.clear();
         return;
      }

      this.samples.add(delay);
      if (this.samples.size() != 50) { return; }

      int outliers = (int)this.samples.stream().filter((value -> value > 150L)).count();

      double average = MathUtil.getAverage(averageKey, this.samples);
      if (outliers >= 3) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail(failureKey, ("outliers=" + outliers + " average=" + average));
         } }

      this.samples.clear();
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
