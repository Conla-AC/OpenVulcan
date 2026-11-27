package org.apache.commons.lang.text;

import java.util.Arrays;

final class StrMatcher$CharSetMatcher extends StrMatcher {
   private final char[] chars;

   StrMatcher$CharSetMatcher(char[] charArray) {
      this.chars = charArray.clone();
      Arrays.sort(this.chars);
   }

   public int isMatch(char[] charArray2, int var2, int var3, long var4, int var6) {
      
      return Arrays.binarySearch(this.chars, charArray2[var2]) >= 0 ? 1 : 0;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
