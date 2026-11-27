package me.frep.vulcan.spigot.util;
import me.frep.vulcan.spigot.SchedulerUtil;
import me.frep.vulcan.spigot.Vulcan;
import me.frep.vulcan.spigot.util.BlockUtil;
import me.frep.vulcan.spigot.util.ServerUtil;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.protocol.player.ClientVersion;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerHeldItemChange;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPing;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerPlayerPositionAndLook;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerWindowConfirmation;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.data.manager.PlayerDataManager;
import me.frep.vulcan.spigot.util.MathUtil;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.BlockFace;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import me.frep.vulcan.spigot.data.processor.ActionProcessor;
import me.frep.vulcan.spigot.data.processor.PositionProcessor;

public final class PlayerUtil {
   private static int Vulcan_G = 0;
   private static final long a = 103624409670313L;

   public static int getPing(Player player2) {
      try {
         return PacketEvents.getAPI().getPlayerManager().getPing(player2);
      } catch (Exception exception) {
         return 0;
      }
   }

   public static void sendPacket(PlayerData playerData, PacketWrapper packetWrapper) {
      PacketEvents.getAPI().getProtocolManager().sendPacket(playerData.getUser().getChannel(), packetWrapper);
   }

   public static boolean is1_17(PlayerData playerData) {
      return playerData.getUser().getClientVersion().isNewerThanOrEquals(ClientVersion.V_1_17);
   }

   public static boolean is1_9(PlayerData playerData) {
      return playerData.getUser().getClientVersion().isNewerThan(ClientVersion.V_1_9);
   }

   public static boolean is1_13(PlayerData playerData) {
      return playerData.getUser().getClientVersion().isNewerThanOrEquals(ClientVersion.V_1_13);
   }

   public static void sendTransaction(PlayerData playerData, int var1) {
      sendPacket(playerData, (PacketWrapper)new WrapperPlayServerWindowConfirmation(0, (short)var1, false));
   }

   public static void sendPing(PlayerData playerData, int var1) {
      sendPacket(playerData, (PacketWrapper)new WrapperPlayServerPing(var1));
   }

   public static boolean isSwimming(long var0, PlayerData playerData) {
      if (playerData.getPlayer() == null) {
         return false;
      }

      return ServerUtil.isHigherThan1_13()
      && playerData.getPlayer().isSwimming();
   }

   public static boolean isFullyStuckModern(int var0, int var1, int var2, PlayerData playerData) {
      if ((playerData.getPositionProcessor().getNearbyBlocksModern() != null)
         && (!playerData.getPositionProcessor().getNearbyBlocksModern().isEmpty())) {
         return ((Material)playerData.getPositionProcessor().getNearbyBlocksModern().get(16)).isSolid() && ((Material)playerData.getPositionProcessor().getNearbyBlocksModern().get(19)).isSolid();
      }

      return false;
   }

   public static boolean isFullyStuck(long var0, PlayerData playerData) {
      PositionProcessor positionProcessor = playerData.getPositionProcessor();

      if (positionProcessor.getNearbyBlocks() != null) {
         positionProcessor = playerData.getPositionProcessor();

         if (!positionProcessor.getNearbyBlocks().isEmpty()) {
            positionProcessor = playerData.getPositionProcessor();

            if (((Material)positionProcessor.getNearbyBlocks().get(16)).isSolid()) {
               positionProcessor = playerData.getPositionProcessor();

               if (((Material)positionProcessor.getNearbyBlocks().get(19)).isSolid()) {
                  return true;
               }
            }

            return false;
         }
      }

      return false;
   }

   public static boolean isPartiallyStuckModern(long var0, PlayerData playerData) {
      long var6 = var0;

      var6 = a ^ var6;

      PositionProcessor positionProcessor = playerData.getPositionProcessor();

      if (positionProcessor.getNearbyBlocksModern() != null) {
         positionProcessor = playerData.getPositionProcessor();

         boolean var20 = positionProcessor.getNearbyBlocksModern().isEmpty();
         if (var6 > 0L) {
            if (var20) {
               return false;
            }

            positionProcessor = playerData.getPositionProcessor();

            var20 = ((Material)positionProcessor.getNearbyBlocksModern().get(16)).isSolid();
         }

         if (!var20) {
            positionProcessor = playerData.getPositionProcessor();

            if (!((Material)positionProcessor.getNearbyBlocksModern().get(19)).isSolid()) {
               return false;
            }
         }

         return true;
      }

      return false;
   }

