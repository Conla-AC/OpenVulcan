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

@CheckInfo(name = "Auto Clicker", type = 'D', complexType = "Skewness", description = "Too low skewness values.")
public class AutoClickerD extends AbstractCheck {
   private final Deque<Long> samples = Lists.newLinkedList();
   private static final String b = "skewness";

   public AutoClickerD(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long exemptionKey = xorInput ^ 117490626550657L;
      long failureKey = xorInput ^ 40146742852912L;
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
      long statisticKey = skewnessKey;
      if (xorInput >= 0L) {
         if (controlState == 0) {
            return;
         }
         if (Long.compare(delay - 5000L, 0L) > 0) {
            this.samples.clear();
            return;
         }
         if (xorInput == 0L) {
            statisticKey = delay;
         } else {
            this.samples.add(delay);
            if (this.samples.size() != 50) {
               return;
            }
         }
      } else if (Long.compare(delay - 5000L, 0L) != controlState) {
         return;
      }

      double skewness = MathUtil.getSkewness(statisticKey, this.samples);
      if (xorInput >= 0L && controlState != 0) {
         if (!(skewness < -0.01)) {
            this.decayBuffer();
         } else {
            double bufferExcess = this.increaseBuffer() - this.MAX_BUFFER;
            if (xorInput == 0L) {
               if (bufferExcess == 0.0) {
                  this.decayBuffer();
               }
            } else if (!(bufferExcess <= 0.0)) {
               this.fail(failureKey, "skewness" + skewness);
            }
         }
      } else if (skewness == -0.01) {
         this.decayBuffer();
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
