package org.apache.commons.lang.time;

import java.util.Calendar;

interface FastDateFormat$Rule {
   int estimateLength(long var1);

   void appendTo(StringBuffer stringBuffer, int var2, int var3, Calendar calendar);
}
