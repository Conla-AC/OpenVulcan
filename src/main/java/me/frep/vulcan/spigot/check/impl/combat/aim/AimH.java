package me.frep.vulcan.spigot.check.impl.combat.aim;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.Vulcan;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;

@CheckInfo(name = "Aim", type = 'H', complexType = "Negative", experimental = false, description = "Invalid sensitivity.")
public class AimH extends AbstractCheck {
   public AimH(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 120988089379106L;
      long xorValue3 = xorInput ^ 40146742852912L;
      long xorValue4 = xorInput ^ 79990170950161L;

      if ((!(this.isRotationEvent(packetEvent, (Long)xorValue2)) || !(this.hitTicks() < 3))) { return; }

      double finalSensitivity = this.data.getRotationProcessor().getFinalSensitivity();

      double deltaPitch = this.data.getRotationProcessor().getDeltaPitch();

      Entity target = this.data.getCombatProcessor().getTarget();
      if (target == null || !(target instanceof Player)) {
         return;
      }

      Player player = (Player)target;

      PlayerData playerData2 = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player));
      if (playerData2 == null) {
         return;
      }

      boolean var27 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.CINEMATIC});

      boolean hasTooLowSensitivity2 = this.data.getRotationProcessor().hasTooLowSensitivity((Long)xorValue4);
      boolean var56 = ((finalSensitivity < -1.0 && deltaPitch < 20.0 && deltaPitch > 0.25 && deltaPitch > 1.25) && ((playerData2.getPositionProcessor().getDeltaXZ() > 0.01)));

      boolean var29 = var56;
      if (((!(var29) || var27) || hasTooLowSensitivity2)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("final=" + finalSensitivity + " deltaPitch=" + deltaPitch));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
