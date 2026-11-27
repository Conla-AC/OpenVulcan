package me.frep.vulcan.spigot.check.impl.combat.autoclicker;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.List;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Auto Clicker", type = 'J', complexType = "Range", description = "Impossible consistency.")
public class AutoClickerJ extends AbstractCheck {
   private final List<Long> samples = Lists.newArrayList();
   private static final String b = "range=";

   public AutoClickerJ(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long exemptionKey = xorInput ^ 117490626550657L;
      long failureKey = xorInput ^ 40146742852912L;
      long animationKey = xorInput ^ 71336752885461L;

      if ((!(this.isAnimationEvent(packetEvent, animationKey)) || this.isAnyExempt(exemptionKey, new ExemptType[]{ExemptType.AUTOCLICKER}))) { return; }

      long delay = this.data.getClickProcessor().getDelay();
      if (delay > 5000L) {
         this.samples.clear();
         return;
      }

      this.samples.add(delay);
      if (this.samples.size() != 10) { return; }

      Collections.sort(this.samples);
      long range = (Long)this.samples.get(this.samples.size() - 1) - (Long)this.samples.get(0);
      if (range >= 50L) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail(failureKey, ("range=" + range));
         } }

      this.samples.clear();
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
