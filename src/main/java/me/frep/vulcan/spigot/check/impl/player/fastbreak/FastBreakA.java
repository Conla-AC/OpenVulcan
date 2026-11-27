package me.frep.vulcan.spigot.check.impl.player.fastbreak;

import com.github.retrooper.packetevents.event.PacketEvent;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.util.BreakUtils;
import me.frep.vulcan.spigot.util.BlockUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.exempt.type.ExemptType;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.potion.PotionEffectType;

@CheckInfo(name = "Fast Break", type = 'A', complexType = "Delay", description = "Breaking blocks too quickly.")
public class FastBreakA extends AbstractCheck {
   private long time;
   private static AbstractCheck[] Vulcan_N = null;
   private static final long b = 64810233513064L;

   public FastBreakA(PlayerData playerData) {
      super(playerData);
   }

   @Override
   public void handlePacket(PacketEvent packetEvent, long var2) {
   }

   @Override
   public void handleBukkitEvent(long xorInput, Event event2) {
      long xorValue = xorInput ^ 8749959580200L;
      long xorValue2 = xorInput ^ 98071946297025L;

      if (this.data.getPlayer() != null) {
         if (event2 instanceof PlayerInteractEvent) {
            this.method_7bee1f025315((Long)xorValue, (((PlayerInteractEvent)event2)));
         } else {
            if (event2 instanceof BlockBreakEvent) {
               this.method_e17e067ec85b((Long)xorValue2, (((BlockBreakEvent)event2)));
            }
         }
      }
   }

   private void method_7bee1f025315(long var1, PlayerInteractEvent playerInteractEvent) {
      long var9 = var1;

      var9 = b ^ var9;
      long xorValue3 = var9 ^ 91890511908088L;
      long key2 = var9 ^ 121355800108579L;
      long xorValue4 = var9 ^ 5212958325099L;
      if (((playerInteractEvent.getAction() != Action.LEFT_CLICK_BLOCK || playerInteractEvent.isCancelled()) || playerInteractEvent.getPlayer().getGameMode() != GameMode.SURVIVAL)) { return; }

      Block clickedBlock = playerInteractEvent.getClickedBlock();
      if (((clickedBlock == null || this.method_83e54afeab87(clickedBlock.getType(), (Long)key2)) || this.method_69f2920a47fb(playerInteractEvent.getPlayer(), (Long)xorValue4))) { return; }

      long currentTimeMillis2 = System.currentTimeMillis();
      final java.lang.Long var21Arg0 = xorValue3;

      final org.bukkit.entity.Player player3 = playerInteractEvent.getPlayer();
      this.time = currentTimeMillis2 + BreakUtils.getDigTime(var21Arg0, clickedBlock, player3);
      return;
   }

   private void method_e17e067ec85b(long var1, BlockBreakEvent blockBreakEvent) {
      long var8 = var1;

      var8 = b ^ var8;
      long xorValue5 = var8 ^ 14451253270183L;
      long xorValue6 = var8 ^ 20199046154347L;
      long xorValue7 = var8 ^ 74203051503638L;
      long key3 = var8 ^ 53430414846666L;
      long xorValue8 = var8 ^ 99483676937602L;

      Block block2 = blockBreakEvent.getBlock();
      if (blockBreakEvent.isCancelled()
         || ((((this.data.getActionProcessor().method_43036f9cf215() || blockBreakEvent.getPlayer().getGameMode() != GameMode.SURVIVAL) || this.isAnyExempt((Long)xorValue5, new ExemptType[]{ExemptType.VEHICLE})) || this.method_83e54afeab87(block2.getType(), (Long)key3)) || this.method_69f2920a47fb(blockBreakEvent.getPlayer(), (Long)xorValue8)) || this.method_c25a68d47cdb(blockBreakEvent, (Long)xorValue6)
         || ServerUtil.isHigherThan1_16() && blockBreakEvent.getPlayer().hasPotionEffect(PotionEffectType.FAST_DIGGING)) { return; }

      double var23 = System.currentTimeMillis() - this.time;
      if (!(var23 < Config.FASTBREAK_A_MIN_DIFFERENCE)) {
         this.decayBuffer();
      } else { if (this.increaseBuffer() > this.MAX_BUFFER) {
            StringBuilder stringBuilder = new StringBuilder()
            .append("block=")
            .append(block2.getType())
            .append(" diff=")
            .append(var23)
            .append(" tool=");

            this.fail((Long)xorValue7, stringBuilder.append(this.data.getPlayer().getItemInHand().getType()).toString());
         } }

      return;
   }

   private boolean method_69f2920a47fb(Player player2, long var2) {
      if (player2.getInventory().getItemInHand().getType().name().contains("COPPER")) {
         return true;
      }

      return ServerUtil.isHigherThan1_9() && player2.getInventory().getItemInOffHand().getType().name().contains("COPPER");
   }

   private boolean method_c25a68d47cdb(BlockBreakEvent blockBreakEvent, long var2) {
      return (((this.data.getActionProcessor().isBerserking() || this.data.getActionProcessor().isHasConduitsPower()) || this.data.getActionProcessor().method_d10541bb2803()) || !(this.data.getPlayer().getItemInHand().getEnchantmentLevel(Enchantment.DIG_SPEED) <= 5));
   }

   private boolean method_83e54afeab87(Material material, long key) {
      long materialKey = (b ^ key) ^ 33676490916773L;
      String materialName = material.name();
      return ((((((((((((((((((((BlockUtil.isLiquid(material) || BlockUtil.isDoor(material)) || BlockUtil.isTrapdoor(materialKey, material)) || BlockUtil.isSculkMaterial((org.bukkit.Material)(material))) || BlockUtil.isAmethyst(material)) || BlockUtil.isShulkerBox(material)) || BlockUtil.isDeepSlate(material)) || BlockUtil.isPiston(material)) || BlockUtil.isAir(material)) || materialName.contains("DOOR")) || materialName.contains("TRAP")) || materialName.contains("INFESTED")) || materialName.contains("CONCRETE")) || materialName.contains("SCULK")) || materialName.contains("MUSHROOM")) || materialName.contains("NOTEBLOCK")) || materialName.equals("WATER")) || materialName.equals("WATER_LILY")) || materialName.equals("MANGROVE_ROOTS")) || materialName.equals("CHISELED_BOOKSHELF")) || materialName.equals("FIRE"));
   }

   public static void setFastBreakAControlState(AbstractCheck[] abstractCheckArray) {
      Vulcan_N = abstractCheckArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_303bb7ffb160(AbstractCheck[] abstractCheckArray) {
      setFastBreakAControlState(abstractCheckArray);
   }

   public static AbstractCheck[] getFastBreakAControlState() {
      return Vulcan_N;
   }

   // Legacy entry retained for reflective and external callers.
   public static AbstractCheck[] method_cf8b2fe6b225() {
      return getFastBreakAControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
