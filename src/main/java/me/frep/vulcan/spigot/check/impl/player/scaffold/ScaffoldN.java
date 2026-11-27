package me.frep.vulcan.spigot.check.impl.player.scaffold;

import com.github.retrooper.packetevents.event.PacketEvent;
import java.util.ArrayList;
import java.util.List;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.data.processor.PositionProcessor;
import me.frep.vulcan.spigot.util.BlockUtil;
import me.frep.vulcan.spigot.util.ray.RayTrace;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.data.processor.RotationProcessor;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import me.frep.vulcan.spigot.util.MathUtil;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.event.Event;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.util.Vector;

@CheckInfo(name = "Scaffold", type = 'N', complexType = "Expand", description = "Invalid block face.", experimental = true)
public class ScaffoldN extends AbstractCheck {
   private List<Block> lastPlace = new ArrayList<>();
   private static int Vulcan_v = 71;
   private static final long b = 96694500349849L;

   public ScaffoldN(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long var2) {
   }

   @Override
   public void handleBukkitEvent(long xorInput, Event event2) {
      long xorValue = xorInput ^ 121939903802382L;
      long xorValue2 = xorInput ^ 58190803365504L;
      long xorValue3 = xorInput ^ 4025637059953L;
      long xorValue4 = xorInput ^ 36006186289855L;
      if (!(event2 instanceof BlockPlaceEvent)) { return; }

      BlockPlaceEvent blockPlaceEvent = (BlockPlaceEvent)event2;
      if (blockPlaceEvent.isCancelled()
         || BlockUtil.isScaffolding(blockPlaceEvent.getBlock().getType()) || BlockUtil.isSlab(blockPlaceEvent.getBlock().getType())
         || BlockUtil.isStairMaterial((org.bukkit.Material)(blockPlaceEvent.getBlock().getType()))) {
         return;
      }

      Block block2 = blockPlaceEvent.getBlock();
      if (this.lastPlace.contains(blockPlaceEvent.getBlockAgainst())) {
         double var10000 = blockPlaceEvent.getBlockPlaced().getY();

         PositionProcessor positionProcessor = this.data.getPositionProcessor();

         boolean var22 = var10000 < positionProcessor.getY();
         BlockFace blockFace = blockPlaceEvent.getBlockAgainst().getFace(blockPlaceEvent.getBlock());

         Material material;
         if (ServerUtil.isHigherThan1_13()) {
            material = this.data.getPositionProcessor().getBlockBelow2Modern();
         } else {
            material = this.data.getPositionProcessor().getBlockBelow2();
         }

         if (material == null || blockFace == null
            || blockFace == BlockFace.DOWN || blockFace == BlockFace.UP || blockFace == BlockFace.SELF) {
            return;
         }

         double var25 = Math.abs(this.data.getPositionProcessor().getX() - blockPlaceEvent.getBlockPlaced().getX());

         double var27 = Math.abs(this.data.getPositionProcessor().getZ() - blockPlaceEvent.getBlockPlaced().getZ());

         final java.lang.Double var10003Arg1 = var27;
         java.lang.Double var10003Arg0 = var25;

         double var29 = MathUtil.hypot(var10003Arg0, var10003Arg1);
         int blockX = blockPlaceEvent.getBlock().getLocation().getBlockX();
         int blockZ = blockPlaceEvent.getBlock().getLocation().getBlockZ();

         int blockX2 = this.data.getPositionProcessor().getBlockX();

         int blockZ2 = this.data.getPositionProcessor().getBlockZ();
         boolean var35 = blockX == blockX2 || blockZ == blockZ2;
         boolean var36 = BlockUtil.isAir(material) && var22 && var29 > 1.85 && var35;

         boolean var37 = this.isAnyExempt((Long)xorValue, new ExemptType[]{ExemptType.FLIGHT, ExemptType.CREATIVE});
         if (var36 && !var37) {
            if (this.data.getPlayer() == null) {
               return;
            }

            Vector vector = this.data.getPlayer().getLocation().toVector();

            float yaw = this.data.getRotationProcessor().getYaw();

            RotationProcessor rotationProcessor = this.data.getRotationProcessor();

            final java.lang.Float pitch = rotationProcessor.getPitch();
            java.lang.Float yaw2 = yaw;
            java.lang.Long var10008Arg0 = xorValue2;

            RayTrace rayTrace = new RayTrace(vector, this.getDirection(var10008Arg0, yaw2, pitch));

            World world = this.data.getPlayer().getWorld();

            final java.lang.Double var90Arg3 = 1.0;
            java.lang.Double var90Arg2 = 3.0;
            java.lang.Long var90Arg1 = xorValue3;

            List blocks = rayTrace.getBlocks(world, var90Arg1, var90Arg2, var90Arg3);
            if (blocks.isEmpty()) {
               this.decayBuffer();
            } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
                  this.fail((Long)xorValue4, ("distanceXZ=" + var29 + " r=" + blocks.size()));
               } }
         }

