package org.apache.commons.lang.time;

import java.util.Locale;
import java.util.TimeZone;
import me.frep.vulcan.spigot.PermutedKeyState;

class FastDateFormat$TimeZoneDisplayKey {
   private final TimeZone mTimeZone;
   private final int mStyle;
   private final Locale mLocale;
   private static final long a = PermutedKeyState.createTransform(-7469754204052218678L, 1169282357927929670L, null).advanceAndExtract(75252642604227L);

   FastDateFormat$TimeZoneDisplayKey(TimeZone mTimeZone2, boolean var2, int mStyle2, Locale mLocale2) {
      this.mTimeZone = mTimeZone2;
      if (var2) {
         mStyle2 |= Integer.MIN_VALUE;
      }

      this.mStyle = mStyle2;
      this.mLocale = mLocale2;
   }

   public int hashCode() {
      return this.mStyle * 31 + this.mLocale.hashCode();
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      }

      if (!(var1 instanceof FastDateFormat$TimeZoneDisplayKey)) {
         return false;
      }

      FastDateFormat$TimeZoneDisplayKey fastDateFormat$TimeZoneDisplayKey = (FastDateFormat$TimeZoneDisplayKey)var1;
      return this.mTimeZone.equals(fastDateFormat$TimeZoneDisplayKey.mTimeZone) && this.mStyle == fastDateFormat$TimeZoneDisplayKey.mStyle && this.mLocale.equals(fastDateFormat$TimeZoneDisplayKey.mLocale);
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
