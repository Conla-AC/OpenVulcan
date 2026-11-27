package org.apache.commons.lang.time;

import java.util.Calendar;

class FastDateFormat$CharacterLiteral implements FastDateFormat$Rule {
   private final char mValue;

   FastDateFormat$CharacterLiteral(char mValue2) {
      this.mValue = mValue2;
   }

   public int estimateLength(long var1) {
      return 1;
   }

   public void appendTo(StringBuffer stringBuffer, int var2, int var3, Calendar calendar) {
      
      stringBuffer.append(this.mValue);
   }
}
