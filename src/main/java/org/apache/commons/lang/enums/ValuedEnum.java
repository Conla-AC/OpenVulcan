package org.apache.commons.lang.enums;

import java.lang.reflect.InvocationTargetException;
import me.frep.vulcan.spigot.RuntimeSymbolResolver;
import org.apache.commons.lang.ClassUtils;

public abstract class ValuedEnum extends Enum {
   private static final long serialVersionUID = -7129650521543789085L;
   private final int iValue;
   private static final long b = 2281242202917L;

   protected ValuedEnum(String var1, int iValue2) {
      super(var1);
      this.iValue = iValue2;
   }

   protected static Enum getEnum(Class javaType, int var1, long var2) {
      long var8 = var2;
      var8 = b ^ var8;
      long xorValue = var8 ^ 131369121359951L;
      Enum.getEnumControlState();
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
      long xorValue2 = (b ^ 30412435141826L) ^ 134384832516101L;
      Enum.getEnumControlState();
      if (var1 == this) {
         return 0;
      }

      if (var1.getClass() != this.getClass()) { if (var1.getClass().getName().equals(this.getClass().getName())) {
            return this.iValue - this.getValueInOtherClassLoader(var1);
         }

         StringBuffer stringBuffer = new StringBuffer().append("Different enum class '");
         final java.lang.Class javaType2 = var1.getClass();

         throw new ClassCastException(stringBuffer.append(ClassUtils.method_56ecbb28e387(javaType2, xorValue2)).append("'").toString());
      }

      return this.iValue - ((ValuedEnum)var1).iValue;
   }

   private int getValueInOtherClassLoader(Object var1) {
      try {
         Class owner = var1.getClass();

         return ((Integer)owner.getMethod(RuntimeSymbolResolver.b("getValue", owner, null), null).invoke(var1, null));
      } catch (NoSuchMethodException noSuchMethodException) {
      } catch (IllegalAccessException illegalAccessException) {
      } catch (InvocationTargetException invocationTargetException) {
      }

      throw new IllegalStateException("This should not happen");
   }

   public String toString() {
      long xorValue3 = (b ^ 46787567633223L) ^ 82590309115776L;
      Enum.getEnumControlState();
      if (this.iToString == null) {
         String var6 = ClassUtils.method_56ecbb28e387(this.getEnumClass(), xorValue3);
         StringBuffer stringBuffer2 = new StringBuffer().append(var6).append("[");

         stringBuffer2 = stringBuffer2.append(this.getName()).append("=");

         this.iToString = stringBuffer2.append(this.getValue()).append("]").toString();
      }

      return this.iToString;
   }

   private static IllegalArgumentException a(IllegalArgumentException illegalArgumentException) {
      return illegalArgumentException;
   }
}
