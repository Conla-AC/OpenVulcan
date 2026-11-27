package org.apache.commons.lang.time;

import java.util.Calendar;

class FastDateFormat$TextField implements FastDateFormat$Rule {
   private final int mField;
   private final String[] mValues;

   FastDateFormat$TextField(int mField2, String[] mValues2) {
      this.mField = mField2;
      this.mValues = mValues2;
   }

   public int estimateLength(long var1) {
      int var10 = 0;
      int length2 = this.mValues.length;

      while (--length2 >= 0) {
         int var12 = this.mValues[length2].length();

         if (var12 > var10) {
            var10 = var12;
         }
      }

      return var10;
   }

   public void appendTo(StringBuffer stringBuffer, int var2, int var3, Calendar calendar) {
      stringBuffer.append(this.mValues[calendar.get(this.mField)]);
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
