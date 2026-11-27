package org.apache.commons.lang;
import org.apache.commons.lang.text.StrBuilder;

/** @deprecated */
public final class NumberRange {
   private final Number min;
   private final Number max;
   private static final long a = 80081796782337L;

   public NumberRange(Number var1) {
      super();

      if (var1 == null) {
         throw new NullPointerException("The number must not be null");
      }

      this.min = var1;
      this.max = var1;
   }

   public NumberRange(Number var1, Number max2) {
      super();

      if (var1 == null) {
         throw new NullPointerException("The minimum value must not be null");
      }

      if (max2 == null) {
         throw new NullPointerException("The maximum value must not be null");
      }

      if (max2.doubleValue() < var1.doubleValue()) {
         this.min = this.max = var1;
      } else {
         this.min = var1;
         this.max = max2;
      }
   }

   public Number getMinimum() {
      return this.min;
   }

   public Number getMaximum() {
      return this.max;
   }

   public boolean includesNumber(Number var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;

      if (var1 == null) {
         return false;
      }

      double var14;
      int var10000 = (var14 = this.min.doubleValue() - var1.doubleValue()) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
      if (var9 >= 0L) {
         if (var10000 > 0) {
            return false;
         }

         double var15;
         var10000 = (var15 = this.max.doubleValue() - var1.doubleValue()) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
      }

      return var10000 >= 0;
   }

   public boolean includesRange(long var1, NumberRange numberRange) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue = var8 ^ 129219297128781L;

      boolean var10000 = this.includesNumber(numberRange.min, xorValue);
      if (var8 > 0L) {
         if (!var10000) {
            return false;
         }

         var10000 = this.includesNumber(numberRange.max, xorValue);
      }

      return var10000;
   }

   public boolean overlaps(long var1, NumberRange numberRange) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue2 = var9 ^ 34085103161605L;
      long xorValue3 = var9 ^ 37741072365897L;

      return ((numberRange.includesNumber(this.min, xorValue2) || numberRange.includesNumber(this.max, xorValue2)) || this.includesRange(xorValue3, numberRange));
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      }

      if (!(var1 instanceof NumberRange)) {
         return false;
      }

      NumberRange numberRange = (NumberRange)var1;
      return this.min.equals(numberRange.min) && this.max.equals(numberRange.max);
   }

   public int hashCode() {
      int var1 = 17;
      var1 = 37 * var1 + this.min.hashCode();
      return 37 * var1 + this.max.hashCode();
   }

   public String toString() {
      long xorValue4 = a ^ 43969984965277L;
      long xorValue5 = xorValue4 ^ 96599871762223L;
      long xorValue6 = xorValue4 ^ 106451865656822L;

      StrBuilder strBuilder = new StrBuilder();
      if (this.min.doubleValue() < 0.0) {
         java.lang.Long var10004Slot1 = new Long(xorValue5);
         java.lang.Integer var10004Slot0 = new Integer(40);

         StrBuilder strBuilder3 = strBuilder.method_c030eca8aad1(var10004Slot0, var10004Slot1).method_0403f648e3c4(this.min, xorValue6);

         java.lang.Long var10004Slot1_ = new Long(xorValue5);
         java.lang.Integer var10004Slot0_ = new Integer(41);

         strBuilder3.method_c030eca8aad1(var10004Slot0_, var10004Slot1_);
      } else {
         strBuilder.method_0403f648e3c4(this.min, xorValue6);
      }

      java.lang.Long var23Slot1 = new Long(xorValue5);
      java.lang.Integer var23Slot0 = new Integer(45);

      strBuilder.method_c030eca8aad1(var23Slot0, var23Slot1);
      if (this.max.doubleValue() < 0.0) {
         java.lang.Long var23Slot1_ = new Long(xorValue5);
         java.lang.Integer var23Slot0_ = new Integer(40);

         StrBuilder strBuilder5 = strBuilder.method_c030eca8aad1(var23Slot0_, var23Slot1_).method_0403f648e3c4(this.max, xorValue6);

         java.lang.Long var23Slot1__ = new Long(xorValue5);
         java.lang.Integer var23Slot0__ = new Integer(41);

         strBuilder5.method_c030eca8aad1(var23Slot0__, var23Slot1__);
      } else {
         strBuilder.method_0403f648e3c4(this.max, xorValue6);
      }

      return strBuilder.toString();
   }

   private static NullPointerException a(NullPointerException nullPointerException) {
      return nullPointerException;
   }
}
