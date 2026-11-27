package org.apache.commons.lang.reflect;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.util.Iterator;
import me.frep.vulcan.spigot.RuntimeSymbolResolver;
import org.apache.commons.lang.ClassUtils;

public class FieldUtils {
   private static final long a = 97598678564780L;

   public static Field method_e965ce529d7e(Class javaType, String var1, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue = var7 ^ 79503313249646L;
      long xorValue2 = var7 ^ 138857095926809L;

      final boolean var10005Arg3 = false;
      java.lang.Long var10005Arg2 = new Long(xorValue);

      Field field2 = getField(javaType, var1, var10005Arg2, var10005Arg3);

      MemberUtils.setAccessibleWorkaround((AccessibleObject)field2, xorValue2);
      return field2;
   }

   public static Field getField(Class javaType2, String fieldName, long var2, boolean var4) {
      long var11 = var2;
      var11 = a ^ var11;
      long xorValue3 = var11 ^ 21896295766816L;

      if (javaType2 == null) {
         throw new IllegalArgumentException("The class must not be null");
      }

      if (fieldName == null) {
         throw new IllegalArgumentException("The field name must not be null");
      }

      Class owner = javaType2;

      while (owner != null) {
         boolean skipRemaining = false;

         try {
            Field declaredField = owner.getDeclaredField(RuntimeSymbolResolver.c(owner, fieldName));
            if (Modifier.isPublic(declaredField.getModifiers())) {
               return declaredField;
            }
         } catch (NoSuchFieldException noSuchFieldException) {
            skipRemaining = true;
         }
         if (!skipRemaining && var11 < 0L) {
            continue;
         }

         owner = owner.getSuperclass();
      }

      Field field3 = null;

      Iterator iterator2 = ClassUtils.method_a16f4a9302db(javaType2, xorValue3).iterator();

      Field field4;
      while (true) {
         if (!iterator2.hasNext()) {
            field4 = field3;
            break;
         }

         try {
            Class owner2 = (Class)iterator2.next();
            Field field5 = owner2.getField(RuntimeSymbolResolver.c(owner2, fieldName));
            field4 = field3;
            if (var11 < 0L) {
               break;
            }

            if (field3 != null) {
               throw new IllegalArgumentException(
                  "Reference to field " + fieldName + " is ambiguous relative to " + javaType2 + "; a matching field exists on two or more implemented interfaces."
               );
            }

            field3 = field5;
         } catch (NoSuchFieldException noSuchFieldException2) {
         }
      }

      return field4;
   }

   public static Field getDeclaredField(long var0, Class javaType3, String var3) {
      long var9 = var0;

      var9 = a ^ var9;
      long xorValue4 = var9 ^ 99504934477958L;

      final boolean var10005Arg3_ = false;
      java.lang.Long var10005Arg2_ = new Long(xorValue4);

      return method_54eaa043f6ad(javaType3, var3, var10005Arg2_, var10005Arg3_);
   }

   public static Field method_54eaa043f6ad(Class owner3, String fieldName2, long var2, boolean var4) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue5 = var9 ^ 104173264352584L;
      if (owner3 == null) {
         throw new IllegalArgumentException("The class must not be null");
      }

      if (fieldName2 == null) {
         throw new IllegalArgumentException("The field name must not be null");
      }

