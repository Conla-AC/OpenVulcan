package org.apache.commons.lang;

import me.frep.vulcan.spigot.PermutedKeyState;
import org.apache.commons.lang.text.StrBuilder;

public class CharSetUtils {
   private static final long a = PermutedKeyState.createTransform(1840128704296179895L, 7254568119195226150L, null).advanceAndExtract(261101858566896L);

   /** @deprecated */
   public static CharSet evaluateSet(String[] stringArray, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      return stringArray == null ? null : new CharSet(stringArray);
   }

   public static String squeeze(long var0, String var2, String var3) {
      long var9 = var0;

      var9 = a ^ var9;
      long xorValue = var9 ^ 63046874074189L;
      long xorValue2 = var9 ^ 12020095265292L;

      if ((!StringUtils.isEmpty(xorValue2, var2))
         && (!StringUtils.isEmpty(xorValue2, var3))) {
         String[] stringArray2 = new String[]{var3};

         return method_e13862bed50d(xorValue, var2, stringArray2);
      }

      return var2;
   }

   public static String method_e13862bed50d(long var0, String var2, String[] stringArray3) {
      int var35;
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue3 = var7 ^ 81261397129972L;
      long xorValue4 = var7 ^ 60975402870368L;
      long xorValue5 = var7 ^ 133435320569554L;
      long xorValue6 = var7 ^ 136170106953285L;
      long xorValue7 = var7 ^ 93913975276349L;

      if (!StringUtils.isEmpty(xorValue7, var2)) {
         Object[] objectArray = stringArray3;
         if (var7 > 0L) {
            if (ArrayUtils.method_d10541bb2803((Object[])stringArray3, xorValue6)) {
               return var2;
            }

            Object[] objectArray2 = new Object[]{null, new Long(xorValue3)};
            objectArray = objectArray2;
            objectArray2[0] = stringArray3;
         }

         Object[] objectArray3 = objectArray;
         CharSet charSet = CharSet.method_8a5310e52f30((String[])objectArray3[0], (Long)objectArray3[1]);
         StrBuilder strBuilder = new StrBuilder(var2.length());
         char[] charArray = var2.toCharArray();
         int length2 = charArray.length;
         int var26 = 32;
         char var27 = ' ';
         int var28 = 0;

         while (true) {
            {
               {
                  if (var28 < length2) {
                     var27 = charArray[var28];
                     java.lang.Long var10004Slot0 = null;
                     java.lang.Integer var10004Slot1 = new Integer(var27);
                     var10004Slot0 = new Long(xorValue5);
                     if (charSet.contains(var10004Slot0, var10004Slot1)) {
                        var35 = var27;
                        if (!(var7 < 0L)) {
                           if (var27 == var26) {
                              var35 = var28;
                              if (!(var7 <= 0L)) {
                                 if (var28 != 0) {
                                    var28++;
                                    continue;
                                 }
                                 java.lang.Integer var10004Slot0__ = null;
                                 java.lang.Long var10004Slot1__ = new Long(xorValue4);
                                 var10004Slot0__ = new Integer(var27);
                                 strBuilder.method_c030eca8aad1(var10004Slot0__, var10004Slot1__);
                                 var35 = var27;
                              }
                           } else {
                              java.lang.Integer var10004Slot0__ = null;
                              java.lang.Long var10004Slot1__ = new Long(xorValue4);
                              var10004Slot0__ = new Integer(var27);
                              strBuilder.method_c030eca8aad1(var10004Slot0__, var10004Slot1__);
                              var35 = var27;
                           }
                        }
                     } else {
                        java.lang.Integer var10004Slot0__ = null;
                        java.lang.Long var10004Slot1__ = new Long(xorValue4);
                        var10004Slot0__ = new Integer(var27);
                        strBuilder.method_c030eca8aad1(var10004Slot0__, var10004Slot1__);
                        var35 = var27;
                     }
                  } else {
                     if (var7 >= 0L) {
                        return strBuilder.toString();
                     }
                     var35 = var27;
                  }
               }

               var26 = var35;
            }

            var28++;
         }
      } else {
         return var2;
      }
   }

   public static int count(String var0, String var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue8 = var9 ^ 71232280355402L;
      long xorValue9 = var9 ^ 132815270750432L;

      if ((!StringUtils.isEmpty(xorValue9, var0))
         && (!StringUtils.isEmpty(xorValue9, var1))) {
         String[] stringArray4 = new String[]{var1};

         return method_f3fe1a83f4d7(xorValue8, var0, stringArray4);
      }

      return 0;
   }

   public static int method_f3fe1a83f4d7(long var0, String var2, String[] stringArray5) {
      long var9 = var0;

      var9 = a ^ var9;
      long xorValue10 = var9 ^ 72927579199007L;
      long xorValue11 = var9 ^ 126307306594873L;
      long xorValue12 = var9 ^ 123572385018542L;
      long xorValue13 = var9 ^ 104255765917654L;

      if (!StringUtils.isEmpty(xorValue13, var2)) {
         Object[] objectArray4 = stringArray5;
         if (var9 >= 0L) {
            if (ArrayUtils.method_d10541bb2803((Object[])stringArray5, xorValue12)) {
               return 0;
            }

            Object[] objectArray5 = new Object[]{null, new Long(xorValue10)};
            objectArray4 = objectArray5;
            objectArray5[0] = stringArray5;
         }

         Object[] objectArray6 = objectArray4;
         CharSet charSet = CharSet.method_8a5310e52f30((String[])objectArray6[0], (Long)objectArray6[1]);
         int var21 = 0;
         char[] charArray2 = var2.toCharArray();
         int length3 = charArray2.length;

         for (int var24 = 0; var24 < length3 || var9 < 0L; var24++) {
            java.lang.Long var10004Arg0 = null;
            final int var10004Arg1 = (int)charArray2[var24];
            var10004Arg0 = new Long(xorValue11);

            if (charSet.contains(var10004Arg0, var10004Arg1)) {
               var21++;
            }
         }

         return var21;
      }

      return 0;
   }

