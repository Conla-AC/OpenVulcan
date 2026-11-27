package me.frep.vulcan.spigot.util;
import me.frep.vulcan.spigot.Vulcan;
import me.frep.vulcan.spigot.util.ColorUtil;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.manager.server.ServerVersion;
import io.github.retrooper.packetevents.util.SpigotReflectionUtil;
import java.util.logging.Level;
import java.util.logging.Logger;
import me.frep.vulcan.spigot.config.Config;
import org.bukkit.Bukkit;
import org.bukkit.command.ConsoleCommandSender;

public final class ServerUtil {
   private static final boolean higherThan1_7 = getServerVersion().isNewerThan(ServerVersion.V_1_7_10);
   private static final boolean higherThan1_8 = getServerVersion().isNewerThanOrEquals(ServerVersion.V_1_8);
   private static final boolean higherThan1_9 = getServerVersion().isNewerThanOrEquals(ServerVersion.V_1_9);
   private static final boolean lowerThan1_13 = getServerVersion().isOlderThan(ServerVersion.V_1_13);
   private static final boolean lowerThan1_8 = getServerVersion().isOlderThan(ServerVersion.V_1_8);
   private static final boolean lowerThan1_9 = getServerVersion().isOlderThan(ServerVersion.V_1_9);
   private static final boolean higherThan1_13 = getServerVersion().isNewerThan(ServerVersion.V_1_13);
   private static final boolean higherThan1_16 = getServerVersion().isNewerThanOrEquals(ServerVersion.V_1_16);
   private static final boolean higherThan1_12 = getServerVersion().isNewerThanOrEquals(ServerVersion.V_1_12);
   private static final boolean higherThan1_11 = getServerVersion().isNewerThanOrEquals(ServerVersion.V_1_11);
   private static final boolean higherThan1_17 = getServerVersion().isNewerThanOrEquals(ServerVersion.V_1_17);
   private static final boolean higherThan1_14 = getServerVersion().isNewerThanOrEquals(ServerVersion.V_1_14);
   private static final boolean higherThan1_18 = getServerVersion().isNewerThanOrEquals(ServerVersion.V_1_18);
   private static final boolean higherThan1_19 = getServerVersion().isNewerThanOrEquals(ServerVersion.V_1_19);
   private static final boolean Vulcan_q = getServerVersion().isNewerThanOrEquals(ServerVersion.V_1_20);
   private static final boolean Vulcan_v = getServerVersion().isNewerThanOrEquals(ServerVersion.V_1_20_2);
   private static final boolean Vulcan_x = getServerVersion().isOlderThan(ServerVersion.V_1_21);
   private static final boolean Vulcan_X = getServerVersion().isNewerThanOrEquals(ServerVersion.V_1_12_2);
   private static final boolean Vulcan_F = getServerVersion().isNewerThanOrEquals(ServerVersion.V_1_21_2);
   private static String Vulcan_P = "P0Xptb";
   private static final long a = 73101676113424L;

   public static double getTPS(long var0) {
      return Vulcan.INSTANCE.method_4e4356ff6d51() ? 20.0 : Math.min(20.0, SpigotReflectionUtil.getTPS());
   }

   public static void logError(int var0, String var1, int var2) {
      long xorValue = ((long)var0 << 32 | (long)var2 << 32 >>> 32) ^ a;
      long xorValue2 = xorValue ^ 83801466665070L;
      int var11 = (int)((xorValue ^ 83801466665070L) >>> 32);
      int var12 = (int)(xorValue2 << 32 >>> 48);
      int var13 = (int)(xorValue2 << 48 >>> 48);
      Logger logger = Vulcan.INSTANCE.getLogger();
      Level info = Level.INFO;
      short var10003 = (short)var12;

      final java.lang.Integer var10007Arg3 = Integer.valueOf((short)var13);
      java.lang.Integer var10007Arg1 = Integer.valueOf(var10003);
      java.lang.Integer var10007Arg0 = var11;

      logger.log(info, ColorUtil.translate(var10007Arg0, var10007Arg1, var1, var10007Arg3));
   }

   public static void log(String var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue3 = var7 ^ 117451366204650L;
      int var9 = (int)((var7 ^ 117451366204650L) >>> 32);
      int var10 = (int)(xorValue3 << 32 >>> 48);
      int var11 = (int)(xorValue3 << 48 >>> 48);
      Logger logger = Vulcan.INSTANCE.getLogger();
      Level info2 = Level.INFO;
      short var10003 = (short)var10;

      final java.lang.Integer var10007Arg3_ = Integer.valueOf((short)var11);
      java.lang.Integer var10007Arg1_ = Integer.valueOf(var10003);
      java.lang.Integer var10007Arg0_ = var9;

      logger.log(info2, ColorUtil.translate(var10007Arg0_, var10007Arg1_, var0, var10007Arg3_));
   }

