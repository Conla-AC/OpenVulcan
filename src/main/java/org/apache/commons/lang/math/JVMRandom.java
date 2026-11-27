package org.apache.commons.lang.math;

import java.util.Random;

public final class JVMRandom extends Random {
   private static final long serialVersionUID = 1L;
   private static final Random SHARED_RANDOM = new Random();
   private boolean constructed = false;
   private static final long a = 46138040803374L;
   private static final String b = "Upper bound for nextInt must be positive";

   public JVMRandom() {
      this.constructed = true;
   }

   public synchronized void setSeed(long var1) {
      if (this.constructed) {
         throw new UnsupportedOperationException();
      }
   }

   public synchronized double nextGaussian() {
      throw new UnsupportedOperationException();
   }

   public void nextBytes(byte[] byteArray) {
      throw new UnsupportedOperationException();
   }

   public int nextInt() {
      return this.nextInt(Integer.MAX_VALUE);
   }

   public int nextInt(int var1) {
      return SHARED_RANDOM.nextInt(var1);
   }

   public long nextLong() {
      long xorValue = (a ^ 35240462939487L) ^ 120541566042512L;

      java.lang.Long var10003Arg0 = new Long(Long.MAX_VALUE);

      return nextLong(var10003Arg0, xorValue);
   }

   public static long nextLong(long var0, long var2) {
      Range.getRangeControlState();

      long var14;
      long var16;
      do {
         var16 = next63bits();
         var14 = var16 % var0;
      } while (var16 - var14 + (var0 - 1L) < 0L);

      return var14;
   }

   public boolean nextBoolean() {
      return SHARED_RANDOM.nextBoolean();
   }

   public float nextFloat() {
      return SHARED_RANDOM.nextFloat();
   }

   public double nextDouble() {
      return SHARED_RANDOM.nextDouble();
   }

   private static long next63bits() {
      return SHARED_RANDOM.nextLong() & Long.MAX_VALUE;
   }

   private static int bitsRequired(long var0, long var2) {
      long var7 = var0;

      Range.getRangeControlState();
      long var12 = var7;
      int var14 = 0;

      while (var7 >= 0L) {
         if (var12 == 0L) {
            return var14;
         }

         var14++;
         var7 <<= 1;
         var12 >>= 1;
      }

      return 64 - var14;
   }

   private static UnsupportedOperationException a(UnsupportedOperationException unsupportedOperationException) {
      return unsupportedOperationException;
   }
}
