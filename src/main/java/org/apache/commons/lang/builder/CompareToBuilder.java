package org.apache.commons.lang.builder;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.Comparator;
import org.apache.commons.lang.ArrayUtils;
import org.apache.commons.lang.math.NumberUtils;

public class CompareToBuilder {
   private int comparison = 0;
   private static final long a = 18578066911308L;
   private static final String b = "Unexpected IllegalAccessException";

   public static int method_b3263f9c3564(Object var0, Object var1, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue = var8 ^ 97196322161285L;

      final java.lang.Object var10007Arg3 = null;
      final java.lang.Object var10007Arg4 = null;

      java.lang.Boolean var10007Arg2 = new Boolean(false);

      return reflectionCompare((java.lang.Object)(var0), (java.lang.Object)(var1), (boolean)(var10007Arg2), (java.lang.Class)((Class)var10007Arg3), (java.lang.String[])((String[])var10007Arg4), (long)(xorValue));
   }

   public static int method_d9c87e547811(Object var0, Object var1, long var2, boolean var4) {
      long var9 = var2;

      var9 = a ^ var9;
      long xorValue2 = var9 ^ 24642607392640L;

      final java.lang.Object var10007Arg3_ = null;
      final java.lang.Object var10007Arg4_ = null;

      java.lang.Boolean var10007Arg2_ = new Boolean(var4);

      return reflectionCompare((java.lang.Object)(var0), (java.lang.Object)(var1), (boolean)(var10007Arg2_), (java.lang.Class)((Class)var10007Arg3_), (java.lang.String[])((String[])var10007Arg4_), (long)(xorValue2));
   }

   public static int reflectionCompare(Object var0, Object var1, Collection collection, long var3) {
      long var10 = var3;
      var10 = a ^ var10;
      long xorValue3 = var10 ^ 19722052757050L;
      long xorValue4 = var10 ^ 6620079105340L;

      return reflectionCompare((long)(xorValue3), (java.lang.Object)(var0), (java.lang.Object)(var1), (java.lang.String[])(ReflectionToStringBuilder.method_6bc2db1d25af(xorValue4, collection)));
   }

   public static int reflectionCompare(long var0, Object var2, Object var3, String[] stringArray) {
      long var10 = var0;

      var10 = a ^ var10;
      long xorValue5 = var10 ^ 59799157644269L;

      final java.lang.Object var10007Arg3__ = null;

      java.lang.Boolean var10007Arg2__ = new Boolean(false);

      return reflectionCompare((java.lang.Object)(var2), (java.lang.Object)(var3), (boolean)(var10007Arg2__), (java.lang.Class)((Class)var10007Arg3__), (java.lang.String[])(stringArray), (long)(xorValue5));
   }

   // Legacy entry retained for reflective and external callers.
   public static int method_63922237cd48(long var0, Object var2, Object var3, String[] stringArray) {
      return reflectionCompare(var0, var2, var3, stringArray);
   }

   public static int method_9fdad170694b(Object var0, Object var1, boolean var2, long var3, Class javaType) {
      long var11 = var3;

      var11 = a ^ var11;
      long xorValue6 = var11 ^ 137625679380266L;

      final java.lang.Object var10007Arg4___ = null;

      java.lang.Boolean var10007Arg2___ = new Boolean(var2);

      return reflectionCompare((java.lang.Object)(var0), (java.lang.Object)(var1), (boolean)(var10007Arg2___), (java.lang.Class)(javaType), (java.lang.String[])((String[])var10007Arg4___), (long)(xorValue6));
   }

