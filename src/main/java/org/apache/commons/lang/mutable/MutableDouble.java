package org.apache.commons.lang.mutable;

import me.frep.vulcan.spigot.PermutedKeyState;
import org.apache.commons.lang.math.NumberUtils;

public class MutableDouble extends Number implements Comparable, Mutable {
   private static final long serialVersionUID = 1587163916L;
   private double value;
   private static final long a = PermutedKeyState.createTransform(6313823847058087470L, -5420072016646986795L, null).advanceAndExtract(273565282690023L);

   public MutableDouble() {
   }

   public MutableDouble(double value2) {
      this.value = value2;
   }

   public MutableDouble(Number var1) {
      this.value = var1.doubleValue();
   }

   public MutableDouble(String var1) {
      this.value = Double.parseDouble(var1);
   }

   public Object getValue(long var1) {
      return new Double(this.value);
   }

   public void setValue(double var1) {
      this.value = var1;
   }

   public void setValue(Object var1) {
      this.setValue(((Number)var1).doubleValue());
   }

   public boolean isNaN() {
      return Double.isNaN(this.value);
   }

   public boolean isInfinite() {
      return Double.isInfinite(this.value);
   }

   public void increment() {
      this.value++;
   }

   public void decrement() {
      this.value--;
   }

   public void add(double var1) {
      this.value += var1;
   }

   public void method_ff4c3e1d5f91(Number var1) {
      this.value = this.value + var1.doubleValue();
   }

   public void method_95ae6bbf2482(double var1) {
      this.value -= var1;
   }

   public void subtract(Number var1) {
      this.value = this.value - var1.doubleValue();
   }

   public int intValue() {
      return (int)this.value;
   }

   public long longValue() {
      return (long)this.value;
   }

   public float floatValue() {
      return (float)this.value;
   }

   public double doubleValue() {
      return this.value;
   }

   public Double toDouble() {
      return new Double(this.doubleValue());
   }

   public boolean equals(Object var1) {
      return var1 instanceof MutableDouble && Double.doubleToLongBits(((MutableDouble)var1).value) == Double.doubleToLongBits(this.value);
   }

   public int hashCode() {
      long var1 = Double.doubleToLongBits(this.value);
      return (int)(var1 ^ var1 >>> 32);
   }

   public int compareTo(Object var1) {
      long xorValue = (a ^ 128411799150486L) ^ 93340939622783L;

      double value4 = ((MutableDouble)var1).value;
      double value5 = this.value;

      final double var10004Arg2 = value4;
      java.lang.Double var10004Arg1 = new Double(value5);
      java.lang.Long var10004Arg0 = new Long(xorValue);

      return NumberUtils.method_d195f848b52f(var10004Arg0, var10004Arg1, var10004Arg2);
   }

   public String toString() {
      return String.valueOf(this.value);
   }

   private static NumberFormatException a(NumberFormatException numberFormatException) {
      return numberFormatException;
   }
}
