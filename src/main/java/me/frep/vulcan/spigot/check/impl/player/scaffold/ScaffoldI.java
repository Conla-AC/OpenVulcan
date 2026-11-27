package me.frep.vulcan.spigot.check.impl.player.scaffold;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.event.Event;
import org.bukkit.event.block.BlockPlaceEvent;

@CheckInfo(name = "Scaffold", type = 'I', complexType = "Acceleration", description = "Invalid acceleration.")
public class ScaffoldI extends AbstractCheck {
   public ScaffoldI(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long var2) {
   }

   @Override
   public void handleBukkitEvent(long xorInput, Event event2) {
      long xorValue = xorInput ^ 36006186289855L;
      if (!(event2 instanceof BlockPlaceEvent) || ((BlockPlaceEvent)event2).isCancelled()
         || !(this.data.getActionProcessor().isBridging())) { return; }

      double acceleration = this.data.getPositionProcessor().getAcceleration();

      float deltaPitch = this.data.getRotationProcessor().getDeltaPitch();

      float deltaYaw = this.data.getRotationProcessor().getDeltaYaw();

      if ((acceleration < 0.01 && deltaYaw > 150.0F && deltaPitch > 10.0F)) {
         this.fail((Long)xorValue, ("acceleration=" + acceleration + " deltaYaw=" + deltaYaw + " deltaPitch=" + deltaPitch));
      }
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
