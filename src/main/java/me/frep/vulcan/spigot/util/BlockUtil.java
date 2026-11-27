package me.frep.vulcan.spigot.util;

import java.util.LinkedList;
import java.util.List;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;

public final class BlockUtil {
   private static int[] Vulcan_n = null;
   private static final long a = 99348258713681L;

   public static List<Material> getNearbyBlocksAsync(long var0, World world, int var3, int var4, int var5, int var6) {
      LinkedList<Material> nearbyBlocksAsync = new LinkedList<>();
      if (world == null) {
         return nearbyBlocksAsync;
      }

      for (int var19 = var3 - var6; var19 <= var3 + var6; var19++) {
         for (int var20 = var4 - var6; var20 <= var4 + var6 + 1; var20++) {
            for (int var21 = var5 - var6; var21 <= var5 + var6; var21++) {
               if (world.isChunkLoaded(var19 >> 4, var21 >> 4)) {
                  nearbyBlocksAsync.add(world.getBlockAt(var19, var20, var21).getType());
               } else {
                  nearbyBlocksAsync.add(Material.SPONGE);
               }
            }
         }
      }

      return nearbyBlocksAsync;
   }

   public static List<Material> getNearbyBlocks(World world, int var1, int var2, int var3, int var4, long var5) {
      LinkedList<Material> nearbyBlocks = new LinkedList<>();
      if (world == null) {
         return nearbyBlocks;
      }

      for (int var19 = var1 - var4; var19 <= var1 + var4; var19++) {
         for (int var20 = var2 - var4; var20 <= var2 + var4 + 1; var20++) {
            for (int var21 = var3 - var4; var21 <= var3 + var4; var21++) {
               if (world.isChunkLoaded(var19 >> 4, var21 >> 4)) {
                  nearbyBlocks.add(world.getBlockAt(var19, var20, var21).getType());
               } else {
                  nearbyBlocks.add(Material.SPONGE);
               }
            }
         }
      }

      return nearbyBlocks;
   }

   public static List getNearbyBlocksBelow(World world, int var1, int var2, long var3, int var5) {
      LinkedList nearbyBlocksBelow = new LinkedList();
      if (world == null) {
         return nearbyBlocksBelow;
      }

      nearbyBlocksBelow.add(world.getBlockAt(var1 + 1, var2 - 2, var5).getType());
      nearbyBlocksBelow.add(world.getBlockAt(var1 - 1, var2 - 2, var5).getType());
      nearbyBlocksBelow.add(world.getBlockAt(var1, var2 - 2, var5 + 1).getType());
      nearbyBlocksBelow.add(world.getBlockAt(var1, var2 - 2, var5 - 1).getType());
      nearbyBlocksBelow.add(world.getBlockAt(var1 + 1, var2 - 2, var5 + 1).getType());
      nearbyBlocksBelow.add(world.getBlockAt(var1 - 1, var2 - 2, var5 + 1).getType());
      nearbyBlocksBelow.add(world.getBlockAt(var1 - 1, var2 - 2, var5 - 1).getType());
      nearbyBlocksBelow.add(world.getBlockAt(var1, var2 - 2, var5).getType());
      nearbyBlocksBelow.add(world.getBlockAt(var1 + 1, var2 - 2, var5 - 1).getType());
      return nearbyBlocksBelow;
   }

   public static Material getBlockTypeASync(long var0, World world, int var3, int var4, int var5) {
      long var9 = var0;

      var9 = a ^ var9;
      if (world == null) {
         return Material.SPONGE;
      }

      int var10001 = var3 >> 4;
      int var10002 = var5;
      int var10003 = 4;
      if (var9 > 0L) {
         if (!world.isChunkLoaded(var10001, var5 >> 4)) {
            return Material.SPONGE;
         }

         var10001 = var3;
         var10002 = var4;
         var10003 = var5;
      }

      return world.getBlockAt(var10001, var10002, var10003).getType();
   }

   public static boolean isCake(Material material) {
      return material.toString().contains("CAKE");
   }

   public static boolean isAir(Material material) {
      switch (material.toString()) {
         case "AIR":
         case "CAVE_AIR":
         case "VOID_AIR":
         return true;
         default:
         return false;
      }
   }

