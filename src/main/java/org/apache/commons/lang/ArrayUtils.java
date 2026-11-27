package org.apache.commons.lang;

import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import me.frep.vulcan.spigot.RuntimeSymbolResolver;
import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.lang.builder.ToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;

public class ArrayUtils {
   public static final Object[] EMPTY_OBJECT_ARRAY = new Object[0];
   public static final Class[] EMPTY_CLASS_ARRAY = new Class[0];
   public static final String[] EMPTY_STRING_ARRAY = new String[0];
   public static final long[] EMPTY_LONG_ARRAY = new long[0];
   public static final Long[] EMPTY_LONG_OBJECT_ARRAY = new Long[0];
   public static final int[] EMPTY_INT_ARRAY = new int[0];
   public static final Integer[] EMPTY_INTEGER_OBJECT_ARRAY = new Integer[0];
   public static final short[] EMPTY_SHORT_ARRAY = new short[0];
   public static final Short[] EMPTY_SHORT_OBJECT_ARRAY = new Short[0];
   public static final byte[] EMPTY_BYTE_ARRAY = new byte[0];
   public static final Byte[] EMPTY_BYTE_OBJECT_ARRAY = new Byte[0];
   public static final double[] EMPTY_DOUBLE_ARRAY = new double[0];
   public static final Double[] EMPTY_DOUBLE_OBJECT_ARRAY = new Double[0];
   public static final float[] EMPTY_FLOAT_ARRAY = new float[0];
   public static final Float[] EMPTY_FLOAT_OBJECT_ARRAY = new Float[0];
   public static final boolean[] EMPTY_BOOLEAN_ARRAY = new boolean[0];
   public static final Boolean[] EMPTY_BOOLEAN_OBJECT_ARRAY = new Boolean[0];
   public static final char[] EMPTY_CHAR_ARRAY = new char[0];
   public static final Character[] EMPTY_CHARACTER_OBJECT_ARRAY = new Character[0];
   public static final int INDEX_NOT_FOUND = -1;
   static Class Vulcan_t;
   private static int Vulcan_J = 102;
   private static final long a = 64878069156197L;

   public static String toString(long var0, Object var2) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue = var7 ^ 127261091303034L;

