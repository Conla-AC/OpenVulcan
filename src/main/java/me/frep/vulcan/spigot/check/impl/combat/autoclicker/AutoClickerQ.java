package me.frep.vulcan.spigot.check.impl.combat.autoclicker;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.type.EvictingList;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import me.frep.vulcan.spigot.util.MathUtil;
import org.bukkit.event.Event;

@CheckInfo(name = "Auto Clicker", type = 'Q', complexType = "Average Deviation", description = "Too low average deviation.")
public class AutoClickerQ extends AbstractCheck {
   private final EvictingList samples = new EvictingList(40);
   private double lastDeviation;

   public AutoClickerQ(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long exemptionKey = xorInput ^ 117490626550657L;
      long deviationKey = xorInput ^ 115238754749840L;
      long failureKey = xorInput ^ 40146742852912L;
      long windowKey = xorInput ^ 19609950410636L;
      long animationKey = xorInput ^ 71336752885461L;
      AutoClickerT.method_b9575bbeb4d0();

      if (!this.isAnimationEvent(packetEvent, animationKey)
         || this.isAnyExempt(exemptionKey, new ExemptType[]{ExemptType.AUTOCLICKER})) {
         return;
      }

      long delay = this.data.getClickProcessor().getDelay();
      long statisticKey = deviationKey;
      if (xorInput >= 0L) {
         if (Long.compare(delay - 5000L, 0L) > 0) {
            this.samples.clear();
            return;
         }
         if (xorInput == 0L) {
            statisticKey = delay;
         } else {
            this.samples.add(delay);
            if (!this.samples.isFull(windowKey)) {
               return;
            }
         }
      } else if (Long.compare(delay - 5000L, 0L) == 0) {
         return;
      }

      double deviation = MathUtil.getStandardDeviation(statisticKey, this.samples);
      double difference = Math.abs(deviation - this.lastDeviation);
      double average = Math.abs(deviation + this.lastDeviation) / 2.0;
      if (xorInput > 0L) {
         if (difference < 3.0 && average < 150.0) {
            if (!(this.increaseBuffer() - this.MAX_BUFFER <= 0.0)) {
               this.fail(failureKey, "difference=" + difference + " average=" + average);
            }
         } else {
            this.decayBuffer();
         }
      } else if (!(difference < 3.0) || this.increaseBuffer() - this.MAX_BUFFER != 0.0) {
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
