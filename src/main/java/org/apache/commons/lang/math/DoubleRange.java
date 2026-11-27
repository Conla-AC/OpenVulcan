package org.apache.commons.lang.math;

import java.io.Serializable;
import org.apache.commons.lang.text.StrBuilder;

public final class DoubleRange extends Range implements Serializable {
   private static final long serialVersionUID = 71849363892740L;
   private final double min;
   private final double max;
   private transient Double minObject = null;
   private transient Double maxObject;
   private transient int hashCode;
   private transient String toString;
   private static final long a = 93064174462553L;

   public DoubleRange(double var1) {
      super();
      Range.getRangeControlState();

      this.minObject = null;
      this.maxObject = null;
      this.hashCode = 0;
      this.toString = null;
      if (Double.isNaN(var1)) {
         throw new IllegalArgumentException("The number must not be NaN");
      }

      this.min = var1;
      this.max = var1;
   }

   public DoubleRange(Number var1) {
      super();
      Range.getRangeControlState();

      this.minObject = null;
      this.maxObject = null;
      this.hashCode = 0;
      this.toString = null;
      if (var1 == null) {
         throw new IllegalArgumentException("The number must not be null");
      }

      this.min = var1.doubleValue();
      this.max = var1.doubleValue();
      if ((Double.isNaN(this.min) || Double.isNaN(this.max))) {
         throw new IllegalArgumentException("The number must not be NaN");
      }
      if (var1 instanceof Double) {
         this.minObject = (Double)var1;
         this.maxObject = (Double)var1;
      }
   }

   public DoubleRange(double var1, double var3) {
      super();
      Range.getRangeControlState();

      this.minObject = null;
      this.maxObject = null;
      this.hashCode = 0;
      this.toString = null;
      if (!Double.isNaN(var1) && !Double.isNaN(var3)) {
         if (var3 < var1) {
            this.min = var3;
            this.max = var1;
         } else {
            this.min = var1;
            this.max = var3;
         }
      } else {
         throw new IllegalArgumentException("The numbers must not be NaN");
      }
   }

   public DoubleRange(Number var1, Number var2) {
      Range.getRangeControlState();
      this.maxObject = null;
      this.hashCode = 0;
      this.toString = null;
      if (var1 != null && var2 != null) {
         double var6 = var1.doubleValue();
         double var8 = var2.doubleValue();
         if (!Double.isNaN(var6) && !Double.isNaN(var8)) {
            if (var8 < var6) {
               this.min = var8;
               this.max = var6;
               if (var2 instanceof Double) {
                  this.minObject = (Double)var2;
               }

               if (var1 instanceof Double) {
                  this.maxObject = (Double)var1;
               }
            } else {
               this.min = var6;
               this.max = var8;
               if (var1 instanceof Double) {
                  this.minObject = (Double)var1;
               }

               if (var2 instanceof Double) {
                  this.maxObject = (Double)var2;
               }
            }
         } else {
            throw new IllegalArgumentException("The numbers must not be NaN");
         }
      } else {
         throw new IllegalArgumentException("The numbers must not be null");
      }
   }

   public Number getMinimumNumber(long var1) {
      Range.getRangeControlState();
      if (this.minObject == null) {
         this.minObject = new Double(this.min);
      }

      return this.minObject;
   }

   public long getMinimumLong(long var1) {
      return (long)this.min;
   }

   public int getMinimumInteger(long var1) {
      return (int)this.min;
   }

   public double getMinimumDouble(long var1) {
      return this.min;
   }

   public float getMinimumFloat(long var1) {
      return (float)this.min;
   }

   public Number getMaximumNumber(long var1) {
      Range.getRangeControlState();
      if (this.maxObject == null) {
         this.maxObject = new Double(this.max);
      }

      return this.maxObject;
   }

   public long getMaximumLong(long var1) {
      return (long)this.max;
   }

   public int getMaximumInteger(long var1) {
      return (int)this.max;
   }

   public double getMaximumDouble(long var1) {
      return this.max;
   }

   public float getMaximumFloat(long var1) {
      return (float)this.max;
   }

   public boolean containsNumber(long xorInput, Number var3) {
      long xorValue = xorInput ^ 88420918811415L;
      if (var3 == null) {
         return false;
      }

      final double var10004Arg1 = var3.doubleValue();
      java.lang.Long var10004Arg0 = new Long(xorValue);

      return this.containsDouble(var10004Arg0, var10004Arg1);
   }

   public boolean containsDouble(long var1, double var3) {
      Range.getRangeControlState();
      double var15;
      int var10000 = (var15 = var3 - this.min) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
      if (var1 > 0L) {
         if (var10000 < 0) {
            return false;
         }

         double var16;
         var10000 = (var16 = var3 - this.max) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
      }

      return var10000 <= 0;
   }

