package org.apache.commons.lang.exception;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;
import me.frep.vulcan.spigot.RuntimeSymbolResolver;
import org.apache.commons.lang.ArrayUtils;
import org.apache.commons.lang.ClassUtils;
import org.apache.commons.lang.NullArgumentException;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.SystemUtils;

public class ExceptionUtils {
   static final String WRAPPED_MARKER = " [wrapped] ";
   private static final Object CAUSE_METHOD_NAMES_LOCK = new Object();
   private static String[] CAUSE_METHOD_NAMES;
   private static final Method THROWABLE_CAUSE_METHOD;
   private static final Method THROWABLE_INITCAUSE_METHOD;
   // $VF: synthetic field
   static Class Vulcan_d;
   private static final long a = 2867989544749L;
   private static final String[] b = new String[]{
      "getException",
      "getCause",
      "getCausedByException",
      "The PrintStream must not be null",
      "target",
      "setCause",
      "detail",
      "getThrowable",
      "getNextException",
      "getSourceException",
      "getNestedException",
      "initCause",
      "at",
      "getLinkedException",
      "getLinkedCause",
      "getRootCause",
      " [wrapped] ",
      "getNested",
      "The List must not be null",
      ": ",
      "getCause",
      "getTargetException",
      "The PrintWriter must not be null",
      " [wrapped] ",
      "java.lang.Throwable",
      "detail",
      "java.lang.Throwable"
   };

   public static void addCauseMethodName(long var0, String var2) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue = var6 ^ 6204655726615L;
      long xorValue2 = var6 ^ 112994866922247L;

      if ((!(StringUtils.isNotEmpty(var2, xorValue)) || isCauseMethodName(var2, xorValue2))) { return; }

