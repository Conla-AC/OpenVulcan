package org.apache.commons.lang.mutable;

import java.io.Serializable;
import me.frep.vulcan.spigot.PermutedKeyState;
import org.apache.commons.lang.BooleanUtils;

public class MutableBoolean implements Mutable, Serializable, Comparable {
   private static final long serialVersionUID = -4830728138360036487L;
   private boolean value;
   private static final long a = PermutedKeyState.createTransform(-2404800756664648400L, -7269912336163961207L, null).advanceAndExtract(81752353153517L);

   public MutableBoolean() {
   }

   public MutableBoolean(boolean value2) {
      this.value = value2;
   }

   public MutableBoolean(Boolean value3) {
      this.value = value3;
   }

   public Object getValue(long xorInput) {
      long xorValue = xorInput ^ 102846796609583L;

      final boolean value4 = this.value;
      java.lang.Long var10003Arg0 = new Long(xorValue);

      return BooleanUtils.method_dcb7879f918d(var10003Arg0, value4);
   }

   public void method_63117baac9ad(boolean value5) {
      this.value = value5;
   }

   public void setValue(Object var1) {
      this.method_63117baac9ad((((boolean)((Boolean)var1))));
   }

   public boolean isTrue(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      return (this.value ? 1 : 0) == 1;
   }

   public boolean isFalse(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      return !this.value;
   }

   public boolean booleanValue() {
      return this.value;
   }

   public Boolean toBoolean(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue2 = var7 ^ 21195922751803L;

      final boolean value6 = this.value;
      java.lang.Long var10003Arg0_ = new Long(xorValue2);

      return BooleanUtils.method_dcb7879f918d(var10003Arg0_, value6);
   }

   public boolean equals(Object var1) { if (var1 instanceof MutableBoolean) {
         boolean value7 = this.value;
         MutableBoolean mutableBoolean = (MutableBoolean)var1;

         return value7 == mutableBoolean.booleanValue();
      }

      return false;
   }

   public int hashCode() {
      return this.value ? Boolean.TRUE.hashCode() : Boolean.FALSE.hashCode();
   }

   public int compareTo(Object var1) {
      boolean value8 = ((MutableBoolean)var1).value;
      return this.value == value8 ? 0 : (this.value ? 1 : -1);
   }

   public String toString() {
      return String.valueOf(this.value);
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
