package org.apache.commons.lang;

import java.util.Random;

public class RandomStringUtils {
   private static final Random RANDOM = new Random();
   private static final long a = 61092395488350L;

   public static String random(int var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue = var7 ^ 51902107394819L;

      final boolean var10005Arg3 = false;
      java.lang.Boolean var10005Arg2 = new Boolean(false);
      java.lang.Integer var10005Arg1 = new Integer(var0);
      java.lang.Long var10005Arg0 = new Long(xorValue);

      return method_32010152613b(var10005Arg0, var10005Arg1, var10005Arg2, var10005Arg3);
   }

   public static String randomAscii(int var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue2 = var6 ^ 3996321623188L;

      final boolean var10007Arg5 = false;
      java.lang.Boolean var10007Arg4 = new Boolean(false);
      java.lang.Long var10007Arg3 = new Long(xorValue2);
      java.lang.Integer var10007Arg2 = new Integer(127);
      java.lang.Integer var10007Arg1 = new Integer(32);
      java.lang.Integer var10007Arg0 = new Integer(var0);

      return random((int)(var10007Arg0), (int)(var10007Arg1), (int)(var10007Arg2), (long)(var10007Arg3), (boolean)(var10007Arg4), (boolean)(var10007Arg5));
   }

   public static String randomAlphabetic(long var0, int var2) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue3 = var7 ^ 84424283395707L;

      final boolean var10005Arg3_ = false;
      java.lang.Boolean var10005Arg2_ = new Boolean(true);
      java.lang.Integer var10005Arg1_ = new Integer(var2);
      java.lang.Long var10005Arg0_ = new Long(xorValue3);

