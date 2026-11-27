package me.frep.vulcan.spigot.check.impl.player.badpackets;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity.InteractAction;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Bad Packets", type = 'H', complexType = "Packet Order", description = "Invalid attack packet order.")
public class BadPacketsH extends AbstractCheck {
   private boolean swung;
   private static final String b = "swung=";

   public BadPacketsH(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 18843062298534L;
      long xorValue3 = xorInput ^ 40146742852912L;
      long xorValue4 = xorInput ^ 5100603201526L;
      long xorValue5 = xorInput ^ 71336752885461L;

      if (this.isInteractEntityEvent((Long)xorValue2, packetEvent)) {
         WrapperPlayClientInteractEntity useEntityWrapper = this.data.getUseEntityWrapper();

         boolean var23 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.SERVER_VERSION, ExemptType.CLIENT_VERSION, ExemptType.FAST});
         if (useEntityWrapper.getAction() == InteractAction.ATTACK && !var23 && !this.swung) {
            this.fail((Long)xorValue3, ("swung=" + this.swung));
         }
      } else {
         if (this.isAnimationEvent(packetEvent, (Long)xorValue5)) {
            this.swung = true;
         } else {
            if (this.isMovementEvent(packetEvent, (Long)xorValue4)) {
               this.swung = false;
            }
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
