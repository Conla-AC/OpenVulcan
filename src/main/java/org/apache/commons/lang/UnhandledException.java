package org.apache.commons.lang;
import org.apache.commons.lang.exception.NestableRuntimeException;

public class UnhandledException extends NestableRuntimeException {
   private static final long serialVersionUID = 1832101364842773720L;

   public UnhandledException(Throwable throwable) {
      super(throwable);
   }

   public UnhandledException(String var1, Throwable throwable2) {
      super(var1, throwable2);
   }
}
