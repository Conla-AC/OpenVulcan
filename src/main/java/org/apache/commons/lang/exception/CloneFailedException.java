package org.apache.commons.lang.exception;

public class CloneFailedException extends NestableRuntimeException {
   private static final long serialVersionUID = 20091223L;

   public CloneFailedException(String var1) {
      super(var1);
   }

   public CloneFailedException(Throwable throwable) {
      super(throwable);
   }

   public CloneFailedException(String var1, Throwable throwable2) {
      super(var1, throwable2);
   }
}
