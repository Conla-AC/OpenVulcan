package org.apache.commons.lang.legacyenum;
import org.apache.commons.lang.ClassUtils;

/** @deprecated */
public abstract class ValuedEnum extends Enum {
   private static final long serialVersionUID = -7129650521543789085L;
   private final int iValue;
   private static final long b = 109139271873502L;
   private static final String d = "The Enum Class must not be null";

   protected ValuedEnum(String var1, int iValue2) {
      super(var1);
      this.iValue = iValue2;
   }

   protected static Enum getEnum(Class javaType, int var1, long var2) {
      
      long var9 = var2;
      var9 = b ^ var9;
      long xorValue = var9 ^ 78767740936611L;
      if (javaType == null) {
         throw new IllegalArgumentException("The Enum Class must not be null");
      }

      for (ValuedEnum valuedEnum : ((java.lang.Iterable<ValuedEnum>) (java.lang.Iterable<?>) Enum.getEnumList(javaType, xorValue))) {
         
         if (valuedEnum.getValue() == var1) {
            return valuedEnum;
         }
      }

      return null;
   }

   public final int getValue() {
      return this.iValue;
   }

   public int compareTo(Object var1) {
      return this.iValue - ((ValuedEnum)var1).iValue;
   }

   public String toString() {
      
      long xorValue2 = (b ^ 107042140745514L) ^ 63291982600684L;
      if (this.iToString == null) {
         
         String var6 = ClassUtils.method_56ecbb28e387(this.getEnumClass(), xorValue2);
         StringBuffer stringBuffer = new StringBuffer().append(var6).append("[");
         
         stringBuffer = stringBuffer.append(this.getName()).append("=");
         
         this.iToString = stringBuffer.append(this.getValue()).append("]").toString();
      }

      return this.iToString;
   }

   private static IllegalArgumentException a(IllegalArgumentException illegalArgumentException) {
      return illegalArgumentException;
   }
}
