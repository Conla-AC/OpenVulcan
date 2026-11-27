package me.frep.vulcan.spigot.util.nms;
import me.frep.vulcan.spigot.util.nms.Vec3i;

import java.util.Random;
import java.util.UUID;
import me.frep.vulcan.spigot.check.AbstractCheck;

public class MathHelper {
   public static final float field_180189_a;
   private static final float[] SIN_TABLE = new float[65536];
   private static final int[] multiplyDeBruijnBitPosition;
   private static final String __OBFID = "CL_00001496";
   private static final long a = 126618326848081L;

   public static float sin(float var0) {
      return SIN_TABLE[(int)(var0 * 10430.378F) & 65535];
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

   public static float cos(float var0) {
      return SIN_TABLE[(int)(var0 * 10430.378F + 16384.0F) & 65535];
   }

   public static float sqrt_float(float var0) {
      return (float)Math.sqrt(var0);
   }

   public static float sqrt_double(double var0) {
      return (float)Math.sqrt(var0);
   }

   public static int floor_float(float var0, long var1) {
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();
      int var10 = (int)var0;

      float var13;
      int var12 = (var13 = var0 - var10) == 0.0F ? 0 : (var13 < 0.0F ? -1 : 1);
      if (abstractCheckArray != null) {
         var12 = var12 < 0 ? var10 - 1 : var10;
      }

      return var12;
   }

   public static int truncateDoubleToInt(double var0) {
      return (int)(var0 + 1024.0) - 1024;
   }

   public static int floor_double(double var0, long var2) {
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();
      int var12 = (int)var0;

      double var15;
      int var14 = (var15 = var0 - var12) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
      if (abstractCheckArray != null) {
         var14 = var14 < 0 ? var12 - 1 : var12;
      }

      return var14;
   }

   public static long floor_double_long(double var0, long var2) {
      long var11 = (long)var0;
      return var0 < var11 ? var11 - 1L : var11;
   }

   public static int func_154353_e(double var0, long var2) {
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();
      double var10000 = var0;
      double var10001 = 0.0;
      if (abstractCheckArray != null) {
         if (var0 >= 0.0) {
            return (int)var0;
         }

         var10000 = -var0;
         var10001 = 1.0;
      }

      return (int)(var10000 + var10001);
   }

   public static float abs(float var0, long var1) {
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();

      if (abstractCheckArray != null && var0 >= 0.0F) {
         return var0;
      }

      return -var0;
   }

   public static int abs_int(int var0, long var1) {
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();

      if (abstractCheckArray != null && var0 >= 0) {
         return var0;
      }

      return -var0;
   }

   public static int ceiling_float_int(long var0, float var2) {
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();
      int var10 = (int)var2;

      float var13;
      int var12 = (var13 = var2 - var10) == 0.0F ? 0 : (var13 < 0.0F ? -1 : 1);
      if (abstractCheckArray != null) {
         var12 = var12 > 0 ? var10 + 1 : var10;
      }

      return var12;
   }

   public static int ceiling_double_int(long var0, double var2) {
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();
      int var12 = (int)var2;

      double var15;
      int var14 = (var15 = var2 - var12) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
      if (abstractCheckArray != null) {
         var14 = var14 > 0 ? var12 + 1 : var12;
      }

      return var14;
   }

   public static int clamp_int(int var0, long var1, int var3, int var4) {
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();

      int var10001 = var3;
      if (abstractCheckArray != null) {
         if (var0 < var3) {
            return var3;
         }

         var10001 = var4;
      }

      return var0 > var10001 ? var4 : var0;
   }

   public static float clamp_float(long var0, float var2, float var3, float var4) {
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();
      float var16;
      int var10000 = (var16 = var2 - var3) == 0.0F ? 0 : (var16 < 0.0F ? -1 : 1);
      if (abstractCheckArray != null) {
         if (var10000 < 0) {
            return var3;
         }

         float var17;
         var10000 = (var17 = var2 - var4) == 0.0F ? 0 : (var17 < 0.0F ? -1 : 1);
      }

      return var10000 > 0 ? var4 : var2;
   }

   public static double clamp_double(double var0, long var2, double var4, double var6) {
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();
      double var22;
      int var10000 = (var22 = var0 - var4) == 0.0 ? 0 : (var22 < 0.0 ? -1 : 1);
      if (abstractCheckArray != null) {
         if (var10000 < 0) {
            return var4;
         }

         double var23;
         var10000 = (var23 = var0 - var6) == 0.0 ? 0 : (var23 < 0.0 ? -1 : 1);
      }

      return var10000 > 0 ? var6 : var0;
   }

   public static double denormalizeClamp(double var0, double var2, long var4, double var6) {
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();
      double var23;
      int var10000 = (var23 = var6 - 0.0) == 0.0 ? 0 : (var23 < 0.0 ? -1 : 1);
      if (abstractCheckArray != null) {
         if (var10000 < 0) {
            return var0;
         }

         double var24;
         var10000 = (var24 = var6 - 1.0) == 0.0 ? 0 : (var24 < 0.0 ? -1 : 1);
      }

      return var10000 > 0 ? var2 : var0 + (var2 - var0) * var6;
   }

   public static double abs_max(double var0, int var2, int var3, double var4, int var6) {
      double var12 = var0;

      double var10 = var4;

      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();
      double var22;
      int var20 = (var22 = var12 - 0.0) == 0.0 ? 0 : (var22 < 0.0 ? -1 : 1);
      if (abstractCheckArray != null) {
         if (var20 < 0) {
            var12 = -var12;
         }

         double var23;
         var20 = (var23 = var10 - 0.0) == 0.0 ? 0 : (var23 < 0.0 ? -1 : 1);
      }

      if (abstractCheckArray != null) {
         if (var20 < 0) {
            var10 = -var10;
         }

         double var24;
         var20 = (var24 = var12 - var10) == 0.0 ? 0 : (var24 < 0.0 ? -1 : 1);
      }

      return var20 > 0 ? var12 : var10;
   }

   public static int bucketInt(long var0, int var2, int var3) {
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();

      if (abstractCheckArray != null && var2 < 0) {
         return -((-var2 - 1) / var3) - 1;
      }

      return var2 / var3;
   }

   public static int getRandomIntegerInRange(Random random, int randomIntegerInRange, int var2, long var3) {
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();
      int var10000 = randomIntegerInRange;
      int var10001 = var2;
      if (abstractCheckArray != null) {
         if (randomIntegerInRange >= var2) {
            return randomIntegerInRange;
         }

         var10000 = random.nextInt(var2 - randomIntegerInRange + 1);
         var10001 = randomIntegerInRange;
      }

      return var10000 + var10001;
   }

   public static float randomFloatClamp(Random random2, long var1, float var3, float var4) {
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();
      float var10000 = var3;
      float var10001 = var4;
      if (abstractCheckArray != null) {
         if (var3 >= var4) {
            return var3;
         }

         var10000 = random2.nextFloat() * (var4 - var3);
         var10001 = var3;
      }

      return var10000 + var10001;
   }

   public static double getRandomDoubleInRange(Random random3, double var1, long var3, double var5) {
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();
      double var10000 = var1;
      double var10001 = var5;
      if (abstractCheckArray != null) {
         if (var1 >= var5) {
            return var1;
         }

         var10000 = random3.nextDouble() * (var5 - var1);
         var10001 = var1;
      }

      return var10000 + var10001;
   }

   public static double average(long[] longArray, long var1) {
      long var18;

      long var6 = var1;
      var6 = a ^ var6;
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();
      long var10 = 0L;

      int length2 = longArray.length;
      int var14 = 0;

      while (true) {
         if (var14 < length2) {
            long var15 = longArray[var14];
            if (var6 >= 0L) {
               var18 = var10 + var15;
               if (abstractCheckArray == null) {
                  break;
               }

               var10 = var18;
               var14++;
            }

            if (abstractCheckArray != null) {
               continue;
            }
         }

         var18 = var10;
         break;
      }

      return (double)var18 / longArray.length;
   }

   public static boolean func_180185_a(float var0, long var1, float var3) {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue = var7 ^ 42597818842569L;
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();
      float var10000 = var3 - var0;

      final java.lang.Long var10003Arg1 = xorValue;
      java.lang.Float var10003Arg0 = var10000;

      float var17;
      int var16 = (var17 = abs(var10003Arg0, var10003Arg1) - 1.0E-5F) == 0.0F ? 0 : (var17 < 0.0F ? -1 : 1);
      if (abstractCheckArray != null) {
         var16 = var16 < 0 ? 1 : 0;
      }

      return ((var16 & 1) != 0);
   }

   public static int func_180184_b(int var0, int var1) {
      return (var0 % var1 + var1) % var1;
   }

   public static float wrapAngleTo180_float(float var0, long var1) {
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();
      float var11 = var0 % 360.0F;

      float var14;
      int var12 = (var14 = var11 - 180.0F) == 0.0F ? 0 : (var14 < 0.0F ? -1 : 1);
      if (abstractCheckArray != null) {
         if (var12 >= 0) {
            var11 -= 360.0F;
         }

         float var15;
         var12 = (var15 = var11 - -180.0F) == 0.0F ? 0 : (var15 < 0.0F ? -1 : 1);
      }

      if (var12 < 0) {
         var11 += 360.0F;
      }

      return var11;
   }

   public static double wrapAngleTo180_double(long var0, double var2) {
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();
      double var13 = var2 % 360.0;

      double var16;
      int var14 = (var16 = var13 - 180.0) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
      if (abstractCheckArray != null) {
         if (var14 >= 0) {
            var13 -= 360.0;
         }

         double var17;
         var14 = (var17 = var13 - -180.0) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
      }

      if (var14 < 0) {
         var13 += 360.0;
      }

      return var13;
   }

   public static int parseIntWithDefault(String var0, int var1) {
      try {
         return Integer.parseInt(var0);
      } catch (Throwable throwable) {
         return var1;
      }
   }

   public static int parseIntWithDefaultAndMax(String var0, int var1, int var2) {
      final java.lang.Integer var9Arg1 = var1;
      return Math.max(var2, parseIntWithDefault(var0, var9Arg1));
   }

   public static double parseDoubleWithDefault(String var0, double var1) {
      try {
         return Double.parseDouble(var0);
      } catch (Throwable throwable2) {
         return var1;
      }
   }

   public static double parseDoubleWithDefaultAndMax(String var0, double var1, double var3) {
      final java.lang.Double var13Arg1 = var1;
      return Math.max(var3, parseDoubleWithDefault(var0, var13Arg1));
   }

   public static int roundUpToPowerOfTwo(int var0) {
      int var5 = var0 - 1;
      var5 |= var5 >> 1;
      var5 |= var5 >> 2;
      var5 |= var5 >> 4;
      var5 |= var5 >> 8;
      var5 |= var5 >> 16;
      return var5 + 1;
   }

   private static boolean isPowerOfTwo(int var0, long var1) {
      return var0 != 0 && (var0 & var0 - 1) == 0;
   }

   private static int calculateLogBaseTwoDeBruijn(int var0, long var1) {
      int var8 = var0;
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue2 = var6 ^ 30995417448574L;

      final java.lang.Long var10003Arg1_ = xorValue2;
      java.lang.Integer var10003Arg0_ = var8;

      int var10000;
      if (isPowerOfTwo(var10003Arg0_, var10003Arg1_)) {
         var10000 = var8;
      } else {
         var10000 = roundUpToPowerOfTwo((Integer)var8);
      }

      var8 = var10000;
      return multiplyDeBruijnBitPosition[(int)(var8 * 125613361L >> 27) & 31];
   }

   public static int calculateLogBaseTwo(long var0, int var2) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue3 = var7 ^ 44835579826071L;
      long xorValue4 = var7 ^ 79023479922104L;

      final java.lang.Long var10003Arg1__ = xorValue4;
      java.lang.Integer var10003Arg0__ = var2;

      int var10000 = calculateLogBaseTwoDeBruijn(var10003Arg0__, var10003Arg1__);

      final java.lang.Long var10004Arg1 = xorValue3;
      java.lang.Integer var10004Arg0 = var2;

      return var10000 - (isPowerOfTwo(var10004Arg0, var10004Arg1) ? 0 : 1);
   }

