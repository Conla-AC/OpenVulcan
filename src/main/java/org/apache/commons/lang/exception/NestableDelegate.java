package org.apache.commons.lang.exception;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.Serializable;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import me.frep.vulcan.spigot.RuntimeSymbolResolver;

public class NestableDelegate implements Serializable {
   private static final long serialVersionUID = 1L;
   private static final transient String MUST_BE_THROWABLE = "The Nestable implementation passed to the NestableDelegate(Nestable) constructor must extend java.lang.Throwable";
   private Throwable nestable;
   public static boolean topDown = true;
   public static boolean trimStackFrames = true;
   public static boolean matchSubclasses = true;
   // $VF: synthetic field
   static Class Vulcan_G;
   private static final long a = 110177545525642L;

   public NestableDelegate(Nestable nestable2) {
      this.nestable = null;
      if (nestable2 instanceof Throwable) {
         this.nestable = (Throwable)nestable2;
      } else {
         throw new IllegalArgumentException("The Nestable implementation passed to the NestableDelegate(Nestable) constructor must extend java.lang.Throwable");
      }
   }

   public String method_e941610a0dfc(int var1, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue = var8 ^ 11540748232287L;
      long xorValue2 = var8 ^ 80768711170947L;

      java.lang.Long var10005Arg0 = new Long(xorValue);

      Throwable throwable = this.getThrowable(var10005Arg0, var1);
      Class javaType;
      if (Vulcan_G == null) {
         javaType = Vulcan_G = method_88c2f14d450d("ac.vulcan.anticheat.Vulcan_sQ");
      } else {
         javaType = Vulcan_G;
      }

      if (javaType.isInstance(throwable)) {
         Nestable nestable2 = (Nestable)throwable;

         final int var10004Arg1 = 0;
         java.lang.Long var10004Arg0 = new Long(xorValue2);

         return nestable2.getMessage(var10004Arg0, var10004Arg1);
      }

      return throwable.getMessage();
   }

   public String getMessage(long var1, String message) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue3 = var9 ^ 32977683254132L;

      Throwable cause = ExceptionUtils.getCause(this.nestable, xorValue3);

      String var15 = cause == null ? null : cause.getMessage();
      if (cause != null) {
         String var10000 = var15;
         if (var9 >= 0L) {
            if (var15 == null) {
               return message;
            }

            var10000 = message;
         }

         return var10000 == null ? var15 : message + ": " + var15;
      }

