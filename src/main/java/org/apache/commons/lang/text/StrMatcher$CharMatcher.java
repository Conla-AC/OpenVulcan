package org.apache.commons.lang.text;

final class StrMatcher$CharMatcher extends StrMatcher {
   private final char ch;

   StrMatcher$CharMatcher(char ch2) {
      this.ch = ch2;
   }

   public int isMatch(char[] charArray, int var2, int var3, long var4, int var6) {
      
      byte var17 = 0;
      char var10001 = (char)var17;
      if (var4 > 0L) {
         var10001 = charArray[var2];
      }

      return this.ch == var10001 ? 1 : 0;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