   public static int func_154354_b(int var0, int var1, long var2) {
      int var10 = var1;
      long var7 = var2;
      var7 = a ^ var7;
      AbstractCheck[] abstractCheckArray = Vec3i.getVec3iControlState();
      int var10000 = var10;
      if (abstractCheckArray != null) {
         if (var10 == 0) {
            return 0;
         }

         var10000 = var0;
      }

      if (var7 > 0L && abstractCheckArray != null) {
         if (var10000 == 0) {
            return var10;
         }

         var10000 = var0;
      }

      if (abstractCheckArray != null) {
         if (var10000 < 0) {
            var10 *= -1;
         }

         var10000 = var0 % var10;
      }

      int var12 = var10000;
      int var14 = var12;
      if (abstractCheckArray != null) {
         if (var12 == 0) {
            return var0;
         }

         var14 = var0 + var10;
      }

      return var14 - var12;
   }

   public static int func_180183_b(long var0, float var2, float var3, float var4) {
      long var8 = var0;

      var8 = a ^ var8;
      long xorValue5 = var8 ^ 22692790143744L;
      float var10000 = var2 * 255.0F;

      final java.lang.Long var10003Arg1___ = xorValue5;
      java.lang.Float var10003Arg0___ = var10000;

      int var20 = floor_float(var10003Arg0___, var10003Arg1___);
      float var10001 = var3 * 255.0F;

      java.lang.Long var10004Slot1 = xorValue5;
      java.lang.Float var10004Slot0 = var10001;

      int var21 = floor_float(var10004Slot0, var10004Slot1);
      float var10002 = var4 * 255.0F;

      final java.lang.Long var10005Arg1 = xorValue5;
      java.lang.Float var10005Arg0 = var10002;

      java.lang.Integer var10004Slot2 = floor_float(var10005Arg0, var10005Arg1);
      java.lang.Integer var10004Slot1_ = var21;
      java.lang.Integer var10004Slot0_ = var20;

      return func_180181_b(var10004Slot0_, var10004Slot1_, var10004Slot2);
   }

