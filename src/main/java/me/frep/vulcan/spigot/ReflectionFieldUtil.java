package me.frep.vulcan.spigot;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ReflectionFieldUtil {
   private static final long a = 138789329505127L;

   public static boolean isClassPresent(long var0, String var2) {
      return getClass(var2) != null;
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_83e54afeab87(long var0, String var2) {
      return isClassPresent(var0, var2);
   }

   public static boolean hasMethod(short var0, @NotNull Class javaType, String var2, int var3, int var4, Class[] classArray) {
      long xorValue = (((long)var0 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ a) ^ 14739563078109L;
      return getMethod(javaType, var2, xorValue, classArray) != null;
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_bc34fbf15c3c(short var0, @NotNull Class javaType, String var2, int var3, int var4, Class[] classArray) {
      return hasMethod(var0, javaType, var2, var3, var4, classArray);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Nullable
   public static Method getMethod(@NotNull Class superclass, @NotNull String methodName, long xorValue2, Class[] parameterTypes) {
      xorValue2 = a ^ xorValue2;
      String var5 = "P0Xptb";

      try {
         return superclass.getMethod(RuntimeSymbolResolver.b(methodName, superclass, parameterTypes), parameterTypes);
      } catch (NoSuchMethodException noSuchMethodException) {
         while (true) {
            Class owner = superclass;
            String methodName2 = var5;
            if (xorValue2 >= 0L) {
               if (superclass == null) {
                  return null;
               }

               owner = superclass;
               methodName2 = methodName;
            }

            try {
               return owner.getDeclaredMethod(RuntimeSymbolResolver.b(methodName2, owner, parameterTypes), parameterTypes);
            } catch (NoSuchMethodException noSuchMethodException2) {
               superclass = superclass.getSuperclass();
            }
         }
      }
   }

   @Nullable
   public static Class getClass(String className) {
      try {
         return Class.forName(RuntimeSymbolResolver.a(className));
      } catch (ClassNotFoundException classNotFoundException) {
         return null;
      }
   }

   public static Field findFieldByTypeNames(Class javaType2, String[] stringArray, long var2) throws java.lang.NoSuchFieldException {
      long var7 = var2;
      var7 = a ^ var7;

      String var11 = "P0Xptb";
      int length2 = stringArray.length;
      int var14 = 0;

      while (var14 < length2) {
         boolean advanceFieldIteration = false;

         String var10000 = stringArray[var14];

         while (true) {
            String var15 = var10000;
            Field[] declaredFields = javaType2.getDeclaredFields();
            int length3 = declaredFields.length;
            byte var23 = 0;

            while (true) {
               int var18 = var23;

               while (var18 < length3) {
                  Field field2 = declaredFields[var18];
                  String simpleName = field2.getType().getSimpleName();
                  if (var7 > 0L) {
                     var23 = (byte)(var15.equals(simpleName) ? 1 : 0);

                     if (var23 != 0) {
                        field2.setAccessible(true);
                        return field2;
                     }

                     var18++;
                  }
               }

               var14++;
               var10000 = var11;
               if (var7 > 0L) { advanceFieldIteration = true; break; }
               break;
            }
            if (advanceFieldIteration) { break; }
         }
         if (advanceFieldIteration) { continue; }
      }

      String var10002 = "";

      throw new NoSuchFieldException(
         (var10002 + "Could not find field in class " + javaType2.getName() + " with names " + Arrays.toString(stringArray))
      );
   }

   // Legacy entry retained for reflective and external callers.
   public static Field method_7bc54a112bec(Class javaType2, String[] stringArray, long var2) throws java.lang.NoSuchFieldException {
      return findFieldByTypeNames(javaType2, stringArray, var2);
   }

   public static Field findFieldByAssignableType(Class javaType3, long var1, Class javaType4) throws java.lang.NoSuchFieldException {
      long var7 = var1;

      var7 = a ^ var7;
      Field[] declaredFields = javaType3.getDeclaredFields();

      for (Field field3 : declaredFields) {
         Class type = field3.getType();
         if (var7 > 0L && javaType4.isAssignableFrom(type)) {
            field3.setAccessible(true);
            return field3;
         }
      }

      String var10002 = "";

      throw new NoSuchFieldException(
         (var10002 + "Could not find field in class " + javaType3.getName() + " with type " + javaType4.getName())
      );
   }

   // Legacy entry retained for reflective and external callers.
   public static Field method_eaff471858c3(Class javaType3, long var1, Class javaType4) throws java.lang.NoSuchFieldException {
      return findFieldByAssignableType(javaType3, var1, javaType4);
   }

   public static Object findNonNullFieldValue(long var0, Object var2, Class javaType5) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException {
      long var9 = var0;

      var9 = a ^ var9;
      Class javaType6 = var2.getClass();
      Field[] declaredFields = javaType6.getDeclaredFields();

      for (Field field4 : declaredFields) {
         Class type = field4.getType();
         if (javaType5.isAssignableFrom(type)) {
            field4.setAccessible(true);
            Object var18 = field4.get(var2);
            if (var9 >= 0L && var18 != null) {
               return var18;
            }
         }
      }

      String var10002 = "";

      throw new NoSuchFieldException(
         (var10002 + "Could not find non-null field in class " + javaType6.getName() + " with type " + javaType5.getName())
      );
   }

   // Legacy entry retained for reflective and external callers.
   public static Object method_7a4bbefc92d3(long var0, Object var2, Class javaType5) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException {
      return findNonNullFieldValue(var0, var2, javaType5);
   }

   private ReflectionFieldUtil() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   private static Exception a(Exception exception2) {
      return exception2;
   }
}