   public static boolean isPartiallyStuck(long var0, PlayerData playerData) {
      PositionProcessor positionProcessor = playerData.getPositionProcessor();

      if (positionProcessor.getNearbyBlocks() != null) {
         positionProcessor = playerData.getPositionProcessor();

         if (!positionProcessor.getNearbyBlocks().isEmpty()) {
            positionProcessor = playerData.getPositionProcessor();

            if (!((Material)positionProcessor.getNearbyBlocks().get(16)).isSolid()) {
               positionProcessor = playerData.getPositionProcessor();

               if (!((Material)positionProcessor.getNearbyBlocks().get(19)).isSolid()) {
                  return false;
               }
            }

            return true;
         }
      }

      return false;
   }

   public static boolean hasDolphinsGrace(PlayerData playerData, long var1) {
      if (playerData.getPlayer() == null) {
         return false;
      }

      return ServerUtil.isHigherThan1_13()
      && playerData.getPlayer().hasPotionEffect(PotionEffectType.DOLPHINS_GRACE);
   }

   public static boolean isInBubbleColumnModern(PlayerData playerData, long var1) {
      PositionProcessor positionProcessor = playerData.getPositionProcessor();

      if (positionProcessor.getNearbyBlocksModern() != null) {
         positionProcessor = playerData.getPositionProcessor();

         if (!positionProcessor.getNearbyBlocksModern().isEmpty()) {
            positionProcessor = playerData.getPositionProcessor();

            if (!BlockUtil.isBubbleColumn((org.bukkit.Material)((Material)((Material)positionProcessor.getNearbyBlocksModern().get(16))))) {
               positionProcessor = playerData.getPositionProcessor();

               if (!BlockUtil.isBubbleColumn((org.bukkit.Material)((Material)((Material)positionProcessor.getNearbyBlocksModern().get(19))))) {
                  return false;
               }
            }

            return true;
         }
      }

      return false;
   }

   public static double getYawDiff(Player player2, Player player3) {
      return Math.abs(180.0F - Math.abs(player2.getLocation().getYaw() - player3.getLocation().getYaw()));
   }

   public static boolean isInBubbleColumn(PlayerData playerData, long var1) {
      long var7 = var1;
      var7 = a ^ var7;

      PositionProcessor positionProcessor = playerData.getPositionProcessor();

      if (positionProcessor.getNearbyBlocks() != null) {
         positionProcessor = playerData.getPositionProcessor();

         boolean var22 = positionProcessor.getNearbyBlocks().isEmpty();
         if (var7 >= 0L) {
            if (var22) {
               return false;
            }

            positionProcessor = playerData.getPositionProcessor();

            var22 = BlockUtil.isBubbleColumn((org.bukkit.Material)((Material)((Material)positionProcessor.getNearbyBlocks().get(16))));
         }

         if (!var22) {
            positionProcessor = playerData.getPositionProcessor();

            if (!BlockUtil.isBubbleColumn((org.bukkit.Material)((Material)((Material)positionProcessor.getNearbyBlocks().get(19))))) {
               return false;
            }
         }

         return true;
      }

      return false;
   }

   public static List getBlocksBelowModern(long var0, PlayerData playerData) {
      LinkedList blocksBelowModern = new LinkedList();

      List<Material> nearbyBlocksModern = playerData.getPositionProcessor().getNearbyBlocksModern();

      if (nearbyBlocksModern != null && !nearbyBlocksModern.isEmpty()) {
         blocksBelowModern.add(nearbyBlocksModern.get(0));
         blocksBelowModern.add(nearbyBlocksModern.get(1));
         blocksBelowModern.add(nearbyBlocksModern.get(2));
         blocksBelowModern.add(nearbyBlocksModern.get(12));
         blocksBelowModern.add(nearbyBlocksModern.get(13));
         blocksBelowModern.add(nearbyBlocksModern.get(14));
         blocksBelowModern.add(nearbyBlocksModern.get(24));
         blocksBelowModern.add(nearbyBlocksModern.get(25));
         blocksBelowModern.add(nearbyBlocksModern.get(26));
      }
      return blocksBelowModern;
   }

