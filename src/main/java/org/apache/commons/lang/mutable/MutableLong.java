package org.apache.commons.lang.mutable;

import me.frep.vulcan.spigot.PermutedKeyState;

public class MutableLong extends Number implements Comparable, Mutable {
   private static final long serialVersionUID = 62986528375L;
   private long value;
   private static final long a = PermutedKeyState.createTransform(760310781752932515L, -2722853338181741865L, null).advanceAndExtract(2420302913370L);

   public MutableLong() {
   }

   public MutableLong(long value2) {
      this.value = value2;
   }

   public MutableLong(Number var1) {
      this.value = var1.longValue();
   }

   public MutableLong(String var1) {
      this.value = Long.parseLong(var1);
   }

   public Object getValue(long var1) {
      return new Long(this.value);
   }

   public void setValue(long value3) {
      
      this.value = value3;
   }

   public void setValue(Object var1) {
      
      this.setValue(((Number)var1).longValue());
   }

   public void increment() {
      this.value++;
   }

   public void decrement() {
      this.value--;
   }

   public void add(long var1) {
      
      this.value += var1;
   }

   public void method_59667dda3802(Number var1) {
      
      this.value = this.value + var1.longValue();
   }

   public void subtract(long var1) {
      
      this.value -= var1;
   }

   public void method_f114ca03df2e(Number var1) {
      
      this.value = this.value - var1.longValue();
   }

   public int intValue() {
      return (int)this.value;
   }

   public long longValue() {
      return this.value;
   }

   public float floatValue() {
      return (float)this.value;
   }

   public double doubleValue() {
      return this.value;
   }

   public Long toLong() {
      return new Long(this.longValue());
   }

   public boolean equals(Object var1) {
      return var1 instanceof MutableLong ? this.value == ((MutableLong)var1).longValue() : false;
   }

   public int hashCode() {
      return (int)(this.value ^ this.value >>> 32);
   }

   public int compareTo(Object var1) {

      long value4 = ((MutableLong)var1).value;
      return this.value < value4 ? -1 : (this.value == value4 ? 0 : 1);
   }

   public String toString() {
      return String.valueOf(this.value);
   }

   private static NumberFormatException a(NumberFormatException numberFormatException) {
      return numberFormatException;
   }
}
