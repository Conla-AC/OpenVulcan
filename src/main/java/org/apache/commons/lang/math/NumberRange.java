package org.apache.commons.lang.math;

import java.io.Serializable;
import org.apache.commons.lang.text.StrBuilder;

public final class NumberRange extends Range implements Serializable {
   private static final long serialVersionUID = 71849363892710L;
   private final Number min;
   private final Number max;
   private transient int hashCode;
   private transient String toString;
   private static final long a = 140741909456163L;

   public NumberRange(Number var1) {
      super();
      Range.getRangeControlState();

      this.hashCode = 0;
      this.toString = null;
      if (var1 == null) {
         throw new IllegalArgumentException("The number must not be null");
      }

      if (!(var1 instanceof Comparable)) {
         throw new IllegalArgumentException("The number must implement Comparable");
      }

      if (var1 instanceof Double && ((Double)var1).isNaN() || var1 instanceof Float && ((Float)var1).isNaN()) {
         throw new IllegalArgumentException("The number must not be NaN");
      }

      this.min = var1;
      this.max = var1;
   }

   public NumberRange(Number var1, Number var2) {
      super();
      Range.getRangeControlState();

      this.hashCode = 0;
      this.toString = null;
      if (var1 != null && var2 != null) {
         if (var1.getClass() != var2.getClass()) {
            throw new IllegalArgumentException("The numbers must be of the same type");
         }

         if (!(var1 instanceof Comparable)) {
            throw new IllegalArgumentException("The numbers must implement Comparable");
         }

         if (var1 instanceof Double) {
            if (((Double)var1).isNaN() || ((Double)var2).isNaN()) {
               throw new IllegalArgumentException("The number must not be NaN");
            }
         } else if (var1 instanceof Float && (((Float)var1).isNaN() || ((Float)var2).isNaN())) {
            throw new IllegalArgumentException("The number must not be NaN");
         }

         int var6 = ((Comparable)var1).compareTo(var2);
         if (var6 == 0) {
            this.min = var1;
            this.max = var1;
         } else if (var6 > 0) {
            this.min = var2;
            this.max = var1;
         } else {
            this.min = var1;
            this.max = var2;
         }
      } else {
         throw new IllegalArgumentException("The numbers must not be null");
      }
   }

   public Number getMinimumNumber(long var1) {
      return this.min;
   }

   public Number getMaximumNumber(long var1) {
      return this.max;
   }

   public boolean containsNumber(long var1, Number var3) {
      Range.getRangeControlState();

      if (var1 > 0L && var3 == null) {
         return false;
      }

      if (var3.getClass() != this.min.getClass()) {
         throw new IllegalArgumentException("The number must be of the same type as the range numbers");
      }

      int var12 = ((Comparable)this.min).compareTo(var3);
      int var13 = ((Comparable)this.max).compareTo(var3);
      int var14 = var12;
      if (var1 > 0L) {
         if (var12 > 0) {
            return false;
         }

         var14 = var13;
      }

      return var14 >= 0;
   }

   public boolean equals(Object var1) {
      Range.getRangeControlState();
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
      Range.getRangeControlState();
      if (this.hashCode == 0) {
         this.hashCode = 17;
         this.hashCode = 37 * this.hashCode + this.getClass().hashCode();
         this.hashCode = 37 * this.hashCode + this.min.hashCode();
         this.hashCode = 37 * this.hashCode + this.max.hashCode();
      }

      return this.hashCode;
   }

   public String toString() {
      long xorValue = a ^ 56333113922656L;
      long xorValue2 = xorValue ^ 14042140188799L;
      long xorValue3 = xorValue ^ 80338285961265L;
      long xorValue4 = xorValue ^ 138654938223336L;
      Range.getRangeControlState();
      if (this.toString == null) {
         StrBuilder strBuilder = new StrBuilder(32);

         strBuilder.method_3b70779378b4(xorValue2, "Range[");

         strBuilder.method_0403f648e3c4(this.min, xorValue4);

         java.lang.Long var10004Slot1 = new Long(xorValue3);
         java.lang.Integer var10004Slot0 = new Integer(44);

         strBuilder.method_c030eca8aad1(var10004Slot0, var10004Slot1);

         strBuilder.method_0403f648e3c4(this.max, xorValue4);

         java.lang.Long var10004Slot1_ = new Long(xorValue3);
         java.lang.Integer var10004Slot0_ = new Integer(93);

         strBuilder.method_c030eca8aad1(var10004Slot0_, var10004Slot1_);
         this.toString = strBuilder.toString();
      }

      return this.toString;
   }

   private static IllegalArgumentException a(IllegalArgumentException illegalArgumentException) {
      return illegalArgumentException;
   }
}
