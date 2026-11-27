package me.frep.vulcan.spigot.command.impl;
import me.frep.vulcan.spigot.Vulcan;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import me.frep.vulcan.spigot.config.Config;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import me.frep.vulcan.spigot.command.CommandManager;

public class PunishLogs extends CommandManager implements CommandExecutor {
   private final ExecutorService logsExecutor = Executors.newSingleThreadExecutor();
   private static final long b = 92351333023800L;
   private static final String[] d = new String[]{
      ".)", " &8- &7", "%player%", "/punishments.txt", "\\[", "was punished", "\\]", "vulcan.punishlogs", "%player%"
   };

   @Override
   public boolean onCommand(CommandSender commandSender, Command command2, String var3, String[] stringArray) {
      long var7 = 0x5A2BA66CB6ABL;
      if (!commandSender.hasPermission("vulcan.punishlogs")) {
         String nO_PERMISSION = Config.NO_PERMISSION;

         this.sendMessage(commandSender, (Long)var7, nO_PERMISSION);
         return true;
      }

      if (stringArray.length < 1) {
         String punisH_LOGS_SYNTAX = Config.PUNISH_LOGS_SYNTAX;
         this.sendMessage(commandSender, (Long)var7, punisH_LOGS_SYNTAX);
      } else {
         this.logsExecutor.execute(((java.lang.Runnable) (() -> {
               long var5x = 0x5A2BA66CB6ABL;
               String var10000 = null;
               String var8 = stringArray[0];
               StringBuilder stringBuilder = new StringBuilder().append(Vulcan.INSTANCE.getPlugin().getDataFolder());
               String[] stringArray2 = d;
               String var9x = stringBuilder.append("/punishments.txt").toString();
               File file = new File(var9x);
               if (!file.exists()) {
                  String nO_LOGS_FILE = Config.NO_LOGS_FILE;

                  this.sendMessage(commandSender, (Long)var5x, nO_LOGS_FILE);
            } else {
                  try {
                     ArrayList arrayList = new ArrayList();
                     Scanner scanner = new Scanner(file);

                     while (scanner.hasNext()) {
                        String var13 = scanner.nextLine();
                        if (var13.toLowerCase().contains(var8.toLowerCase()) && var13.toLowerCase().contains("was punished")) {
                           arrayList.add(var13);
                     }
                  }

                     ArrayList arrayList2 = new ArrayList();

                     for (String var15 : ((java.lang.Iterable<String>) (java.lang.Iterable<?>) arrayList)) {
                        var10000 = var15.replaceAll("-", "");
                        stringArray2 = d;
                        String var16 = var10000.replaceAll("\\[", "").replaceAll("\\]", "");
                        arrayList2.add(var16);
                  }

                     Collections.reverse(arrayList2);
                     int var25 = 1;
                     if (arrayList.isEmpty()) {
                        String nO_LOGS = Config.NO_LOGS;

                        this.sendMessage(commandSender, (Long)var5x, nO_LOGS);
                  } else {
                        this.sendMessage(commandSender, (Long)var5x, Config.PUNISH_LOGS_HEADER_FOOTER.replaceAll("%player%", stringArray[0]));

                        for (String var27 : ((java.lang.Iterable<String>) (java.lang.Iterable<?>) arrayList2)) {
                           this.sendMessage(commandSender, (Long)var5x, ((" &8- &7" + var25 + ".)" + var27)));
                           var25++;
                     }

                        this.sendMessage(commandSender, (Long)var5x, Config.PUNISH_LOGS_HEADER_FOOTER.replaceAll("%player%", stringArray[0]));
                  }
               } catch (FileNotFoundException fileNotFoundException) {
                     fileNotFoundException.printStackTrace();
               }
            }
         })));
      }
      return true;
   }

   private static Exception a(Exception exception) {
      return exception;
   }
}
