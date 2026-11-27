package me.frep.vulcan.spigot.check.impl.player.scaffold;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.PlayerUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;
import org.bukkit.event.block.BlockPlaceEvent;

@CheckInfo(name = "Scaffold", type = 'H', complexType = "Rotations [3]", experimental = false, description = "Invalid rotations.")
public class ScaffoldH extends AbstractCheck {
   private long lastPlace;
   private long delay;
   private boolean bridging;
   private int placeTicks;

   public ScaffoldH(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 120988089379106L;
      long xorValue3 = xorInput ^ 40146742852912L;

      final java.lang.Long var25Arg1 = xorValue2;
      if ((((!(this.isRotationEvent(packetEvent, var25Arg1)) || !(++this.placeTicks < 5)) || !(this.bridging)) || !(this.delay < 400L))) { return; }

      double finalSensitivity = this.data.getRotationProcessor().getFinalSensitivity();

      float deltaPitch = this.data.getRotationProcessor().getDeltaPitch();
      boolean var21 = finalSensitivity < -2.0 || finalSensitivity > 200.0 && deltaPitch > 0.55F;

      double deltaXZ = this.data.getPositionProcessor().getDeltaXZ();

      boolean var45 = (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.CINEMATIC}) || this.data.getActionProcessor().method_e212465aa809());

      boolean var24 = var45;
      if (((!(var21) || var24) || !(deltaXZ > 0.25))) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("final=" + finalSensitivity + " dp=" + deltaPitch));
         } }
   }

   @Override
   public void handleBukkitEvent(long xorInput2, Event event2) {
      long xorValue4 = xorInput2 ^ 85886579249036L;
      if (!(event2 instanceof BlockPlaceEvent)) { return; }

      BlockPlaceEvent blockPlaceEvent = (BlockPlaceEvent)event2;
      if (blockPlaceEvent.isCancelled()) {
         return;
      }

      final java.lang.Long var15Arg1 = xorValue4;
      this.bridging = PlayerUtil.isBridging(blockPlaceEvent, var15Arg1);
      this.delay = System.currentTimeMillis() - this.lastPlace;
      this.placeTicks = 0;
      this.lastPlace = System.currentTimeMillis();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
