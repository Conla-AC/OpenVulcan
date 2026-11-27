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

@CheckInfo(name = "Auto Clicker", type = 'H', complexType = "Average Deviation", description = "Similar deviation values.")
public class AutoClickerH extends AbstractCheck {
   private final Deque<Long> samples = Lists.newLinkedList();
   private double lastDeviation;
   private static final String b = "difference=";

   public AutoClickerH(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long exemptionKey = xorInput ^ 117490626550657L;
      long deviationKey = xorInput ^ 115238754749840L;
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
         if (this.samples.size() != 20) {
            return;
         }
      } else if (Long.compare(delay - 5000L, 0L) != controlState) {
         return;
      }

      double deviation = MathUtil.getStandardDeviation(deviationKey, this.samples);
      double difference = Math.abs(deviation - this.lastDeviation);
      boolean failedAtZeroKey = false;
      if (xorInput >= 0L && controlState != 0) {
         if (!(difference < 7.52)) {
            this.decayBuffer();
         } else if (!(this.increaseBuffer() - this.MAX_BUFFER <= 0.0)) {
            this.fail(failureKey, "difference=" + difference);
            failedAtZeroKey = xorInput == 0L;
         }
      } else if (xorInput == 0L) {
         if (!(difference - 7.52 <= 0.0)) {
            this.fail(failureKey, "difference=" + difference);
            failedAtZeroKey = true;
         }
      } else if (difference == 7.52) {
         this.decayBuffer();
      }
      // A zero-key failure originally leaves the previous deviation untouched.
      if (!failedAtZeroKey) {
         this.lastDeviation = deviation;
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
