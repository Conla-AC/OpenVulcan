package me.frep.vulcan.spigot.check.impl.combat.autoclicker;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.type.EvictingList;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import me.frep.vulcan.spigot.util.MathUtil;
import org.bukkit.event.Event;

@CheckInfo(name = "Auto Clicker", type = 'S', complexType = "Distinct", description = "Checks for amount of distinct delays.")
public class AutoClickerS extends AbstractCheck {
   private final EvictingList samples = new EvictingList(25);
   private static final String b = "distinct=";

   public AutoClickerS(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long exemptionKey = xorInput ^ 117490626550657L;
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

      int distinct = MathUtil.getDistinct(this.samples);
      if (distinct >= 6) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail(failureKey, ("distinct=" + distinct));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
