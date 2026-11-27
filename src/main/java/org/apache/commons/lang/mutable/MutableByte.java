package org.apache.commons.lang.mutable;

import me.frep.vulcan.spigot.PermutedKeyState;

public class MutableByte extends Number implements Comparable, Mutable {
   private static final long serialVersionUID = -1585823265L;
   private byte value;
   private static final long a = PermutedKeyState.createTransform(-8814823497564071423L, -4879019906143895621L, null).advanceAndExtract(269369004862627L);

   public MutableByte() {
   }

   public MutableByte(byte value2) {
      this.value = value2;
   }

   public MutableByte(Number var1) {
      this.value = var1.byteValue();
   }

   public MutableByte(String var1) {
      this.value = Byte.parseByte(var1);
   }

   public Object getValue(long var1) {
      return new Byte(this.value);
   }

   public void setValue(int value3) {
      
      this.value = (byte)value3;
   }

   public void setValue(Object var1) {
      
      this.setValue((((int)((Number)var1).byteValue())));
   }

   public void increment() {
      this.value++;
   }

   public void decrement() {
      this.value--;
   }

   public void add(int var1) {
      
      this.value = (byte)(this.value + var1);
   }

   public void method_63117baac9ad(Number var1) {
      
      this.value = (byte)(this.value + var1.byteValue());
   }

   public void method_c8a0fe7bd2e9(int var1) {
      
      this.value = (byte)(this.value - var1);
   }

   public void subtract(Number var1) {
      
      this.value = (byte)(this.value - var1.byteValue());
   }

   public byte byteValue() {
      return this.value;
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

   public Byte toByte() {
      return new Byte(this.byteValue());
   }

   public boolean equals(Object var1) {
      return var1 instanceof MutableByte ? this.value == ((MutableByte)var1).byteValue() : false;
   }

   public int hashCode() {
      return this.value;
   }

   public int compareTo(Object var1) {

      byte value4 = ((MutableByte)var1).value;
      return this.value < value4 ? -1 : (this.value == value4 ? 0 : 1);
   }

   public String toString() {
      return String.valueOf(this.value);
   }

   private static NumberFormatException a(NumberFormatException numberFormatException) {
      return numberFormatException;
   }
}