   public static List getBlocksAboveGlitchedModern(long var0, PlayerData playerData) {
      LinkedList blocksAboveGlitchedModern = new LinkedList();

      List<Material> nearbyBlocksModern = playerData.getPositionProcessor().getNearbyBlocksModern();

      if (nearbyBlocksModern != null && !nearbyBlocksModern.isEmpty()) {
         blocksAboveGlitchedModern.add(nearbyBlocksModern.get(6));
         blocksAboveGlitchedModern.add(nearbyBlocksModern.get(7));
         blocksAboveGlitchedModern.add(nearbyBlocksModern.get(8));
         blocksAboveGlitchedModern.add(nearbyBlocksModern.get(18));
         blocksAboveGlitchedModern.add(nearbyBlocksModern.get(19));
         blocksAboveGlitchedModern.add(nearbyBlocksModern.get(20));
         blocksAboveGlitchedModern.add(nearbyBlocksModern.get(30));
         blocksAboveGlitchedModern.add(nearbyBlocksModern.get(31));
         blocksAboveGlitchedModern.add(nearbyBlocksModern.get(32));
      }
      return blocksAboveGlitchedModern;
   }

   public static List getBlocksAboveGlitchedLegacy(long var0, PlayerData playerData) {
      LinkedList blocksAboveGlitchedLegacy = new LinkedList();

      List<Material> nearbyBlocks = playerData.getPositionProcessor().getNearbyBlocks();

      if (nearbyBlocks != null && !nearbyBlocks.isEmpty()) {
         blocksAboveGlitchedLegacy.add(nearbyBlocks.get(6));
         blocksAboveGlitchedLegacy.add(nearbyBlocks.get(7));
         blocksAboveGlitchedLegacy.add(nearbyBlocks.get(8));
         blocksAboveGlitchedLegacy.add(nearbyBlocks.get(18));
         blocksAboveGlitchedLegacy.add(nearbyBlocks.get(19));
         blocksAboveGlitchedLegacy.add(nearbyBlocks.get(20));
         blocksAboveGlitchedLegacy.add(nearbyBlocks.get(30));
         blocksAboveGlitchedLegacy.add(nearbyBlocks.get(31));
         blocksAboveGlitchedLegacy.add(nearbyBlocks.get(32));
      }
      return blocksAboveGlitchedLegacy;
   }

   public static List getBlocksBelow(long var0, PlayerData playerData) {
      LinkedList blocksBelow2 = new LinkedList();

      List<Material> nearbyBlocks = playerData.getPositionProcessor().getNearbyBlocks();

      if (nearbyBlocks != null && !nearbyBlocks.isEmpty()) {
         blocksBelow2.add(nearbyBlocks.get(0));
         blocksBelow2.add(nearbyBlocks.get(1));
         blocksBelow2.add(nearbyBlocks.get(2));
         blocksBelow2.add(nearbyBlocks.get(12));
         blocksBelow2.add(nearbyBlocks.get(13));
         blocksBelow2.add(nearbyBlocks.get(14));
         blocksBelow2.add(nearbyBlocks.get(24));
         blocksBelow2.add(nearbyBlocks.get(25));
         blocksBelow2.add(nearbyBlocks.get(26));
      }
      return blocksBelow2;
   }

   public static List getBlocksAroundModern(PlayerData playerData, long var1) {
      LinkedList blocksAroundModern = new LinkedList();

      List<Material> nearbyBlocksModern = playerData.getPositionProcessor().getNearbyBlocksModern();

      if (nearbyBlocksModern != null && !nearbyBlocksModern.isEmpty()) {
         blocksAroundModern.add(nearbyBlocksModern.get(3));
         blocksAroundModern.add(nearbyBlocksModern.get(4));
         blocksAroundModern.add(nearbyBlocksModern.get(5));
         blocksAroundModern.add(nearbyBlocksModern.get(6));
         blocksAroundModern.add(nearbyBlocksModern.get(7));
         blocksAroundModern.add(nearbyBlocksModern.get(8));
         blocksAroundModern.add(nearbyBlocksModern.get(15));
         blocksAroundModern.add(nearbyBlocksModern.get(16));
         blocksAroundModern.add(nearbyBlocksModern.get(17));
         blocksAroundModern.add(nearbyBlocksModern.get(18));
         blocksAroundModern.add(nearbyBlocksModern.get(19));
         blocksAroundModern.add(nearbyBlocksModern.get(20));
         blocksAroundModern.add(nearbyBlocksModern.get(27));
         blocksAroundModern.add(nearbyBlocksModern.get(28));
         blocksAroundModern.add(nearbyBlocksModern.get(29));
         blocksAroundModern.add(nearbyBlocksModern.get(30));
         blocksAroundModern.add(nearbyBlocksModern.get(31));
         blocksAroundModern.add(nearbyBlocksModern.get(32));
      }
      return blocksAroundModern;
   }

