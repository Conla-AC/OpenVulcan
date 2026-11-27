package me.frep.vulcan.spigot.command.impl;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Set;
import java.util.UUID;
import me.frep.vulcan.spigot.config.Config;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import me.frep.vulcan.spigot.command.CommandManager;
import me.frep.vulcan.spigot.jday.JDay;
import me.frep.vulcan.spigot.jday.config.JDayConfig;

public class JDayCommand extends CommandManager implements CommandExecutor {
   private static final long b = 18947356868669L;
   private static final String[] d = new String[]{
      "%name%",
      "No Reason Specified.",
      ".ExecutedBy",
      ".Name",
      ".Date",
      "add",
      "%player%",
      ".UUID",
      "list",
      "PendingUsers",
      "jday-pending",
      ".wasOnline",
      "remove",
      ".UUID",
      "vulcan.jday",
      ".ExecutedBy",
      ".Reason",
      ".Date",
      "PendingUsers.",
      ".Name",
      "PendingUsers.",
      "%player%",
      "PendingUsers",
      "execute",
      "jday-pending",
      ".Reason"
   };

   @Override
   public boolean onCommand(CommandSender commandSender, Command command2, String var3, String[] stringArray) {
      long var7 = 0x5A2BA66CB6ABL;
      long var9 = 0x460726BFE034L;
      if (!commandSender.hasPermission("vulcan.jday")) {
         String nO_PERMISSION = Config.NO_PERMISSION;

         this.sendMessage(commandSender, (Long)var7, nO_PERMISSION);
         return true;
      }

      if (stringArray.length == 0) {
         String jdaY_COMMAND_SYNTAX = Config.JDAY_COMMAND_SYNTAX;

         this.sendMessage(commandSender, (Long)var7, jdaY_COMMAND_SYNTAX);
         return true;
      }

      String var10000 = stringArray[0];

      if (var10000.equalsIgnoreCase("execute")) {
         final java.lang.Long var21Arg0 = var9;

         if (JDay.getAmountToBan(var21Arg0) == 0) {
            String jdaY_NO_PENDING_BANS = Config.JDAY_NO_PENDING_BANS;
            this.sendMessage(commandSender, (Long)var7, jdaY_NO_PENDING_BANS);
         } else {
            JDay.executeBanWave();
         }
         return true;
      }

      var10000 = stringArray[0];
      if (var10000.equalsIgnoreCase("add")) {
         if (stringArray.length < 2) {
            String jdaY_COMMAND_SYNTAX2 = Config.JDAY_COMMAND_SYNTAX;

            this.sendMessage(commandSender, (Long)var7, jdaY_COMMAND_SYNTAX2);
            return true;
         }

         OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer(stringArray[1]);

         JDayConfig jdayconfig = new JDayConfig("jday-pending");
         StringBuilder stringBuilder = new StringBuilder();

         for (int var16 = 2; var16 < stringArray.length; var16++) {
            stringBuilder.append(stringArray[var16]).append(" ");
         }

         String var15 = stringBuilder.toString();
         if (!var15.isEmpty() && !var15.equals(" ")) {
            var15 = stringBuilder.toString();
         } else {
            var15 = "No Reason Specified.";
         }

         int var68 = var15.length();
         var15 = var15.substring(0, var68 - 1);

         FileConfiguration configFile = jdayconfig.getConfigFile();
         StringBuilder stringBuilder2 = new StringBuilder();

         configFile.set(stringBuilder2.append("PendingUsers.").append(offlinePlayer.getUniqueId()).append(".Name").toString(), offlinePlayer.getName());

         jdayconfig.getConfigFile().set("PendingUsers." + offlinePlayer.getUniqueId() + ".UUID", offlinePlayer.getUniqueId().toString());

         jdayconfig.getConfigFile().set("PendingUsers." + offlinePlayer.getUniqueId() + ".Date", Calendar.getInstance().getTime().toString());

         jdayconfig.getConfigFile().set("PendingUsers." + offlinePlayer.getUniqueId() + ".Reason", var15);

         jdayconfig.getConfigFile().set("PendingUsers." + offlinePlayer.getUniqueId() + ".ExecutedBy", commandSender.getName());

         jdayconfig.saveConfigFile();
         String var17 = stringArray[1];

         this.sendMessage(commandSender, (Long)var7, Config.JDAY_ADDED_TO_LIST.replaceAll("%player%", var17));

         return true;
      }

      if (stringArray[0].equalsIgnoreCase("list")) {
         JDayConfig jdayconfig2 = new JDayConfig("jday-pending");
         if ((jdayconfig2.getConfigFile() != null && jdayconfig2.getConfigFile().getConfigurationSection("PendingUsers") != null)) {
            FileConfiguration configFile2 = jdayconfig2.getConfigFile();
            Set keys = configFile2.getConfigurationSection("PendingUsers").getKeys(false);
            if (keys.isEmpty()) {
               String jdaY_NO_PENDING_BANS2 = Config.JDAY_NO_PENDING_BANS;

               this.sendMessage(commandSender, (Long)var7, jdaY_NO_PENDING_BANS2);
               return true;
            }
            ArrayList arrayList = new ArrayList();
            for (String var69 : ((java.lang.Iterable<String>) (java.lang.Iterable<?>) keys)) {
               FileConfiguration configFile3 = jdayconfig2.getConfigFile();
               String var87 = "";

               String string = configFile3.getString((var87 + "PendingUsers." + var69 + ".Name"));
               arrayList.add(string);
            }
            String jdaY_LIST_HEADER_FOOTER = Config.JDAY_LIST_HEADER_FOOTER;
            this.sendMessage(commandSender, (Long)var7, jdaY_LIST_HEADER_FOOTER);
            for (String var70 : ((java.lang.Iterable<String>) (java.lang.Iterable<?>) arrayList)) {
               this.sendMessage(commandSender, (Long)var7, Config.JDAY_LIST_FORMAT.replaceAll("%name%", var70));
            }
            jdaY_LIST_HEADER_FOOTER = Config.JDAY_LIST_HEADER_FOOTER;
            this.sendMessage(commandSender, (Long)var7, jdaY_LIST_HEADER_FOOTER);
            return true;
         }
      } else {
         if (!stringArray[0].equalsIgnoreCase("remove")) {
            String jdaY_COMMAND_SYNTAX3 = Config.JDAY_COMMAND_SYNTAX;

            this.sendMessage(commandSender, (Long)var7, jdaY_COMMAND_SYNTAX3);
            return true;
         }
         if (stringArray.length == 1) {
            String jdaY_REMOVE_COMMAND_SYNTAX = Config.JDAY_REMOVE_COMMAND_SYNTAX;

            this.sendMessage(commandSender, (Long)var7, jdaY_REMOVE_COMMAND_SYNTAX);
            return true;
         }
         String var58 = stringArray[1];
         UUID uniqueId = Bukkit.getOfflinePlayer(var58).getUniqueId();
         JDayConfig jdayconfig3 = new JDayConfig("jday-pending");
         if ((jdayconfig3.getConfigFile() != null && jdayconfig3.getConfigFile().getConfigurationSection("PendingUsers") != null)) {
            FileConfiguration configFile4 = jdayconfig3.getConfigFile();
            Set keys2 = configFile4.getConfigurationSection("PendingUsers").getKeys(false);
            String var73 = uniqueId.toString();
            if (!keys2.contains(var73)) {
               String invaliD_TARGET = Config.INVALID_TARGET;

               this.sendMessage(commandSender, (Long)var7, invaliD_TARGET);
               return true;
            }
            jdayconfig3.getConfigFile().set("PendingUsers." + var73 + ".Name", null);
            jdayconfig3.getConfigFile().set("PendingUsers." + var73 + ".UUID", null);
            jdayconfig3.getConfigFile().set("PendingUsers." + var73 + ".Reason", null);
            jdayconfig3.getConfigFile().set("PendingUsers." + var73 + ".ExecutedBy", null);
            jdayconfig3.getConfigFile().set("PendingUsers." + var73 + ".wasOnline", null);
            jdayconfig3.getConfigFile().set("PendingUsers." + var73 + ".Date", null);
            jdayconfig3.getConfigFile().getConfigurationSection("PendingUsers").set(var73, null);
            jdayconfig3.saveConfigFile();
            this.sendMessage(commandSender, (Long)var7, Config.REMOVED_FROM_JDAY.replaceAll("%player%", var58));
            return true;
         }

         String jdaY_NO_PENDING_BANS3 = Config.JDAY_NO_PENDING_BANS;
         this.sendMessage(commandSender, (Long)var7, jdaY_NO_PENDING_BANS3);
         return true;
      }

      String jdaY_NO_PENDING_BANS4 = Config.JDAY_NO_PENDING_BANS;

      this.sendMessage(commandSender, (Long)var7, jdaY_NO_PENDING_BANS4);
      return true;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
