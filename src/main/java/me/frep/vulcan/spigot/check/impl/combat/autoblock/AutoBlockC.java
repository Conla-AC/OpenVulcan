package me.frep.vulcan.spigot.check.impl.combat.autoblock;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientInteractEntity.InteractAction;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;

@CheckInfo(name = "Auto Block", type = 'C', complexType = "Order", description = "Attacked while sending BlockDig packet.")
public class AutoBlockC extends AbstractCheck {
   private static final String b = "SWORD";

   public AutoBlockC(PlayerData playerData) {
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

      Player player = this.data.getPlayer();
      if (intArray != null) {
         if (player == null) {
            return;
         }

         player = this.data.getPlayer();
      }

      byte var19 = (byte)(player.getItemInHand().getType().toString().contains("SWORD") ? 1 : 0);
      byte var20 = (byte)(this.data.getActionProcessor().isSendingDig() ? 1 : 0);
      final java.lang.Long var28Arg0 = xorValue;
      final me.frep.vulcan.spigot.exempt.type.ExemptType[] exemptTypeArray = new ExemptType[]{ExemptType.CLIENT_VERSION};
      byte var21 = (byte)(this.isAnyExempt(var28Arg0, exemptTypeArray) ? 1 : 0);
      byte var38 = var20;
      if (intArray == null) {
         if (var38 <= 0) {
            return;
         }
         this.failWithoutDetails((Long)xorValue2);
      } else { if (var20 != 0) {
            var38 = var19;

            if (var38 != 0) {
               var38 = var21;

               if (var38 == 0) {
                  double var40;
                  var38 = (byte)((var40 = this.increaseBuffer() - this.MAX_BUFFER) == 0.0 ? 0 : (var40 < 0.0 ? -1 : 1));
                  if (var38 <= 0) {
                     return;
                  }
                  this.failWithoutDetails((Long)xorValue2);

                  return;
               }
            }
         } }

      this.decayBuffer();
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
