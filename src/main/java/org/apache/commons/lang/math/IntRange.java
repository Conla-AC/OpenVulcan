package org.apache.commons.lang.math;

import java.io.Serializable;
import org.apache.commons.lang.text.StrBuilder;

public final class IntRange extends Range implements Serializable {
   private static final long serialVersionUID = 71849363892730L;
   private final int min;
   private final int max;
   private transient Integer minObject = null;
   private transient Integer maxObject;
   private transient int hashCode;
   private transient String toString;
   private static final long a = 152982566036480L;

   public IntRange(int var1) {
      this.maxObject = null;
      this.hashCode = 0;
      this.toString = null;
      this.min = var1;
      this.max = var1;
   }

   public IntRange(Number var1) {
      super();
      Range.getRangeControlState();

      this.minObject = null;
      this.maxObject = null;
      this.hashCode = 0;
      this.toString = null;
      if (var1 == null) {
         throw new IllegalArgumentException("The number must not be null");
      }

      this.min = var1.intValue();
      this.max = var1.intValue();
      if (var1 instanceof Integer) {
         this.minObject = (Integer)var1;
         this.maxObject = (Integer)var1;
      }
   }

   public IntRange(int var1, int var2) {
      Range.getRangeControlState();
      this.maxObject = null;
      this.hashCode = 0;
      this.toString = null;
      if (var2 < var1) {
         this.min = var2;
         this.max = var1;
      } else {
         this.min = var1;
         this.max = var2;
      }
   }

   public IntRange(Number var1, Number var2) {
      this.maxObject = null;
      this.hashCode = 0;
      Range.getRangeControlState();
      this.toString = null;
      if (var1 != null && var2 != null) {
         int var6 = var1.intValue();
         int var7 = var2.intValue();
         if (var7 < var6) {
            this.min = var7;
            this.max = var6;
            if (var2 instanceof Integer) {
               this.minObject = (Integer)var2;
            }

            if (var1 instanceof Integer) {
               this.maxObject = (Integer)var1;
            }
         } else {
            this.min = var6;
            this.max = var7;
            if (var1 instanceof Integer) {
               this.minObject = (Integer)var1;
            }

            if (var2 instanceof Integer) {
               this.maxObject = (Integer)var2;
            }
         }
      } else {
         throw new IllegalArgumentException("The numbers must not be null");
      }
   }

   public Number getMinimumNumber(long var1) {
      Range.getRangeControlState();
      if (this.minObject == null) {
         this.minObject = new Integer(this.min);
      }

      return this.minObject;
   }

   public long getMinimumLong(long var1) {
      return this.min;
   }

   public int getMinimumInteger(long var1) {
      return this.min;
   }

   public double getMinimumDouble(long var1) {
      return this.min;
   }

   public float getMinimumFloat(long var1) {
      return this.min;
   }

   public Number getMaximumNumber(long var1) {
      Range.getRangeControlState();
      if (this.maxObject == null) {
         this.maxObject = new Integer(this.max);
      }

      return this.maxObject;
   }

   public long getMaximumLong(long var1) {
      return this.max;
   }

   public int getMaximumInteger(long var1) {
      return this.max;
   }

   public double getMaximumDouble(long var1) {
      return this.max;
   }

   public float getMaximumFloat(long var1) {
      return this.max;
   }

   public boolean containsNumber(long xorInput, Number var3) {
      long xorValue = xorInput ^ 136969670497287L;
      if (var3 == null) {
         return false;
      }

      int var10001 = var3.intValue();

      java.lang.Integer var10004Arg0 = new Integer(var10001);

      return this.containsInteger((int)var10004Arg0, xorValue);
   }

   public boolean containsInteger(int var1, long var2) {
      Range.getRangeControlState();
      return var1 >= this.min && var1 <= this.max;
   }

   public boolean containsRange(Range range, long xorInput2) {
      long xorValue2 = xorInput2 ^ 86547262829340L;
      long xorValue3 = xorInput2 ^ 118300899993001L;
      long xorValue4 = xorInput2 ^ 123413439956754L;
      Range.getRangeControlState();
      if (range == null) {
         return false;
      }

      int var10001 = range.getMinimumInteger(xorValue2);

      java.lang.Long var10004Slot1 = new Long(xorValue3);
      java.lang.Integer var10004Slot0 = new Integer(var10001);

      if (this.containsInteger((int)(var10004Slot0), (long)(var10004Slot1))) {
         var10001 = range.getMaximumInteger(xorValue4);

         java.lang.Long var10004Slot1___ = new Long(xorValue3);
         java.lang.Integer var10004Slot0___ = new Integer(var10001);

         if (this.containsInteger((int)(var10004Slot0___), (long)(var10004Slot1___))) {
            return true;
         }
      }

      return false;
   }

