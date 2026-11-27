package me.frep.vulcan.spigot.check.impl.player.scaffold;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;
import org.bukkit.event.block.BlockPlaceEvent;

@CheckInfo(name = "Scaffold", type = 'C', complexType = "Sprint", description = "Sprinting while bridging.")
public class ScaffoldC extends AbstractCheck {
   public ScaffoldC(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long var2) {
   }

   @Override
   public void handleBukkitEvent(long xorInput, Event event2) {
      long xorValue = xorInput ^ 121939903802382L;
      long xorValue2 = xorInput ^ 36006186289855L;
      if (!(event2 instanceof BlockPlaceEvent) || ((BlockPlaceEvent)event2).isCancelled()) { return; }

      boolean var17 = this.data.getActionProcessor().method_b70c74d6b0b9() < 1;

      long var18 = this.data.getActionProcessor().method_8d069e7b1a83();

      int sprintingTicks = this.data.getActionProcessor().getSprintingTicks();

      boolean var21 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.LIQUID, ExemptType.CREATIVE, ExemptType.FLIGHT});
      boolean var22 = var17 && var18 < 300L && sprintingTicks > 5;
      if ((!(var22) || var21)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue2, ("ticks=" + sprintingTicks + " delay=" + var18));
         } }
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
