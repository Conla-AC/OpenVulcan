package me.frep.vulcan.spigot.check.impl.player.invalid;

import com.github.retrooper.packetevents.event.PacketEvent;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.PermutedKeyState;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.event.Event;

@CheckInfo(name = "Invalid", type = 'A', complexType = "Invalid", description = "Possible transaction disabler. Do not ban for this check.")
public class InvalidA extends AbstractCheck {
   private int Vulcan_H = 0;
   private static final long b = PermutedKeyState.createTransform(7007625242114970707L, -819589328183955360L, MethodHandles.lookup().lookupClass()).advanceAndExtract(186247733986640L);

   public InvalidA(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 132317080445479L;
      long xorValue2 = xorInput ^ 75826602220648L;

      if (!(this.isPositionEvent((Long)xorValue2, packetEvent))) { return; }

      if (this.data.getPlayer() != null) {
         if (this.data.getPositionProcessor().isAllowFlight()) {
            if (!this.data.getPlayer().getAllowFlight()) {
               this.Vulcan_H++;
            } else {
               this.Vulcan_H = 0;
            }
         } else {
            this.Vulcan_H = 0;
         }
      } else {
         this.Vulcan_H = 0;
      }

      if (this.Vulcan_H > 100) {
         this.failWithoutDetails((Long)xorValue);
      }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
