package org.apache.commons.lang.text;

final class StrMatcher$TrimMatcher extends StrMatcher {
   public int isMatch(char[] charArray, int var2, int var3, long var4, int var6) {
      
      byte var17 = 1;
      char var10000 = charArray[var2];
      byte var10001 = var17;
      if (var4 > 0L) {
         var10001 = 32;
      }

      return var10000 <= var10001 ? 1 : 0;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