   public static int reflectionCompare(Object var0, Object var1, boolean var2, Class javaType2, String[] stringArray2, long var5) {
      long var14 = var5;
      var14 = a ^ var14;
      long xorValue7 = var14 ^ 110755968080672L;
      if (var0 == var1) {
         return 0;
      }

      if (var0 != null && var1 != null) {
         Class javaType3 = var0.getClass();
         if (!javaType3.isInstance(var1)) {
            throw new ClassCastException();
         }

         CompareToBuilder compareToBuilder = new CompareToBuilder();
         java.lang.Long var10008Slot0 = null;

         java.lang.Class javaType4 = javaType3;

         java.lang.Boolean var10008Slot5 = new Boolean(var2);

         var10008Slot0 = new Long(xorValue7);

         reflectionAppend(var10008Slot0, var0, var1, javaType4, compareToBuilder, var10008Slot5, stringArray2);

         while (javaType3.getSuperclass() != null && javaType3 != javaType2) {
            javaType3 = javaType3.getSuperclass();

            Class javaType5 = javaType3;

            java.lang.Long var10008Slot0_ = null;

            java.lang.Boolean var10008Slot5_ = new Boolean(var2);

            var10008Slot0_ = new Long(xorValue7);

            reflectionAppend(var10008Slot0_, var0, var1, javaType5, compareToBuilder, var10008Slot5_, stringArray2);
         }

         return compareToBuilder.toComparison();
      }

      throw new NullPointerException();
   }

   // Legacy entry retained for reflective and external callers.
   public static int method_649efd84bbc4(Object var0, Object var1, boolean var2, Class javaType2, String[] stringArray2, long var5) {
      return reflectionCompare(var0, var1, var2, javaType2, stringArray2, var5);
   }

   private static void reflectionAppend(long var0, Object var2, Object var3, Class javaType6, CompareToBuilder compareToBuilder, boolean var6, String[] stringArray3) {
      boolean var31;
      long var15 = var0;

      byte var11 = (byte)(var6 ? 1 : 0);

      var15 = a ^ var15;
      long xorValue8 = var15 ^ 127939356040329L;
      long xorValue9 = var15 ^ 130101178334694L;
      Field[] declaredFields = javaType6.getDeclaredFields();
      AccessibleObject.setAccessible(declaredFields, true);
      int var25 = 0;

      while (var25 < declaredFields.length && compareToBuilder.comparison == 0 || var15 < 0L) {
         Field field = declaredFields[var25];
         if (var15 > 0L) {
            final java.lang.String name = field.getName();

            if (!ArrayUtils.contains((Object[])((java.lang.Object) stringArray3), ((java.lang.Object) name), xorValue8)) {
               int var10000 = field.getName().indexOf(36);

               if (var10000 == -1) {
                  var10000 = var11;

                  if (var10000 == 0) {
                     var31 = Modifier.isTransient(field.getModifiers());
                     if (!(var31)) {
                        var31 = Modifier.isStatic(field.getModifiers());
                        if (!var31) {
                           try {
                              compareToBuilder.method_071790a55878(field.get(var2), xorValue9, field.get(var3));
                           } catch (IllegalAccessException illegalAccessException) {
                              throw new InternalError("Unexpected IllegalAccessException");
                           }
                        }
                     }
                  } else {
                     var31 = Modifier.isStatic(field.getModifiers());
                     if (!var31) {
                        try {
                           compareToBuilder.method_071790a55878(field.get(var2), xorValue9, field.get(var3));
                        } catch (IllegalAccessException illegalAccessException) {
                           throw new InternalError("Unexpected IllegalAccessException");
                        }
                     }
                  }
               }
            }

            var25++;
         }
      }
   }

   public CompareToBuilder appendSuper(int comparison2, long var2) {
      if (this.comparison != 0) {
         return this;
      }

      this.comparison = comparison2;
      return this;
   }

   public CompareToBuilder method_071790a55878(Object var1, long var2, Object var4) {
      long var11 = var2;

      var11 = a ^ var11;
      long xorValue10 = var11 ^ 61454753236844L;

      return this.append((java.lang.Object)(var1), (java.lang.Object)(var4), (long)(xorValue10), (java.util.Comparator)((Comparator)null));
   }

