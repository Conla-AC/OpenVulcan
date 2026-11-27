package org.apache.commons.lang.reflect;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import me.frep.vulcan.spigot.RuntimeSymbolResolver;
import org.apache.commons.lang.ArrayUtils;
import org.apache.commons.lang.ClassUtils;

public class MethodUtils {
   private static int[] Vulcan_o = null;
   private static final long a = 85193913170577L;

   public static Object method_a7fbf44ddbeb(long var0, Object var2, String var3, Object var4) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException {
      long var10 = var0;

      var10 = a ^ var10;
      long xorValue = var10 ^ 69587651029357L;

      return invokeMethod(var2, var3, xorValue, new Object[]{var4});
   }

   public static Object invokeMethod(Object var0, String var1, long var2, Object[] objectArray) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException {
      long var11 = var2;

      var11 = a ^ var11;
      long xorValue2 = var11 ^ 55161025337678L;
      int length2 = objectArray.length;
      Class[] classArray = new Class[length2];
      int var18 = 0;

      while (var18 < length2) {
         if (var11 >= 0L) {
            classArray[var18] = objectArray[var18].getClass();
            var18++;
         }
      }

      return method_55948a27a8b6(var0, var1, objectArray, xorValue2, classArray);
   }

   public static Object method_55948a27a8b6(Object var0, String var1, Object[] objectArray2, long var3, Class[] classArray2) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException {
      Object[] objectArray3 = objectArray2;
      long var9 = var3;

      var9 = a ^ var9;
      long xorValue3 = var9 ^ 130076248714726L;
      Object[] objectArray4 = objectArray3;
      if (var9 >= 0L) {
         if (objectArray3 == null) {
            objectArray3 = ArrayUtils.EMPTY_OBJECT_ARRAY;
         }

         Object[] objectArray5 = new Object[]{null, var0.getClass(), var1, classArray2};
         objectArray4 = objectArray5;
         objectArray5[0] = new Long(xorValue3);
      }

      Object[] objectArray6 = objectArray4;
      Method matchingAccessibleMethod = getMatchingAccessibleMethod((Long)objectArray6[0], (Class)objectArray6[1], (String)objectArray6[2], (Class[])objectArray6[3]);
      if (matchingAccessibleMethod == null) {
         throw new NoSuchMethodException("No such accessible method: " + var1 + "() on object: " + var0.getClass().getName());
      }

      return matchingAccessibleMethod.invoke(var0, objectArray3);
   }

   public static Object method_0dcc3764e0f1(Object var0, String var1, long var2, Object var4) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException {
      long var10 = var2;

      var10 = a ^ var10;
      long xorValue4 = var10 ^ 70839259911868L;

      return invokeExactMethod(var0, var1, new Object[]{var4}, xorValue4);
   }

   public static Object invokeExactMethod(Object var0, String var1, Object[] objectArray7, long var3) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException {
      Object[] objectArray8 = objectArray7;
      long var10 = var3;
      var10 = a ^ var10;
      long xorValue5 = var10 ^ 705447740497L;
      if (objectArray8 == null) {
         objectArray8 = ArrayUtils.EMPTY_OBJECT_ARRAY;
      }

      int length3 = objectArray8.length;
      Class[] classArray3 = new Class[length3];

      for (int var18 = 0; var18 < length3; var18++) {
         classArray3[var18] = objectArray8[var18].getClass();
      }

      return method_ef3be350b22a(var0, var1, xorValue5, objectArray8, classArray3);
   }

