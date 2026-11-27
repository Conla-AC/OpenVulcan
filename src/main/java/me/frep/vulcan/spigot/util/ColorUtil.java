package me.frep.vulcan.spigot.util;
import me.frep.vulcan.spigot.util.ServerUtil;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import me.frep.vulcan.spigot.config.Config;
import net.md_5.bungee.api.ChatColor;

public final class ColorUtil {
   private static final long a = 106372193939718L;
   
   public static String translate(int var0, int var1, String var2, int var3) {
      java.lang.String var21;
      
      String var8 = var2;
      
      String var19 = var8.replaceAll("%prefix%", Config.PREFIX);
      String var13 = "P0Xptb";
      
      if (!ServerUtil.isHigherThan1_16()) {
         return ChatColor.translateAlternateColorCodes('&', var19);
      }

      Pattern pattern = Pattern.compile("#[a-fA-F0-9]{6}");
      Matcher matcher2 = pattern.matcher(var19);

      do {
         if (!matcher2.find()) {
            var8 = var19.replace('&', '§');
            var21 = var8;
            break;
         }

         String var16 = var19.substring(matcher2.start(), matcher2.end());
         var19 = var19.replace(var16, ChatColor.of(var16) + "");
         matcher2 = pattern.matcher(var19);
         var21 = var13;
      } while (var3 <= 0);

      return var21;
   }

   private ColorUtil() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   private static UnsupportedOperationException a(UnsupportedOperationException unsupportedOperationException) {
      return unsupportedOperationException;
   }

}
