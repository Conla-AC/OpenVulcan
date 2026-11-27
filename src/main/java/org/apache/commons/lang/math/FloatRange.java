package org.apache.commons.lang.math;

import java.io.Serializable;

public final class FloatRange extends Range implements Serializable {
   private static final long serialVersionUID = 71849363892750L;
   private final float min;
   private final float max;
   private transient Float minObject = null;
   private transient Float maxObject;
   private transient int hashCode;
   private transient String toString;
   private static final long a = 2212535867137L;

   public FloatRange(float var1) {
      this.maxObject = null;
      this.hashCode = 0;
      Range.getRangeControlState();
      this.toString = null;
      if (Float.isNaN(var1)) {
         throw new IllegalArgumentException("The number must not be NaN");
      }

      this.min = var1;
      this.max = var1;
   }

   public FloatRange(Number var1) {
      Range.getRangeControlState();
      this.maxObject = null;
      this.hashCode = 0;
      this.toString = null;
      if (var1 == null) {
         throw new IllegalArgumentException("The number must not be null");
      }

      this.min = var1.floatValue();
      this.max = var1.floatValue();
      if ((Float.isNaN(this.min) || Float.isNaN(this.max))) {
         throw new IllegalArgumentException("The number must not be NaN");
      }
      if (var1 instanceof Float) {
         this.minObject = (Float)var1;
         this.maxObject = (Float)var1;
      }
   }

   public FloatRange(float var1, float var2) {
      super();
      Range.getRangeControlState();

      this.minObject = null;
      this.maxObject = null;
      this.hashCode = 0;
      this.toString = null;
      if (!Float.isNaN(var1) && !Float.isNaN(var2)) {
         if (var2 < var1) {
            this.min = var2;
            this.max = var1;
         } else {
            this.min = var1;
            this.max = var2;
         }
      } else {
         throw new IllegalArgumentException("The numbers must not be NaN");
      }
   }

   public FloatRange(Number var1, Number var2) {
      super();
      Range.getRangeControlState();

      this.minObject = null;
      this.maxObject = null;
      this.hashCode = 0;
      this.toString = null;
      if (var1 != null && var2 != null) {
         float var6 = var1.floatValue();
         float var7 = var2.floatValue();
         if (!Float.isNaN(var6) && !Float.isNaN(var7)) {
            if (var7 < var6) {
               this.min = var7;
               this.max = var6;
               if (var2 instanceof Float) {
                  this.minObject = (Float)var2;
               }

               if (var1 instanceof Float) {
                  this.maxObject = (Float)var1;
               }
            } else {
               this.min = var6;
               this.max = var7;
               if (var1 instanceof Float) {
                  this.minObject = (Float)var1;
               }

               if (var2 instanceof Float) {
                  this.maxObject = (Float)var2;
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
         this.minObject = new Float(this.min);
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
      return this.min;
   }

   public Number getMaximumNumber(long var1) {
      Range.getRangeControlState();
      if (this.maxObject == null) {
         this.maxObject = new Float(this.max);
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
      return this.max;
   }

   public boolean containsNumber(long xorInput, Number var3) {
      long xorValue = xorInput ^ 55954235811613L;
      if (var3 == null) {
         return false;
      }

      final float var10004Arg1 = var3.floatValue();
      java.lang.Long var10004Arg0 = new Long(xorValue);

      return this.containsFloat(var10004Arg0, var10004Arg1);
   }

   public boolean containsFloat(long var1, float var3) {
      Range.getRangeControlState();
      float var13;
      int var10000 = (var13 = var3 - this.min) == 0.0F ? 0 : (var13 < 0.0F ? -1 : 1);
      if (var1 > 0L) {
         if (var10000 < 0) {
            return false;
         }

         float var14;
         var10000 = (var14 = var3 - this.max) == 0.0F ? 0 : (var14 < 0.0F ? -1 : 1);
      }

      return var10000 <= 0;
   }

   public boolean containsRange(Range range, long xorInput2) {
      long xorValue2 = xorInput2 ^ 71839812571032L;
      long xorValue3 = xorInput2 ^ 1303649965900L;
      long xorValue4 = xorInput2 ^ 41684600198835L;
      Range.getRangeControlState();
      if (range == null) {
         return false;
      }

      java.lang.Float var10004Slot1 = new Float(range.getMinimumFloat(xorValue3));
      java.lang.Long var10004Slot0 = new Long(xorValue4);

      if (this.containsFloat(var10004Slot0, var10004Slot1)) {
         java.lang.Float var10004Slot1__ = new Float(range.getMaximumFloat(xorValue2));
         java.lang.Long var10004Slot0__ = new Long(xorValue4);

         if (this.containsFloat(var10004Slot0__, var10004Slot1__)) {
            return true;
         }
      }

      return false;
   }

   public boolean overlapsRange(long xorInput3, Range range) {
      long xorValue5 = xorInput3 ^ 75109743167791L;
      long xorValue6 = xorInput3 ^ 106142295509200L;
      long xorValue7 = xorInput3 ^ 75109743167791L;
      Range.getRangeControlState();

      java.lang.Float var10004Slot1_ = new Float(this.min);
      java.lang.Long var10004Slot0_ = new Long(xorValue5);

      if (!range.containsFloat(var10004Slot0_, var10004Slot1_)) {
         java.lang.Float var10004Slot1___ = new Float(this.max);
         java.lang.Long var10004Slot0___ = new Long(xorValue5);

         if (!range.containsFloat(var10004Slot0___, var10004Slot1___)) {
            java.lang.Float var10004Slot1____ = new Float(range.getMinimumFloat(xorValue6));
            java.lang.Long var10004Slot0____ = new Long(xorValue7);

            if (!this.containsFloat(var10004Slot0____, var10004Slot1____)) {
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

      if (!(var1 instanceof FloatRange)) {
         return false;
      }

      FloatRange floatRange = (FloatRange)var1;
      return Float.floatToIntBits(this.min) == Float.floatToIntBits(floatRange.min)
      && Float.floatToIntBits(this.max) == Float.floatToIntBits(floatRange.max);
   }

   public int hashCode() {
      Range.getRangeControlState();
      if (this.hashCode == 0) {
         this.hashCode = 17;
         this.hashCode = 37 * this.hashCode + this.getClass().hashCode();
         this.hashCode = 37 * this.hashCode + Float.floatToIntBits(this.min);
         this.hashCode = 37 * this.hashCode + Float.floatToIntBits(this.max);
      }

      return this.hashCode;
   }

   public String toString() {
      Range.getRangeControlState();
      if (this.toString == null) {
         StringBuffer stringBuffer = new StringBuffer(32);
         stringBuffer.append("Range[");
         stringBuffer.append(this.min);
         stringBuffer.append(',');
         stringBuffer.append(this.max);
         stringBuffer.append(']');
         this.toString = stringBuffer.toString();
      }

      return this.toString;
   }

   private static IllegalArgumentException a(IllegalArgumentException illegalArgumentException) {
      return illegalArgumentException;
   }
}