      return message;
   }

   public String[] getMessages(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue4 = var7 ^ 42859795503094L;
      long xorValue5 = var7 ^ 69743171516397L;

      Throwable[] throwables = this.getThrowables(xorValue4);

      String[] messages = new String[throwables.length];

      for (int var16 = 0; var16 < throwables.length; var16++) {
         Class javaType2;
         if (Vulcan_G == null) {
            javaType2 = Vulcan_G = method_88c2f14d450d("ac.vulcan.anticheat.Vulcan_sQ");
         } else {
            javaType2 = Vulcan_G;
         }

         String message2;
         if (javaType2.isInstance(throwables[var16])) {
            Nestable nestable2 = (Nestable)throwables[var16];
            java.lang.Long var10006Arg0 = null;
            final int var10006Arg1 = 0;
            var10006Arg0 = new Long(xorValue5);

            message2 = nestable2.getMessage(var10006Arg0, var10006Arg1);
         } else {
            message2 = throwables[var16].getMessage();
         }

         messages[var16] = message2;
      }

      return messages;
   }

   public Throwable getThrowable(long var1, int var3) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue6 = var9 ^ 68906761225293L;
      if (var3 == 0) {
         return this.nestable;
      }

      return this.getThrowables(xorValue6)[var3];
   }

   public int getThrowableCount(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue7 = var7 ^ 54023143988816L;

      return ExceptionUtils.getThrowableCount(this.nestable, xorValue7);
   }

   public Throwable[] getThrowables(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue8 = var7 ^ 38328186691727L;

      return ExceptionUtils.getThrowables(this.nestable, xorValue8);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public int indexOfThrowable(long var1, Class javaType3, int var4) {
      long var10 = var1;

      var10 = a ^ var10;
      long xorValue9 = var10 ^ 319427260559L;
      byte var15 = 1;
      if (javaType3 == null) {
         return -1;
      }

      if (var4 < 0) {
         throw new IndexOutOfBoundsException("The start index was out of bounds: " + var4);
      }

      Throwable[] throwables2 = ExceptionUtils.getThrowables(this.nestable, xorValue9);
      int var10000 = var4;
      if (var10 > 0L) {
         if (var4 >= throwables2.length) {
            throw new IndexOutOfBoundsException("The start index was out of bounds: " + var4 + " >= " + throwables2.length);
         }

         var10000 = (matchSubclasses ? 1 : 0);
      }

      int var17;
      if (var10000 != 0) {
         var17 = var4;

         while (true) {
            byte var21;
            if (var17 < throwables2.length) {
               var21 = (byte)(javaType3.isAssignableFrom(throwables2[var17].getClass()) ? 1 : 0);
            } else {
               var21 = var15;
               if (var10 >= 0L) {
                  if (var10 > 0L) {
                     return -1;
                  }

                  boolean var22 = javaType3.equals(throwables2[var17].getClass());

                  if (var22) {
                     return var17;
                  }

                  var17++;

                  break;
               }
            }

            if (var21 != 0) {
               return var17;
            }

            var17++;
         }
      } else {
         var17 = var4;
      }

      while (var17 < throwables2.length || var10 <= 0L) {
         boolean var23 = javaType3.equals(throwables2[var17].getClass());

         if (var23) {
            return var17;
         }

         var17++;
      }

      return -1;
   }

   public void method_02770f516353(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue10 = var7 ^ 50692263160327L;
      PrintStream err2 = System.err;

      this.printStackTrace(xorValue10, err2);
   }

   public void printStackTrace(long var1, PrintStream printStream) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue11 = var9 ^ 131087863717698L;
      synchronized (printStream) {
         PrintWriter printWriter = new PrintWriter(printStream, false);

         this.method_46f60eca5c74(xorValue11, printWriter);
         printWriter.flush();
      }
   }

   public void method_46f60eca5c74(long var1, PrintWriter printWriter2) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue12 = var8 ^ 41721160334993L;
      long xorValue13 = var8 ^ 78125549998488L;
      long xorValue14 = var8 ^ 21403988151883L;
      long xorValue15 = var8 ^ 56370206292464L;

      Throwable throwable2 = this.nestable;

      if (ExceptionUtils.isThrowableNested(xorValue15)) {
         if (throwable2 instanceof Nestable) {
            ((Nestable)throwable2).printPartialStackTrace(printWriter2);
         } else {
            throwable2.printStackTrace(printWriter2);
         }
      } else {
         ArrayList arrayList = new ArrayList();

         while (throwable2 != null) {
            String[] stackFrames = this.getStackFrames(throwable2, xorValue13);
            arrayList.add(stackFrames);

            throwable2 = ExceptionUtils.getCause(throwable2, xorValue14);
         }

         String var37 = "Caused by: ";
         if (!topDown) {
            var37 = "Rethrown as: ";
            Collections.reverse(arrayList);
         }

         if (trimStackFrames) {
            this.trimStackFrames((List)arrayList, xorValue12);
         }

         synchronized (printWriter2) {
            Iterator iterator2 = arrayList.iterator();

            while (iterator2.hasNext()) {
               String[] stringArray = (String[])iterator2.next();
               int var26 = 0;

               for (int length2 = stringArray.length; var26 < length2; var26++) {
                  printWriter2.println(stringArray[var26]);
               }

               if (iterator2.hasNext()) {
                  printWriter2.print(var37);
               }
            }
         }
      }
   }

   protected String[] getStackFrames(Throwable throwable3, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue16 = var8 ^ 61396958581381L;

      StringWriter stringWriter = new StringWriter();
      PrintWriter printWriter3 = new PrintWriter(stringWriter, true);
      if (throwable3 instanceof Nestable) {
         ((Nestable)throwable3).printPartialStackTrace(printWriter3);
      } else {
         throwable3.printStackTrace(printWriter3);
      }

      return ExceptionUtils.method_d322c85255de(stringWriter.getBuffer().toString(), xorValue16);
   }

   protected void trimStackFrames(List list, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue17 = var9 ^ 96335137238038L;

      int var14 = list.size();

      for (int var15 = var14 - 1; var15 > 0; var15--) {
         String[] stringArray2 = (String[])list.get(var15);
         String[] stringArray3 = (String[])list.get(var15 - 1);
         ArrayList arrayList2 = new ArrayList<>(Arrays.asList(stringArray2));
         ArrayList arrayList3 = new ArrayList<>(Arrays.asList(stringArray3));

         ExceptionUtils.removeCommonFrames((List)arrayList2, (List)arrayList3, xorValue17);
         int var20 = stringArray2.length - arrayList2.size();
         if (var20 > 0) {
            arrayList2.add("\t... " + var20 + " more");
            list.set(var15, arrayList2.toArray(new String[arrayList2.size()]));
         }
      }
   }

   // $VF: synthetic method
   static Class method_88c2f14d450d(String className) {
      try {
         return Class.forName(RuntimeSymbolResolver.a(className));
      } catch (ClassNotFoundException classNotFoundException) {
         throw new NoClassDefFoundError(classNotFoundException.getMessage());
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException illegalArgumentException) {
      return illegalArgumentException;
   }
}
