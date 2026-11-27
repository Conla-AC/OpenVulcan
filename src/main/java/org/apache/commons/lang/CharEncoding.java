package org.apache.commons.lang;

import java.io.UnsupportedEncodingException;
import me.frep.vulcan.spigot.PermutedKeyState;

public class CharEncoding {
   public static final String ISO_8859_1;
   public static final String US_ASCII;
   public static final String UTF_16;
   public static final String UTF_16BE;
   public static final String UTF_16LE;
   public static final String UTF_8;
   private static final long a = PermutedKeyState.createTransform(4131006579152073344L, 8677128313383621200L, null).advanceAndExtract(173272598701950L);

   public static boolean isSupported(String var0, long var1) {
      
      long var6 = var1;
      var6 = a ^ var6;
      if (var0 == null) {
         return false;
      }

      try {
         new String(ArrayUtils.EMPTY_BYTE_ARRAY, var0);
         return true;
      } catch (UnsupportedEncodingException unsupportedEncodingException) {
         return false;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      // Strings verified from the original initializer; keep business initialization below.
      UTF_16LE = "UTF-16LE";
      UTF_8 = "UTF-8";
      ISO_8859_1 = "ISO-8859-1";
      UTF_16 = "UTF-16";
      US_ASCII = "US-ASCII";
      UTF_16BE = "UTF-16BE";
   }

   private static UnsupportedEncodingException a(UnsupportedEncodingException unsupportedEncodingException2) {
      return unsupportedEncodingException2;
   }
}
