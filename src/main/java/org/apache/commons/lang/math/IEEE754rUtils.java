package org.apache.commons.lang.math;

public class IEEE754rUtils {
   private static final long a = 101790122820361L;

   public static double method_7071e42c6bce(long var0, double[] doubleArray) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue = var6 ^ 63996764899723L;
      Range.getRangeControlState();
      if (doubleArray.length == 0) {
         throw new IllegalArgumentException("Array cannot be empty.");
      }

      double var12 = doubleArray[0];
      int var14 = 1;

      while (true) {
         while (var14 >= doubleArray.length) {
            if (var6 > 0L) {
               return var12;
            }
         }

         double var10000 = doubleArray[var14];
         java.lang.Double var10004Arg0 = null;
         java.lang.Double var10004Arg1 = null;

         var10004Arg1 = new Double(var12);
         var10004Arg0 = new Double(var10000);

         var12 = method_979a18e3d483(var10004Arg0, var10004Arg1, xorValue);
         var14++;
      }
   }

   public static float min(long var0, float[] floatArray) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue2 = var7 ^ 123985031936614L;
      Range.getRangeControlState();
      if (floatArray.length == 0) {
         throw new IllegalArgumentException("Array cannot be empty.");
      }

      float var12 = floatArray[0];
      int var13 = 1;

      while (true) {
         while (var13 >= floatArray.length) {
            if (var7 >= 0L) {
               return var12;
            }
         }

         float var10001 = floatArray[var13];
         java.lang.Long var10004Arg0_ = null;
         java.lang.Float var10004Arg1_ = null;
         final float var10004Arg2_ = var12;
         var10004Arg1_ = new Float(var10001);
         var10004Arg0_ = new Long(xorValue2);

         var12 = method_92b1f8fc76f6(var10004Arg0_, var10004Arg1_, var10004Arg2_);
         var13++;
      }
   }

   public static double method_4e7b5a0357c0(double var0, long var2, double var4, double var6) {
      long var13 = var2;

      var13 = a ^ var13;
      long xorValue3 = var13 ^ 91200710525098L;

      java.lang.Long var10004Slot2 = new Long(xorValue3);
      java.lang.Double var10004Slot1 = new Double(var4);
      java.lang.Double var10004Slot0 = new Double(var0);

      double var10000 = method_979a18e3d483(var10004Slot0, var10004Slot1, var10004Slot2);

      java.lang.Long var10004Slot2____ = new Long(xorValue3);
      java.lang.Double var10004Slot1____ = new Double(var6);
      java.lang.Double var10004Slot0____ = new Double(var10000);

      return method_979a18e3d483(var10004Slot0____, var10004Slot1____, var10004Slot2____);
   }

   public static double method_979a18e3d483(double var0, double var2, long var4) {
      Range.getRangeControlState();
      if (Double.isNaN(var0)) {
         return var2;
      }

      return Double.isNaN(var2) ? var0 : Math.min(var0, var2);
   }

   public static float method_c21452238409(float var0, float var1, float var2, long var3) {
      long var10 = var3;
      var10 = a ^ var10;
      long xorValue4 = var10 ^ 111481364818648L;

      java.lang.Float var10004Slot2_ = new Float(var1);
      java.lang.Float var10004Slot1_ = new Float(var0);
      java.lang.Long var10004Slot0_ = new Long(xorValue4);

      float var10001 = method_92b1f8fc76f6(var10004Slot0_, var10004Slot1_, var10004Slot2_);

      java.lang.Float var10004Slot2_____ = new Float(var2);
      java.lang.Float var10004Slot1_____ = new Float(var10001);
      java.lang.Long var10004Slot0_____ = new Long(xorValue4);

      return method_92b1f8fc76f6(var10004Slot0_____, var10004Slot1_____, var10004Slot2_____);
   }

   public static float method_92b1f8fc76f6(long var0, float var2, float var3) {
      Range.getRangeControlState();
      if (Float.isNaN(var2)) {
         return var3;
      }

      return Float.isNaN(var3) ? var2 : Math.min(var2, var3);
   }

   public static double method_6813e3de49c3(double[] doubleArray2, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue5 = var7 ^ 134893426971891L;
      Range.getRangeControlState();
      if (doubleArray2 == null) {
         throw new IllegalArgumentException("The Array must not be null");
      }

      if (doubleArray2.length == 0) {
         throw new IllegalArgumentException("Array cannot be empty.");
      }

      double var12 = doubleArray2[0];

      for (int var14 = 1; var14 < doubleArray2.length; var14++) {
         double var10000 = doubleArray2[var14];
         java.lang.Double var10004Arg0__ = null;
         java.lang.Long var10004Arg1__ = null;
         final double var10004Arg2__ = var12;
         var10004Arg1__ = new Long(xorValue5);
         var10004Arg0__ = new Double(var10000);

         var12 = method_10b9b6619235(var10004Arg0__, var10004Arg1__, var10004Arg2__);
      }

      return var12;
   }

   public static float max(long var0, float[] floatArray2) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue6 = var7 ^ 125950022539501L;
      Range.getRangeControlState();
      if (floatArray2.length == 0) {
         throw new IllegalArgumentException("Array cannot be empty.");
      }

      float var12 = floatArray2[0];
      int var13 = 1;

      while (true) {
         while (var13 >= floatArray2.length) {
            if (var7 > 0L) {
               return var12;
            }
         }

         float var10001 = floatArray2[var13];
         java.lang.Long var10004Arg0___ = null;
         java.lang.Float var10004Arg1___ = null;
         final float var10004Arg2___ = var12;
         var10004Arg1___ = new Float(var10001);
         var10004Arg0___ = new Long(xorValue6);

         var12 = method_95257949a808(var10004Arg0___, var10004Arg1___, var10004Arg2___);
         var13++;
      }
   }

   public static double max(long var0, double var2, double var4, double var6) {
      long var11 = var0;

      var11 = a ^ var11;
      long xorValue7 = var11 ^ 113955899658878L;

      java.lang.Double var10004Slot2__ = new Double(var4);
      java.lang.Long var10004Slot1__ = new Long(xorValue7);
      java.lang.Double var10004Slot0__ = new Double(var2);

      double var10000 = method_10b9b6619235(var10004Slot0__, var10004Slot1__, var10004Slot2__);

      java.lang.Double var10004Slot2______ = new Double(var6);
      java.lang.Long var10004Slot1______ = new Long(xorValue7);
      java.lang.Double var10004Slot0______ = new Double(var10000);

      return method_10b9b6619235(var10004Slot0______, var10004Slot1______, var10004Slot2______);
   }

   public static double method_10b9b6619235(double var0, long var2, double var4) {
      Range.getRangeControlState();
      if (Double.isNaN(var0)) {
         return var4;
      }

      return Double.isNaN(var4) ? var0 : Math.max(var0, var4);
   }

   public static float method_1705d9d1d09b(long var0, float var2, float var3, float var4) {
      long var8 = var0;

      var8 = a ^ var8;
      long xorValue8 = var8 ^ 120697521290915L;

      java.lang.Float var10004Slot2___ = new Float(var3);
      java.lang.Float var10004Slot1___ = new Float(var2);
      java.lang.Long var10004Slot0___ = new Long(xorValue8);

      float var10001 = method_95257949a808(var10004Slot0___, var10004Slot1___, var10004Slot2___);

      java.lang.Float var10004Slot2_______ = new Float(var4);
      java.lang.Float var10004Slot1_______ = new Float(var10001);
      java.lang.Long var10004Slot0_______ = new Long(xorValue8);

      return method_95257949a808(var10004Slot0_______, var10004Slot1_______, var10004Slot2_______);
   }

   public static float method_95257949a808(long var0, float var2, float var3) {
      Range.getRangeControlState();
      if (Float.isNaN(var2)) {
         return var3;
      }

      return Float.isNaN(var3) ? var2 : Math.max(var2, var3);
   }

   private static IllegalArgumentException a(IllegalArgumentException illegalArgumentException) {
      return illegalArgumentException;
   }
}
