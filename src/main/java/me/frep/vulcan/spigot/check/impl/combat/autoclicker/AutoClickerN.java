package me.frep.vulcan.spigot.check.impl.combat.autoclicker;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.type.EvictingList;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import me.frep.vulcan.spigot.util.MathUtil;
import org.bukkit.event.Event;

@CheckInfo(name = "Auto Clicker", type = 'N', complexType = "Deviation Difference", description = "Low deviation difference.")
public class AutoClickerN extends AbstractCheck {
   private final EvictingList samples = new EvictingList(25);
   private double lastDeviation;

   public AutoClickerN(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long exemptionKey = xorInput ^ 117490626550657L;
      long deviationKey = xorInput ^ 115238754749840L;
      long failureKey = xorInput ^ 40146742852912L;
      long windowKey = xorInput ^ 19609950410636L;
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
      if (xorInput > 0L && controlState != 0) {
         if (Long.compare(delay - 5000L, 0L) > 0) {
            this.samples.clear();
            return;
         }
         this.samples.add(delay);
         if (!this.samples.isFull(windowKey)) {
            return;
         }
      } else if (Long.compare(delay - 5000L, 0L) == 0) {
         return;
      }

      double deviation = MathUtil.getStandardDeviation(deviationKey, this.samples);
      double difference = Math.abs(deviation - this.lastDeviation);
      double average = Math.abs(deviation + this.lastDeviation) / 2.0;
      boolean regularControl = controlState != 0;
      boolean positiveKey = xorInput > 0L;
      boolean lowDifference = difference < 0.25;
      boolean lowAverage = average < 150.0;
      boolean shouldIncrease = regularControl && lowDifference && (!positiveKey || lowAverage);
      boolean shouldFail = !regularControl && xorInput >= 0L && !(difference - 0.25 <= 0.0);
      boolean shouldDecay = regularControl
      ? !lowDifference || (positiveKey && !lowAverage)
      : (xorInput < 0L && difference == 0.25) || shouldFail;

      if (shouldIncrease) {
         double bufferExcess = this.increaseBuffer() - this.MAX_BUFFER;
         shouldFail = xorInput >= 0L && !(bufferExcess <= 0.0);
         shouldDecay = xorInput < 0L && bufferExcess == 0.0;
      }
      if (shouldFail) {
         this.fail(failureKey, "difference=" + difference + " average=" + average);
      }
      if (shouldDecay) {
         this.decayBuffer();
      }
      this.lastDeviation = deviation;
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