         this.lastPlace.clear();
      }

      this.lastPlace.add(block2);
   }

   private BlockFace getCardinalDirection(float var1, long var2) {
      long var9 = var2;
      var9 = b ^ var9;
      long xorValue5 = var9 ^ 103125771499708L;
      long var11 = (var9 ^ 103125771499708L) >>> 16;
      int var13 = (int)(xorValue5 << 48 >>> 48);

      float var15 = (var1 - 90.0F) % 360.0F;
      if (var15 < 0.0F) {
         var15 = (float)(var15 + 360.0);
      }

      final java.lang.Integer var10005Arg2 = Integer.valueOf((short)var13);
      java.lang.Float var10005Arg1 = var15;
      java.lang.Long var10005Arg0 = var11;

      return this.method_18cfc96d5d34(var10005Arg0, var10005Arg1, var10005Arg2);
   }

   private BlockFace method_18cfc96d5d34(long var1, float var3, int var4) {
      int var16;
      {
         if (0.0F <= var3) {
            float var20;
            var16 = (var20 = var3 - 45.0F) == 0.0F ? 0 : (var20 < 0.0F ? -1 : 1);
            if (!(var4 < 0)) {
               if (var16 < 0) {
                  return BlockFace.WEST;
               }
               float var21;
               var16 = (var21 = 45.0F - var3) == 0.0F ? 0 : (var21 < 0.0F ? -1 : 1);
            }
         } else {
            float var21;
            var16 = (var21 = 45.0F - var3) == 0.0F ? 0 : (var21 < 0.0F ? -1 : 1);
         }
      }

      {
         if (var16 <= 0) {
            float var22;
            var16 = (var22 = var3 - 135.0F) == 0.0F ? 0 : (var22 < 0.0F ? -1 : 1);
            if (!(var1 < 0L)) {
               if (var16 < 0) {
                  return BlockFace.NORTH;
               }
               float var23;
               var16 = (var23 = 135.0F - var3) == 0.0F ? 0 : (var23 < 0.0F ? -1 : 1);
            }
         } else {
            float var23;
            var16 = (var23 = 135.0F - var3) == 0.0F ? 0 : (var23 < 0.0F ? -1 : 1);
         }
      }

      {
         if (var16 <= 0) {
            float var24;
            var16 = (var24 = var3 - 225.0F) == 0.0F ? 0 : (var24 < 0.0F ? -1 : 1);
            if (!(var1 < 0L)) {
               if (var16 < 0) {
                  return BlockFace.EAST;
               }
               float var25;
               var16 = (var25 = 225.0F - var3) == 0.0F ? 0 : (var25 < 0.0F ? -1 : 1);
            }
         } else {
            float var25;
            var16 = (var25 = 225.0F - var3) == 0.0F ? 0 : (var25 < 0.0F ? -1 : 1);
         }
      }

      {
         if (var16 <= 0) {
            float var26;
            var16 = (var26 = var3 - 315.0F) == 0.0F ? 0 : (var26 < 0.0F ? -1 : 1);
            if (!(var1 < 0L)) {
               if (var16 < 0) {
                  return BlockFace.SOUTH;
               }
               float var27;
               var16 = (var27 = 315.0F - var3) == 0.0F ? 0 : (var27 < 0.0F ? -1 : 1);
               if (var4 <= 0) {
                  return var16 < 0 ? BlockFace.WEST : BlockFace.SELF;
               }
            }
         } else {
            float var27;
            var16 = (var27 = 315.0F - var3) == 0.0F ? 0 : (var27 < 0.0F ? -1 : 1);
            if (var4 <= 0) {
               return var16 < 0 ? BlockFace.WEST : BlockFace.SELF;
            }
         }
      }

      if (var16 > 0) {
         return BlockFace.SELF;
      }

      double var28;
      return ((var28 = var3 - 360.0) == 0.0 ? 0 : (var28 < 0.0 ? -1 : 1)) < 0 ? BlockFace.WEST : BlockFace.SELF;
   }

   public Vector getDirection(long var1, float var3, float var4) {
      Vector vector = new Vector();
      double var15 = var3;
      double var17 = var4;
      vector.setY(-Math.sin(Math.toRadians(var17)));
      double var19 = Math.cos(Math.toRadians(var17));
      vector.setX(-var19 * Math.sin(Math.toRadians(var15)));
      vector.setZ(var19 * Math.cos(Math.toRadians(var15)));
      return vector;
   }

   public static void setScaffoldNControlState(int var0) {
      Vulcan_v = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_5033b57c55b3(int var0) {
      setScaffoldNControlState(var0);
   }

   public static int getScaffoldNControlState() {
      return Vulcan_v;
   }

   // Legacy entry retained for reflective and external callers.
   public static int method_a3a4a55e90b2() {
      return getScaffoldNControlState();
   }

   public static int method_4f5224d00278() {
      return 0;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
