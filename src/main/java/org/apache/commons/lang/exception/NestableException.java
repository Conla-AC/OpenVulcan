package org.apache.commons.lang.exception;

import java.io.PrintStream;
import java.io.PrintWriter;
import me.frep.vulcan.spigot.PermutedKeyState;

public class NestableException extends Exception implements Nestable {
   private static final long serialVersionUID = 1L;
   protected NestableDelegate delegate = new NestableDelegate(this);
   private Throwable cause = null;
   private static final long a = PermutedKeyState.createTransform(5754230719029550958L, -1161081871999503948L, null).advanceAndExtract(553165063544L);

   public NestableException() {
   }

   public NestableException(String var1) {
      super(var1);
   }

   public NestableException(Throwable cause2) {
      this.cause = cause2;
   }

   public NestableException(String var1, Throwable cause3) {
      super(var1);
      this.cause = cause3;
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
      long xorValue8 = (a ^ 33234068039158L) ^ 119036128763803L;

      this.delegate.method_02770f516353(xorValue8);
   }

   public void printStackTrace(PrintStream printStream) {
      long xorValue9 = (a ^ 38657358807825L) ^ 30220328995569L;

      this.delegate.printStackTrace(xorValue9, printStream);
   }

   public void printStackTrace(PrintWriter printWriter) {
      long xorValue10 = (a ^ 25250326095947L) ^ 67818969524067L;

      this.delegate.method_46f60eca5c74(xorValue10, printWriter);
   }

   public final void printPartialStackTrace(PrintWriter printWriter2) {
      super.printStackTrace(printWriter2);
   }

   private static NestableRuntimeException a(NestableRuntimeException nestableRuntimeException) {
      return nestableRuntimeException;
   }
}
