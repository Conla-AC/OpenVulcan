package me.frep.vulcan.spigot.check.impl.player.badpackets;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientEntityAction;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientEntityAction.Action;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Bad Packets", type = 'K', complexType = "Sneak", description = "Sending EntityAction packets too quickly")
public class BadPacketsK extends AbstractCheck {
   private long lastSneak = -1L;
   private static final String b = "delay=";

   public BadPacketsK(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 63832412935191L;
      long xorValue3 = xorInput ^ 40146742852912L;

      if ((!(this.isEntityActionEvent((Long)xorValue2, packetEvent)) || this.data.getEntityActionWrapper().getAction() != Action.START_SNEAKING)) { return; }

      long lastSneak2 = System.currentTimeMillis();
      long var21 = lastSneak2 - this.lastSneak;

      boolean var23 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.FAST});
      if ((!(var21 < 90L) || var23)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("delay=" + var21));
         } }

      this.lastSneak = lastSneak2;
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