   public static int func_180181_b(int var0, int var1, int var2) {
      return (((var0 << 8) + var1) << 8) + var2;
   }

   public static int func_180188_d(long var0, int var2, int var3) {
      Vec3i.getVec3iControlState();
      int var12 = (var2 & 0xFF0000) >> 16;
      int var13 = (var3 & 0xFF0000) >> 16;
      int var14 = (var2 & 0xFF00) >> 8;
      int var15 = (var3 & 0xFF00) >> 8;
      int var16 = (var2 & 0xFF) >> 0;
      int var17 = (var3 & 0xFF) >> 0;
      int var18 = (int)((float)var12 * var13 / 255.0F);
      int var19 = (int)((float)var14 * var15 / 255.0F);
      int var20 = (int)((float)var16 * var17 / 255.0F);
      return var2 & 0xFF000000 | var18 << 16 | var19 << 8 | var20;
   }

   public static long func_180186_a(Vec3i vec3i) {
      int var10000 = vec3i.getX();

      int var10001 = vec3i.getY();

      final java.lang.Integer var10004Arg2 = vec3i.getZ();
      java.lang.Integer var10004Arg1_ = var10001;
      java.lang.Integer var10004Arg0_ = var10000;

      return func_180187_c(var10004Arg0_, var10004Arg1_, var10004Arg2);
   }

   public static long func_180187_c(int var0, int var1, int var2) {
      long xorValue6 = var0 * 3129871 ^ var2 * 116129781L ^ var1;
      return xorValue6 * xorValue6 * 42317861L + xorValue6 * 11L;
   }

   public static UUID func_180182_a(Random random4) {
      long var5 = random4.nextLong() & -61441L | 16384L;
      long var7 = random4.nextLong() & 4611686018427387903L | Long.MIN_VALUE;
      return new UUID(var5, var7);
   }

   static {
      field_180189_a = sqrt_float((Float)2.0F);

      for (int var11 = 0; var11 < 65536; var11++) {
         SIN_TABLE[var11] = (float)Math.sin(var11 * Math.PI * 2.0 / 65536.0);
      }

      multiplyDeBruijnBitPosition = new int[]{0, 1, 28, 2, 29, 14, 24, 3, 30, 22, 20, 15, 25, 17, 4, 8, 31, 27, 13, 23, 21, 19, 16, 7, 26, 12, 18, 6, 11, 5, 10, 9};
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
