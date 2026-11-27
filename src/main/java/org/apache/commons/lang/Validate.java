package org.apache.commons.lang;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

public class Validate {
   private static final long a = 113402251739571L;

   public static void method_4b4075462831(boolean var0, String var1, Object var2, long var3) {
      if (!var0) {
         throw new IllegalArgumentException(var1 + var2);
      }
   }

   public static void isTrue(boolean var0, long var1, String var3, long var4) {
      throw new IllegalArgumentException(var3 + var4);
   }

   public static void method_0527794b5d06(boolean var0, String var1, double var2, long var4) {
      if (!var0) {
         throw new IllegalArgumentException(var1 + var2);
      }
   }

   public static void method_02770f516353(boolean var0, String var1, long var2) {
      if (!var0) {
         throw new IllegalArgumentException(var1);
      }
   }

   public static void method_1173c48e35d2(long var0, boolean var2) {
      if (!var2) {
         throw new IllegalArgumentException("The validated expression is false");
      }
   }

   public static void notNull(long var0, Object var2) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue = var6 ^ 128405085730445L;

      method_c12f9b1db1d5(var2, xorValue, "The validated object is null");
   }

   public static void method_c12f9b1db1d5(Object var0, long var1, String var3) {
      if (var0 == null) {
         throw new IllegalArgumentException(var3);
      }
   }

   public static void method_8ea46bcca95f(long var0, Object[] objectArray, String var3) {
      if (objectArray == null || objectArray.length == 0) {
         throw new IllegalArgumentException(var3);
      }
   }

   public static void method_b579aec915c5(Object[] objectArray2, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue2 = var7 ^ 37364465436167L;

      method_8ea46bcca95f(xorValue2, objectArray2, "The validated array is empty");
   }

   public static void method_1f8856d7b392(Collection collection2, String var1, long var2) {
      if (collection2 == null || collection2.size() == 0) {
         throw new IllegalArgumentException(var1);
      }
   }

   public static void method_faf46c35252c(long var0, Collection collection3) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue3 = var6 ^ 47001792197006L;

      method_1f8856d7b392(collection3, "The validated collection is empty", xorValue3);
   }

   public static void notEmpty(long var0, Map map2, String var3) {
      if (map2 == null || map2.size() == 0) {
         throw new IllegalArgumentException(var3);
      }
   }

   public static void method_ff4c3e1d5f91(Map map3, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue4 = var6 ^ 78253997264666L;

      notEmpty(xorValue4, map3, "The validated map is empty");
   }

   public static void method_da3c67f919b0(String var0, long var1, String var3) {
      if (var0 == null || var0.length() == 0) {
         throw new IllegalArgumentException(var3);
      }
   }

   public static void method_7c2358857c66(long var0, String var2) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue5 = var7 ^ 49353265802382L;

      method_da3c67f919b0(var2, xorValue5, "The validated string is empty");
   }

   public static void method_ba51f3029a22(Object[] objectArray3, long var1, String var3) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue6 = var8 ^ 108182053145596L;

      notNull(xorValue6, objectArray3);
      int var14 = 0;

      while (var14 < objectArray3.length || var8 < 0L) {
         if (var8 > 0L) {
            if (objectArray3[var14] == null) {
               throw new IllegalArgumentException(var3);
            }

            var14++;
         }
      }
   }

   public static void method_f0d060076202(long var0, Object[] objectArray4) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue7 = var6 ^ 55107398233592L;

      notNull(xorValue7, objectArray4);

      int var12 = 0;

      while (var12 < objectArray4.length || var6 <= 0L) {
         if (var6 > 0L) {
            if (objectArray4[var12] == null) {
               throw new IllegalArgumentException("The validated array contains null element at index: " + var12);
            }

            var12++;
         }
      }
   }

   public static void noNullElements(Collection collection4, long var1, String var3) {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue8 = var7 ^ 87752572046946L;

      notNull(xorValue8, collection4);

      for (Object var17 : collection4) {
         while (var17 == null) {
            var17 = new IllegalArgumentException(var3);
            if (var7 >= 0L) {
               throw (IllegalArgumentException)var17;
            }
         }
      }
   }

   public static void method_bc2518e17aa7(Collection collection5, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue9 = var7 ^ 27675093368557L;

      notNull(xorValue9, collection5);
      int var12 = 0;

      for (Iterator iterator2 = collection5.iterator(); iterator2.hasNext(); var12++) {
         if (iterator2.next() == null) {
            throw new IllegalArgumentException("The validated collection contains null element at index: " + var12);
         }
      }
   }

   public static void allElementsOfType(Collection collection6, Class javaType, String var2, long var3) {
      long var10 = var3;
      var10 = a ^ var10;
      long xorValue10 = var10 ^ 29884757080265L;

      notNull(xorValue10, collection6);

      notNull(xorValue10, javaType);
      Iterator iterator3 = collection6.iterator();

      while (iterator3.hasNext()) {
         if (!javaType.isInstance(iterator3.next())) {
            throw new IllegalArgumentException(var2);
         }
      }
   }

   public static void method_46f60eca5c74(Collection collection7, Class javaType2, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue11 = var7 ^ 123416824981845L;

      notNull(xorValue11, collection7);

      notNull(xorValue11, javaType2);
      int var14 = 0;

      for (Iterator iterator4 = collection7.iterator(); iterator4.hasNext(); var14++) {
         if (!javaType2.isInstance(iterator4.next())) {
            throw new IllegalArgumentException("The validated collection contains an element not of type " + javaType2.getName() + " at index: " + var14);
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException illegalArgumentException) {
      return illegalArgumentException;
   }
}
