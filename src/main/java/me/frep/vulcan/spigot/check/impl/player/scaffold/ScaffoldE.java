package me.frep.vulcan.spigot.check.impl.player.scaffold;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.PlayerUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.event.Event;
import org.bukkit.event.block.BlockPlaceEvent;

@CheckInfo(name = "Scaffold", type = 'E', complexType = "Rotations [2]", experimental = false, description = "Invalid rotations.")
public class ScaffoldE extends AbstractCheck {
   private long lastPlace;
   private long delay;
   private boolean bridging;
   private int placeTicks;

   public ScaffoldE(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 40146742852912L;
      long xorValue2 = xorInput ^ 5100603201526L;

      final java.lang.Long var18Arg1 = xorValue2;
      if ((((!(this.isMovementEvent(packetEvent, var18Arg1)) || !(++this.placeTicks < 3)) || !(this.bridging)) || !(this.delay < 400L))) { return; }

      float deltaPitch = this.data.getRotationProcessor().getDeltaPitch();

      float deltaYaw = this.data.getRotationProcessor().getDeltaYaw();
      if ((!(deltaPitch > 8.0F) || !(deltaYaw > 100.0F))) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue, ("deltaYaw=" + deltaYaw + " deltaPitch=" + deltaPitch));
         } }
   }

   @Override
   public void handleBukkitEvent(long xorInput2, Event event2) {
      long xorValue3 = xorInput2 ^ 85886579249036L;
      if (!(event2 instanceof BlockPlaceEvent)) { return; }

      BlockPlaceEvent blockPlaceEvent = (BlockPlaceEvent)event2;
      if (blockPlaceEvent.isCancelled()) {
         return;
      }

      final java.lang.Long var15Arg1 = xorValue3;
      this.bridging = PlayerUtil.isBridging(blockPlaceEvent, var15Arg1);
      this.delay = System.currentTimeMillis() - this.lastPlace;
      this.placeTicks = 0;
      this.lastPlace = System.currentTimeMillis();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