   public static Object method_ef3be350b22a(Object var0, String var1, long var2, Object[] objectArray9, Class[] classArray4) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException {
      long var10 = var2;
      Object[] objectArray10 = objectArray9;

      var10 = a ^ var10;
      long xorValue6 = var10 ^ 115771851967942L;
      int var15 = (int)((var10 ^ 115771851967942L) >>> 32);
      int var16 = (int)(xorValue6 << 32 >>> 48);
      int var17 = (int)(xorValue6 << 48 >>> 48);
      if (objectArray10 == null) {
         objectArray10 = ArrayUtils.EMPTY_OBJECT_ARRAY;
      }

      Object[] objectArray11 = classArray4;
      if (var10 >= 0L) {
         Object[] objectArray12 = new Object[]{null, null, new Integer((short)var17), var0.getClass(), var1, classArray4};
         objectArray12[1] = new Integer(var16);
         objectArray11 = objectArray12;
         objectArray12[0] = new Integer(var15);
      }

      Object[] objectArray13 = objectArray11;
      Method accessibleMethod = getAccessibleMethod((Integer)objectArray13[0], (Integer)objectArray13[1], (Integer)objectArray13[2], (Class)objectArray13[3], (String)objectArray13[4], (Class[])objectArray13[5]);
      if (accessibleMethod == null) {
         throw new NoSuchMethodException("No such accessible method: " + var1 + "() on object: " + var0.getClass().getName());
      }

      return accessibleMethod.invoke(var0, objectArray10);
   }

   public static Object invokeExactStaticMethod(Class javaType, String var1, long var2, Object[] objectArray14, Class[] classArray5) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException {
      long var9 = var2;
      Object[] objectArray15 = objectArray14;

      var9 = a ^ var9;
      long xorValue7 = var9 ^ 70075748050755L;
      int var15 = (int)((var9 ^ 70075748050755L) >>> 32);
      int var16 = (int)(xorValue7 << 32 >>> 48);
      int var17 = (int)(xorValue7 << 48 >>> 48);
      if (objectArray15 == null) {
         objectArray15 = ArrayUtils.EMPTY_OBJECT_ARRAY;
      }

      final int var10007Arg2 = (int)((short)var17);

      java.lang.Integer var10007Arg1 = new Integer(var16);
      java.lang.Integer var10007Arg0 = new Integer(var15);

      Method accessibleMethod2 = getAccessibleMethod(var10007Arg0, var10007Arg1, var10007Arg2, javaType, var1, classArray5);
      if (accessibleMethod2 == null) {
         throw new NoSuchMethodException("No such accessible method: " + var1 + "() on class: " + javaType.getName());
      }

      return accessibleMethod2.invoke(null, objectArray15);
   }

   public static Object invokeStaticMethod(Class javaType2, String var1, long var2, Object var4) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException {
      long var10 = var2;

      var10 = a ^ var10;
      long xorValue8 = var10 ^ 137335207463612L;

      return method_5680f620521c(xorValue8, javaType2, var1, new Object[]{var4});
   }

   public static Object method_5680f620521c(long var0, Class javaType3, String var3, Object[] objectArray16) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException {
      long var9 = var0;

      var9 = a ^ var9;
      long xorValue9 = var9 ^ 31892236875451L;
      int length4 = objectArray16.length;
      Class[] classArray6 = new Class[length4];
      int var18 = 0;

      Object var10000;
      while (true) {
         if (var18 >= length4) {
            var10000 = method_59e7e3171aba(javaType3, var3, xorValue9, objectArray16, classArray6);
            break;
         }

         var10000 = classArray6;
         if (var9 <= 0L) {
            break;
         }

         classArray6[var18] = objectArray16[var18].getClass();
         var18++;
      }

      if (var9 < 0L) {
         setMethodUtilsControlState((int[])(new int[0]));
      }

      return var10000;
   }

   public static Object method_59e7e3171aba(Class javaType4, String var1, long var2, Object[] objectArray17, Class[] classArray7) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException {
      long var12 = var2;
      Object[] objectArray18 = objectArray17;

      var12 = a ^ var12;
      long xorValue10 = var12 ^ 69924132432354L;
      if (objectArray18 == null) {
         objectArray18 = ArrayUtils.EMPTY_OBJECT_ARRAY;
      }

      Method matchingAccessibleMethod2 = getMatchingAccessibleMethod(xorValue10, javaType4, var1, classArray7);
      if (matchingAccessibleMethod2 == null) {
         throw new NoSuchMethodException("No such accessible method: " + var1 + "() on class: " + javaType4.getName());
      }

      return matchingAccessibleMethod2.invoke(null, objectArray18);
   }

