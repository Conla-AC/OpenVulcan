package me.frep.vulcan.spigot.check.impl.player.badpackets;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;

@CheckInfo(name = "Bad Packets", type = 'B', complexType = "Sequence", description = "More than 20 flying packets in a row.")
public class BadPacketsB extends AbstractCheck {
   private int streak;
   private static final String b = "streak=";

   public BadPacketsB(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      {
         long xorValue = xorInput ^ 117490626550657L;
         long xorValue2 = xorInput ^ 102826379876655L;
         long xorValue3 = xorInput ^ 40146742852912L;
         long xorValue4 = xorInput ^ 5100603201526L;
         { if (!(this.isMovementEvent(packetEvent, (Long)xorValue4))) {
               if (this.isSteerVehicleEvent(packetEvent, (Long)xorValue2)) {
                  this.streak = 0;
               }

               return;
            }
            { if (!(this.data.getFlyingWrapper().hasPositionChanged())) { if (this.data.getPlayer() == null) {
                     boolean var21 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.SERVER_VERSION, ExemptType.CLIENT_VERSION});
                     if (++this.streak > 20 && !var21) {
                        this.fail((Long)xorValue3, ("streak=" + this.streak));
                     }
                     return;
                  }
                  { if (!(this.data.getPlayer().isInsideVehicle())) {
                        boolean var21 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.SERVER_VERSION, ExemptType.CLIENT_VERSION});
                        if (++this.streak > 20 && !var21) {
                           this.fail((Long)xorValue3, ("streak=" + this.streak));
                        }
                        return;
                     } } } } }
      }

      this.streak = 0;
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
