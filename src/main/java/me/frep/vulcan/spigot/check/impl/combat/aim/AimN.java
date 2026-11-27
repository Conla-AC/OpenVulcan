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

@CheckInfo(name = "Aim", type = 'N', complexType = "Small Yaw", experimental = false, description = "Too small yaw change.")
public class AimN extends AbstractCheck {
   public AimN(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 120988089379106L;
      long xorValue3 = xorInput ^ 40146742852912L;
      long xorValue4 = xorInput ^ 18125915273048L;

      if (!(this.isRotationEvent(packetEvent, (Long)xorValue2))) { return; }

      final java.lang.Integer var10004Arg1 = 3;
      java.lang.Long var10004Arg0 = xorValue4;

      if (!(this.attacking(var10004Arg0, var10004Arg1))) { return; }

      float deltaYaw = this.data.getRotationProcessor().getDeltaYaw();

      float deltaPitch = this.data.getRotationProcessor().getDeltaPitch();
      boolean var22 = deltaYaw < 0.05 && deltaYaw > 0.0F && deltaPitch == 0.0F;

      Entity target = this.data.getCombatProcessor().getTarget();
      if (target == null || !(target instanceof Player)) {
         return;
      }

      Player player = (Player)target;

      PlayerData playerData2 = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player));
      if (playerData2 == null || playerData2.getPositionProcessor().getDeltaXZ() < 0.03) {
         return;
      }

      boolean var26 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.VEHICLE, ExemptType.BOAT});
      if ((!(var22) || var26)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("deltaYaw=" + deltaYaw + " deltaPitch=" + deltaPitch));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