      ArrayList causeMethodNameList = getCauseMethodNameList();
      if (causeMethodNameList.add(var2)) {
         synchronized (CAUSE_METHOD_NAMES_LOCK) {
            CAUSE_METHOD_NAMES = toArray((List)causeMethodNameList);
         }
      }
   }

   public static void removeCauseMethodName(String var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue3 = var6 ^ 12865003829441L;

      if (!(StringUtils.isNotEmpty(var0, xorValue3))) { return; }

      ArrayList causeMethodNameList = getCauseMethodNameList();
      if (causeMethodNameList.remove(var0)) {
         synchronized (CAUSE_METHOD_NAMES_LOCK) {
            CAUSE_METHOD_NAMES = toArray((List)causeMethodNameList);
         }
      }
   }

   public static boolean setCause(long var0, Throwable throwable, Throwable throwable2) {
      long var7 = var0;

      var7 = a ^ var7;
      if (throwable == null) {
         throw new NullArgumentException("target");
      }

      Object[] objectArray = new Object[]{throwable2};
      boolean var13 = false;
      if (var7 >= 0L && THROWABLE_INITCAUSE_METHOD != null) {
         try {
            THROWABLE_INITCAUSE_METHOD.invoke(throwable, objectArray);
            var13 = true;
         } catch (IllegalAccessException illegalAccessException) {
         } catch (InvocationTargetException invocationTargetException) {
         }
      }

      try {
         Class javaType = throwable.getClass();
         Class[] classArray = new Class[1];
         Class javaType2;
         if (Vulcan_d == null) {
            javaType2 = Vulcan_d = method_f5d6e9345e4e("java.lang.Throwable");
         } else {
            javaType2 = Vulcan_d;
         }

         classArray[0] = javaType2;

         javaType.getMethod("setCause", classArray).invoke(throwable, objectArray);
         var13 = true;
      } catch (NoSuchMethodException noSuchMethodException) {
      } catch (IllegalAccessException illegalAccessException2) {
      } catch (InvocationTargetException invocationTargetException2) {
      }

      return var13;
   }

   private static String[] toArray(List list) {
      return ((java.lang.String[]) list.toArray(new String[list.size()]));
   }

   private static ArrayList getCauseMethodNameList() {
      synchronized (CAUSE_METHOD_NAMES_LOCK) {
         return new ArrayList<>(Arrays.asList(CAUSE_METHOD_NAMES));
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean isCauseMethodName(String var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue4 = var7 ^ 139816032530828L;

      synchronized (CAUSE_METHOD_NAMES_LOCK){} // $VF: monitorenter

      try {
         final java.lang.String[] causE_METHOD_NAMES = CAUSE_METHOD_NAMES;

         // $VF: monitorexit
         return (ArrayUtils.method_5a08897da6f3((Object[])((java.lang.Object) causE_METHOD_NAMES), ((java.lang.Object) var0), xorValue4) >= 0);
      } finally {
         // $VF: monitorexit
      }
   }

   public static Throwable getCause(Throwable throwable3, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue5 = var6 ^ 104935997576883L;
      synchronized (CAUSE_METHOD_NAMES_LOCK) {
         String[] causE_METHOD_NAMES2 = CAUSE_METHOD_NAMES;

         return method_30cf3db9f963(xorValue5, throwable3, causE_METHOD_NAMES2);
      }
   }

   public static Throwable method_30cf3db9f963(long var0, Throwable throwable4, String[] stringArray) {
      long var9 = var0;

      var9 = a ^ var9;
      long xorValue6 = var9 ^ 46739736465548L;

      if (throwable4 == null) {
         return null;
      }

      Throwable throwable5 = getCauseUsingWellKnownTypes(xorValue6, throwable4);
      if (throwable5 == null) {
         int var15 = 0;

         while (var15 < stringArray.length) {
            String var16 = stringArray[var15];

            if (var16 != null) {
               throwable5 = getCauseUsingMethodName(throwable4, var16);
               if (var9 < 0L) {
                  continue;
               }

               if (throwable5 != null) {
                  break;
               }
            }

            var15++;
         }

         if (var9 < 0L) {
            return throwable5;
         }

         if (throwable5 == null) {
            final java.lang.String var19Arg1 = "detail";
            throwable5 = getCauseUsingFieldName(throwable4, "detail");
         }
      }

      return throwable5;
   }

   public static Throwable getRootCause(long var0, Throwable throwable6) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue7 = var7 ^ 78211926445912L;
      long var9 = (var7 ^ 78211926445912L) >>> 16;
      int var11 = (int)(xorValue7 << 48 >>> 48);

      final int var10005Arg2 = (int)((short)var11);
      java.lang.Long var10005Arg1 = new Long(var9);

      List throwableList = getThrowableList(throwable6, var10005Arg1, var10005Arg2);
      return throwableList.size() < 2 ? null : (Throwable)throwableList.get(throwableList.size() - 1);
   }

   private static Throwable getCauseUsingWellKnownTypes(long var0, Throwable throwable7) {
      long var6 = var0;

      var6 = a ^ var6;
      if (throwable7 instanceof Nestable) {
         return ((Nestable)throwable7).getCause();
      }

      boolean var10000 = throwable7 instanceof SQLException;
      if (var6 > 0L) {
         if (var10000) {
            return ((SQLException)throwable7).getNextException();
         }

         var10000 = throwable7 instanceof InvocationTargetException;
      }

      return var10000 ? ((InvocationTargetException)throwable7).getTargetException() : null;
   }

   private static Throwable getCauseUsingMethodName(Throwable throwable8, String methodName) {
      Method method2 = null;

      try {
         Class owner = throwable8.getClass();
         method2 = owner.getMethod(RuntimeSymbolResolver.b(methodName, owner, null), null);
      } catch (NoSuchMethodException noSuchMethodException2) {
      } catch (SecurityException securityException) {
      }

      if (method2 != null) {
         Class javaType3;
         if (Vulcan_d == null) {
            javaType3 = Vulcan_d = method_f5d6e9345e4e("java.lang.Throwable");
         } else {
            javaType3 = Vulcan_d;
         }

         if (javaType3.isAssignableFrom(method2.getReturnType())) {
            try {
               return (Throwable)method2.invoke(throwable8, ArrayUtils.EMPTY_OBJECT_ARRAY);
            } catch (IllegalAccessException illegalAccessException3) {
            } catch (IllegalArgumentException illegalArgumentException) {
            } catch (InvocationTargetException invocationTargetException3) {
            }
         }
      }

      return null;
   }

   private static Throwable getCauseUsingFieldName(Throwable throwable9, String fieldName) {
      Field field2 = null;

      try {
         Class owner2 = throwable9.getClass();
         field2 = owner2.getField(RuntimeSymbolResolver.c(owner2, fieldName));
      } catch (NoSuchFieldException noSuchFieldException) {
      } catch (SecurityException securityException2) {
      }

      if (field2 != null) {
         Class javaType4;
         if (Vulcan_d == null) {
            javaType4 = Vulcan_d = method_f5d6e9345e4e("java.lang.Throwable");
         } else {
            javaType4 = Vulcan_d;
         }

         if (javaType4.isAssignableFrom(field2.getType())) {
            try {
               return (Throwable)field2.get(throwable9);
            } catch (IllegalAccessException illegalAccessException4) {
            } catch (IllegalArgumentException illegalArgumentException2) {
            }
         }
      }

      return null;
   }

   public static boolean isThrowableNested(long var0) {
      return THROWABLE_CAUSE_METHOD != null;
   }

   public static boolean isNestedThrowable(long var0, Throwable throwable10) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue8 = var7 ^ 29599873050006L;

      boolean var10000 = throwable10 instanceof Nestable;
      if (var7 >= 0L) {
         if (var10000) {
            return true;
         }

         var10000 = throwable10 instanceof SQLException;
      }

      if (var7 >= 0L) {
         if (var10000) {
            return true;
         }

         var10000 = throwable10 instanceof InvocationTargetException;
      }

      if (var7 >= 0L) {
         if (var10000) {
            return true;
         }

         var10000 = isThrowableNested(xorValue8);
      }

      if (var10000) {
         return true;
      }

      Class owner3 = throwable10.getClass();
      synchronized (CAUSE_METHOD_NAMES_LOCK) {
         int var14 = 0;
         int length2 = CAUSE_METHOD_NAMES.length;

         while (var14 < length2) {
            try {
               Method method3 = owner3.getMethod(RuntimeSymbolResolver.b(CAUSE_METHOD_NAMES[var14], owner3, null), null);
               if (var7 < 0L) {
                  break;
               }

               if (method3 != null) {
                  Class javaType5;
                  if (Vulcan_d == null) {
                     javaType5 = Vulcan_d = method_f5d6e9345e4e("java.lang.Throwable");
                  } else {
                     javaType5 = Vulcan_d;
                  }

                  if (javaType5.isAssignableFrom(method3.getReturnType())) {
                     return true;
                  }
               }
            } catch (NoSuchMethodException noSuchMethodException3) {
            } catch (SecurityException securityException3) {
            }

            var14++;
         }
      }

      try {
         String var10003 = RuntimeSymbolResolver.c(owner3, "detail");

         if (owner3.getField(var10003) != null) {
            return true;
         }
      } catch (NoSuchFieldException noSuchFieldException2) {
      } catch (SecurityException securityException4) {
      }

      return false;
   }

   public static int getThrowableCount(Throwable throwable11, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue9 = var7 ^ 59995416687938L;
      long var9 = (var7 ^ 59995416687938L) >>> 16;
      int var11 = (int)(xorValue9 << 48 >>> 48);

      final int var10004Arg2 = (int)((short)var11);
      java.lang.Long var10004Arg1 = new Long(var9);

      return getThrowableList(throwable11, var10004Arg1, var10004Arg2).size();
   }

   public static Throwable[] getThrowables(Throwable throwable12, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue10 = var7 ^ 36062732729546L;
      long var9 = (var7 ^ 36062732729546L) >>> 16;
      int var11 = (int)(xorValue10 << 48 >>> 48);

      final int var10004Arg2_ = (int)((short)var11);
      java.lang.Long var10004Arg1_ = new Long(var9);

      List throwableList2 = getThrowableList(throwable12, var10004Arg1_, var10004Arg2_);
      return ((java.lang.Throwable[]) throwableList2.toArray(new Throwable[throwableList2.size()]));
   }

   public static List getThrowableList(Throwable throwable13, long var1, int var3) {
      Throwable throwable14 = throwable13;

      long xorValue11 = ((var1 << 16 | (long)var3 << 48 >>> 48) ^ a) ^ 61165234428882L;
      ArrayList throwableList3 = new ArrayList();

      while (true) {
         if (throwable14 != null) {
            if (throwableList3.contains(throwable14) && var3 <= 0) {
               return throwableList3;
            }
         } else {
            if (var3 <= 0) {
               return throwableList3;
            }
         }

         throwableList3.add(throwable14);

         throwable14 = getCause(throwable14, xorValue11);
      }
   }

   public static int method_880afd0f6db8(long var0, Throwable throwable15, Class javaType6) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue12 = var7 ^ 89124960898099L;

      final boolean var10006Arg4 = false;
      java.lang.Integer var10006Arg3 = new Integer(0);

      java.lang.Long var10006Arg1 = new Long(xorValue12);

      return indexOf(throwable15, var10006Arg1, javaType6, var10006Arg3, var10006Arg4);
   }

   public static int indexOfThrowable(int var0, Throwable throwable16, Class javaType7, int var3, int var4, int var5) {
      long xorValue13 = (((long)var0 << 32 | (long)var3 << 48 >>> 32 | (long)var5 << 48 >>> 48) ^ a) ^ 108181348451039L;

      final boolean var10006Arg4_ = false;
      java.lang.Integer var10006Arg3_ = new Integer(var4);

      java.lang.Long var10006Arg1_ = new Long(xorValue13);

      return indexOf(throwable16, var10006Arg1_, javaType7, var10006Arg3_, var10006Arg4_);
   }

   public static int indexOfType(Throwable throwable17, Class javaType8, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue14 = var7 ^ 2240347662380L;

      final boolean var10006Arg4__ = true;
      java.lang.Integer var10006Arg3__ = new Integer(0);

      java.lang.Long var10006Arg1__ = new Long(xorValue14);

      return indexOf(throwable17, var10006Arg1__, javaType8, var10006Arg3__, var10006Arg4__);
   }

   public static int method_80a2631231d2(Throwable throwable18, long var1, Class javaType9, int var4) {
      long var11 = var1;

      var11 = a ^ var11;
      long xorValue15 = var11 ^ 60736589044017L;

      final boolean var10006Arg4___ = true;
      java.lang.Integer var10006Arg3___ = new Integer(var4);

      java.lang.Long var10006Arg1___ = new Long(xorValue15);

      return indexOf(throwable18, var10006Arg1___, javaType9, var10006Arg3___, var10006Arg4___);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private static int indexOf(Throwable throwable19, long var1, Class javaType10, int var4, boolean var5) {
      long var9 = var1;

      int var12 = var4;
      byte var14 = (byte)(var5 ? 1 : 0);
      var9 = a ^ var9;
      long xorValue16 = var9 ^ 116864351197154L;
      byte var17 = 0;

      if (throwable19 != null && javaType10 != null) {
         if (var12 < 0) {
            var12 = 0;
         }
         Throwable[] throwables = getThrowables(throwable19, xorValue16);
         int var10000 = var12;
         if (var9 > 0L) {
            if (var12 >= throwables.length) {
               return -1;
            }

            var10000 = var14;
         }
         int var19;
         if (var10000 != 0) {
            var19 = var12;

            while (true) {
               byte var23;
               if (var19 < throwables.length) {
                  var23 = (byte)(javaType10.isAssignableFrom(throwables[var19].getClass()) ? 1 : 0);
               } else {
                  var23 = var17;
                  if (var9 > 0L) {
                     return -1;
                  }
               }

               if (var23 != 0) {
                  return var19;
               }

               var19++;
            }
         } else {
            var19 = var12;
         }
         while (var19 < throwables.length || var9 <= 0L) {
            boolean var25 = javaType10.equals(throwables[var19].getClass());

            if (var25) {
               return var19;
            }

            var19++;
         }
      }
      return -1;
   }

   public static void method_7c7538289bdb(long var0, Throwable throwable20) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue17 = var6 ^ 4485898838934L;
      PrintStream err2 = System.err;

      printRootCauseStackTrace(throwable20, xorValue17, err2);
   }

   public static void printRootCauseStackTrace(Throwable throwable21, long var1, PrintStream printStream) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue18 = var8 ^ 111868611662609L;

      if (throwable21 == null) { return; }

      String[] rootCauseStackTrace = getRootCauseStackTrace(throwable21, xorValue18);
      int var15 = 0;

      while (var15 < rootCauseStackTrace.length) {
         printStream.println(rootCauseStackTrace[var15]);
         var15++;
      }

      printStream.flush();
   }

   public static void method_35bed74075f2(Throwable throwable22, PrintWriter printWriter, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue19 = var7 ^ 47494682344513L;
      if (throwable22 == null) { return; }

      if (printWriter == null) {
         throw new IllegalArgumentException("The PrintWriter must not be null");
      }

      String[] rootCauseStackTrace2 = getRootCauseStackTrace(throwable22, xorValue19);

      for (int var15 = 0; var15 < rootCauseStackTrace2.length; var15++) {
         printWriter.println(rootCauseStackTrace2[var15]);
      }

      printWriter.flush();
   }

   public static String[] getRootCauseStackTrace(Throwable throwable23, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue20 = var6 ^ 108830392257974L;
      long xorValue21 = var6 ^ 128690532005434L;
      long xorValue22 = var6 ^ 113566317794404L;
      if (throwable23 == null) {
         return ArrayUtils.EMPTY_STRING_ARRAY;
      }

      Throwable[] throwables2 = getThrowables(throwable23, xorValue21);
      int length3 = throwables2.length;
      ArrayList arrayList = new ArrayList();

      List stackFrameList = getStackFrameList(xorValue20, throwables2[length3 - 1]);
      int var20 = length3;

      while (--var20 >= 0) {
         List list2 = stackFrameList;
         if (var20 != 0) {
            stackFrameList = getStackFrameList(xorValue20, throwables2[var20 - 1]);

            removeCommonFrames(list2, stackFrameList, xorValue22);
         }

         if (var20 == length3 - 1) {
            arrayList.add(throwables2[var20].toString());
         } else {
            arrayList.add(" [wrapped] " + throwables2[var20].toString());
         }

         for (int var22 = 0; var22 < list2.size(); var22++) {
            arrayList.add(list2.get(var22));
         }
      }

      return ((java.lang.String[]) arrayList.toArray(new String[0]));
   }

   public static void removeCommonFrames(List list3, List list4, long var2) {
      long var7 = var2;
      var7 = a ^ var7;

      if (list3 != null && list4 != null) {
         int var12 = list3.size() - 1;
         int var13 = list4.size() - 1;

         while (var12 >= 0 && var13 >= 0 || var7 < 0L) {
            String var14 = (String)list3.get(var12);
            String var15 = (String)list4.get(var13);
            if (var7 > 0L) {
               if (var14.equals(var15)) {
                  list3.remove(var12);
               }

               var12--;
               var13--;
            }
         }
      } else {
         throw new IllegalArgumentException("The List must not be null");
      }
   }

   public static String getFullStackTrace(Throwable throwable24, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue23 = var7 ^ 13828427687416L;
      long xorValue24 = var7 ^ 39295719026656L;
      StringWriter stringWriter = new StringWriter();
      PrintWriter printWriter2 = new PrintWriter(stringWriter, true);

      Throwable[] throwables3 = getThrowables(throwable24, xorValue23);

      for (int var17 = 0; var17 < throwables3.length; var17++) {
         throwables3[var17].printStackTrace(printWriter2);

         if (isNestedThrowable(xorValue24, throwables3[var17])) {
            break;
         }
      }

      return stringWriter.getBuffer().toString();
   }

   public static String getStackTrace(Throwable throwable25) {
      StringWriter stringWriter2 = new StringWriter();
      PrintWriter printWriter3 = new PrintWriter(stringWriter2, true);
      throwable25.printStackTrace(printWriter3);
      return stringWriter2.getBuffer().toString();
   }

   public static String[] getStackFrames(long var0, Throwable throwable26) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue25 = var7 ^ 40136302236720L;

      return method_d322c85255de(getStackTrace(throwable26), xorValue25);
   }

   static String[] method_d322c85255de(String var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      String linE_SEPARATOR = SystemUtils.LINE_SEPARATOR;
      StringTokenizer stringTokenizer = new StringTokenizer(var0, linE_SEPARATOR);
      byte var9 = 1;
      ArrayList arrayList2 = new ArrayList();

      ArrayList arrayList3;
      byte var10001;
      while (true) {
         if (!stringTokenizer.hasMoreTokens()) {
            arrayList3 = arrayList2;
            var10001 = 1;
            break;
         }

         arrayList3 = arrayList2;
         var10001 = var9;
         if (var7 <= 0L) {
            break;
         }

         arrayList2.add(stringTokenizer.nextToken());
      }

      Object[] objectArray2 = new Object[var10001];
      objectArray2[0] = arrayList3;

      return toArray((List)objectArray2[0]);
   }

   static List getStackFrameList(long var0, Throwable throwable27) {
      long var7 = var0;

      var7 = a ^ var7;

      String stackTrace = getStackTrace(throwable27);
      String linE_SEPARATOR2 = SystemUtils.LINE_SEPARATOR;
      byte var9 = 1;
      StringTokenizer stringTokenizer2 = new StringTokenizer(stackTrace, linE_SEPARATOR2);
      ArrayList stackFrameList2 = new ArrayList();
      byte var14 = 0;

      while (stringTokenizer2.hasMoreTokens()) {
         boolean advanceEntryIteration = false;

         String var15 = stringTokenizer2.nextToken();
         int var16 = var15.indexOf("at");

         do {
            byte var10001 = var9;
            if (var7 >= 0L) {
               var10001 = -1;
            }

            int var10000;

            if (var16 != var10001) {
               var10000 = var15.substring(0, var16).trim().length();
               if (!(var7 < 0L)) {
                  if (var10000 == 0) {
                     var14 = 1;
                     stackFrameList2.add(var15);
                     var10000 = var9;
                     if (!(var7 <= 0L)) {
                        var10000 = var9;
                     }
                  } else {
                     var10000 = var14;

                     if (var10000 != 0) {
                        return stackFrameList2;
                     }

                     var10000 = var9;
                  }
               }
            } else {
               var10000 = var14;
               if (!(var7 < 0L)) {
                  if (var10000 != 0) {
                     return stackFrameList2;
                  }
                  var10000 = var9;
               }
            }

            if (var10000 != 0) { advanceEntryIteration = true; break; }
         } while (var7 < 0L);
         if (advanceEntryIteration) { continue; }

         return stackFrameList2;
      }

      return stackFrameList2;
   }

   public static String getMessage(long var0, Throwable throwable28) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue26 = var7 ^ 19436861792965L;
      long xorValue27 = var7 ^ 139229567389163L;

      String var14 = ClassUtils.method_4b1110755280(throwable28, xorValue27, (String)null);
      String message = throwable28.getMessage();
      StringBuffer stringBuffer = new StringBuffer().append(var14).append(": ");

      return stringBuffer.append(StringUtils.method_465b563f7f22(message, xorValue26)).toString();
   }

   public static String getRootCauseMessage(Throwable throwable29, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue28 = var6 ^ 100993411557423L;
      long xorValue29 = var6 ^ 89674059436404L;

      Throwable throwable30 = getRootCause(xorValue29, throwable29);
      throwable30 = throwable30 == null ? throwable29 : throwable30;

      return getMessage(xorValue28, throwable30);
   }

   // $VF: synthetic method
   static Class method_f5d6e9345e4e(String className) {
      try {
         return Class.forName(RuntimeSymbolResolver.a(className));
      } catch (ClassNotFoundException classNotFoundException) {
         throw new NoClassDefFoundError(classNotFoundException.getMessage());
      }
   }

   static {
      String[] causE_METHOD_NAMES3 = new String[12];
      String[] stringArray2 = b;
      causE_METHOD_NAMES3[0] = "getCause";
      causE_METHOD_NAMES3[1] = "getNextException";
      causE_METHOD_NAMES3[2] = "getTargetException";
      causE_METHOD_NAMES3[3] = "getException";
      causE_METHOD_NAMES3[4] = "getSourceException";
      causE_METHOD_NAMES3[5] = "getRootCause";
      causE_METHOD_NAMES3[6] = "getCausedByException";
      causE_METHOD_NAMES3[7] = "getNested";
      causE_METHOD_NAMES3[8] = "getLinkedException";
      causE_METHOD_NAMES3[9] = "getNestedException";
      causE_METHOD_NAMES3[10] = "getLinkedCause";
      causE_METHOD_NAMES3[11] = "getThrowable";
      CAUSE_METHOD_NAMES = causE_METHOD_NAMES3;

      Method method4;
      try {
         Class javaType11;
         if (Vulcan_d == null) {
            javaType11 = Vulcan_d = method_f5d6e9345e4e("java.lang.Throwable");
         } else {
            javaType11 = Vulcan_d;
         }

         stringArray2 = b;
         method4 = javaType11.getMethod("getCause", null);
      } catch (Exception exception2) {
         method4 = null;
      }

      THROWABLE_CAUSE_METHOD = method4;

      try {
         Class javaType12;
         if (Vulcan_d == null) {
            stringArray2 = b;

            javaType12 = Vulcan_d = method_f5d6e9345e4e("java.lang.Throwable");
         } else {
            javaType12 = Vulcan_d;
         }

         Class[] classArray2 = new Class[1];
         Class javaType13;
         if (Vulcan_d == null) {
            javaType13 = Vulcan_d = method_f5d6e9345e4e("java.lang.Throwable");
         } else {
            javaType13 = Vulcan_d;
         }

         classArray2[0] = javaType13;
         method4 = javaType12.getMethod("initCause", classArray2);
      } catch (Exception exception3) {
         method4 = null;
      }

      THROWABLE_INITCAUSE_METHOD = method4;
   }

   private static Exception a(Exception exception4) {
      return exception4;
   }
}
