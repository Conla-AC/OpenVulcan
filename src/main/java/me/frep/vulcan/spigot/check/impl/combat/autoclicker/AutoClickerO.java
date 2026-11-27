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

@CheckInfo(name = "Auto Clicker", type = 'O', complexType = "Spikes", description = "Impossible spike in CPS.")
public class AutoClickerO extends AbstractCheck {
   private final Deque<Long> samples = Lists.newLinkedList();
   private double lastCps;
   private static final long b = 8526113891022L;

   public AutoClickerO(PlayerData playerData) {
      super(playerData);

      this.lastCps = -1.0;
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long exemptionKey = xorInput ^ 117490626550657L;
      long cpsKey = xorInput ^ 30239524106553L;
      long failureKey = xorInput ^ 40146742852912L;
      long animationKey = xorInput ^ 71336752885461L;
      int controlState = AutoClickerT.getAutoClickerTControlState();

      boolean animation = this.isAnimationEvent(packetEvent, animationKey);
      if (animation != (controlState != 0)) {
         return;
      }
      if (controlState != 0 && this.isAnyExempt(exemptionKey, new ExemptType[]{ExemptType.AUTOCLICKER})) {
         return;
      }

      long delay = this.data.getClickProcessor().getDelay();
      if (xorInput > 0L) {
         if (controlState == 0) {
            return;
         }
         // Compare the subtraction, preserving the original long overflow.
         if (Long.compare(delay - 5000L, 0L) > 0) {
            this.samples.clear();
            return;
         }
         this.samples.add(delay);
         if (this.samples.size() != 10) {
            return;
         }
      } else if (Long.compare(delay - 5000L, 0L) != controlState) {
         return;
      }

      double cps = MathUtil.getCps(cpsKey, this.samples);
      if (controlState != 0) {
         if (this.lastCps > 0.0) {
            double difference = Math.abs(cps - this.lastCps);
            double average = (this.lastCps + cps) / 2.0;
            // These negated comparisons intentionally include NaN.
            boolean suspicious = !(average - 9.25 <= 0.0)
            && (xorInput <= 0L || !(difference - 2.8 <= 0.0));
            if (!suspicious) {
               this.decayBuffer();
            } else if (xorInput >= 0L && !(this.increaseBuffer() - this.MAX_BUFFER <= 0.0)) {
               this.fail(failureKey, "average=" + average + " difference=" + difference);
            }
         }
         this.lastCps = cps;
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
