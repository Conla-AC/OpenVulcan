package me.frep.vulcan.spigot.check.impl.player.ghosthand;

import com.github.retrooper.packetevents.event.PacketEvent;
import java.util.ArrayList;
import me.frep.vulcan.spigot.util.BlockUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.Material;
import org.bukkit.block.BlockFace;
import org.bukkit.event.Event;
import org.bukkit.event.block.BlockBreakEvent;

@CheckInfo(name = "Ghost Hand", type = 'A', complexType = "Bed", description = "Invalid bed break.")
public class GhostHandA extends AbstractCheck {
   private static AbstractCheck[] Vulcan_z = new AbstractCheck[4];
   private static final String[] b = new String[]{" blocks=", "direction=", "direction=", " blocks=", "BEDROCK", "BED", "BED"};

   public GhostHandA(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long var2) {
   }

   @Override
   public void handleBukkitEvent(long xorInput, Event event2) {
      long xorValue = xorInput ^ 36006186289855L;
      getGhostHandAControlState();
      if (event2 instanceof BlockBreakEvent) {
         BlockBreakEvent blockBreakEvent = (BlockBreakEvent)event2;
         if (blockBreakEvent.getBlock().getType().toString().contains("BED") && !blockBreakEvent.getBlock().getType().toString().equalsIgnoreCase("BEDROCK")) {
            BlockFace blockFace = null;

            if (this.data.getPositionProcessor().getY() < blockBreakEvent.getBlock().getY()) {
               return;
            }

            String var35 = blockBreakEvent.getBlock().getLocation().add(0.0, 0.0, 1.0).getBlock().getType().toString();

            if (var35.contains("BED")) {
               blockFace = BlockFace.SOUTH;
            }

            if (blockBreakEvent.getBlock().getLocation().add(-1.0, 0.0, 0.0).getBlock().getType().toString().contains("BED")) {
               blockFace = BlockFace.WEST;
            }

            String var36 = blockBreakEvent.getBlock().getLocation().add(0.0, 0.0, -1.0).getBlock().getType().toString();

            if (var36.contains("BED")) {
               blockFace = BlockFace.NORTH;
            }

            String var37 = blockBreakEvent.getBlock().getLocation().add(1.0, 0.0, 0.0).getBlock().getType().toString();

            if (var37.contains("BED")) {
               blockFace = BlockFace.EAST;
            }

            if (blockFace == null) {
               return;
            }

            ArrayList arrayList = new ArrayList();

            // Preserve original synthetic switch-table initialization order.
            final int[] enumSwitchInitialization44_2 = GhostHandA$1.Vulcan_q;
            switch (blockFace) {
               case SOUTH:
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(0.0, -1.0, 0.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(0.0, -1.0, 1.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(0.0, 0.0, -1.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(-1.0, 0.0, 0.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(1.0, 0.0, 0.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(-1.0, 0.0, 1.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(1.0, 0.0, 1.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(0.0, 0.0, 2.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(0.0, 1.0, 0.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(0.0, 1.0, 1.0).getBlock().getType());
               boolean var17 = arrayList.stream().allMatch(((java.util.function.Predicate<org.bukkit.Material>) (Material::isSolid))) && arrayList.stream().allMatch(((java.util.function.Predicate<org.bukkit.Material>) (Material::isOccluding)));
               arrayList.remove(0);
               arrayList.remove(0);
               boolean var18 = arrayList.stream().allMatch(((java.util.function.Predicate<org.bukkit.Material>) (BlockUtil::isSolidGlass)));
               if (var17 || var18) {
                  this.fail((Long)xorValue, ("direction=" + blockFace + " blocks=" + arrayList));
                  if (Config.GHOSTHAND_A_CANCEL) {
                     blockBreakEvent.setCancelled(true);
                  }
               }
               break;
               case NORTH:
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(0.0, -1.0, 0.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(0.0, -1.0, -1.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(0.0, 0.0, 1.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(-1.0, 0.0, 0.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(1.0, 0.0, 0.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(-1.0, 0.0, -1.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(1.0, 0.0, -1.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(0.0, 0.0, -2.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(0.0, 1.0, 0.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(0.0, 1.0, -1.0).getBlock().getType());
               boolean var19 = arrayList.stream().allMatch(((java.util.function.Predicate<org.bukkit.Material>) (Material::isSolid))) && arrayList.stream().allMatch(((java.util.function.Predicate<org.bukkit.Material>) (Material::isOccluding)));
               arrayList.remove(0);
               arrayList.remove(0);
               boolean var20 = arrayList.stream().allMatch(((java.util.function.Predicate<org.bukkit.Material>) (BlockUtil::isSolidGlass)));
               if (var19 || var20) {
                  this.fail((Long)xorValue, ("direction=" + blockFace + " blocks=" + arrayList));
                  if (Config.GHOSTHAND_A_CANCEL) {
                     blockBreakEvent.setCancelled(true);
                  }
               }
               break;
               case EAST:
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(0.0, -1.0, 0.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(1.0, -1.0, 0.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(-1.0, 0.0, 0.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(0.0, 0.0, 1.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(0.0, 0.0, -1.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(1.0, 0.0, 1.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(1.0, 0.0, -1.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(2.0, 0.0, 0.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(0.0, 1.0, 0.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(1.0, 1.0, 0.0).getBlock().getType());
               boolean var21 = arrayList.stream().allMatch(((java.util.function.Predicate<org.bukkit.Material>) (Material::isSolid))) && arrayList.stream().allMatch(((java.util.function.Predicate<org.bukkit.Material>) (Material::isOccluding)));
               arrayList.remove(0);
               arrayList.remove(0);
               boolean var22 = arrayList.stream().allMatch(((java.util.function.Predicate<org.bukkit.Material>) (BlockUtil::isSolidGlass)));
               if (var21 || var22) {
                  this.fail((Long)xorValue, ("direction=" + blockFace + " blocks=" + arrayList));
                  if (Config.GHOSTHAND_A_CANCEL) {
                     blockBreakEvent.setCancelled(true);
                  }
               }
               break;
               case WEST:
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(0.0, -1.0, 0.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(-1.0, -1.0, 0.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(1.0, 0.0, 0.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(0.0, 0.0, 1.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(0.0, 0.0, -1.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(-1.0, 0.0, 1.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(-1.0, 0.0, -1.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(-2.0, 0.0, 0.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(0.0, 1.0, 0.0).getBlock().getType());
               arrayList.add(blockBreakEvent.getBlock().getLocation().add(-1.0, 1.0, 0.0).getBlock().getType());
               boolean var23 = arrayList.stream().allMatch(((java.util.function.Predicate<org.bukkit.Material>) (Material::isSolid))) && arrayList.stream().allMatch(((java.util.function.Predicate<org.bukkit.Material>) (Material::isOccluding)));
               arrayList.remove(0);
               arrayList.remove(0);
               boolean var24 = arrayList.stream().allMatch(((java.util.function.Predicate<org.bukkit.Material>) (BlockUtil::isSolidGlass)));
               if (var23 || var24) {
                  this.fail((Long)xorValue, ("direction=" + blockFace + " blocks=" + arrayList));
                  if (Config.GHOSTHAND_A_CANCEL) {
                     blockBreakEvent.setCancelled(true);
                  }
               }
            }
         }
      }
   }

   public static void setGhostHandAControlState(AbstractCheck[] abstractCheckArray) {
      Vulcan_z = abstractCheckArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_d3b21a2f9510(AbstractCheck[] abstractCheckArray) {
      setGhostHandAControlState(abstractCheckArray);
   }

   public static AbstractCheck[] getGhostHandAControlState() {
      return Vulcan_z;
   }

   // Legacy entry retained for reflective and external callers.
   public static AbstractCheck[] method_1a4c87b84f49() {
      return getGhostHandAControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
