package me.frep.vulcan.spigot.util;

import com.google.common.collect.Lists;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.data.PlayerData;
import org.bukkit.util.NumberConversions;

public final class MathUtil {
   public static final double EXPANDER = Math.pow(2.0, 24.0);
   private static int Vulcan_f = 0;
   private static final long a = 21693686345587L;

   public static double hypot(double var0, double var2) {
      return Math.sqrt(var0 * var0 + var2 * var2);
   }

   public static double magnitude(double var0, double var2, double var4) {
      return Math.sqrt(var0 * var0 + var2 * var2 + var4 * var4);
   }

   public static String trim(double var0) {
      return new DecimalFormat("#.##").format(var0);
   }

   public static float distanceBetweenAngles(float var0, float var1) {
      float var7 = var0 % 360.0F;
      float var8 = var1 % 360.0F;
      float var9 = Math.abs(var7 - var8);
      return (float)Math.abs(Math.min(360.0 - var9, var9));
   }

   public static double getVariance(long var0, Collection<Long> collection) {
      int var10 = 0;
      double var11 = 0.0;

      double variance = 0.0;

      for (Number var18 : ((java.lang.Iterable<Number>) (java.lang.Iterable<?>) collection)) {
         var11 += var18.doubleValue();
         var10++;
      }

      double var15 = var11 / var10;

      for (Number var21 : ((java.lang.Iterable<Number>) (java.lang.Iterable<?>) collection)) {
         variance += Math.pow(var21.doubleValue() - var15, 2.0);
      }

      return variance;
   }

   public static double getStandardDeviation(long var0, Collection<Long> collection2) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue = var7 ^ 16649567879650L;

