package org.apache.commons.lang.mutable;

import me.frep.vulcan.spigot.PermutedKeyState;

public class MutableInt extends Number implements Comparable, Mutable {
   private static final long serialVersionUID = 512176391864L;
   private int value;
   private static final long a = PermutedKeyState.createTransform(1982433935362132848L, 776143040009756386L, null).advanceAndExtract(226420481754199L);

   public MutableInt() {
   }

   public MutableInt(int value2) {
      this.value = value2;
   }

   public MutableInt(Number var1) {
      this.value = var1.intValue();
   }

   public MutableInt(String var1) {
      this.value = Integer.parseInt(var1);
   }

   public Object getValue(long var1) {
      return new Integer(this.value);
   }

   public void setValue(int value3) {
      
      this.value = value3;
   }

   public void setValue(Object var1) {
      
      this.setValue(((Number)var1).intValue());
   }

   public void increment() {
      this.value++;
   }

   public void decrement() {
      this.value--;
   }

   public void add(int var1) {
      
      this.value += var1;
   }

   public void method_b579aec915c5(Number var1) {
      
      this.value = this.value + var1.intValue();
   }

   public void subtract(int var1) {
      
      this.value -= var1;
   }

   public void method_e06d0f90c5c6(Number var1) {
      
      this.value = this.value - var1.intValue();
   }

   public int intValue() {
      return this.value;
   }

   public long longValue() {
      return this.value;
   }

   public float floatValue() {
      return this.value;
   }

   public double doubleValue() {
      return this.value;
   }

   public Integer toInteger() {
      return new Integer(this.intValue());
   }

   public boolean equals(Object var1) {
      return var1 instanceof MutableInt ? this.value == ((MutableInt)var1).intValue() : false;
   }

   public int hashCode() {
      return this.value;
   }

   public int compareTo(Object var1) {

      int value4 = ((MutableInt)var1).value;
      return this.value < value4 ? -1 : (this.value == value4 ? 0 : 1);
   }

   public String toString() {
      return String.valueOf(this.value);
   }

   private static NumberFormatException a(NumberFormatException numberFormatException) {
      return numberFormatException;
   }
}
