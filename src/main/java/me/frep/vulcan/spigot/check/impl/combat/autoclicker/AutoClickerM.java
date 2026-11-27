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

@CheckInfo(name = "Auto Clicker", type = 'M', complexType = "Variance Difference", description = "Similar variance values.")
public class AutoClickerM extends AbstractCheck {
   private final Deque<Long> samples = Lists.newLinkedList();
   private double lastVariance;
   private static final String b = "difference=";

   public AutoClickerM(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long exemptionKey = xorInput ^ 117490626550657L;
      long statisticKey = xorInput ^ 127893101945601L;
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
         if (this.samples.size() != 50) {
            return;
         }
      } else if (Long.compare(delay - 5000L, 0L) != controlState) {
         return;
      }

      double current = MathUtil.getVariance(statisticKey, this.samples) / 1000.0;
      double difference = Math.abs(current - this.lastVariance);
      if (xorInput >= 0L && controlState != 0) {
         if (!(difference < 5.28)) {
            this.decayBuffer();
         } else {
            double bufferExcess = this.increaseBuffer() - this.MAX_BUFFER;
            if (xorInput == 0L) {
               if (bufferExcess == 0.0) {
                  this.decayBuffer();
               }
            } else if (!(bufferExcess <= 0.0)) {
               this.fail(failureKey, "difference=" + difference);
            }
         }
      } else if (difference == 5.28) {
         this.decayBuffer();
      }
      this.lastVariance = current;
      this.samples.clear();
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
