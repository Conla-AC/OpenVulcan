package me.frep.vulcan.spigot.check.impl.player.scaffold;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.PlayerUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import me.frep.vulcan.spigot.util.MathUtil;
import org.bukkit.event.Event;
import org.bukkit.event.block.BlockPlaceEvent;

@CheckInfo(name = "Scaffold", type = 'D', complexType = "Rotations", experimental = false, description = "Invalid rotations.")
public class ScaffoldD extends AbstractCheck {
   private long lastPlace;
   private long delay;
   private boolean bridging;
   private int placeTicks;

   public ScaffoldD(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 117490626550657L;
      long xorValue2 = xorInput ^ 58828348368762L;
      long xorValue3 = xorInput ^ 120988089379106L;
      long xorValue4 = xorInput ^ 40146742852912L;

      final java.lang.Long var29Arg1 = xorValue3;
      if ((((!(this.isRotationEvent(packetEvent, var29Arg1)) || !(++this.placeTicks < 6)) || !(this.bridging)) || !(this.delay < 400L))) { return; }

      float lastDeltaPitch = this.data.getRotationProcessor().getLastDeltaPitch();

      float deltaPitch = this.data.getRotationProcessor().getDeltaPitch();
      long var22 = (long)(MathUtil.EXPANDER * deltaPitch);
      long var24 = (long)(MathUtil.EXPANDER * lastDeltaPitch);

      final java.lang.Long var10004Arg2 = xorValue2;
      java.lang.Long var10004Arg1 = var24;
      java.lang.Long var10004Arg0 = var22;

      long var26 = MathUtil.method_a9e757888658(var10004Arg0, var10004Arg1, var10004Arg2);

      boolean var46 = (this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.CINEMATIC}) || this.data.getActionProcessor().method_e212465aa809());

      boolean var28 = var46;
      if ((((!(var26 < 131072L) || !(var26 > 0L)) || !(deltaPitch > 0.5)) || var28)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue4, ("rotation=" + var26 / 100L + " dp=" + deltaPitch));
         } }
   }

   @Override
   public void handleBukkitEvent(long xorInput2, Event event2) {
      long xorValue5 = xorInput2 ^ 85886579249036L;
      if (!(event2 instanceof BlockPlaceEvent)) { return; }

      BlockPlaceEvent blockPlaceEvent = (BlockPlaceEvent)event2;
      if (blockPlaceEvent.isCancelled()) {
         return;
      }

      final java.lang.Long var15Arg1 = xorValue5;
      this.bridging = PlayerUtil.isBridging(blockPlaceEvent, var15Arg1);
      this.delay = System.currentTimeMillis() - this.lastPlace;
      this.placeTicks = 0;
      this.lastPlace = System.currentTimeMillis();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