   public static List getBlocksAround(PlayerData playerData, long var1) {
      LinkedList blocksAround = new LinkedList();

      List<Material> nearbyBlocks = playerData.getPositionProcessor().getNearbyBlocks();

      if (nearbyBlocks != null && !nearbyBlocks.isEmpty()) {
         blocksAround.add(nearbyBlocks.get(3));
         blocksAround.add(nearbyBlocks.get(4));
         blocksAround.add(nearbyBlocks.get(5));
         blocksAround.add(nearbyBlocks.get(6));
         blocksAround.add(nearbyBlocks.get(7));
         blocksAround.add(nearbyBlocks.get(8));
         blocksAround.add(nearbyBlocks.get(15));
         blocksAround.add(nearbyBlocks.get(16));
         blocksAround.add(nearbyBlocks.get(17));
         blocksAround.add(nearbyBlocks.get(18));
         blocksAround.add(nearbyBlocks.get(19));
         blocksAround.add(nearbyBlocks.get(20));
         blocksAround.add(nearbyBlocks.get(27));
         blocksAround.add(nearbyBlocks.get(28));
         blocksAround.add(nearbyBlocks.get(29));
         blocksAround.add(nearbyBlocks.get(30));
         blocksAround.add(nearbyBlocks.get(31));
         blocksAround.add(nearbyBlocks.get(32));
      }
      return blocksAround;
   }

   public static List getBlocksAbove(long var0, PlayerData playerData) {
      LinkedList blocksAbove = new LinkedList();

      List<Material> nearbyBlocks = playerData.getPositionProcessor().getNearbyBlocks();

      if (nearbyBlocks != null && !nearbyBlocks.isEmpty()) {
         blocksAbove.add(nearbyBlocks.get(9));
         blocksAbove.add(nearbyBlocks.get(10));
         blocksAbove.add(nearbyBlocks.get(11));
         blocksAbove.add(nearbyBlocks.get(21));
         blocksAbove.add(nearbyBlocks.get(22));
         blocksAbove.add(nearbyBlocks.get(23));
         blocksAbove.add(nearbyBlocks.get(33));
         blocksAbove.add(nearbyBlocks.get(34));
         blocksAbove.add(nearbyBlocks.get(35));
      }
      return blocksAbove;
   }

   public static List getBlocksAboveModern(long var0, PlayerData playerData) {
      LinkedList blocksAboveModern = new LinkedList();

      List<Material> nearbyBlocksModern = playerData.getPositionProcessor().getNearbyBlocksModern();

      if (nearbyBlocksModern != null && !nearbyBlocksModern.isEmpty()) {
         blocksAboveModern.add(nearbyBlocksModern.get(9));
         blocksAboveModern.add(nearbyBlocksModern.get(10));
         blocksAboveModern.add(nearbyBlocksModern.get(11));
         blocksAboveModern.add(nearbyBlocksModern.get(21));
         blocksAboveModern.add(nearbyBlocksModern.get(22));
         blocksAboveModern.add(nearbyBlocksModern.get(23));
         blocksAboveModern.add(nearbyBlocksModern.get(33));
         blocksAboveModern.add(nearbyBlocksModern.get(34));
         blocksAboveModern.add(nearbyBlocksModern.get(35));
      }
      return blocksAboveModern;
   }

   public static boolean isRiptiding(PlayerData playerData, long var1) {
      if (playerData.getPlayer() == null) {
         return false;
      }

      return ServerUtil.isHigherThan1_13()
      && playerData.getPlayer().isRiptiding();
   }

   public static boolean isGliding(long var0, PlayerData playerData) {
      if (playerData.getPlayer() == null) {
         return false;
      }

      return ServerUtil.isHigherThan1_9()
      && playerData.getPlayer().isGliding();
   }

   public static int getPotionLevel(Player player2, PotionEffectType potionEffectType, long var2) {
      int id = potionEffectType.getId();

      for (PotionEffect potionEffect : player2.getActivePotionEffects()) {
         if (id == potionEffect.getType().getId()) {
            return potionEffect.getAmplifier() + 1;
         }
      }

      return 0;
   }

