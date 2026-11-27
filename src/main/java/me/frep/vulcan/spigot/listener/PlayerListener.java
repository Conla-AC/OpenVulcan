package me.frep.vulcan.spigot.listener;
import me.frep.vulcan.spigot.Vulcan;

import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.alert.AlertManager;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import me.frep.vulcan.spigot.util.ColorUtil;
import me.frep.vulcan.spigot.util.ServerUtil;

public class PlayerListener implements Listener {
   private static int[] Vulcan_p;
   private static final long a = 120167948625654L;
   private static final String[] b;

   @EventHandler
   public void onJoin(PlayerJoinEvent playerJoinEvent) {
      long var4 = 0x5170699F4DA3L;
      int[] intArray2 = getPlayerListenerControlState();
      Player player2 = playerJoinEvent.getPlayer();
      int[] intArray = intArray2;
      boolean var25 = player2.hasPermission("vulcan.alerts");
      if (intArray != null) {
         if (var25) {
            var25 = Config.TOGGLE_ALERTS_ON_JOIN;
            if (Config.TOGGLE_ALERTS_ON_JOIN) {
               Vulcan.INSTANCE.getAlertManager().toggleAlerts(player2, (Long)var4);
            }
         }
         var25 = Config.JOIN_MESSAGE_ENABLED;
      }

      if (var25) {
         PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player2));
         if (playerData == null) {
            return;
         }

         Config.JOIN_MESSAGE.forEach(((java.util.function.Consumer<java.lang.String>) (var2x -> {
               long var10001 = 0xB240449D5C6L;
               int var5 = (int)((0xB240449D5C6L) >>> 32);
               int var6x = (int)(var10001 << 32 >>> 48);
               int var7x = (int)(var10001 << 48 >>> 48);

               String var10002 = var2x.replaceAll("%client-brand%", playerData.getClientBrand()).replaceAll("%player%", player2.getName());
               short var10004 = (short)var6x;
               java.lang.Integer var10006Arg0 = null;
               java.lang.Integer var10006Arg1 = null;
               final java.lang.String var10006Arg2 = var10002;
               final java.lang.Integer var10006Arg3 = Integer.valueOf((short)var7x);
               var10006Arg1 = Integer.valueOf(var10004);
               var10006Arg0 = var5;

               player2.sendMessage(ColorUtil.translate(var10006Arg0, var10006Arg1, var10006Arg2, var10006Arg3));
         })));
      }

      PlayerData playerData2 = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player2));

      if (intArray != null) {
         if (playerData2 == null) {
            return;
         }

         playerData2.getPositionProcessor().setSetbackX((Double)player2.getLocation().getX());

         playerData2.getPositionProcessor().setSetbackY((Double)player2.getLocation().getY());

         playerData2.getPositionProcessor().setSetbackZ((Double)player2.getLocation().getZ());

         playerData2.getPositionProcessor().setFirstJoinX((Double)player2.getLocation().getX());

         playerData2.getPositionProcessor().setFirstJoinY((Double)player2.getLocation().getY());
      }

      playerData2.getPositionProcessor().setFirstJoinZ((Double)player2.getLocation().getZ());
   }

   @EventHandler
   public void onQuit(PlayerQuitEvent playerQuitEvent) {
      Player player2 = playerQuitEvent.getPlayer();
      AlertManager alertManager = Vulcan.INSTANCE.getAlertManager();

      alertManager.getAlertsEnabled().remove(player2);
      int[] intArray3 = getPlayerListenerControlState();

      Vulcan.INSTANCE.getAlertManager().getVerboseEnabled().remove(player2);
      Vulcan.INSTANCE.method_e7847aa0a26f().remove(player2.getUniqueId());

      PlayerData playerData = Vulcan.INSTANCE.getPlayerDataManager().getPlayerData((org.bukkit.entity.Player)(player2));

      if (intArray3 != null && playerData == null) {
         return;
      }

      if (playerData.getPositionProcessor().isFrozen()) {
         alertManager = Vulcan.INSTANCE.getAlertManager();

         alertManager.sendMessage(Config.LOGGED_OUT_WHILE_FROZEN.replaceAll("%player%", player2.getName()));
         Config.LOGGED_OUT_FROZEN_COMMANDS
         .forEach(
            ((java.util.function.Consumer<java.lang.String>) (var1x -> {
               long var4x = 0x34A894B33179L;
               long var10001x = 0xB240449D5C6L;
               int var6x = (int)((0xB240449D5C6L) >>> 32);
               int var7x = (int)(var10001x << 32 >>> 48);
               int var8x = (int)(var10001x << 48 >>> 48);
               String var11x = var1x.replaceAll("%player%", player2.getName());
               short var10003 = (short)var7x;
               java.lang.Integer var10005Arg0 = null;
               java.lang.Integer var10005Arg1 = null;
               final java.lang.String var10005Arg2 = var11x;
               final java.lang.Integer var10005Arg3 = Integer.valueOf((short)var8x);
               var10005Arg1 = Integer.valueOf(var10003);
               var10005Arg0 = var6x;

               ServerUtil.dispatchCommand(ColorUtil.translate(var10005Arg0, var10005Arg1, var10005Arg2, var10005Arg3), (Long)var4x);
         }))
         );
      }

      if (intArray3 == null) {
         AbstractCheck.setControlSentinel(false);
      }
   }

   public static void setPlayerListenerControlState(int[] intArray4) {
      Vulcan_p = intArray4;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_c4743cd7a2e6(int[] intArray4) {
      setPlayerListenerControlState(intArray4);
   }

   public static int[] getPlayerListenerControlState() {
      return Vulcan_p;
   }

   // Legacy entry retained for reflective and external callers.
   public static int[] method_998a8916a2cf() {
      return getPlayerListenerControlState();
   }

   static {
      setPlayerListenerControlState((int[])(new int[2]));
      b = new String[]{"%client-brand%", "vulcan.alerts", "%player%", "%player%"};
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
