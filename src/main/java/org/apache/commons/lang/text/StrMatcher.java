package org.apache.commons.lang.text;

import me.frep.vulcan.spigot.PermutedKeyState;
import me.frep.vulcan.spigot.check.AbstractCheck;

public abstract class StrMatcher {
   private static final StrMatcher COMMA_MATCHER;
   private static final StrMatcher TAB_MATCHER;
   private static final StrMatcher SPACE_MATCHER;
   private static final StrMatcher SPLIT_MATCHER;
   private static final StrMatcher TRIM_MATCHER;
   private static final StrMatcher SINGLE_QUOTE_MATCHER;
   private static final StrMatcher DOUBLE_QUOTE_MATCHER;
   private static final StrMatcher QUOTE_MATCHER;
   private static final StrMatcher NONE_MATCHER;
   private static AbstractCheck[] Vulcan_Z;
   private static final long a = PermutedKeyState.createTransform(9056856692192804343L, 4421810152111965294L, null).advanceAndExtract(25352415696810L);

   public static StrMatcher commaMatcher() {
      return COMMA_MATCHER;
   }

   public static StrMatcher tabMatcher() {
      return TAB_MATCHER;
   }

   public static StrMatcher spaceMatcher() {
      return SPACE_MATCHER;
   }

   public static StrMatcher splitMatcher() {
      return SPLIT_MATCHER;
   }

   public static StrMatcher trimMatcher() {
      return TRIM_MATCHER;
   }

   public static StrMatcher singleQuoteMatcher() {
      return SINGLE_QUOTE_MATCHER;
   }

   public static StrMatcher doubleQuoteMatcher() {
      return DOUBLE_QUOTE_MATCHER;
   }

   public static StrMatcher quoteMatcher() {
      return QUOTE_MATCHER;
   }

   public static StrMatcher noneMatcher() {
      return NONE_MATCHER;
   }

   public static StrMatcher charMatcher(int var0) {
      return new StrMatcher$CharMatcher((char)var0);
   }

   public static StrMatcher method_90ec5c7b2692(char[] charArray, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      byte var9 = 1;
      if (charArray != null) {
         int length2 = charArray.length;
         byte var10001 = var9;
         if (var6 >= 0L) {
            if (length2 == 0) {
               return NONE_MATCHER;
            }

            length2 = charArray.length;
            var10001 = 1;
         }

         return length2 == var10001 ? new StrMatcher$CharMatcher(charArray[0]) : new StrMatcher$CharSetMatcher(charArray);
      }

      return NONE_MATCHER;
   }

   public static StrMatcher charSetMatcher(long var0, String var2) {
      long var6 = var0;

      var6 = a ^ var6;
      byte var9 = 1;
      if (var2 != null) {
         int var10000 = var2.length();
         byte var10001 = var9;
         if (var6 > 0L) {
            if (var10000 == 0) {
               return NONE_MATCHER;
            }

            var10000 = var2.length();
            var10001 = 1;
         }

         return var10000 == var10001 ? new StrMatcher$CharMatcher(var2.charAt(0)) : new StrMatcher$CharSetMatcher(var2.toCharArray());
      }

      return NONE_MATCHER;
   }

   public static StrMatcher stringMatcher(long var0, String var2) {
      long var6 = var0;

      var6 = a ^ var6;
      return var2 != null && var2.length() != 0 ? new StrMatcher$StringMatcher(var2) : NONE_MATCHER;
   }

   protected StrMatcher() {
   }

   public abstract int isMatch(char[] charArray2, int var2, int var3, long var4, int var6);

   public int isMatch(char[] charArray3, long var2, int var4) {
      long var11 = var2;

      var11 = a ^ var11;
      long xorValue = var11 ^ 46151246933835L;

      final int length3 = charArray3.length;
      java.lang.Long var10007Arg3 = new Long(xorValue);
      java.lang.Integer var10007Arg2 = new Integer(0);
      java.lang.Integer var10007Arg1 = new Integer(var4);

      return this.isMatch(charArray3, var10007Arg1, var10007Arg2, var10007Arg3, length3);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      // Strings verified from the original initializer; keep business initialization below.
      setStrMatcherControlState((me.frep.vulcan.spigot.check.AbstractCheck[])(null));
      String[] decodedStrings = new String[]{" \t\n\r\f", "'\""};
      COMMA_MATCHER = new StrMatcher$CharMatcher(',');
      TAB_MATCHER = new StrMatcher$CharMatcher('\t');
      SPACE_MATCHER = new StrMatcher$CharMatcher(' ');
      SPLIT_MATCHER = new StrMatcher$CharSetMatcher(decodedStrings[0].toCharArray());
      TRIM_MATCHER = new StrMatcher$TrimMatcher();
      SINGLE_QUOTE_MATCHER = new StrMatcher$CharMatcher('\'');
      DOUBLE_QUOTE_MATCHER = new StrMatcher$CharMatcher('"');
      QUOTE_MATCHER = new StrMatcher$CharSetMatcher(decodedStrings[1].toCharArray());
      NONE_MATCHER = new StrMatcher$NoMatcher();
   }

   public static void setStrMatcherControlState(AbstractCheck[] abstractCheckArray) {
      Vulcan_Z = abstractCheckArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_2e68ff339c92(AbstractCheck[] abstractCheckArray) {
      setStrMatcherControlState(abstractCheckArray);
   }

   public static AbstractCheck[] getStrMatcherControlState() {
      return Vulcan_Z;
   }

   // Legacy entry retained for reflective and external callers.
   public static AbstractCheck[] method_ac9c53dbb2bf() {
      return getStrMatcherControlState();
   }

   private static RuntimeException b(RuntimeException runtimeException) {
      return runtimeException;
   }
}
