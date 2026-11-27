package me.frep.vulcan.spigot.check.impl.player.badpackets;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.event.PacketReceiveEvent;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity.InteractAction;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Bad Packets", type = '9', complexType = "No Swing", description = "Hitting without swinging.")
public class BadPackets9 extends AbstractCheck {
   private boolean swung = false;
   private boolean attacked = false;

   public BadPackets9(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 18843062298534L;
      long xorValue3 = xorInput ^ 101929547339296L;
      long xorValue4 = xorInput ^ 40146742852912L;
      long xorValue5 = xorInput ^ 71336752885461L;

      if ((this.data.getClientVersion().isOlderThan(ClientVersion.V_1_21_2) || this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.SPECTATOR}))) { return; }

      if (this.isAnimationEvent(packetEvent, (Long)xorValue5)) {
         this.swung = true;
      } else {
         if (this.isInteractEntityEvent((Long)xorValue2, packetEvent)) {
            if (new WrapperPlayClientInteractEntity((PacketReceiveEvent)packetEvent).getAction() != InteractAction.ATTACK) {
               return;
            }

            this.attacked = true;
         } else {
            if (this.isClientTickEndEvent(packetEvent, (Long)xorValue3)) {
               if (this.attacked && !this.swung) {
                  this.fail((Long)xorValue4, ("attacked=" + this.attacked + " swung=" + this.swung));
               }

               this.attacked = false;
               this.swung = false;
            }
         }
      }

      return;
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