   public static boolean isOnIceModern(PlayerData playerData, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue = var7 ^ 97948974633206L;

      PositionProcessor positionProcessor = playerData.getPositionProcessor();

      if (positionProcessor.getNearbyBlocksModern() != null) {
         positionProcessor = playerData.getPositionProcessor();

         if (!positionProcessor.getNearbyBlocksModern().isEmpty()) {
            positionProcessor = playerData.getPositionProcessor();

            if (!BlockUtil.isIce((Material)((Material)positionProcessor.getNearbyBlocksModern().get(13)), (Long)xorValue)) {
               positionProcessor = playerData.getPositionProcessor();

               if (!BlockUtil.isIce(positionProcessor.getBlockBelow2Modern(), (Long)xorValue)) {
                  positionProcessor = playerData.getPositionProcessor();

                  if (!BlockUtil.isIce(positionProcessor.getBlockBelow3Modern(), (Long)xorValue)) {
                     return false;
                  }
               }
            }

            return true;
         }
      }

      return false;
   }

   public static boolean isOnIce(long var0, PlayerData playerData) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue2 = var7 ^ 130464410365766L;

      PositionProcessor positionProcessor = playerData.getPositionProcessor();

      if (positionProcessor.getNearbyBlocks() != null) {
         positionProcessor = playerData.getPositionProcessor();

         if (!positionProcessor.getNearbyBlocks().isEmpty()) {
            positionProcessor = playerData.getPositionProcessor();

            if (!BlockUtil.isIce((Material)((Material)positionProcessor.getNearbyBlocks().get(13)), (Long)xorValue2)) {
               positionProcessor = playerData.getPositionProcessor();

               if (!BlockUtil.isIce(positionProcessor.getBlockBelow2(), (Long)xorValue2)) {
                  positionProcessor = playerData.getPositionProcessor();

                  if (!BlockUtil.isIce(positionProcessor.getBlockBelow3(), (Long)xorValue2)) {
                     return false;
                  }
               }
            }

            return true;
         }
      }

