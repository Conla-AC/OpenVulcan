package me.frep.vulcan.spigot.check.impl.player.airplace;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.BlockUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.Material;
import org.bukkit.event.Event;
import org.bukkit.event.block.BlockPlaceEvent;

@CheckInfo(name = "Air Place", type = 'A', complexType = "Invalid", description = "Invalid block placement.")
public class AirPlaceA extends AbstractCheck {
   private static String Vulcan__ = "WEdeFc";
   private static final String d = "block= ";

   public AirPlaceA(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long var2) {
   }

   @Override
   public void handleBukkitEvent(long xorInput, Event event2) {
      long xorValue = xorInput ^ 121939903802382L;
      long xorValue2 = xorInput ^ 24982035599289L;
      long xorValue3 = xorInput ^ 36006186289855L;
      long xorValue4 = xorInput ^ 133833465152954L;
      if (!(event2 instanceof BlockPlaceEvent)) { return; }

      BlockPlaceEvent blockPlaceEvent = (BlockPlaceEvent)event2;

      boolean var21 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.SPECTATOR, ExemptType.CANCELLED_PLACE, ExemptType.BLOCK_BREAK});
      if (blockPlaceEvent.isCancelled() || var21 || BlockUtil.isSlab(blockPlaceEvent.getBlock().getType())
         || BlockUtil.isSand((Long)xorValue4, blockPlaceEvent.getBlock().getType())
         || BlockUtil.isGravel(blockPlaceEvent.getBlock().getType())
         || BlockUtil.isAnvil((Long)xorValue2, blockPlaceEvent.getBlock().getType())
         || BlockUtil.isTnt((org.bukkit.Material)(blockPlaceEvent.getBlock().getType()))
         || BlockUtil.isPath(blockPlaceEvent.getBlock().getType())
         || BlockUtil.isTnt((org.bukkit.Material)(blockPlaceEvent.getBlock().getType()))
         || BlockUtil.isRespawnAnchorMaterial((org.bukkit.Material)(blockPlaceEvent.getBlock().getType()))
         || BlockUtil.isStripped(blockPlaceEvent.getBlock().getType())
         || BlockUtil.isFarmland((org.bukkit.Material)(blockPlaceEvent.getBlock().getType()))) {
         return;
      }

      if (blockPlaceEvent.getBlockAgainst().getX() == blockPlaceEvent.getBlock().getX()
         && blockPlaceEvent.getBlockAgainst().getY() == blockPlaceEvent.getBlock().getY()
         && blockPlaceEvent.getBlockAgainst().getZ() == blockPlaceEvent.getBlock().getZ()
         && BlockUtil.isAir(blockPlaceEvent.getBlock().getLocation().add(0.0, 1.0, 0.0).getBlock().getType())
         && BlockUtil.isAir(blockPlaceEvent.getBlock().getLocation().add(0.0, -1.0, 0.0).getBlock().getType())
         && BlockUtil.isAir(blockPlaceEvent.getBlock().getLocation().add(1.0, 0.0, 0.0).getBlock().getType())
         && BlockUtil.isAir(blockPlaceEvent.getBlock().getLocation().add(-1.0, 0.0, 0.0).getBlock().getType())
         && BlockUtil.isAir(blockPlaceEvent.getBlock().getLocation().add(0.0, 0.0, 1.0).getBlock().getType())
         && BlockUtil.isAir(blockPlaceEvent.getBlock().getLocation().add(0.0, 0.0, -1.0).getBlock().getType())) {
         this.fail((Long)xorValue3, ("block= " + blockPlaceEvent.getBlock().getType()));
      }
   }

   public static void setAirPlaceAControlState(String var0) {
      Vulcan__ = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_1b68f4ea2e37(String var0) {
      setAirPlaceAControlState(var0);
   }

   public static String getAirPlaceAControlState() {
      return Vulcan__;
   }

   // Legacy entry retained for reflective and external callers.
   public static String method_dcadd3cb8b69() {
      return getAirPlaceAControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
