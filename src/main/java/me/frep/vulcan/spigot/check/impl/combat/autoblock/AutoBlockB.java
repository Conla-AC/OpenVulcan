package me.frep.vulcan.spigot.check.impl.combat.autoblock;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity.InteractAction;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Auto Block", type = 'B', complexType = "Packet", description = "Attacked while sending BlockDig packet.")
public class AutoBlockB extends AbstractCheck {
   public AutoBlockB(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 132317080445479L;
      long xorValue3 = xorInput ^ 18843062298534L;
      int[] intArray = AutoBlockD.getAutoBlockDControlState();

      if (intArray != null && !this.isInteractEntityEvent((Long)xorValue3, packetEvent)
         || this.data.getUseEntityWrapper().getAction() != InteractAction.ATTACK) {
         return;
      }

      boolean blocking = this.data.getActionProcessor().isBlocking();

      boolean var20 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.CLIENT_VERSION});
      boolean var30 = blocking;
      if (intArray != null) {
         if (!blocking) {
            return;
         }

         var30 = var20;
      }

      if (!var30) {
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
