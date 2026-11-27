package me.frep.vulcan.spigot.util.value;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.bukkit.Material;
import me.frep.vulcan.spigot.util.ServerUtil;

public final class Values {
   public static final double MAX_JUMP_HEIGHT = 0.42F;
   public static final List<Double> WATER_VALUES = new ArrayList<>();
   public static final Map JUMP_MOTION = new HashMap();
   public static final Map<Integer, Double> JUMP_MOTION_DOWN = new HashMap<>();
   public static final Map<Integer, Double> SENSITIVITY_MCP_VALUES = new HashMap<>();
   public static final Map<Material, Float> BLOCK_HARDNESS_VALUES = new HashMap<>();
   private static boolean Vulcan_N = false;

   private Values() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   static {
      Material[] materialArray = Arrays.stream(Material.values()).filter(Material::isBlock).filter(Material::isSolid).toArray(Material[]::new);

      if (ServerUtil.isHigherThan1_13()) {
         ArrayList arrayList = new ArrayList();

         arrayList.add("BED");
         arrayList.add("ICE");
         arrayList.add("CAKE");
         arrayList.add("PACKED_ICE");
         arrayList.add("FIRE");
         arrayList.add("CHEST");
         arrayList.add("IRON_DOOR");
         arrayList.add("WET_SPONGE");
         arrayList.add("BLUE_ICE");
         arrayList.add("BAMBOO_SAPLING");
         arrayList.add("SPONGE");
         arrayList.add("INFESTED_DEEPSLATE");
         arrayList.add("JACK_O_LANTERN");
         arrayList.add("CARVED_PUMPKIN");
         arrayList.add("OAK_DOOR");
         arrayList.add("DEEPSLATE");
         arrayList.add("WEB");
         arrayList.add("COBWEB");
         arrayList.add("HAY_BLOCK");
         arrayList.add("WET_SPONGE");
         arrayList.add("LECTERN");
         arrayList.add("SPRUCE_DOOR");
         arrayList.add("PUMPKIN");
         arrayList.add("INFESTED_STONE");
         arrayList.add("SPRUCE_TRAPDOOR");
         arrayList.add("OAK_DOOR");
         arrayList.add("SMOOTH_BRICKw");
         arrayList.add("NETHER_WART_BLOCK");
         arrayList.add("HAY_BALE");
         arrayList.add("WARPED_WART_BLOCK");
         arrayList.add("MELON_BLOCK");
         arrayList.add("SHROOMLIGHT");
         arrayList.add("BAMBOO");
         arrayList.add("GLASS");
         arrayList.add("MELON");
         arrayList.add("TURTLE_EGG");
         arrayList.add("FROSTED_ICE");
         arrayList.add("SPAWNER");
         arrayList.add("DRIED_KELP_BLOCK");
         arrayList.add("FIRE");

         for (Material material : materialArray) {
            if (!(material.getHardness() < 0.5) && !arrayList.contains(material.name())) {
               BLOCK_HARDNESS_VALUES.put(material, material.getHardness());
            }
         }

         arrayList.clear();
      } else {
         for (Material material2 : materialArray) {
            switch (material2.name()) {
               case "DIRT":
               case "HAY_BLOCK":
               case "MAGMA":
               case "PISTON_BASE":
               case "PISTON_EXTENSION":
               case "PISTON_MOVING_PIECE":
               case "PISTON_STICKY_BASE":
               case "SAND":
               case "SOUL_SAND":
               case "CONCRETE_POWDER":
               BLOCK_HARDNESS_VALUES.put(material2, 0.5F);
               break;
               case "TRAP_DOOR":
               case "ACACIA_DOOR":
               case "BIRCH_DOOR":
               case "DARK_OAK_DOOR":
               case "JUNGLE_DOOR":
               case "OAK_DOOR":
               case "SPRUCE_DOOR":
               case "COAL_ORE":
               case "REDSTONE_ORE":
               case "QUARTZ_ORE":
               case "LAPIS_ORE":
               case "IRON_ORE":
               case "GOLD_ORE":
               case "EMERALD_ORE":
               case "DIAMOND_ORE":
               case "BEACON":
               case "GOLD_BLOCK":
               case "HOPPER":
               case "LAPIS_BLOCK":
               case "OBSERVER":
               BLOCK_HARDNESS_VALUES.put(material2, 3.0F);
               break;
               case "IRON_TRAPDOOR":
               case "IRON_DOOR":
               case "IRON_DOOR_BLOCK":
               case "ANVIL":
               case "COAL_BLOCK":
               case "DIAMOND_BLOCK":
               case "EMERALD_BLOCK":
               case "ENCHANTMENT_TABLE":
               case "IRON_BARDING":
               case "IRON_BLOCK":
               case "REDSTONE_BLOCK":
               BLOCK_HARDNESS_VALUES.put(material2, 5.0F);
               break;
               case "ACACIA_FENCE":
               case "ACACIA_FENCE_GATE":
               case "BIRCH_FENCE":
               case "BIRCH_FENCE_GATE":
               case "DARK_OAK_FENCE":
               case "DARK_OAK_FENCE_GATE":
               case "JUNGLE_FENCE":
               case "JUNGLE_FENCE_GATE":
               case "FENCE":
               case "FENCE_GATE":
               case "SPRUCE_FENCE":
               case "SPRUCE_FENCE_GATE":
               case "LOG":
               case "LOG_2":
               case "WOOD":
               case "ACACIA_STAIRS":
               case "SMOOTH_STAIRS":
               case "BIRCH_WOOD_STAIRS":
               case "BRICK_STAIRS":
               case "COBBLESTONE_STAIRS":
               case "DARK_OAK_STAIRS":
               case "JUNGLE_WOOD_STAIRS":
               case "NETHER_BRICK_STAIRS":
               case "WOOD_STAIRS":
               case "SPRUCE_WOOD_STAIRS":
               case "ACACIA_SLAB":
               case "PURPUR_SLAB":
               case "STONE_SLAB2":
               case "BRICK":
               case "CAULDRON":
               case "COBBLESTONE":
               case "COBBLE_WALL":
               case "JUKEBOX":
               case "MOSSY_COBBLESTONE":
               case "NETHER_BRICK":
               case "RED_NETHER_BRICK":
               case "BLACK_SHULKER_BOX":
               case "BLUE_SHULKER_BOX":
               case "BROWN_SHULKER_BOX":
               case "CYAN_SHULKER_BOX":
               case "GRAY_SHULKER_BOX":
               case "GREEN_SHULKER_BOX":
               case "LIGHT_BLUE_SHULKER_BOX":
               case "LIGHT_GRAY_SHULKER_BOX":
               case "LIME_SHULKER_BOX":
               case "MAGENTA_SHULKER_BOX":
               case "ORANGE_SHULKER_BOX":
               case "PINK_SHULKER_BOX":
               case "PURPLE_SHULKER_BOX":
               case "RED_SHULKER_BOX":
               case "SHULKER_BOX":
               case "WHITE_SHULKER_BOX":
               case "YELLOW_SHULKER_BOX":
               BLOCK_HARDNESS_VALUES.put(material2, 2.0F);
               break;
               case "PURPUR_STAIRS":
               case "BOOKSHELF":
               case "PURPUR_BLOCK":
               case "PURPUR_PILLAR":
               case "STONE":
               BLOCK_HARDNESS_VALUES.put(material2, 1.5F);
               break;
               case "QUARTZ_STAIRS":
               case "RED_SANDSTONE_STAIRS":
               case "SANDSTONE_STAIRS":
               case "RED_SANDSTONE":
               case "SANDSTONE":
               case "WOOL":
               case "END_BRICKS":
               case "NOTE_BLOCK":
               case "QUARTZ_BLOCK":
               BLOCK_HARDNESS_VALUES.put(material2, 0.8F);
               break;
               case "ACTIVATOR_RAIL":
               case "RAILS":
               case "POWERED_RAIL":
               case "DETECTOR_RAIL":
               BLOCK_HARDNESS_VALUES.put(material2, 0.7F);
               break;
               case "NETHER_WART_BLOCK":
               case "SIGN":
               case "WALL_SIGN":
               BLOCK_HARDNESS_VALUES.put(material2, 1.0F);
               break;
               case "ENDER_CHEST":
               BLOCK_HARDNESS_VALUES.put(material2, 22.5F);
               break;
               case "OBSIDIAN":
               BLOCK_HARDNESS_VALUES.put(material2, 50.0F);
               break;
               case "DISPENSER":
               case "DROPPER":
               case "FURNACE":
               BLOCK_HARDNESS_VALUES.put(material2, 3.5F);
               break;
               case "SPONGE":
               case "CLAY":
               case "GRASS":
               case "GRAVEL":
               case "MYCEL":
               BLOCK_HARDNESS_VALUES.put(material2, 0.6F);
               break;
               case "GRASS_PATH":
               BLOCK_HARDNESS_VALUES.put(material2, 0.65F);
               break;
               case "BLACK_GLAZED_TERRACOTTA":
               case "BLUE_GLAZED_TERRACOTTA":
               case "BROWN_GLAZED_TERRACOTTA":
               case "CYAN_GLAZED_TERRACOTTA":
               case "GRAY_GLAZED_TERRACOTTA":
               case "GREEN_GLAZED_TERRACOTTA":
               case "LIGHT_BLUE_GLAZED_TERRACOTTA":
               case "LIGHT_GRAY_GLAZED_TERRACOTTA":
               case "LIME_GLAZED_TERRACOTTA":
               case "MAGENTA_GLAZED_TERRACOTTA":
               case "ORANGE_GLAZED_TERRACOTTA":
               case "PINK_GLAZED_TERRACOTTA":
               case "PURPLE_GLAZED_TERRACOTTA":
               case "RED_GLAZED_TERRACOTTA":
               case "WHITE_GLAZED_TERRACOTTA":
               case "YELLOW_GLAZED_TERRACOTTA":
               BLOCK_HARDNESS_VALUES.put(material2, 1.4F);
               break;
               case "CONCRETE":
               BLOCK_HARDNESS_VALUES.put(material2, 1.8F);
               break;
               case "WORKBENCH":
               case "TRAPPED_CHEST":
               BLOCK_HARDNESS_VALUES.put(material2, 2.5F);
            }
         }
      }

      JUMP_MOTION.put(1, 0.42F);
      JUMP_MOTION.put(2, 0.33319999363422426);
      JUMP_MOTION.put(3, 0.24813599859094637);
      JUMP_MOTION.put(4, 0.164773281826065);
      JUMP_MOTION.put(5, 0.08307781780646906);
      JUMP_MOTION.put(6, -0.07840000152587834);
      JUMP_MOTION.put(7, -0.15523200451659847);
      JUMP_MOTION.put(8, -0.23052736891296632);
      JUMP_MOTION.put(9, -0.30431682745754074);
      JUMP_MOTION.put(10, -0.37663049823865435);
      JUMP_MOTION.put(11, -0.1040803780930446);
      JUMP_MOTION_DOWN.put(1, -0.07840000152587834);
      JUMP_MOTION_DOWN.put(2, -0.15523200451659847);
      JUMP_MOTION_DOWN.put(3, -0.23052736891296632);
      JUMP_MOTION_DOWN.put(4, -0.30431682745754074);
      JUMP_MOTION_DOWN.put(5, -0.37663049823865435);
      JUMP_MOTION_DOWN.put(6, -0.44749789698342113);
      JUMP_MOTION_DOWN.put(7, -0.5169479491049742);
      SENSITIVITY_MCP_VALUES.put(0, 0.0);
      SENSITIVITY_MCP_VALUES.put(1, 0.0070422534);
      SENSITIVITY_MCP_VALUES.put(2, 0.014084507);
      SENSITIVITY_MCP_VALUES.put(3, 0.0);
      SENSITIVITY_MCP_VALUES.put(4, 0.02112676);
      SENSITIVITY_MCP_VALUES.put(5, 0.028169014);
      SENSITIVITY_MCP_VALUES.put(6, 0.0281690166);
      SENSITIVITY_MCP_VALUES.put(7, 0.03521127);
      SENSITIVITY_MCP_VALUES.put(8, 0.04225352);
      SENSITIVITY_MCP_VALUES.put(9, 0.049295776);
      SENSITIVITY_MCP_VALUES.put(10, 0.0492957736);
      SENSITIVITY_MCP_VALUES.put(11, 0.056338027);
      SENSITIVITY_MCP_VALUES.put(12, 0.06338028);
      SENSITIVITY_MCP_VALUES.put(13, 0.0);
      SENSITIVITY_MCP_VALUES.put(14, 0.07042254);
      SENSITIVITY_MCP_VALUES.put(15, 0.07746479);
      SENSITIVITY_MCP_VALUES.put(16, 0.08450704);
      SENSITIVITY_MCP_VALUES.put(17, 0.0);
      SENSITIVITY_MCP_VALUES.put(18, 0.09154929);
      SENSITIVITY_MCP_VALUES.put(19, 0.09859155);
      SENSITIVITY_MCP_VALUES.put(20, 0.0);
      SENSITIVITY_MCP_VALUES.put(21, 0.1056338);
      SENSITIVITY_MCP_VALUES.put(22, 0.112676054);
      SENSITIVITY_MCP_VALUES.put(23, 0.11971831);
      SENSITIVITY_MCP_VALUES.put(24, 0.0);
      SENSITIVITY_MCP_VALUES.put(25, 0.12676056);
      SENSITIVITY_MCP_VALUES.put(26, 0.13380282);
      SENSITIVITY_MCP_VALUES.put(27, 0.0);
      SENSITIVITY_MCP_VALUES.put(28, 0.14084508);
      SENSITIVITY_MCP_VALUES.put(29, 0.14788732);
      SENSITIVITY_MCP_VALUES.put(30, 0.15492958);
      SENSITIVITY_MCP_VALUES.put(31, 0.0);
      SENSITIVITY_MCP_VALUES.put(32, 0.16197184);
      SENSITIVITY_MCP_VALUES.put(33, 0.16901408);
      SENSITIVITY_MCP_VALUES.put(34, 0.0);
      SENSITIVITY_MCP_VALUES.put(35, 0.17605634);
      SENSITIVITY_MCP_VALUES.put(36, 0.18309858);
      SENSITIVITY_MCP_VALUES.put(37, 0.0);
      SENSITIVITY_MCP_VALUES.put(38, 0.19014084);
      SENSITIVITY_MCP_VALUES.put(39, 0.1971831);
      SENSITIVITY_MCP_VALUES.put(40, 0.20422535);
      SENSITIVITY_MCP_VALUES.put(41, 0.0);
      SENSITIVITY_MCP_VALUES.put(42, 0.2112676);
      SENSITIVITY_MCP_VALUES.put(43, 0.21830986);
      SENSITIVITY_MCP_VALUES.put(44, 0.0);
      SENSITIVITY_MCP_VALUES.put(45, 0.22535211);
      SENSITIVITY_MCP_VALUES.put(46, 0.23239437);
      SENSITIVITY_MCP_VALUES.put(47, 0.23943663);
      SENSITIVITY_MCP_VALUES.put(48, 0.0);
      SENSITIVITY_MCP_VALUES.put(49, 0.24647887);
      SENSITIVITY_MCP_VALUES.put(50, 0.2535211);
      SENSITIVITY_MCP_VALUES.put(51, 0.0);
      SENSITIVITY_MCP_VALUES.put(52, 0.26056337);
      SENSITIVITY_MCP_VALUES.put(53, 0.26760563);
      SENSITIVITY_MCP_VALUES.put(54, 0.2746479);
      SENSITIVITY_MCP_VALUES.put(55, 0.0);
      SENSITIVITY_MCP_VALUES.put(56, 0.28169015);
      SENSITIVITY_MCP_VALUES.put(57, 0.28873238);
      SENSITIVITY_MCP_VALUES.put(58, 0.0);
      SENSITIVITY_MCP_VALUES.put(59, 0.29577464);
      SENSITIVITY_MCP_VALUES.put(60, 0.3028169);
      SENSITIVITY_MCP_VALUES.put(61, 0.30985916);
      SENSITIVITY_MCP_VALUES.put(62, 0.0);
      SENSITIVITY_MCP_VALUES.put(63, 0.31690142);
      SENSITIVITY_MCP_VALUES.put(64, 0.32394367);
      SENSITIVITY_MCP_VALUES.put(65, 0.0);
      SENSITIVITY_MCP_VALUES.put(66, 0.3309859);
      SENSITIVITY_MCP_VALUES.put(67, 0.33802816);
      SENSITIVITY_MCP_VALUES.put(68, 0.34507042);
      SENSITIVITY_MCP_VALUES.put(69, 0.0);
      SENSITIVITY_MCP_VALUES.put(70, 0.35211268);
      SENSITIVITY_MCP_VALUES.put(71, 0.35915494);
      SENSITIVITY_MCP_VALUES.put(72, 0.0);
      SENSITIVITY_MCP_VALUES.put(73, 0.36619717);
      SENSITIVITY_MCP_VALUES.put(74, 0.37323943);
      SENSITIVITY_MCP_VALUES.put(75, 0.0);
      SENSITIVITY_MCP_VALUES.put(76, 0.3802817);
      SENSITIVITY_MCP_VALUES.put(77, 0.38732395);
      SENSITIVITY_MCP_VALUES.put(78, 0.3943662);
      SENSITIVITY_MCP_VALUES.put(79, 0.0);
      SENSITIVITY_MCP_VALUES.put(80, 0.40140846);
      SENSITIVITY_MCP_VALUES.put(81, 0.4084507);
      SENSITIVITY_MCP_VALUES.put(82, 0.0);
      SENSITIVITY_MCP_VALUES.put(83, 0.41549295);
      SENSITIVITY_MCP_VALUES.put(84, 0.4225352);
      SENSITIVITY_MCP_VALUES.put(85, 0.42957747);
      SENSITIVITY_MCP_VALUES.put(86, 0.0);
      SENSITIVITY_MCP_VALUES.put(87, 0.43661973);
      SENSITIVITY_MCP_VALUES.put(88, 0.44366196);
      SENSITIVITY_MCP_VALUES.put(89, 0.0);
      SENSITIVITY_MCP_VALUES.put(90, 0.45070422);
      SENSITIVITY_MCP_VALUES.put(91, 0.45774648);
      SENSITIVITY_MCP_VALUES.put(92, 0.46478873);
      SENSITIVITY_MCP_VALUES.put(93, 0.0);
      SENSITIVITY_MCP_VALUES.put(94, 0.471831);
      SENSITIVITY_MCP_VALUES.put(95, 0.47887325);
      SENSITIVITY_MCP_VALUES.put(96, 0.0);
      SENSITIVITY_MCP_VALUES.put(97, 0.48591548);
      SENSITIVITY_MCP_VALUES.put(98, 0.49295774);
      SENSITIVITY_MCP_VALUES.put(99, 0.5);
      SENSITIVITY_MCP_VALUES.put(100, 0.5);
      SENSITIVITY_MCP_VALUES.put(101, 0.5070422);
      SENSITIVITY_MCP_VALUES.put(102, 0.5140845);
      SENSITIVITY_MCP_VALUES.put(103, 0.0);
      SENSITIVITY_MCP_VALUES.put(104, 0.52112675);
      SENSITIVITY_MCP_VALUES.put(105, 0.52816904);
      SENSITIVITY_MCP_VALUES.put(106, 0.0);
      SENSITIVITY_MCP_VALUES.put(107, 0.53521127);
      SENSITIVITY_MCP_VALUES.put(108, 0.5422535);
      SENSITIVITY_MCP_VALUES.put(109, 0.5492958);
      SENSITIVITY_MCP_VALUES.put(110, 0.0);
      SENSITIVITY_MCP_VALUES.put(111, 0.556338);
      SENSITIVITY_MCP_VALUES.put(112, 0.5633803);
      SENSITIVITY_MCP_VALUES.put(113, 0.0);
      SENSITIVITY_MCP_VALUES.put(114, 0.57042253);
      SENSITIVITY_MCP_VALUES.put(115, 0.57746476);
      SENSITIVITY_MCP_VALUES.put(116, 0.58450705);
      SENSITIVITY_MCP_VALUES.put(117, 0.0);
      SENSITIVITY_MCP_VALUES.put(118, 0.5915493);
      SENSITIVITY_MCP_VALUES.put(119, 0.59859157);
      SENSITIVITY_MCP_VALUES.put(120, 0.0);
      SENSITIVITY_MCP_VALUES.put(121, 0.6056338);
      SENSITIVITY_MCP_VALUES.put(122, 0.6126761);
      SENSITIVITY_MCP_VALUES.put(123, 0.6197183);
      SENSITIVITY_MCP_VALUES.put(124, 0.0);
      SENSITIVITY_MCP_VALUES.put(125, 0.62676054);
      SENSITIVITY_MCP_VALUES.put(126, 0.63380283);
      SENSITIVITY_MCP_VALUES.put(127, 0.0);
      SENSITIVITY_MCP_VALUES.put(128, 0.64084506);
      SENSITIVITY_MCP_VALUES.put(129, 0.64788735);
      SENSITIVITY_MCP_VALUES.put(130, 0.6549296);
      SENSITIVITY_MCP_VALUES.put(131, 0.0);
      SENSITIVITY_MCP_VALUES.put(132, 0.6619718);
      SENSITIVITY_MCP_VALUES.put(133, 0.6690141);
      SENSITIVITY_MCP_VALUES.put(134, 0.0);
      SENSITIVITY_MCP_VALUES.put(135, 0.6760563);
      SENSITIVITY_MCP_VALUES.put(136, 0.6830986);
      SENSITIVITY_MCP_VALUES.put(137, 0.0);
      SENSITIVITY_MCP_VALUES.put(138, 0.69014084);
      SENSITIVITY_MCP_VALUES.put(139, 0.6971831);
      SENSITIVITY_MCP_VALUES.put(140, 0.70422536);
      SENSITIVITY_MCP_VALUES.put(141, 0.0);
      SENSITIVITY_MCP_VALUES.put(142, 0.7112676);
      SENSITIVITY_MCP_VALUES.put(143, 0.7183099);
      SENSITIVITY_MCP_VALUES.put(144, 0.7253521);
      SENSITIVITY_MCP_VALUES.put(145, 0.7253521);
      SENSITIVITY_MCP_VALUES.put(146, 0.73239434);
      SENSITIVITY_MCP_VALUES.put(147, 0.7394366);
      SENSITIVITY_MCP_VALUES.put(148, 0.0);
      SENSITIVITY_MCP_VALUES.put(149, 0.74647886);
      SENSITIVITY_MCP_VALUES.put(150, 0.75352114);
      SENSITIVITY_MCP_VALUES.put(151, 0.0);
      SENSITIVITY_MCP_VALUES.put(152, 0.7605634);
      SENSITIVITY_MCP_VALUES.put(153, 0.76760566);
      SENSITIVITY_MCP_VALUES.put(154, 0.7746479);
      SENSITIVITY_MCP_VALUES.put(155, 0.0);
      SENSITIVITY_MCP_VALUES.put(156, 0.7816901);
      SENSITIVITY_MCP_VALUES.put(157, 0.7887324);
      SENSITIVITY_MCP_VALUES.put(158, 0.0);
      SENSITIVITY_MCP_VALUES.put(159, 0.79577464);
      SENSITIVITY_MCP_VALUES.put(160, 0.8028169);
      SENSITIVITY_MCP_VALUES.put(161, 0.80985916);
      SENSITIVITY_MCP_VALUES.put(162, 0.0);
      SENSITIVITY_MCP_VALUES.put(163, 0.8169014);
      SENSITIVITY_MCP_VALUES.put(164, 0.8239437);
      SENSITIVITY_MCP_VALUES.put(165, 0.0);
      SENSITIVITY_MCP_VALUES.put(166, 0.8309859);
      SENSITIVITY_MCP_VALUES.put(167, 0.8380282);
      SENSITIVITY_MCP_VALUES.put(168, 0.0);
      SENSITIVITY_MCP_VALUES.put(169, 0.8450704);
      SENSITIVITY_MCP_VALUES.put(170, 0.85211265);
      SENSITIVITY_MCP_VALUES.put(171, 0.85915494);
      SENSITIVITY_MCP_VALUES.put(172, 0.0);
      SENSITIVITY_MCP_VALUES.put(173, 0.86619717);
      SENSITIVITY_MCP_VALUES.put(174, 0.87323946);
      SENSITIVITY_MCP_VALUES.put(175, 0.0);
      SENSITIVITY_MCP_VALUES.put(176, 0.8802817);
      SENSITIVITY_MCP_VALUES.put(177, 0.8873239);
      SENSITIVITY_MCP_VALUES.put(178, 0.8943662);
      SENSITIVITY_MCP_VALUES.put(179, 0.0);
      SENSITIVITY_MCP_VALUES.put(180, 0.90140843);
      SENSITIVITY_MCP_VALUES.put(181, 0.9084507);
      SENSITIVITY_MCP_VALUES.put(182, 0.0);
      SENSITIVITY_MCP_VALUES.put(183, 0.91549295);
      SENSITIVITY_MCP_VALUES.put(184, 0.92253524);
      SENSITIVITY_MCP_VALUES.put(185, 0.92957747);
      SENSITIVITY_MCP_VALUES.put(186, 0.0);
      SENSITIVITY_MCP_VALUES.put(187, 0.9366197);
      SENSITIVITY_MCP_VALUES.put(188, 0.943662);
      SENSITIVITY_MCP_VALUES.put(189, 0.0);
      SENSITIVITY_MCP_VALUES.put(190, 0.9507042);
      SENSITIVITY_MCP_VALUES.put(191, 0.9577465);
      SENSITIVITY_MCP_VALUES.put(192, 0.96478873);
      SENSITIVITY_MCP_VALUES.put(193, 0.0);
      SENSITIVITY_MCP_VALUES.put(194, 0.97183096);
      SENSITIVITY_MCP_VALUES.put(195, 0.97887325);
      SENSITIVITY_MCP_VALUES.put(196, 0.0);
      SENSITIVITY_MCP_VALUES.put(197, 0.9859155);
      SENSITIVITY_MCP_VALUES.put(198, 0.9929578);
      SENSITIVITY_MCP_VALUES.put(199, 1.0);
      SENSITIVITY_MCP_VALUES.put(200, 1.0);
      WATER_VALUES.add(0.05999999821185753);
      WATER_VALUES.add(0.051999998867515274);
      WATER_VALUES.add(0.06159999881982969);
      WATER_VALUES.add(0.06927999889612124);
      WATER_VALUES.add(0.07542399904870933);
      WATER_VALUES.add(0.08033919924402255);
      WATER_VALUES.add(0.08427135945886732);
      WATER_VALUES.add(0.0874170876776148);
      WATER_VALUES.add(0.08993367029011523);
      WATER_VALUES.add(0.0519469373041872);
      WATER_VALUES.add(-0.05647059355944606);
      WATER_VALUES.add(0.03812980539822064);
      WATER_VALUES.add(-0.035014067535591664);
      WATER_VALUES.add(-0.04453032983624894);
      WATER_VALUES.add(0.019999999105927202);
      WATER_VALUES.add(-0.07159953051526458);
      WATER_VALUES.add(0.020820931761605266);
      WATER_VALUES.add(0.0010261658043049238);
      WATER_VALUES.add(-0.023717291273619878);
      WATER_VALUES.add(-0.010724939925282229);
   }

   public static void setValuesControlState(boolean var0) {
      Vulcan_N = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_96d68e285272(boolean var0) {
      setValuesControlState(var0);
   }

   public static boolean getValuesControlState() {
      return Vulcan_N;
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_5d22145a7e47() {
      return getValuesControlState();
   }

   public static boolean method_61ee74e897bd() {
      return true;
   }

   private static UnsupportedOperationException a(UnsupportedOperationException unsupportedOperationException) {
      return unsupportedOperationException;
   }
}
