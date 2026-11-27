package me.frep.vulcan.spigot.check.impl.player.badpackets;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.event.PacketReceiveEvent;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerAbilities;
import java.util.Optional;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Bad Packets", type = 'A', complexType = "Abilities", description = "Spoofed abilities packets.")
public class BadPacketsA extends AbstractCheck {
   public BadPacketsA(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 40146742852912L;
      long xorValue3 = xorInput ^ 79504622620907L;

      if (!(this.isPlayerAbilitiesEvent(packetEvent, (Long)xorValue3))
         || this.data.getPositionProcessor().isFuckedPosition()) { return; }

      WrapperPlayClientPlayerAbilities wrapperPlayClientPlayerAbilities = new WrapperPlayClientPlayerAbilities((PacketReceiveEvent)packetEvent);

      boolean var19 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.DEATH});

      if (this.data.getPlayer() == null
         || (this.data.getPlayer().getAllowFlight() || var19) || this.data.getPositionProcessor().isAllowFlight()) {
         return;
      }

      Optional flightAllowed2 = wrapperPlayClientPlayerAbilities.isFlightAllowed();

      if (ServerUtil.isHigherThan1_9()) {
         if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue2, ("flying=" + wrapperPlayClientPlayerAbilities.isFlying()));
         } else {
            this.decayBuffer();
         }
      } else if (flightAllowed2.isPresent() && (Boolean)flightAllowed2.get()) {
         if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue2, ("flightAllowed=" + wrapperPlayClientPlayerAbilities.isFlightAllowed()));
         } else {
            this.decayBuffer();
         }
      }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
