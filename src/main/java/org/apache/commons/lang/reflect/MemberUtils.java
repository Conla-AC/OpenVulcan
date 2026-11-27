package org.apache.commons.lang.reflect;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import me.frep.vulcan.spigot.PermutedKeyState;
import me.frep.vulcan.spigot.RuntimeSymbolResolver;
import org.apache.commons.lang.ArrayUtils;
import org.apache.commons.lang.ClassUtils;
import org.apache.commons.lang.SystemUtils;

abstract class MemberUtils {
   private static final int ACCESS_TEST = 7;
   private static final Method IS_SYNTHETIC;
   private static final Class[] ORDERED_PRIMITIVE_TYPES;
   // $VF: synthetic field
   static Class Vulcan_W;
   private static final long a = PermutedKeyState.createTransform(1233000069055701358L, -7756787633836161652L, null).advanceAndExtract(47625748247815L);

   static void setAccessibleWorkaround(AccessibleObject accessibleObject, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue = var7 ^ 105905281240743L;
      if ((accessibleObject == null || accessibleObject.isAccessible())) { return; }

      Member member = (Member)accessibleObject;
      boolean var10000 = Modifier.isPublic(member.getModifiers());
      if (var7 >= 0L) {
         if (!var10000) {
            return;
         }

         java.lang.Long var10003Arg0 = null;
         final int modifiers = member.getDeclaringClass().getModifiers();
         var10003Arg0 = new Long(xorValue);

         var10000 = isPackageAccess(var10003Arg0, modifiers);
      }

      if (var10000) {
         try {
            accessibleObject.setAccessible(true);
         } catch (SecurityException securityException) {
         }
      }
   }

   static boolean isPackageAccess(long var0, int var2) {
      long var7 = var0;

      var7 = a ^ var7;
      return (var2 & 7) == 0;
   }

   static boolean isAccessible(Member member2, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue2 = var7 ^ 45518874668562L;

      if (member2 != null) {
         boolean var10000 = Modifier.isPublic(member2.getModifiers());
         if (var7 > 0L) {
            if (!var10000) {
               return false;
            }

            var10000 = isSynthetic(xorValue2, member2);
         }

         if (!var10000) {
            return true;
         }
      }

      return false;
   }

   static boolean isSynthetic(long var0, Member member3) {
      long var6 = var0;

      var6 = a ^ var6;
      if (IS_SYNTHETIC != null) {
         try {
            return (Boolean)IS_SYNTHETIC.invoke(member3, null);
         } catch (Exception exception) {
         }
      }

      return false;
   }

   static int compareParameterTypes(Class[] classArray, Class[] classArray2, long var2, Class[] classArray3) {
      long var10 = var2;

      var10 = a ^ var10;
      long xorValue3 = var10 ^ 127838964006700L;

      float totalTransformationCost = getTotalTransformationCost(classArray3, xorValue3, classArray);

      float totalTransformationCost2 = getTotalTransformationCost(classArray3, xorValue3, classArray2);
      return totalTransformationCost < totalTransformationCost2 ? -1 : (totalTransformationCost2 < totalTransformationCost ? 1 : 0);
   }

   private static float getTotalTransformationCost(Class[] classArray4, long var1, Class[] classArray5) {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue4 = var7 ^ 72938223832856L;

      float totalTransformationCost3 = 0.0F;
      int var15 = 0;

      while (var15 < classArray4.length) {
         Class javaType = classArray4[var15];
         Class javaType2 = classArray5[var15];
         if (var7 > 0L) {
            totalTransformationCost3 += getObjectTransformationCost(javaType, javaType2, xorValue4);
            var15++;
         }
      }

      return totalTransformationCost3;
   }

   private static float getObjectTransformationCost(Class javaType3, Class javaType4, long var2) {
      Class javaType5 = javaType3;

      long var9 = var2;
      var9 = a ^ var9;
      long xorValue5 = var9 ^ 57316847913494L;
      long xorValue6 = var9 ^ 14802400924725L;

      if (javaType4.isPrimitive()) {
         return getPrimitivePromotionCost(javaType5, xorValue5, javaType4);
      }

      float objectTransformationCost = 0.0F;

      while (javaType5 != null) {
         if (javaType4.equals(javaType5)) {
            break;
         }

         Class javaType6 = javaType4;
         if (var9 > 0L) {
            if (javaType4.isInterface() && ClassUtils.method_c40299a5ea67(javaType5, javaType4, xorValue6)) {
               objectTransformationCost += 0.25F;

               break;
            }

            objectTransformationCost++;

            javaType6 = javaType5;
         }

         javaType5 = javaType6.getSuperclass();
      }

      if (var9 >= 0L && javaType5 == null) {
         objectTransformationCost += 1.5F;
      }

      return objectTransformationCost;
   }

   private static float getPrimitivePromotionCost(Class javaType7, long var1, Class javaType8) {
      long var9 = var1;

      var9 = a ^ var9;
      float primitivePromotionCost = 0.0F;

      Class javaType9 = javaType7;
      if (!javaType9.isPrimitive()) {
         primitivePromotionCost += 0.1F;

         javaType9 = ClassUtils.wrapperToPrimitive(javaType9);
      }

      int var14 = 0;

      while (true) {
         float var10000;
         if ((javaType9 == javaType8 || !(var14 < ORDERED_PRIMITIVE_TYPES.length))) {
            var10000 = primitivePromotionCost;
            if (var9 >= 0L) {
               return primitivePromotionCost;
            }

            primitivePromotionCost = var10000;

            continue;
         }
         if (javaType9 == ORDERED_PRIMITIVE_TYPES[var14]) {
            var10000 = primitivePromotionCost + 0.1F;
            primitivePromotionCost = var10000;
            if (var9 < 0L) {
               continue;
            }
            if (var14 < ORDERED_PRIMITIVE_TYPES.length - 1) {
               javaType9 = ORDERED_PRIMITIVE_TYPES[var14 + 1];
            }
         }

         var14++;
      }
   }

   // $VF: synthetic method
   static Class method_9459d43f4fa8(String className) {
      try {
         return Class.forName(RuntimeSymbolResolver.a(className));
      } catch (ClassNotFoundException classNotFoundException) {
         throw new NoClassDefFoundError(classNotFoundException.getMessage());
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      // Strings verified from the original initializer; keep business initialization below.
      long xorValue7 = (a ^ 34010009504583L) ^ 87876349242227L;
      String[] decodedStrings = new String[]{"java.lang.reflect.Member", "isSynthetic"};
      Method iS_SYNTHETIC = null;
      java.lang.Long var30Arg0 = null;
      final float var30Arg1 = 1.5F;
      var30Arg0 = new Long(xorValue7);

      if (SystemUtils.method_7790f1e1264b(var30Arg0, var30Arg1)) {
         try {
            Class javaType10;
            if (Vulcan_W == null) {
               final java.lang.String var15Arg0 = decodedStrings[0];
               javaType10 = Vulcan_W = method_9459d43f4fa8(var15Arg0);
            } else {
               javaType10 = Vulcan_W;
            }

            iS_SYNTHETIC = javaType10.getMethod(decodedStrings[1], ArrayUtils.EMPTY_CLASS_ARRAY);
         } catch (Exception exception2) {
         }
      }

      IS_SYNTHETIC = iS_SYNTHETIC;
      ORDERED_PRIMITIVE_TYPES = new Class[]{byte.class, short.class, char.class, int.class, long.class, float.class, double.class};
   }

   private static Exception a(Exception exception3) {
      return exception3;
   }
}
