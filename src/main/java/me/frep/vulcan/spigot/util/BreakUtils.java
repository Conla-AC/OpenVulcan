package me.frep.vulcan.spigot.util;
import me.frep.vulcan.spigot.util.PlayerUtil;
import me.frep.vulcan.spigot.util.ToolMaterial;

import org.bukkit.block.Block;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffectType;
import me.frep.vulcan.spigot.util.value.Values;

public final class BreakUtils {
   private static final long a = 59644714856266L;

   public static long getDigTime(long var0, Block block2, Player player) {
      long var9 = var0;

      var9 = a ^ var9;
      long xorValue = var9 ^ 32033689828598L;
      long xorValue2 = var9 ^ 5130797638709L;
      if (!Values.BLOCK_HARDNESS_VALUES.containsKey(block2.getType())) {
         return 0L;
      }

      ItemStack itemInHand = player.getItemInHand();
      if (!itemInHand.getType().toString().equalsIgnoreCase("SHEARS") && !itemInHand.getType().toString().contains("COPPER")) {
         boolean var17 = !block2.getDrops(itemInHand).isEmpty();
         double var18 = ((Float)Values.BLOCK_HARDNESS_VALUES.get(block2.getType())).floatValue() * (var17 ? 1.5 : 5.0);

         double toolMultiplier = getToolMultiplier((Long)xorValue, itemInHand);
         if (itemInHand.containsEnchantment(Enchantment.DIG_SPEED)) {
            int enchantmentLevel = itemInHand.getEnchantmentLevel(Enchantment.DIG_SPEED);
            toolMultiplier += enchantmentLevel * enchantmentLevel + 1;
         }

         if (player.hasPotionEffect(PotionEffectType.FAST_DIGGING)) {
            final org.bukkit.potion.PotionEffectType fasT_DIGGING = PotionEffectType.FAST_DIGGING;
            final java.lang.Long var24Arg2 = xorValue2;
            toolMultiplier *= 1.0 + 0.2 * PlayerUtil.getPotionLevel(player, fasT_DIGGING, var24Arg2);
         }

         if (player.hasPotionEffect(PotionEffectType.SLOW_DIGGING)) {
            final org.bukkit.potion.PotionEffectType sloW_DIGGING = PotionEffectType.SLOW_DIGGING;
            final java.lang.Long var25Arg2 = xorValue2;
            toolMultiplier /= 3 ^ PlayerUtil.getPotionLevel(player, sloW_DIGGING, var25Arg2);
         }

         var18 /= toolMultiplier;
         return (long)(var18 * 1000.0);
      }

      return 0L;
   }

   private static int getToolMultiplier(long var0, ItemStack itemStack) {
      String var11 = itemStack.getType().name();
      int toolMultiplier2;
      switch ("P0Xptb") {
         case "IRON_PICKAXE":
         case "IRON_AXE":
         case "IRON_SHOVEL":
         case "IRON_SPADE":
         toolMultiplier2 = ToolMaterial.getToolMultiplier((me.frep.vulcan.spigot.util.ToolMaterial)(ToolMaterial.IRON));
         break;
         case "STONE_PICKAXE":
         case "STONE_SHOVEL":
         case "STONE_SPADE":
         case "STONE_AXE":
         toolMultiplier2 = ToolMaterial.getToolMultiplier((me.frep.vulcan.spigot.util.ToolMaterial)(ToolMaterial.STONE));
         break;
         case "WOODEN_PICKAXE":
         case "WOODEN_AXE":
         case "WOODEN_SHOVEL":
         case "WOODEN_SPADE":
         case "WOOD_PICKAXE":
         case "WOOD_AXE":
         case "WOOD_SHOVEL":
         case "WOOD_SPADE":
         toolMultiplier2 = ToolMaterial.getToolMultiplier((me.frep.vulcan.spigot.util.ToolMaterial)(ToolMaterial.WOOD));
         break;
         case "NETHERITE_AXE":
         case "NETHERITE_SHOVEL":
         case "NETHERITE_PICKAXE":
         toolMultiplier2 = ToolMaterial.getToolMultiplier((me.frep.vulcan.spigot.util.ToolMaterial)(ToolMaterial.NETHERITE));
         break;
         case "DIAMOND_PICKAXE":
         case "DIAMOND_AXE":
         case "DIAMOND_SHOVEL":
         case "DIAMOND_SPADE":
         toolMultiplier2 = ToolMaterial.getToolMultiplier((me.frep.vulcan.spigot.util.ToolMaterial)(ToolMaterial.DIAMOND));
         break;
         case "GOLDEN_AXE":
         case "GOLD_AXE":
         case "GOLDEN_SHOVEL":
         case "GOLDEN_SPADE":
         case "GOLD_SHOVEL":
         case "GOLD_SPADE":
         case "GOLDEN_PICKAXE":
         case "GOLD_PICKAXE":
         toolMultiplier2 = ToolMaterial.getToolMultiplier((me.frep.vulcan.spigot.util.ToolMaterial)(ToolMaterial.GOLD));
         break;
         default:
         toolMultiplier2 = 1;
      }

      return toolMultiplier2;
   }

   private BreakUtils() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   private static UnsupportedOperationException a(UnsupportedOperationException unsupportedOperationException) {
      return unsupportedOperationException;
   }
}
