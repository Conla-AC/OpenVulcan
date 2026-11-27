package me.frep.vulcan.spigot.command.tab;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import me.frep.vulcan.spigot.config.Config;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.util.StringUtil;
import org.jetbrains.annotations.NotNull;

public class VulcanTabCompleter implements TabCompleter {
   private static boolean Vulcan_W = true;
   private static final long a = 71972162852136L;

   @Nullable
   @Override
   public List onTabComplete(@NotNull CommandSender commandSender, @NotNull Command command2, @NotNull String var3, String[] stringArray) { if (stringArray.length == 1) {
         ArrayList arrayList = new ArrayList();

         arrayList.add("help");
         arrayList.add("profile");
         arrayList.add("ban");
         arrayList.add("reload");
         arrayList.add("disablecheck");
         arrayList.add("violations");
         arrayList.add("cps");
         arrayList.add("kb");
         arrayList.add("reset");
         arrayList.add("knockback");
         arrayList.add("connection");
         arrayList.add("freeze");
         arrayList.add("rotate");
         arrayList.add("shuffle");
         arrayList.add("top");
         return StringUtil.copyPartialMatches(stringArray[0], arrayList, new ArrayList());
      }

      return stringArray.length == 2 && stringArray[0].equalsIgnoreCase("disablecheck")
      ? StringUtil.copyPartialMatches(stringArray[0], Config.ENABLED_CHECKS.keySet(), new ArrayList())
      : null;
   }

   public static void setVulcanTabCompleterControlState(boolean var0) {
      Vulcan_W = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_c37a248745e8(boolean var0) {
      setVulcanTabCompleterControlState(var0);
   }

   public static boolean getVulcanTabCompleterControlState() {
      return Vulcan_W;
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_0ea15e677c5d() {
      return getVulcanTabCompleterControlState();
   }

   public static boolean method_f3893703de8b() {
      return false;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
