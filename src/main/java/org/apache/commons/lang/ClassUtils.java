package org.apache.commons.lang;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import me.frep.vulcan.spigot.RuntimeSymbolResolver;
import org.apache.commons.lang.text.StrBuilder;

public class ClassUtils {
   public static final char PACKAGE_SEPARATOR_CHAR = '.';
   public static final String PACKAGE_SEPARATOR = String.valueOf('.');
   public static final char INNER_CLASS_SEPARATOR_CHAR = '$';
   public static final String INNER_CLASS_SEPARATOR = String.valueOf('$');
   private static final Map primitiveWrapperMap = new HashMap();
   private static final Map wrapperPrimitiveMap;
   private static final Map abbreviationMap;
   private static final Map reverseAbbreviationMap;
   // $VF: synthetic field
   static Class Vulcan_X;
   // $VF: synthetic field
   static Class Vulcan_b;
   // $VF: synthetic field
   static Class Vulcan_I;
   // $VF: synthetic field
   static Class Vulcan_w;
   // $VF: synthetic field
   static Class Vulcan_o;
   // $VF: synthetic field
   static Class Vulcan_q;
   // $VF: synthetic field
   static Class Vulcan_d;
   // $VF: synthetic field
   static Class Vulcan_f;
   // $VF: synthetic field
   static Class Vulcan_j;
   private static final long a = 18586035925217L;

   private static void addAbbreviation(String var0, String var1) {
      abbreviationMap.put(var0, var1);
      reverseAbbreviationMap.put(var1, var0);
   }

   public static String method_4b1110755280(Object var0, long var1, String var3) {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue = var7 ^ 130750375658453L;
      if (var0 == null) {
         return var3;
      }

      return method_56ecbb28e387((Class)var0.getClass(), xorValue);
   }

   public static String method_56ecbb28e387(Class javaType, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue2 = var6 ^ 50916500532412L;
      if (javaType == null) {
         return "";
      }

      return getShortClassName(xorValue2, javaType.getName());
   }

   public static String getShortClassName(long var0, String var2) {
      long var7 = var0;
      String var6 = var2;
      var7 = a ^ var7;
      long xorValue3 = var7 ^ 41877532494470L;
      byte var11 = 102;
      if (var6.length() == 0) {
         return "";
      }

      char var18;

      StrBuilder strBuilder = new StrBuilder();
      if (var6.startsWith("[")) {
         while (var6.charAt(0) == '[') {
            var6 = var6.substring(1);

            final java.lang.String var16Arg1 = "[]";
            strBuilder.method_3b70779378b4(xorValue3, "[]");
         }
         var18 = var6.charAt(0);
         byte var10001 = var11;
         if (var7 >= 0L) {
            var10001 = 76;
         }
         if (var18 == var10001) {
            var18 = var6.charAt(var6.length() - 1);
            if (!(var7 < 0L)) {
               if (var18 == ';') {
                  var6 = var6.substring(1, var6.length() - 1);
               }
               var18 = (char)(reverseAbbreviationMap.containsKey(var6) ? 1 : 0);
            }
         } else {
            var18 = (char)(reverseAbbreviationMap.containsKey(var6) ? 1 : 0);
         }
      } else {
         var18 = (char)(reverseAbbreviationMap.containsKey(var6) ? 1 : 0);
      }

      if (var18 != 0) {
         var6 = (String)reverseAbbreviationMap.get(var6);
      }

      int var13 = var6.lastIndexOf(46);
      int var14 = var6.indexOf(36, var13 == -1 ? 0 : var13 + 1);
      String var15 = var6.substring(var13 + 1);
      if (var14 != -1) {
         var15 = var15.replace('$', '.');
      }

      return var15 + strBuilder;
   }

   public static String getPackageName(Object var0, String packageName, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue4 = var7 ^ 72251819517354L;
      if (var0 == null) {
         return packageName;
      }

      return method_5c0c232f1134(xorValue4, (Class)var0.getClass());
   }

   public static String method_5c0c232f1134(long var0, Class javaType2) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue5 = var7 ^ 101086975036635L;

