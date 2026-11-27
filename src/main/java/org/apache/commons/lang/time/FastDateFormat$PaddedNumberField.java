package org.apache.commons.lang.time;

import java.util.Calendar;
import org.apache.commons.lang.Validate;

class FastDateFormat$PaddedNumberField implements FastDateFormat$NumberRule {
   private final int mField;
   private final int mSize;
   private static final long a = 107724022464439L;
   private static final String b = "Negative values should not be possible";

   FastDateFormat$PaddedNumberField(int mField2, int mSize2) {
      if (mSize2 < 3) {
         throw new IllegalArgumentException();
      }

      this.mField = mField2;
      this.mSize = mSize2;
   }

   public int estimateLength(long var1) {
      return 4;
   }

   public void appendTo(StringBuffer stringBuffer, int var2, int var3, Calendar calendar) {
      long xorValue = ((long)var2 << 32 | (long)var3 << 32 >>> 32) ^ 118352443816410L;

      final int var10005Arg2 = calendar.get(this.mField);
      java.lang.Long var10005Arg0 = new Long(xorValue);

      this.appendTo(var10005Arg0, stringBuffer, var10005Arg2);
   }

   public final void appendTo(long xorInput, StringBuffer stringBuffer2, int var4) {
      long xorValue2 = xorInput ^ 8430054541609L;
      if (var4 < 100) {
         int mSize3 = this.mSize;

         while (--mSize3 >= 2) {
            stringBuffer2.append('0');
         }

         stringBuffer2.append((char)(var4 / 10 + 48));
         stringBuffer2.append((char)(var4 % 10 + 48));
      } else {
         int var19;
         if (var4 < 1000) {
            var19 = 3;
         } else {
            boolean var10000 = var4 > -1;
            java.lang.Boolean var10005Arg0_ = null;
            java.lang.Long var10005Arg1_ = null;
            final java.lang.String var10005Arg2_ = "Negative values should not be possible";
            final long var10005Arg3 = (long)var4;
            var10005Arg1_ = new Long(xorValue2);
            var10005Arg0_ = new Boolean(var10000);

            Validate.isTrue(var10005Arg0_, var10005Arg1_, "Negative values should not be possible", var10005Arg3);
            var19 = Integer.toString(var4).length();
         }

         int mSize4 = this.mSize;

         while (--mSize4 >= var19) {
            stringBuffer2.append('0');
         }

         stringBuffer2.append(Integer.toString(var4));
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException illegalArgumentException) {
      return illegalArgumentException;
   }
}
