package org.apache.commons.lang.math;

import java.io.Serializable;
import org.apache.commons.lang.text.StrBuilder;

public final class LongRange extends Range implements Serializable {
   private static final long serialVersionUID = 71849363892720L;
   private final long min;
   private final long max;
   private transient Long minObject;
   private transient Long maxObject;
   private transient int hashCode;
   private transient String toString;
   private static final long a = 13680715537061L;

   public LongRange(long var1) {
      this.minObject = null;
      this.maxObject = null;
      this.hashCode = 0;
      this.toString = null;
      this.min = var1;
      this.max = var1;
   }

   public LongRange(Number var1) {
      Range.getRangeControlState();
      this.minObject = null;
      this.maxObject = null;
      this.hashCode = 0;
      this.toString = null;
      if (var1 == null) {
         throw new IllegalArgumentException("The number must not be null");
      }

      this.min = var1.longValue();
      this.max = var1.longValue();
      if (var1 instanceof Long) {
         this.minObject = (Long)var1;
         this.maxObject = (Long)var1;
      }
   }

   public LongRange(long var1, long var3) {
      super();
      Range.getRangeControlState();

      this.minObject = null;
      this.maxObject = null;
      this.hashCode = 0;
      this.toString = null;
      if (var3 < var1) {
         this.min = var3;
         this.max = var1;
      } else {
         this.min = var1;
         this.max = var3;
      }
   }

   public LongRange(Number var1, Number var2) {
      Range.getRangeControlState();
      this.minObject = null;
      this.maxObject = null;
      this.hashCode = 0;
      this.toString = null;
      if (var1 != null && var2 != null) {
         long var6 = var1.longValue();
         long var8 = var2.longValue();
         if (var8 < var6) {
            this.min = var8;
            this.max = var6;
            if (var2 instanceof Long) {
               this.minObject = (Long)var2;
            }

            if (var1 instanceof Long) {
               this.maxObject = (Long)var1;
            }
         } else {
            this.min = var6;
            this.max = var8;
            if (var1 instanceof Long) {
               this.minObject = (Long)var1;
            }

            if (var2 instanceof Long) {
               this.maxObject = (Long)var2;
            }
         }
      } else {
         throw new IllegalArgumentException("The numbers must not be null");
      }
   }

   public Number getMinimumNumber(long var1) {
      Range.getRangeControlState();
      if (this.minObject == null) {
         this.minObject = new Long(this.min);
      }

      return this.minObject;
   }

   public long getMinimumLong(long var1) {
      return this.min;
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
         this.maxObject = new Long(this.max);
      }