      return method_85dbb480f2ba(javaType2.getName(), xorValue5);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static String method_85dbb480f2ba(String var0, long var1) {
      java.lang.String var12;
      String var8 = var0;
      long var6 = var1;
      var6 = a ^ var6;
      byte var9 = 102;
      if (var8 != null) {
         int var10000 = var8.length();
         byte var10001 = var9;
         if (var6 > 0L) {
            if (var10000 == 0) {
               return "";
            }

            var10000 = var8.charAt(0);
            var10001 = 91;
         }

         while (true) {
            if (var6 < 0L) {
               if (var10000 == var10001 && var8.charAt(var8.length() - 1) == ';') {
                  var8 = var8.substring(1);
               }

               var12 = var8;
               break;
            }

            if (var10000 != var10001) {
               var10000 = var8.charAt(0);
               byte var13 = var9;

               var13 = 76;

               if (var10000 == var13 && var8.charAt(var8.length() - 1) == ';') {
                  var8 = var8.substring(1);
               }

               var12 = var8;
               break;
            }

            var12 = var8.substring(1);
            if (var6 <= 0L) {
               break;
            }

            var8 = var12;
            var10000 = var8.charAt(0);
            var10001 = 91;
         }

         var10000 = var12.lastIndexOf(46);

         int var10 = var10000;
         return var10 == -1 ? "" : var8.substring(0, var10);
      }

      return "";
   }

   public static List getAllSuperclasses(long var0, Class javaType3) {
      long var6 = var0;

      var6 = a ^ var6;
      if (javaType3 == null) {
         return null;
      }

      ArrayList allSuperclasses = new ArrayList();
      Class superclass = javaType3.getSuperclass();

      while (true) {
         while (superclass == null) {
            if (var6 > 0L) {
               return allSuperclasses;
            }
         }

         allSuperclasses.add(superclass);
         superclass = superclass.getSuperclass();
      }
   }

   public static List method_a16f4a9302db(Class javaType4, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue6 = var7 ^ 106524530445917L;
      if (javaType4 == null) {
         return null;
      }

      ArrayList arrayList = new ArrayList();

      getAllInterfaces(xorValue6, javaType4, (List)arrayList);
      return arrayList;
   }

   private static void getAllInterfaces(long var0, Class javaType5, List list) {
      long var7 = var0;
      Class javaType6 = javaType5;

      var7 = a ^ var7;
      long xorValue7 = var7 ^ 18586035925217L;
      byte var13 = 0;

      while (javaType6 != null) {
         boolean advanceEntryIteration = false;

         Class[] interfaces = javaType6.getInterfaces();
         int var15 = 0;

         while (true) {
            int var10000 = var15;
            int var10001 = interfaces.length;

            do {
               if (var10000 < var10001) {
                  var10000 = (list.contains(interfaces[var15]) ? 1 : 0);
               } else {
                  javaType6 = javaType6.getSuperclass();
                  var10000 = var13;
                  if (var7 > 0L) { advanceEntryIteration = true; break; }
               }

               var10001 = var13;
            } while (var7 < 0L);
            if (advanceEntryIteration) { break; }

            if (var10000 == 0) {
               list.add(interfaces[var15]);

               getAllInterfaces(xorValue7, interfaces[var15], list);
            }

            var15++;
         }
         if (advanceEntryIteration) { continue; }
      }
   }

   public static List convertClassNamesToClasses(long var0, List list2) {
      long var6 = var0;

      var6 = a ^ var6;
      if (list2 == null) {
         return null;
      }

      ArrayList arrayList2 = new ArrayList(list2.size());

      for (String className2 : ((java.lang.Iterable<String>) (java.lang.Iterable<?>) list2)) {
         try {
            if (var6 > 0L) {
               arrayList2.add(Class.forName(RuntimeSymbolResolver.a(className2)));
            }
         } catch (Exception exception) {
            arrayList2.add(null);
         }
      }

      return arrayList2;
   }

