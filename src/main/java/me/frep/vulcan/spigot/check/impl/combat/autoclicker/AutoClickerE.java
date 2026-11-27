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

@CheckInfo(name = "Auto Clicker", type = 'E', complexType = "Variance", description = "Too low variance.")
public class AutoClickerE extends AbstractCheck {
   private final Deque<Long> samples = Lists.newLinkedList();
   private static final String b = "variance=";

   public AutoClickerE(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long exemptionKey = xorInput ^ 117490626550657L;
      long varianceKey = xorInput ^ 127893101945601L;
      long failureKey = xorInput ^ 40146742852912L;
      long animationKey = xorInput ^ 71336752885461L;
      AutoClickerT.method_b9575bbeb4d0();

      if (!this.isAnimationEvent(packetEvent, animationKey)
         || this.isAnyExempt(exemptionKey, new ExemptType[]{ExemptType.AUTOCLICKER})) {
         return;
      }

      long delay = this.data.getClickProcessor().getDelay();
      if (xorInput > 0L) {
         // Compare the subtraction, preserving the original long overflow.
         if (Long.compare(delay - 5000L, 0L) > 0) {
            this.samples.clear();
            return;
         }
         this.samples.add(delay);
         if (this.samples.size() != 50) {
            return;
         }
      } else if (Long.compare(delay - 5000L, 0L) != 0) {
         return;
      }

      double variance = MathUtil.getVariance(varianceKey, this.samples) / 1000.0;
      if (xorInput < 0L) {
         if (variance != 28.2) {
            this.decayBuffer();
         }
      } else if (!(variance < 28.2)) {
         this.decayBuffer();
      } else if (!(this.increaseBuffer() - this.MAX_BUFFER <= 0.0)) {
         this.fail(failureKey, "variance=" + variance);
      }
      this.samples.clear();
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
