package org.apache.commons.lang;

public class CharUtils {
   private static final String CHAR_STRING = "\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u007f";
   private static final String[] CHAR_STRING_ARRAY = new String[128];
   private static final Character[] CHAR_ARRAY = new Character[128];
   public static final char LF = '\n';
   public static final char CR = '\r';
   private static final long a = 67411172596180L;

   public static Character method_060df77981ce(long var0, int var2) {
      return var2 < CHAR_ARRAY.length ? CHAR_ARRAY[var2] : new Character((char)var2);
   }

   public static Character toCharacterObject(String var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue = var7 ^ 89353316409678L;
      long xorValue2 = var7 ^ 24945615144154L;

      if (StringUtils.isEmpty(xorValue2, var0)) {
         return null;
      }

      final int var10003Arg1 = (int)var0.charAt(0);
      java.lang.Long var10003Arg0 = new Long(xorValue);

      return method_060df77981ce(var10003Arg0, var10003Arg1);
   }

   public static char toChar(Character var0, long var1) { if (var0 == null) {
         throw new IllegalArgumentException("The Character must not be null");
      }

      return var0;
   }

   public static char method_d04129621da7(Character var0, int var1, long var2) {
      return (char)(var0 == null ? var1 : var0);
   }

   public static char method_c3e5283ac2d4(String var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue3 = var6 ^ 91357309916481L;

      if (StringUtils.isEmpty(xorValue3, var0)) {
         throw new IllegalArgumentException("The String must not be empty");
      }

      return var0.charAt(0);
   }

   public static char method_ab9799752ba9(String var0, int var1, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue4 = var8 ^ 85407999129557L;

      return (char)(StringUtils.isEmpty(xorValue4, var0) ? var1 : var0.charAt(0));
   }

   public static int method_2e7965711db5(int var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue5 = var7 ^ 81482598228271L;

      java.lang.Integer var10003Arg0_ = new Integer(var0);

      if (!isAsciiNumeric(var10003Arg0_, xorValue5)) {
         throw new IllegalArgumentException("The character " + var0 + " is not in the range '0' - '9'");
      }

      return var0 - 48;
   }

   public static int toIntValue(int var0, int var1, int var2, int var3) {
      long xorValue6 = (((long)var0 << 32 | (long)var1 << 32 >>> 32) ^ a) ^ 21249080599486L;

      java.lang.Integer var10003Arg0__ = new Integer(var2);

      return !isAsciiNumeric(var10003Arg0__, xorValue6) ? var3 : var2 - 48;
   }

   public static int method_994028b0411a(long var0, Character var2) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue7 = var6 ^ 58320625266912L;
      char var10000 = var2;

      java.lang.Integer var10003Arg0___ = new Integer(var10000);

      return method_2e7965711db5(var10003Arg0___, xorValue7);
   }

   public static int method_adfdb17ab413(Character var0, long var1, int var3) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue8 = var9 ^ 33332446712315L;
      int var11 = (int)((var9 ^ 33332446712315L) >>> 32);
      int var12 = (int)(xorValue8 << 32 >>> 32);
      if (var0 == null) {
         return var3;
      }

      char var10002 = var0;

      java.lang.Integer var10005Arg2 = new Integer(var10002);
      java.lang.Integer var10005Arg1 = new Integer(var12);
      java.lang.Integer var10005Arg0 = new Integer(var11);

      return toIntValue(var10005Arg0, var10005Arg1, var10005Arg2, var3);
   }

   public static String toString(long var0, int var2) {
      return var2 < 128 ? CHAR_STRING_ARRAY[var2] : new String(new char[]{(char)var2});
   }

   public static String method_590d7fa3ff5d(Character var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue9 = var6 ^ 105848077856640L;
      if (var0 == null) {
         return null;
      }

      final int var10003Arg1____ = (int)var0;
      java.lang.Long var10003Arg0____ = new Long(xorValue9);

      return toString(var10003Arg0____, var10003Arg1____);
   }

   public static String method_4b1110755280(long var0, int var2) {
      long var7 = var0;

      var7 = a ^ var7;
      if (var2 < 16) {
         return "\\u000" + Integer.toHexString(var2);
      }

      short var10001 = 256;
      if (var7 > 0L) {
         if (var2 < 256) {
            return "\\u00" + Integer.toHexString(var2);
         }

         var10001 = 4096;
      }

      return var2 < var10001 ? "\\u0" + Integer.toHexString(var2) : "\\u" + Integer.toHexString(var2);
   }

   public static String unicodeEscaped(Character var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue10 = var7 ^ 111232278655055L;
      if (var0 == null) {
         return null;
      }

      final int var10003Arg1_____ = (int)var0;
      java.lang.Long var10003Arg0_____ = new Long(xorValue10);

      return method_4b1110755280(var10003Arg0_____, var10003Arg1_____);
   }

   public static boolean isAscii(int var0, long var1) {
      return var0 < 128;
   }

   public static boolean isAsciiPrintable(long var0, int var2) {
      return var2 >= 32 && var2 < 127;
   }

   public static boolean isAsciiControl(int var0, int var1, int var2, int var3) {
      return var0 < 32 || var0 == 127;
   }

   public static boolean isAsciiAlpha(long var0, int var2) {
      return var2 >= 65 && var2 <= 90 || var2 >= 97 && var2 <= 122;
   }

   public static boolean isAsciiAlphaUpper(int var0, long var1) {
      return var0 >= 65 && var0 <= 90;
   }

   public static boolean isAsciiAlphaLower(int var0, long var1) {
      return var0 >= 97 && var0 <= 122;
   }

   public static boolean isAsciiNumeric(int var0, long var1) {
      return var0 >= 48 && var0 <= 57;
   }

   public static boolean isAsciiAlphanumeric(int var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;

      if (var0 < 65 || var0 > 90) {
         byte var10001 = 97;
         if (var7 >= 0L) {
            if (var0 >= 97 && var0 <= 122) {
               return true;
            }

            var10001 = 48;
         }

         if (var0 < var10001 || var0 > 57) {
            return false;
         }
      }

      return true;
   }

   static boolean isHighSurrogate(int var0, int var1, int var2, int var3) {
      return 55296 <= var0 && 56319 >= var0;
   }

   static {
      for (int var8 = 127; var8 >= 0; var8--) {
         CHAR_STRING_ARRAY[var8] = "\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u007f"
         .substring(var8, var8 + 1);
         CHAR_ARRAY[var8] = new Character((char)var8);
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException illegalArgumentException) {
      return illegalArgumentException;
   }
}
