package me.frep.vulcan.spigot.check.impl.combat.aim;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.exempt.ExemptProcessor;
import me.frep.vulcan.spigot.Vulcan;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;

@CheckInfo(name = "Aim", type = 'F', complexType = "Straight", description = "Invalid yaw change.")
public class AimF extends AbstractCheck {
   public AimF(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 120988089379106L;
      long xorValue2 = xorInput ^ 115065966524403L;
      long xorValue3 = xorInput ^ 40146742852912L;
      long xorValue4 = xorInput ^ 18125915273048L;

      if (!(this.isRotationEvent(packetEvent, (Long)xorValue))) { return; }

      final java.lang.Integer var10004Arg1 = 3;
      java.lang.Long var10004Arg0 = xorValue4;

      if (!(this.attacking(var10004Arg0, var10004Arg1))) { return; }

      float deltaYaw = this.data.getRotationProcessor().getDeltaYaw();

      float deltaPitch = this.data.getRotationProcessor().getDeltaPitch();

      float pitch = this.data.getRotationProcessor().getPitch();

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

      ExemptProcessor exemptProcessor = playerData2.getExemptProcessor();
      ExemptType exemptType = ExemptType.VEHICLE;

      boolean var28 = exemptProcessor.isExempt((Long)xorValue2, exemptType);
      boolean var62 = ((deltaPitch == 0.0F && deltaYaw > 1.825F && Math.abs(pitch) < 60.0F && distance > 1.0)
         && (playerData2.getPositionProcessor().getDeltaXZ() > 0.03));

      boolean var29 = var62;
      if ((!(var29) || var28)) {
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
