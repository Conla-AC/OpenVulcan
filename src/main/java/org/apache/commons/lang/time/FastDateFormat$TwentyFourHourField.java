package org.apache.commons.lang.time;

import java.util.Calendar;

class FastDateFormat$TwentyFourHourField implements FastDateFormat$NumberRule {
   private final FastDateFormat$NumberRule mRule;

   FastDateFormat$TwentyFourHourField(FastDateFormat$NumberRule mRule2) {
      this.mRule = mRule2;
   }

   public int estimateLength(long xorInput) {
      long xorValue = xorInput ^ 0L;

      return this.mRule.estimateLength(xorValue);
   }

   public void appendTo(StringBuffer stringBuffer, int var2, int var3, Calendar calendar) {
      long xorValue2 = ((long)var2 << 32 | (long)var3 << 32 >>> 32) ^ 118352443816410L;

      int var18 = calendar.get(11);
      if (var18 == 0) {
         var18 = calendar.getMaximum(11) + 1;
      }

      final int var10005Arg2 = var18;
      java.lang.Long var10005Arg0 = new Long(xorValue2);

      this.mRule.appendTo(var10005Arg0, stringBuffer, var10005Arg2);
   }

   public void appendTo(long xorInput2, StringBuffer stringBuffer2, int var4) {
      long xorValue3 = xorInput2 ^ 0L;

      java.lang.Long var10005Arg0_ = new Long(xorValue3);

      this.mRule.appendTo(var10005Arg0_, stringBuffer2, var4);
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