      return this.maxObject;
   }

   public long getMaximumLong(long var1) {
      return this.max;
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
      long xorValue = xorInput ^ 32261260537263L;
      if (var3 == null) {
         return false;
      }

      long var10001 = var3.longValue();

      java.lang.Long var10004Arg0 = new Long(var10001);

      return this.containsLong((long)var10004Arg0, xorValue);
   }

   public boolean containsLong(long var1, long var3) {
      Range.getRangeControlState();
      long var15;
      int var10000 = (var15 = var1 - this.min) == 0L ? 0 : (var15 < 0L ? -1 : 1);
      if (var3 >= 0L) {
         if (var10000 < 0) {
            return false;
         }

         long var16;
         var10000 = (var16 = var1 - this.max) == 0L ? 0 : (var16 < 0L ? -1 : 1);
      }

      return var10000 <= 0;
   }

   public boolean containsRange(Range range, long xorInput2) {
      long xorValue2 = xorInput2 ^ 18861363085488L;
      long xorValue3 = xorInput2 ^ 11397893823489L;
      long xorValue4 = xorInput2 ^ 88243734308403L;
      Range.getRangeControlState();
      if (range == null) {
         return false;
      }

      long var10001 = range.getMinimumLong(xorValue4);

      java.lang.Long var10004Slot1 = new Long(xorValue3);
      java.lang.Long var10004Slot0 = new Long(var10001);

      if (this.containsLong((long)(var10004Slot0), (long)(var10004Slot1))) {
         var10001 = range.getMaximumLong(xorValue2);

         java.lang.Long var10004Slot1___ = new Long(xorValue3);
         java.lang.Long var10004Slot0___ = new Long(var10001);

         if (this.containsLong((long)(var10004Slot0___), (long)(var10004Slot1___))) {
            return true;
         }
      }

      return false;
   }

   public boolean overlapsRange(long xorInput3, Range range) {
      long xorValue5 = xorInput3 ^ 118727612793757L;
      long xorValue6 = xorInput3 ^ 118727612793757L;
      long xorValue7 = xorInput3 ^ 54870122559919L;
      Range.getRangeControlState();
      long var10001 = this.min;

      java.lang.Long var10004Slot1_ = new Long(xorValue6);
      java.lang.Long var10004Slot0_ = new Long(var10001);

      if (!range.method_4dc680e5a99b(var10004Slot0_, var10004Slot1_)) {
         var10001 = this.max;

         java.lang.Long var10004Slot1____ = new Long(xorValue6);
         java.lang.Long var10004Slot0____ = new Long(var10001);

         if (!range.method_4dc680e5a99b(var10004Slot0____, var10004Slot1____)) {
            var10001 = range.getMinimumLong(xorValue7);

            java.lang.Long var10004Slot1_____ = new Long(xorValue5);
            java.lang.Long var10004Slot0_____ = new Long(var10001);

            if (!this.containsLong((long)(var10004Slot0_____), (long)(var10004Slot1_____))) {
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

      if (!(var1 instanceof LongRange)) {
         return false;
      }

      LongRange longRange = (LongRange)var1;
      return this.min == longRange.min && this.max == longRange.max;
   }

   public int hashCode() {
      Range.getRangeControlState();
      if (this.hashCode == 0) {
         this.hashCode = 17;
         this.hashCode = 37 * this.hashCode + this.getClass().hashCode();
         this.hashCode = 37 * this.hashCode + (int)(this.min ^ this.min >> 32);
         this.hashCode = 37 * this.hashCode + (int)(this.max ^ this.max >> 32);
      }

      return this.hashCode;
   }

   public String toString() {
      long xorValue8 = a ^ 4982445602253L;
      long xorValue9 = xorValue8 ^ 110893828512716L;
      long xorValue10 = xorValue8 ^ 36349339605890L;
      long xorValue11 = xorValue8 ^ 103411446462754L;
      Range.getRangeControlState();
      if (this.toString == null) {
         StrBuilder strBuilder = new StrBuilder(32);

         strBuilder.method_3b70779378b4(xorValue9, "Range[");
         long var10001 = this.min;

         java.lang.Long var10004Slot1__ = new Long(xorValue11);
         java.lang.Long var10004Slot0__ = new Long(var10001);

         strBuilder.method_4caa5d409e0d(var10004Slot0__, var10004Slot1__);

         java.lang.Long var10004Slot1______ = new Long(xorValue10);
         java.lang.Integer var10004Slot0______ = new Integer(44);

         strBuilder.method_c030eca8aad1(var10004Slot0______, var10004Slot1______);
         var10001 = this.max;

         java.lang.Long var10004Slot1_______ = new Long(xorValue11);
         java.lang.Long var10004Slot0_______ = new Long(var10001);

         strBuilder.method_4caa5d409e0d(var10004Slot0_______, var10004Slot1_______);

         java.lang.Long var10004Slot1________ = new Long(xorValue10);
         java.lang.Integer var10004Slot0________ = new Integer(93);

         strBuilder.method_c030eca8aad1(var10004Slot0________, var10004Slot1________);
         this.toString = strBuilder.toString();
      }

      return this.toString;
   }

   public long[] toArray(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      Range.getRangeControlState();
      long[] longArray = new long[(int)(this.max - this.min + 1L)];
      int var11 = 0;

      while (var11 < longArray.length) {
         if (var7 > 0L) {
            longArray[var11] = this.min + var11;
            var11++;
         }
      }

      return longArray;
   }

   private static IllegalArgumentException a(IllegalArgumentException illegalArgumentException) {
      return illegalArgumentException;
   }
}
