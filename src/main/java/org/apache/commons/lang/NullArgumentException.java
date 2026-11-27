package org.apache.commons.lang;

public class NullArgumentException extends IllegalArgumentException {
   private static final long serialVersionUID = 1174360235354917591L;
   private static final long a = 23905131382895L;
   
   public NullArgumentException(String string) {
      this(prepareConstructorState53_0(string), string);
   }

   private NullArgumentException(ConstructorState53_0 state, String string) {
      super(state.argument0);
      String string2 = state.local_string2;
      StringBuffer stringBuffer = state.local_stringBuffer;

   }

   private static ConstructorState53_0 prepareConstructorState53_0(String string) {
String string2;
        StringBuffer stringBuffer = new StringBuffer();
        if (string == null) {
            
            string2 = "Argument";
        } else {
            string2 = string;
        }
        
      return new ConstructorState53_0(stringBuffer.append(string2).append(" must not be null.").toString(), string2, stringBuffer);
   }

   private static final class ConstructorState53_0 {
      final java.lang.String argument0;
      final String local_string2;
      final StringBuffer local_stringBuffer;
      ConstructorState53_0(java.lang.String argument0, String local_string2, StringBuffer local_stringBuffer) {
         this.argument0 = argument0;
         this.local_string2 = local_string2;
         this.local_stringBuffer = local_stringBuffer;
      }
   }

}
