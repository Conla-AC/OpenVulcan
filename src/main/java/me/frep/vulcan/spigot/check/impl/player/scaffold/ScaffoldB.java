package me.frep.vulcan.spigot.check.impl.player.scaffold;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.BlockUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.Material;
import org.bukkit.block.BlockFace;
import org.bukkit.event.Event;
import org.bukkit.event.block.BlockPlaceEvent;

@CheckInfo(name = "Scaffold", type = 'B', complexType = "Interact", experimental = false, description = "Invalid interact.")
public class ScaffoldB extends AbstractCheck {
   private long lastPlace;

   public ScaffoldB(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long var2) {
   }

   @Override
   public void handleBukkitEvent(long xorInput, Event event2) {
      long xorValue = xorInput ^ 121939903802382L;
      long xorValue2 = xorInput ^ 21288281529262L;
      long xorValue3 = xorInput ^ 36006186289855L;
      long xorValue4 = xorInput ^ 121090834446582L;
      long xorValue5 = xorInput ^ 34155558080506L;
      if (!(event2 instanceof BlockPlaceEvent)) { return; }

      BlockPlaceEvent blockPlaceEvent = (BlockPlaceEvent)event2;
      if (blockPlaceEvent.isCancelled()
         || this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.CANCELLED_PLACE})) {
         return;
      }

      long var23 = System.currentTimeMillis() - this.lastPlace;
      BlockFace blockFace = blockPlaceEvent.getBlockAgainst().getFace(blockPlaceEvent.getBlock());

      boolean var10000 = (((BlockUtil.isTurtleEgg(blockPlaceEvent.getBlock(), (Long)xorValue4) || BlockUtil.isSlab(blockPlaceEvent.getBlock(), (Long)xorValue5)) || BlockUtil.isTnt((org.bukkit.Material)(blockPlaceEvent.getBlock().getType()))) || BlockUtil.isConcretePowder((long)((Long)xorValue2), (org.bukkit.Material)(blockPlaceEvent.getBlock().getType())));

      boolean var26 = var10000;

      boolean var27 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.LIQUID, ExemptType.CREATIVE, ExemptType.FLIGHT, ExemptType.TURTLE_EGG, ExemptType.SLAB});

      boolean var28 = this.data.getActionProcessor().isBridging() && blockFace == BlockFace.SELF && var23 < 300L;
      if (((!(var28) || var27) || var26)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("delay=" + var23 + " face=" + blockFace.toString().toLowerCase()));
         } }

      this.lastPlace = System.currentTimeMillis();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
