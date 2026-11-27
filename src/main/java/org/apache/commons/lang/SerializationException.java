package org.apache.commons.lang;
import org.apache.commons.lang.exception.NestableRuntimeException;

public class SerializationException extends NestableRuntimeException {
   private static final long serialVersionUID = 4029025366392702726L;

   public SerializationException() {
   }

   public SerializationException(String var1) {
      super(var1);
   }

   public SerializationException(Throwable throwable) {
      super(throwable);
   }

   public SerializationException(String var1, Throwable throwable2) {
      super(var1, throwable2);
   }
}