   public static Object method_605daa510e66(Class javaType5, long var1, String var3, Object var4) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException {
      long var10 = var1;

      var10 = a ^ var10;
      long xorValue11 = var10 ^ 94373220857236L;

      return method_d75f749f9f44(xorValue11, javaType5, var3, new Object[]{var4});
   }

   public static Object method_d75f749f9f44(long var0, Class javaType6, String var3, Object[] objectArray19) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException {
      long var8 = var0;

      var8 = a ^ var8;
      long xorValue12 = var8 ^ 84860301125633L;
      int length5 = objectArray19.length;
      Class[] classArray8 = new Class[length5];
      int var18 = 0;

      while (var18 < length5) {
         if (var8 > 0L) {
            classArray8[var18] = objectArray19[var18].getClass();
            var18++;
         }
      }

      return invokeExactStaticMethod(javaType6, var3, xorValue12, objectArray19, classArray8);
   }

   public static Method method_4e76b0c7d7c8(long var0, Class javaType7, String var3, Class javaType8) {
      long var11 = var0;

      var11 = a ^ var11;
      long xorValue13 = var11 ^ 97642743261024L;
      int var13 = (int)((var11 ^ 97642743261024L) >>> 32);
      int var14 = (int)(xorValue13 << 32 >>> 48);
      int var15 = (int)(xorValue13 << 48 >>> 48);

      final int var10007Arg2_ = (int)((short)var15);

      final java.lang.Class[] classArray9 = new Class[]{javaType8};
      java.lang.Integer var10007Arg1_ = new Integer(var14);
      java.lang.Integer var10007Arg0_ = new Integer(var13);

      return getAccessibleMethod(var10007Arg0_, var10007Arg1_, var10007Arg2_, javaType7, var3, classArray9);
   }

