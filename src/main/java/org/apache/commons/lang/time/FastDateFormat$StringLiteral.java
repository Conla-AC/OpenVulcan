package org.apache.commons.lang.time;

import java.util.Calendar;

class FastDateFormat$StringLiteral implements FastDateFormat$Rule {
   private final String mValue;

   FastDateFormat$StringLiteral(String mValue2) {
      this.mValue = mValue2;
   }

   public int estimateLength(long var1) {
      return this.mValue.length();
   }

   public void appendTo(StringBuffer stringBuffer, int var2, int var3, Calendar calendar) {
      
      stringBuffer.append(this.mValue);
   }
}
