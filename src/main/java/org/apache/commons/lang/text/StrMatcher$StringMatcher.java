package org.apache.commons.lang.text;

final class StrMatcher$StringMatcher extends StrMatcher {
   private final char[] chars;

   StrMatcher$StringMatcher(String var1) {
      this.chars = var1.toCharArray();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public int isMatch(char[] charArray, int var2, int var3, long var4, int var6) {
      int var16 = var2;

      int length2 = this.chars.length;
      byte var17 = 0;
      int var10000 = var16 + length2;
      int var10001 = var17;
      if (var4 >= 0L) {
         var10001 = var6;
      }

      if (var10000 > var10001) {
         return 0;
      }

      int var19 = 0;

      while (var19 < this.chars.length || var4 < 0L) {
         boolean advanceSearchIteration = false;

         do {
            char var20 = this.chars[var19];

            if (var4 > 0L) {
               if (var20 != charArray[var16]) {
                  return 0;
               }

               var19++;
               var16++;
               var20 = (char)var17;
            }

            if (var20 == 0) { advanceSearchIteration = true; break; }
         } while (var4 < 0L);
         if (advanceSearchIteration) { continue; }

         return length2;
      }

      return length2;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
