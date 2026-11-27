package org.apache.commons.lang;

import java.io.Serializable;
import java.util.Iterator;
import org.apache.commons.lang.text.StrBuilder;

public final class CharRange implements Serializable {
   private static final long serialVersionUID = 8270183163158333422L;
   private final char start;
   private final char end;
   private final boolean negated;
   private transient String iToString;
   private static final long a = 49574744047271L;
   private static final String b = "The Range must not be null";

   public static CharRange is(int var0) {
      return new CharRange((char)var0, (char)var0, false);
   }

   public static CharRange isNot(int var0) {
      return new CharRange((char)var0, (char)var0, true);
   }

   public static CharRange isIn(int var0, int var1) {
      return new CharRange((char)var0, (char)var1, false);
   }

   public static CharRange isNotIn(int var0, int var1) {
      return new CharRange((char)var0, (char)var1, true);
   }

   public CharRange(char var1) {
      this(var1, var1, false);
   }

   public CharRange(char var1, boolean var2) {
      this(var1, var1, var2);
   }

   public CharRange(char var1, char var2) {
      this(var1, var2, false);
   }

   public CharRange(char start2, char end2, boolean negated2) {
      if (start2 > end2) {
         char var6 = start2;
         start2 = end2;
         end2 = var6;
      }

      this.start = start2;
      this.end = end2;
      this.negated = negated2;
   }

   public char getStart() {
      return this.start;
   }

   public char getEnd() {
      return this.end;
   }

   public boolean isNegated() {
      return this.negated;
   }

   public boolean method_afaed3ece28f(int var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      boolean var10000 = var1 >= this.start && var1 <= this.end;
      if (var9 >= 0L) {
         var10000 = var10000 != this.negated;
      }

      return var10000;
   }

   public boolean contains(CharRange charRange, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      byte var11 = 0;
      if (charRange == null) {
         throw new IllegalArgumentException("The Range must not be null");
      }

      char var10000 = (char)(this.negated ? 1 : 0);
      char var10001 = (char)var11;
      if (var8 >= 0L) {
         if (this.negated) {
            char var15 = (char)(charRange.negated ? 1 : 0);
            char var17 = (char)var11;
            if (var8 > 0L) {
               if (charRange.negated) {
                  return this.start >= charRange.start && this.end <= charRange.end;
               }

               var15 = charRange.end;
               var17 = (char)var11;
            }

            if (var8 > 0L) {
               var17 = this.start;
            }

            return var15 < var17 || charRange.start > this.end;
         }

         var10000 = (char)(charRange.negated ? 1 : 0);
         var10001 = (char)var11;
      }

      if (var8 >= 0L) {
         if (var10000 != 0) {
            char var13 = this.start;

            if (this.start != 0) {
               return false;
            }

            var13 = this.end;
            char var16 = (char)var11;

            if (var8 > 0L) {
               var16 = '\uffff';
            }

            return var13 == var16;
         }

         var10000 = this.start;
         var10001 = charRange.start;
      }

      return var10000 <= var10001 && this.end >= charRange.end;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      }

      if (!(var1 instanceof CharRange)) {
         return false;
      }

      CharRange charRange = (CharRange)var1;
      return this.start == charRange.start && this.end == charRange.end && this.negated == charRange.negated;
   }

   public int hashCode() {
      return 83 + this.start + 7 * this.end + (this.negated ? 1 : 0);
   }

   public String toString() {
      long xorValue = (a ^ 72544209440212L) ^ 92494796976064L;
      if (this.iToString == null) {
         StrBuilder strBuilder = new StrBuilder(4);

         if (this.isNegated()) {
            java.lang.Integer var10004Arg0 = new Integer(94);

            strBuilder.method_c030eca8aad1(var10004Arg0, xorValue);
         }

         char var10001 = this.start;

         java.lang.Long var13Slot1 = new Long(xorValue);
         java.lang.Integer var13Slot0 = new Integer(var10001);

         strBuilder.method_c030eca8aad1(var13Slot0, var13Slot1);
         if (this.start != this.end) {
            java.lang.Long var13Slot1_ = new Long(xorValue);
            java.lang.Integer var13Slot0_ = new Integer(45);

            strBuilder.method_c030eca8aad1(var13Slot0_, var13Slot1_);
            var10001 = this.end;

            java.lang.Long var13Slot1__ = new Long(xorValue);
            java.lang.Integer var13Slot0__ = new Integer(var10001);

            strBuilder.method_c030eca8aad1(var13Slot0__, var13Slot1__);
         }

         this.iToString = strBuilder.toString();
      }

      return this.iToString;
   }

   public Iterator iterator() {
      return new CharRange$CharacterIterator(this, null);
   }

   static boolean method_c48c64640bed(CharRange charRange) {
      return charRange.negated;
   }

   static char method_c504bce8a24d(CharRange charRange) {
      return charRange.start;
   }

   static char method_25e0ea2dbd6c(CharRange charRange) {
      return charRange.end;
   }

   private static IllegalArgumentException a(IllegalArgumentException illegalArgumentException) {
      return illegalArgumentException;
   }
}
