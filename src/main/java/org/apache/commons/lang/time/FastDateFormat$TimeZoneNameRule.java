package org.apache.commons.lang.time;

import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import me.frep.vulcan.spigot.PermutedKeyState;

class FastDateFormat$TimeZoneNameRule implements FastDateFormat$Rule {
   private final TimeZone mTimeZone;
   private final boolean mTimeZoneForced;
   private final Locale mLocale;
   private final int mStyle;
   private final String mStandard;
   private final String mDaylight;
   private static final long a = PermutedKeyState.createTransform(5877856337734934243L, -8239868904803341699L, null).advanceAndExtract(182866650401359L);

   FastDateFormat$TimeZoneNameRule(TimeZone mTimeZone2, boolean mTimeZoneForced2, Locale mLocale2, int mStyle2) {
      super();

      long xorValue = (a ^ 14809394603582L) ^ 120014680933452L;

      this.mTimeZone = mTimeZone2;
      this.mTimeZoneForced = mTimeZoneForced2;
      this.mLocale = mLocale2;
      this.mStyle = mStyle2;
      if (mTimeZoneForced2) {
         java.lang.Integer var10007Slot3 = new Integer(mStyle2);

         java.lang.Boolean var10007Slot2 = new Boolean(false);

         java.lang.Long var10007Slot0 = new Long(xorValue);

         this.mStandard = FastDateFormat.getTimeZoneDisplay(var10007Slot0, mTimeZone2, var10007Slot2, var10007Slot3, mLocale2);

         java.lang.Integer var10007Slot3_ = new Integer(mStyle2);

         java.lang.Boolean var10007Slot2_ = new Boolean(true);

         java.lang.Long var10007Slot0_ = new Long(xorValue);

         this.mDaylight = FastDateFormat.getTimeZoneDisplay(var10007Slot0_, mTimeZone2, var10007Slot2_, var10007Slot3_, mLocale2);
      } else {
         this.mStandard = null;
         this.mDaylight = null;
      }
   }

   public int estimateLength(long var1) {
      int var10000 = (this.mTimeZoneForced ? 1 : 0);
      if (var1 > 0L) {
         if (this.mTimeZoneForced) {
            return Math.max(this.mStandard.length(), this.mDaylight.length());
         }

         var10000 = this.mStyle;
      }

      return var10000 == 0 ? 4 : 40;
   }

   public void appendTo(StringBuffer stringBuffer, int var2, int var3, Calendar calendar) {
      long xorValue2 = ((long)var2 << 32 | (long)var3 << 32 >>> 32) ^ 41048273446358L;
      if (this.mTimeZoneForced) {
         int var10000 = (this.mTimeZone.useDaylightTime() ? 1 : 0);
         if (var3 <= 0) {
            if (var10000 != 0) {
               var10000 = calendar.get(16);
               if (var10000 != 0) {
                  stringBuffer.append(this.mDaylight);
                  return;
               }
            }
         } else {
            if (var10000 != 0) {
               stringBuffer.append(this.mDaylight);
               return;
            }
         }

         stringBuffer.append(this.mStandard);
      } else {
         TimeZone timeZone;
         {
            timeZone = calendar.getTimeZone();
            int var21 = (timeZone.useDaylightTime() ? 1 : 0);
            if (var3 <= 0) {
               if (var21 != 0) {
                  var21 = calendar.get(16);
                  if (var21 != 0) {
                     java.lang.Integer var10007Arg3 = new Integer(this.mStyle);
                     java.lang.Boolean var10007Arg2 = new Boolean(true);
                     java.util.TimeZone timeZone2 = timeZone;
                     java.lang.Long var10007Arg0 = new Long(xorValue2);

                     stringBuffer.append(
                        FastDateFormat.getTimeZoneDisplay(var10007Arg0, timeZone2, var10007Arg2, var10007Arg3, this.mLocale)
                     );
                     return;
                  }
               }
            } else {
               if (var21 != 0) {
                  java.lang.Integer var10007Arg3 = new Integer(this.mStyle);
                  java.lang.Boolean var10007Arg2 = new Boolean(true);
                  java.util.TimeZone timeZone2 = timeZone;
                  java.lang.Long var10007Arg0 = new Long(xorValue2);

                  stringBuffer.append(
                     FastDateFormat.getTimeZoneDisplay(var10007Arg0, timeZone2, var10007Arg2, var10007Arg3, this.mLocale)
                  );
                  return;
               }
            }
         }

         java.lang.Integer var23Arg3 = new Integer(this.mStyle);
         java.lang.Boolean var23Arg2 = new Boolean(false);
         java.util.TimeZone timeZone3 = timeZone;
         java.lang.Long var23Arg0 = new Long(xorValue2);

         stringBuffer.append(FastDateFormat.getTimeZoneDisplay(var23Arg0, timeZone3, var23Arg2, var23Arg3, this.mLocale));
      }
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
