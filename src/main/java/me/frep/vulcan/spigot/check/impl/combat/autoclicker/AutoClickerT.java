package me.frep.vulcan.spigot.check.impl.combat.autoclicker;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.type.EvictingList;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import me.frep.vulcan.spigot.util.MathUtil;
import org.bukkit.event.Event;

@CheckInfo(name = "Auto Clicker", type = 'T', complexType = "Kurtosis", description = "Too low kurtosis")
public class AutoClickerT extends AbstractCheck {
   private final EvictingList samples = new EvictingList(25);
   private static int Vulcan_k = 81;
   private static final String b = "kurtosis=";

   public AutoClickerT(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long exemptionKey = xorInput ^ 117490626550657L;
      long kurtosisKey = xorInput ^ 30716605518425L;
      long failureKey = xorInput ^ 40146742852912L;
      long windowKey = xorInput ^ 19609950410636L;
      long animationKey = xorInput ^ 71336752885461L;
      method_b9575bbeb4d0();

      if (!this.isAnimationEvent(packetEvent, animationKey)
         || this.isAnyExempt(exemptionKey, new ExemptType[]{ExemptType.AUTOCLICKER})) {
         return;
      }

      long delay = this.data.getClickProcessor().getDelay();
      if (xorInput >= 0L) {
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

      double kurtosis = MathUtil.getKurtosis(kurtosisKey, this.samples) / 1000.0;
      if (xorInput >= 0L) {
         this.data.getClickProcessor().setKurtosis(kurtosis);
         boolean belowThreshold = kurtosis < Config.AUTOCLICKER_T_MIN_KURTOSIS;
         if (belowThreshold && xorInput > 0L) {
            if (this.increaseBuffer() > this.MAX_BUFFER) {
               this.fail(failureKey, "kurtosis=" + kurtosis);
            }
            return;
         }
      }
      this.decayBuffer();
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   public static void setAutoClickerTControlState(int var0) {
      Vulcan_k = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_c665ee74174c(int var0) {
      setAutoClickerTControlState(var0);
   }

   public static int getAutoClickerTControlState() {
      return Vulcan_k;
   }

   // Legacy entry retained for reflective and external callers.
   public static int method_e3c37315aa19() {
      return getAutoClickerTControlState();
   }

   public static int method_b9575bbeb4d0() {
      return 0;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
