package me.frep.vulcan.spigot.jday;
import me.frep.vulcan.spigot.SchedulerUtil;
import me.frep.vulcan.spigot.Vulcan;

import java.util.Iterator;
import me.frep.vulcan.api.event.VulcanJudgementDayEndEvent;
import me.frep.vulcan.api.event.VulcanJudgementDayStartEvent;
import me.frep.vulcan.spigot.config.Config;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import me.frep.vulcan.spigot.jday.config.JDayConfig;
import me.frep.vulcan.spigot.util.ServerUtil;

public class JDay {
   private static String Vulcan_m = null;
   private static final long a = 23164730748240L;
   private static final String[] b = new String[]{
      ".Date",
      ".wasOnline",
      ".Reason",
      ".Date",
      "PendingUsers",
      "%player%",
      "jday-pending",
      "BannedUsers.",
      "%player%",
      ".Name",
      "%amount%",
      "PendingUsers",
      ".ExecutedBy",
      ".Name",
      "jday-pending",
      ".ExecutedBy",
      "jday-banned",
      ".UUID",
      ".Reason",
      ".wasOnline",
      ".UUID",
      "BannedUsers.",
      "PendingUsers.",
      "PendingUsers."
   };

   public static void executeBanWave() {
      Vulcan.INSTANCE.getJudgementExecutor().execute(((java.lang.Runnable) (() -> {
            FileConfiguration fileConfiguration = null;
            String[] stringArray = b;
            JDayConfig jdayconfig = new JDayConfig("jday-pending");
            JDayConfig jdayconfig2 = new JDayConfig("jday-banned");

            if ((jdayconfig.getConfigFile().getConfigurationSection("PendingUsers") != null)
            && (jdayconfig.getConfigFile().getConfigurationSection("PendingUsers").getKeys(false) != null)) {
               if (Config.ENABLE_API) {
                  Bukkit.getPluginManager().callEvent(new VulcanJudgementDayStartEvent());
            }

               Config.JDAY_STARTED_BROADCAST.forEach(((java.util.function.Consumer<java.lang.String>) (ServerUtil::broadcast)));
               int var5 = 0;

               fileConfiguration = jdayconfig.getConfigFile();
               stringArray = b;

               for (String var7 : fileConfiguration.getConfigurationSection("PendingUsers").getKeys(false)) {
                  fileConfiguration = jdayconfig.getConfigFile();
                  String var10001 = "";
                  stringArray = b;
                  String string = fileConfiguration.getString((var10001 + "PendingUsers." + var7 + ".Name"));

                  String string2 = jdayconfig.getConfigFile().getString("PendingUsers." + var7 + ".UUID");

                  String string3 = jdayconfig.getConfigFile().getString("PendingUsers." + var7 + ".Reason");

                  String string4 = jdayconfig.getConfigFile().getString("PendingUsers." + var7 + ".ExecutedBy");

                  String string5 = jdayconfig.getConfigFile().getString("PendingUsers." + var7 + ".wasOnline");

                  String string6 = jdayconfig.getConfigFile().getString("PendingUsers." + var7 + ".Date");

                  SchedulerUtil.runTask((Runnable)(((java.lang.Runnable) (() -> Config.JDAY_COMMANDS.forEach(((java.util.function.Consumer<java.lang.String>) (var1 -> {
                     long var4x = 0x34A894B33179L;

                     ServerUtil.dispatchCommand(var1.replaceAll("%player%", string), (Long)var4x);
               })))))));
                  Config.JDAY_BROADCAST.forEach(((java.util.function.Consumer<java.lang.String>) (var1 -> ServerUtil.broadcast(var1.replaceAll("%player%", string)))));

                  jdayconfig2.getConfigFile().set("BannedUsers." + var7 + ".Name", string);

                  jdayconfig2.getConfigFile().set("BannedUsers." + var7 + ".UUID", string2);

                  jdayconfig2.getConfigFile().set("BannedUsers." + var7 + ".Date", string6);

                  jdayconfig2.getConfigFile().set("BannedUsers." + var7 + ".Reason", string3);

                  jdayconfig2.getConfigFile().set("BannedUsers." + var7 + ".ExecutedBy", string4);

                  jdayconfig2.getConfigFile().set("BannedUsers." + var7 + ".wasOnline", string5);

                  jdayconfig2.saveConfigFile();
                  var5++;

                  try {
                     Thread.sleep(Config.JDAY_COOLDOWN);
               } catch (InterruptedException interruptedException) {
                     interruptedException.printStackTrace();
               }
            }

               if (Config.ENABLE_API) {
                  Bukkit.getPluginManager().callEvent(new VulcanJudgementDayEndEvent());
            }

               int var36 = var5;
               Config.JDAY_END_BROADCAST.forEach(((java.util.function.Consumer<java.lang.String>) (var1 -> ServerUtil.broadcast(var1.replaceAll("%amount%", Integer.toString(var36))))));

               jdayconfig.getConfigFile().set("PendingUsers", null);

               jdayconfig.saveConfigFile();
               Vulcan.INSTANCE.getPlugin().saveConfig();
               return;
         }
      })));
   }

   public static boolean isInBanWave(Player player, long var1) {
      JDayConfig jdayconfig = new JDayConfig("jday-pending");

      if (jdayconfig.getConfigFile().getConfigurationSection("PendingUsers") == null) {
         return false;
      }

      Iterator keysIterator = jdayconfig.getConfigFile().getConfigurationSection("PendingUsers").getKeys(false).iterator();
      return (keysIterator.hasNext()) && (((String)keysIterator.next()).equalsIgnoreCase(player.getUniqueId().toString()));
   }

   public static int getAmountToBan(long var0) {
      JDayConfig jdayconfig = new JDayConfig("jday-pending");
      int amountToBan = 0;

      if (jdayconfig.getConfigFile().getConfigurationSection("PendingUsers") == null) {
         return 0;
      }

      for (String var16 : jdayconfig.getConfigFile().getConfigurationSection("PendingUsers").getKeys(false)) {
         amountToBan++;
      }

      return amountToBan;
   }

   public static void setJDayControlState(String var0) {
      Vulcan_m = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_0fefdd400916(String var0) {
      setJDayControlState(var0);
   }

   public static String getJDayControlState() {
      return Vulcan_m;
   }

   // Legacy entry retained for reflective and external callers.
   public static String method_032e2165ec09() {
      return getJDayControlState();
   }

   private static Exception a(Exception exception) {
      return exception;
   }
}
