package org.apache.commons.lang.time;

import java.util.Calendar;

class FastDateFormat$TimeZoneNumberRule implements FastDateFormat$Rule {
   static final FastDateFormat$TimeZoneNumberRule INSTANCE_COLON = new FastDateFormat$TimeZoneNumberRule(true);
   static final FastDateFormat$TimeZoneNumberRule INSTANCE_NO_COLON = new FastDateFormat$TimeZoneNumberRule(false);
   final boolean mColon;

   FastDateFormat$TimeZoneNumberRule(boolean mColon2) {
      this.mColon = mColon2;
   }

   public int estimateLength(long var1) {
      return 5;
   }

   public void appendTo(StringBuffer stringBuffer, int var2, int var3, Calendar calendar) {
      int var16 = calendar.get(15) + calendar.get(16);
      if (var16 < 0) {
         stringBuffer.append('-');
         var16 = -var16;
      } else {
         stringBuffer.append('+');
      }

      int var17 = var16 / 3600000;
      stringBuffer.append((char)(var17 / 10 + 48));
      stringBuffer.append((char)(var17 % 10 + 48));
      if (this.mColon) {
         stringBuffer.append(':');
      }

      int var18 = var16 / 60000 - 60 * var17;
      stringBuffer.append((char)(var18 / 10 + 48));
      stringBuffer.append((char)(var18 % 10 + 48));
      if (var2 <= 0) {
         FastDateFormat.setFastDateFormatControlState((java.lang.String[])(new String[1]));
      }
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
