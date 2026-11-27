package org.apache.commons.lang.mutable;

import me.frep.vulcan.spigot.PermutedKeyState;

public class MutableShort extends Number implements Comparable, Mutable {
   private static final long serialVersionUID = -2135791679L;
   private short value;
   private static int[] Vulcan_I;
   private static final long a = PermutedKeyState.createTransform(-1156812847632557234L, -6589560419529269719L, null).advanceAndExtract(117886375429927L);

   public MutableShort() {
   }

   public MutableShort(short value2) {
      this.value = value2;
   }

   public MutableShort(Number var1) {
      this.value = var1.shortValue();
   }

   public MutableShort(String var1) {
      this.value = Short.parseShort(var1);
   }

   public Object getValue(long var1) {
      return new Short(this.value);
   }

   public void setValue(int value3) {
      this.value = (short)value3;
   }

   public void setValue(Object var1) {
      this.setValue((((int)((Number)var1).shortValue())));
   }

   public void increment() {
      this.value++;
   }

   public void decrement() {
      this.value--;
   }

   public void add(int var1) {
      this.value = (short)(this.value + var1);
   }

   public void method_00f2eda524d9(Number var1) {
      this.value = (short)(this.value + var1.shortValue());
   }

   public void subtract(int var1) {
      this.value = (short)(this.value - var1);
   }

   public void method_02770f516353(Number var1) {
      this.value = (short)(this.value - var1.shortValue());
   }

   public short shortValue() {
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

   public Short toShort() {
      return new Short(this.shortValue());
   }

   public boolean equals(Object var1) {
      return var1 instanceof MutableShort ? this.value == ((MutableShort)var1).shortValue() : false;
   }

   public int hashCode() {
      return this.value;
   }

   public int compareTo(Object var1) {
      short value4 = ((MutableShort)var1).value;
      return this.value < value4 ? -1 : (this.value == value4 ? 0 : 1);
   }

   public String toString() {
      return String.valueOf(this.value);
   }

   public static void setMutableShortControlState(int[] intArray) {
      Vulcan_I = intArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_4b7e6a0cbb84(int[] intArray) {
      setMutableShortControlState(intArray);
   }

   public static int[] getMutableShortControlState() {
      return Vulcan_I;
   }

   // Legacy entry retained for reflective and external callers.
   public static int[] method_97f7575a70cd() {
      return getMutableShortControlState();
   }

   private static NumberFormatException a(NumberFormatException numberFormatException) {
      return numberFormatException;
   }
}
