package me.frep.vulcan.spigot.check.impl.player.badpackets;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Bad Packets", type = 'E', complexType = "Interact", description = "Interacted with themselves.")
public class BadPacketsE extends AbstractCheck {
   public BadPacketsE(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 132317080445479L;
      long xorValue3 = xorInput ^ 18843062298534L;

      if (!(this.isInteractEntityEvent((Long)xorValue3, packetEvent))) { return; }

      WrapperPlayClientInteractEntity useEntityWrapper = this.data.getUseEntityWrapper();

      boolean var19 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.SPECTATOR});
      int entityId = useEntityWrapper.getEntityId();

      if (entityId == this.data.getEntityId() && !var19) {
         this.failWithoutDetails((Long)xorValue2);
      }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
