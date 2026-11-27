package me.frep.vulcan.spigot.check.impl.player.scaffold;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.event.PacketReceiveEvent;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientEntityAction;
import com.github.retrooper.packetevents.wrapper.play.client.WrapperPlayClientEntityAction.Action;
import java.util.HashMap;
import java.util.Map;
import me.frep.vulcan.spigot.util.PlayerUtil;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.util.BlockUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.event.Event;
import org.bukkit.event.block.BlockPlaceEvent;

@CheckInfo(name = "Scaffold", type = 'K', complexType = "Limit", description = "Bridging too quickly.")
public class ScaffoldK extends AbstractCheck {
   private int lastSneak;
   private final Map<Integer, Long> placed;
   private int blocksPlaced;
   private static final long b = 102369417644011L;
   private static final String d = "amount=";

   public ScaffoldK(PlayerData playerData) {
      super(playerData);

      this.placed = new HashMap<>();
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long xorInput) {
      long xorValue = xorInput ^ 63832412935191L;

      if (!(this.isEntityActionEvent((Long)xorValue, packetEvent))) { return; }

      WrapperPlayClientEntityAction wrapperPlayClientEntityAction = new WrapperPlayClientEntityAction((PacketReceiveEvent)packetEvent);
      if (wrapperPlayClientEntityAction.getAction() == Action.START_SNEAKING || wrapperPlayClientEntityAction.getAction() == Action.STOP_SNEAKING) {
         this.lastSneak = this.getCurrentTick();
      }
   }

   @Override
   public void handleBukkitEvent(long xorInput2, Event event2) {
      long xorValue2 = xorInput2 ^ 121939903802382L;
      long xorValue3 = xorInput2 ^ 36006186289855L;
      long xorValue4 = xorInput2 ^ 85886579249036L;
      if (!(event2 instanceof BlockPlaceEvent)) { return; }

      BlockPlaceEvent blockPlaceEvent = (BlockPlaceEvent)event2;
      if (blockPlaceEvent.isCancelled() || BlockUtil.isSlab(blockPlaceEvent.getBlock().getType())
         || this.isAnyExempt((Long)xorValue2, new ExemptType[]{ExemptType.SLAB})
         || ServerUtil.isHigherThan1_19()
         && this.data.getActionProcessor().method_e212465aa809()
         || !(PlayerUtil.isBridging(blockPlaceEvent, (Long)xorValue4)) || !(this.getCurrentTick() - this.lastSneak > 20)) {
         return;
      }

      this.blocksPlaced++;
      this.placed.put(this.blocksPlaced, System.currentTimeMillis());
      if (System.currentTimeMillis() - (Long)this.placed.get(1) <= 1000L) { return; }

      int placedSize = this.placed.size();
      if (placedSize < Config.SCAFFOLD_K_MAX_BLOCKS) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            this.fail((Long)xorValue3, ("amount=" + placedSize));
         } }

      this.placed.clear();
      this.blocksPlaced = 0;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
