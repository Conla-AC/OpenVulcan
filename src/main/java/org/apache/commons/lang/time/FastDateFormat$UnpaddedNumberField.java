package org.apache.commons.lang.time;

import java.util.Calendar;

class FastDateFormat$UnpaddedNumberField implements FastDateFormat$NumberRule {
   private final int mField;

   FastDateFormat$UnpaddedNumberField(int mField2) {
      this.mField = mField2;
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

   public final void appendTo(long var1, StringBuffer stringBuffer2, int var4) {
      byte var10001 = 10;
      if (var1 > 0L) {
         if (var4 < 10) {
            stringBuffer2.append((char)(var4 + 48));
            return;
         }

         var10001 = 100;
      }

      if (var4 < var10001) {
         stringBuffer2.append((char)(var4 / 10 + 48));
         stringBuffer2.append((char)(var4 % 10 + 48));
      } else {
         stringBuffer2.append(Integer.toString(var4));
      }
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