      double variance2 = getVariance((Long)xorValue, collection2);
      return Math.sqrt(variance2);
   }

   public static double getSkewness(long var0, Collection<Long> collection3) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue2 = var7 ^ 102096133879950L;

      double var12 = 0.0;
      int var14 = 0;
      ArrayList arrayList = Lists.newArrayList();

      for (Number var17 : ((java.lang.Iterable<Number>) (java.lang.Iterable<?>) collection3)) {
         var12 += var17.doubleValue();
         var14++;
         arrayList.add(var17.doubleValue());
      }

      Collections.sort(arrayList);
      double var24 = var12 / var14;
      double var18 = var14 % 2 != 0 ? (Double)arrayList.get(var14 / 2) : ((Double)arrayList.get((var14 - 1) / 2) + (Double)arrayList.get(var14 / 2)) / 2.0;

      double variance3 = getVariance((Long)xorValue2, collection3);
      return 3.0 * (var24 - var18) / variance3;
   }

   public static double getAverage(long var0, Collection<Long> collection4) { if (collection4 != null && !collection4.isEmpty()) {
         double var10 = 0.0;

         for (Number var13 : ((java.lang.Iterable<Number>) (java.lang.Iterable<?>) collection4)) {
            var10 += var13.doubleValue();
         }

         return var10 / collection4.size();
      }

      return 0.0;
   }

   public static double getKurtosis(long var0, Collection<Long> collection5) {
      double var10 = 0.0;

      int var12 = 0;

      for (Number var14 : ((java.lang.Iterable<Number>) (java.lang.Iterable<?>) collection5)) {
         var10 += var14.doubleValue();
         var12++;
      }

      if (var12 < 3.0) {
         return 0.0;
      }

      double var26 = var12 * (var12 + 1.0) / ((var12 - 1.0) * (var12 - 2.0) * (var12 - 3.0));
      double var15 = 3.0 * Math.pow(var12 - 1.0, 2.0) / ((var12 - 2.0) * (var12 - 3.0));
      double var17 = var10 / var12;
      double var19 = 0.0;
      double var21 = 0.0;

      for (Number var24 : ((java.lang.Iterable<Number>) (java.lang.Iterable<?>) collection5)) {
         var19 += Math.pow(var17 - var24.doubleValue(), 2.0);
         var21 += Math.pow(var17 - var24.doubleValue(), 4.0);
      }

      return var26 * (var21 / Math.pow(var19 / var10, 2.0)) - var15;
   }

   public static Number method_7a975ab4c3c5(Collection<? extends Number> values) {
      java.util.HashMap<Number, Integer> frequencies = new java.util.HashMap<>();
      for (Number value : values) {
         frequencies.put(value, frequencies.getOrDefault(value, 0) + 1);
      }
      return frequencies.entrySet().stream()
      .max(java.util.Map.Entry.comparingByValue())
      .orElseThrow(NullPointerException::new).getKey();
   }

   public static Double method_7628f5515a83(double[] values) {
      java.util.HashMap<Double, Integer> frequencies = new java.util.HashMap<>();
      java.util.Arrays.stream(values).forEach(value ->
         frequencies.put(value, frequencies.getOrDefault(value, 0) + 1));
      return frequencies.entrySet().stream()
      .max(java.util.Map.Entry.comparingByValue())
      .orElseThrow(NullPointerException::new).getKey();
   }

   public static double round(long var0, double var2, int var4) {
      return new BigDecimal(var2).setScale(var4, RoundingMode.HALF_UP).doubleValue();
   }

   public static int getMode(Collection collection6, long var1) {
      int mode = (Integer)collection6.toArray()[0];
      int var11 = 0;

      for (Number var13 : ((java.lang.Iterable<Number>) (java.lang.Iterable<?>) collection6)) {
         int var14 = 1;

         for (Number var16 : ((java.lang.Iterable<Number>) (java.lang.Iterable<?>) collection6)) {
            if (var16.equals(var13)) {
               var14++;
            }

            if (var14 > var11) {
               mode = (Integer)var13;
               var11 = var14;
            }
         }
      }

      return mode;
   }

   private static double getMedian(long var0, List list) {
      return list.size() % 2 == 0 ? ((Double)list.get(list.size() / 2) + (Double)list.get(list.size() / 2 - 1)) / 2.0 : (Double)list.get(list.size() / 2);
   }

   public static boolean isExponentiallySmall(Number var0, long var1) {
      return var0.doubleValue() < 1.0 && Double.toString(var0.doubleValue()).contains("E");
   }

   public static long method_a9e757888658(long var0, long var2, long var4) {
      long var13 = var4;
      var13 = a ^ var13;
      long xorValue3 = var13 ^ 21693686345587L;
      String var17 = ServerUtil.method_6378ea30dc81();

      long var10001 = 16384L;
      if (var17 != null) {
         if (var2 <= 16384L) {
            return var0;
         }

         var10001 = var0 % var2;
      }

      final java.lang.Long var10004Arg2 = xorValue3;
      java.lang.Long var10004Arg1 = var10001;
      java.lang.Long var10004Arg0 = var2;

      return method_a9e757888658(var10004Arg0, var10004Arg1, var10004Arg2);
   }

   public static double getGcd(long var0, double var2, double var4) {
      double var25;

      long var9 = var0;

      var9 = a ^ var9;
      long xorValue4 = var9 ^ 21693686345587L;
      String var21 = ServerUtil.method_6378ea30dc81();
      double var27;
      int var10000 = (var27 = var2 - var4) == 0.0 ? 0 : (var27 < 0.0 ? -1 : 1);
      if (var21 != null) {
         if (var10000 < 0) {
            final java.lang.Double var26Arg2 = var2;
            java.lang.Double var26Arg1 = var4;
            java.lang.Long var26Arg0 = xorValue4;

            return getGcd(var26Arg0, var26Arg1, var26Arg2);
         }

         var25 = Math.abs(var4);

         double var28;
         var10000 = (var28 = var25 - 0.001) == 0.0 ? 0 : (var28 < 0.0 ? -1 : 1);
      }

      if (var10000 < 0) {
         return var2;
      }

      var25 = var4;
      double var10001 = var2 - Math.floor(var2 / var4) * var4;

      double var17 = var10001;
      double var19 = var25;

      final java.lang.Double var10004Arg2_ = var17;
      java.lang.Double var10004Arg1_ = var19;
      java.lang.Long var10004Arg0_ = xorValue4;

      return getGcd(var10004Arg0_, var10004Arg1_, var10004Arg2_);
   }

   public static double angleOf(double var0, long var2, double var4, double var6, double var8) {
      double var24 = var4 - var8;
      double var26 = var6 - var0;
      double var28 = Math.toDegrees(Math.atan2(var24, var26));
      return var28 < 0.0 ? 360.0 + var28 : var28;
   }

   public static double getDistanceBetweenAngles360(double var0, double var2) {
      double var11 = Math.abs(var0 % 360.0 - var2 % 360.0);
      return Math.abs(Math.min(360.0 - var11, var11));
   }

   public static double getDistanceBetweenAngles360Raw(double var0, double var2) {
      return Math.abs(var0 % 360.0 - var2 % 360.0);
   }

   public static double getCps(long var0, Collection<Long> collection7) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue5 = var7 ^ 91523944994374L;
      final java.lang.Long var11Arg0 = xorValue5;

      return 20.0 / getAverage(var11Arg0, collection7) * 50.0;
   }

   public static int getDuplicates(Collection collection8) {
      return (int)(collection8.size() - collection8.stream().distinct().count());
   }

   public static int getDistinct(Collection<Long> collection9) {
      return (int)collection9.stream().distinct().count();
   }

   public static int getPingInTicks(PlayerData playerData) {
      return NumberConversions.floor(playerData.getConfirmationProcessor().getConfirmationPing() / 50.0) + 3;
   }

   private MathUtil() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static void setMathUtilControlState(int var0) {
      Vulcan_f = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_ed85cf80837f(int var0) {
      setMathUtilControlState(var0);
   }

   public static int getMathUtilControlState() {
      return Vulcan_f;
   }

   // Legacy entry retained for reflective and external callers.
   public static int method_dd6017a56012() {
      return getMathUtilControlState();
   }

   public static int method_53d5481910ad() {
      return 109;
   }

   private static NullPointerException a(NullPointerException nullPointerException) {
      return nullPointerException;
   }
}