   public boolean containsRange(Range range, long xorInput2) {
      long xorValue2 = xorInput2 ^ 95280285033837L;
      long xorValue3 = xorInput2 ^ 78485005806265L;
      long xorValue4 = xorInput2 ^ 120892924043716L;
      Range.getRangeControlState();
      if (range == null) {
         return false;
      }

      java.lang.Double var10004Slot1 = new Double(range.getMinimumDouble(xorValue4));
      java.lang.Long var10004Slot0 = new Long(xorValue3);

      if (this.containsDouble(var10004Slot0, var10004Slot1)) {
         java.lang.Double var10004Slot1___ = new Double(range.getMaximumDouble(xorValue2));
         java.lang.Long var10004Slot0___ = new Long(xorValue3);

         if (this.containsDouble(var10004Slot0___, var10004Slot1___)) {
            return true;
         }
      }

      return false;
   }

   public boolean overlapsRange(long xorInput3, Range range) {
      long xorValue5 = xorInput3 ^ 42636620739877L;
      long xorValue6 = xorInput3 ^ 13560177311320L;
      long xorValue7 = xorInput3 ^ 42636620739877L;
      Range.getRangeControlState();

      java.lang.Double var10004Slot1_ = new Double(this.min);
      java.lang.Long var10004Slot0_ = new Long(xorValue7);

      if (!range.containsDouble(var10004Slot0_, var10004Slot1_)) {
         java.lang.Double var10004Slot1____ = new Double(this.max);
         java.lang.Long var10004Slot0____ = new Long(xorValue7);

         if (!range.containsDouble(var10004Slot0____, var10004Slot1____)) {
            java.lang.Double var10004Slot1_____ = new Double(range.getMinimumDouble(xorValue6));
            java.lang.Long var10004Slot0_____ = new Long(xorValue5);

            if (!this.containsDouble(var10004Slot0_____, var10004Slot1_____)) {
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

      if (!(var1 instanceof DoubleRange)) {
         return false;
      }

      DoubleRange doubleRange = (DoubleRange)var1;
      return Double.doubleToLongBits(this.min) == Double.doubleToLongBits(doubleRange.min)
      && Double.doubleToLongBits(this.max) == Double.doubleToLongBits(doubleRange.max);
   }

   public int hashCode() {
      Range.getRangeControlState();
      if (this.hashCode == 0) {
         this.hashCode = 17;
         this.hashCode = 37 * this.hashCode + this.getClass().hashCode();
         long var4 = Double.doubleToLongBits(this.min);
         this.hashCode = 37 * this.hashCode + (int)(var4 ^ var4 >> 32);
         var4 = Double.doubleToLongBits(this.max);
         this.hashCode = 37 * this.hashCode + (int)(var4 ^ var4 >> 32);
      }

      return this.hashCode;
   }

   public String toString() {
      long xorValue8 = a ^ 62571087375116L;
      long xorValue9 = xorValue8 ^ 26550136168452L;
      long xorValue10 = xorValue8 ^ 103293583319114L;
      long xorValue11 = xorValue8 ^ 37198669264049L;
      Range.getRangeControlState();
      if (this.toString == null) {
         StrBuilder strBuilder = new StrBuilder(32);

         strBuilder.method_3b70779378b4(xorValue9, "Range[");
         double var10001 = this.min;

         java.lang.Long var10004Slot1__ = new Long(xorValue11);
         java.lang.Double var10004Slot0__ = new Double(var10001);

         strBuilder.method_9227bad3783d(var10004Slot0__, var10004Slot1__);

         java.lang.Long var10004Slot1______ = new Long(xorValue10);
         java.lang.Integer var10004Slot0______ = new Integer(44);

         strBuilder.method_c030eca8aad1(var10004Slot0______, var10004Slot1______);
         var10001 = this.max;

         java.lang.Long var10004Slot1_______ = new Long(xorValue11);
         java.lang.Double var10004Slot0_______ = new Double(var10001);

         strBuilder.method_9227bad3783d(var10004Slot0_______, var10004Slot1_______);

         java.lang.Long var10004Slot1________ = new Long(xorValue10);
         java.lang.Integer var10004Slot0________ = new Integer(93);

         strBuilder.method_c030eca8aad1(var10004Slot0________, var10004Slot1________);
         this.toString = strBuilder.toString();
      }

      return this.toString;
   }

   private static IllegalArgumentException a(IllegalArgumentException illegalArgumentException) {
      return illegalArgumentException;
   }
}
