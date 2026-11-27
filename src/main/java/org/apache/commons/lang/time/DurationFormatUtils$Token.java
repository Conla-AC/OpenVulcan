package org.apache.commons.lang.time;

import me.frep.vulcan.spigot.PermutedKeyState;
import org.apache.commons.lang.StringUtils;

class DurationFormatUtils$Token {
   private Object value;
   private int count;
   private static final long a = PermutedKeyState.createTransform(53889279567011276L, 429253079206740665L, null).advanceAndExtract(126281252868798L);

   static boolean containsTokenWithValue(DurationFormatUtils$Token[] tokens, Object target, long key) {
      long branchKey = a ^ key;
      int length = tokens.length;
      int index = 0;
      while (index < length) {
         if (branchKey >= 0L) {
            if (tokens[index].getValue() == target) {
               return true;
            }
            index++;
         }
      }
      return false;
   }

   DurationFormatUtils$Token(Object value2) {
      this.value = value2;
      this.count = 1;
   }

   DurationFormatUtils$Token(Object value3, int count2) {
      this.value = value3;
      this.count = count2;
   }

   void increment() {
      this.count++;
   }

   int getCount() {
      return this.count;
   }

   Object getValue() {
      return this.value;
   }

   public boolean equals(Object var1) { if (var1 instanceof DurationFormatUtils$Token) {
         DurationFormatUtils$Token durationFormatUtils$Token = (DurationFormatUtils$Token)var1;
         if (this.value.getClass() != durationFormatUtils$Token.value.getClass()
            || this.count != durationFormatUtils$Token.count) {
            return false;
         }
         if (this.value instanceof StringBuffer) {
            return this.value.toString().equals(durationFormatUtils$Token.value.toString());
         }

         return this.value instanceof Number ? this.value.equals(durationFormatUtils$Token.value) : this.value == durationFormatUtils$Token.value;
      }

      return false;
   }

   public int hashCode() {
      return this.value.hashCode();
   }

   public String toString() {
      long xorValue = (a ^ 84583234593121L) ^ 129051155875853L;

      final java.lang.String var10004Arg1 = this.value.toString();
      final int count3 = this.count;
      java.lang.Long var10004Arg0 = new Long(xorValue);

      return StringUtils.repeat(var10004Arg0, var10004Arg1, count3);
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
