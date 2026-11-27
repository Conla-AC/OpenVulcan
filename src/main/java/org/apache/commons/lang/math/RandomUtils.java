package org.apache.commons.lang.math;

import java.util.Random;

public class RandomUtils {
   public static final Random JVM_RANDOM = new JVMRandom();

   public static int method_0d5e1bed1c2a() {
      
      return method_85c20b9b1941(JVM_RANDOM);
   }

   public static int method_85c20b9b1941(Random random) {
      
      return random.nextInt();
   }

   public static int nextInt(int var0) {
      
      return method_b301803b7660(JVM_RANDOM, var0);
   }

   public static int method_b301803b7660(Random random2, int var1) {
      
      return random2.nextInt(var1);
   }

   public static long method_195d6ea95dd1() {
      
      return nextLong(JVM_RANDOM);
   }

   public static long nextLong(Random random3) {
      
      return random3.nextLong();
   }

   public static boolean method_3b0264c2e8d0() {
      
      return nextBoolean(JVM_RANDOM);
   }

   public static boolean nextBoolean(Random random4) {
      
      return random4.nextBoolean();
   }

   public static float nextFloat() {
      
      return method_40a1e0722250(JVM_RANDOM);
   }

   public static float method_40a1e0722250(Random random5) {
      
      return random5.nextFloat();
   }

   public static double nextDouble() {
      
      return method_670a0763dfd1(JVM_RANDOM);
   }

   public static double method_670a0763dfd1(Random random6) {
      
      return random6.nextDouble();
   }
}