      return toString((java.lang.Object)(var2), (java.lang.String)("{}"), (long)(xorValue));
   }

   public static String toString(Object var0, String var1, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue2 = var7 ^ 87011935572917L;
      if (var0 == null) {
         return var1;
      }

      ToStringBuilder toStringBuilder = new ToStringBuilder(var0, ToStringStyle.SIMPLE_STYLE);

      return toStringBuilder.method_d32ae089a342(xorValue2, var0).toString();
   }

   // Legacy entry retained for reflective and external callers.
   public static String method_72fb193efac7(Object var0, String var1, long var2) {
      return toString(var0, var1, var2);
   }

   public static int hashCode(Object object, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue3 = var6 ^ 33495216266730L;
      HashCodeBuilder hashCodeBuilder = new HashCodeBuilder();

      hashCodeBuilder = hashCodeBuilder.append((java.lang.Object)(object), (long)(xorValue3));

      return hashCodeBuilder.toHashCode();
   }

   public static boolean isEquals(Object var0, long var1, Object var3) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue4 = var8 ^ 94576408345085L;
      EqualsBuilder equalsBuilder = new EqualsBuilder();

      equalsBuilder = equalsBuilder.method_07f2050a58f8(var0, xorValue4, var3);

      return equalsBuilder.isEquals();
   }

   public static Map toMap(Object[] objectArray, long var1) {
      long var7 = var1;
      var7 = a ^ var7;

      if (objectArray == null) {
         return null;
      }

      HashMap hashMap = new HashMap((int)(objectArray.length * 1.5));
      int var11 = 0;

      while (true) {
         Object var10000;
         if (var11 < objectArray.length) {
            var10000 = objectArray[var11];
         } else {
            var10000 = hashMap;
            if (var7 > 0L) {
               return hashMap;
            }
         }

         Object var12 = var10000;

         if (var12 instanceof Entry) {
            Entry entry = (Entry)var12;
            hashMap.put(entry.getKey(), entry.getValue());
         } else {
            if (!(var12 instanceof Object[])) {
               throw new IllegalArgumentException("Array element " + var11 + ", '" + var12 + "', is neither of type Map.Entry nor an Array");
            }
            Object[] objectArray2 = (Object[])var12;
            if (var7 > 0L) {
               if (objectArray2.length < 2) {
                  throw new IllegalArgumentException("Array element " + var11 + ", '" + var12 + "', has a length less than 2");
               }

               hashMap.put(objectArray2[0], objectArray2[1]);
            }
         }
         if (var7 <= 0L) {
            continue;
         }

         var11++;
      }
   }

   public static Object[] method_da24cbd9e6c8(long var0, Object[] objectArray3) {
      return objectArray3 == null ? null : objectArray3.clone();
   }

   public static long[] clone(int var0, int var1, long[] longArray, int var3) {
      return longArray == null ? null : longArray.clone();
   }

   public static int[] method_82e85a051324(long var0, int[] intArray) {
      return intArray == null ? null : intArray.clone();
   }

   public static short[] method_2acedf37feb7(short[] shortArray, long var1) {
      return shortArray == null ? null : shortArray.clone();
   }

   public static char[] method_d52b9e81c248(long var0, char[] charArray) {
      return charArray == null ? null : charArray.clone();
   }

   public static byte[] method_d09cfe0fd0c0(long var0, byte[] byteArray) {
      return byteArray == null ? null : byteArray.clone();
   }

   public static double[] method_c978bd7a39ec(long var0, double[] doubleArray) {
      return doubleArray == null ? null : doubleArray.clone();
   }

   public static float[] method_756096fbe86b(long var0, float[] floatArray) {
      return floatArray == null ? null : floatArray.clone();
   }

   public static boolean[] method_2c2cee1ac76c(long var0, boolean[] booleanArray) {
      return booleanArray == null ? null : booleanArray.clone();
   }

   public static Object[] method_997420787c1a(Object[] objectArray4, long var1) {
      return objectArray4 != null && objectArray4.length != 0 ? objectArray4 : EMPTY_OBJECT_ARRAY;
   }

   public static String[] method_724c4c368bad(String[] stringArray, long var1) {
      return stringArray != null && stringArray.length != 0 ? stringArray : EMPTY_STRING_ARRAY;
   }

   public static long[] method_5d0a548e8d98(long var0, long[] longArray2) {
      return longArray2 != null && longArray2.length != 0 ? longArray2 : EMPTY_LONG_ARRAY;
   }

   public static int[] method_74c84c99e9b6(int[] intArray2, long var1) {
      return intArray2 != null && intArray2.length != 0 ? intArray2 : EMPTY_INT_ARRAY;
   }

   public static short[] method_b29d9e8b0739(short[] shortArray2, long var1) {
      return shortArray2 != null && shortArray2.length != 0 ? shortArray2 : EMPTY_SHORT_ARRAY;
   }

   public static char[] method_76d4e171649c(int var0, char[] charArray2, int var2, int var3) {
      return charArray2 != null && charArray2.length != 0 ? charArray2 : EMPTY_CHAR_ARRAY;
   }

   public static byte[] method_d0dcf7a8ca41(long var0, byte[] byteArray2) {
      return byteArray2 != null && byteArray2.length != 0 ? byteArray2 : EMPTY_BYTE_ARRAY;
   }

   public static double[] method_3fa992ad2831(long var0, double[] doubleArray2) {
      return doubleArray2 != null && doubleArray2.length != 0 ? doubleArray2 : EMPTY_DOUBLE_ARRAY;
   }

   public static float[] method_368f97323e99(float[] floatArray2, long var1) {
      return floatArray2 != null && floatArray2.length != 0 ? floatArray2 : EMPTY_FLOAT_ARRAY;
   }

   public static boolean[] method_543be9528b12(long var0, boolean[] booleanArray2) {
      return booleanArray2 != null && booleanArray2.length != 0 ? booleanArray2 : EMPTY_BOOLEAN_ARRAY;
   }

   public static Long[] method_8a836a55061d(Long[] longArray3, long var1) {
      return longArray3 != null && longArray3.length != 0 ? longArray3 : EMPTY_LONG_OBJECT_ARRAY;
   }

   public static Integer[] method_fc419429b8aa(long var0, Integer[] integerArray) {
      return integerArray != null && integerArray.length != 0 ? integerArray : EMPTY_INTEGER_OBJECT_ARRAY;
   }

   public static Short[] toObject(Short[] shortArray3, int var1, long var2) {
      return shortArray3 != null && shortArray3.length != 0 ? shortArray3 : EMPTY_SHORT_OBJECT_ARRAY;
   }

   public static Character[] method_2f1b5fd11906(long var0, Character[] characterArray) {
      return characterArray != null && characterArray.length != 0 ? characterArray : EMPTY_CHARACTER_OBJECT_ARRAY;
   }

   public static Byte[] method_ddad36c0abb8(Byte[] byteArray3, long var1) {
      return byteArray3 != null && byteArray3.length != 0 ? byteArray3 : EMPTY_BYTE_OBJECT_ARRAY;
   }

   public static Double[] method_fe3a509421e8(long var0, Double[] doubleArray3) {
      return doubleArray3 != null && doubleArray3.length != 0 ? doubleArray3 : EMPTY_DOUBLE_OBJECT_ARRAY;
   }

   public static Float[] method_522e0430445b(Float[] floatArray3, long var1) {
      return floatArray3 != null && floatArray3.length != 0 ? floatArray3 : EMPTY_FLOAT_OBJECT_ARRAY;
   }

   public static Boolean[] nullToEmpty(Boolean[] booleanArray3, long var1) {
      return booleanArray3 != null && booleanArray3.length != 0 ? booleanArray3 : EMPTY_BOOLEAN_OBJECT_ARRAY;
   }

   public static Object[] method_1d428a8400e8(Object[] objectArray5, int var1, int var2, long var3) {
      int var9 = var1;
      int var12 = var2;
      long var10 = var3;
      var10 = a ^ var10;
      byte var13 = 0;
      if (objectArray5 == null) {
         return null;
      }

      int var10000 = var9;
      int var10001 = var13;
      if (var10 > 0L) {
         if (var9 < 0) {
            var9 = 0;
         }

         var10000 = var12;

         var10001 = objectArray5.length;
      }

      if (var10000 > var10001) {
         var12 = objectArray5.length;
      }

      var10000 = var12 - var9;

      int var14 = var10000;
      Class componentType = objectArray5.getClass().getComponentType();
      if (var14 <= 0) {
         return (Object[])Array.newInstance(componentType, 0);
      }

      Object[] objectArray6 = (Object[])Array.newInstance(componentType, var14);
      System.arraycopy(objectArray5, var9, objectArray6, 0, var14);
      return objectArray6;
   }

   public static long[] subarray(long[] longArray4, long var1, int var3, int var4) {
      long var9 = var1;
      int var11 = var3;
      int var12 = var4;
      var9 = a ^ var9;
      byte var13 = 102;
      if (longArray4 == null) {
         return null;
      }

      int var10000 = var11;
      int var10001 = var13;
      if (var9 >= 0L) {
         if (var11 < 0) {
            var11 = 0;
         }
         var10000 = var12;
         if (!(var9 <= 0L)) {
            var10001 = longArray4.length;
            if (var10000 > var10001) {
               var12 = longArray4.length;
            }
            var10000 = var12 - var11;
         }
      } else {
         if (var10000 > var10001) {
            var12 = longArray4.length;
         }
         var10000 = var12 - var11;
      }

      int var14 = var10000;
      if (var14 <= 0) {
         return EMPTY_LONG_ARRAY;
      }

      long[] longArray5 = new long[var14];
      System.arraycopy(longArray4, var11, longArray5, 0, var14);
      return longArray5;
   }

   // Legacy entry retained for reflective and external callers.
   public static long[] method_c38c01d22233(long[] longArray4, long var1, int var3, int var4) {
      return subarray(longArray4, var1, var3, var4);
   }

   public static int[] method_ce71113f15e4(int[] intArray3, long var1, int var3, int var4) {
      long var11 = var1;
      int var10 = var3;
      int var9 = var4;
      var11 = a ^ var11;
      byte var13 = 102;
      if (intArray3 == null) {
         return null;
      }

      int var10000 = var10;
      int var10001 = var13;
      if (var11 >= 0L) {
         if (var10 < 0) {
            var10 = 0;
         }
         var10000 = var9;
         if (!(var11 <= 0L)) {
            var10001 = intArray3.length;
            if (var10000 > var10001) {
               var9 = intArray3.length;
            }
            var10000 = var9 - var10;
         }
      } else {
         if (var10000 > var10001) {
            var9 = intArray3.length;
         }
         var10000 = var9 - var10;
      }

      int var14 = var10000;
      if (var14 <= 0) {
         return EMPTY_INT_ARRAY;
      }

      int[] intArray4 = new int[var14];
      System.arraycopy(intArray3, var10, intArray4, 0, var14);
      return intArray4;
   }

   public static short[] subarray(short[] shortArray4, int var1, long var2, int var4) {
      int var8 = var1;
      long var10 = var2;
      int var9 = var4;
      var10 = a ^ var10;
      byte var13 = 102;
      if (shortArray4 == null) {
         return null;
      }

      int var10000 = var8;
      int var10001 = var13;
      if (var10 > 0L) {
         if (var8 < 0) {
            var8 = 0;
         }

         var10000 = var9;

         var10001 = shortArray4.length;
      }

      if (var10000 > var10001) {
         var9 = shortArray4.length;
      }

      var10000 = var9 - var8;

      int var14 = var10000;
      if (var14 <= 0) {
         return EMPTY_SHORT_ARRAY;
      }

      short[] shortArray5 = new short[var14];
      System.arraycopy(shortArray4, var8, shortArray5, 0, var14);
      return shortArray5;
   }

   public static char[] subarray(long var0, char[] charArray3, int var3, int var4) {
      long var10 = var0;

      int var9 = var3;
      int var12 = var4;
      var10 = a ^ var10;
      byte var13 = 102;
      if (charArray3 == null) {
         return null;
      }

      int var10000 = var9;
      int var10001 = var13;
      if (var10 >= 0L) {
         if (var9 < 0) {
            var9 = 0;
         }

         var10000 = var12;

         var10001 = charArray3.length;
      }

      if (var10000 > var10001) {
         var12 = charArray3.length;
      }

      var10000 = var12 - var9;

      int var14 = var10000;
      if (var14 <= 0) {
         return EMPTY_CHAR_ARRAY;
      }

      char[] charArray4 = new char[var14];
      System.arraycopy(charArray3, var9, charArray4, 0, var14);
      return charArray4;
   }

   // Legacy entry retained for reflective and external callers.
   public static char[] method_48e097a1d5f7(long var0, char[] charArray3, int var3, int var4) {
      return subarray(var0, charArray3, var3, var4);
   }

   public static byte[] clone(byte[] byteArray4, int var1, int var2, long var3) {
      int var10 = var1;
      int var9 = var2;
      long var11 = var3;
      var11 = a ^ var11;
      byte var13 = 0;
      if (byteArray4 == null) {
         return null;
      }

      int var10000 = var10;
      int var10001 = var13;
      if (var11 > 0L) {
         if (var10 < 0) {
            var10 = 0;
         }

         var10000 = var9;

         var10001 = byteArray4.length;
      }

      if (var10000 > var10001) {
         var9 = byteArray4.length;
      }

      var10000 = var9 - var10;

      int var14 = var10000;
      if (var14 <= 0) {
         return EMPTY_BYTE_ARRAY;
      }

      byte[] byteArray5 = new byte[var14];
      System.arraycopy(byteArray4, var10, byteArray5, 0, var14);
      return byteArray5;
   }

   public static double[] subarray(double[] doubleArray4, long var1, int var3, int var4) {
      long var10 = var1;
      int var9 = var3;
      int var8 = var4;
      var10 = a ^ var10;
      byte var13 = 0;
      if (doubleArray4 == null) {
         return null;
      }

      int var10000 = var9;
      int var10001 = var13;
      if (var10 > 0L) {
         if (var9 < 0) {
            var9 = 0;
         }

         var10000 = var8;

         var10001 = doubleArray4.length;
      }

      if (var10000 > var10001) {
         var8 = doubleArray4.length;
      }

      var10000 = var8 - var9;

      int var14 = var10000;
      if (var14 <= 0) {
         return EMPTY_DOUBLE_ARRAY;
      }

      double[] doubleArray5 = new double[var14];
      System.arraycopy(doubleArray4, var9, doubleArray5, 0, var14);
      return doubleArray5;
   }

   // Legacy entry retained for reflective and external callers.
   public static double[] method_37018045be17(double[] doubleArray4, long var1, int var3, int var4) {
      return subarray(doubleArray4, var1, var3, var4);
   }

   public static float[] subarray(float[] floatArray4, long var1, int var3, int var4) {
      long var11 = var1;
      int var10 = var3;
      int var9 = var4;
      var11 = a ^ var11;
      byte var13 = 0;
      if (floatArray4 == null) {
         return null;
      }

      int var10000 = var10;
      int var10001 = var13;
      if (var11 >= 0L) {
         if (var10 < 0) {
            var10 = 0;
         }

         var10000 = var9;

         var10001 = floatArray4.length;
      }

      if (var10000 > var10001) {
         var9 = floatArray4.length;
      }

      var10000 = var9 - var10;

      int var14 = var10000;
      if (var14 <= 0) {
         return EMPTY_FLOAT_ARRAY;
      }

      float[] floatArray5 = new float[var14];
      System.arraycopy(floatArray4, var10, floatArray5, 0, var14);
      return floatArray5;
   }

   // Legacy entry retained for reflective and external callers.
   public static float[] method_cebd0c59a9d6(float[] floatArray4, long var1, int var3, int var4) {
      return subarray(floatArray4, var1, var3, var4);
   }

   public static boolean[] subarray(boolean[] booleanArray4, long var1, int var3, int var4) {
      long var8 = var1;
      int var12 = var3;
      int var11 = var4;
      var8 = a ^ var8;
      byte var13 = 0;
      if (booleanArray4 == null) {
         return null;
      }

      int var10000 = var12;
      int var10001 = var13;
      if (var8 >= 0L) {
         if (var12 < 0) {
            var12 = 0;
         }
         var10000 = var11;
         if (!(var8 <= 0L)) {
            var10001 = booleanArray4.length;
            if (var10000 > var10001) {
               var11 = booleanArray4.length;
            }
            var10000 = var11 - var12;
         }
      } else {
         if (var10000 > var10001) {
            var11 = booleanArray4.length;
         }
         var10000 = var11 - var12;
      }

      int var14 = var10000;
      if (var14 <= 0) {
         return EMPTY_BOOLEAN_ARRAY;
      }

      boolean[] booleanArray5 = new boolean[var14];
      System.arraycopy(booleanArray4, var12, booleanArray5, 0, var14);
      return booleanArray5;
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean[] method_1fac4a9ebe2e(boolean[] booleanArray4, long var1, int var3, int var4) {
      return subarray(booleanArray4, var1, var3, var4);
   }

   public static boolean method_2d895a9724b9(Object[] objectArray7, Object[] objectArray8, long var2) {
      Object[] objectArray11;

      long var12 = var2;
      var12 = a ^ var12;
      byte var11 = 0;
      if (objectArray7 == null) {
         objectArray11 = objectArray8;
         if (!(var12 <= 0L)) {
            if (objectArray8 != null && objectArray8.length > 0) {
               return false;
            }
            objectArray11 = objectArray8;
         }
      } else {
         objectArray11 = objectArray8;
      }

      if (objectArray11 == null) {
         objectArray11 = objectArray7;
         if (!(var12 < 0L)) {
            if (objectArray7 != null && objectArray7.length > 0) {
               return false;
            }
            objectArray11 = objectArray7;
         }
      } else {
         objectArray11 = objectArray7;
      }

      if (var12 >= 0L) {
         if (objectArray11 == null) {
            return true;
         }
         objectArray11 = objectArray8;
         if (!(var12 <= 0L)) {
            if (objectArray11 == null) {
               return true;
            }
            objectArray11 = objectArray7;
         }
      } else {
         if (objectArray11 == null) {
            return true;
         }
         objectArray11 = objectArray7;
      }

      int length2 = objectArray11.length;
      int var10001 = var11;
      if (var12 >= 0L) {
         var10001 = objectArray8.length;
      }

      return length2 == var10001;
   }

   public static boolean method_3b0264c2e8d0(long var0, long[] longArray6, long[] longArray7) {
      long[] longArray10;

      long var12 = var0;
      var12 = a ^ var12;
      byte var11 = 0;
      if (longArray6 == null) {
         longArray10 = longArray7;
         if (!(var12 < 0L)) {
            if (longArray7 != null && longArray7.length > 0) {
               return false;
            }
            longArray10 = longArray7;
         }
      } else {
         longArray10 = longArray7;
      }

      if (longArray10 == null) {
         longArray10 = longArray6;
         if (!(var12 < 0L)) {
            if (longArray6 != null && longArray6.length > 0) {
               return false;
            }
            longArray10 = longArray6;
         }
      } else {
         longArray10 = longArray6;
      }

      if (var12 > 0L) {
         if (longArray10 == null) {
            return true;
         }

         longArray10 = longArray7;
      }

      if (longArray10 == null) {
         return true;
      }

      longArray10 = longArray6;

      int length3 = longArray10.length;
      int var10001 = var11;
      if (var12 > 0L) {
         var10001 = longArray7.length;
      }

      return length3 == var10001;
   }

   public static boolean method_825de05f7bed(int[] intArray5, int[] intArray6, long var2) {
      int[] intArray9;

      long var12 = var2;
      var12 = a ^ var12;
      byte var11 = 102;
      if (intArray5 == null) {
         intArray9 = intArray6;
         if (!(var12 <= 0L)) {
            if (intArray6 != null && intArray6.length > 0) {
               return false;
            }
            intArray9 = intArray6;
         }
      } else {
         intArray9 = intArray6;
      }

      if (intArray9 == null) {
         intArray9 = intArray5;
         if (!(var12 < 0L)) {
            if (intArray5 != null && intArray5.length > 0) {
               return false;
            }
            intArray9 = intArray5;
         }
      } else {
         intArray9 = intArray5;
      }

      if (var12 >= 0L) {
         if (intArray9 == null) {
            return true;
         }

         intArray9 = intArray6;
      }

      if (intArray9 == null) {
         return true;
      }

      intArray9 = intArray5;

      int length4 = intArray9.length;
      int var10001 = var11;
      if (var12 > 0L) {
         var10001 = intArray6.length;
      }

      return length4 == var10001;
   }

   public static boolean method_15e979a5ad00(short[] shortArray6, long var1, short[] shortArray7) {
      short[] shortArray10;

      long var12 = var1;
      var12 = a ^ var12;
      byte var11 = 0;
      if (shortArray6 == null) {
         shortArray10 = shortArray7;
         if (!(var12 <= 0L)) {
            if (shortArray7 != null && shortArray7.length > 0) {
               return false;
            }
            shortArray10 = shortArray7;
         }
      } else {
         shortArray10 = shortArray7;
      }

      if (shortArray10 == null) {
         shortArray10 = shortArray6;
         if (!(var12 < 0L)) {
            if (shortArray6 != null && shortArray6.length > 0) {
               return false;
            }
            shortArray10 = shortArray6;
         }
      } else {
         shortArray10 = shortArray6;
      }

      if (var12 >= 0L) {
         if (shortArray10 == null) {
            return true;
         }

         shortArray10 = shortArray7;
      }

      if (shortArray10 == null) {
         return true;
      }

      shortArray10 = shortArray6;

      int length5 = shortArray10.length;
      int var10001 = var11;
      if (var12 >= 0L) {
         var10001 = shortArray7.length;
      }

      return length5 == var10001;
   }

   public static boolean method_f038306c7960(char[] charArray5, long var1, char[] charArray6) {
      char[] charArray9;

      long var12 = var1;
      var12 = a ^ var12;
      byte var11 = 102;
      if (charArray5 == null) {
         charArray9 = charArray6;
         if (!(var12 <= 0L)) {
            if (charArray6 != null && charArray6.length > 0) {
               return false;
            }
            charArray9 = charArray6;
         }
      } else {
         charArray9 = charArray6;
      }

      if (charArray9 == null) {
         charArray9 = charArray5;
         if (!(var12 <= 0L)) {
            if (charArray5 != null && charArray5.length > 0) {
               return false;
            }
            charArray9 = charArray5;
         }
      } else {
         charArray9 = charArray5;
      }

      if (var12 > 0L) {
         if (charArray9 == null) {
            return true;
         }

         charArray9 = charArray6;
      }

      if (charArray9 == null) {
         return true;
      }

      charArray9 = charArray5;

      int length6 = charArray9.length;
      int var10001 = var11;
      if (var12 >= 0L) {
         var10001 = charArray6.length;
      }

      return length6 == var10001;
   }

   public static boolean method_82a5bfdfb18d(long var0, byte[] byteArray6, byte[] byteArray7) {
      byte[] byteArray10;

      long var12 = var0;
      var12 = a ^ var12;
      byte var11 = 102;
      if (byteArray6 == null) {
         byteArray10 = byteArray7;
         if (!(var12 < 0L)) {
            if (byteArray7 != null && byteArray7.length > 0) {
               return false;
            }
            byteArray10 = byteArray7;
         }
      } else {
         byteArray10 = byteArray7;
      }

      if (byteArray10 == null) {
         byteArray10 = byteArray6;
         if (!(var12 <= 0L)) {
            if (byteArray6 != null && byteArray6.length > 0) {
               return false;
            }
            byteArray10 = byteArray6;
         }
      } else {
         byteArray10 = byteArray6;
      }

      if (var12 > 0L) {
         if (byteArray10 == null) {
            return true;
         }

         byteArray10 = byteArray7;
      }

      if (byteArray10 == null) {
         return true;
      }

      byteArray10 = byteArray6;

      int length7 = byteArray10.length;
      int var10001 = var11;
      if (var12 > 0L) {
         var10001 = byteArray7.length;
      }

      return length7 == var10001;
   }

   public static boolean method_74546ed9c1f6(double[] doubleArray6, double[] doubleArray7, long var2) {
      double[] doubleArray10;

      long var12 = var2;
      var12 = a ^ var12;
      byte var11 = 102;
      if (doubleArray6 == null) {
         doubleArray10 = doubleArray7;
         if (!(var12 <= 0L)) {
            if (doubleArray7 != null && doubleArray7.length > 0) {
               return false;
            }
            doubleArray10 = doubleArray7;
         }
      } else {
         doubleArray10 = doubleArray7;
      }

      if (doubleArray10 == null) {
         doubleArray10 = doubleArray6;
         if (!(var12 < 0L)) {
            if (doubleArray6 != null && doubleArray6.length > 0) {
               return false;
            }
            doubleArray10 = doubleArray6;
         }
      } else {
         doubleArray10 = doubleArray6;
      }

      if (var12 >= 0L) {
         if (doubleArray10 == null) {
            return true;
         }
         doubleArray10 = doubleArray7;
         if (!(var12 <= 0L)) {
            if (doubleArray10 == null) {
               return true;
            }
            doubleArray10 = doubleArray6;
         }
      } else {
         if (doubleArray10 == null) {
            return true;
         }
         doubleArray10 = doubleArray6;
      }

      int length8 = doubleArray10.length;
      int var10001 = var11;
      if (var12 >= 0L) {
         var10001 = doubleArray7.length;
      }

      return length8 == var10001;
   }

   public static boolean method_6045cbf0a05a(long var0, float[] floatArray6, float[] floatArray7) {
      float[] floatArray10;

      long var12 = var0;
      var12 = a ^ var12;
      byte var11 = 0;
      if (floatArray6 == null) {
         floatArray10 = floatArray7;
         if (!(var12 < 0L)) {
            if (floatArray7 != null && floatArray7.length > 0) {
               return false;
            }
            floatArray10 = floatArray7;
         }
      } else {
         floatArray10 = floatArray7;
      }

      if (floatArray10 == null) {
         floatArray10 = floatArray6;
         if (!(var12 < 0L)) {
            if (floatArray6 != null && floatArray6.length > 0) {
               return false;
            }
            floatArray10 = floatArray6;
         }
      } else {
         floatArray10 = floatArray6;
      }

      if (var12 > 0L) {
         if (floatArray10 == null) {
            return true;
         }

         floatArray10 = floatArray7;
      }

      if (floatArray10 == null) {
         return true;
      }

      floatArray10 = floatArray6;

      int length9 = floatArray10.length;
      int var10001 = var11;
      if (var12 > 0L) {
         var10001 = floatArray7.length;
      }

      return length9 == var10001;
   }

   public static boolean isSameLength(boolean[] booleanArray6, long var1, boolean[] booleanArray7) {
      boolean[] booleanArray10;

      long var12 = var1;
      var12 = a ^ var12;
      byte var11 = 0;
      if (booleanArray6 == null) {
         booleanArray10 = booleanArray7;
         if (!(var12 <= 0L)) {
            if (booleanArray7 != null && booleanArray7.length > 0) {
               return false;
            }
            booleanArray10 = booleanArray7;
         }
      } else {
         booleanArray10 = booleanArray7;
      }

      if (booleanArray10 == null) {
         booleanArray10 = booleanArray6;
         if (!(var12 < 0L)) {
            if (booleanArray6 != null && booleanArray6.length > 0) {
               return false;
            }
            booleanArray10 = booleanArray6;
         }
      } else {
         booleanArray10 = booleanArray6;
      }

      if (var12 > 0L) {
         if (booleanArray10 == null) {
            return true;
         }

         booleanArray10 = booleanArray7;
      }

      if (booleanArray10 == null) {
         return true;
      }

      booleanArray10 = booleanArray6;

      int length10 = booleanArray10.length;
      int var10001 = var11;
      if (var12 >= 0L) {
         var10001 = booleanArray7.length;
      }

      return length10 == var10001;
   }

   public static int getLength(long var0, Object var2) {
      return var2 == null ? 0 : Array.getLength(var2);
   }

   public static boolean isSameType(Object var0, Object var1, long var2) { if (var0 != null && var1 != null) {
         return var0.getClass().getName().equals(var1.getClass().getName());
      }

      throw new IllegalArgumentException("The Array must not be null");
   }

   public static void method_ff4c3e1d5f91(long var0, Object[] objectArray12) { if (objectArray12 == null) { return; }

      int var10 = 0;

      for (int var11 = objectArray12.length - 1; var11 > var10; var10++) {
         Object var12 = objectArray12[var11];
         objectArray12[var11] = objectArray12[var10];
         objectArray12[var10] = var12;
         var11--;
      }
   }

   public static void reverse(long[] longArray11, long var1) { if (longArray11 == null) { return; }

      int var10 = 0;

      for (int var11 = longArray11.length - 1; var11 > var10; var10++) {
         long var12 = longArray11[var11];
         longArray11[var11] = longArray11[var10];
         longArray11[var10] = var12;
         var11--;
      }
   }

   public static void method_00f2eda524d9(int[] intArray10, long var1) { if (intArray10 == null) { return; }

      int var10 = 0;

      for (int var11 = intArray10.length - 1; var11 > var10; var10++) {
         int var12 = intArray10[var11];
         intArray10[var11] = intArray10[var10];
         intArray10[var10] = var12;
         var11--;
      }
   }

   public static void method_bc2518e17aa7(long var0, short[] shortArray11) { if (shortArray11 == null) { return; }

      int var10 = 0;

      for (int var11 = shortArray11.length - 1; var11 > var10; var10++) {
         short var12 = shortArray11[var11];
         shortArray11[var11] = shortArray11[var10];
         shortArray11[var10] = var12;
         var11--;
      }
   }

   public static void method_7b0cbbd5a0d0(char[] charArray10, long var1) { if (charArray10 == null) { return; }

      int var10 = 0;

      for (int var11 = charArray10.length - 1; var11 > var10; var10++) {
         char var12 = charArray10[var11];
         charArray10[var11] = charArray10[var10];
         charArray10[var10] = var12;
         var11--;
      }
   }

   public static void method_f114ca03df2e(byte[] byteArray11, long var1) { if (byteArray11 == null) { return; }

      int var10 = 0;

      for (int var11 = byteArray11.length - 1; var11 > var10; var10++) {
         byte var12 = byteArray11[var11];
         byteArray11[var11] = byteArray11[var10];
         byteArray11[var10] = var12;
         var11--;
      }
   }

   public static void method_c8a0fe7bd2e9(long var0, double[] doubleArray11) { if (doubleArray11 == null) { return; }

      int var10 = 0;

      for (int var11 = doubleArray11.length - 1; var11 > var10; var10++) {
         double var12 = doubleArray11[var11];
         doubleArray11[var11] = doubleArray11[var10];
         doubleArray11[var10] = var12;
         var11--;
      }
   }

   public static void method_95ae6bbf2482(float[] floatArray11, long var1) { if (floatArray11 == null) { return; }

      int var10 = 0;

      for (int var11 = floatArray11.length - 1; var11 > var10; var10++) {
         float var12 = floatArray11[var11];
         floatArray11[var11] = floatArray11[var10];
         floatArray11[var10] = var12;
         var11--;
      }
   }

   public static void method_0527794b5d06(long var0, boolean[] booleanArray11) { if (booleanArray11 == null) { return; }

      int var10 = 0;

      for (int var11 = booleanArray11.length - 1; var11 > var10; var10++) {
         boolean var12 = booleanArray11[var11];
         booleanArray11[var11] = booleanArray11[var10];
         booleanArray11[var10] = var12;
         var11--;
      }
   }

   public static int method_5a08897da6f3(Object[] objectArray13, Object var1, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue5 = var8 ^ 9664483768001L;

      java.lang.Integer var10005Arg2 = new Integer(0);

      return method_3884451ff7e2(objectArray13, var1, var10005Arg2, xorValue5);
   }

   public static int method_3884451ff7e2(Object[] objectArray14, Object var1, int var2, long var3) {
      long var8 = var3;
      var8 = a ^ var8;
      byte var13 = 0;
      if (objectArray14 == null) {
         return -1;
      }

      byte var10000;
      if (var1 == null) {
         int var14 = var2;

         while (true) {
            if (var14 >= objectArray14.length) {
               var10000 = var13;
               if (var8 > 0L) {
                  return -1;
               }
            }

            if (objectArray14[var14] == null) {
               return var14;
            }

            var14++;
         }
      } else {
         var10000 = (byte)(objectArray14.getClass().getComponentType().isInstance(var1) ? 1 : 0);
      }

      if (var10000 != 0) {
         for (int var16 = var2; var16 < objectArray14.length; var16++) {
            boolean var17 = var1.equals(objectArray14[var16]);

            if (var17) {
               return var16;
            }
         }
      }

      return -1;
   }

   public static int method_9fdad170694b(long var0, Object[] objectArray15, Object var3) {
      long var9 = var0;

      var9 = a ^ var9;
      long xorValue6 = var9 ^ 5155795189615L;

      final int maX_VALUE = Integer.MAX_VALUE;
      java.lang.Long var10005Arg2_ = new Long(xorValue6);

      return method_2e7965711db5(objectArray15, var3, var10005Arg2_, maX_VALUE);
   }

   public static int method_2e7965711db5(Object[] objectArray16, Object var1, long var2, int var4) {
      long var11 = var2;
      int var9 = var4;
      var11 = a ^ var11;
      byte var13 = 0;
      if (objectArray16 == null) {
         return -1;
      }

      int var10000 = var9;
      int var10001 = var13;
      if (var11 > 0L) {
         var10000 = var9;

         var10001 = objectArray16.length;
      }
      if (!(var10000 < var10001)) {
         var10000 = objectArray16.length - 1;
         var9 = var10000;
      }

      byte var17;
      if (var1 == null) {
         int var14 = var9;

         while (true) {
            if (var14 < 0) {
               var17 = var13;
               if (var11 >= 0L) {
                  if (var11 > 0L) {
                     return -1;
                  }
                  break;
               }
            }

            if (objectArray16[var14] == null) {
               return var14;
            }

            var14--;
         }
      } else {
         var17 = (byte)(objectArray16.getClass().getComponentType().isInstance(var1) ? 1 : 0);
      }

      if (var17 != 0) {
         for (int var16 = var9; var16 >= 0; var16--) {
            boolean var18 = var1.equals(objectArray16[var16]);

            if (var18) {
               return var16;
            }
         }
      }

      return -1;
   }

   public static boolean contains(Object[] objectArray17, Object var1, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue7 = var8 ^ 79957453328895L;

      return method_5a08897da6f3(objectArray17, var1, xorValue7) != -1;
   }

   public static int method_f8f26323533e(long var0, long[] longArray12, long var3) {
      long var9 = var0;

      var9 = a ^ var9;
      long xorValue8 = var9 ^ 28801677272158L;

      final int var10005Arg3__ = 0;
      java.lang.Long var10005Arg2__ = new Long(var3);

      java.lang.Long var10005Arg0__ = new Long(xorValue8);

      return method_432f07758a15(var10005Arg0__, longArray12, var10005Arg2__, var10005Arg3__);
   }

   public static int method_432f07758a15(long var0, long[] longArray13, long var3, int var5) {
      long var9 = var0;

      var9 = a ^ var9;

      if (longArray13 == null) {
         return -1;
      }

      for (int var16 = var5; var16 < longArray13.length || var9 <= 0L; var16++) {
         long var18;
         int var10000 = (var18 = var3 - longArray13[var16]) == 0L ? 0 : (var18 < 0L ? -1 : 1);

         if ((var10000 == 0)) {
            return var16;
         }
      }

      return -1;
   }

   public static int method_289993d923af(long var0, long[] longArray14, long var3) {
      long var11 = var0;

      var11 = a ^ var11;
      long xorValue9 = var11 ^ 84208475012667L;

      java.lang.Integer var10005Arg2___ = new Integer(Integer.MAX_VALUE);
      java.lang.Long var10005Arg1___ = new Long(var3);

      return method_80a2631231d2(longArray14, var10005Arg1___, var10005Arg2___, xorValue9);
   }

   public static int method_80a2631231d2(long[] longArray15, long var1, int var3, long var4) {
      int var11 = var3;
      long var9 = var4;
      var9 = a ^ var9;
      byte var15 = 0;
      if (longArray15 == null) {
         return -1;
      }

      int var10000 = var11;
      int var10001 = var15;
      if (var9 >= 0L) {
         var10000 = var11;
         var10001 = var15;
      }

      if (var9 > 0L) {
         var10001 = longArray15.length;
      }

      if (var10000 >= var10001) {
         var11 = longArray15.length - 1;
      }

      for (int var16 = var11; var16 >= 0 || var9 <= 0L; var16--) {
         long var19;
         var10000 = (var19 = var1 - longArray15[var16]) == 0L ? 0 : (var19 < 0L ? -1 : 1);

         if ((var10000 == 0)) {
            return var16;
         }
      }

      return -1;
   }

   public static boolean contains(long var0, long[] longArray16, long var3) {
      long var9 = var0;

      var9 = a ^ var9;
      long xorValue10 = var9 ^ 63296857550180L;

      java.lang.Long var10004Arg0 = new Long(xorValue10);

      return method_f8f26323533e(var10004Arg0, longArray16, var3) != -1;
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_83e54afeab87(long var0, long[] longArray16, long var3) {
      return contains(var0, longArray16, var3);
   }

   public static int method_adfdb17ab413(int[] intArray11, int var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue11 = var9 ^ 137780627198620L;

      final int var10005Arg3____ = 0;
      java.lang.Long var10005Arg2____ = new Long(xorValue11);
      java.lang.Integer var10005Arg1____ = new Integer(var1);

      return method_b3263f9c3564(intArray11, var10005Arg1____, var10005Arg2____, var10005Arg3____);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static int method_b3263f9c3564(int[] intArray12, int var1, long var2, int var4) {
      long var9 = var2;

      var9 = a ^ var9;
      byte var13 = 102;
      if (intArray12 == null) {
         return -1;
      }

      int var14 = var4;

      while (var14 < intArray12.length || var9 <= 0L) {
         boolean advanceSearchIteration = false;

         do {
            int var10000 = var1;

            if (var9 > 0L) {
               if (var1 == intArray12[var14]) {
                  return var14;
               }

               var14++;
               var10000 = var13;
            }

            if (var10000 != 0) { advanceSearchIteration = true; break; }
         } while (var9 <= 0L);
         if (advanceSearchIteration) { continue; }

         return -1;
      }

      return -1;
   }

   public static int method_1960af761545(int[] intArray13, int var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue12 = var9 ^ 19600074416416L;

      java.lang.Integer var10005Arg2_____ = new Integer(Integer.MAX_VALUE);
      java.lang.Integer var10005Arg1_____ = new Integer(var1);

      return method_ccc61585c084(intArray13, var10005Arg1_____, var10005Arg2_____, xorValue12);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static int method_ccc61585c084(int[] intArray14, int var1, int var2, long var3) {
      int var12 = var2;
      long var9 = var3;
      var9 = a ^ var9;
      byte var13 = 102;
      if (intArray14 == null) {
         return -1;
      }

      int var10000 = var12;
      int var10001 = var13;
      if (var9 > 0L) {
         var10000 = var12;
         var10001 = var13;
      }

      if (var9 > 0L) {
         var10001 = intArray14.length;
      }

      if (var10000 >= var10001) {
         var12 = intArray14.length - 1;
      }

      int var14 = var12;

      while (var14 >= 0 || var9 < 0L) {
         boolean advanceSearchIteration = false;

         do {
            int var16 = var1;

            if (var9 > 0L) {
               if (var1 == intArray14[var14]) {
                  return var14;
               }

               var14--;
               var16 = var13;
            }

            if (var16 != 0) { advanceSearchIteration = true; break; }
         } while (var9 < 0L);
         if (advanceSearchIteration) { continue; }

         return -1;
      }

      return -1;
   }

   public static boolean contains(int[] intArray15, long var1, int var3) {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue13 = var7 ^ 47351046499514L;

      java.lang.Integer var10004Arg1_ = new Integer(var3);

      return method_adfdb17ab413(intArray15, var10004Arg1_, xorValue13) != -1;
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_e10218415f2e(int[] intArray15, long var1, int var3) {
      return contains(intArray15, var1, var3);
   }

   public static int method_bdea92d2c2d9(short[] shortArray12, int var1, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue14 = var8 ^ 77940457850587L;

      java.lang.Integer var10005Arg2______ = new Integer(0);
      java.lang.Integer var10005Arg1______ = new Integer(var1);

      return method_b301803b7660(shortArray12, var10005Arg1______, var10005Arg2______, xorValue14);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static int method_b301803b7660(short[] shortArray13, int var1, int var2, long var3) {
      long var8 = var3;
      var8 = a ^ var8;
      byte var13 = 0;
      if (shortArray13 == null) {
         return -1;
      }

      int var14 = var2;

      while (var14 < shortArray13.length || var8 < 0L) {
         boolean advanceSearchIteration = false;

         do {
            int var10000 = var1;

            if (var8 >= 0L) {
               if (var1 == shortArray13[var14]) {
                  return var14;
               }

               var14++;
               var10000 = var13;
            }

            if (var10000 == 0) { advanceSearchIteration = true; break; }
         } while (var8 < 0L);
         if (advanceSearchIteration) { continue; }

         return -1;
      }

      return -1;
   }

   public static int method_2b42622f4f73(short[] shortArray14, long var1, int var3) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue15 = var9 ^ 45175501564524L;

      final int maX_VALUE2 = Integer.MAX_VALUE;
      java.lang.Integer var10005Arg2_______ = new Integer(var3);
      java.lang.Long var10005Arg1_______ = new Long(xorValue15);

      return method_994028b0411a(shortArray14, var10005Arg1_______, var10005Arg2_______, maX_VALUE2);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static int method_994028b0411a(short[] shortArray15, long var1, int var3, int var4) {
      long var10 = var1;

      int var12 = var4;
      var10 = a ^ var10;
      byte var13 = 0;
      if (shortArray15 == null) {
         return -1;
      }

      int var10000 = var12;
      int var10001 = var13;
      if (var10 >= 0L) {
         var10000 = var12;
         var10001 = var13;
      }

      if (var10 >= 0L) {
         var10001 = shortArray15.length;
      }

      if (var10000 >= var10001) {
         var12 = shortArray15.length - 1;
      }

      int var14 = var12;

      while (var14 >= 0 || var10 < 0L) {
         boolean advanceSearchIteration = false;

         do {
            int var16 = var3;

            if (var10 > 0L) {
               if (var3 == shortArray15[var14]) {
                  return var14;
               }

               var14--;
               var16 = var13;
            }

            if (var16 == 0) { advanceSearchIteration = true; break; }
         } while (var10 < 0L);
         if (advanceSearchIteration) { continue; }

         return -1;
      }

      return -1;
   }

   public static boolean method_afaed3ece28f(short[] shortArray16, long var1, int var3) {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue16 = var7 ^ 59269769467266L;

      java.lang.Integer var10004Arg1__ = new Integer(var3);

      return method_bdea92d2c2d9(shortArray16, var10004Arg1__, xorValue16) != -1;
   }

   public static int method_1e843d29bf58(char[] charArray11, long var1, int var3) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue17 = var8 ^ 67310306238048L;

      final int var10005Arg3________ = 0;
      java.lang.Long var10005Arg2________ = new Long(xorValue17);
      java.lang.Integer var10005Arg1________ = new Integer(var3);

      return method_ce52dff5259f(charArray11, var10005Arg1________, var10005Arg2________, var10005Arg3________);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static int method_ce52dff5259f(char[] charArray12, int var1, long var2, int var4) {
      long var8 = var2;

      var8 = a ^ var8;
      byte var13 = 0;
      if (charArray12 == null) {
         return -1;
      }

      int var14 = var4;

      while (var14 < charArray12.length || var8 <= 0L) {
         boolean advanceSearchIteration = false;

         do {
            int var10000 = var1;

            if (var8 > 0L) {
               if (var1 == charArray12[var14]) {
                  return var14;
               }

               var14++;
               var10000 = var13;
            }

            if (var10000 == 0) { advanceSearchIteration = true; break; }
         } while (var8 <= 0L);
         if (advanceSearchIteration) { continue; }

         return -1;
      }

      return -1;
   }

   public static int method_e6e8e4169411(char[] charArray13, int var1, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue18 = var7 ^ 80691378940928L;

      java.lang.Integer var10005Arg2_________ = new Integer(Integer.MAX_VALUE);
      java.lang.Integer var10005Arg1_________ = new Integer(var1);

      return method_e64a46780ce1(charArray13, var10005Arg1_________, var10005Arg2_________, xorValue18);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static int method_e64a46780ce1(char[] charArray14, int var1, int var2, long var3) {
      int var10 = var2;
      long var8 = var3;
      var8 = a ^ var8;
      byte var13 = 102;
      if (charArray14 == null) {
         return -1;
      }

      int var10000 = var10;
      int var10001 = var13;
      if (var8 > 0L) {
         var10000 = var10;
         var10001 = var13;
      }

      if (var8 > 0L) {
         var10001 = charArray14.length;
      }

      if (var10000 >= var10001) {
         var10 = charArray14.length - 1;
      }

      int var14 = var10;

      while (var14 >= 0 || var8 < 0L) {
         boolean advanceSearchIteration = false;

         do {
            int var16 = var1;

            if (var8 >= 0L) {
               if (var1 == charArray14[var14]) {
                  return var14;
               }

               var14--;
               var16 = var13;
            }

            if (var16 != 0) { advanceSearchIteration = true; break; }
         } while (var8 < 0L);
         if (advanceSearchIteration) { continue; }

         return -1;
      }

      return -1;
   }

   public static boolean method_312a4a6e2099(char[] charArray15, long var1, int var3) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue19 = var8 ^ 59042261793006L;

      java.lang.Long var10004Arg1___ = new Long(xorValue19);

      return method_1e843d29bf58(charArray15, var10004Arg1___, var3) != -1;
   }

   public static int method_a0318c346b21(byte[] byteArray12, int var1, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue20 = var7 ^ 89989546964175L;

      java.lang.Integer var10005Arg2__________ = new Integer(0);
      java.lang.Integer var10005Arg1__________ = new Integer(var1);

      return method_d272a1f4fedb(byteArray12, var10005Arg1__________, var10005Arg2__________, xorValue20);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static int method_d272a1f4fedb(byte[] byteArray13, int var1, int var2, long var3) {
      long var10 = var3;
      var10 = a ^ var10;
      byte var13 = 0;
      if (byteArray13 == null) {
         return -1;
      }

      int var14 = var2;

      while (var14 < byteArray13.length || var10 < 0L) {
         boolean advanceSearchIteration = false;

         do {
            int var10000 = var1;

            if (var10 > 0L) {
               if (var1 == byteArray13[var14]) {
                  return var14;
               }

               var14++;
               var10000 = var13;
            }

            if (var10000 == 0) { advanceSearchIteration = true; break; }
         } while (var10 < 0L);
         if (advanceSearchIteration) { continue; }

         return -1;
      }

      return -1;
   }

   public static int method_7fd71d4f843e(long var0, byte[] byteArray14, int var3) {
      long var9 = var0;

      var9 = a ^ var9;
      long xorValue21 = var9 ^ 89321876675233L;

      java.lang.Integer var10005Arg2___________ = new Integer(Integer.MAX_VALUE);
      java.lang.Integer var10005Arg1___________ = new Integer(var3);

      return method_b70c74d6b0b9(byteArray14, var10005Arg1___________, var10005Arg2___________, xorValue21);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static int method_b70c74d6b0b9(byte[] byteArray15, int var1, int var2, long var3) {
      int var8 = var2;
      long var10 = var3;
      var10 = a ^ var10;
      byte var13 = 102;
      if (byteArray15 == null) {
         return -1;
      }

      int var10000 = var8;
      int var10001 = var13;
      if (var10 >= 0L) {
         var10000 = var8;
         var10001 = var13;
      }

      if (var10 > 0L) {
         var10001 = byteArray15.length;
      }

      if (var10000 >= var10001) {
         var8 = byteArray15.length - 1;
      }

      int var14 = var8;

      while (var14 >= 0 || var10 < 0L) {
         boolean advanceSearchIteration = false;

         do {
            int var16 = var1;

            if (var10 >= 0L) {
               if (var1 == byteArray15[var14]) {
                  return var14;
               }

               var14--;
               var16 = var13;
            }

            if (var16 != 0) { advanceSearchIteration = true; break; }
         } while (var10 < 0L);
         if (advanceSearchIteration) { continue; }

         return -1;
      }

      return -1;
   }

   public static boolean method_af4956152ae2(byte[] byteArray16, long var1, int var3) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue22 = var9 ^ 46712484189626L;

      java.lang.Integer var10004Arg1____ = new Integer(var3);

      return method_a0318c346b21(byteArray16, var10004Arg1____, xorValue22) != -1;
   }

   public static int method_f3fe1a83f4d7(double[] doubleArray12, double var1, long var3) {
      long var11 = var3;
      var11 = a ^ var11;
      long xorValue23 = var11 ^ 70993672532356L;

      java.lang.Integer var10005Arg2____________ = new Integer(0);
      java.lang.Double var10005Arg1____________ = new Double(var1);

      return method_625af51d7162(doubleArray12, var10005Arg1____________, var10005Arg2____________, xorValue23);
   }

   public static int method_47597c4c4c92(double[] doubleArray13, double var1, double var3, long var5) {
      long var14 = var5;
      var14 = a ^ var14;
      long xorValue24 = var14 ^ 98257869609029L;

      java.lang.Integer var10006Arg3 = new Integer(0);
      java.lang.Double var10006Arg2 = new Double(var1);

      java.lang.Long var10006Arg0 = new Long(xorValue24);

      return method_33270d47f08c(var10006Arg0, doubleArray13, var10006Arg2, var10006Arg3, var3);
   }

   public static int method_625af51d7162(double[] doubleArray14, double var1, int var3, long var4) {
      long var9 = var4;
      var9 = a ^ var9;
      long xorValue25 = var9 ^ 126247940281425L;

      if (method_51ebbc1b29b8(doubleArray14, xorValue25)) {
         return -1;
      }

      for (int var18 = var3; var18 < doubleArray14.length; var18++) {
         if (var1 == doubleArray14[var18]) {
            return var18;
         }
      }

      return -1;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static int method_33270d47f08c(long var0, double[] doubleArray15, double var3, int var5, double var6) {
      long var15 = var0;

      var15 = a ^ var15;
      long xorValue26 = var15 ^ 9609354185770L;
      byte var21 = 102;

      if (method_51ebbc1b29b8(doubleArray15, xorValue26)) {
         return -1;
      }

      double var22 = var3 - var6;
      double var24 = var3 + var6;
      int var26 = var5;

      while (var26 < doubleArray15.length || var15 < 0L) {
         boolean advanceSearchIteration = false;

         do {
            double var29;
            int var10000 = (var29 = doubleArray15[var26] - var22) == 0.0 ? 0 : (var29 < 0.0 ? -1 : 1);

            if (var15 > 0L) {
               if (var10000 >= 0 && doubleArray15[var26] <= var24) {
                  return var26;
               }
               var26++;
               advanceSearchIteration = true;
               break;
            }

            if (var10000 <= 0) {
               return var26;
            }

            var26++;

            advanceSearchIteration = true; break;
         } while (var15 < 0L);
         if (advanceSearchIteration) { continue; }
      }

      return -1;
   }

   public static int method_0655d7747128(double[] doubleArray16, long var1, double var3) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue27 = var8 ^ 16653463796056L;

      final int maX_VALUE3 = Integer.MAX_VALUE;
      java.lang.Long var10005Arg2_____________ = new Long(xorValue27);
      java.lang.Double var10005Arg1_____________ = new Double(var3);

      return method_071488ce93fa(doubleArray16, var10005Arg1_____________, var10005Arg2_____________, maX_VALUE3);
   }

   public static int method_b6fc9c990dbc(long var0, double[] doubleArray17, double var3, double var5) {
      long var10 = var0;

      var10 = a ^ var10;
      long xorValue28 = var10 ^ 118279752375645L;

      java.lang.Integer var10006Arg3_ = new Integer(Integer.MAX_VALUE);
      java.lang.Double var10006Arg2_ = new Double(var3);

      java.lang.Long var10006Arg0_ = new Long(xorValue28);

      return method_b220f12d047c(var10006Arg0_, doubleArray17, var10006Arg2_, var10006Arg3_, var5);
   }

   public static int method_071488ce93fa(double[] doubleArray18, double var1, long var3, int var5) {
      long var13 = var3;
      int var10 = var5;
      var13 = a ^ var13;
      long xorValue29 = var13 ^ 27811968166077L;
      byte var17 = 0;

      if (method_51ebbc1b29b8(doubleArray18, xorValue29)) {
         return -1;
      }

      int var10000 = var10;
      int var10001 = var17;
      if (var13 >= 0L) {
         var10000 = var10;
         var10001 = var17;
      }

      if (var13 >= 0L) {
         var10001 = doubleArray18.length;
      }

      if (var10000 >= var10001) {
         var10 = doubleArray18.length - 1;
      }

      for (int var18 = var10; var18 >= 0 || var13 < 0L; var18--) {
         double var22;
         var10000 = (var22 = var1 - doubleArray18[var18]) == 0.0 ? 0 : (var22 < 0.0 ? -1 : 1);

         if ((var10000 == 0)) {
            return var18;
         }
      }

      return -1;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static int method_b220f12d047c(long var0, double[] doubleArray19, double var3, int var5, double var6) {
      long var17 = var0;

      int var12 = var5;

      var17 = a ^ var17;
      long xorValue30 = var17 ^ 122048539530871L;
      byte var21 = 102;

      if (method_51ebbc1b29b8(doubleArray19, xorValue30)) {
         return -1;
      }

      int var10000 = var12;
      int var10001 = var21;
      if (var17 > 0L) {
         var10000 = var12;

         var10001 = doubleArray19.length;
      }
      if (!(var10000 < var10001)) {
         var10000 = doubleArray19.length - 1;
         var12 = var10000;
      }

      double var22 = var3 - var6;
      double var24 = var3 + var6;
      int var26 = var12;

      while (var26 >= 0 || var17 <= 0L) {
         boolean advanceSearchIteration = false;

         do {
            double var30;
            int var29 = (var30 = doubleArray19[var26] - var22) == 0.0 ? 0 : (var30 < 0.0 ? -1 : 1);

            if (var17 >= 0L) { if (var17 > 0L) {
                  if (var29 >= 0 && doubleArray19[var26] <= var24) {
                     return var26;
                  }
                  var26--;
                  advanceSearchIteration = true;
                  break;
               }
               if (var29 != 0) { advanceSearchIteration = true; break; } } else {
               if (var29 <= 0) {
                  return var26;
               }

               var26--;

               advanceSearchIteration = true; break;
            }
         } while (var17 <= 0L);
         if (advanceSearchIteration) { continue; }

         return -1;
      }

      return -1;
   }

   public static boolean contains(long var0, double[] doubleArray20, double var3) {
      long var10 = var0;

      var10 = a ^ var10;
      long xorValue31 = var10 ^ 106470590636358L;

      java.lang.Double var10004Arg1_____ = new Double(var3);

      return method_f3fe1a83f4d7(doubleArray20, var10004Arg1_____, xorValue31) != -1;
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_4bd3d2e297f0(long var0, double[] doubleArray20, double var3) {
      return contains(var0, doubleArray20, var3);
   }

   public static boolean contains(long var0, double[] doubleArray21, double var3, double var5) {
      long var15 = var0;

      var15 = a ^ var15;
      long xorValue32 = var15 ^ 15707005407993L;

      java.lang.Integer var10006Arg3__ = new Integer(0);
      java.lang.Double var10006Arg2__ = new Double(var3);

      java.lang.Long var10006Arg0__ = new Long(xorValue32);

      return method_33270d47f08c(var10006Arg0__, doubleArray21, var10006Arg2__, var10006Arg3__, var5) != -1;
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_124233772c92(long var0, double[] doubleArray21, double var3, double var5) {
      return contains(var0, doubleArray21, var3, var5);
   }

   public static int method_649d927be70d(float[] floatArray12, long var1, float var3) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue33 = var8 ^ 22844714875490L;

      java.lang.Integer var10005Arg2______________ = new Integer(0);
      java.lang.Float var10005Arg1______________ = new Float(var3);

      return method_62a599a0de3c(floatArray12, var10005Arg1______________, var10005Arg2______________, xorValue33);
   }

   public static int method_62a599a0de3c(float[] floatArray13, float var1, int var2, long var3) {
      long var11 = var3;
      var11 = a ^ var11;
      long xorValue34 = var11 ^ 23723236959457L;

      if (method_d7cbd65813c8(xorValue34, floatArray13)) {
         return -1;
      }

      for (int var16 = var2; var16 < floatArray13.length; var16++) {
         if (var1 == floatArray13[var16]) {
            return var16;
         }
      }

      return -1;
   }

   public static int lastIndexOf(float[] floatArray14, long var1, float var3) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue35 = var9 ^ 133802662765660L;

      final int maX_VALUE4 = Integer.MAX_VALUE;
      java.lang.Float var10005Arg2_______________ = new Float(var3);

      java.lang.Long var10005Arg0_______________ = new Long(xorValue35);

      return method_f03a651fd003(var10005Arg0_______________, floatArray14, var10005Arg2_______________, maX_VALUE4);
   }

   public static int method_f03a651fd003(long var0, float[] floatArray15, float var3, int var4) {
      long var8 = var0;

      int var12 = var4;
      var8 = a ^ var8;
      long xorValue36 = var8 ^ 19821911372822L;
      byte var15 = 102;

      if (method_d7cbd65813c8(xorValue36, floatArray15)) {
         return -1;
      }

      int var10000 = var12;
      int var10001 = var15;
      if (var8 > 0L) {
         var10000 = var12;
         var10001 = var15;
      }

      if (var8 > 0L) {
         var10001 = floatArray15.length;
      }

      if (var10000 >= var10001) {
         var12 = floatArray15.length - 1;
      }

      for (int var16 = var12; var16 >= 0 || var8 < 0L; var16--) {
         float var20;
         var10000 = (var20 = var3 - floatArray15[var16]) == 0.0F ? 0 : (var20 < 0.0F ? -1 : 1);

         if ((var10000 == 0)) {
            return var16;
         }
      }

      return -1;
   }

   public static boolean contains(float[] floatArray16, float var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue37 = var9 ^ 49445890266184L;

      java.lang.Long var10004Arg1______ = new Long(xorValue37);

      return method_649d927be70d(floatArray16, var10004Arg1______, var1) != -1;
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_80d0cfc559d8(float[] floatArray16, float var1, long var2) {
      return contains(floatArray16, var1, var2);
   }

   public static int method_b7fe5716c215(long var0, boolean[] booleanArray12, boolean var3) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue38 = var7 ^ 42726726750028L;

      final int var10005Arg3________________ = 0;
      java.lang.Long var10005Arg2________________ = new Long(xorValue38);
      java.lang.Boolean var10005Arg1________________ = new Boolean(var3);

      return indexOf(booleanArray12, var10005Arg1________________, var10005Arg2________________, var10005Arg3________________);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static int indexOf(boolean[] booleanArray13, boolean var1, long var2, int var4) {
      byte var11 = (byte)(var1 ? 1 : 0);
      long var8 = var2;

      var8 = a ^ var8;
      long xorValue39 = var8 ^ 135755684533986L;
      byte var15 = 102;

      if (method_7ce9b3728a5a(xorValue39, booleanArray13)) {
         return -1;
      }

      int var16 = var4;

      while (var16 < booleanArray13.length || var8 <= 0L) {
         boolean advanceSearchIteration = false;

         do {
            byte var10000 = var11;

            if (var8 >= 0L) {
               if (var11 == (booleanArray13[var16] ? 1 : 0)) {
                  return var16;
               }

               var16++;
               var10000 = var15;
            }

            if (var10000 != 0) { advanceSearchIteration = true; break; }
         } while (var8 <= 0L);
         if (advanceSearchIteration) { continue; }

         return -1;
      }

      return -1;
   }

   public static int method_3791941251f1(boolean[] booleanArray14, long var1, boolean var3) {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue40 = var7 ^ 59739129973392L;

      final int maX_VALUE5 = Integer.MAX_VALUE;
      java.lang.Long var10005Arg2_________________ = new Long(xorValue40);
      java.lang.Boolean var10005Arg1_________________ = new Boolean(var3);

      return method_a889866462b3(booleanArray14, var10005Arg1_________________, var10005Arg2_________________, maX_VALUE5);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static int method_a889866462b3(boolean[] booleanArray15, boolean var1, long var2, int var4) {
      byte var8 = (byte)(var1 ? 1 : 0);
      long var10 = var2;
      int var12 = var4;
      var10 = a ^ var10;
      long xorValue41 = var10 ^ 131625902925462L;
      byte var15 = 102;

      if (method_7ce9b3728a5a(xorValue41, booleanArray15)) {
         return -1;
      }

      int var10000 = var12;
      int var10001 = var15;
      if (var10 >= 0L) {
         var10000 = var12;
         var10001 = var15;
      }

      if (var10 > 0L) {
         var10001 = booleanArray15.length;
      }

      if (var10000 >= var10001) {
         var12 = booleanArray15.length - 1;
      }

      int var16 = var12;

      while (var16 >= 0 || var10 <= 0L) {
         boolean advanceSearchIteration = false;

         do {
            byte var19 = var8;

            if (var10 >= 0L) {
               if (var8 == (booleanArray15[var16] ? 1 : 0)) {
                  return var16;
               }

               var16--;
               var19 = var15;
            }

            if (var19 != 0) { advanceSearchIteration = true; break; }
         } while (var10 <= 0L);
         if (advanceSearchIteration) { continue; }

         return -1;
      }

      return -1;
   }

   public static boolean contains(boolean[] booleanArray16, long var1, boolean var3) {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue42 = var7 ^ 8591945770012L;

      java.lang.Long var10004Arg0_______ = new Long(xorValue42);

      return method_b7fe5716c215(var10004Arg0_______, booleanArray16, var3) != -1;
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_c40299a5ea67(boolean[] booleanArray16, long var1, boolean var3) {
      return contains(booleanArray16, var1, var3);
   }

   public static char[] add(long var0, Character[] characterArray2) {
      long var7 = var0;

      var7 = a ^ var7;
      byte var9 = 0;
      if (characterArray2 == null) {
         return null;
      }

      if (characterArray2.length == 0) {
         return EMPTY_CHAR_ARRAY;
      }

      char[] charArray16 = new char[characterArray2.length];

      for (int var11 = 0; var11 < characterArray2.length; var11++) {
         int var10001 = var9;
         if (var7 >= 0L) {
            var10001 = var11;
         }

         charArray16[var10001] = characterArray2[var11];
      }

      return charArray16;
   }

   public static char[] toPrimitive(int var0, Character[] characterArray3, int var2, int var3, int var4) {
      byte var15 = 102;
      if (characterArray3 == null) {
         return null;
      }

      if (characterArray3.length == 0) {
         return EMPTY_CHAR_ARRAY;
      }

      char[] charArray17 = new char[characterArray3.length];

      for (int var17 = 0; var17 < characterArray3.length; var17++) {
         Character var18 = characterArray3[var17];
         int var10001 = var15;
         if (var3 < 0) {
            var10001 = var17;
         }

         charArray17[var10001] = (char)(var18 == null ? var4 : var18);
      }

      return charArray17;
   }

   public static Character[] toObject(char[] charArray18, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      byte var9 = 0;
      if (charArray18 == null) {
         return null;
      }

      if (charArray18.length == 0) {
         return EMPTY_CHARACTER_OBJECT_ARRAY;
      }

      Character[] characterArray4 = new Character[charArray18.length];

      for (int var11 = 0; var11 < charArray18.length; var11++) {
         int var10001 = var9;
         if (var7 >= 0L) {
            var10001 = var11;
         }

         characterArray4[var10001] = new Character(charArray18[var11]);
      }

      return characterArray4;
   }

   // Legacy entry retained for reflective and external callers.
   public static Character[] method_eefc3fc6ab70(char[] charArray18, long var1) {
      return toObject(charArray18, var1);
   }

   public static long[] toPrimitive(long var0, Long[] longArray17) {
      long var7 = var0;

      var7 = a ^ var7;
      byte var9 = 102;
      if (longArray17 == null) {
         return null;
      }

      if (longArray17.length == 0) {
         return EMPTY_LONG_ARRAY;
      }

      long[] longArray18 = new long[longArray17.length];

      for (int var11 = 0; var11 < longArray17.length; var11++) {
         int var10001 = var9;
         if (var7 > 0L) {
            var10001 = var11;
         }

         longArray18[var10001] = longArray17[var11];
      }

      return longArray18;
   }

   // Legacy entry retained for reflective and external callers.
   public static long[] method_5da2fbea20bb(long var0, Long[] longArray17) {
      return toPrimitive(var0, longArray17);
   }

   public static long[] toPrimitive(long var0, Long[] longArray19, long var3) {
      long var8 = var0;

      var8 = a ^ var8;
      byte var13 = 102;
      if (longArray19 == null) {
         return null;
      }

      if (longArray19.length == 0) {
         return EMPTY_LONG_ARRAY;
      }

      long[] longArray20 = new long[longArray19.length];

      for (int var15 = 0; var15 < longArray19.length; var15++) {
         Long var16 = longArray19[var15];
         int var10001 = var13;
         if (var8 > 0L) {
            var10001 = var15;
         }

         longArray20[var10001] = var16 == null ? var3 : var16;
      }

      return longArray20;
   }

   // Legacy entry retained for reflective and external callers.
   public static long[] method_a476f024bf23(long var0, Long[] longArray19, long var3) {
      return toPrimitive(var0, longArray19, var3);
   }

   public static Long[] toObject(long[] longArray21, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      byte var9 = 102;
      if (longArray21 == null) {
         return null;
      }

      if (longArray21.length == 0) {
         return EMPTY_LONG_OBJECT_ARRAY;
      }

      Long[] longArray22 = new Long[longArray21.length];

      for (int var11 = 0; var11 < longArray21.length; var11++) {
         int var10001 = var9;
         if (var7 > 0L) {
            var10001 = var11;
         }

         longArray22[var10001] = new Long(longArray21[var11]);
      }

      return longArray22;
   }

   // Legacy entry retained for reflective and external callers.
   public static Long[] method_e4cce5caf3dc(long[] longArray21, long var1) {
      return toObject(longArray21, var1);
   }

   public static int[] remove(Integer[] integerArray2, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      byte var9 = 0;
      if (integerArray2 == null) {
         return null;
      }

      if (integerArray2.length == 0) {
         return EMPTY_INT_ARRAY;
      }

      int[] intArray16 = new int[integerArray2.length];

      for (int var11 = 0; var11 < integerArray2.length; var11++) {
         int var10001 = var9;
         if (var6 > 0L) {
            var10001 = var11;
         }

         intArray16[var10001] = integerArray2[var11];
      }

      return intArray16;
   }

   public static int[] add(Integer[] integerArray3, int var1, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      byte var11 = 102;
      if (integerArray3 == null) {
         return null;
      }

      if (integerArray3.length == 0) {
         return EMPTY_INT_ARRAY;
      }

      int[] intArray17 = new int[integerArray3.length];

      for (int var13 = 0; var13 < integerArray3.length; var13++) {
         Integer var14 = integerArray3[var13];
         int var10001 = var11;
         if (var8 >= 0L) {
            var10001 = var13;
         }

         intArray17[var10001] = var14 == null ? var1 : var14;
      }

      return intArray17;
   }

   public static Integer[] toObject(long var0, int[] intArray18) {
      long var6 = var0;

      var6 = a ^ var6;
      byte var9 = 102;
      if (intArray18 == null) {
         return null;
      }

      if (intArray18.length == 0) {
         return EMPTY_INTEGER_OBJECT_ARRAY;
      }

      Integer[] integerArray4 = new Integer[intArray18.length];

      for (int var11 = 0; var11 < intArray18.length; var11++) {
         int var10001 = var9;
         if (var6 > 0L) {
            var10001 = var11;
         }

         integerArray4[var10001] = new Integer(intArray18[var11]);
      }

      return integerArray4;
   }

   // Legacy entry retained for reflective and external callers.
   public static Integer[] method_7dd9eb0ef4bb(long var0, int[] intArray18) {
      return toObject(var0, intArray18);
   }

   public static short[] toPrimitive(Short[] shortArray17, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      byte var9 = 0;
      if (shortArray17 == null) {
         return null;
      }

      if (shortArray17.length == 0) {
         return EMPTY_SHORT_ARRAY;
      }

      short[] shortArray18 = new short[shortArray17.length];

      for (int var11 = 0; var11 < shortArray17.length; var11++) {
         int var10001 = var9;
         if (var7 > 0L) {
            var10001 = var11;
         }

         shortArray18[var10001] = shortArray17[var11];
      }

      return shortArray18;
   }

   // Legacy entry retained for reflective and external callers.
   public static short[] method_9a04784ee1f2(Short[] shortArray17, long var1) {
      return toPrimitive(shortArray17, var1);
   }

   public static short[] method_9b195c1bfc71(Short[] shortArray19, long var1, int var3) {
      long var9 = var1;

      var9 = a ^ var9;
      byte var11 = 0;
      if (shortArray19 == null) {
         return null;
      }

      if (shortArray19.length == 0) {
         return EMPTY_SHORT_ARRAY;
      }

      short[] shortArray20 = new short[shortArray19.length];

      for (int var13 = 0; var13 < shortArray19.length; var13++) {
         Short var14 = shortArray19[var13];
         int var10001 = var11;
         if (var9 > 0L) {
            var10001 = var13;
         }

         shortArray20[var10001] = (short)(var14 == null ? var3 : var14);
      }

      return shortArray20;
   }

   public static Short[] toObject(long var0, short[] shortArray21) {
      long var6 = var0;

      var6 = a ^ var6;
      byte var9 = 0;
      if (shortArray21 == null) {
         return null;
      }

      if (shortArray21.length == 0) {
         return EMPTY_SHORT_OBJECT_ARRAY;
      }

      Short[] shortArray22 = new Short[shortArray21.length];

      for (int var11 = 0; var11 < shortArray21.length; var11++) {
         int var10001 = var9;
         if (var6 > 0L) {
            var10001 = var11;
         }

         shortArray22[var10001] = new Short(shortArray21[var11]);
      }

      return shortArray22;
   }

   // Legacy entry retained for reflective and external callers.
   public static Short[] method_f065b2a5b3f4(long var0, short[] shortArray21) {
      return toObject(var0, shortArray21);
   }

   public static byte[] toPrimitive(Byte[] byteArray17, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      byte var9 = 102;
      if (byteArray17 == null) {
         return null;
      }

      if (byteArray17.length == 0) {
         return EMPTY_BYTE_ARRAY;
      }

      byte[] byteArray18 = new byte[byteArray17.length];

      for (int var11 = 0; var11 < byteArray17.length; var11++) {
         int var10001 = var9;
         if (var6 >= 0L) {
            var10001 = var11;
         }

         byteArray18[var10001] = byteArray17[var11];
      }

      return byteArray18;
   }

   // Legacy entry retained for reflective and external callers.
   public static byte[] method_160f1a029566(Byte[] byteArray17, long var1) {
      return toPrimitive(byteArray17, var1);
   }

   public static byte[] method_0b45845a0586(Byte[] byteArray19, int var1, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      byte var11 = 102;
      if (byteArray19 == null) {
         return null;
      }

      if (byteArray19.length == 0) {
         return EMPTY_BYTE_ARRAY;
      }

      byte[] byteArray20 = new byte[byteArray19.length];

      for (int var13 = 0; var13 < byteArray19.length; var13++) {
         Byte var14 = byteArray19[var13];
         int var10001 = var11;
         if (var7 >= 0L) {
            var10001 = var13;
         }

         byteArray20[var10001] = (byte)(var14 == null ? var1 : var14);
      }

      return byteArray20;
   }

   public static Byte[] toObject(byte[] byteArray21, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      byte var9 = 102;
      if (byteArray21 == null) {
         return null;
      }

      if (byteArray21.length == 0) {
         return EMPTY_BYTE_OBJECT_ARRAY;
      }

      Byte[] byteArray22 = new Byte[byteArray21.length];

      for (int var11 = 0; var11 < byteArray21.length; var11++) {
         int var10001 = var9;
         if (var6 > 0L) {
            var10001 = var11;
         }

         byteArray22[var10001] = new Byte(byteArray21[var11]);
      }

      return byteArray22;
   }

   // Legacy entry retained for reflective and external callers.
   public static Byte[] method_38da6754d066(byte[] byteArray21, long var1) {
      return toObject(byteArray21, var1);
   }

   public static double[] toPrimitive(Double[] doubleArray22, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      byte var9 = 102;
      if (doubleArray22 == null) {
         return null;
      }

      if (doubleArray22.length == 0) {
         return EMPTY_DOUBLE_ARRAY;
      }

      double[] doubleArray23 = new double[doubleArray22.length];

      for (int var11 = 0; var11 < doubleArray22.length; var11++) {
         int var10001 = var9;
         if (var6 > 0L) {
            var10001 = var11;
         }

         doubleArray23[var10001] = doubleArray22[var11];
      }

      return doubleArray23;
   }

   // Legacy entry retained for reflective and external callers.
   public static double[] method_6d515b99bfea(Double[] doubleArray22, long var1) {
      return toPrimitive(doubleArray22, var1);
   }

   public static double[] toPrimitive(Double[] doubleArray24, long var1, double var3) {
      long var9 = var1;

      var9 = a ^ var9;
      byte var13 = 102;
      if (doubleArray24 == null) {
         return null;
      }

      if (doubleArray24.length == 0) {
         return EMPTY_DOUBLE_ARRAY;
      }

      double[] doubleArray25 = new double[doubleArray24.length];

      for (int var15 = 0; var15 < doubleArray24.length; var15++) {
         Double var16 = doubleArray24[var15];
         int var10001 = var13;
         if (var9 >= 0L) {
            var10001 = var15;
         }

         doubleArray25[var10001] = var16 == null ? var3 : var16;
      }

      return doubleArray25;
   }

   // Legacy entry retained for reflective and external callers.
   public static double[] method_b8a9bd069735(Double[] doubleArray24, long var1, double var3) {
      return toPrimitive(doubleArray24, var1, var3);
   }

   public static Double[] toObject(long var0, double[] doubleArray26) {
      long var6 = var0;

      var6 = a ^ var6;
      byte var9 = 102;
      if (doubleArray26 == null) {
         return null;
      }

      if (doubleArray26.length == 0) {
         return EMPTY_DOUBLE_OBJECT_ARRAY;
      }

      Double[] doubleArray27 = new Double[doubleArray26.length];

      for (int var11 = 0; var11 < doubleArray26.length; var11++) {
         int var10001 = var9;
         if (var6 >= 0L) {
            var10001 = var11;
         }

         doubleArray27[var10001] = new Double(doubleArray26[var11]);
      }

      return doubleArray27;
   }

   // Legacy entry retained for reflective and external callers.
   public static Double[] method_ee067efba720(long var0, double[] doubleArray26) {
      return toObject(var0, doubleArray26);
   }

   public static float[] toPrimitive(long var0, Float[] floatArray17) {
      long var7 = var0;

      var7 = a ^ var7;
      byte var9 = 0;
      if (floatArray17 == null) {
         return null;
      }

      if (floatArray17.length == 0) {
         return EMPTY_FLOAT_ARRAY;
      }

      float[] floatArray18 = new float[floatArray17.length];

      for (int var11 = 0; var11 < floatArray17.length; var11++) {
         int var10001 = var9;
         if (var7 > 0L) {
            var10001 = var11;
         }

         floatArray18[var10001] = floatArray17[var11];
      }

      return floatArray18;
   }

   // Legacy entry retained for reflective and external callers.
   public static float[] method_58b793ee9e25(long var0, Float[] floatArray17) {
      return toPrimitive(var0, floatArray17);
   }

   public static float[] add(Float[] floatArray19, long var1, float var3) {
      long var9 = var1;

      var9 = a ^ var9;
      byte var11 = 102;
      if (floatArray19 == null) {
         return null;
      }

      if (floatArray19.length == 0) {
         return EMPTY_FLOAT_ARRAY;
      }

      float[] floatArray20 = new float[floatArray19.length];

      for (int var13 = 0; var13 < floatArray19.length; var13++) {
         Float var14 = floatArray19[var13];
         int var10001 = var11;
         if (var9 >= 0L) {
            var10001 = var13;
         }

         floatArray20[var10001] = var14 == null ? var3 : var14;
      }

      return floatArray20;
   }

   public static Float[] toObject(long var0, float[] floatArray21) {
      long var6 = var0;

      var6 = a ^ var6;
      byte var9 = 102;
      if (floatArray21 == null) {
         return null;
      }

      if (floatArray21.length == 0) {
         return EMPTY_FLOAT_OBJECT_ARRAY;
      }

      Float[] floatArray22 = new Float[floatArray21.length];

      for (int var11 = 0; var11 < floatArray21.length; var11++) {
         int var10001 = var9;
         if (var6 > 0L) {
            var10001 = var11;
         }

         floatArray22[var10001] = new Float(floatArray21[var11]);
      }

      return floatArray22;
   }

   public static boolean[] toPrimitive(long var0, Boolean[] booleanArray17) {
      long var6 = var0;

      var6 = a ^ var6;
      byte var9 = 0;
      if (booleanArray17 == null) {
         return null;
      }

      if (booleanArray17.length == 0) {
         return EMPTY_BOOLEAN_ARRAY;
      }

      boolean[] booleanArray18 = new boolean[booleanArray17.length];

      for (int var11 = 0; var11 < booleanArray17.length; var11++) {
         int var10001 = var9;
         if (var6 >= 0L) {
            var10001 = var11;
         }

         booleanArray18[var10001] = booleanArray17[var11];
      }

      return booleanArray18;
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean[] method_caa0b569729f(long var0, Boolean[] booleanArray17) {
      return toPrimitive(var0, booleanArray17);
   }

   public static boolean[] toPrimitive(Boolean[] booleanArray19, boolean var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      byte var11 = 0;
      if (booleanArray19 == null) {
         return null;
      }

      if (booleanArray19.length == 0) {
         return EMPTY_BOOLEAN_ARRAY;
      }

      boolean[] booleanArray20 = new boolean[booleanArray19.length];

      for (int var13 = 0; var13 < booleanArray19.length; var13++) {
         Boolean var14 = booleanArray19[var13];
         int var10001 = var11;
         if (var9 > 0L) {
            var10001 = var13;
         }

         booleanArray20[var10001] = var14 == null ? var1 : var14;
      }

      return booleanArray20;
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean[] method_2ad6d0153e21(Boolean[] booleanArray19, boolean var1, long var2) {
      return toPrimitive(booleanArray19, var1, var2);
   }

   public static Boolean[] toObject(long var0, boolean[] booleanArray21) {
      long var6 = var0;

      var6 = a ^ var6;
      byte var9 = 102;
      if (booleanArray21 == null) {
         return null;
      }

      if (booleanArray21.length == 0) {
         return EMPTY_BOOLEAN_OBJECT_ARRAY;
      }

      Boolean[] booleanArray22 = new Boolean[booleanArray21.length];

      for (int var11 = 0; var11 < booleanArray21.length || var6 < 0L; var11++) {
         int var10001 = var9;
         if (var6 >= 0L) {
            var10001 = var11;
         }

         booleanArray22[var10001] = booleanArray21[var11] ? Boolean.TRUE : Boolean.FALSE;
      }

      return booleanArray22;
   }

   // Legacy entry retained for reflective and external callers.
   public static Boolean[] method_ed32130fbe48(long var0, boolean[] booleanArray21) {
      return toObject(var0, booleanArray21);
   }

   public static boolean method_d10541bb2803(Object[] objectArray18, long var1) {
      return objectArray18 == null || objectArray18.length == 0;
   }

   public static boolean method_1ecf3bd10635(long[] longArray23, long var1) {
      return longArray23 == null || longArray23.length == 0;
   }

   public static boolean isEmpty(long var0, int[] intArray19) {
      return intArray19 == null || intArray19.length == 0;
   }

   public static boolean method_c25a68d47cdb(short[] shortArray23, long var1) {
      return shortArray23 == null || shortArray23.length == 0;
   }

   public static boolean method_7790f1e1264b(char[] charArray19, long var1) {
      return charArray19 == null || charArray19.length == 0;
   }

   public static boolean method_e212465aa809(byte[] byteArray23, long var1) {
      return byteArray23 == null || byteArray23.length == 0;
   }

   public static boolean method_51ebbc1b29b8(double[] doubleArray28, long var1) {
      return doubleArray28 == null || doubleArray28.length == 0;
   }

   public static boolean method_d7cbd65813c8(long var0, float[] floatArray23) {
      return floatArray23 == null || floatArray23.length == 0;
   }

   public static boolean method_7ce9b3728a5a(long var0, boolean[] booleanArray23) {
      return booleanArray23 == null || booleanArray23.length == 0;
   }

   public static boolean method_c48c64640bed(Object[] objectArray19, long var1) {
      return objectArray19 != null && objectArray19.length != 0;
   }

   public static boolean isNotEmpty(long var0, long[] longArray24) {
      return longArray24 != null && longArray24.length != 0;
   }

   public static boolean method_5711ecb63fab(int[] intArray20, long var1) {
      return intArray20 != null && intArray20.length != 0;
   }

   public static boolean method_ae9e1c718b83(long var0, short[] shortArray24) {
      return shortArray24 != null && shortArray24.length != 0;
   }

   public static boolean method_ccbb08cd3b3d(long var0, char[] charArray20) {
      return charArray20 != null && charArray20.length != 0;
   }

   public static boolean method_d102965fe2c4(long var0, byte[] byteArray24) {
      return byteArray24 != null && byteArray24.length != 0;
   }

   public static boolean method_08e5c2446d3c(long var0, double[] doubleArray29) {
      return doubleArray29 != null && doubleArray29.length != 0;
   }

   public static boolean method_5aca63fd4d7c(long var0, float[] floatArray24) {
      return floatArray24 != null && floatArray24.length != 0;
   }

   public static boolean method_e56a60eec665(boolean[] booleanArray24, long var1) {
      return booleanArray24 != null && booleanArray24.length != 0;
   }

   public static Object[] method_7ec396a30dc8(Object[] objectArray20, long var1, Object[] objectArray21) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue43 = var9 ^ 127747930600708L;
      if (objectArray20 == null) {
         return method_da24cbd9e6c8(xorValue43, objectArray21);
      }

      Object[] objectArray22 = (Object[])Array.newInstance(objectArray20.getClass().getComponentType(), objectArray20.length + objectArray21.length);
      System.arraycopy(objectArray20, 0, objectArray22, 0, objectArray20.length);

      try {
         System.arraycopy(objectArray21, 0, objectArray22, objectArray20.length, objectArray21.length);
         return objectArray22;
      } catch (ArrayStoreException arrayStoreException) {
         Class componentType = objectArray20.getClass().getComponentType();
         Class componentType2 = objectArray21.getClass().getComponentType();
         if (!componentType.isAssignableFrom(componentType2)) {
            throw new IllegalArgumentException("Cannot store " + componentType2.getName() + " in an array of " + componentType.getName());
         }

         throw arrayStoreException;
      }
   }

   public static boolean[] remove(boolean[] booleanArray25, boolean[] booleanArray26, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue44 = var8 ^ 60086824943464L;
      if (booleanArray25 == null) {
         return method_2c2cee1ac76c(xorValue44, booleanArray26);
      }
      if (booleanArray26 == null) {
         return method_2c2cee1ac76c(xorValue44, booleanArray25);
      }

      boolean[] booleanArray27 = new boolean[booleanArray25.length + booleanArray26.length];
      System.arraycopy(booleanArray25, 0, booleanArray27, 0, booleanArray25.length);
      System.arraycopy(booleanArray26, 0, booleanArray27, booleanArray25.length, booleanArray26.length);
      return booleanArray27;
   }

   public static char[] method_640b1d1e2a16(long var0, char[] charArray21, char[] charArray22) {
      long var8 = var0;

      var8 = a ^ var8;
      long xorValue45 = var8 ^ 4932889934977L;
      if (charArray21 == null) {
         return method_d52b9e81c248(xorValue45, charArray22);
      }

      char[] charArray23 = new char[charArray21.length + charArray22.length];
      System.arraycopy(charArray21, 0, charArray23, 0, charArray21.length);
      System.arraycopy(charArray22, 0, charArray23, charArray21.length, charArray22.length);
      return charArray23;
   }

   public static byte[] addAll(byte[] byteArray25, int var1, byte[] byteArray26, int var3, int var4) {
      long xorValue46 = (((long)var1 << 32 | (long)var3 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ a) ^ 49894293209554L;
      if (byteArray25 == null) {
         return method_d09cfe0fd0c0(xorValue46, byteArray26);
      }
      if (byteArray26 == null) {
         return method_d09cfe0fd0c0(xorValue46, byteArray25);
      }

      byte[] byteArray27 = new byte[byteArray25.length + byteArray26.length];
      System.arraycopy(byteArray25, 0, byteArray27, 0, byteArray25.length);
      System.arraycopy(byteArray26, 0, byteArray27, byteArray25.length, byteArray26.length);
      return byteArray27;
   }

   public static short[] method_068b25c89a32(short[] shortArray25, short[] shortArray26, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue47 = var8 ^ 27284972023984L;
      if (shortArray25 == null) {
         return method_2acedf37feb7(shortArray26, xorValue47);
      }
      if (shortArray26 == null) {
         return method_2acedf37feb7(shortArray25, xorValue47);
      }

      short[] shortArray27 = new short[shortArray25.length + shortArray26.length];
      System.arraycopy(shortArray25, 0, shortArray27, 0, shortArray25.length);
      System.arraycopy(shortArray26, 0, shortArray27, shortArray25.length, shortArray26.length);
      return shortArray27;
   }

   public static int[] method_5c762fd3c0eb(long var0, int[] intArray21, int[] intArray22) {
      long var9 = var0;

      var9 = a ^ var9;
      long xorValue48 = var9 ^ 49373609063868L;
      if (intArray21 == null) {
         return method_82e85a051324(xorValue48, intArray22);
      }

      int[] intArray23 = new int[intArray21.length + intArray22.length];
      System.arraycopy(intArray21, 0, intArray23, 0, intArray21.length);
      System.arraycopy(intArray22, 0, intArray23, intArray21.length, intArray22.length);
      return intArray23;
   }

   public static long[] method_69d2c01b6a9d(long var0, long[] longArray25, long[] longArray26) {
      long var9 = var0;

      var9 = a ^ var9;
      long xorValue49 = var9 ^ 128142413424349L;
      int var11 = (int)((var9 ^ 128142413424349L) >>> 48);
      int var12 = (int)(xorValue49 << 16 >>> 48);
      int var13 = (int)(xorValue49 << 32 >>> 32);
      if (longArray25 == null) {
         char var10000 = (char)var11;
         char var18 = (char)var12;

         java.lang.Integer var10005Arg1__________________ = new Integer(var18);
         java.lang.Integer var10005Arg0__________________ = new Integer(var10000);

         return clone(var10005Arg0__________________, var10005Arg1__________________, longArray26, var13);
      }

      long[] longArray27 = new long[longArray25.length + longArray26.length];
      System.arraycopy(longArray25, 0, longArray27, 0, longArray25.length);
      System.arraycopy(longArray26, 0, longArray27, longArray25.length, longArray26.length);
      return longArray27;
   }

   public static float[] method_94a266daa087(long var0, float[] floatArray25, float[] floatArray26) {
      long var8 = var0;

      var8 = a ^ var8;
      long xorValue50 = var8 ^ 104613583072179L;
      if (floatArray25 == null) {
         return method_756096fbe86b(xorValue50, floatArray26);
      }

      float[] floatArray27 = new float[floatArray25.length + floatArray26.length];
      System.arraycopy(floatArray25, 0, floatArray27, 0, floatArray25.length);
      System.arraycopy(floatArray26, 0, floatArray27, floatArray25.length, floatArray26.length);
      return floatArray27;
   }

   public static double[] method_7cd3d695b50a(double[] doubleArray30, double[] doubleArray31, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue51 = var7 ^ 96455391694550L;
      if (doubleArray30 == null) {
         return method_c978bd7a39ec(xorValue51, doubleArray31);
      }
      if (doubleArray31 == null) {
         return method_c978bd7a39ec(xorValue51, doubleArray30);
      }

      double[] doubleArray32 = new double[doubleArray30.length + doubleArray31.length];
      System.arraycopy(doubleArray30, 0, doubleArray32, 0, doubleArray30.length);
      System.arraycopy(doubleArray31, 0, doubleArray32, doubleArray30.length, doubleArray31.length);
      return doubleArray32;
   }

   public static Object[] method_98e508fe7a0c(Object[] objectArray23, Object var1, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue52 = var7 ^ 36538027600691L;
      int var11 = (int)((var7 ^ 36538027600691L) >>> 56);
      long var12 = xorValue52 << 8 >>> 8;
      Class javaType;
      if (objectArray23 != null) {
         javaType = objectArray23.getClass();
      } else if (var1 != null) {
         javaType = var1.getClass();
      } else {
         Class javaType2;
         if (Vulcan_t == null) {
            javaType2 = Vulcan_t = method_5de60f32ab68("java.lang.Object");
         } else {
            javaType2 = Vulcan_t;
         }

         javaType = javaType2;
      }

      byte var20 = (byte)var11;

      final java.lang.Class javaType3 = javaType;

      java.lang.Integer var10005Arg0___________________ = new Integer(var20);

      Object[] objectArray24 = (Object[])copyArrayGrow1(var10005Arg0___________________, ((java.lang.Object) objectArray23), javaType3, var12);
      objectArray24[objectArray24.length - 1] = var1;
      return objectArray24;
   }

   public static boolean[] method_84783b3e4a2e(boolean[] booleanArray28, long var1, boolean var3) {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue53 = var7 ^ 90681570638706L;
      int var11 = (int)((var7 ^ 90681570638706L) >>> 56);
      long var12 = xorValue53 << 8 >>> 8;
      byte var10000 = (byte)var11;

      final java.lang.Class javaType4 = boolean.class;

      java.lang.Integer var10005Arg0____________________ = new Integer(var10000);

      boolean[] booleanArray29 = (boolean[])copyArrayGrow1(var10005Arg0____________________, ((java.lang.Object) booleanArray28), javaType4, var12);
      booleanArray29[booleanArray29.length - 1] = var3;
      return booleanArray29;
   }

   public static byte[] nullToEmpty(long var0, byte[] byteArray28, int var3) {
      long var9 = var0;

      var9 = a ^ var9;
      long xorValue54 = var9 ^ 117346452451798L;
      int var11 = (int)((var9 ^ 117346452451798L) >>> 56);
      long var12 = xorValue54 << 8 >>> 8;
      byte var10000 = (byte)var11;

      final java.lang.Class javaType5 = byte.class;

      java.lang.Integer var10005Arg0_____________________ = new Integer(var10000);

      byte[] byteArray29 = (byte[])copyArrayGrow1(var10005Arg0_____________________, ((java.lang.Object) byteArray28), javaType5, var12);
      byteArray29[byteArray29.length - 1] = (byte)var3;
      return byteArray29;
   }

   public static char[] method_643b9daf5dee(char[] charArray24, int var1, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue55 = var7 ^ 68532814774834L;
      int var11 = (int)((var7 ^ 68532814774834L) >>> 56);
      long var12 = xorValue55 << 8 >>> 8;
      byte var10000 = (byte)var11;

      final java.lang.Class javaType6 = char.class;

      java.lang.Integer var10005Arg0______________________ = new Integer(var10000);

      char[] charArray25 = (char[])copyArrayGrow1(var10005Arg0______________________, ((java.lang.Object) charArray24), javaType6, var12);
      charArray25[charArray25.length - 1] = (char)var1;
      return charArray25;
   }

   public static double[] method_ccdba40fa05f(double[] doubleArray33, long var1, double var3) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue56 = var9 ^ 99061277985148L;
      int var13 = (int)((var9 ^ 99061277985148L) >>> 56);
      long var14 = xorValue56 << 8 >>> 8;
      byte var10000 = (byte)var13;

      final java.lang.Class javaType7 = double.class;

      java.lang.Integer var10005Arg0_______________________ = new Integer(var10000);

      double[] doubleArray34 = (double[])copyArrayGrow1(var10005Arg0_______________________, ((java.lang.Object) doubleArray33), javaType7, var14);
      doubleArray34[doubleArray34.length - 1] = var3;
      return doubleArray34;
   }

   public static float[] method_07cd942580c8(float[] floatArray28, float var1, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue57 = var8 ^ 94755496141544L;
      int var11 = (int)((var8 ^ 94755496141544L) >>> 56);
      long var12 = xorValue57 << 8 >>> 8;
      byte var10000 = (byte)var11;

      final java.lang.Class javaType8 = float.class;

      java.lang.Integer var10005Arg0________________________ = new Integer(var10000);

      float[] floatArray29 = (float[])copyArrayGrow1(var10005Arg0________________________, ((java.lang.Object) floatArray28), javaType8, var12);
      floatArray29[floatArray29.length - 1] = var1;
      return floatArray29;
   }

   public static int[] method_259945babcc7(long var0, int[] intArray24, int var3) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue58 = var7 ^ 133926604818902L;
      int var11 = (int)((var7 ^ 133926604818902L) >>> 56);
      long var12 = xorValue58 << 8 >>> 8;
      byte var10000 = (byte)var11;

      final java.lang.Class javaType9 = int.class;

      java.lang.Integer var10005Arg0_________________________ = new Integer(var10000);

      int[] intArray25 = (int[])copyArrayGrow1(var10005Arg0_________________________, ((java.lang.Object) intArray24), javaType9, var12);
      intArray25[intArray25.length - 1] = var3;
      return intArray25;
   }

   public static long[] method_23cbbb7538c5(long var0, long[] longArray28, long var3) {
      long var10 = var0;

      var10 = a ^ var10;
      long xorValue59 = var10 ^ 132492417816927L;
      int var13 = (int)((var10 ^ 132492417816927L) >>> 56);
      long var14 = xorValue59 << 8 >>> 8;
      byte var10000 = (byte)var13;

      final java.lang.Class javaType10 = long.class;

      java.lang.Integer var10005Arg0__________________________ = new Integer(var10000);

      long[] longArray29 = (long[])copyArrayGrow1(var10005Arg0__________________________, ((java.lang.Object) longArray28), javaType10, var14);
      longArray29[longArray29.length - 1] = var3;
      return longArray29;
   }

   public static short[] clone(long var0, short[] shortArray28, int var3) {
      long var8 = var0;

      var8 = a ^ var8;
      long xorValue60 = var8 ^ 21874554285352L;
      int var11 = (int)((var8 ^ 21874554285352L) >>> 56);
      long var12 = xorValue60 << 8 >>> 8;
      byte var10000 = (byte)var11;

      final java.lang.Class javaType11 = short.class;

      java.lang.Integer var10005Arg0___________________________ = new Integer(var10000);

      short[] shortArray29 = (short[])copyArrayGrow1(var10005Arg0___________________________, ((java.lang.Object) shortArray28), javaType11, var12);
      shortArray29[shortArray29.length - 1] = (short)var3;
      return shortArray29;
   }

   private static Object copyArrayGrow1(int var0, Object var1, Class javaType12, long var3) { if (var1 != null) {
         int length11 = Array.getLength(var1);
         Object var17 = Array.newInstance(var1.getClass().getComponentType(), length11 + 1);
         System.arraycopy(var1, 0, var17, 0, length11);
         return var17;
      }

      return Array.newInstance(javaType12, 1);
   }

   public static Object[] method_244cf322d27e(Object[] objectArray25, long var1, int var3, Object var4) {
      long var11 = var1;

      var11 = a ^ var11;
      long xorValue61 = var11 ^ 57627949777089L;

      Object var16;
      if (objectArray25 != null) {
         var16 = objectArray25.getClass().getComponentType();
      } else {
         var16 = var4.getClass();
      }

      final java.lang.Object var10006Arg3___ = var16;

      java.lang.Integer var10006Arg1___ = new Integer(var3);

      return (Object[])add(((java.lang.Object) objectArray25), var10006Arg1___, var4, (Class)var10006Arg3___, xorValue61);
   }

   public static boolean[] method_981f813e9439(boolean[] booleanArray30, int var1, boolean var2, int var3, int var4) {
      long xorValue62 = ((long)var3 << 32 | (long)var4 << 32 >>> 32) ^ a;
      long xorValue63 = xorValue62 ^ 85139884409355L;
      long xorValue64 = xorValue62 ^ 136239966549503L;

      java.lang.Long var10005Arg0____________________________ = new Long(xorValue63);

      final java.lang.Boolean var10006Arg2____ = BooleanUtils.method_dcb7879f918d(var10005Arg0____________________________, var2);
      final java.lang.Class javaType13 = boolean.class;

      java.lang.Integer var10006Arg1____ = new Integer(var1);

      return (boolean[])add(((java.lang.Object) booleanArray30), var10006Arg1____, ((java.lang.Object) var10006Arg2____), javaType13, xorValue64);
   }

   public static char[] method_e2559d2c7ccc(long var0, char[] charArray26, int var3, int var4) {
      long var10 = var0;

      var10 = a ^ var10;
      long xorValue65 = var10 ^ 69771696197439L;

      final java.lang.Character var10006Arg2_____ = new Character((char)var4);
      final java.lang.Class javaType14 = char.class;

      java.lang.Integer var10006Arg1_____ = new Integer(var3);

      return (char[])add(((java.lang.Object) charArray26), var10006Arg1_____, ((java.lang.Object) var10006Arg2_____), javaType14, xorValue65);
   }

   public static byte[] add(byte[] byteArray30, long var1, int var3, int var4) {
      long var10 = var1;

      var10 = a ^ var10;
      long xorValue66 = var10 ^ 97429879841887L;

      final java.lang.Byte var10006Arg2______ = new Byte((byte)var4);
      final java.lang.Class javaType15 = byte.class;

      java.lang.Integer var10006Arg1______ = new Integer(var3);

      return (byte[])add(((java.lang.Object) byteArray30), var10006Arg1______, ((java.lang.Object) var10006Arg2______), javaType15, xorValue66);
   }

   public static short[] method_bd8aa3c941ce(short[] shortArray30, long var1, int var3, int var4) {
      long var11 = var1;

      var11 = a ^ var11;
      long xorValue67 = var11 ^ 17112630296782L;

      final java.lang.Short var10006Arg2_______ = new Short((short)var4);
      final java.lang.Class javaType16 = short.class;

      java.lang.Integer var10006Arg1_______ = new Integer(var3);

      return (short[])add(((java.lang.Object) shortArray30), var10006Arg1_______, ((java.lang.Object) var10006Arg2_______), javaType16, xorValue67);
   }

   public static int[] method_6b426d318e2c(int var0, long var1, int[] intArray26, int var4, int var5) {
      long xorValue68 = (((long)var0 << 48 | var1 << 16 >>> 16) ^ a) ^ 88972389302303L;

      final java.lang.Integer var10006Arg2________ = new Integer(var5);
      final java.lang.Class javaType17 = int.class;

      java.lang.Integer var10006Arg1________ = new Integer(var4);

      return (int[])add(((java.lang.Object) intArray26), var10006Arg1________, ((java.lang.Object) var10006Arg2________), javaType17, xorValue68);
   }

   public static long[] add(long[] longArray30, int var1, long var2, long var4) {
      long var13 = var4;
      var13 = a ^ var13;
      long xorValue69 = var13 ^ 57047611249857L;

      final java.lang.Long var10006Arg2_________ = new Long(var2);
      final java.lang.Class javaType18 = long.class;

      java.lang.Integer var10006Arg1_________ = new Integer(var1);

      return (long[])add(((java.lang.Object) longArray30), var10006Arg1_________, ((java.lang.Object) var10006Arg2_________), javaType18, xorValue69);
   }

   // Legacy entry retained for reflective and external callers.
   public static long[] method_d32fd7313e9f(long[] longArray30, int var1, long var2, long var4) {
      return add(longArray30, var1, var2, var4);
   }

   public static float[] add(long var0, float[] floatArray30, int var3, float var4) {
      long var11 = var0;

      var11 = a ^ var11;
      long xorValue70 = var11 ^ 105915021048584L;

      final java.lang.Float var10006Arg2__________ = new Float(var4);
      final java.lang.Class javaType19 = float.class;

      java.lang.Integer var10006Arg1__________ = new Integer(var3);

      return (float[])add(((java.lang.Object) floatArray30), var10006Arg1__________, ((java.lang.Object) var10006Arg2__________), javaType19, xorValue70);
   }

   // Legacy entry retained for reflective and external callers.
   public static float[] method_5b0c4ec4e3b3(long var0, float[] floatArray30, int var3, float var4) {
      return add(var0, floatArray30, var3, var4);
   }

   public static double[] add(double[] doubleArray35, long var1, int var3, double var4) {
      long var12 = var1;

      var12 = a ^ var12;
      long xorValue71 = var12 ^ 79886151862098L;

      final java.lang.Double var10006Arg2___________ = new Double(var4);
      final java.lang.Class javaType20 = double.class;

      java.lang.Integer var10006Arg1___________ = new Integer(var3);

      return (double[])add(((java.lang.Object) doubleArray35), var10006Arg1___________, ((java.lang.Object) var10006Arg2___________), javaType20, xorValue71);
   }

   // Legacy entry retained for reflective and external callers.
   public static double[] method_88db4f5826cd(double[] doubleArray35, long var1, int var3, double var4) {
      return add(doubleArray35, var1, var3, var4);
   }

   private static Object add(Object var0, int var1, Object var2, Class javaType21, long var4) {
      long var11 = var4;
      var11 = a ^ var11;
      byte var15 = 102;
      if (var0 == null) {
         if (var1 != 0) {
            throw new IndexOutOfBoundsException("Index: " + var1 + ", Length: 0");
         }

         Object var19 = Array.newInstance(javaType21, 1);
         Array.set(var19, 0, var2);
         return var19;
      }

      int length12 = Array.getLength(var0);

      if (var11 > 0L && var1 > length12) {
         throw new IndexOutOfBoundsException("Index: " + var1 + ", Length: " + length12);
      }

      if (var1 >= 0) {
         Object var17 = Array.newInstance(javaType21, length12 + 1);
         System.arraycopy(var0, 0, var17, 0, var1);
         int var10001 = var15;
         if (var11 > 0L) {
            var10001 = var1;
         }

         Array.set(var17, var10001, var2);
         if (var1 < length12) {
            System.arraycopy(var0, var1, var17, var1 + 1, length12 - var1);
         }

         return var17;
      }

      throw new IndexOutOfBoundsException("Index: " + var1 + ", Length: " + length12);
   }

   public static Object[] method_5a500302c51e(Object[] objectArray26, long var1, int var3) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue72 = var9 ^ 21467259958694L;

      java.lang.Integer var10004Arg1________ = new Integer(var3);

      return (Object[])remove(((java.lang.Object) objectArray26), var10004Arg1________, xorValue72);
   }

   public static Object[] method_24706934467b(Object[] objectArray27, long var1, Object var3) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue73 = var8 ^ 54147553817705L;
      long xorValue74 = var8 ^ 66641312216698L;
      long xorValue75 = var8 ^ 74296733063559L;

      int var17 = method_5a08897da6f3(objectArray27, var3, xorValue75);
      if (var17 == -1) {
         return method_da24cbd9e6c8(xorValue73, objectArray27);
      }

      java.lang.Long var10004Arg1_________ = new Long(xorValue74);

      return method_5a500302c51e(objectArray27, var10004Arg1_________, var17);
   }

   public static boolean[] remove(long var0, boolean[] booleanArray31, int var3) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue76 = var7 ^ 153859474780L;

      java.lang.Integer var10004Arg1__________ = new Integer(var3);

      return (boolean[])remove(((java.lang.Object) booleanArray31), var10004Arg1__________, xorValue76);
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean[] method_2b6d05631305(long var0, boolean[] booleanArray31, int var3) {
      return remove(var0, booleanArray31, var3);
   }

   public static boolean[] removeElement(boolean[] booleanArray32, boolean var1, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue77 = var8 ^ 125333546296741L;
      long xorValue78 = var8 ^ 66787048849854L;
      long xorValue79 = var8 ^ 52702788462296L;

      java.lang.Object var10004Slot1 = booleanArray32;
      java.lang.Boolean var10004Slot2 = new Boolean(var1);
      java.lang.Long var10004Slot0 = new Long(xorValue77);

      int var17 = method_b7fe5716c215(var10004Slot0, (boolean[])var10004Slot1, var10004Slot2);
      if (var17 == -1) {
         return method_2c2cee1ac76c(xorValue78, booleanArray32);
      }

      java.lang.Object var10004Slot1________ = booleanArray32;
      java.lang.Integer var10004Slot2________ = new Integer(var17);
      java.lang.Long var10004Slot0________ = new Long(xorValue79);

      return remove((long)(var10004Slot0________), (boolean[])((boolean[])var10004Slot1________), (int)(var10004Slot2________));
   }

   public static byte[] remove(byte[] byteArray31, long var1, int var3) {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue80 = var7 ^ 60115584747785L;

      java.lang.Integer var10004Arg1___________ = new Integer(var3);

      return (byte[])remove(((java.lang.Object) byteArray31), var10004Arg1___________, xorValue80);
   }

   // Legacy entry retained for reflective and external callers.
   public static byte[] method_e63560e6d391(byte[] byteArray31, long var1, int var3) {
      return remove(byteArray31, var1, var3);
   }

   public static byte[] method_27cddc8d6628(long var0, byte[] byteArray32, int var3, int var4) {
      long xorValue81 = (var0 << 32 | (long)var4 << 32 >>> 32) ^ a;
      long xorValue82 = xorValue81 ^ 32351090322617L;
      long xorValue83 = xorValue81 ^ 100462465010348L;
      long xorValue84 = xorValue81 ^ 76397028374570L;

      java.lang.Long var10004Slot2_ = new Long(xorValue83);
      java.lang.Integer var10004Slot1_ = new Integer(var3);
      java.lang.Object var10004Slot0_ = byteArray32;

      int var21 = method_a0318c346b21((byte[])var10004Slot0_, var10004Slot1_, var10004Slot2_);
      if (var21 == -1) {
         return method_d09cfe0fd0c0(xorValue82, byteArray32);
      }

      java.lang.Integer var10004Slot2_________ = new Integer(var21);
      java.lang.Long var10004Slot1_________ = new Long(xorValue84);
      java.lang.Object var10004Slot0_________ = byteArray32;

      return remove((byte[])((byte[])var10004Slot0_________), (long)(var10004Slot1_________), (int)(var10004Slot2_________));
   }

   public static char[] remove(char[] charArray27, int var1, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue85 = var7 ^ 72162475446470L;

      java.lang.Integer var10004Arg1____________ = new Integer(var1);

      return (char[])remove(((java.lang.Object) charArray27), var10004Arg1____________, xorValue85);
   }

   // Legacy entry retained for reflective and external callers.
   public static char[] method_3c0e8b1a8f38(char[] charArray27, int var1, long var2) {
      return remove(charArray27, var1, var2);
   }

   public static char[] method_eec65c5b2288(char[] charArray28, int var1, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue86 = var7 ^ 77299330252562L;
      long xorValue87 = var7 ^ 138422461100134L;
      long xorValue88 = var7 ^ 77226720938352L;

      java.lang.Integer var10004Slot2__ = new Integer(var1);
      java.lang.Long var10004Slot1__ = new Long(xorValue87);
      java.lang.Object var10004Slot0__ = charArray28;

      int var17 = method_1e843d29bf58((char[])var10004Slot0__, var10004Slot1__, var10004Slot2__);
      if (var17 == -1) {
         return method_d52b9e81c248(xorValue86, charArray28);
      }

      java.lang.Long var10004Slot2__________ = new Long(xorValue88);
      java.lang.Integer var10004Slot1__________ = new Integer(var17);
      java.lang.Object var10004Slot0__________ = charArray28;

      return remove((char[])((char[])var10004Slot0__________), (int)(var10004Slot1__________), (long)(var10004Slot2__________));
   }

   public static double[] remove(double[] doubleArray36, long var1, int var3) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue89 = var8 ^ 78776228431927L;

      java.lang.Integer var10004Arg1_____________ = new Integer(var3);

      return (double[])remove(((java.lang.Object) doubleArray36), var10004Arg1_____________, xorValue89);
   }

   // Legacy entry retained for reflective and external callers.
   public static double[] method_041d26032ce6(double[] doubleArray36, long var1, int var3) {
      return remove(doubleArray36, var1, var3);
   }

   public static double[] method_0e615c1bf8c4(double[] doubleArray37, long var1, double var3) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue90 = var8 ^ 93338026027899L;
      long xorValue91 = var8 ^ 60239289681315L;
      long xorValue92 = var8 ^ 111660516420402L;

      java.lang.Long var10004Slot2___ = new Long(xorValue92);
      java.lang.Double var10004Slot1___ = new Double(var3);
      java.lang.Object var10004Slot0___ = doubleArray37;

      int var19 = method_f3fe1a83f4d7((double[])var10004Slot0___, var10004Slot1___, var10004Slot2___);
      if (var19 == -1) {
         return method_c978bd7a39ec(xorValue91, doubleArray37);
      }

      java.lang.Integer var10004Slot2___________ = new Integer(var19);
      java.lang.Long var10004Slot1___________ = new Long(xorValue90);
      java.lang.Object var10004Slot0___________ = doubleArray37;

      return remove((double[])((double[])var10004Slot0___________), (long)(var10004Slot1___________), (int)(var10004Slot2___________));
   }

   public static float[] remove(float[] floatArray31, int var1, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue93 = var7 ^ 116070218327026L;

      java.lang.Integer var10004Arg1______________ = new Integer(var1);

      return (float[])remove(((java.lang.Object) floatArray31), var10004Arg1______________, xorValue93);
   }

   // Legacy entry retained for reflective and external callers.
   public static float[] method_0db90c56ab2d(float[] floatArray31, int var1, long var2) {
      return remove(floatArray31, var1, var2);
   }

   public static float[] method_6329251d73a1(long var0, float[] floatArray32, float var3) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue94 = var7 ^ 87688058780896L;
      long xorValue95 = var7 ^ 16519020168100L;
      long xorValue96 = var7 ^ 22578484965386L;

      java.lang.Float var10004Slot2____ = new Float(var3);
      java.lang.Long var10004Slot1____ = new Long(xorValue95);
      java.lang.Object var10004Slot0____ = floatArray32;

      int var17 = method_649d927be70d((float[])var10004Slot0____, var10004Slot1____, var10004Slot2____);
      if (var17 == -1) {
         return method_756096fbe86b(xorValue96, floatArray32);
      }

      java.lang.Long var10004Slot2____________ = new Long(xorValue94);
      java.lang.Integer var10004Slot1____________ = new Integer(var17);
      java.lang.Object var10004Slot0____________ = floatArray32;

      return remove((float[])((float[])var10004Slot0____________), (int)(var10004Slot1____________), (long)(var10004Slot2____________));
   }

   public static int[] method_5f1f86a4055c(int[] intArray27, long var1, int var3) {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue97 = var7 ^ 35168296692013L;

      java.lang.Integer var10004Arg1_______________ = new Integer(var3);

      return (int[])remove(((java.lang.Object) intArray27), var10004Arg1_______________, xorValue97);
   }

   public static int[] method_b06434f03b56(int[] intArray28, int var1, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue98 = var7 ^ 98522099671948L;
      long xorValue99 = var7 ^ 20058910116552L;
      long xorValue100 = var7 ^ 105886379615847L;

      java.lang.Long var10004Slot2_____ = new Long(xorValue99);
      java.lang.Integer var10004Slot1_____ = new Integer(var1);
      java.lang.Object var10004Slot0_____ = intArray28;

      int var17 = method_adfdb17ab413((int[])var10004Slot0_____, var10004Slot1_____, var10004Slot2_____);
      if (var17 == -1) {
         return method_82e85a051324(xorValue100, intArray28);
      }

      java.lang.Integer var10004Slot2_____________ = new Integer(var17);
      java.lang.Long var10004Slot1_____________ = new Long(xorValue98);
      java.lang.Object var10004Slot0_____________ = intArray28;

      return method_5f1f86a4055c((int[])var10004Slot0_____________, var10004Slot1_____________, var10004Slot2_____________);
   }

   public static long[] method_258d0354746a(long[] longArray31, int var1, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue101 = var7 ^ 107138276277019L;

      java.lang.Integer var10004Arg1________________ = new Integer(var1);

      return (long[])remove(((java.lang.Object) longArray31), var10004Arg1________________, xorValue101);
   }

   public static long[] method_592275186018(long[] longArray32, long var1, long var3) {
      long var11 = var3;
      var11 = a ^ var11;
      long xorValue102 = var11 ^ 1424700434158L;
      long xorValue103 = var11 ^ 57194998030901L;
      long xorValue104 = var11 ^ 13566553599081L;
      int var17 = (int)((var11 ^ 13566553599081L) >>> 48);
      int var18 = (int)(xorValue104 << 16 >>> 48);
      int var19 = (int)(xorValue104 << 32 >>> 32);

      java.lang.Object var10004Slot1______ = longArray32;
      java.lang.Long var10004Slot2______ = new Long(var1);
      java.lang.Long var10004Slot0______ = new Long(xorValue102);

      int var20 = method_f8f26323533e(var10004Slot0______, (long[])var10004Slot1______, var10004Slot2______);
      if (var20 == -1) {
         char var10000 = (char)var17;
         char var25 = (char)var18;

         java.lang.Integer var10005Arg1_____________________________ = new Integer(var25);
         java.lang.Integer var10005Arg0_____________________________ = new Integer(var10000);

         return clone(var10005Arg0_____________________________, var10005Arg1_____________________________, longArray32, var19);
      }

      java.lang.Long var10004Slot2______________ = new Long(xorValue103);
      java.lang.Integer var10004Slot1______________ = new Integer(var20);
      java.lang.Object var10004Slot0______________ = longArray32;

      return method_258d0354746a((long[])var10004Slot0______________, var10004Slot1______________, var10004Slot2______________);
   }

   public static short[] remove(long var0, short[] shortArray31, int var3) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue105 = var7 ^ 26111884076586L;

      java.lang.Integer var10004Arg1_________________ = new Integer(var3);

      return (short[])remove(((java.lang.Object) shortArray31), var10004Arg1_________________, xorValue105);
   }

   // Legacy entry retained for reflective and external callers.
   public static short[] method_ff5a744c9187(long var0, short[] shortArray31, int var3) {
      return remove(var0, shortArray31, var3);
   }

   public static short[] method_b36a2ec2d7d7(long var0, short[] shortArray32, int var3) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue106 = var7 ^ 15541103566846L;
      long xorValue107 = var7 ^ 35564954545250L;
      long xorValue108 = var7 ^ 68683926138678L;

      java.lang.Long var10004Slot2_______ = new Long(xorValue106);
      java.lang.Integer var10004Slot1_______ = new Integer(var3);
      java.lang.Object var10004Slot0_______ = shortArray32;

      int var17 = method_bdea92d2c2d9((short[])var10004Slot0_______, var10004Slot1_______, var10004Slot2_______);
      if (var17 == -1) {
         return method_2acedf37feb7(shortArray32, xorValue108);
      }

      java.lang.Object var10004Slot1_______________ = shortArray32;
      java.lang.Integer var10004Slot2_______________ = new Integer(var17);
      java.lang.Long var10004Slot0_______________ = new Long(xorValue107);

      return remove((long)(var10004Slot0_______________), (short[])((short[])var10004Slot1_______________), (int)(var10004Slot2_______________));
   }

   private static Object remove(Object var0, int var1, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue109 = var7 ^ 25470304236162L;

      int length13 = getLength(xorValue109, var0);
      if (var1 >= 0 && var1 < length13) {
         Object var15 = Array.newInstance(var0.getClass().getComponentType(), length13 - 1);
         System.arraycopy(var0, 0, var15, 0, var1);
         if (var1 < length13 - 1) {
            System.arraycopy(var0, var1 + 1, var15, var1, length13 - var1 - 1);
         }

         return var15;
      }

      throw new IndexOutOfBoundsException("Index: " + var1 + ", Length: " + length13);
   }

   static Class method_5de60f32ab68(String className) {
      try {
         return Class.forName(RuntimeSymbolResolver.a(className));
      } catch (ClassNotFoundException classNotFoundException) {
         throw new NoClassDefFoundError(classNotFoundException.getMessage());
      }
   }

   public static void setArrayUtilsControlState(int var0) {
      Vulcan_J = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_c665ee74174c(int var0) {
      setArrayUtilsControlState(var0);
   }

   public static int getArrayUtilsControlState() {
      return Vulcan_J;
   }

   // Legacy entry retained for reflective and external callers.
   public static int method_f0ffdafc4902() {
      return getArrayUtilsControlState();
   }

   public static int method_f064a1e9ea8a() {
      return 0;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
