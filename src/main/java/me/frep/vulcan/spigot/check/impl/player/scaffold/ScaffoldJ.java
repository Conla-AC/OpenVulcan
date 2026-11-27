package me.frep.vulcan.spigot.check.impl.player.scaffold;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.util.MathUtil;
import org.bukkit.event.Event;
import org.bukkit.event.block.BlockPlaceEvent;

@CheckInfo(name = "Scaffold", type = 'J', complexType = "Acceleration [2]", experimental = false, description = "Invalid pitch change.")
public class ScaffoldJ extends AbstractCheck {
   public ScaffoldJ(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long var2) {
   }

   @Override
   public void handleBukkitEvent(long xorInput, Event event2) {
      long xorValue = xorInput ^ 36006186289855L;
      long xorValue2 = xorInput ^ 61243543263430L;
      if ((!(event2 instanceof BlockPlaceEvent) || !(this.data.getActionProcessor().isBridging()))) { return; }

      double acceleration = this.data.getPositionProcessor().getAcceleration();

      float deltaPitch = this.data.getRotationProcessor().getDeltaPitch();
      final java.lang.Double acceleration2 = acceleration;
      final java.lang.Long var26Arg1 = xorValue2;

      if ((MathUtil.isExponentiallySmall((Number)((java.lang.Object) acceleration2), var26Arg1) && deltaPitch > 18.0F)) {
         this.fail((Long)xorValue, ("acceleration=" + acceleration + " deltaPitch=" + deltaPitch));
      }
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
