package me.frep.vulcan.spigot.command.impl;
import me.frep.vulcan.spigot.Vulcan;

import me.frep.vulcan.spigot.config.Config;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import me.frep.vulcan.spigot.command.CommandManager;

public class AlertsCommand extends CommandManager implements CommandExecutor {
   private static final long b = 43914477867672L;
   private static final String d = "vulcan.alerts";

   @Override
   public boolean onCommand(CommandSender commandSender, Command command2, String var3, String[] stringArray) {
      long var7 = 0x5A2BA66CB6ABL;
      long var9 = 0x5170699F4DA3L;
      if (!(commandSender instanceof Player)) {
         String canT_EXECUTE_FROM_CONSOLE = Config.CANT_EXECUTE_FROM_CONSOLE;

         this.sendMessage(commandSender, (Long)var7, canT_EXECUTE_FROM_CONSOLE);
         return true;
      }

      Player player = (Player)commandSender;

      if (player.hasPermission("vulcan.alerts")) {
         Vulcan.INSTANCE.getAlertManager().toggleAlerts(player, (Long)var9);
      } else {
         String nO_PERMISSION = Config.NO_PERMISSION;
         this.sendMessage(commandSender, (Long)var7, nO_PERMISSION);
      }
      return true;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