   public static List convertClassesToClassNames(long var0, List list3) {
      long var7 = var0;

      var7 = a ^ var7;

      if (list3 == null) {
         return null;
      }

      ArrayList arrayList3 = new ArrayList(list3.size());
      Iterator iterator2 = list3.iterator();

      while (true) {
         Object var10000;
         if (iterator2.hasNext()) {
            var10000 = iterator2.next();
         } else {
            var10000 = arrayList3;
            if (var7 > 0L) {
               return arrayList3;
            }
         }

         Class javaType7 = (Class)var10000;
         if (var7 >= 0L) {
            if (javaType7 != null) {
               arrayList3.add(javaType7.getName());
               continue;
            }

            arrayList3.add(null);
         }
      }
   }

   public static boolean method_82a5bfdfb18d(Class[] classArray, long var1, Class[] classArray2) {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue8 = var7 ^ 20588312603221L;

      final boolean var10005Arg3 = false;
      java.lang.Long var10005Arg2 = new Long(xorValue8);

      return method_e56a60eec665(classArray, classArray2, var10005Arg2, var10005Arg3);
   }

   public static boolean method_e56a60eec665(Class[] classArray3, Class[] classArray4, long var2, boolean var4) {
      Class[] classArray5 = classArray3;
      Class[] classArray6 = classArray4;
      long var10 = var2;

      var10 = a ^ var10;
      long xorValue9 = var10 ^ 137222287363259L;
      long xorValue10 = var10 ^ 137640784301640L;

      if (!ArrayUtils.method_2d895a9724b9((Object[])classArray5, (Object[])classArray6, xorValue10)) {
         return false;
      }

      Class[] classArray7 = classArray5;
      if (var10 > 0L) {
         if (classArray5 == null) {
            classArray5 = ArrayUtils.EMPTY_CLASS_ARRAY;
         }

         classArray7 = classArray6;
      }

      if (classArray7 == null) {
         classArray6 = ArrayUtils.EMPTY_CLASS_ARRAY;
      }

      for (int var18 = 0; var18 < classArray5.length || var10 <= 0L; var18++) {
         Class javaType8 = classArray5[var18];
         Class javaType9 = classArray6[var18];

         java.lang.Boolean var10005Arg2_ = null;

         var10005Arg2_ = new Boolean(var4);

         boolean assignable = isAssignable(javaType8, javaType9, var10005Arg2_, xorValue9);

         if (!assignable) {
            return false;
         }
      }

      return true;
   }

   public static boolean method_c40299a5ea67(Class javaType10, Class javaType11, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue11 = var9 ^ 49936509101396L;

      java.lang.Boolean var10005Arg2__ = new Boolean(false);

      return isAssignable(javaType10, javaType11, var10005Arg2__, xorValue11);
   }

   public static boolean isAssignable(Class javaType12, Class javaType13, boolean var2, long var3) {
      Class javaType14 = javaType12;

      long var10 = var3;
      var10 = a ^ var10;
      long xorValue12 = var10 ^ 99047771578740L;
      if (javaType13 == null) {
         return false;
      }

      if (javaType14 == null) {
         return !javaType13.isPrimitive();
      }

      if (var2) {
         if (javaType14.isPrimitive() && !javaType13.isPrimitive()) {
            javaType14 = primitiveToWrapper(xorValue12, javaType14);
            if (javaType14 == null) {
               return false;
            }
         }

         if (javaType13.isPrimitive() && !javaType14.isPrimitive()) {
            javaType14 = wrapperToPrimitive(javaType14);
            if (javaType14 == null) {
               return false;
            }
         }
      }

      if (javaType14.equals(javaType13)) {
         return true;
      }

      if (javaType14.isPrimitive()) { if (!javaType13.isPrimitive()) {
            return false;
         }
         if (int.class.equals(javaType14)) {
            return long.class.equals(javaType13) || float.class.equals(javaType13) || double.class.equals(javaType13);
         }
         if (long.class.equals(javaType14)) {
            return float.class.equals(javaType13) || double.class.equals(javaType13);
         }
         if (boolean.class.equals(javaType14) || double.class.equals(javaType14)) {
            return false;
         }
         if (float.class.equals(javaType14)) {
            return double.class.equals(javaType13);
         }
         if (char.class.equals(javaType14) || short.class.equals(javaType14)) {
            return int.class.equals(javaType13) || long.class.equals(javaType13) || float.class.equals(javaType13) || double.class.equals(javaType13);
         }

         return !byte.class.equals(javaType14)
         ? false
         : short.class.equals(javaType13) || int.class.equals(javaType13) || long.class.equals(javaType13) || float.class.equals(javaType13) || double.class.equals(javaType13);
      }

      return javaType13.isAssignableFrom(javaType14);
   }