   public static ServerVersion getServerVersion() {
      return PacketEvents.getAPI().getServerManager().getVersion();
   }

   public static boolean isFoliaServer() {
      try {
         Class.forName("io.papermc.paper.threadedregions.RegionizedServer");
         return true;
      } catch (ClassNotFoundException classNotFoundException) {
         return false;
      }
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_e10218415f2e() {
      return isFoliaServer();
   }

   public static boolean isHigherThan1_17() {
      return higherThan1_17;
   }

   public static boolean isHigherThan1_19() {
      return higherThan1_19;
   }

   public static boolean isHigherThan1_14() {
      return higherThan1_14;
   }

   public static boolean isHigherThan1_11() {
      return higherThan1_11;
   }

   public static boolean isHigherThan1_7() {
      return higherThan1_7;
   }

   public static boolean isLowerThan1_9() {
      return lowerThan1_9;
   }

   public static boolean isHigherThan1_8() {
      return higherThan1_8;
   }

   public static boolean isHigherThan1_13() {
      return higherThan1_13;
   }

   public static boolean isHigherThan1_16() {
      return higherThan1_16;
   }

   public static boolean isHigherThan1_9() {
      return higherThan1_9;
   }

   public static boolean isLowerThan1_13() {
      return lowerThan1_13;
   }

   public static boolean isLowerThan1_8() {
      return lowerThan1_8;
   }

   public static boolean isHigherThan1_18() {
      return higherThan1_18;
   }

   public static boolean method_83e54afeab87() {
      return Vulcan_x;
   }

   public static boolean method_afaed3ece28f() {
      return Vulcan_q;
   }

   public static boolean method_d10541bb2803() {
      return Vulcan_v;
   }

   public static void debug(Object var0, long var1) {
      if (Config.DEBUG) {
         broadcast("&c[!] &7" + var0);
      }
   }

   public static void dispatchCommand(String var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue4 = var7 ^ 138473496709807L;
      int var9 = (int)((var7 ^ 138473496709807L) >>> 32);
      int var10 = (int)(xorValue4 << 32 >>> 48);
      int var11 = (int)(xorValue4 << 48 >>> 48);
      ConsoleCommandSender consoleSender = Bukkit.getConsoleSender();
      short var10002 = (short)var10;

      final java.lang.Integer var10006Arg3 = Integer.valueOf((short)var11);
      java.lang.Integer var10006Arg1 = Integer.valueOf(var10002);
      java.lang.Integer var10006Arg0 = var9;

      Bukkit.dispatchCommand(consoleSender, ColorUtil.translate(var10006Arg0, var10006Arg1, var0, var10006Arg3));
   }

   public static void broadcast(String var0) {
      long var10001 = 0xB240449D5C6L;
      int var3 = (int)((0xB240449D5C6L) >>> 32);
      int var4 = (int)(var10001 << 32 >>> 48);
      int var5 = (int)(var10001 << 48 >>> 48);
      short var7 = (short)var4;

      final java.lang.Integer var10005Arg3 = Integer.valueOf((short)var5);
      java.lang.Integer var10005Arg1 = Integer.valueOf(var7);
      java.lang.Integer var10005Arg0 = var3;

      Bukkit.broadcastMessage(ColorUtil.translate(var10005Arg0, var10005Arg1, var0, var10005Arg3));
   }

   public static boolean isHigherThan1_12() {
      return higherThan1_12;
   }

   public static boolean isServerOlderThan1_17() {
      return getServerVersion().isOlderThan(ServerVersion.V_1_17);
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_ccbb08cd3b3d() {
      return isServerOlderThan1_17();
   }

   public static boolean method_9481f50d005b() {
      return Vulcan_X;
   }

   public static boolean method_70fde569966f() {
      return Vulcan_F;
   }

   private ServerUtil() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   static {
   }

   public static void setServerUtilControlState(String var0) {
      Vulcan_P = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_d7c98cca4f1e(String var0) {
      setServerUtilControlState(var0);
   }

   public static String method_6378ea30dc81() {
      return Vulcan_P;
   }

   private static UnsupportedOperationException a(UnsupportedOperationException unsupportedOperationException) {
      return unsupportedOperationException;
   }
}
