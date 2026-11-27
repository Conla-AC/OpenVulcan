package org.apache.commons.lang;

import java.util.Arrays;

public class IncompleteArgumentException extends IllegalArgumentException {
   private static final long serialVersionUID = 4954193403612068178L;
   private static final long a = 25114558777210L;
   
   public IncompleteArgumentException(String var1) {
      super(var1 + " is incomplete.");
   }

   public IncompleteArgumentException(String string, String[] stringArray) {
      this(prepareConstructorState53_0(string, stringArray), string, stringArray);
   }

   private IncompleteArgumentException(ConstructorState53_0 state, String string, String[] stringArray) {
      super(state.argument0);
      long l2 = state.local_l2;
      Object[] objectArray = state.local_objectArray;
      Object[] objectArray2 = state.local_objectArray2;

   }

   private static ConstructorState53_0 prepareConstructorState53_0(String string, String[] stringArray) {
long l2 = (a ^ 0x54944B5F4140L) ^ 0x2AE9486CEB03L;
        Object[] objectArray = new Object[2];
        objectArray[1] = new Long(l2);
        objectArray[0] = stringArray;
        
      return new ConstructorState53_0(string + " is missing the following items: " + IncompleteArgumentException.safeArrayToString((Object[])objectArray[0], (Long)objectArray[1]), l2, objectArray, objectArray);
   }

   private static final class ConstructorState53_0 {
      final java.lang.String argument0;
      final long local_l2;
      final Object[] local_objectArray;
      final Object[] local_objectArray2;
      ConstructorState53_0(java.lang.String argument0, long local_l2, Object[] local_objectArray, Object[] local_objectArray2) {
         this.argument0 = argument0;
         this.local_l2 = local_l2;
         this.local_objectArray = local_objectArray;
         this.local_objectArray2 = local_objectArray2;
      }
   }

   private static final String safeArrayToString(Object[] objectArray3, long var1) {
      
      return objectArray3 == null ? null : Arrays.asList(objectArray3).toString();
   }

   private static IncompleteArgumentException a(IncompleteArgumentException incompleteArgumentException) {
      return incompleteArgumentException;
   }
}