   public static Class primitiveToWrapper(long var0, Class javaType15) {
      Class javaType16 = javaType15;
      if (javaType15 != null && javaType15.isPrimitive()) {
         javaType16 = (Class)primitiveWrapperMap.get(javaType15);
      }

      return javaType16;
   }

   public static Class[] primitivesToWrappers(long var0, Class[] classArray8) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue13 = var6 ^ 130494298202150L;
      byte var11 = 102;
      Class[] classArray9 = classArray8;
      if (var6 >= 0L) {
         if (classArray8.length == 0) {
            return classArray8;
         }

         classArray9 = new Class[classArray8.length];
      }

      Class[] classArray10 = classArray9;

      for (int var13 = 0; var13 < classArray8.length; var13++) {
         int var10001 = var11;
         if (var6 > 0L) {
            var10001 = var13;
         }

         final java.lang.Class javaType17 = classArray8[var13];
         classArray10[var10001] = primitiveToWrapper(xorValue13, javaType17);
      }

      return classArray10;
   }

   public static Class wrapperToPrimitive(Class javaType18) {
      return (Class)wrapperPrimitiveMap.get(javaType18);
   }

   public static Class[] wrappersToPrimitives(long var0, Class[] classArray11) {
      long var6 = var0;

      var6 = a ^ var6;
      byte var9 = 102;
      if (classArray11 == null) {
         return null;
      }

      Class[] classArray12 = classArray11;
      if (var6 > 0L) {
         if (classArray11.length == 0) {
            return classArray11;
         }

         classArray12 = new Class[classArray11.length];
      }

      Class[] classArray13 = classArray12;

      for (int var11 = 0; var11 < classArray11.length; var11++) {
         int var10001 = var9;
         if (var6 > 0L) {
            var10001 = var11;
         }

         final java.lang.Class javaType19 = classArray11[var11];
         classArray13[var10001] = wrapperToPrimitive(javaType19);
      }

      return classArray13;
   }

   public static boolean isInnerClass(Class javaType20, long var1) {
      return javaType20 == null ? false : javaType20.getName().indexOf(36) >= 0;
   }

   public static Class method_5c6818c5d845(ClassLoader classLoader, long var1, String var3, boolean var4) throws ClassNotFoundException {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue14 = var9 ^ 32766397927313L;
      long xorValue15 = var9 ^ 18586035925217L;

      try {
         Class javaType21;
         if (abbreviationMap.containsKey(var3)) {
            String className3 = "[" + abbreviationMap.get(var3);
            javaType21 = Class.forName(RuntimeSymbolResolver.a(className3), var4, classLoader).getComponentType();
            if (var9 >= 0L) {
               return javaType21;
            }
         } else {
            javaType21 = Class.forName(RuntimeSymbolResolver.a(toCanonicalName(xorValue14, var3)), var4, classLoader);
         }

         return javaType21;
      } catch (ClassNotFoundException classNotFoundException) {
         int var19 = var3.lastIndexOf(46);
         if (var19 != -1) {
            try {
               java.lang.Long var10005Arg1___ = null;
               final java.lang.String var10005Arg2___ = var3.substring(0, var19) + '$' + var3.substring(var19 + 1);

               var10005Arg1___ = new Long(xorValue15);

               return method_5c6818c5d845(classLoader, var10005Arg1___, var10005Arg2___, var4);
            } catch (ClassNotFoundException classNotFoundException2) {
            }
         }

         throw classNotFoundException;
      }
   }

   public static Class getClass(ClassLoader classLoader2, long var1, String var3) throws ClassNotFoundException {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue16 = var8 ^ 23551795148685L;

      final boolean var10005Arg3____ = true;
      java.lang.Long var10005Arg1____ = new Long(xorValue16);

      return method_5c6818c5d845(classLoader2, var10005Arg1____, var3, var10005Arg3____);
   }

   public static Class method_f5d6e9345e4e(String var0, long var1) throws ClassNotFoundException {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue17 = var6 ^ 12121268213628L;

      java.lang.Boolean var10004Arg1 = new Boolean(true);

      return method_fb486e9b7d27(var0, var10004Arg1, xorValue17);
   }

   public static Class method_fb486e9b7d27(String var0, boolean var1, long var2) throws ClassNotFoundException {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue18 = var9 ^ 1666530596328L;

      ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
      ClassLoader classLoader3;
      if (contextClassLoader == null) {
         Class javaType22;
         if (Vulcan_j == null) {
            javaType22 = Vulcan_j = method_940347bf62ac("ac.vulcan.anticheat.Vulcan_I");
         } else {
            javaType22 = Vulcan_j;
         }

         classLoader3 = javaType22.getClassLoader();
      } else {
         classLoader3 = contextClassLoader;
      }

      ClassLoader classLoader4 = classLoader3;

      java.lang.Long var10005Arg1_____ = new Long(xorValue18);

      return method_5c6818c5d845(classLoader4, var10005Arg1_____, var0, var1);
   }

   public static Method getPublicMethod(Class owner, String methodName, Class[] parameterTypes, long var3) throws NoSuchMethodException {
      long var11 = var3;
      var11 = a ^ var11;
      long xorValue19 = var11 ^ 58440729783937L;
      long xorValue20 = var11 ^ 126457064687274L;
      long xorValue21 = var11 ^ 95147928826246L;

      Method method2 = owner.getMethod(RuntimeSymbolResolver.b(methodName, owner, parameterTypes), parameterTypes);
      if (Modifier.isPublic(method2.getDeclaringClass().getModifiers())) {
         return method2;
      }

      ArrayList arrayList4 = new ArrayList();

      arrayList4.addAll(method_a16f4a9302db(owner, xorValue20));

      arrayList4.addAll(getAllSuperclasses(xorValue19, owner));

      for (Class owner2 : ((java.lang.Iterable<Class>) (java.lang.Iterable<?>) arrayList4)) {
         if (Modifier.isPublic(owner2.getModifiers())) {
            Method method3;
            try {
               method3 = owner2.getMethod(RuntimeSymbolResolver.b(methodName, owner2, parameterTypes), parameterTypes);
            } catch (NoSuchMethodException noSuchMethodException) {
               continue;
            }

            if (Modifier.isPublic(method3.getDeclaringClass().getModifiers())) {
               return method3;
            }
         }
      }

      StringBuffer stringBuffer = new StringBuffer().append("Can't find a public method for ").append(methodName).append(" ");

      throw new NoSuchMethodException(stringBuffer.append(ArrayUtils.toString(xorValue21, ((java.lang.Object) parameterTypes))).toString());
   }

   private static String toCanonicalName(long var0, String var2) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue22 = var7 ^ 126322945262880L;
      long xorValue23 = var7 ^ 63110010912368L;

      String var22 = StringUtils.deleteWhitespace(xorValue23, var2);

      if (var22 == null) {
         throw new NullArgumentException("className");
      }

      if (var22.endsWith("[]")) {
         StrBuilder strBuilder = new StrBuilder();

         while (var22.endsWith("[]")) {
            var22 = var22.substring(0, var22.length() - 2);

            final java.lang.String var17Arg1 = "[";
            strBuilder.method_3b70779378b4(xorValue22, "[");
         }

         String var15 = (String)abbreviationMap.get(var22);
         if (var7 > 0L) {
            if (var15 == null) {
               final java.lang.String var19Arg1 = "L";
               StrBuilder strBuilder2 = strBuilder.method_3b70779378b4(xorValue22, "L");

               strBuilder2 = strBuilder2.method_3b70779378b4(xorValue22, var22);

               final java.lang.String var21Arg1 = ";";
               strBuilder2.method_3b70779378b4(xorValue22, ";");
            } else {
               strBuilder.method_3b70779378b4(xorValue22, var15);
            }
         }

         var22 = strBuilder.toString();
      }

      return var22;
   }

   public static Class[] toClass(long var0, Object[] objectArray) {
      long var6 = var0;

      var6 = a ^ var6;
      byte var9 = 102;
      if (objectArray == null) {
         return null;
      }

      if (objectArray.length == 0) {
         return ArrayUtils.EMPTY_CLASS_ARRAY;
      }

      Class[] classArray14 = new Class[objectArray.length];

      for (int var11 = 0; var11 < objectArray.length || var6 < 0L; var11++) {
         int var10001 = var9;
         if (var6 >= 0L) {
            var10001 = var11;
         }

         classArray14[var10001] = objectArray[var11] == null ? null : objectArray[var11].getClass();
      }

      return classArray14;
   }

   public static String method_2c90a9705c7a(long var0, Object var2, String var3) {
      long var9 = var0;

      var9 = a ^ var9;
      long xorValue24 = var9 ^ 53846321334009L;
      if (var2 == null) {
         return var3;
      }

      return method_168e1092040d(var2.getClass().getName(), xorValue24);
   }

   public static String getShortCanonicalName(long var0, Class javaType23) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue25 = var6 ^ 118629671540333L;

      return method_168e1092040d(javaType23.getName(), xorValue25);
   }

   public static String method_168e1092040d(String var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue26 = var6 ^ 93636807837930L;
      long xorValue27 = var6 ^ 43723847550271L;

      return getShortClassName(xorValue27, getCanonicalName(xorValue26, var0));
   }

   public static String method_6df9ca90fa03(Object var0, String var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue28 = var9 ^ 39369091305687L;
      if (var0 == null) {
         return var1;
      }

      return getPackageCanonicalName(var0.getClass().getName(), xorValue28);
   }

   public static String method_5e307b91b2df(Class javaType24, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue29 = var6 ^ 94796110975132L;
      if (javaType24 == null) {
         return "";
      }

      return getPackageCanonicalName(javaType24.getName(), xorValue29);
   }

   public static String getPackageCanonicalName(String var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue30 = var6 ^ 59923643028187L;
      long xorValue31 = var6 ^ 30504936896587L;

      return method_85dbb480f2ba(getCanonicalName(xorValue30, var0), xorValue31);
   }

   private static String getCanonicalName(long var0, String var2) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue32 = var6 ^ 93439626528595L;
      long xorValue33 = var6 ^ 34624687373315L;

      String canonicalName = StringUtils.deleteWhitespace(xorValue33, var2);

      if (canonicalName == null) {
         return null;
      }

      int var14 = 0;

      {
         int var21;
         {
            while (true) {
               String var10000;
               if (canonicalName.startsWith("[")) {
                  var14++;
                  var10000 = canonicalName.substring(1);
                  if (var6 >= 0L) {
                     canonicalName = var10000;
                     continue;
                  }
               } else {
                  var21 = var14;
                  if (var6 <= 0L) {
                     break;
                  }

                  if (var14 < 1) {
                     return canonicalName;
                  }

                  var10000 = canonicalName;
               }

               var21 = (var10000.startsWith("L") ? 1 : 0);
               if (var6 < 0L) {
                  if (var21 > 0) {
                     canonicalName = (String)reverseAbbreviationMap.get(canonicalName.substring(0, 1));
                  }
                  StrBuilder strBuilderContinuation1 = new StrBuilder(canonicalName);
                  int var16Continuation2 = 0;
                  while (var16Continuation2 < var14) {
                  }
                  return strBuilderContinuation1.toString();
               }
               break;
            }

            if (var21 != 0) {
               canonicalName = canonicalName.substring(1, canonicalName.endsWith(";") ? canonicalName.length() - 1 : canonicalName.length());
               if (var6 >= 0L) {
                  StrBuilder strBuilder = new StrBuilder(canonicalName);
                  int var16 = 0;
                  while (var16 < var14) {
                     if (var6 > 0L) {
                        final java.lang.String var18Arg1 = "[]";
                        strBuilder.method_3b70779378b4(xorValue32, "[]");
                        var16++;
                     }
                  }
                  return strBuilder.toString();
               }
            }

            var21 = canonicalName.length();
         }

         if (var21 > 0) {
            canonicalName = (String)reverseAbbreviationMap.get(canonicalName.substring(0, 1));
         }
      }

      StrBuilder strBuilder = new StrBuilder(canonicalName);
      int var16 = 0;

      while (var16 < var14) {
         if (var6 > 0L) {
            final java.lang.String var18Arg1 = "[]";
            strBuilder.method_3b70779378b4(xorValue32, "[]");
            var16++;
         }
      }

      return strBuilder.toString();
   }

   // $VF: synthetic method
   static Class method_940347bf62ac(String className4) {
      try {
         return Class.forName(RuntimeSymbolResolver.a(className4));
      } catch (ClassNotFoundException classNotFoundException3) {
         throw new NoClassDefFoundError(classNotFoundException3.getMessage());
      }
   }

   static {
      Class javaType25;
      if (Vulcan_X == null) {
         javaType25 = Vulcan_X = method_940347bf62ac("java.lang.Boolean");
      } else {
         javaType25 = Vulcan_X;
      }

      primitiveWrapperMap.put(boolean.class, javaType25);
      if (Vulcan_b == null) {
         javaType25 = Vulcan_b = method_940347bf62ac("java.lang.Byte");
      } else {
         javaType25 = Vulcan_b;
      }

      primitiveWrapperMap.put(byte.class, javaType25);
      if (Vulcan_I == null) {
         javaType25 = Vulcan_I = method_940347bf62ac("java.lang.Character");
      } else {
         javaType25 = Vulcan_I;
      }

      primitiveWrapperMap.put(char.class, javaType25);
      if (Vulcan_w == null) {
         javaType25 = Vulcan_w = method_940347bf62ac("java.lang.Short");
      } else {
         javaType25 = Vulcan_w;
      }

      primitiveWrapperMap.put(short.class, javaType25);
      if (Vulcan_o == null) {
         javaType25 = Vulcan_o = method_940347bf62ac("java.lang.Integer");
      } else {
         javaType25 = Vulcan_o;
      }

      primitiveWrapperMap.put(int.class, javaType25);
      if (Vulcan_q == null) {
         javaType25 = Vulcan_q = method_940347bf62ac("java.lang.Long");
      } else {
         javaType25 = Vulcan_q;
      }

      primitiveWrapperMap.put(long.class, javaType25);
      if (Vulcan_d == null) {
         javaType25 = Vulcan_d = method_940347bf62ac("java.lang.Double");
      } else {
         javaType25 = Vulcan_d;
      }

      primitiveWrapperMap.put(double.class, javaType25);
      if (Vulcan_f == null) {
         javaType25 = Vulcan_f = method_940347bf62ac("java.lang.Float");
      } else {
         javaType25 = Vulcan_f;
      }

      primitiveWrapperMap.put(float.class, javaType25);
      primitiveWrapperMap.put(void.class, void.class);
      wrapperPrimitiveMap = new HashMap();

      for (Class javaType26 : ((java.lang.Iterable<Class>) (java.lang.Iterable<?>) primitiveWrapperMap.keySet())) {
         Class javaType27 = (Class)primitiveWrapperMap.get(javaType26);
         if (!javaType26.equals(javaType27)) {
            wrapperPrimitiveMap.put(javaType27, javaType26);
         }
      }

      abbreviationMap = new HashMap();
      reverseAbbreviationMap = new HashMap();

      addAbbreviation("int", "I");

      addAbbreviation("boolean", "Z");

      addAbbreviation("float", "F");

      addAbbreviation("long", "J");

      addAbbreviation("short", "S");

      addAbbreviation("byte", "B");

      addAbbreviation("double", "D");

      addAbbreviation("char", "C");
   }

   private static Exception a(Exception exception2) {
      return exception2;
   }
}
