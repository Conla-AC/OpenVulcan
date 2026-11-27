package org.apache.commons.lang;

public class IllegalClassException extends IllegalArgumentException {
   private static final long serialVersionUID = 8063272569377254819L;
   private static final long a = 47972594804860L;
   
   public IllegalClassException(Class clazz, Object object) {
      this(prepareConstructorState53_0(clazz, object), clazz, object);
   }

   private IllegalClassException(ConstructorState53_0 state, Class clazz, Object object) {
      super(state.argument0);
      long l2 = state.local_l2;
      Object[] objectArray = state.local_objectArray;
      Object[] objectArray2 = state.local_objectArray2;

   }

   private static ConstructorState53_0 prepareConstructorState53_0(Class clazz, Object object) {
long l2 = (a ^ 0x49C835A18581L) ^ 0x7CCFD07EBF38L;
        
        Object[] objectArray = new Object[2];
        objectArray[1] = new Long(l2);
        objectArray[0] = clazz;
        
      return new ConstructorState53_0("Expected: " + IllegalClassException.safeGetClassName((Class)objectArray[0], (Long)objectArray[1]) + ", actual: " + (object == null ? "null" : object.getClass().getName()), l2, objectArray, objectArray);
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

   public IllegalClassException(Class javaType, Class javaType2) {
      this(prepareConstructorState53_1(javaType, javaType2), javaType, javaType2);
   }

   private IllegalClassException(ConstructorState53_1 state, Class javaType3, Class javaType4) {
      super(state.argument0);
      long local_var52 = state.local_var5;
      StringBuffer local_var100012 = state.local_var10001;
      Object[] local_var82 = state.local_var8;
      Object[] local_var92 = state.local_var9;

   }

   private static ConstructorState53_1 prepareConstructorState53_1(Class javaType5, Class javaType6) {
long xorValue = (a ^ 21355970766153L) ^ 42244070580208L;
      StringBuffer stringBuffer = new StringBuffer();
      
      stringBuffer = stringBuffer.append("Expected: ");
      Object[] objectArray3 = new Object[]{javaType5, new Long(xorValue)};
      stringBuffer = stringBuffer.append(safeGetClassName((Class)objectArray3[0], (Long)objectArray3[1])).append(", actual: ");
      Object[] objectArray4 = new Object[]{javaType6, new Long(xorValue)};
      
      return new ConstructorState53_1(stringBuffer.append(safeGetClassName((Class)objectArray4[0], (Long)objectArray4[1])).toString(), xorValue, stringBuffer, objectArray3, objectArray4);
   }

   private static final class ConstructorState53_1 {
      final java.lang.String argument0;
      final long local_var5;
      final StringBuffer local_var10001;
      final Object[] local_var8;
      final Object[] local_var9;
      ConstructorState53_1(java.lang.String argument0, long local_var5, StringBuffer local_var10001, Object[] local_var8, Object[] local_var9) {
         this.argument0 = argument0;
         this.local_var5 = local_var5;
         this.local_var10001 = local_var10001;
         this.local_var8 = local_var8;
         this.local_var9 = local_var9;
      }
   }

   public IllegalClassException(String var1) {
      super(var1);
   }

   private static final String safeGetClassName(Class javaType7, long var1) {
      
      return javaType7 == null ? null : javaType7.getName();
   }

   private static IllegalClassException a(IllegalClassException illegalClassException) {
      return illegalClassException;
   }
}
