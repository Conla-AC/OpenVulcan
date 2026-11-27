package me.frep.vulcan.spigot.check.impl.player.fastplace;

import com.github.retrooper.packetevents.event.PacketEvent;
import java.util.HashMap;
import java.util.Map;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.util.BlockUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.Material;
import org.bukkit.event.Event;
import org.bukkit.event.block.BlockPlaceEvent;

@CheckInfo(name = "Fast Place", type = 'A', complexType = "Delay", description = "Placing blocks too quickly.")
public class FastPlaceA extends AbstractCheck {
   private final Map<Integer, Long> placed;
   private int blocksPlaced;
   private static boolean Vulcan_j = true;
   private static final long b = 59056333265288L;

   public FastPlaceA(PlayerData playerData) {
      super(playerData);

      this.placed = new HashMap<>();
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long var2) {
   }

   @Override
   public void handleBukkitEvent(long xorInput, Event event2) {
      long xorValue = xorInput ^ 121939903802382L;
      long xorValue2 = xorInput ^ 36006186289855L;
      if (!(event2 instanceof BlockPlaceEvent)) { return; }

      BlockPlaceEvent blockPlaceEvent = (BlockPlaceEvent)event2;

      if (this.data.getPlayer() == null) {
         return;
      }

      final java.lang.Long var19Arg0 = xorValue;
      final me.frep.vulcan.spigot.exempt.type.ExemptType[] exemptTypeArray = new ExemptType[]{ExemptType.CANCELLED_BREAK, ExemptType.VEHICLE};
      boolean var17 = this.isAnyExempt(var19Arg0, exemptTypeArray) || blockPlaceEvent.isCancelled();

      if (this.data.getPlayer().getItemInHand().getType().toString().contains("HOE")
         || ServerUtil.isHigherThan1_9()
         && this.data.getPlayer().getInventory().getItemInOffHand().getType().toString().contains("HOE")
         || var17 || BlockUtil.isScaffolding(blockPlaceEvent.getBlock().getType())
         || BlockUtil.isSculkMaterial((org.bukkit.Material)(blockPlaceEvent.getBlock().getType()))) {
         return;
      }

      this.blocksPlaced++;
      this.placed.put(this.blocksPlaced, System.currentTimeMillis());
      if (System.currentTimeMillis() - (Long)this.placed.get(1) <= 1000L) { return; }

      if (this.placed.size() > Config.FASTPLACE_A_MAX_BLOCKS) {
         this.fail((Long)xorValue2, ("amount=" + this.placed.size()));
      }

      this.placed.clear();
      this.blocksPlaced = 0;
   }

   public static void setFastPlaceAControlState(boolean var0) {
      Vulcan_j = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_18e2c02f4968(boolean var0) {
      setFastPlaceAControlState(var0);
   }

   public static boolean getFastPlaceAControlState() {
      return Vulcan_j;
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_1cd53a127ce9() {
      return getFastPlaceAControlState();
   }

   public static boolean method_5178f756ca01() {
      return false;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
