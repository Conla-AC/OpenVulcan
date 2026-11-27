package me.frep.vulcan.spigot.command;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.spigot.config.Config;
import org.bukkit.command.CommandSender;
import me.frep.vulcan.spigot.util.ColorUtil;

public class CommandManager {
   private static int[] Vulcan_a;
   private static final long a = 95373217765085L;
   private static final String[] c;

   public void sendMessage(CommandSender commandSender, long var2, String var4) {
      long var10 = var2;

      var10 = a ^ var10;
      long xorValue = var10 ^ 8462912288176L;
      int var13 = (int)((var10 ^ 8462912288176L) >>> 32);
      int var14 = (int)(xorValue << 32 >>> 48);
      int var15 = (int)(xorValue << 48 >>> 48);
      int[] intArray = getCommandManagerControlState();
      short var10005 = (short)var14;

      final java.lang.String prefix2 = Config.PREFIX;
      final java.lang.Integer var10009Arg3 = Integer.valueOf((short)var15);
      java.lang.Integer var10009Arg1 = Integer.valueOf(var10005);
      java.lang.Integer var10009Arg0 = var13;

      String var10003 = var4.replaceAll(
         "%prefix%", ColorUtil.translate(var10009Arg0, var10009Arg1, prefix2, var10009Arg3)
      );
      var10005 = (short)var14;

      final java.lang.Integer var10007Arg3 = Integer.valueOf((short)var15);
      java.lang.Integer var10007Arg1 = Integer.valueOf(var10005);
      java.lang.Integer var10007Arg0 = var13;

      commandSender.sendMessage(ColorUtil.translate(var10007Arg0, var10007Arg1, var10003, var10007Arg3));

      if (intArray == null) {
         AbstractCheck.setControlSentinel(true);
      }
   }

   public void sendLine(long var1, CommandSender commandSender) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue2 = var9 ^ 12575347842143L;

      final java.lang.Long var13Arg1 = xorValue2;

      this.sendMessage(commandSender, var13Arg1, "&7&m---»--*-------------------------------------*--«---");
   }

   public static void setCommandManagerControlState(int[] intArray2) {
      Vulcan_a = intArray2;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_8e6894e0d6c0(int[] intArray2) {
      setCommandManagerControlState(intArray2);
   }

   public static int[] getCommandManagerControlState() {
      return Vulcan_a;
   }

   // Legacy entry retained for reflective and external callers.
   public static int[] method_290f1f05a6ef() {
      return getCommandManagerControlState();
   }

   static {
      setCommandManagerControlState((int[])(new int[4]));
      c = new String[]{"&7&m---\u00bb--*-------------------------------------*--\u00ab---", "%prefix%"};
   }

   private static RuntimeException b(RuntimeException runtimeException) {
      return runtimeException;
   }
}
