package me.frep.vulcan.spigot.check.impl.player.scaffold;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.data.processor.ClickProcessor;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.event.Event;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;

@CheckInfo(name = "Scaffold", type = 'A', complexType = "Interact", description = "Interacted with the bottom of block.")
public class ScaffoldA extends AbstractCheck {
   private static final String b = "block=";

   public ScaffoldA(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long var2) {
   }

   @Override
   public void handleBukkitEvent(long xorInput, Event event2) {
      long xorValue = xorInput ^ 121939903802382L;
      long xorValue2 = xorInput ^ 36006186289855L;
      if (!(event2 instanceof PlayerInteractEvent)) { return; }

      PlayerInteractEvent playerInteractEvent = (PlayerInteractEvent)event2;
      if (!(playerInteractEvent.getAction().equals(Action.RIGHT_CLICK_BLOCK))) { return; }

      long currentTimeMillis2 = System.currentTimeMillis();

      ClickProcessor clickProcessor = this.data.getClickProcessor();

      if (currentTimeMillis2 - clickProcessor.method_ebc1f8cbde92() < 10000L || this.data.getPlayer() == null) {
         return;
      }

      Block block2 = this.data.getPlayer().getLocation().subtract(0.0, 1.0, 0.0).getBlock();

      boolean var19 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.TELEPORT, ExemptType.SERVER_POSITION});
      boolean var31 = ((playerInteractEvent.getClickedBlock() != null
         && playerInteractEvent.getClickedBlock().equals(block2)
         && playerInteractEvent.getBlockFace() == BlockFace.DOWN
         && playerInteractEvent.getClickedBlock().getType().isSolid())
         && this.data.getPlayer().getItemInHand().getType().isSolid());

      boolean var20 = var31;
      if (var20 && !var19) {
         this.fail((Long)xorValue2, ("block=" + playerInteractEvent.getClickedBlock().getType()));
      }
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
