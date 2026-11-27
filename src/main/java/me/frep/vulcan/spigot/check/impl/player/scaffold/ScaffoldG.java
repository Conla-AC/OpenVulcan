package me.frep.vulcan.spigot.check.impl.player.scaffold;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.PlayerUtil;
import me.frep.vulcan.spigot.util.BlockUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.block.Block;
import org.bukkit.event.Event;
import org.bukkit.event.block.BlockPlaceEvent;

@CheckInfo(name = "Scaffold", type = 'G', complexType = "Speed", experimental = false, description = "Bridging too quickly.")
public class ScaffoldG extends AbstractCheck {
   private long lastPlace;

   public ScaffoldG(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long var2) {
   }

   @Override
   public void handleBukkitEvent(long xorInput, Event event2) {
      long xorValue = xorInput ^ 121939903802382L;
      long xorValue2 = xorInput ^ 36006186289855L;
      long xorValue3 = xorInput ^ 85886579249036L;
      if (!(event2 instanceof BlockPlaceEvent)) { return; }

      BlockPlaceEvent blockPlaceEvent = (BlockPlaceEvent)event2;
      if (blockPlaceEvent.isCancelled() || BlockUtil.isSlab(blockPlaceEvent.getBlock().getType())
         || this.data.getActionProcessor().method_e212465aa809()
         || this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.SLAB})
         || !(PlayerUtil.isBridging(blockPlaceEvent, (Long)xorValue3))) {
         return;
      }

      long var20 = System.currentTimeMillis() - this.lastPlace;

      float movementAngle = this.data.getRotationProcessor().getMovementAngle();

      double acceleration = this.data.getPositionProcessor().getAcceleration();

      boolean var25 = BlockUtil.isScaffoldingBlock((org.bukkit.block.Block)(blockPlaceEvent.getBlock()));
      boolean var26 = acceleration < 0.001 && acceleration > 0.0 && var20 < 300L && movementAngle < 2.0F;
      if ((!(var26) || var25)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue2, ("angle=" + movementAngle + " delay=" + var20 + " acceleration=" + acceleration));
         } }

      this.lastPlace = System.currentTimeMillis();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
