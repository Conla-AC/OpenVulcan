package me.frep.vulcan.spigot.check.impl.combat.aim;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.Vulcan;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;

@CheckInfo(name = "Aim", type = 'D', complexType = "Straight", experimental = false, description = "Invalid pitch change.")
public class AimD extends AbstractCheck {
   public AimD(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 120988089379106L;
      long xorValue2 = xorInput ^ 40146742852912L;
      long xorValue3 = xorInput ^ 18125915273048L;

      if (!(this.isRotationEvent(packetEvent, (Long)xorValue))) { return; }

      final java.lang.Integer var10004Arg1 = 3;
      java.lang.Long var10004Arg0 = xorValue3;

      if (!(this.attacking(var10004Arg0, var10004Arg1))) { return; }

      float pitch = this.data.getRotationProcessor().getPitch();

      float deltaYaw = this.data.getRotationProcessor().getDeltaYaw();

      float deltaPitch = this.data.getRotationProcessor().getDeltaPitch();

      double distance = this.data.getCombatProcessor().getDistance();

      Entity target = this.data.getCombatProcessor().getTarget();
      if (target == null || !(target instanceof Player)) {
         return;
      }

      Player player = (Player)target;

      PlayerData playerData2 = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player));
      if (playerData2 == null) {
         return;
      }

      boolean var56 = ((deltaYaw > 2.75F && deltaPitch == 0.0F && Math.abs(pitch) < 65.0F && distance > 1.0)
         && (playerData2.getPositionProcessor().getDeltaXZ() > 0.03));

      if (!(var56)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue2, ("deltaYaw=" + deltaYaw + " deltaPitch=" + deltaPitch));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
