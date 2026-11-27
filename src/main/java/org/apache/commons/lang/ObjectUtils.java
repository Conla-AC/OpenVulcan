package org.apache.commons.lang;

import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import org.apache.commons.lang.exception.CloneFailedException;
import org.apache.commons.lang.reflect.MethodUtils;

public class ObjectUtils {
   public static final ObjectUtils$Null NULL = new ObjectUtils$Null();
   private static final long a = 25749810907425L;

   public static Object defaultIfNull(long var0, Object var2, Object var3) {
      return var2 != null ? var2 : var3;
   }

   public static boolean equals(long var0, Object var2, Object var3) {
      return (var2 == var3) || (var2 != null && var3 != null ? var2.equals(var3) : false);
   }

   public static boolean notEqual(Object var0, long var1, Object var3) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue = var9 ^ 37941777149973L;

      return !equals(xorValue, var0, var3);
   }

   public static int hashCode(long var0, Object var2) {
      return var2 == null ? 0 : var2.hashCode();
   }

   public static String identityToString(long var0, Object var2) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue2 = var6 ^ 89760730197023L;
      StringBuffer stringBuffer = new StringBuffer();

      method_c12f9b1db1d5(xorValue2, stringBuffer, var2);
      return stringBuffer.toString();
   }

   public static void method_c12f9b1db1d5(long var0, StringBuffer stringBuffer2, Object var3) {
      if (var3 == null) {
         throw new NullPointerException("Cannot get the toString of a null identity");
      }

      stringBuffer2.append(var3.getClass().getName()).append('@').append(Integer.toHexString(System.identityHashCode(var3)));
   }

   /** @deprecated */
   public static StringBuffer appendIdentityToString(StringBuffer stringBuffer3, Object var1, long var2) {
      StringBuffer stringBuffer4 = stringBuffer3;

      if (var1 == null) {
         return null;
      }

      if (stringBuffer4 == null) {
         stringBuffer4 = new StringBuffer();
      }

      return stringBuffer4.append(var1.getClass().getName()).append('@').append(Integer.toHexString(System.identityHashCode(var1)));
   }

   public static String toString(long var0, Object var2) {
      return var2 == null ? "" : var2.toString();
   }

   public static String method_45a8aa252e41(Object var0, long var1, String var3) {
      return var0 == null ? var3 : var0.toString();
   }

   public static Object min(Comparable comparable, long var1, Comparable comparable2) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue3 = var8 ^ 54030856281120L;

      final boolean var10005Arg3 = true;
      java.lang.Long var10005Arg2 = new Long(xorValue3);

      return method_d195f848b52f(comparable, comparable2, var10005Arg2, var10005Arg3) <= 0 ? comparable : comparable2;
   }

   public static Object max(Comparable comparable3, long var1, Comparable comparable4) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue4 = var9 ^ 97158367818302L;

      final boolean var10005Arg3_ = false;
      java.lang.Long var10005Arg2_ = new Long(xorValue4);

      return method_d195f848b52f(comparable3, comparable4, var10005Arg2_, var10005Arg3_) >= 0 ? comparable3 : comparable4;
   }

   public static int compare(Comparable comparable5, long var1, Comparable comparable6) {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue5 = var7 ^ 100144976828363L;

      final boolean var10005Arg3__ = false;
      java.lang.Long var10005Arg2__ = new Long(xorValue5);

      return method_d195f848b52f(comparable5, comparable6, var10005Arg2__, var10005Arg3__);
   }

   public static int method_d195f848b52f(Comparable comparable7, Comparable comparable8, long var2, boolean var4) {
      long var8 = var2;

      var8 = a ^ var8;

      if (comparable7 == comparable8) {
         return 0;
      }

      Comparable comparable9 = comparable7;
      if (var8 >= 0L) {
         if (comparable7 == null) {
            return var4 ? 1 : -1;
         }

         comparable9 = comparable8;
      }

      if (comparable9 == null) {
         return var4 ? -1 : 1;
      }

      return comparable7.compareTo(comparable8);
   }

   public static Object clone(Object var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue6 = var6 ^ 47548961414869L;
      if (!(var0 instanceof Cloneable)) {
         return null;
      }

      Object var12;
      if (var0.getClass().isArray()) {
         Class componentType = var0.getClass().getComponentType();
         if (!componentType.isPrimitive()) {
            var12 = ((Object[])var0).clone();
         } else {
            int length = Array.getLength(var0);
            var12 = Array.newInstance(componentType, length);

            while (length-- > 0) {
               Array.set(var12, length, Array.get(var0, length));
            }
         }
      } else {
         try {
            final java.lang.String var16Arg1 = "clone";

            final java.lang.Object var16Arg3 = null;
            var12 = MethodUtils.invokeMethod(var0, "clone", xorValue6, (Object[])var16Arg3);
         } catch (NoSuchMethodException noSuchMethodException) {
            StringBuffer stringBuffer5 = new StringBuffer();

            throw new CloneFailedException(stringBuffer5.append("Cloneable type ").append(var0.getClass().getName()).append(" has no clone method").toString(), noSuchMethodException);
         } catch (IllegalAccessException illegalAccessException) {
            StringBuffer stringBuffer6 = new StringBuffer();

            throw new CloneFailedException(stringBuffer6.append("Cannot clone Cloneable type ").append(var0.getClass().getName()).toString(), illegalAccessException);
         } catch (InvocationTargetException invocationTargetException) {
            throw new CloneFailedException("Exception cloning Cloneable type " + var0.getClass().getName(), invocationTargetException.getTargetException());
         }
      }

      return var12;
   }

   public static Object cloneIfPossible(long var0, Object var2) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue7 = var6 ^ 41476751093536L;

      Object var12 = clone(var2, xorValue7);
      return var12 == null ? var2 : var12;
   }

   private static Exception a(Exception exception2) {
      return exception2;
   }
}
