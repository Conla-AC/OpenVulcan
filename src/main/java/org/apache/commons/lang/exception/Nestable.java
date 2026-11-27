package org.apache.commons.lang.exception;

import java.io.PrintStream;
import java.io.PrintWriter;

public interface Nestable {
   Throwable getCause();

   String getMessage();

   String getMessage(long var1, int var3);

   String[] getMessages(long var1);

   Throwable getThrowable(long var1, int var3);

   int getThrowableCount(long var1);

   Throwable[] getThrowables(long var1);

   int indexOfThrowable(long var1, Class javaType);

   int method_e64a46780ce1(Class javaType2, int var2, long var3);

   void printStackTrace(PrintWriter printWriter);

   void printStackTrace(PrintStream printStream);

   void printPartialStackTrace(PrintWriter printWriter2);
}