   public boolean overlapsRange(long xorInput3, Range range) {
      long xorValue5 = xorInput3 ^ 51747655347328L;
      long xorValue6 = xorInput3 ^ 11264513866293L;
      long xorValue7 = xorInput3 ^ 11264513866293L;
      Range.getRangeControlState();
      int var10001 = this.min;

      java.lang.Long var10004Slot1_ = new Long(xorValue7);
      java.lang.Integer var10004Slot0_ = new Integer(var10001);

      if (!range.method_ff7541db7f4d(var10004Slot0_, var10004Slot1_)) {
         var10001 = this.max;

         java.lang.Long var10004Slot1____ = new Long(xorValue7);
         java.lang.Integer var10004Slot0____ = new Integer(var10001);

         if (!range.method_ff7541db7f4d(var10004Slot0____, var10004Slot1____)) {
            var10001 = range.getMinimumInteger(xorValue5);

            java.lang.Long var10004Slot1_____ = new Long(xorValue6);
            java.lang.Integer var10004Slot0_____ = new Integer(var10001);

            if (!this.containsInteger((int)(var10004Slot0_____), (long)(var10004Slot1_____))) {
               return false;
            }
         }
      }

      return true;
   }

   public boolean equals(Object var1) {
      Range.getRangeControlState();
      if (var1 == this) {
         return true;
      }

      if (!(var1 instanceof IntRange)) {
         return false;
      }

      IntRange intRange = (IntRange)var1;
      return this.min == intRange.min && this.max == intRange.max;
   }

   public int hashCode() {
      Range.getRangeControlState();
      if (this.hashCode == 0) {
         this.hashCode = 17;
         this.hashCode = 37 * this.hashCode + this.getClass().hashCode();
         this.hashCode = 37 * this.hashCode + this.min;
         this.hashCode = 37 * this.hashCode + this.max;
      }

      return this.hashCode;
   }

   public String toString() {
      long xorValue8 = a ^ 118014053458727L;
      long xorValue9 = xorValue8 ^ 80631425678502L;
      long xorValue10 = xorValue8 ^ 13749016870120L;
      long xorValue11 = xorValue8 ^ 133104037177539L;
      Range.getRangeControlState();
      if (this.toString == null) {
         StrBuilder strBuilder = new StrBuilder(32);

         strBuilder.method_3b70779378b4(xorValue9, "Range[");

         java.lang.Integer var10004Slot1__ = new Integer(this.min);
         java.lang.Long var10004Slot0__ = new Long(xorValue11);

         strBuilder.method_e90d8bbded4e(var10004Slot0__, var10004Slot1__);

         java.lang.Long var10004Slot1______ = new Long(xorValue10);
         java.lang.Integer var10004Slot0______ = new Integer(44);

         strBuilder.method_c030eca8aad1(var10004Slot0______, var10004Slot1______);

         java.lang.Integer var10004Slot1_______ = new Integer(this.max);
         java.lang.Long var10004Slot0_______ = new Long(xorValue11);

         strBuilder.method_e90d8bbded4e(var10004Slot0_______, var10004Slot1_______);

         java.lang.Long var10004Slot1________ = new Long(xorValue10);
         java.lang.Integer var10004Slot0________ = new Integer(93);

         strBuilder.method_c030eca8aad1(var10004Slot0________, var10004Slot1________);
         this.toString = strBuilder.toString();
      }

      return this.toString;
   }

   public int[] toArray(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      Range.getRangeControlState();
      int[] intArray = new int[this.max - this.min + 1];
      int var11 = 0;

      while (var11 < intArray.length) {
         if (var7 > 0L) {
            intArray[var11] = this.min + var11;
            var11++;
         }
      }

      return intArray;
   }

   private static IllegalArgumentException a(IllegalArgumentException illegalArgumentException) {
      return illegalArgumentException;
   }
}
