package org.apache.commons.lang.mutable;

import me.frep.vulcan.spigot.PermutedKeyState;
import org.apache.commons.lang.math.NumberUtils;

public class MutableFloat extends Number implements Comparable, Mutable {
   private static final long serialVersionUID = 5787169186L;
   private float value;
   private static final long a = PermutedKeyState.createTransform(-9146429650994608709L, -420415070710476351L, null).advanceAndExtract(9082479420089L);

   public MutableFloat() {
   }

   public MutableFloat(float value2) {
      this.value = value2;
   }

   public MutableFloat(Number var1) {
      this.value = var1.floatValue();
   }

   public MutableFloat(String var1) {
      this.value = Float.parseFloat(var1);
   }

   public Object getValue(long var1) {
      return new Float(this.value);
   }

   public void setValue(float var1) {
      this.value = var1;
   }

   public void setValue(Object var1) {
      this.setValue(((Number)var1).floatValue());
   }

   public boolean isNaN() {
      return Float.isNaN(this.value);
   }

   public boolean isInfinite() {
      return Float.isInfinite(this.value);
   }

   public void increment() {
      this.value++;
   }

   public void decrement() {
      this.value--;
   }

   public void add(float var1) {
      this.value += var1;
   }

   public void method_faf46c35252c(Number var1) {
      this.value = this.value + var1.floatValue();
   }

   public void method_ba51f3029a22(float var1) {
      this.value -= var1;
   }

   public void subtract(Number var1) {
      this.value = this.value - var1.floatValue();
   }

   public int intValue() {
      return (int)this.value;
   }

   public long longValue() {
      return (long)this.value;
   }

   public float floatValue() {
      return this.value;
   }

   public double doubleValue() {
      return this.value;
   }

   public Float toFloat() {
      return new Float(this.floatValue());
   }

   public boolean equals(Object var1) {
      return var1 instanceof MutableFloat && Float.floatToIntBits(((MutableFloat)var1).value) == Float.floatToIntBits(this.value);
   }

   public int hashCode() {
      return Float.floatToIntBits(this.value);
   }

   public int compareTo(Object var1) {
      long xorValue = (a ^ 127785623894505L) ^ 79026405422411L;

      float value4 = ((MutableFloat)var1).value;
      float value5 = this.value;

      java.lang.Float var10004Arg1 = new Float(value4);
      java.lang.Float var10004Arg0 = new Float(value5);

      return NumberUtils.compare(var10004Arg0, var10004Arg1, xorValue);
   }

   public String toString() {
      return String.valueOf(this.value);
   }

   private static NumberFormatException a(NumberFormatException numberFormatException) {
      return numberFormatException;
   }
}