      return false;
   }

   public static boolean isInWebModern(PlayerData playerData, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue3 = var7 ^ 103506094103255L;

      PositionProcessor positionProcessor = playerData.getPositionProcessor();

      if (positionProcessor.getNearbyBlocksModern() != null) {
         positionProcessor = playerData.getPositionProcessor();

         if (!positionProcessor.getNearbyBlocksModern().isEmpty()) {
            positionProcessor = playerData.getPositionProcessor();

            if (!BlockUtil.isCobweb((org.bukkit.Material)((Material)((Material)positionProcessor.getNearbyBlocksModern().get(16))), (long)((Long)xorValue3))) {
               positionProcessor = playerData.getPositionProcessor();

               if (!BlockUtil.isCobweb((org.bukkit.Material)((Material)((Material)positionProcessor.getNearbyBlocksModern().get(19))), (long)((Long)xorValue3))) {
                  return false;
               }
            }

            return true;
         }
      }

      return false;
   }

   public static boolean isInWeb(long var0, PlayerData playerData) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue4 = var6 ^ 38074043513613L;

      PositionProcessor positionProcessor = playerData.getPositionProcessor();

      if (positionProcessor.getNearbyBlocks() != null) {
         positionProcessor = playerData.getPositionProcessor();

         if (!positionProcessor.getNearbyBlocks().isEmpty()) {
            positionProcessor = playerData.getPositionProcessor();

            if (!BlockUtil.isCobweb((org.bukkit.Material)((Material)((Material)positionProcessor.getNearbyBlocks().get(16))), (long)((Long)xorValue4))) {
               positionProcessor = playerData.getPositionProcessor();

               if (!BlockUtil.isCobweb((org.bukkit.Material)((Material)((Material)positionProcessor.getNearbyBlocks().get(19))), (long)((Long)xorValue4))) {
                  return false;
               }
            }

            return true;
         }
      }

      return false;
   }

   public static boolean isInLiquidModern(long var0, PlayerData playerData) {
      PositionProcessor positionProcessor = playerData.getPositionProcessor();

      if (positionProcessor.getNearbyBlocksModern() != null) {
         positionProcessor = playerData.getPositionProcessor();

         if (!positionProcessor.getNearbyBlocksModern().isEmpty()) {
            positionProcessor = playerData.getPositionProcessor();

            if (!BlockUtil.isLiquid((Material)positionProcessor.getNearbyBlocksModern().get(16))) {
               positionProcessor = playerData.getPositionProcessor();

               if (!BlockUtil.isLiquid((Material)positionProcessor.getNearbyBlocksModern().get(19))) {
                  return false;
               }
            }

            return true;
         }
      }

      return false;
   }

   public static boolean isInLiquid(PlayerData playerData, long var1) {
      PositionProcessor positionProcessor = playerData.getPositionProcessor();

      if (positionProcessor.getNearbyBlocks() != null) {
         positionProcessor = playerData.getPositionProcessor();

         if (!positionProcessor.getNearbyBlocks().isEmpty()) {
            positionProcessor = playerData.getPositionProcessor();

            if (!BlockUtil.isLiquid((Material)positionProcessor.getNearbyBlocks().get(16))) {
               positionProcessor = playerData.getPositionProcessor();

               if (!BlockUtil.isLiquid((Material)positionProcessor.getNearbyBlocks().get(19))) {
                  return false;
               }
            }

            return true;
         }
      }

      return false;
   }

   public static boolean isOnClimbableModern(long var0, PlayerData playerData) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue5 = var6 ^ 32016151017500L;

      PositionProcessor positionProcessor = playerData.getPositionProcessor();

      if (positionProcessor.getNearbyBlocksModern() != null) {
         positionProcessor = playerData.getPositionProcessor();

         if (!positionProcessor.getNearbyBlocksModern().isEmpty()) {
            positionProcessor = playerData.getPositionProcessor();

            if (BlockUtil.isClimbable((Material)((Material)positionProcessor.getNearbyBlocksModern().get(16)), (Long)xorValue5)) {
               positionProcessor = playerData.getPositionProcessor();

               if (BlockUtil.isClimbable((Material)((Material)positionProcessor.getNearbyBlocksModern().get(19)), (Long)xorValue5)) {
                  return true;
               }
            }

            return false;
         }
      }

      return false;
   }

   public static boolean isOnClimbable(long var0, PlayerData playerData) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue6 = var7 ^ 27488924286086L;

      PositionProcessor positionProcessor = playerData.getPositionProcessor();

      if (positionProcessor.getNearbyBlocks() != null) {
         positionProcessor = playerData.getPositionProcessor();

         if (!positionProcessor.getNearbyBlocks().isEmpty()) {
            positionProcessor = playerData.getPositionProcessor();

            if (BlockUtil.isClimbable((Material)((Material)positionProcessor.getNearbyBlocks().get(16)), (Long)xorValue6)) {
               positionProcessor = playerData.getPositionProcessor();

               if (BlockUtil.isClimbable((Material)((Material)positionProcessor.getNearbyBlocks().get(19)), (Long)xorValue6)) {
                  return true;
               }
            }

            return false;
         }
      }

      return false;
   }

   public static int getSpeed(LivingEntity livingEntity, long var1) {
      for (PotionEffect potionEffect : livingEntity.getActivePotionEffects()) {
         if (potionEffect.getType().toString().toLowerCase().contains("speed")) {
            return potionEffect.getAmplifier() + 1;
         }
      }

      return 0;
   }

   public static boolean isBridging(BlockPlaceEvent blockPlaceEvent, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue7 = var6 ^ 3845729662603L;
      long xorValue8 = var6 ^ 121940837698333L;
      long xorValue9 = var6 ^ 116116572252319L;

      Player player2 = blockPlaceEvent.getPlayer();
      if (blockPlaceEvent.getBlock().getType().isSolid()
         && (!BlockUtil.isPath(blockPlaceEvent.getBlock().getType()))
         && (!BlockUtil.isFarmland(blockPlaceEvent.getBlock(), (Long)xorValue8))
         && (!BlockUtil.isSand((Long)xorValue9, blockPlaceEvent.getBlock().getType()))
         && (!BlockUtil.isConcretePowder((long)((Long)xorValue7), (org.bukkit.Material)(blockPlaceEvent.getBlock().getType())))
         && (!BlockUtil.isGravel(blockPlaceEvent.getBlock().getType()))) {
         PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player2));
         if (playerData != null) {
            Material material;
            if (ServerUtil.isHigherThan1_13()) {
               material = playerData.getPositionProcessor().getBlockBelow2Modern();
            } else {
               material = playerData.getPositionProcessor().getBlockBelow2();
            }

            BlockFace blockFace = blockPlaceEvent.getBlockAgainst().getFace(blockPlaceEvent.getBlock());
            double var20 = blockPlaceEvent.getBlockAgainst().getX();
            double var22 = blockPlaceEvent.getBlockAgainst().getY();
            double var24 = blockPlaceEvent.getBlockAgainst().getZ();

            double var26 = playerData.getPositionProcessor().getX();

            double var28 = playerData.getPositionProcessor().getY();

            double var30 = playerData.getPositionProcessor().getZ();
            double var63 = Math.abs(var20 - var26);

            final java.lang.Double var10003Arg1 = Math.abs(var24 - var30);
            java.lang.Double var10003Arg0 = var63;

            double var32 = MathUtil.hypot(var10003Arg0, var10003Arg1);

            List blocksBelow = playerData.getPositionProcessor().getBlocksBelow();
            if (blocksBelow == null) {
               return false;
            }

            int var35 = (int)blocksBelow.stream().filter(((java.util.function.Predicate<org.bukkit.Material>) (BlockUtil::isAir))).count();
            if (material != null && blockFace != null && blockFace != BlockFace.UP) {
               return BlockUtil.isAir(material) && var32 < 2.25 && var22 < var28 && var35 > 6;
            }
         }

         return false;
      }

      return false;
   }

   public static boolean isFullySubmergedModern(PlayerData playerData, long var1) {
      PositionProcessor positionProcessor = playerData.getPositionProcessor();

      if (positionProcessor.getNearbyBlocksModern() != null) {
         positionProcessor = playerData.getPositionProcessor();

         if (!positionProcessor.getNearbyBlocksModern().isEmpty()) {
            positionProcessor = playerData.getPositionProcessor();

            if (BlockUtil.isLiquid((Material)positionProcessor.getNearbyBlocksModern().get(16))) {
               positionProcessor = playerData.getPositionProcessor();

               if (BlockUtil.isLiquid((Material)positionProcessor.getNearbyBlocksModern().get(19))) {
                  return true;
               }
            }

            return false;
         }
      }

      return false;
   }

   public static boolean isFullySubmerged(PlayerData playerData, int var1, int var2, int var3) {
      if ((playerData.getPositionProcessor().getNearbyBlocks() != null)
         && (!playerData.getPositionProcessor().getNearbyBlocks().isEmpty())) {
         return BlockUtil.isLiquid((Material)playerData.getPositionProcessor().getNearbyBlocks().get(16))
         && BlockUtil.isLiquid((Material)playerData.getPositionProcessor().getNearbyBlocks().get(19));
      }

      return false;
   }

   public static boolean isHoldingTridentWithRiptide(PlayerData playerData, long var1) {
      if (playerData.getPlayer() == null || !ServerUtil.isHigherThan1_13()) {
         return false;
      }

      return playerData.getPlayer().getInventory().getItemInMainHand().getType().toString().contains("TRIDENT")
      && (playerData.getPlayer().getInventory().getItemInMainHand().getEnchantmentLevel(Enchantment.RIPTIDE) > 0)
      || playerData.getPlayer().getInventory().getItemInOffHand().getType().toString().contains("TRIDENT")
      && (playerData.getPlayer().getInventory().getItemInOffHand().getEnchantmentLevel(Enchantment.RIPTIDE) > 0);
   }

   public static void shuffleHotbar(Player player2) {
      int var5 = ThreadLocalRandom.current().nextInt(8);
      PlayerDataManager playerDataManager = Vulcan.INSTANCE.getPlayerDataManager();

      sendPacket(playerDataManager.getPlayerData((org.bukkit.entity.Player)(player2)), (PacketWrapper)new WrapperPlayServerHeldItemChange(var5));
   }

   public static float getBaseSpeed(PlayerData playerData, long var1, float var3) {
      float var20 = playerData.getActionProcessor().getSpeedAmplifier() * 0.0675F;

      PositionProcessor positionProcessor = playerData.getPositionProcessor();

      if ((var3 + (var20 + (positionProcessor.getWalkSpeed() - 0.2F) * 3.5F)) < var3) {
         ActionProcessor actionProcessor = playerData.getActionProcessor();

         return var3 + actionProcessor.getSpeedAmplifier() * 0.0675F;
      }

      return var3;
   }

   public static void method_7c7538289bdb(long var0, PlayerData playerData) {
      long var6 = var0;
      PlayerData playerData2 = playerData;
      var6 = a ^ var6;

      if (playerData2.getPlayer() == null) { return; }

      World world = playerData2.getPlayer().getWorld();

      double var11 = playerData2.getPlayer().getLocation().getX();

      double var13 = playerData2.getPlayer().getLocation().getY();

      double var15 = playerData2.getPlayer().getLocation().getZ();
      float var17 = (float)ThreadLocalRandom.current().nextDouble(360.0) - 180.0F;
      float var18 = (float)ThreadLocalRandom.current().nextDouble(180.0) - 90.0F;
      Location location = new Location(world, var11, var13, var15, var17, var18);
      if (var6 > 0L) {
         if (Vulcan.INSTANCE.method_4e4356ff6d51()) {
            WrapperPlayServerPlayerPositionAndLook wrapperPlayServerPlayerPositionAndLook = new WrapperPlayServerPlayerPositionAndLook(
               location.getX(), location.getY(), location.getZ(), location.getYaw(), location.getPitch(), (byte)0, 69, false
            );

            playerData2.getUser().sendPacket(wrapperPlayServerPlayerPositionAndLook);
         } else {
            SchedulerUtil.runTask((Runnable)(((java.lang.Runnable) (() -> {
                  playerData2.getPlayer().teleport(location, TeleportCause.UNKNOWN);
            }))));
         }
      }
   }

   public static void rotateRandomly(Player player2, long var1) {
      Player player3 = player2;

      PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player3));
      if ((playerData == null || playerData.getPlayer() == null)) { return; }

      World world = player3.getWorld();
      double var12 = player3.getLocation().getX();
      double var14 = player3.getLocation().getY();
      double var16 = player3.getLocation().getZ();
      float var18 = (float)ThreadLocalRandom.current().nextDouble(360.0) - 180.0F;
      float var19 = (float)ThreadLocalRandom.current().nextDouble(180.0) - 90.0F;
      Location location = new Location(world, var12, var14, var16, var18, var19);
      if (Vulcan.INSTANCE.method_4e4356ff6d51()) {
         WrapperPlayServerPlayerPositionAndLook wrapperPlayServerPlayerPositionAndLook = new WrapperPlayServerPlayerPositionAndLook(
            location.getX(), location.getY(), location.getZ(), location.getYaw(), location.getPitch(), (byte)0, 69, false
         );

         playerData.getUser().sendPacket(wrapperPlayServerPlayerPositionAndLook);
      } else {
         SchedulerUtil.runTask((Runnable)(((java.lang.Runnable) (() -> player3.teleport(location, TeleportCause.UNKNOWN)))));
      }

      return;
   }

   public static boolean isWearingNetherite(PlayerData playerData, long var1) {
      if (ServerUtil.isHigherThan1_16()
         && (playerData.getPlayer() != null)) {
         if (playerData.getPlayer().getInventory().getHelmet() != null) {
            return playerData.getPlayer().getInventory().getHelmet().getType() == Material.NETHERITE_HELMET;
         }

         if (playerData.getPlayer().getInventory().getChestplate() != null) {
            return playerData.getPlayer().getInventory().getChestplate().getType() == Material.NETHERITE_CHESTPLATE;
         }

         if (playerData.getPlayer().getInventory().getLeggings() != null) {
            return playerData.getPlayer().getInventory().getLeggings().getType() == Material.NETHERITE_LEGGINGS;
         }

         if (playerData.getPlayer().getInventory().getBoots() != null) {
            return playerData.getPlayer().getInventory().getBoots().getType() == Material.NETHERITE_BOOTS;
         }

         return false;
      }

      return false;
   }

   private PlayerUtil() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static void setPlayerUtilControlState(int var0) {
      Vulcan_G = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_38cc029c523e(int var0) {
      setPlayerUtilControlState(var0);
   }

   public static int getPlayerUtilControlState() {
      return Vulcan_G;
   }

   // Legacy entry retained for reflective and external callers.
   public static int method_f68414393973() {
      return getPlayerUtilControlState();
   }

   public static int method_4b95e254ffc5() {
      return 109;
   }

   private static UnsupportedOperationException a(UnsupportedOperationException unsupportedOperationException) {
      return unsupportedOperationException;
   }
}
