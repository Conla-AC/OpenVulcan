package org.apache.commons.lang.reflect;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import org.apache.commons.lang.ArrayUtils;
import org.apache.commons.lang.ClassUtils;

public class ConstructorUtils {
   private static final long a = 59321299251834L;

   public static Object invokeConstructor(long var0, Class javaType, Object var3) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException, InstantiationException {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue = var7 ^ 6243586052176L;

      return method_51ac2f860893(xorValue, javaType, new Object[]{var3});
   }

   public static Object method_51ac2f860893(long var0, Class javaType2, Object[] objectArray) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException, InstantiationException {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue2 = var7 ^ 108657017525084L;
      Class[] classArray = new Class[objectArray.length];
      int var15 = 0;

      while (var15 < objectArray.length) {
         if (var7 > 0L) {
            classArray[var15] = objectArray[var15].getClass();
            var15++;
         }
      }

      return method_44cfce1de2ac(xorValue2, javaType2, objectArray, classArray);
   }

   public static Object method_44cfce1de2ac(long var0, Class javaType3, Object[] objectArray2, Class[] classArray2) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException, InstantiationException {
      long var10 = var0;

      Object[] objectArray3 = objectArray2;

      var10 = a ^ var10;
      long xorValue3 = var10 ^ 32088023511827L;
      if (objectArray3 == null) {
         objectArray3 = ArrayUtils.EMPTY_OBJECT_ARRAY;
      }

      Constructor matchingAccessibleConstructor = getMatchingAccessibleConstructor(javaType3, xorValue3, classArray2);
      if (null == matchingAccessibleConstructor) {
         throw new NoSuchMethodException("No such accessible constructor on object: " + javaType3.getName());
      }

      return matchingAccessibleConstructor.newInstance(objectArray3);
   }

   public static Object invokeExactConstructor(Class javaType4, Object var1, long var2) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException, InstantiationException {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue4 = var7 ^ 7745122005051L;

      return method_51a8cb13245e(xorValue4, javaType4, new Object[]{var1});
   }

   public static Object method_51a8cb13245e(long var0, Class javaType5, Object[] objectArray4) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException, InstantiationException {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue5 = var7 ^ 35620070141510L;
      int length2 = objectArray4.length;
      Class[] classArray3 = new Class[length2];
      int var16 = 0;

      while (var16 < length2) {
         if (var7 > 0L) {
            classArray3[var16] = objectArray4[var16].getClass();
            var16++;
         }
      }

      return method_55948a27a8b6(javaType5, xorValue5, objectArray4, classArray3);
   }

   public static Object method_55948a27a8b6(Class javaType6, long var1, Object[] objectArray5, Class[] classArray4) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException, InstantiationException {
      long var11 = var1;
      Object[] objectArray6 = objectArray5;

      var11 = a ^ var11;
      long xorValue6 = var11 ^ 105936893583096L;
      if (objectArray6 == null) {
         objectArray6 = ArrayUtils.EMPTY_OBJECT_ARRAY;
      }

      Constructor constructor2 = method_812c25f9a194(javaType6, xorValue6, classArray4);
      if (null == constructor2) {
         throw new NoSuchMethodException("No such accessible constructor on object: " + javaType6.getName());
      }

      return constructor2.newInstance(objectArray6);
   }

   public static Constructor method_6d0b665c9280(Class javaType7, long var1, Class javaType8) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue7 = var8 ^ 43218567629735L;

      return method_812c25f9a194(javaType7, xorValue7, new Class[]{javaType8});
   }

   public static Constructor method_812c25f9a194(Class javaType9, long var1, Class[] classArray5) {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue8 = var7 ^ 69300016065653L;

      try {
         return getAccessibleConstructor(javaType9.getConstructor(classArray5), xorValue8);
      } catch (NoSuchMethodException noSuchMethodException) {
         return null;
      }
   }

   public static Constructor getAccessibleConstructor(Constructor constructor3, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue9 = var7 ^ 52330970270384L;

      return MemberUtils.isAccessible((Member)((java.lang.Object) constructor3), xorValue9) && Modifier.isPublic(constructor3.getDeclaringClass().getModifiers())
      ? constructor3
      : null;
   }

   public static Constructor getMatchingAccessibleConstructor(Class javaType10, long var1, Class[] classArray6) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue10 = var9 ^ 94658284049440L;
      long xorValue11 = var9 ^ 132877107596560L;
      long xorValue12 = var9 ^ 105097166521461L;
      long xorValue13 = var9 ^ 120629877918351L;

      try {
         Constructor constructor4 = javaType10.getConstructor(classArray6);

         MemberUtils.setAccessibleWorkaround((AccessibleObject)constructor4, xorValue12);
         return constructor4;
      } catch (NoSuchMethodException noSuchMethodException2) {
         Constructor matchingAccessibleConstructor2 = null;
         Constructor[] constructors = javaType10.getConstructors();
         int var22 = 0;

         while (true) {
            {
               Constructor constructor5;
               if (var22 < constructors.length) {
                  Class[] parameterTypes = constructors[var22].getParameterTypes();
                  Object[] objectArray7 = new Object[]{null, null, null, new Boolean(true)};
                  objectArray7[2] = new Long(xorValue13);
                  objectArray7[1] = parameterTypes;
                  Object[] objectArray8 = objectArray7;
                  objectArray7[0] = classArray6;
                  { if (var9 <= 0L) {
                        Object[] objectArray10 = objectArray8;
                        constructor5 = getAccessibleConstructor((Constructor)objectArray10[0], (Long)objectArray10[1]);
                        Constructor constructor6 = constructor5;

                        continue;
                     }
                     { if (ClassUtils.method_e56a60eec665((Class[])objectArray7[0], (Class[])objectArray7[1], (Long)objectArray7[2], (Boolean)objectArray7[3])) {
                           constructor5 = constructors[var22];
                           Object[] objectArray9 = new Object[]{null, new Long(xorValue10)};
                           objectArray8 = objectArray9;
                           objectArray9[0] = constructor5;
                           Object[] objectArray10 = objectArray8;
                           constructor5 = getAccessibleConstructor((Constructor)objectArray10[0], (Long)objectArray10[1]);
                           Constructor constructor6 = constructor5;

                           if (constructor6 != null) {
                              MemberUtils.setAccessibleWorkaround((AccessibleObject)constructor6, xorValue12);
                              Constructor constructor7 = matchingAccessibleConstructor2;

                              if (matchingAccessibleConstructor2 != null) {
                                 final java.lang.Class[] parameterTypes2 = constructor6.getParameterTypes();
                                 final java.lang.Class[] parameterTypes3 = matchingAccessibleConstructor2.getParameterTypes();
                                 if (!(MemberUtils.compareParameterTypes(parameterTypes2, parameterTypes3, xorValue11, classArray6) >= 0)) {
                                    constructor7 = constructor6;
                                    matchingAccessibleConstructor2 = constructor7;
                                 }
                              } else {
                                 constructor7 = constructor6;
                                 matchingAccessibleConstructor2 = constructor7;
                              }
                           }
                        } } }
               } else {
                  constructor5 = matchingAccessibleConstructor2;
                  if (var9 > 0L) {
                     return matchingAccessibleConstructor2;
                  }

                  Constructor constructor6 = constructor5;

                  continue;
               }
            }

            var22++;
         }
      }
   }

   private static Exception a(Exception exception) {
      return exception;
   }
}
