package me.frep.vulcan.spigot.check.impl.combat.killaura;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;

@CheckInfo(name = "Kill Aura", type = 'C', complexType = "Head Snap", experimental = false, description = "Invalid acceleration.")
public class KillAuraC extends AbstractCheck {
   public KillAuraC(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 75826602220648L;
      long xorValue2 = xorInput ^ 40146742852912L;
      KillAuraL.getKillAuraLControlState();

      if ((!(this.isPositionEvent((Long)xorValue, packetEvent)) || !(this.hitTicks() < 3))) { return; }

      double acceleration = this.data.getPositionProcessor().getAcceleration();

      double deltaXZ = this.data.getPositionProcessor().getDeltaXZ();

      float deltaYaw = this.data.getRotationProcessor().getDeltaYaw();

      float deltaPitch = this.data.getRotationProcessor().getDeltaPitch();

      boolean var22 = this.data.getCombatProcessor().getTarget() instanceof Player;

      if (((((!(acceleration < 0.001) || !(deltaYaw > 10.0F)) || !(deltaPitch > 26.5)) || !(var22)) || !(deltaXZ > 0.0))) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue2, ("accel=" + acceleration + " deltaYaw=" + deltaYaw));
         } }
   }

   @Override
   public void handleBukkitEvent(long var1, Event event2) {
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
