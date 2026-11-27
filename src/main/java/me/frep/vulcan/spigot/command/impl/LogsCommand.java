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
import org.bukkit.entity.Player;
import me.frep.vulcan.spigot.command.CommandManager;
import me.frep.vulcan.spigot.util.ColorUtil;

public class LogsCommand extends CommandManager implements CommandExecutor {
   private final ExecutorService logsExecutor = Executors.newSingleThreadExecutor();
   private static final long b = 47142679726165L;
   private static final String[] d = new String[]{
      "%%__RESOURCE__%%",
      "%max-pages%",
      "%player%",
      "&r",
      " 1",
      "%page%",
      "vulcan.logs",
      "%%__USER__%%",
      "%page%",
      "%max-pages%",
      "%player%",
      "/violations.txt",
      "logs ",
      "%%__NONCE__%%"
   };

   @Override
   public boolean onCommand(CommandSender commandSender, Command command2, String var3, String[] stringArray) {
      long var7 = 0x5A2BA66CB6ABL;
      if (!commandSender.hasPermission("vulcan.logs")) {
         String nO_PERMISSION = Config.NO_PERMISSION;

         this.sendMessage(commandSender, (Long)var7, nO_PERMISSION);
         return true;
      }

      if (stringArray.length != 2) {
         switch (stringArray.length) {
            case 0:
            String logS_COMMAND_SYNTAX = Config.LOGS_COMMAND_SYNTAX;

            final java.lang.Long var12Arg1 = var7;
            final java.lang.String var12Arg2 = logS_COMMAND_SYNTAX;
            this.sendMessage(commandSender, var12Arg1, var12Arg2);
            break;
            case 1:
            if (commandSender instanceof Player) {
               ((Player)commandSender).performCommand("logs " + stringArray[0] + " 1");
            } else {
               String logS_COMMAND_SYNTAX2 = Config.LOGS_COMMAND_SYNTAX;

               this.sendMessage(commandSender, (Long)var7, logS_COMMAND_SYNTAX2);
            }
         }
      } else {
         this.logsExecutor
         .execute(
            ((java.lang.Runnable) (() -> {
               long var5x = 0x5A2BA66CB6ABL;
               long var10001 = 0xB240449D5C6L;
               int var7x = (int)((0xB240449D5C6L) >>> 32);
               int var8 = (int)(var10001 << 32 >>> 48);
               int var9 = (int)(var10001 << 48 >>> 48);
               String var11x = stringArray[0];
               int var12x = Integer.parseInt(stringArray[1]);
               StringBuilder stringBuilder = new StringBuilder().append(Vulcan.INSTANCE.getPlugin().getDataFolder());
               String[] stringArray2 = d;
               String var13x = stringBuilder.append("/violations.txt").toString();

               File file = new File(var13x);
               if (!file.exists()) {
                  String nO_LOGS_FILE = Config.NO_LOGS_FILE;

                  this.sendMessage(commandSender, (Long)var5x, nO_LOGS_FILE);
            } else {
                  try {
                     ArrayList arrayList = new ArrayList();
                     Scanner scanner = new Scanner(file);

                     while (scanner.hasNext()) {
                        String var17 = scanner.nextLine();
                        if (var17.toLowerCase().contains(var11x.toLowerCase())) {
                           arrayList.add(var17);
                     }
                  }

                     Collections.reverse(arrayList);
                     if (arrayList.isEmpty()) {
                        this.sendMessage(commandSender, (Long)var5x, Config.LOGS_COMMAND_NO_LOGS.replaceAll("%player%", var11x));
                  } else {
                        int var29 = (int)Math.ceil(arrayList.size() / 10.0);
                        if (var12x > var29) {
                           this.sendMessage(commandSender, (Long)var5x, Config.NO_PAGE.replaceAll("%page%", Integer.toString(var12x)).replaceAll("%player%", var11x));
                     }

                        stringArray2 = d;

                        this.sendMessage(commandSender, (Long)var5x, Config.LOGS_COMMAND_HEADER_FOOTER
                        .replaceAll("%player%", var11x)
                        .replaceAll("%page%", Integer.toString(var12x))
                        .replaceAll("%max-pages%", Integer.toString(var29)));
                        int var18 = 0;

                        for (int var19 = (var12x - 1) * 10; var19 < var12x * 10; var19++) {
                           if (var19 < arrayList.size()) {
                              if (var18 > 0) {
                                 short var10002 = (short)var8;
                                 java.lang.Integer var10006Arg0 = null;
                                 java.lang.Integer var10006Arg1 = null;
                                 final java.lang.String var10006Arg2 = "&r";
                                 final java.lang.Integer var10006Arg3 = Integer.valueOf((short)var9);
                                 var10006Arg1 = Integer.valueOf(var10002);
                                 var10006Arg0 = var7x;

                                 commandSender.sendMessage(ColorUtil.translate(var10006Arg0, var10006Arg1, "&r", var10006Arg3));
                           }

                              String var33 = Config.LOGS_COMMAND_COLOR + (String)arrayList.get(var19);
                              short var10004 = (short)var8;
                              java.lang.Integer var34Arg0 = null;
                              java.lang.Integer var34Arg1 = null;
                              final java.lang.String var34Arg2 = var33;
                              final java.lang.Integer var34Arg3 = Integer.valueOf((short)var9);
                              var34Arg1 = Integer.valueOf(var10004);
                              var34Arg0 = var7x;

                              commandSender.sendMessage(
                              ColorUtil.translate(var34Arg0, var34Arg1, var34Arg2, var34Arg3)
                           );
                              var18++;
                        }
                     }

                        stringArray2 = d;

                        this.sendMessage(commandSender, (Long)var5x, Config.LOGS_COMMAND_HEADER_FOOTER
                        .replaceAll("%player%", var11x)
                        .replaceAll("%page%", Integer.toString(var12x))
                        .replaceAll("%max-pages%", Integer.toString(var29)));
                  }
               } catch (FileNotFoundException fileNotFoundException) {
                     fileNotFoundException.printStackTrace();
               }
            }
         }))
         );
      }
      return true;
   }

   public static String spigot() {
      return "%%__USER__%%";
   }

   public static String nonce() {
      return "%%__NONCE__%%";
   }

   public static String resource() {
      return "%%__RESOURCE__%%";
   }

   private static Exception a(Exception exception) {
      return exception;
   }
}
