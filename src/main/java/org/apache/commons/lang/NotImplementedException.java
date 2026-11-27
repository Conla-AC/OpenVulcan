package org.apache.commons.lang;
import org.apache.commons.lang.exception.NestableDelegate;
import org.apache.commons.lang.exception.Nestable;

import java.io.PrintStream;
import java.io.PrintWriter;

public class NotImplementedException extends UnsupportedOperationException implements Nestable {
   private static final String DEFAULT_MESSAGE = "Code is not implemented";
   private static final long serialVersionUID = -6894122266938754088L;
   private NestableDelegate delegate = new NestableDelegate(this);
   private Throwable cause;
   private static final long a = 22837686997425L;

   public NotImplementedException() {
      super("Code is not implemented");
   }

   public NotImplementedException(String var1) {
      super(var1 == null ? "Code is not implemented" : var1);
   }

   public NotImplementedException(Throwable cause2) {
      super("Code is not implemented");
      this.cause = cause2;
   }

   public NotImplementedException(String var1, Throwable cause3) {
      super(var1 == null ? "Code is not implemented" : var1);
      this.cause = cause3;
   }

   public NotImplementedException(Class clazz) {
      this(prepareConstructorState53_0(clazz), clazz);
   }

   private NotImplementedException(ConstructorState53_0 state, Class clazz) {
      super(state.argument0);
      String string = state.local_string;

      this.delegate = new NestableDelegate(this);
   }

   private static ConstructorState53_0 prepareConstructorState53_0(Class clazz) {
      String string;
      if (clazz == null) {
         string = "Code is not implemented";
      } else {
         string = "Code is not implemented in " + clazz;
      }

      return new ConstructorState53_0(string, string);
   }

   private static final class ConstructorState53_0 {
      final java.lang.String argument0;
      final String local_string;
      ConstructorState53_0(java.lang.String argument0, String local_string) {
         this.argument0 = argument0;
         this.local_string = local_string;
      }
   }

   public Throwable getCause() {
      return this.cause;
   }

   public String getMessage() { if (super.getMessage() != null) {
         return super.getMessage();
      }

      return this.cause != null ? this.cause.toString() : null;
   }

   public String getMessage(long xorInput, int var3) {
      long xorValue = xorInput ^ 49760872432137L;
      if (var3 == 0) {
         return super.getMessage();
      }

      NestableDelegate nestableDelegate = this.delegate;

      java.lang.Integer var10004Arg0 = new Integer(var3);

      return nestableDelegate.method_e941610a0dfc(var10004Arg0, xorValue);
   }

   public String[] getMessages(long xorInput2) {
      long xorValue2 = xorInput2 ^ 70808615396033L;

      return this.delegate.getMessages(xorValue2);
   }

   public Throwable getThrowable(long xorInput3, int var3) {
      long xorValue3 = xorInput3 ^ 56540687741596L;
      NestableDelegate nestableDelegate = this.delegate;

      java.lang.Long var10004Arg0_ = new Long(xorValue3);

      return nestableDelegate.getThrowable(var10004Arg0_, var3);
   }

   public int getThrowableCount(long xorInput4) {
      long xorValue4 = xorInput4 ^ 240690181247L;

      return this.delegate.getThrowableCount(xorValue4);
   }

   public Throwable[] getThrowables(long xorInput5) {
      long xorValue5 = xorInput5 ^ 61226714363736L;

      return this.delegate.getThrowables(xorValue5);
   }

   public int indexOfThrowable(long xorInput6, Class javaType) {
      long xorValue6 = xorInput6 ^ 14285680548554L;
      NestableDelegate nestableDelegate = this.delegate;

      final int var10005Arg2 = 0;
      java.lang.Long var10005Arg0 = new Long(xorValue6);

      return nestableDelegate.indexOfThrowable(var10005Arg0, javaType, var10005Arg2);
   }

   public int method_e64a46780ce1(Class javaType2, int var2, long xorInput7) {
      long xorValue7 = xorInput7 ^ 46863790713101L;
      NestableDelegate nestableDelegate = this.delegate;

      java.lang.Long var10005Arg0_ = new Long(xorValue7);

      return nestableDelegate.indexOfThrowable(var10005Arg0_, javaType2, var2);
   }

   public void printStackTrace() {
      long xorValue8 = (a ^ 5977152020621L) ^ 46541009552732L;

      this.delegate.method_02770f516353(xorValue8);
   }

   public void printStackTrace(PrintStream printStream) {
      long xorValue9 = (a ^ 51689071554885L) ^ 81463882934041L;

      this.delegate.printStackTrace(xorValue9, printStream);
   }

   public void printStackTrace(PrintWriter printWriter) {
      long xorValue10 = (a ^ 72557449110213L) ^ 61460670788177L;

      this.delegate.method_46f60eca5c74(xorValue10, printWriter);
   }

   public final void printPartialStackTrace(PrintWriter printWriter2) {
      super.printStackTrace(printWriter2);
   }

   private static NotImplementedException a(NotImplementedException notImplementedException) {
      return notImplementedException;
   }
}