   public static String keep(String var0, long var1, String var3) {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue14 = var7 ^ 113741246214828L;
      long xorValue15 = var7 ^ 121261372303719L;
      if (var0 == null) {
         return null;
      }

      if ((var0.length() != 0)
         && (!StringUtils.isEmpty(xorValue15, var3))) {
         String[] stringArray6 = new String[]{var3};

         return method_42fcbd8d6667(xorValue14, var0, stringArray6);
      }

      return "";
   }

   public static String method_42fcbd8d6667(long var0, String var2, String[] stringArray7) {
      long var8 = var0;

      var8 = a ^ var8;
      long xorValue16 = var8 ^ 4062735931291L;
      long xorValue17 = var8 ^ 71855445042127L;
      if (var2 == null) {
         return null;
      }

      if (var2.length() != 0) {
         Object[] objectArray7 = new Object[]{null, new Long(xorValue17)};
         Object[] objectArray8 = objectArray7;
         objectArray7[0] = stringArray7;
         if (var8 > 0L) {
            if (ArrayUtils.method_d10541bb2803((Object[])objectArray7[0], (Long)objectArray7[1])) {
               return "";
            }

            Object[] objectArray9 = new Object[]{null, null, null, new Long(xorValue16)};
            objectArray9[2] = new Boolean(true);
            objectArray9[1] = stringArray7;
            objectArray8 = objectArray9;
            objectArray9[0] = var2;
         }

         Object[] objectArray10 = objectArray8;
         return modify((String)objectArray10[0], (String[])objectArray10[1], (Boolean)objectArray10[2], (Long)objectArray10[3]);
      }

      return "";
   }

   public static String delete(String var0, String var1, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue18 = var7 ^ 35593216473277L;
      long xorValue19 = var7 ^ 43585724501710L;

      if ((!StringUtils.isEmpty(xorValue19, var0))
         && (!StringUtils.isEmpty(xorValue19, var1))) {
         String[] stringArray8 = new String[]{var1};

         return method_32d52f88834d(var0, stringArray8, xorValue18);
      }

      return var0;
   }

   public static String method_32d52f88834d(String var0, String[] stringArray9, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue20 = var8 ^ 14782822234659L;
      long xorValue21 = var8 ^ 87523639840375L;
      long xorValue22 = var8 ^ 106827388687119L;

      if ((!StringUtils.isEmpty(xorValue22, var0))
         && (!ArrayUtils.method_d10541bb2803((Object[])stringArray9, xorValue21))) {
         java.lang.Boolean var10005Arg2 = new Boolean(false);

         return modify(var0, stringArray9, var10005Arg2, xorValue20);
      }

      return var0;
   }

   private static String modify(String var0, String[] stringArray10, boolean var2, long var3) {
      long var11 = var3;
      var11 = a ^ var11;
      long xorValue23 = var11 ^ 24227573872025L;
      long xorValue24 = var11 ^ 114985910987021L;
      long xorValue25 = var11 ^ 42585065816511L;

      CharSet charSet = CharSet.method_8a5310e52f30(stringArray10, xorValue23);

      StrBuilder strBuilder = new StrBuilder(var0.length());
      char[] charArray3 = var0.toCharArray();
      int length4 = charArray3.length;

      for (int var24 = 0; var24 < length4; var24++) {
         java.lang.Long var10004Slot0_ = null;
         java.lang.Integer var10004Slot1_ = new Integer(charArray3[var24]);
         var10004Slot0_ = new Long(xorValue25);

         if (charSet.contains(var10004Slot0_, var10004Slot1_) == var2) {
            char var10001 = charArray3[var24];
            java.lang.Integer var10004Slot0___ = null;
            java.lang.Long var10004Slot1___ = new Long(xorValue24);
            var10004Slot0___ = new Integer(var10001);

            strBuilder.method_c030eca8aad1(var10004Slot0___, var10004Slot1___);
         }
      }

      return strBuilder.toString();
   }

   /** @deprecated */
   public static String translate(String var0, String var1, long var2, String var4) {
      long var8 = var2;

      var8 = a ^ var8;
      long xorValue26 = var8 ^ 11933272547891L;
      long xorValue27 = var8 ^ 115193478645614L;
      byte var17 = 0;

      if (StringUtils.isEmpty(xorValue27, var0)) {
         return var0;
      }

      StrBuilder strBuilder = new StrBuilder(var0.length());
      char[] charArray4 = var0.toCharArray();
      char[] charArray5 = var4.toCharArray();
      int length5 = charArray4.length;
      int var22 = var4.length() - 1;
      int var23 = 0;

      while (var23 < length5) {
         char var10001 = (char)var17;
         if (var8 > 0L) {
            var10001 = charArray4[var23];
         }

         int var24 = var1.indexOf(var10001);
         if (var24 != -1) {
            if (var24 > var22) {
               var24 = var22;
            }

            var10001 = charArray5[var24];
            java.lang.Integer var10004Arg0_ = null;

            var10004Arg0_ = new Integer(var10001);

            strBuilder.method_c030eca8aad1(var10004Arg0_, xorValue26);
            if (var8 <= 0L) {
               continue;
            }
         } else {
            var10001 = charArray4[var23];
            java.lang.Integer var31Arg0 = null;

            var31Arg0 = new Integer(var10001);

            strBuilder.method_c030eca8aad1(var31Arg0, xorValue26);
         }

         var23++;
      }

      return strBuilder.toString();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