   public static Method getAccessibleMethod(int var0, int var1, int var2, Class owner, String methodName, Class[] parameterTypes2) {
      long xorValue14 = (((long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var2 << 48 >>> 48) ^ a) ^ 48464530078280L;

      try {
         return method_44a924fdbaf1(owner.getMethod(RuntimeSymbolResolver.b(methodName, owner, parameterTypes2), parameterTypes2), xorValue14);
      } catch (NoSuchMethodException noSuchMethodException) {
         return null;
      }
   }

   public static Method method_44a924fdbaf1(Method method2, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue15 = var7 ^ 72989913953699L;
      long xorValue16 = var7 ^ 94843317316276L;
      long xorValue17 = var7 ^ 33193079459367L;

      if (!MemberUtils.isAccessible((Member)method2, xorValue15)) {
         return null;
      }

      Class declaringClass = method2.getDeclaringClass();
      if (Modifier.isPublic(declaringClass.getModifiers())) {
         return method2;
      }

      String name = method2.getName();
      Class[] parameterTypes = method2.getParameterTypes();

      Method method3 = getAccessibleMethodFromInterfaceNest(declaringClass, name, parameterTypes, xorValue17);
      if (method3 == null) {
         method3 = getAccessibleMethodFromSuperclass(declaringClass, name, xorValue16, parameterTypes);
      }

      return method3;
   }

   private static Method getAccessibleMethodFromSuperclass(Class javaType9, String methodName2, long var2, Class[] parameterTypes3) {
      long var10 = var2;

      var10 = a ^ var10;

      Class superclass = javaType9.getSuperclass();

      while (superclass != null || var10 <= 0L) {
         if (var10 > 0L) {
            if (Modifier.isPublic(superclass.getModifiers())) {
               try {
                  return superclass.getMethod(RuntimeSymbolResolver.b(methodName2, superclass, parameterTypes3), parameterTypes3);
               } catch (NoSuchMethodException noSuchMethodException2) {
                  return null;
               }
            }

            superclass = superclass.getSuperclass();
         }
      }

      return null;
   }

   private static Method getAccessibleMethodFromInterfaceNest(Class javaType10, String methodName3, Class[] parameterTypes4, long var3) {
      Class javaType11 = javaType10;

      long var10 = var3;
      var10 = a ^ var10;
      long xorValue18 = var10 ^ 85193913170577L;
      Method accessibleMethodFromInterfaceNest = null;

      while (javaType11 != null) {
         Class[] interfaces = javaType11.getInterfaces();

         for (int var18 = 0; var18 < interfaces.length; var18++) {
            if (Modifier.isPublic(interfaces[var18].getModifiers())) {
               try {
                  accessibleMethodFromInterfaceNest = interfaces[var18].getDeclaredMethod(RuntimeSymbolResolver.b(methodName3, interfaces[var18], parameterTypes4), parameterTypes4);
               } catch (NoSuchMethodException noSuchMethodException3) {
               }

               if (accessibleMethodFromInterfaceNest != null) {
                  break;
               }

               accessibleMethodFromInterfaceNest = getAccessibleMethodFromInterfaceNest(interfaces[var18], methodName3, parameterTypes4, xorValue18);
               if (accessibleMethodFromInterfaceNest != null) {
                  break;
               }
            }
         }

         javaType11 = javaType11.getSuperclass();
      }

      return accessibleMethodFromInterfaceNest;
   }

   public static Method getMatchingAccessibleMethod(long var0, Class owner2, String methodName4, Class[] parameterTypes5) {
      long var9 = var0;

      var9 = a ^ var9;
      long xorValue19 = var9 ^ 78040149463457L;
      long xorValue20 = var9 ^ 137742820081513L;
      long xorValue21 = var9 ^ 99002021803532L;
      long xorValue22 = var9 ^ 114526210341110L;

      try {
         Method method4 = owner2.getMethod(RuntimeSymbolResolver.b(methodName4, owner2, parameterTypes5), parameterTypes5);

         MemberUtils.setAccessibleWorkaround((AccessibleObject)method4, xorValue21);
         return method4;
      } catch (NoSuchMethodException noSuchMethodException4) {
         Method matchingAccessibleMethod3 = null;
         Method[] methods = owner2.getMethods();
         int var24 = 0;
         int length6 = methods.length;

         Method method5;
         while (true) {
            if (var24 >= length6 && var9 > 0L) {
               method5 = matchingAccessibleMethod3;
               break;
            }

            method5 = methods[var24];
            if (var9 < 0L) {
               break;
            }

            if (method5.getName().equals(methodName4)) {
               Class[] parameterTypes = methods[var24].getParameterTypes();

               java.lang.Long var10005Arg2 = null;
               final boolean var10005Arg3 = true;
               var10005Arg2 = new Long(xorValue22);

               if (ClassUtils.method_e56a60eec665(parameterTypes5, parameterTypes, var10005Arg2, var10005Arg3)) {
                  Method method6 = method_44a924fdbaf1(methods[var24], xorValue19);

                  if (method6 != null) {
                     Method method7 = matchingAccessibleMethod3;
                     if (var9 > 0L) {
                        if (matchingAccessibleMethod3 != null) {
                           final java.lang.Class[] parameterTypes6 = method6.getParameterTypes();
                           final java.lang.Class[] parameterTypes7 = matchingAccessibleMethod3.getParameterTypes();
                           if (!(MemberUtils.compareParameterTypes(parameterTypes6, parameterTypes7, xorValue20, parameterTypes5) >= 0)) {
                              method7 = method6;
                              matchingAccessibleMethod3 = method7;
                           }
                        } else {
                           method7 = method6;
                           matchingAccessibleMethod3 = method7;
                        }
                     } else {
                        matchingAccessibleMethod3 = method7;
                     }
                  }
               }
            }

            var24++;
         }

         if (method5 != null) {
            MemberUtils.setAccessibleWorkaround((AccessibleObject)matchingAccessibleMethod3, xorValue21);
         }

         return matchingAccessibleMethod3;
      }
   }

   public static void setMethodUtilsControlState(int[] intArray) {
      Vulcan_o = intArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_f0edfd2dd311(int[] intArray) {
      setMethodUtilsControlState(intArray);
   }

   public static int[] getMethodUtilsControlState() {
      return Vulcan_o;
   }

   // Legacy entry retained for reflective and external callers.
   public static int[] method_6dbc38c0ec5b() {
      return getMethodUtilsControlState();
   }

   private static Exception a(Exception exception) {
      return exception;
   }
}