   public CompareToBuilder method_c2f4814f9f98(Object var1, Object var2, long var3, Comparator comparator) {
      long var13 = var3;

      var13 = a ^ var13;
      long xorValue11 = var13 ^ 67168458966348L;
      long xorValue12 = var13 ^ 91499396923400L;
      long xorValue13 = var13 ^ 67076262939855L;
      long xorValue14 = var13 ^ 5937203527795L;
      long xorValue15 = var13 ^ 59525851448720L;
      long xorValue16 = var13 ^ 30028295327447L;
      long xorValue17 = var13 ^ 120204104461256L;
      long xorValue18 = var13 ^ 87469270572659L;
      long xorValue19 = var13 ^ 102238124905141L;

      if (this.comparison != 0) {
         return this;
      }

      CompareToBuilder compareToBuilder = (CompareToBuilder)var1;
      if (var13 > 0L) {
         if (var1 == var2) {
            return this;
         }

         compareToBuilder = (CompareToBuilder)var1;
      }

      if (var13 >= 0L) {
         if (compareToBuilder == null) {
            this.comparison = -1;
            return this;
         }

         compareToBuilder = (CompareToBuilder)var2;
      }

      if (compareToBuilder == null) {
         this.comparison = 1;
         return this;
      }

      compareToBuilder = (CompareToBuilder)var1;

      boolean var44 = compareToBuilder.getClass().isArray();
      if (var13 > 0L) {
         if (!var44) {
            this.comparison = comparator.compare(var1, var2);

            return this;
         }

         var44 = var1 instanceof long[];
      }

      if (var13 > 0L) {
         if (var44) {
            this.append((long)(xorValue11), (long[])((((long[])var1))), (long[])((((long[])var2))));

            return this;
         }

         var44 = var1 instanceof int[];
      }

      if (var13 >= 0L) {
         if (var44) {
            this.append((int[])((((int[])var1))), (int[])((((int[])var2))), (long)(xorValue17));

            return this;
         }

         var44 = var1 instanceof short[];
      }

      if (var13 > 0L) {
         if (var44) {
            this.append((short[])((((short[])var1))), (long)(xorValue18), (short[])((((short[])var2))));

            return this;
         }

         var44 = var1 instanceof char[];
      }

      if (var13 > 0L) {
         if (var44) {
            this.append(xorValue19, (((char[])var1)), (((char[])var2)));

            return this;
         }

         var44 = var1 instanceof byte[];
      }

      if (var13 >= 0L) {
         if (var44) {
            this.append((byte[])((((byte[])var1))), (byte[])((((byte[])var2))), (long)(xorValue12));

            return this;
         }

         var44 = var1 instanceof double[];
      }

      if (var13 > 0L) {
         if (var44) {
            this.append((double[])((((double[])var1))), (double[])((((double[])var2))), (long)(xorValue15));

            return this;
         }

         var44 = var1 instanceof float[];
      }

      if (var44) {
         compareToBuilder = this.append((long)(xorValue13), (float[])((((float[])var1))), (float[])((((float[])var2))));
         if (var13 < 0L) {
            return compareToBuilder;
         }

         return this;
      }

      var44 = var1 instanceof boolean[];

      if (var44) {
         compareToBuilder = this.append((boolean[])((((boolean[])var1))), (long)(xorValue14), (boolean[])((((boolean[])var2))));
         if (var13 < 0L) {
            return compareToBuilder;
         }
      } else {
         compareToBuilder = this.append((java.lang.Object[])((((Object[])var1))), (java.lang.Object[])((((Object[])var2))), (java.util.Comparator)(comparator), (long)(xorValue16));
         if (var13 <= 0L) {
            return compareToBuilder;
         }
      }

      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public CompareToBuilder append(Object var1, Object var2, long var3, Comparator comparator) {
      return method_c2f4814f9f98(var1, var2, var3, comparator);
   }

   public CompareToBuilder method_12a871aaa811(long var1, long var3, long var5) {
      long var15 = var5;
      var15 = a ^ var15;

      if (this.comparison != 0) {
         return this;
      }

      int comparison3;

      long var20;
      int var10001 = (var20 = var1 - var3) == 0L ? 0 : (var20 < 0L ? -1 : 1);
      if (var15 >= 0L) {
         if (var10001 < 0) {
            comparison3 = -1;
         } else {
            long var21;
            var10001 = (var21 = var1 - var3) == 0L ? 0 : (var21 < 0L ? -1 : 1);
            comparison3 = var10001 > 0 ? 1 : 0;
         }
      } else {
         comparison3 = var10001 > 0 ? 1 : 0;
      }

      this.comparison = comparison3;
      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public CompareToBuilder append(long var1, long var3, long var5) {
      return method_12a871aaa811(var1, var3, var5);
   }

   public CompareToBuilder method_02cc73b38677(int var1, long var2, int var4) {
      if (this.comparison != 0) {
         return this;
      }

      this.comparison = var1 < var4 ? -1 : (var1 > var4 ? 1 : 0);
      return this;
   }

   public CompareToBuilder method_ff1b35fbe47c(long var1, int var3, int var4) {
      if (this.comparison != 0) {
         return this;
      }

      this.comparison = var3 < var4 ? -1 : (var3 > var4 ? 1 : 0);
      return this;
   }

   public CompareToBuilder method_6b1bb2ed18ca(int var1, long var2, int var4) {
      if (this.comparison != 0) {
         return this;
      }

      this.comparison = var1 < var4 ? -1 : (var1 > var4 ? 1 : 0);
      return this;
   }

   public CompareToBuilder method_ec01dfb231e3(int var1, long var2, int var4) {
      if (this.comparison != 0) {
         return this;
      }

      this.comparison = var1 < var4 ? -1 : (var1 > var4 ? 1 : 0);
      return this;
   }

   public CompareToBuilder method_422035b9b387(double var1, long var3, double var5) {
      long var13 = var3;

      var13 = a ^ var13;
      long xorValue20 = var13 ^ 42788773731761L;
      if (this.comparison != 0) {
         return this;
      }

      java.lang.Double var10005Arg1 = new Double(var1);
      java.lang.Long var10005Arg0 = new Long(xorValue20);

      this.comparison = NumberUtils.method_d195f848b52f(var10005Arg0, var10005Arg1, var5);
      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public CompareToBuilder append(double var1, long var3, double var5) {
      return method_422035b9b387(var1, var3, var5);
   }

   public CompareToBuilder method_237ae3c81e75(float var1, long var2, float var4) {
      long var10 = var2;

      var10 = a ^ var10;
      long xorValue21 = var10 ^ 115293191253525L;
      if (this.comparison != 0) {
         return this;
      }

      java.lang.Float var10005Arg1_ = new Float(var4);
      java.lang.Float var10005Arg0_ = new Float(var1);

      this.comparison = NumberUtils.compare(var10005Arg0_, var10005Arg1_, xorValue21);
      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public CompareToBuilder append(float var1, long var2, float var4) {
      return method_237ae3c81e75(var1, var2, var4);
   }

   public CompareToBuilder method_6ef352a8ffeb(boolean var1, boolean var2, long var3) {
      long var10 = var3;
      var10 = a ^ var10;
      if (this.comparison != 0 || var10 > 0L && var1 == var2) {
         return this;
      }

      if (!var1) {
         if (var10 < 0L) {
            return this;
         }

         this.comparison = -1;
      } else {
         this.comparison = 1;
      }

      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public CompareToBuilder append(boolean var1, boolean var2, long var3) {
      return method_6ef352a8ffeb(var1, var2, var3);
   }

   public CompareToBuilder method_ca6fd43d06e0(Object[] objectArray, long var2, Object[] objectArray2) {
      long var11 = var2;

      var11 = a ^ var11;
      long xorValue22 = var11 ^ 70859306729671L;

      return this.append((java.lang.Object[])(objectArray), (java.lang.Object[])(objectArray2), (java.util.Comparator)((Comparator)null), (long)(xorValue22));
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public CompareToBuilder append(Object[] objectArray, long var2, Object[] objectArray2) {
      return method_ca6fd43d06e0(objectArray, var2, objectArray2);
   }

   public CompareToBuilder method_249c03017b6b(Object[] objectArray3, Object[] objectArray4, Comparator comparator2, long var4) {
      long var10 = var4;
      var10 = a ^ var10;
      long xorValue23 = var10 ^ 30028295327447L;
      if (this.comparison != 0 || objectArray3 == objectArray4) {
         return this;
      }

      if (objectArray3 == null) {
         this.comparison = -1;
         return this;
      }

      if (objectArray4 == null) {
         this.comparison = 1;
         return this;
      }

      if (objectArray3.length != objectArray4.length) {
         this.comparison = objectArray3.length < objectArray4.length ? -1 : 1;
         return this;
      }

      for (int var18 = 0; var18 < objectArray3.length && this.comparison == 0; var18++) {
         this.append((java.lang.Object)(objectArray3[var18]), (java.lang.Object)(objectArray4[var18]), (long)(xorValue23), (java.util.Comparator)(comparator2));
      }

      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public CompareToBuilder append(Object[] objectArray3, Object[] objectArray4, Comparator comparator2, long var4) {
      return method_249c03017b6b(objectArray3, objectArray4, comparator2, var4);
   }

   public CompareToBuilder method_4c6af681e21c(long var1, long[] longArray, long[] longArray2) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue24 = var9 ^ 80953626136482L;

      if (this.comparison != 0) {
         return this;
      }

      long[] longArray3 = longArray;
      if (var9 >= 0L) {
         if (longArray == longArray2) {
            return this;
         }

         longArray3 = longArray;
      }

      if (var9 >= 0L) {
         if (longArray3 == null) {
            this.comparison = -1;
            return this;
         }

         longArray3 = longArray2;
      }

      if (longArray3 == null) {
         this.comparison = 1;
         return this;
      }

      longArray3 = longArray;

      if (longArray3.length != longArray2.length) {
         this.comparison = longArray.length < longArray2.length ? -1 : 1;
         return this;
      }

      for (int var16 = 0; var16 < longArray.length; var16++) {
         if (this.comparison != 0) {
            break;
         }

         long var10001 = longArray[var16];
         long var10002 = longArray2[var16];
         java.lang.Long var10005Arg0__ = null;
         java.lang.Long var10005Arg1__ = null;

         var10005Arg1__ = new Long(var10002);
         var10005Arg0__ = new Long(var10001);

         this.append((long)(var10005Arg0__), (long)(var10005Arg1__), (long)(xorValue24));
      }

      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public CompareToBuilder append(long var1, long[] longArray, long[] longArray2) {
      return method_4c6af681e21c(var1, longArray, longArray2);
   }

   public CompareToBuilder method_a8e587f0ddbe(int[] intArray, int[] intArray2, long var3) {
      long var9 = var3;
      var9 = a ^ var9;
      long xorValue25 = var9 ^ 47232935525386L;
      if (this.comparison != 0 || intArray == intArray2) {
         return this;
      }

      if (intArray == null) {
         this.comparison = -1;
         return this;
      }

      if (intArray2 == null) {
         this.comparison = 1;
         return this;
      }

      if (intArray.length != intArray2.length) {
         this.comparison = intArray.length < intArray2.length ? -1 : 1;
         return this;
      }

      for (int var16 = 0; var16 < intArray.length && this.comparison == 0; var16++) {
         int var10001 = intArray[var16];
         java.lang.Integer var10005Arg0___ = null;
         java.lang.Long var10005Arg1___ = null;
         final int var10005Arg2___ = intArray2[var16];
         var10005Arg1___ = new Long(xorValue25);
         var10005Arg0___ = new Integer(var10001);

         this.method_02cc73b38677(var10005Arg0___, var10005Arg1___, var10005Arg2___);
      }

      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public CompareToBuilder append(int[] intArray, int[] intArray2, long var3) {
      return method_a8e587f0ddbe(intArray, intArray2, var3);
   }

   public CompareToBuilder method_985e3cb06e9b(short[] shortArray, long var2, short[] shortArray2) {
      long var9 = var2;

      var9 = a ^ var9;
      long xorValue26 = var9 ^ 17501848937493L;

      if (this.comparison != 0) {
         return this;
      }

      short[] shortArray3 = shortArray;
      if (var9 > 0L) {
         if (shortArray == shortArray2) {
            return this;
         }

         shortArray3 = shortArray;
      }

      if (var9 > 0L) {
         if (shortArray3 == null) {
            this.comparison = -1;
            return this;
         }

         shortArray3 = shortArray2;
      }

      if (shortArray3 == null) {
         this.comparison = 1;
         return this;
      }

      shortArray3 = shortArray;

      if (shortArray3.length != shortArray2.length) {
         this.comparison = shortArray.length < shortArray2.length ? -1 : 1;
         return this;
      }

      for (int var16 = 0; var16 < shortArray.length; var16++) {
         if (this.comparison != 0) {
            break;
         }

         short var10002 = shortArray[var16];
         java.lang.Long var10005Arg0____ = null;
         java.lang.Integer var10005Arg1____ = null;
         final int var10005Arg2____ = (int)shortArray2[var16];
         var10005Arg1____ = new Integer(var10002);
         var10005Arg0____ = new Long(xorValue26);

         this.method_ff1b35fbe47c(var10005Arg0____, var10005Arg1____, var10005Arg2____);
      }

      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public CompareToBuilder append(short[] shortArray, long var2, short[] shortArray2) {
      return method_985e3cb06e9b(shortArray, var2, shortArray2);
   }

   public CompareToBuilder append(long var1, char[] charArray, char[] charArray2) {
      long var10 = var1;

      var10 = a ^ var10;
      long xorValue27 = var10 ^ 100598118871055L;

      if (this.comparison != 0) {
         return this;
      }

      char[] charArray3 = charArray;
      if (var10 >= 0L) {
         if (charArray == charArray2) {
            return this;
         }

         charArray3 = charArray;
      }

      if (var10 > 0L) {
         if (charArray3 == null) {
            this.comparison = -1;
            return this;
         }

         charArray3 = charArray2;
      }

      if (charArray3 == null) {
         this.comparison = 1;
         return this;
      }

      charArray3 = charArray;

      if (charArray3.length != charArray2.length) {
         this.comparison = charArray.length < charArray2.length ? -1 : 1;
         return this;
      }

      for (int var16 = 0; var16 < charArray.length; var16++) {
         if (this.comparison != 0) {
            break;
         }

         char var10001 = charArray[var16];
         java.lang.Integer var10005Arg0_____ = null;
         java.lang.Long var10005Arg1_____ = null;
         final int var10005Arg2_____ = (int)charArray2[var16];
         var10005Arg1_____ = new Long(xorValue27);
         var10005Arg0_____ = new Integer(var10001);

         this.method_6b1bb2ed18ca(var10005Arg0_____, var10005Arg1_____, var10005Arg2_____);
      }

      return this;
   }

   public CompareToBuilder method_7fa632b55d48(byte[] byteArray, byte[] byteArray2, long var3) {
      long var9 = var3;
      var9 = a ^ var9;
      long xorValue28 = var9 ^ 15457119400965L;
      if (this.comparison != 0 || byteArray == byteArray2) {
         return this;
      }

      if (byteArray == null) {
         this.comparison = -1;
         return this;
      }

      if (byteArray2 == null) {
         this.comparison = 1;
         return this;
      }

      if (byteArray.length != byteArray2.length) {
         this.comparison = byteArray.length < byteArray2.length ? -1 : 1;
         return this;
      }

      for (int var16 = 0; var16 < byteArray.length && this.comparison == 0; var16++) {
         byte var10001 = byteArray[var16];
         java.lang.Integer var10005Arg0______ = null;
         java.lang.Long var10005Arg1______ = null;
         final int var10005Arg2______ = (int)byteArray2[var16];
         var10005Arg1______ = new Long(xorValue28);
         var10005Arg0______ = new Integer(var10001);

         this.method_ec01dfb231e3(var10005Arg0______, var10005Arg1______, var10005Arg2______);
      }

      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public CompareToBuilder append(byte[] byteArray, byte[] byteArray2, long var3) {
      return method_7fa632b55d48(byteArray, byteArray2, var3);
   }

   public CompareToBuilder method_b09bbac1dd60(double[] doubleArray, double[] doubleArray2, long var3) {
      long var9 = var3;
      var9 = a ^ var9;
      long xorValue29 = var9 ^ 7227823293986L;
      if (this.comparison != 0 || doubleArray == doubleArray2) {
         return this;
      }

      if (doubleArray == null) {
         this.comparison = -1;
         return this;
      }

      if (doubleArray2 == null) {
         this.comparison = 1;
         return this;
      }

      if (doubleArray.length != doubleArray2.length) {
         this.comparison = doubleArray.length < doubleArray2.length ? -1 : 1;
         return this;
      }

      for (int var16 = 0; var16 < doubleArray.length && this.comparison == 0; var16++) {
         double var10001 = doubleArray[var16];
         java.lang.Double var10005Arg0_______ = null;
         java.lang.Long var10005Arg1_______ = null;
         final double var10005Arg2_______ = doubleArray2[var16];
         var10005Arg1_______ = new Long(xorValue29);
         var10005Arg0_______ = new Double(var10001);

         this.append((double)(var10005Arg0_______), (long)(var10005Arg1_______), (double)(var10005Arg2_______));
      }

      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public CompareToBuilder append(double[] doubleArray, double[] doubleArray2, long var3) {
      return method_b09bbac1dd60(doubleArray, doubleArray2, var3);
   }

   public CompareToBuilder method_20e688bd8666(long var1, float[] floatArray, float[] floatArray2) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue30 = var9 ^ 61416643256028L;

      if (this.comparison != 0) {
         return this;
      }

      float[] floatArray3 = floatArray;
      if (var9 > 0L) {
         if (floatArray == floatArray2) {
            return this;
         }

         floatArray3 = floatArray;
      }

      if (var9 > 0L) {
         if (floatArray3 == null) {
            this.comparison = -1;
            return this;
         }

         floatArray3 = floatArray2;
      }

      if (floatArray3 == null) {
         this.comparison = 1;
         return this;
      }

      floatArray3 = floatArray;

      if (floatArray3.length != floatArray2.length) {
         this.comparison = floatArray.length < floatArray2.length ? -1 : 1;
         return this;
      }

      for (int var16 = 0; var16 < floatArray.length; var16++) {
         if (this.comparison != 0) {
            break;
         }

         float var10001 = floatArray[var16];
         java.lang.Float var10005Arg0________ = null;
         java.lang.Long var10005Arg1________ = null;
         final float var10005Arg2________ = floatArray2[var16];
         var10005Arg1________ = new Long(xorValue30);
         var10005Arg0________ = new Float(var10001);

         this.append((float)(var10005Arg0________), (long)(var10005Arg1________), (float)(var10005Arg2________));
      }

      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public CompareToBuilder append(long var1, float[] floatArray, float[] floatArray2) {
      return method_20e688bd8666(var1, floatArray, floatArray2);
   }

   public CompareToBuilder method_79106538b576(boolean[] booleanArray, long var2, boolean[] booleanArray2) {
      long var11 = var2;

      var11 = a ^ var11;
      long xorValue31 = var11 ^ 8713705547806L;

      if (this.comparison != 0) {
         return this;
      }

      boolean[] booleanArray3 = booleanArray;
      if (var11 > 0L) {
         if (booleanArray == booleanArray2) {
            return this;
         }

         booleanArray3 = booleanArray;
      }

      if (var11 >= 0L) {
         if (booleanArray3 == null) {
            this.comparison = -1;
            return this;
         }

         booleanArray3 = booleanArray2;
      }

      if (booleanArray3 == null) {
         this.comparison = 1;
         return this;
      }

      booleanArray3 = booleanArray;

      if (booleanArray3.length != booleanArray2.length) {
         this.comparison = booleanArray.length < booleanArray2.length ? -1 : 1;
         return this;
      }

      for (int var16 = 0; var16 < booleanArray.length; var16++) {
         if (this.comparison != 0) {
            break;
         }

         boolean var10001 = booleanArray[var16];
         boolean var10002 = booleanArray2[var16];
         java.lang.Boolean var10005Arg0_________ = null;
         java.lang.Boolean var10005Arg1_________ = null;

         var10005Arg1_________ = new Boolean(var10002);
         var10005Arg0_________ = new Boolean(var10001);

         this.append((boolean)(var10005Arg0_________), (boolean)(var10005Arg1_________), (long)(xorValue31));
      }

      return this;
   }

   // Readable facade preserves dispatch through the legacy virtual entry.
   public CompareToBuilder append(boolean[] booleanArray, long var2, boolean[] booleanArray2) {
      return method_79106538b576(booleanArray, var2, booleanArray2);
   }

   public int toComparison() {
      return this.comparison;
   }

   private static Exception a(Exception exception) {
      return exception;
   }
}