   public static boolean isDriedGhast(Material material) {
      return material.toString().equals("DRIED_GHAST");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_ae9e1c718b83(Material material) {
      return isDriedGhast(material);
   }

   public static boolean isHeavyCore(Material material) {
      return material.toString().equals("HEAVY_CORE");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_b1ab5304f0b8(Material material) {
      return isHeavyCore(material);
   }

   public static boolean isSolid(Material material) {
      return material.isSolid();
   }

   public static boolean isSign(Material material) {
      return material.toString().contains("SIGN");
   }

   public static boolean isRepeater(long var0, Material material) {
      return material.toString().equals("REPEATER") || material.toString().equals("DIODE");
   }

   public static boolean isBlueIce(Material material) {
      return material.toString().equals("BLUE_ICE");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_1238347d1550(Material material) {
      return isBlueIce(material);
   }

   public static boolean isSculkMaterial(Material material) {
      return material.toString().contains("SCULK");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_324aa5c4be32(Material material) {
      return isSculkMaterial(material);
   }

   public static boolean isSculkSensor(Material material) {
      return material.toString().equals("SCULK_SENSOR");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_66b2165c9996(Material material) {
      return isSculkSensor(material);
   }

   public static boolean isFlowerPot(Material material) {
      return material.toString().equals("FLOWER_POT");
   }

   public static boolean isConduit(Material material) {
      return material.toString().equals("CONDUIT");
   }

   public static boolean isBamboo(Material material) {
      return material.toString().contains("BAMBOO");
   }

   public static boolean isIronBars(Material material) {
      return material.toString().equals("IRON_BARS");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_d10541bb2803(Material material) {
      return isIronBars(material);
   }

   public static boolean isLava(Material material) {
      return material.toString().contains("LAVA");
   }

   public static boolean isPressurePlate(Material material) {
      return material.toString().contains("PLATE");
   }

   public static boolean isPaneBlock(Block block2) {
      return block2.getType().toString().contains("PANE");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_af4956152ae2(Block block2) {
      return isPaneBlock(block2);
   }

   public static boolean isRail(Material material) {
      return material.toString().contains("RAIL");
   }

   public static boolean isSolidGlass(Material material) {
      return material.toString().contains("GLASS") && !material.toString().contains("PANE");
   }

   public static boolean isFrameMaterial(Material material, long var1) {
      return material.toString().contains("FRAME") && material.toString().contains("FRAME");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_0ee817aef6d3(Material material, long var1) {
      return isFrameMaterial(material, var1);
   }

   public static boolean isPane(Material material) {
      return material.toString().contains("PANE");
   }

   public static boolean isPowderSnow(Material material) {
      return material.toString().equals("POWDER_SNOW");
   }

   public static boolean isSeaGrass(long var0, Material material) {
      return material.toString().contains("GRASS") && material.toString().contains("SEA");
   }

   public static boolean isNoteBlock(Material material) {
      return material.toString().equals("NOTE_BLOCK");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_70fde569966f(Material material) {
      return isNoteBlock(material);
   }

   public static boolean isKelp(Material material) {
      return material.toString().contains("KELP");
   }

   public static boolean isAmethyst(Material material) {
      return material.toString().contains("AMETHYST");
   }

   public static boolean isDripstone(Material material) {
      return material.toString().contains("DRIPSTONE");
   }

   public static boolean isShulkerBox(Material material) {
      return material.toString().contains("SHULKER");
   }

   public static boolean isEndRod(Material material) {
      return material.toString().equals("END_ROD");
   }

   public static boolean isCactus(Material material) {
      return material.toString().equalsIgnoreCase("CACTUS");
   }

   public static boolean isCauldron(Material material) {
      return material.toString().equals("CAULDRON");
   }

   public static boolean isFenceGate(Material material) {
      return material.toString().contains("GATE");
   }

   public static boolean isGrowable(Material material) {
      return material.toString().contains("GROWABLE");
   }

   public static boolean isBerryBush(Material material) {
      return material.toString().equalsIgnoreCase("SWEET_BERRY_BUSH");
   }

   public static boolean isPiston(Material material) {
      return material.toString().contains("PISTON");
   }

   public static boolean isDoor(Material material) {
      return material.toString().contains("DOOR");
   }

   public static boolean isHopper(Material material) {
      return material.toString().equals("HOPPER");
   }

   public static boolean isChain(Block block2) {
      return block2.getType().toString().contains("CHAIN");
   }

   public static boolean isChain(Material material) {
      return material.toString().equals("CHAIN");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_971ec2a7c471(Material material) {
      return isChain(material);
   }

   public static boolean isClimbableBlock(long var0, Block block2) {
      return block2.getType().toString().contains("LADDER")
      || block2.getType().toString().contains("VINE")
      || block2.getType().toString().equalsIgnoreCase("SCAFFOLDING");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_bdcc551e1838(long var0, Block block2) {
      return isClimbableBlock(var0, block2);
   }

   public static boolean isClimbable(Material material, long var1) {
      return material.toString().equals("LADDER") || material.toString().contains("VINE") || material.toString().equals("SCAFFOLDING");
   }

   public static boolean isSnow(Material material) {
      return material.toString().equals("SNOW");
   }

   public static boolean isLiquid(Block block2, long var1) {
      return block2.getType().toString().contains("LAVA") || block2.getType().toString().contains("WATER") || block2.getType().toString().contains("BUBBLE");
   }

   public static boolean isLiquid(Material material) {
      return material.toString().contains("LAVA") || material.toString().contains("WATER") || material.toString().contains("BUBBLE");
   }

   public static boolean isSeaPickle(Block block2) {
      return block2.getType().toString().contains("PICKLE");
   }

   public static boolean isSeaPickle(Material material) {
      return material.toString().equals("SEA_PICKLE");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_8dfe7a094fea(Material material) {
      return isSeaPickle(material);
   }

   public static boolean isTurtleEgg(Block block2, long var1) {
      return block2.getType().toString().contains("TURTLE") && block2.getType().toString().contains("EGG");
   }

   public static boolean isTurtleEgg(Material material) {
      return material.toString().equals("TURTLE_EGG");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_21666567f522(Material material) {
      return isTurtleEgg(material);
   }

   public static boolean isLecternBlock(Block block2) {
      return block2.getType().toString().contains("LECTERN");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_80331e200b80(Block block2) {
      return isLecternBlock(block2);
   }

   public static boolean isLectern(Material material) {
      return material.toString().equals("LECTERN");
   }

   public static boolean isWeb(Block block2) {
      return block2.getType().toString().contains("WEB");
   }

   public static boolean isCobweb(Material material, long var1) {
      return material.toString().equals("WEB") || material.toString().equals("COBWEB");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_357416407161(Material material, long var1) {
      return isCobweb(material, var1);
   }

   public static boolean isAnvilBlock(Block block2) {
      return block2.getType().toString().contains("ANVIL");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_a2a812d6d7da(Block block2) {
      return isAnvilBlock(block2);
   }

   public static boolean isAnvil(long var0, Material material) {
      return material.toString().equals("ANVIL") || material.toString().equals("DAMAGED_ANVIL") || material.toString().equals("CHIPPED_ANVIL");
   }

   public static boolean isSlime(Block block2) {
      return block2.getType().toString().contains("SLIME");
   }

   public static boolean isTnt(Material material) {
      return material.toString().equals("TNT");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_b333578b61cd(Material material) {
      return isTnt(material);
   }

   public static boolean isSlime(Material material) {
      return material.toString().equals("SLIME_BLOCK");
   }

   public static boolean isBoat(Block block2) {
      return block2.getType().toString().contains("BOAT");
   }

   public static boolean isFarmland(Block block2, long var1) {
      return block2.getType().toString().equals("FARMLAND") || block2.getType().toString().contains("FARMLAND");
   }

   public static boolean isFarmland(Material material) {
      return material.toString().contains("FARMLAND");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_d102965fe2c4(Material material) {
      return isFarmland(material);
   }

   public static boolean isWall(long var0, Material material) {
      return material.toString().contains("WALL") && !material.toString().contains("SIGN");
   }

   public static boolean isSweetBerries(Block block2) {
      return block2.getType().toString().contains("SWEET");
   }

   public static boolean isGlassBottle(Material material) {
      return material.toString().equals("GLASS_BOTTLE");
   }

   public static boolean isSweetBerryBush(Material material) {
      return material.toString().equals("SWEET_BERRY_BUSH");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_f038306c7960(Material material) {
      return isSweetBerryBush(material);
   }

   public static boolean isLilyBlock(Block block2) {
      return block2.getType().toString().contains("LILY");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_74546ed9c1f6(Block block2) {
      return isLilyBlock(block2);
   }

   public static boolean isLilyPad(Material material, long var1) {
      return material.toString().equals("LILY_PAD") || material.toString().equals("WATER_LILY");
   }

   public static boolean isBed(long var0, Material material) {
      return material.toString().contains("BED") && !material.toString().equals("BEDROCK");
   }

   public static boolean isFrameBlock(Block block2) {
      return block2.getType().toString().contains("FRAME");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_08e5c2446d3c(Block block2) {
      return isFrameBlock(block2);
   }

   public static boolean isPortalFrame(Material material, long var1) {
      return material.toString().equals("END_PORTAL_FRAME") || material.toString().equals("ENDER_PORTAL_FRAME");
   }

   public static boolean isFence(Block block2) {
      return block2.getType().toString().contains("FENCE");
   }

   public static boolean isFenceMaterial(Material material) {
      return material.toString().contains("FENCE");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_211aef69378f(Material material) {
      return isFenceMaterial(material);
   }

   public static boolean isDaylightDetectorBlock(Block block2) {
      return block2.getType().toString().contains("DAYLIGHT");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_c40299a5ea67(Block block2) {
      return isDaylightDetectorBlock(block2);
   }

   public static boolean isDaylightSensor(Material material) {
      return material.toString().equals("DAYLIGHT_DETECTOR");
   }

   public static boolean isStair(Block block2) {
      return block2.getType().toString().contains("STAIR");
   }

   public static boolean isStairMaterial(Material material) {
      return material.toString().contains("STAIR");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_3b0264c2e8d0(Material material) {
      return isStairMaterial(material);
   }

   public static boolean isSlab(Block block2, long var1) {
      return block2.getType().toString().contains("SLAB") || block2.getType().toString().contains("STEP");
   }

   public static boolean isSlab(Material material) {
      return material.toString().contains("SLAB") || material.toString().contains("STEP");
   }

   public static boolean isTrapdoor(long var0, Material material) {
      return material.toString().contains("TRAP") && material.toString().contains("DOOR");
   }

   public static boolean isSkullOrHeadBlock(long var0, Block block2) {
      return block2.getType().toString().contains("SKULL") || block2.getType().toString().contains("HEAD");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_7790f1e1264b(long var0, Block block2) {
      return isSkullOrHeadBlock(var0, block2);
   }

   public static boolean isSkull(long var0, Material material) {
      return material.toString().contains("SKULL") || material.toString().contains("HEAD");
   }

   public static boolean isHoney(Block block2) {
      return block2.getType().toString().contains("HONEY");
   }

   public static boolean isHoneyBlock(Material material) {
      return material.toString().equals("HONEY_BLOCK");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_adcc513ecd6d(Material material) {
      return isHoneyBlock(material);
   }

   public static boolean isBubbleColumn(Block block2) {
      return block2.getType().toString().contains("BUBBLE");
   }

   public static boolean isBubbleColumn(Material material) {
      return material.toString().equals("BUBBLE_COLUMN");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_00f182505dec(Material material) {
      return isBubbleColumn(material);
   }

   public static boolean isScaffoldingBlock(Block block2) {
      return block2.getType().toString().equals("SCAFFOLDING");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_d529a9b677b9(Block block2) {
      return isScaffoldingBlock(block2);
   }

   public static boolean isScaffolding(Material material) {
      return material.toString().equals("SCAFFOLDING");
   }

   public static boolean isCampfire(Block block2) {
      return block2.getType().toString().contains("CAMPFIRE");
   }

   public static boolean isCampfire(Material material, long var1) {
      return material.toString().equals("CAMPFIRE") || material.toString().equals("SOUL_CAMPFIRE");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_124233772c92(Material material, long var1) {
      return isCampfire(material, var1);
   }

   public static boolean isBrewingStandBlock(Block block2) {
      return block2.getType().toString().contains("BREWING");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_b128a9b70c47(Block block2) {
      return isBrewingStandBlock(block2);
   }

   public static boolean isBrewingStand(Material material) {
      return material.toString().equals("BREWING_STAND");
   }

   public static boolean isFrostedIce(Material material) {
      return material.toString().equals("FROSTED_ICE");
   }

   public static boolean isCarpetBlock(Block block2) {
      return block2.getType().toString().contains("CARPET");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_51ebbc1b29b8(Block block2) {
      return isCarpetBlock(block2);
   }

   public static boolean isCarpet(Material material) {
      return material.toString().contains("CARPET");
   }

   public static boolean isIce(Material material, long var1) {
      return material.toString().equals("ICE")
      || material.toString().equals("PACKED_ICE")
      || material.toString().equals("BLUE_ICE")
      || material.toString().equals("FROSTED_ICE");
   }

   public static boolean isString(long var0, Block block2) {
      return block2.getType().toString().contains("WIRE") || block2.getType().toString().contains("STRING");
   }

   public static boolean isBellBlock(Block block2) {
      return block2.getType().toString().contains("BELL");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_876b3faeaf1e(Block block2) {
      return isBellBlock(block2);
   }

   public static boolean isBell(Material material) {
      return material.toString().equals("BELL");
   }

   public static boolean isSoulMaterialBlock(Block block2) {
      return block2.getType().toString().contains("SOUL");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_e619622bcebb(Block block2) {
      return isSoulMaterialBlock(block2);
   }

   public static boolean isSoulSandOnly(Material material) {
      return material.toString().equalsIgnoreCase("SOUL_SAND");
   }

   public static boolean isSoulSand(long var0, Material material) {
      return material.toString().equals("SOUL_SAND") || material.toString().equalsIgnoreCase("SOUL_SOIL");
   }

   public static boolean isChest(long var0, Material material) {
      return material.toString().contains("CHEST") || material.toString().equalsIgnoreCase("CHEST");
   }

   public static boolean isDeepSlate(Material material) {
      return material.toString().contains("DEEPSLATE");
   }

   public static boolean isPath(Material material) {
      return material.toString().contains("PATH");
   }

   public static boolean isSand(long var0, Material material) {
      return material.toString().contains("SAND") && !material.toString().contains("STONE");
   }

   public static boolean isGravel(Material material) {
      return material.toString().contains("GRAVEL");
   }

   public static boolean isLantern(Material material) {
      return material.toString().contains("LANTERN");
   }

   public static boolean isConcretePowder(long var0, Material material) {
      return material.toString().contains("CONCRETE") && material.toString().contains("POWDER");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_56e7d32680d6(long var0, Material material) {
      return isConcretePowder(var0, material);
   }

   public static boolean isStripped(Material material) {
      return material.toString().contains("STRIPPED");
   }

   public static boolean isEnchantmentTable(Material material) {
      return material.toString().contains("ENCHANT");
   }

   public static boolean isCandleMaterial(Material material) {
      return material.toString().contains("CANDLE");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_6abf2a3ce094(Material material) {
      return isCandleMaterial(material);
   }

   public static boolean isDripleafMaterial(long var0, Material material) {
      return material.toString().contains("DRIP") && material.toString().contains("LEAF");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_036c378f71f2(long var0, Material material) {
      return isDripleafMaterial(var0, material);
   }

   public static boolean isRespawnAnchorMaterial(Material material) {
      return material.toString().contains("ANCHOR");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_e1001cea7068(Material material) {
      return isRespawnAnchorMaterial(material);
   }

   private BlockUtil() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static void setBlockUtilControlState(int[] intArray) {
      Vulcan_n = intArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_cbdb334977db(int[] intArray) {
      setBlockUtilControlState(intArray);
   }

   public static int[] getBlockUtilControlState() {
      return Vulcan_n;
   }

   // Legacy entry retained for reflective and external callers.
   public static int[] method_001cc1188771() {
      return getBlockUtilControlState();
   }

   private static UnsupportedOperationException a(UnsupportedOperationException unsupportedOperationException) {
      return unsupportedOperationException;
   }
}