      try {
         Field declaredField2 = owner3.getDeclaredField(RuntimeSymbolResolver.c(owner3, fieldName2));

         return !MemberUtils.isAccessible((Member)((java.lang.Object) declaredField2), xorValue5) ? null : declaredField2;
      } catch (NoSuchFieldException noSuchFieldException3) {
         return null;
      }
   }

   public static Object method_cd0f928896c0(long var0, Field field6) throws IllegalAccessException {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue6 = var7 ^ 15889153701941L;

      final boolean var10004Arg2 = false;
      java.lang.Long var10004Arg1 = new Long(xorValue6);

      return method_d1dd89e8dcbd(field6, var10004Arg1, var10004Arg2);
   }

   public static Object method_d1dd89e8dcbd(Field field7, long var1, boolean var3) throws IllegalAccessException {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue7 = var8 ^ 86261083727974L;
      if (field7 == null) {
         throw new IllegalArgumentException("The field must not be null");
      }

      if (!Modifier.isStatic(field7.getModifiers())) {
         throw new IllegalArgumentException("The field '" + field7.getName() + "' is not static");
      }

      final java.lang.Object var10005Arg2__ = (Object)null;

      java.lang.Long var10005Arg1__ = new Long(xorValue7);

      return method_2064370da2a6(field7, var10005Arg1__, var10005Arg2__, var3);
   }

   public static Object method_0dcc3764e0f1(Class javaType4, String var1, long var2) throws IllegalAccessException {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue8 = var9 ^ 12583140705385L;

      final boolean var10005Arg3___ = false;
      java.lang.Long var10005Arg0___ = new Long(xorValue8);

      return readStaticField(var10005Arg0___, javaType4, var1, var10005Arg3___);
   }

   public static Object readStaticField(long var0, Class javaType5, String var3, boolean var4) throws IllegalAccessException {
      long var10 = var0;

      var10 = a ^ var10;
      long xorValue9 = var10 ^ 53489332199476L;
      long xorValue10 = var10 ^ 71209044726973L;

      java.lang.Long var10006Arg2 = new Long(xorValue9);

      Field field8 = getField(javaType5, var3, var10006Arg2, var4);
      if (field8 == null) {
         throw new IllegalArgumentException("Cannot locate field " + var3 + " on " + javaType5);
      }

      final boolean var10004Arg2_ = false;
      java.lang.Long var10004Arg1_ = new Long(xorValue10);

      return method_d1dd89e8dcbd(field8, var10004Arg1_, var10004Arg2_);
   }

   public static Object method_334e6dce40ea(long var0, Class javaType6, String var3) throws IllegalAccessException {
      long var8 = var0;

      var8 = a ^ var8;
      long xorValue11 = var8 ^ 65540647424299L;

      final boolean var10005Arg3____ = false;
      java.lang.Long var10005Arg0____ = new Long(xorValue11);

      return readDeclaredStaticField(var10005Arg0____, javaType6, var3, var10005Arg3____);
   }

   public static Object readDeclaredStaticField(long var0, Class javaType7, String var3, boolean var4) throws IllegalAccessException {
      long var9 = var0;

      var9 = a ^ var9;
      long xorValue12 = var9 ^ 140676125968544L;
      long xorValue13 = var9 ^ 48409992720165L;

      java.lang.Long var10006Arg2_ = new Long(xorValue12);

      Field field9 = method_54eaa043f6ad(javaType7, var3, var10006Arg2_, var4);
      if (field9 == null) {
         throw new IllegalArgumentException("Cannot locate declared field " + javaType7.getName() + "." + var3);
      }

      final boolean var10004Arg2__ = false;
      java.lang.Long var10004Arg1__ = new Long(xorValue13);

      return method_d1dd89e8dcbd(field9, var10004Arg1__, var10004Arg2__);
   }

   public static Object readField(Field field10, long var1, Object var3) throws IllegalAccessException {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue14 = var7 ^ 99889567711852L;

      final boolean var10005Arg3_____ = false;
      java.lang.Long var10005Arg1_____ = new Long(xorValue14);

      return method_2064370da2a6(field10, var10005Arg1_____, var3, var10005Arg3_____);
   }

   public static Object method_2064370da2a6(Field field11, long var1, Object var3, boolean var4) throws IllegalAccessException {
      long var10 = var1;

      var10 = a ^ var10;
      long xorValue15 = var10 ^ 8892887805336L;
      Object var15 = null;
      if (field11 == null) {
         throw new IllegalArgumentException("The field must not be null");
      }

      if (var10 > 0L) {
         MemberUtils.setAccessibleWorkaround((AccessibleObject)field11, xorValue15);
      } else {
         field11.setAccessible(true);

         return var15;
      }

      return field11.get(var3);
   }

   public static Object method_912a0174df7d(Object var0, long var1, String var3) throws IllegalAccessException {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue16 = var8 ^ 42240343606220L;

      final boolean var10005Arg3______ = false;
      java.lang.Long var10005Arg1______ = new Long(xorValue16);

      return method_b86bf1be4443(var0, var10005Arg1______, var3, var10005Arg3______);
   }

   public static Object method_b86bf1be4443(Object var0, long var1, String var3, boolean var4) throws IllegalAccessException {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue17 = var9 ^ 36006397866146L;
      long xorValue18 = var9 ^ 75266458889761L;
      if (var0 == null) {
         throw new IllegalArgumentException("target object must not be null");
      }

      Class javaType8 = var0.getClass();

      java.lang.Long var10005Arg2_______ = new Long(xorValue17);

      Field field12 = getField(javaType8, var3, var10005Arg2_______, var4);
      if (field12 == null) {
         throw new IllegalArgumentException("Cannot locate field " + var3 + " on " + javaType8);
      }

      return readField(field12, xorValue18, var0);
   }

   public static Object readDeclaredField(Object var0, long var1, String var3) throws IllegalAccessException {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue19 = var7 ^ 81906719375849L;

      final boolean var10005Arg3________ = false;
      java.lang.Long var10005Arg1________ = new Long(xorValue19);

      return method_51a8cb13245e(var0, var10005Arg1________, var3, var10005Arg3________);
   }

   public static Object method_51a8cb13245e(Object var0, long var1, String var3, boolean var4) throws IllegalAccessException {
      long var11 = var1;

      var11 = a ^ var11;
      long xorValue20 = var11 ^ 20440869587683L;
      long xorValue21 = var11 ^ 94337939130220L;
      if (var0 == null) {
         throw new IllegalArgumentException("target object must not be null");
      }

      Class javaType9 = var0.getClass();

      java.lang.Long var10005Arg2_________ = new Long(xorValue20);

      Field field13 = method_54eaa043f6ad(javaType9, var3, var10005Arg2_________, var4);
      if (field13 == null) {
         throw new IllegalArgumentException("Cannot locate declared field " + javaType9.getName() + "." + var3);
      }

      return readField(field13, xorValue21, var0);
   }

   public static void writeStaticField(long var0, Field field14, Object var3) throws IllegalAccessException {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue22 = var7 ^ 56391686713553L;

      final boolean var10005Arg3__________ = false;
      java.lang.Long var10005Arg2__________ = new Long(xorValue22);

      method_46f60eca5c74(field14, var3, var10005Arg2__________, var10005Arg3__________);
   }

   public static void method_46f60eca5c74(Field field15, Object var1, long var2, boolean var4) throws IllegalAccessException {
      long var11 = var2;

      var11 = a ^ var11;
      long xorValue23 = var11 ^ 73381756867043L;
      if (field15 == null) {
         throw new IllegalArgumentException("The field must not be null");
      }

      if (!Modifier.isStatic(field15.getModifiers())) {
         throw new IllegalArgumentException("The field '" + field15.getName() + "' is not static");
      }

      final java.lang.Object var10006Arg2__ = (Object)null;

      java.lang.Long var10006Arg1__ = new Long(xorValue23);

      method_7bee1f025315(field15, var10006Arg1__, var10006Arg2__, var1, var4);
   }

   public static void method_faf46c35252c(Class javaType10, long var1, String var3, Object var4) throws IllegalAccessException {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue24 = var9 ^ 27681738923899L;

      final boolean var10006Arg4_ = false;
      java.lang.Long var10006Arg2___ = new Long(xorValue24);

      method_b579aec915c5(javaType10, var3, var10006Arg2___, var4, var10006Arg4_);
   }

   public static void method_b579aec915c5(Class javaType11, String var1, long var2, Object var4, boolean var5) throws IllegalAccessException {
      long var10 = var2;

      var10 = a ^ var10;
      long xorValue25 = var10 ^ 136444468395870L;
      long xorValue26 = var10 ^ 32102241970375L;

      java.lang.Long var10006Arg2____ = new Long(xorValue25);

      Field field16 = getField(javaType11, var1, var10006Arg2____, var5);
      if (field16 == null) {
         throw new IllegalArgumentException("Cannot locate field " + var1 + " on " + javaType11);
      }

      writeStaticField(xorValue26, field16, var4);
   }

   public static void writeDeclaredStaticField(Class javaType12, String var1, Object var2, long var3) throws IllegalAccessException {
      long var8 = var3;
      var8 = a ^ var8;
      long xorValue27 = var8 ^ 90747167158546L;

      final boolean var10006Arg4__ = false;
      java.lang.Long var10006Arg0_____ = new Long(xorValue27);

      method_a3d397ef3c34(var10006Arg0_____, javaType12, var1, var2, var10006Arg4__);
   }

   public static void method_a3d397ef3c34(long var0, Class javaType13, String var3, Object var4, boolean var5) throws IllegalAccessException {
      long var9 = var0;

      var9 = a ^ var9;
      long xorValue28 = var9 ^ 82209554819855L;
      long xorValue29 = var9 ^ 71092679376229L;

      java.lang.Long var10006Arg2______ = new Long(xorValue29);

      Field field17 = method_54eaa043f6ad(javaType13, var3, var10006Arg2______, var5);
      if (field17 == null) {
         throw new IllegalArgumentException("Cannot locate declared field " + javaType13.getName() + "." + var3);
      }

      method_161a3f71b434(field17, ((Object)null), xorValue28, var4);
   }

   public static void method_161a3f71b434(Field field18, Object var1, long var2, Object var4) throws IllegalAccessException {
      long var9 = var2;

      var9 = a ^ var9;
      long xorValue30 = var9 ^ 107619179138145L;

      final boolean var10006Arg4___ = false;
      java.lang.Long var10006Arg1_______ = new Long(xorValue30);

      method_7bee1f025315(field18, var10006Arg1_______, var1, var4, var10006Arg4___);
   }

   public static void method_7bee1f025315(Field field19, long var1, Object var3, Object var4, boolean var5) throws IllegalAccessException {
      long var10 = var1;

      var10 = a ^ var10;
      long xorValue31 = var10 ^ 138646688430192L;
      if (field19 == null) {
         throw new IllegalArgumentException("The field must not be null");
      }

      if (var10 > 0L) {
         MemberUtils.setAccessibleWorkaround((AccessibleObject)field19, xorValue31);
      } else {
         field19.setAccessible(true);
         if (var10 < 0L) {
            return;
         }
      }

      field19.set(var3, var4);
   }

   public static void method_e7fe8df01356(int var0, Object var1, int var2, int var3, String var4, Object var5) throws IllegalAccessException {
      long xorValue32 = (((long)var0 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a) ^ 85791358029696L;

      final boolean var10006Arg4____ = false;
      java.lang.Long var10006Arg2________ = new Long(xorValue32);

      writeField(var1, var4, var10006Arg2________, var5, var10006Arg4____);
   }

   public static void writeField(Object var0, String var1, long var2, Object var4, boolean var5) throws IllegalAccessException {
      long var11 = var2;

      var11 = a ^ var11;
      long xorValue33 = var11 ^ 96592134120264L;
      long xorValue34 = var11 ^ 138698501187118L;
      Object var19 = null;
      if (var0 == null) {
         throw new IllegalArgumentException("target object must not be null");
      }

      Class javaType14 = var0.getClass();

      java.lang.Long var10005Arg2___________ = new Long(xorValue33);

      Field field20 = getField(javaType14, var1, var10005Arg2___________, var5);

      Object var10001 = var19;
      if (var11 >= 0L) {
         if (field20 == null) {
            throw new IllegalArgumentException("Cannot locate declared field " + javaType14.getName() + "." + var1);
         }

         var10001 = var0;
      }

      method_161a3f71b434(field20, var10001, xorValue34, var4);
   }

   public static void writeDeclaredField(Object var0, String var1, Object var2, long var3) throws IllegalAccessException {
      long var10 = var3;
      var10 = a ^ var10;
      long xorValue35 = var10 ^ 26962518564861L;

      final boolean var10006Arg4_____ = false;
      java.lang.Long var10006Arg1_________ = new Long(xorValue35);

      method_1f8856d7b392(var0, var10006Arg1_________, var1, var2, var10006Arg4_____);
   }

   public static void method_1f8856d7b392(Object var0, long var1, String var3, Object var4, boolean var5) throws IllegalAccessException {
      long var13 = var1;

      var13 = a ^ var13;
      long xorValue36 = var13 ^ 46736822605038L;
      long xorValue37 = var13 ^ 36205116523140L;
      Object var19 = null;
      if (var0 == null) {
         throw new IllegalArgumentException("target object must not be null");
      }

      Class javaType15 = var0.getClass();

      java.lang.Long var10005Arg2____________ = new Long(xorValue37);

      Field field21 = method_54eaa043f6ad(javaType15, var3, var10005Arg2____________, var5);

      Object var10001 = var19;
      if (var13 >= 0L) {
         if (field21 == null) {
            throw new IllegalArgumentException("Cannot locate declared field " + javaType15.getName() + "." + var3);
         }

         var10001 = var0;
      }

      method_161a3f71b434(field21, var10001, xorValue36, var4);
   }

   private static ReflectiveOperationException a(ReflectiveOperationException reflectiveOperationException) {
      return reflectiveOperationException;
   }
}