      return method_32010152613b(var10005Arg0_, var10005Arg1_, var10005Arg2_, var10005Arg3_);
   }

   public static String randomAlphanumeric(int var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue4 = var6 ^ 39039392826911L;

      final boolean var10005Arg3__ = true;
      java.lang.Boolean var10005Arg2__ = new Boolean(true);
      java.lang.Integer var10005Arg1__ = new Integer(var0);
      java.lang.Long var10005Arg0__ = new Long(xorValue4);

      return method_32010152613b(var10005Arg0__, var10005Arg1__, var10005Arg2__, var10005Arg3__);
   }

   public static String randomNumeric(long var0, int var2) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue5 = var7 ^ 92957251023861L;

      final boolean var10005Arg3___ = true;
      java.lang.Boolean var10005Arg2___ = new Boolean(false);
      java.lang.Integer var10005Arg1___ = new Integer(var2);
      java.lang.Long var10005Arg0___ = new Long(xorValue5);

      return method_32010152613b(var10005Arg0___, var10005Arg1___, var10005Arg2___, var10005Arg3___);
   }

   public static String method_32010152613b(long var0, int var2, boolean var3, boolean var4) {
      long var8 = var0;

      var8 = a ^ var8;
      long xorValue6 = var8 ^ 103476473110190L;

      java.lang.Boolean var10007Arg4_ = new Boolean(var3);
      java.lang.Long var10007Arg3_ = new Long(xorValue6);
      java.lang.Integer var10007Arg2_ = new Integer(0);
      java.lang.Integer var10007Arg1_ = new Integer(0);
      java.lang.Integer var10007Arg0_ = new Integer(var2);

      return random((int)(var10007Arg0_), (int)(var10007Arg1_), (int)(var10007Arg2_), (long)(var10007Arg3_), (boolean)(var10007Arg4_), (boolean)(var4));
   }

   public static String random(int var0, int var1, int var2, long var3, boolean var5, boolean var6) {
      long var12 = var3;

      var12 = a ^ var12;
      long xorValue7 = var12 ^ 88737733879083L;
      Random random2 = RANDOM;

      final java.lang.Object var10009Arg6 = null;

      java.lang.Long var10009Arg4 = new Long(xorValue7);
      java.lang.Boolean var10009Arg3 = new Boolean(var5);
      java.lang.Integer var10009Arg2 = new Integer(var2);
      java.lang.Integer var10009Arg1 = new Integer(var1);
      java.lang.Integer var10009Arg0 = new Integer(var0);

      return method_56ecbb28e387(
         var10009Arg0, var10009Arg1, var10009Arg2, var10009Arg3, var10009Arg4, var6, (char[])var10009Arg6, random2
      );
   }

   // Legacy entry retained for reflective and external callers.
   public static String method_741a4eeab534(int var0, int var1, int var2, long var3, boolean var5, boolean var6) {
      return random(var0, var1, var2, var3, var5, var6);
   }

   public static String random(int var0, int var1, long var2, int var4, boolean var5, boolean var6, char[] charArray) {
      long var14 = var2;

      var14 = a ^ var14;
      long xorValue8 = var14 ^ 56405410828923L;
      Random random3 = RANDOM;

      java.lang.Long var10009Arg4_ = new Long(xorValue8);
      java.lang.Boolean var10009Arg3_ = new Boolean(var5);
      java.lang.Integer var10009Arg2_ = new Integer(var4);
      java.lang.Integer var10009Arg1_ = new Integer(var1);
      java.lang.Integer var10009Arg0_ = new Integer(var0);

      return method_56ecbb28e387(
         var10009Arg0_, var10009Arg1_, var10009Arg2_, var10009Arg3_, var10009Arg4_, var6, charArray, random3
      );
   }

   // Legacy entry retained for reflective and external callers.
   public static String method_32d52f88834d(int var0, int var1, long var2, int var4, boolean var5, boolean var6, char[] charArray) {
      return random(var0, var1, var2, var4, var5, var6, charArray);
   }

   // Reconstructed directly from verified normal CFG; scratch variables preserve JVM slots.
   public static java.lang.String method_56ecbb28e387(int arg0, int arg1, int arg2, boolean arg3, long arg4, boolean arg6, char[] arg7, java.util.Random arg8) {
      int __lI0 = 0;
      int __lI1 = 0;
      int __lI13 = 0;
      int __lI14 = 0;
      int __lI15 = 0;
      int __lI18 = 0;
      int __lI2 = 0;
      int __lI20 = 0;
      int __lI21 = 0;
      int __lI23 = 0;
      int __lI24 = 0;
      int __lI3 = 0;
      int __lI6 = 0;
      long __lJ16 = 0L;
      long __lJ4 = 0L;
      Object __lR12 = null;
      Object __lR19 = null;
      Object __lR22 = null;
      Object __lR7 = null;
      Object __lR8 = null;
      int __sI0 = 0;
      int __sI1 = 0;
      int __sI2 = 0;
      int __sI3 = 0;
      int __sI4 = 0;
      long __sJ0 = 0L;
      long __sJ1 = 0L;
      long __sJ2 = 0L;
      long __sJ3 = 0L;
      long __sJ4 = 0L;
      Object __sR0 = null;
      Object __sR1 = null;
      Object __sR2 = null;
      Object __sR3 = null;
      __lI0 = arg0;
      __lI1 = arg1;
      __lI2 = arg2;
      __lI3 = (arg3 ? 1 : 0);
      __lJ4 = arg4;
      __lI6 = (arg6 ? 1 : 0);
      __lR7 = arg7;
      __lR8 = arg8;
      int __block = 0;
      while (true) {
         switch (__block) {
            case 0: { // original instruction 0
               __sI0 = __lI0;
               __lI18 = __sI0;
               __sI0 = __lI1;
               __lI20 = __sI0;
               __sI0 = __lI2;
               __lI13 = __sI0;
               __sI0 = __lI3;
               __lI15 = __sI0;
               __sJ0 = __lJ4;
               __lJ16 = __sJ0;
               __sI0 = __lI6;
               __lI14 = __sI0;
               __sR0 = __lR7;
               __lR12 = __sR0;
               __sR0 = __lR8;
               __lR19 = __sR0;
               __sJ0 = org.apache.commons.lang.RandomStringUtils.a;
               __sJ1 = __lJ16;
               __sJ0 = __sJ0 ^ __sJ1;
               __lJ16 = __sJ0;
               __sI0 = 0;
               __lI21 = __sI0;
               __sI0 = __lI18;
               __block = (__sI0 != 0) ? 27 : 24; continue;
            }
            case 24: { // original instruction 24
               __sR0 = "";
               return ((java.lang.String)__sR0);
            }
            case 27: { // original instruction 27
               __sI0 = __lI18;
               __sI1 = __lI21;
               __sJ2 = __lJ16;
               __sJ3 = 0L;
               __sI2 = Long.compare(__sJ2, __sJ3);
               __block = (__sI2 <= 0) ? 53 : 33; continue;
            }
            case 33: { // original instruction 33
               __block = (__sI0 >= 0) ? 50 : 35; continue;
            }
            case 35: { // original instruction 35
               __sR0 = null; // allocation is completed by its matching constructor below
               Object __shuffle36_0 = __sR0;
               __sR0 = __shuffle36_0;
               __sR1 = __shuffle36_0;

               __sR2 = null; // allocation is completed by its matching constructor below
               Object __shuffle38_0 = __sR0;
               Object __shuffle38_1 = __sR1;
               Object __shuffle38_2 = __sR2;
               __sR0 = __shuffle38_0;
               __sR1 = __shuffle38_1;
               __sR2 = __shuffle38_2;
               __sR3 = __shuffle38_2;

               Object __constructed39 = new java.lang.StringBuffer();
               __sR2 = __constructed39;
               __sR3 = "Requested random string length ";
               __sR2 = ((java.lang.StringBuffer)__sR2).append(((java.lang.String)__sR3));
               __sI3 = __lI18;
               __sR2 = ((java.lang.StringBuffer)__sR2).append(__sI3);
               __sR3 = " is less than 0.";
               __sR2 = ((java.lang.StringBuffer)__sR2).append(((java.lang.String)__sR3));
               __sR2 = ((java.lang.StringBuffer)__sR2).toString();
               Object __constructed47 = new java.lang.IllegalArgumentException(((java.lang.String)__sR2));
               __sR0 = __constructed47;
               throw (RuntimeException)__sR0;
            }
            case 50: { // original instruction 50
               __sI0 = __lI20;
               __sI1 = __lI21;
               __block = 53; continue;
            }
            case 53: { // original instruction 53
               __block = (__sI0 != 0) ? 70 : 55; continue;
            }
            case 55: { // original instruction 55
               __sI0 = __lI13;
               __block = (__sI0 != 0) ? 70 : 57; continue;
            }
            case 57: { // original instruction 57
               __sI0 = 123;
               __lI13 = __sI0;
               __sI0 = 32;
               __lI20 = __sI0;
               __sI0 = __lI15;
               __block = (__sI0 != 0) ? 70 : 63; continue;
            }
            case 63: { // original instruction 63
               __sI0 = __lI14;
               __block = (__sI0 != 0) ? 70 : 65; continue;
            }
            case 65: { // original instruction 65
               __sI0 = 0;
               __lI20 = __sI0;
               __sI0 = 2147483647;
               __lI13 = __sI0;
               __block = 70; continue;
            }
            case 70: { // original instruction 70
               __sI0 = __lI18;
               __sR0 = new char[__sI0];
               __lR22 = __sR0;
               __sI0 = __lI13;
               __sI1 = __lI20;
               __sI0 = __sI0 - __sI1;
               __lI23 = __sI0;
               __block = 78; continue;
            }
            case 78: { // original instruction 78
               __sI0 = __lI18;
               __lI18 += -1;
               __block = (__sI0 == 0) ? 313 : 82; continue;
            }
            case 82: { // original instruction 82
               __sR0 = __lR12;
               __sI1 = __lI21;
               __sJ2 = __lJ16;
               __sJ3 = 0L;
               __sI2 = Long.compare(__sJ2, __sJ3);
               __block = (__sI2 < 0) ? 112 : 88; continue;
            }
            case 88: { // original instruction 88
               __block = (__sR0 != null) ? 105 : 90; continue;
            }
            case 90: { // original instruction 90
               __sR0 = __lR19;
               __sI1 = __lI23;
               __sI0 = ((java.util.Random)__sR0).nextInt(__sI1);
               __sI1 = __lI20;
               __sI0 = __sI0 + __sI1;
               __sI0 = (char)__sI0;
               __lI24 = __sI0;
               __sI0 = __lI21;
               __sJ1 = __lJ16;
               __sJ2 = 0L;
               __sI1 = Long.compare(__sJ1, __sJ2);
               __block = (__sI1 < 0) ? 117 : 102; continue;
            }
            case 102: { // original instruction 102
               __block = 115; continue;
            }
            case 105: { // original instruction 105
               __sR0 = __lR12;
               __sR1 = __lR19;
               __sI2 = __lI23;
               __sI1 = ((java.util.Random)__sR1).nextInt(__sI2);
               __sI2 = __lI20;
               __sI1 = __sI1 + __sI2;
               __block = 112; continue;
            }
            case 112: { // original instruction 112
               __sI0 = ((char[])__sR0)[__sI1];
               __lI24 = __sI0;
               __block = 115; continue;
            }
            case 115: { // original instruction 115
               __sI0 = __lI15;
               __block = 117; continue;
            }
            case 117: { // original instruction 117
               __sI1 = __lI21;
               __sJ2 = __lJ16;
               __sJ3 = 0L;
               __sI2 = Long.compare(__sJ2, __sJ3);
               __block = (__sI2 < 0) ? 131 : 122; continue;
            }
            case 122: { // original instruction 122
               __block = (__sI0 == 0) ? 128 : 124; continue;
            }
            case 124: { // original instruction 124
               __sI0 = __lI24;
               __sI0 = (java.lang.Character.isLetter((char)__sI0) ? 1 : 0);
               __block = (__sI0 != 0) ? 160 : 128; continue;
            }
            case 128: { // original instruction 128
               __sI0 = __lI14;
               __sI1 = __lI21;
               __block = 131; continue;
            }
            case 131: { // original instruction 131
               __sJ2 = __lJ16;
               __sJ3 = 0L;
               __sI2 = Long.compare(__sJ2, __sJ3);
               __block = (__sI2 < 0) ? 144 : 135; continue;
            }
            case 135: { // original instruction 135
               __block = (__sI0 == 0) ? 141 : 137; continue;
            }
            case 137: { // original instruction 137
               __sI0 = __lI24;
               __sI0 = (java.lang.Character.isDigit((char)__sI0) ? 1 : 0);
               __block = (__sI0 != 0) ? 160 : 141; continue;
            }
            case 141: { // original instruction 141
               __sI0 = __lI15;
               __sI1 = __lI21;
               __block = 144; continue;
            }
            case 144: { // original instruction 144
               __sJ2 = __lJ16;
               __sJ3 = 0L;
               __sI2 = Long.compare(__sJ2, __sJ3);
               __block = (__sI2 <= 0) ? 153 : 148; continue;
            }
            case 148: { // original instruction 148
               __block = (__sI0 != 0) ? 307 : 150; continue;
            }
            case 150: { // original instruction 150
               __sI0 = __lI14;
               __sI1 = __lI21;
               __block = 153; continue;
            }
            case 153: { // original instruction 153
               __sJ2 = __lJ16;
               __sJ3 = 0L;
               __sI2 = Long.compare(__sJ2, __sJ3);
               __block = (__sI2 < 0) ? 163 : 157; continue;
            }
            case 157: { // original instruction 157
               __block = (__sI0 != 0) ? 307 : 160; continue;
            }
            case 160: { // original instruction 160
               __sI0 = __lI24;
               __sI1 = 56320;
               __block = 163; continue;
            }
            case 163: { // original instruction 163
               __block = (__sI0 < __sI1) ? 214 : 164; continue;
            }
            case 164: { // original instruction 164
               __sI0 = __lI24;
               __sI1 = 57343;
               __sI2 = __lI21;
               __sJ3 = __lJ16;
               __sJ4 = 0L;
               __sI3 = Long.compare(__sJ3, __sJ4);
               __block = (__sI3 <= 0) ? 219 : 171; continue;
            }
            case 171: { // original instruction 171
               __sJ2 = __lJ16;
               __sJ3 = 0L;
               __sI2 = Long.compare(__sJ2, __sJ3);
               __block = (__sI2 < 0) ? 217 : 176; continue;
            }
            case 176: { // original instruction 176
               __block = (__sI0 > __sI1) ? 214 : 177; continue;
            }
            case 177: { // original instruction 177
               __sI0 = __lI18;
               __sJ1 = __lJ16;
               __sJ2 = 0L;
               __sI1 = Long.compare(__sJ1, __sJ2);
               __block = (__sI1 < 0) ? 208 : 182; continue;
            }
            case 182: { // original instruction 182
               __block = (__sI0 != 0) ? 192 : 183; continue;
            }
            case 183: { // original instruction 183
               __lI18 += 1;
               __sI0 = __lI21;
               __sJ1 = __lJ16;
               __sJ2 = 0L;
               __sI1 = Long.compare(__sJ1, __sJ2);
               __block = (__sI1 < 0) ? 311 : 189; continue;
            }
            case 189: { // original instruction 189
               __block = 309; continue;
            }
            case 192: { // original instruction 192
               __sR0 = __lR22;
               __sI1 = __lI18;
               __sI2 = __lI24;
               ((char[])__sR0)[__sI1] = (char)__sI2;
               __lI18 += -1;
               __sR0 = __lR22;
               __sI1 = __lI18;
               __sI2 = 55296;
               __sR3 = __lR19;
               __sI4 = 128;
               __sI3 = ((java.util.Random)__sR3).nextInt(__sI4);
               __sI2 = __sI2 + __sI3;
               __sI2 = (char)__sI2;
               ((char[])__sR0)[__sI1] = (char)__sI2;
               __sI0 = __lI21;
               __block = 208; continue;
            }
            case 208: { // original instruction 208
               __sJ1 = __lJ16;
               __sJ2 = 0L;
               __sI1 = Long.compare(__sJ1, __sJ2);
               __block = (__sI1 < 0) ? 311 : 212; continue;
            }
            case 212: { // original instruction 212
               __block = (__sI0 == 0) ? 309 : 214; continue;
            }
            case 214: { // original instruction 214
               __sI0 = __lI24;
               __sI1 = 55296;
               __block = 217; continue;
            }
            case 217: { // original instruction 217
               __sI2 = __lI21;
               __block = 219; continue;
            }
            case 219: { // original instruction 219
               __block = (__sI0 < __sI1) ? 271 : 221; continue;
            }
            case 221: { // original instruction 221
               __sI0 = __lI24;
               __sI1 = 56191;
               __sI2 = __lI21;
               __sJ3 = __lJ16;
               __sJ4 = 0L;
               __sI3 = Long.compare(__sJ3, __sJ4);
               __block = (__sI3 < 0) ? 280 : 228; continue;
            }
            case 228: { // original instruction 228
               __sJ2 = __lJ16;
               __sJ3 = 0L;
               __sI2 = Long.compare(__sJ2, __sJ3);
               __block = (__sI2 < 0) ? 274 : 233; continue;
            }
            case 233: { // original instruction 233
               __block = (__sI0 > __sI1) ? 271 : 234; continue;
            }
            case 234: { // original instruction 234
               __sI0 = __lI18;
               __sJ1 = __lJ16;
               __sJ2 = 0L;
               __sI1 = Long.compare(__sJ1, __sJ2);
               __block = (__sI1 <= 0) ? 265 : 239; continue;
            }
            case 239: { // original instruction 239
               __block = (__sI0 != 0) ? 249 : 240; continue;
            }
            case 240: { // original instruction 240
               __lI18 += 1;
               __sI0 = __lI21;
               __sJ1 = __lJ16;
               __sJ2 = 0L;
               __sI1 = Long.compare(__sJ1, __sJ2);
               __block = (__sI1 < 0) ? 311 : 246; continue;
            }
            case 246: { // original instruction 246
               __block = 309; continue;
            }
            case 249: { // original instruction 249
               __sR0 = __lR22;
               __sI1 = __lI18;
               __sI2 = 56320;
               __sR3 = __lR19;
               __sI4 = 128;
               __sI3 = ((java.util.Random)__sR3).nextInt(__sI4);
               __sI2 = __sI2 + __sI3;
               __sI2 = (char)__sI2;
               ((char[])__sR0)[__sI1] = (char)__sI2;
               __lI18 += -1;
               __sR0 = __lR22;
               __sI1 = __lI18;
               __sI2 = __lI24;
               ((char[])__sR0)[__sI1] = (char)__sI2;
               __sI0 = __lI21;
               __block = 265; continue;
            }
            case 265: { // original instruction 265
               __sJ1 = __lJ16;
               __sJ2 = 0L;
               __sI1 = Long.compare(__sJ1, __sJ2);
               __block = (__sI1 <= 0) ? 311 : 269; continue;
            }
            case 269: { // original instruction 269
               __block = (__sI0 == 0) ? 309 : 271; continue;
            }
            case 271: { // original instruction 271
               __sI0 = __lI24;
               __sI1 = 56192;
               __block = 274; continue;
            }
            case 274: { // original instruction 274
               __sJ2 = __lJ16;
               __sJ3 = 0L;
               __sI2 = Long.compare(__sJ2, __sJ3);
               __block = (__sI2 < 0) ? 285 : 278; continue;
            }
            case 278: { // original instruction 278
               __sI2 = __lI21;
               __block = 280; continue;
            }
            case 280: { // original instruction 280
               __block = (__sI0 < __sI1) ? 295 : 282; continue;
            }
            case 282: { // original instruction 282
               __sI0 = __lI24;
               __sI1 = 56319;
               __block = 285; continue;
            }
            case 285: { // original instruction 285
               __block = (__sI0 > __sI1) ? 295 : 286; continue;
            }
            case 286: { // original instruction 286
               __lI18 += 1;
               __sI0 = __lI21;
               __sJ1 = __lJ16;
               __sJ2 = 0L;
               __sI1 = Long.compare(__sJ1, __sJ2);
               __block = (__sI1 <= 0) ? 311 : 292; continue;
            }
            case 292: { // original instruction 292
               __block = 309; continue;
            }
            case 295: { // original instruction 295
               __sR0 = __lR22;
               __sI1 = __lI18;
               __sI2 = __lI24;
               ((char[])__sR0)[__sI1] = (char)__sI2;
               __sI0 = __lI21;
               __sJ1 = __lJ16;
               __sJ2 = 0L;
               __sI1 = Long.compare(__sJ1, __sJ2);
               __block = (__sI1 < 0) ? 311 : 304; continue;
            }
            case 304: { // original instruction 304
               __block = 309; continue;
            }
            case 307: { // original instruction 307
               __lI18 += 1;
               __block = 309; continue;
            }
            case 309: { // original instruction 309
               __sI0 = __lI21;
               __block = 311; continue;
            }
            case 311: { // original instruction 311
               __block = (__sI0 == 0) ? 78 : 313; continue;
            }
            case 313: { // original instruction 313
               __sJ0 = __lJ16;
               __sJ1 = 0L;
               __sI0 = Long.compare(__sJ0, __sJ1);
               __block = (__sI0 <= 0) ? 82 : 317; continue;
            }
            case 317: { // original instruction 317
               __sR0 = null; // allocation is completed by its matching constructor below
               Object __shuffle318_0 = __sR0;
               __sR0 = __shuffle318_0;
               __sR1 = __shuffle318_0;

               __sR2 = __lR22;
               Object __constructed320 = new java.lang.String(((char[])__sR2));
               __sR0 = __constructed320;
               return ((java.lang.String)__sR0);
            }
            default: throw new AssertionError("Unreachable reconstructed block " + __block);
         }
      }
   }

   public static String random(int var0, String var1, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue9 = var7 ^ 26705116280729L;
      long xorValue10 = var7 ^ 118332545006166L;
      if (var1 == null) {
         Random random4 = RANDOM;

         final boolean var10009Arg5__ = false;
         final java.lang.Object var10009Arg6__ = null;

         java.lang.Long var10009Arg4__ = new Long(xorValue10);
         java.lang.Boolean var10009Arg3__ = new Boolean(false);
         java.lang.Integer var10009Arg2__ = new Integer(0);
         java.lang.Integer var10009Arg1__ = new Integer(0);
         java.lang.Integer var10009Arg0__ = new Integer(var0);

         return method_56ecbb28e387(
            var10009Arg0__, var10009Arg1__, var10009Arg2__, var10009Arg3__, var10009Arg4__, var10009Arg5__, (char[])var10009Arg6__, random4
         );
      }

      final char[] charArray2 = var1.toCharArray();

      java.lang.Integer var10004Arg0 = new Integer(var0);

      return random((int)(var10004Arg0), (char[])(charArray2), (long)(xorValue9));
   }

   // Legacy entry retained for reflective and external callers.
   public static String method_b28ef42f614b(int var0, String var1, long var2) {
      return random(var0, var1, var2);
   }

   public static String random(int var0, char[] charArray3, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue11 = var8 ^ 75070043019665L;
      if (charArray3 == null) {
         Random random5 = RANDOM;

         final boolean var17Arg5 = false;
         final java.lang.Object var17Arg6 = null;

         java.lang.Long var17Arg4 = new Long(xorValue11);
         java.lang.Boolean var17Arg3 = new Boolean(false);
         java.lang.Integer var17Arg2 = new Integer(0);
         java.lang.Integer var17Arg1 = new Integer(0);
         java.lang.Integer var17Arg0 = new Integer(var0);

         return method_56ecbb28e387(
            var17Arg0, var17Arg1, var17Arg2, var17Arg3, var17Arg4, var17Arg5, (char[])var17Arg6, random5
         );
      }

      int length2 = charArray3.length;
      Random random6 = RANDOM;

      final boolean var10009Arg5___ = false;

      java.lang.Long var10009Arg4___ = new Long(xorValue11);
      java.lang.Boolean var10009Arg3___ = new Boolean(false);
      java.lang.Integer var10009Arg2___ = new Integer(length2);
      java.lang.Integer var10009Arg1___ = new Integer(0);
      java.lang.Integer var10009Arg0___ = new Integer(var0);

      return method_56ecbb28e387(
         var10009Arg0___, var10009Arg1___, var10009Arg2___, var10009Arg3___, var10009Arg4___, var10009Arg5___, charArray3, random6
      );
   }

   // Legacy entry retained for reflective and external callers.
   public static String method_dd5d7fa98ca6(int var0, char[] charArray3, long var2) {
      return random(var0, charArray3, var2);
   }

   private static IllegalArgumentException a(IllegalArgumentException illegalArgumentException) {
      return illegalArgumentException;
   }
}
