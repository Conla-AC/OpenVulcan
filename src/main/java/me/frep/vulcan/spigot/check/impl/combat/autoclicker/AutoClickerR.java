package me.frep.vulcan.spigot.check.impl.combat.autoclicker;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.type.EvictingList;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import me.frep.vulcan.spigot.util.MathUtil;
import org.bukkit.event.Event;

@CheckInfo(name = "Auto Clicker", type = 'R', complexType = "Consistency", description = "Impossible consistency.")
public class AutoClickerR extends AbstractCheck {
   private final EvictingList samples = new EvictingList(30);
   private static final long b = 133871825198003L;

   public AutoClickerR(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long exemptionKey = xorInput ^ 117490626550657L;
      long averageKey = xorInput ^ 100089118492684L;
      long failureKey = xorInput ^ 40146742852912L;
      long windowKey = xorInput ^ 19609950410636L;
      long animationKey = xorInput ^ 71336752885461L;

      if ((!(this.isAnimationEvent(packetEvent, animationKey)) || this.isAnyExempt(exemptionKey, new ExemptType[]{ExemptType.AUTOCLICKER}))) { return; }

      long delay = this.data.getClickProcessor().getDelay();
      if (delay > 5000L) {
         this.samples.clear();
         return;
      }

      this.samples.add(delay);

      if (!(this.samples.isFull(windowKey))) { return; }

      int outliers = (int)this.samples.stream().filter(((java.util.function.Predicate<java.lang.Long>) (var0 -> var0 > 150L))).count();

      double average = MathUtil.getAverage(averageKey, this.samples);
      if (outliers != 0) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail(failureKey, ("outliers=" + outliers + " average=" + average));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
