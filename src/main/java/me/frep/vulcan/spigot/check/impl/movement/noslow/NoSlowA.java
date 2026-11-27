package me.frep.vulcan.spigot.check.impl.movement.noslow;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.protocol.player.DiggingAction;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientPlayerDigging;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "No Slow", type = 'A', complexType = "Packet", description = "Placing while digging")
public class NoSlowA extends AbstractCheck {
   public NoSlowA(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 132317080445479L;
      long xorValue3 = xorInput ^ 12300339057493L;

      if (!(this.isDiggingEvent((Long)xorValue3, packetEvent))) { return; }

      WrapperPlayClientPlayerDigging blockDigWrapper = this.data.getBlockDigWrapper();

      boolean placing = this.data.getActionProcessor().isPlacing();

      boolean var20 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.CLIENT_VERSION, ExemptType.SERVER_VERSION});
      boolean var21 = blockDigWrapper.getAction() == DiggingAction.RELEASE_USE_ITEM;
      if (((!(placing) || !(var21)) || var20)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.failWithoutDetails((Long)xorValue2);
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
