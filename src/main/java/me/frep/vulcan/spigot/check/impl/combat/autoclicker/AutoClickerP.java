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

@CheckInfo(name = "Auto Clicker", type = 'P', complexType = "Identical", description = "Identical statistical values.")
public class AutoClickerP extends AbstractCheck {
   private final Deque<Long> samples = Lists.newLinkedList();
   private double lastDeviation;
   private double lastSkewness;
   private double lastKurtosis;

   public AutoClickerP(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long exemptionKey = xorInput ^ 117490626550657L;
      long failureKey = xorInput ^ 132317080445479L;
      long deviationKey = xorInput ^ 115238754749840L;
      long kurtosisKey = xorInput ^ 30716605518425L;
      long animationKey = xorInput ^ 71336752885461L;
      long skewnessKey = xorInput ^ 65079514248444L;
      int controlState = AutoClickerT.getAutoClickerTControlState();

      boolean animation = this.isAnimationEvent(packetEvent, animationKey);
      if (animation != (controlState != 0)) {
         return;
      }
      if (controlState != 0 && this.isAnyExempt(exemptionKey, new ExemptType[]{ExemptType.AUTOCLICKER})) {
         return;
      }

      long delay = this.data.getClickProcessor().getDelay();
      if (xorInput >= 0L) {
         if (controlState == 0) {
            return;
         }
         if (Long.compare(delay - 5000L, 0L) > 0) {
            this.samples.clear();
            return;
         }
         this.samples.add(delay);
         if (this.samples.size() != 15) {
            return;
         }
      } else if (Long.compare(delay - 5000L, 0L) != controlState) {
         return;
      }

      double deviation = MathUtil.getStandardDeviation(deviationKey, this.samples);
      double skewness = MathUtil.getSkewness(skewnessKey, this.samples);
      double kurtosis = MathUtil.getKurtosis(kurtosisKey, this.samples);
      double deviationChange = deviation - this.lastDeviation;
      if (xorInput > 0L) {
         if (deviationChange != 0.0 || skewness - this.lastSkewness != 0.0
            || kurtosis - this.lastKurtosis != 0.0) {
            this.resetBuffer();
         } else if (!(this.increaseBuffer() - this.MAX_BUFFER <= 0.0)) {
            this.failWithoutDetails(failureKey);
         }
      } else if (xorInput == 0L) {
         if (deviationChange != 0.0 || kurtosis - this.lastKurtosis == 0.0) {
            this.resetBuffer();
         }
      } else if (controlState == 0) {
         if (deviationChange == 0.0) {
            this.resetBuffer();
         }
      } else if (deviationChange != 0.0 || this.increaseBuffer() - this.MAX_BUFFER == 0.0) {
         this.resetBuffer();
      }
      this.lastDeviation = deviation;
      this.lastSkewness = skewness;
      this.lastKurtosis = kurtosis;
      this.samples.clear();
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
