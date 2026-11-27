package org.apache.commons.lang;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import org.apache.commons.lang.text.StrBuilder;

public class StringUtils {
   public static final String EMPTY = "";
   public static final int INDEX_NOT_FOUND = -1;
   private static final int PAD_LIMIT = 8192;
   private static final long a = 89772317896559L;

   public static boolean isEmpty(long var0, String var2) {
      return var2 == null || var2.length() == 0;
   }

   public static boolean isNotEmpty(String var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue = var7 ^ 99125564412699L;

      return !isEmpty(xorValue, var0);
   }

   public static boolean isBlank(String var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;

      int var10;

      if (var0 != null && (var10 = var0.length()) != 0) {
         for (int var11 = 0; var11 < var10 || var6 <= 0L; var11++) {
            boolean whitespace = Character.isWhitespace(var0.charAt(var11));

            if (!whitespace) {
               return false;
            }
         }
      }
      return true;
   }

   public static boolean isNotBlank(long var0, String var2) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue2 = var6 ^ 130978125830931L;

      return !isBlank(var2, xorValue2);
   }

   /** @deprecated */
   public static String clean(String var0, long var1) {
      return var0 == null ? "" : var0.trim();
   }

   public static String trim(String var0, long var1) {
      return var0 == null ? null : var0.trim();
   }

   public static String trimToNull(long var0, String var2) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue3 = var7 ^ 82958527512327L;
      long xorValue4 = var7 ^ 76457248269205L;

      String var13 = trim(var2, xorValue3);

      return isEmpty(xorValue4, var13) ? null : var13;
   }

   public static String trimToEmpty(String var0, long var1) {
      return var0 == null ? "" : var0.trim();
   }

   public static String method_5e307b91b2df(long var0, String var2) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue5 = var6 ^ 15663694701005L;

      return strip(var2, xorValue5, (String)null);
   }

   public static String stripToNull(String var0, long var1) {
      String var8 = var0;
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue6 = var6 ^ 46673700100408L;
      if (var8 == null) {
         return null;
      }

      var8 = strip(var8, xorValue6, (String)null);
      return var8.length() == 0 ? null : var8;
   }

   public static String stripToEmpty(long var0, String var2) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue7 = var7 ^ 14826343205027L;

      return strip(var2, xorValue7, (String)null);
   }

   public static String strip(String var0, long var1, String var3) {
      String var9 = var0;
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue8 = var7 ^ 46256024919653L;
      long xorValue9 = var7 ^ 38476290377266L;
      long xorValue10 = var7 ^ 323565086472L;
      Object[] objectArray = new Object[]{null, var9};
      Object[] objectArray2 = objectArray;
      objectArray[0] = new Long(xorValue10);
      if (var7 > 0L) {
         if (isEmpty((Long)objectArray[0], (String)objectArray[1])) {
            return var9;
         }

         var9 = stripStart(var9, var3, xorValue8);
         Object[] objectArray3 = new Object[]{null, var3, new Long(xorValue9)};
         objectArray2 = objectArray3;
         objectArray3[0] = var9;
      }

      Object[] objectArray4 = objectArray2;
      return stripEnd((String)objectArray4[0], (String)objectArray4[1], (Long)objectArray4[2]);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static String stripStart(String var0, String var1, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      byte var11 = 102;
      int var12;
      if (var0 != null && (var12 = var0.length()) != 0) {
         int var13 = 0;

         if (var7 > 0L && var1 == null) {
            while (var13 != var12) {
               if (!Character.isWhitespace(var0.charAt(var13))) {
                  return var0.substring(var13);
               }

               var13++;
            }

            return var0.substring(var13);
         }

         int var15 = var1.length();
         int var10001 = var11;
         if (var7 > 0L) {
            if (var15 == 0) {
               return var0;
            }

            var15 = var13;
            var10001 = var12;
         }

         while (var15 != var10001 && var1.indexOf(var0.charAt(var13)) != -1) {
            var15 = ++var13;
            var10001 = var12;
         }

         return var0.substring(var13);
      }

      return var0;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static String stripEnd(String var0, String var1, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      byte var11 = 0;
      int var12;
      if (var0 != null && (var12 = var0.length()) != 0) {
         if (var8 >= 0L && var1 == null) {
            while (var12 != 0) {
               int var16 = var12 - 1;

               if (!Character.isWhitespace(var0.charAt(var16))) {
                  return var0.substring(0, var12);
               }

               var12--;
            }

            return var0.substring(0, var12);
         }

         int var14 = var1.length();
         if (var8 >= 0L) {
            if (var14 == 0) {
               return var0;
            }

            var14 = var12;
         }

         while (var14 != 0) {
            char var10001 = var0.charAt(var12 - 1);
            if (var8 < 0L) {
               return var1.substring(var10001, var11);
            }

            if (var1.indexOf(var10001) == -1) {
               break;
            }

            var14 = --var12;
         }

         return var0.substring(0, var12);
      }

      return var0;
   }

   public static String[] stripAll(String[] stringArray, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue11 = var7 ^ 102757311272129L;

      return stripAll((long)(xorValue11), (java.lang.String[])(stringArray), (java.lang.String)((String)null));
   }

   public static String[] stripAll(long var0, String[] stringArray2, String var3) {
      long var8 = var0;

      var8 = a ^ var8;
      long xorValue12 = var8 ^ 15976462548156L;
      byte var13 = 0;
      int length2;
      if (stringArray2 != null && (length2 = stringArray2.length) != 0) {
         String[] stringArray3 = new String[length2];

         for (int var16 = 0; var16 < length2; var16++) {
            int var10001 = var13;
            if (var8 > 0L) {
               var10001 = var16;
            }

            final java.lang.String var17Arg0 = stringArray2[var16];

            stringArray3[var10001] = strip(var17Arg0, xorValue12, var3);
         }

         return stringArray3;
      }

      return stringArray2;
   }

   // Legacy entry retained for reflective and external callers.
   public static String[] method_58cbdedbea91(long var0, String[] stringArray2, String var3) {
      return stripAll(var0, stringArray2, var3);
   }

   public static boolean equals(String var0, long var1, String var3) {
      return var0 == null ? var3 == null : var0.equals(var3);
   }

   public static boolean equalsIgnoreCase(long var0, String var2, String var3) {
      return var2 == null ? var3 == null : var2.equalsIgnoreCase(var3);
   }

   public static int method_b7fe5716c215(long var0, String var2, int var3) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue13 = var7 ^ 134569275304041L;

      return isEmpty(xorValue13, var2) ? -1 : var2.indexOf(var3);
   }

   public static int method_bdd9fb3f0a0c(long var0, String var2, int var3, int var4) {
      long var9 = var0;

      var9 = a ^ var9;
      long xorValue14 = var9 ^ 45689273083694L;

      return isEmpty(xorValue14, var2) ? -1 : var2.indexOf(var3, var4);
   }

   public static int indexOf(String var0, String var1, long var2) {
      return var0 != null && var1 != null ? var0.indexOf(var1) : -1;
   }

   public static int ordinalIndexOf(long var0, String var2, String var3, int var4) {
      long var10 = var0;

      var10 = a ^ var10;
      long xorValue15 = var10 ^ 77694333476782L;

      final boolean var10006Arg4 = false;
      java.lang.Integer var10006Arg3 = new Integer(var4);

      java.lang.Long var10006Arg1 = new Long(xorValue15);

      return ordinalIndexOf((java.lang.String)(var2), (long)(var10006Arg1), (java.lang.String)(var3), (int)(var10006Arg3), (boolean)(var10006Arg4));
   }

   private static int ordinalIndexOf(String var0, long var1, String var3, int var4, boolean var5) {
      long var11 = var1;

      var11 = a ^ var11;
      byte var15 = 102;
      if (var0 != null && var3 != null) {
         int var10000 = var4;
         if (var11 >= 0L) {
            if (var4 <= 0) {
               return -1;
            }

            var10000 = var3.length();
         }

         if (var10000 == 0) {
            return var5 ? var0.length() : 0;
         }

         int var16 = 0;
         int var17 = var5 ? var0.length() : -1;

         while (true) {
            boolean advanceSearchIteration = false;

            if (var5) {
               var17 = var0.lastIndexOf(var3, var17 - 1);
            } else {
               var17 = var0.indexOf(var3, var17 + 1);
            }

            int var19 = var17;
            int var10001 = var15;

            do {
               if (var11 > 0L) {
                  if (var19 < 0) {
                     return var17;
                  }

                  var19 = ++var16;
                  var10001 = var4;
               }

               if (var19 < var10001) { advanceSearchIteration = true; break; }

               var19 = var17;
               var10001 = var15;
            } while (var11 < 0L);
            if (advanceSearchIteration) { continue; }

            return var17;
         }
      } else {
         return -1;
      }
   }

   // Legacy entry retained for reflective and external callers.
   private static int method_ccc61585c084(String var0, long var1, String var3, int var4, boolean var5) {
      return ordinalIndexOf(var0, var1, var3, var4, var5);
   }

   public static int method_e64a46780ce1(String var0, String var1, int var2, long var3) {
      long var10 = var3;
      var10 = a ^ var10;
      if (var0 != null) {
         if (var10 > 0L && var1 == null) {
            return -1;
         }

         return var1.length() == 0 && var2 >= var0.length() ? var0.length() : var0.indexOf(var1, var2);
      }

      return -1;
   }

   public static int method_63922237cd48(String var0, long var1, String var3) {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue16 = var7 ^ 82337791969947L;

      final int var10005Arg3 = 0;
      java.lang.Long var10005Arg1 = new Long(xorValue16);

      return indexOfIgnoreCase(var0, var10005Arg1, var3, var10005Arg3);
   }

   public static int indexOfIgnoreCase(String var0, long var1, String var3, int var4) {
      long var8 = var1;

      var8 = a ^ var8;

      if (var0 != null && var3 != null) {
         int var14 = var0.length() - var3.length() + 1;
         int var10000 = var4;
         if (var8 > 0L) {
            if (var4 > var14) {
               return -1;
            }

            var10000 = var3.length();
         }
         if (var10000 == 0) {
            return var4;
         }
         for (int var15 = var4; var15 < var14 || var8 <= 0L; var15++) {
            boolean var17 = var0.regionMatches(true, var15, var3, 0, var3.length());

            if (var17) {
               return var15;
            }
         }
      }
      return -1;
   }

   public static int method_1e843d29bf58(long var0, String var2, int var3) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue17 = var7 ^ 46253160065849L;

      return isEmpty(xorValue17, var2) ? -1 : var2.lastIndexOf(var3);
   }

   public static int method_d195f848b52f(String var0, long var1, int var3, int var4) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue18 = var8 ^ 32530147395686L;

      return isEmpty(xorValue18, var0) ? -1 : var0.lastIndexOf(var3, var4);
   }

   public static int method_b3263f9c3564(String var0, String var1, long var2) {
      return var0 != null && var1 != null ? var0.lastIndexOf(var1) : -1;
   }

   public static int lastOrdinalIndexOf(String var0, String var1, int var2, long var3) {
      long var9 = var3;
      var9 = a ^ var9;
      long xorValue19 = var9 ^ 74472377008824L;

      final boolean var10006Arg4_ = true;
      java.lang.Integer var10006Arg3_ = new Integer(var2);

      java.lang.Long var10006Arg1_ = new Long(xorValue19);

      return ordinalIndexOf((java.lang.String)(var0), (long)(var10006Arg1_), (java.lang.String)(var1), (int)(var10006Arg3_), (boolean)(var10006Arg4_));
   }

   public static int lastIndexOf(String var0, String var1, long var2, int var4) {
      return var0 != null && var1 != null ? var0.lastIndexOf(var1, var4) : -1;
   }

   public static int method_a0318c346b21(String var0, String var1, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue20 = var8 ^ 883846460376L;
      if (var0 != null && var1 != null) {
         final int var10005Arg3_ = var0.length();
         java.lang.Long var10005Arg1_ = new Long(xorValue20);

         return lastIndexOfIgnoreCase(var0, var10005Arg1_, var1, var10005Arg3_);
      }

      return -1;
   }

   public static int lastIndexOfIgnoreCase(String var0, long var1, String var3, int var4) {
      long var8 = var1;

      int var12 = var4;
      var8 = a ^ var8;

      if (var0 != null && var3 != null) {
         int var10000 = var12;
         if (var8 > 0L) {
            if (var12 > var0.length() - var3.length()) {
               var12 = var0.length() - var3.length();
            }

            var10000 = var12;
         }
         if (var8 >= 0L) {
            if (var10000 < 0) {
               return -1;
            }

            var10000 = var3.length();
         }
         if (var10000 == 0) {
            return var12;
         }
         for (int var14 = var12; var14 >= 0 || var8 <= 0L; var14--) {
            boolean var16 = var0.regionMatches(true, var14, var3, 0, var3.length());

            if (var16) {
               return var14;
            }
         }
      }
      return -1;
   }

   public static boolean contains(String var0, long var1, int var3) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue21 = var9 ^ 119621797517028L;

      return isEmpty(xorValue21, var0) ? false : var0.indexOf(var3) >= 0;
   }

   public static boolean method_8815c52b06f4(String var0, long var1, String var3) {
      long var9 = var1;

      var9 = a ^ var9;
      if (var0 != null) {
         String var10000 = var3;
         if (var9 > 0L) {
            if (var3 == null) {
               return false;
            }

            var10000 = var0;
         }

         return var10000.indexOf(var3) >= 0;
      }

      return false;
   }

   public static boolean containsIgnoreCase(String var0, long var1, String var3) {
      long var9 = var1;

      var9 = a ^ var9;

      if (var0 != null && var3 != null) {
         int var12 = var3.length();
         int var13 = var0.length() - var12;
         for (int var14 = 0; var14 <= var13 || var9 < 0L; var14++) {
            boolean var10000 = var0.regionMatches(true, var14, var3, 0, var12);

            if (var10000) {
               return true;
            }
         }
      }
      return false;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static int indexOfAny(String var0, long var1, char[] charArray) {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue22 = var7 ^ 68565629817522L;
      long xorValue23 = var7 ^ 65270026667226L;
      int var13 = (int)((var7 ^ 65270026667226L) >>> 32);
      int var14 = (int)(xorValue23 << 32 >>> 48);
      int var15 = (int)(xorValue23 << 48 >>> 48);
      long xorValue24 = var7 ^ 8018101191510L;
      byte var18 = 102;

      if ((!isEmpty(xorValue24, var0))
         && (!ArrayUtils.method_7790f1e1264b(charArray, xorValue22))) {
         int var19 = var0.length();
         int var20 = var19 - 1;
         int length3 = charArray.length;
         int var22 = length3 - 1;
         int var23 = 0;

         while (var23 < var19 || var7 < 0L) {
            char var24 = var0.charAt(var23);
            int var25 = 0;

            while (true) {
               boolean advanceSearchIteration = false;

               char var10000;

               if (var25 < length3) {
                  var10000 = charArray[var25];
               } else {
                  var23++;
                  var10000 = (char)var18;
                  if (var7 >= 0L) {
                     break;
                  }
               }
               char var32 = var24;

               while (true) {
                  while (true) {
                     if (var7 > 0L) {
                        if (var10000 == var32) {
                           int var30 = var23;
                           if (var23 >= var20) {
                              return var23;
                           }
                           var30 = var25;
                           if (var30 >= var22) {
                              return var23;
                           }
                           java.lang.Integer var10005Arg0__ = null;
                           java.lang.Integer var10005Arg1__ = null;
                           java.lang.Integer var10005Arg2__ = null;
                           var10005Arg2__ = new Integer(var14);
                           var10005Arg1__ = new Integer(var13);
                           var10005Arg0__ = new Integer(var24);
                           if (!CharUtils.isHighSurrogate(var10005Arg0__, var10005Arg1__, var10005Arg2__, var15)) {
                              return var23;
                           }
                           var10000 = charArray[var25 + 1];
                           if (var10000 == var0.charAt(var23 + 1)) {
                              return var23;
                           }
                        }
                        var25++;
                        advanceSearchIteration = true;
                        break;
                     }
                  }
                  if (advanceSearchIteration) { break; }
               }
               if (advanceSearchIteration) { continue; }
            }
         }

         return -1;
      }

      return -1;
   }

   public static int method_b6fc9c990dbc(String var0, String var1, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue25 = var8 ^ 117941534186346L;
      long xorValue26 = var8 ^ 67804719183699L;

      if ((!isEmpty(xorValue26, var0))
         && (!isEmpty(xorValue26, var1))) {
         return indexOfAny(var0, xorValue25, var1.toCharArray());
      }

      return -1;
   }

   public static boolean method_00f182505dec(long var0, String var2, char[] charArray2) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue27 = var7 ^ 6998738616811L;
      long xorValue28 = var7 ^ 3699973232515L;
      int var13 = (int)((var7 ^ 3699973232515L) >>> 32);
      int var14 = (int)(xorValue28 << 32 >>> 48);
      int var15 = (int)(xorValue28 << 48 >>> 48);
      long xorValue29 = var7 ^ 69593356095503L;
      byte var18 = 0;

      if ((!isEmpty(xorValue29, var2))
         && (!ArrayUtils.method_7790f1e1264b(charArray2, xorValue27))) {
         int var19 = var2.length();
         int length4 = charArray2.length;
         int var21 = var19 - 1;
         int var22 = length4 - 1;
         int var23 = 0;

         while (var23 < var19 || var7 < 0L) {
            boolean advanceSearchIteration = false;

            char var24 = var2.charAt(var23);
            char var10000 = 0;
            int var31 = var18;

            {
               while (var31 == 0) {
                  int var25 = var10000;

                  {
                     while (true) {
                        if (var25 < length4) {
                           var10000 = charArray2[var25];
                        } else {
                           var23++;
                           var10000 = (char)var18;
                           if (var7 > 0L) { advanceSearchIteration = true; break; }
                        }

                        {
                           if (var7 >= 0L) {
                              var31 = var24;
                              if (var7 <= 0L) {
                                 java.lang.Integer var10005Arg0___ = null;
                                 java.lang.Integer var10005Arg1___ = null;
                                 java.lang.Integer var10005Arg2___ = null;
                                 var10005Arg2___ = new Integer(var14);
                                 var10005Arg1___ = new Integer(var31);
                                 var10005Arg0___ = new Integer(var10000);
                                 var10000 = (char)(CharUtils.isHighSurrogate(var10005Arg0___, var10005Arg1___, var10005Arg2___, var15) ? 1 : 0);
                                 if (var10000 == 0) {
                                    return true;
                                 }
                                 int var30 = var25;
                                 int var32 = var22;

                                 if (var25 == var22) {
                                    return true;
                                 }

                                 var30 = var23;
                                 var32 = var21;

                                 if (var30 < var32 && charArray2[var25 + 1] == var2.charAt(var23 + 1)) {
                                    return true;
                                 }
                              } else { if (var10000 == var24) {
                                    var10000 = var24;
                                    var31 = var13;
                                    java.lang.Integer var10005Arg0___ = null;
                                    java.lang.Integer var10005Arg1___ = null;
                                    java.lang.Integer var10005Arg2___ = null;
                                    var10005Arg2___ = new Integer(var14);
                                    var10005Arg1___ = new Integer(var31);
                                    var10005Arg0___ = new Integer(var10000);
                                    var10000 = (char)(CharUtils.isHighSurrogate(var10005Arg0___, var10005Arg1___, var10005Arg2___, var15) ? 1 : 0);
                                    if (var10000 == 0) {
                                       return true;
                                    }
                                    int var30 = var25;
                                    int var32 = var22;

                                    if (var25 == var22) {
                                       return true;
                                    }

                                    var30 = var23;
                                    var32 = var21;

                                    if (var30 < var32 && charArray2[var25 + 1] == var2.charAt(var23 + 1)) {
                                       return true;
                                    }
                                 } }
                           } else {
                              if (var10000 == 0) {
                                 return true;
                              }
                              int var30 = var25;
                              int var32 = var22;

                              if (var30 < var32 && charArray2[var25 + 1] == var2.charAt(var23 + 1)) {
                                 return true;
                              }
                           }
                        }

                        var25++;
                     }
                     if (advanceSearchIteration) { break; }
                  }
               }
               if (advanceSearchIteration) { continue; }
            }

            return ((var10000 & 1) != 0);
         }

         return false;
      }

      return false;
   }

   public static boolean containsAny(String var0, String var1, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue30 = var7 ^ 106214259762807L;
      if (var1 == null) {
         return false;
      }

      return method_00f182505dec(xorValue30, var0, var1.toCharArray());
   }

   public static int indexOfAnyBut(String var0, char[] charArray3, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue31 = var7 ^ 88629677301203L;
      long xorValue32 = var7 ^ 94125394086843L;
      int var13 = (int)((var7 ^ 94125394086843L) >>> 32);
      int var14 = (int)(xorValue32 << 32 >>> 48);
      int var15 = (int)(xorValue32 << 48 >>> 48);
      long xorValue33 = var7 ^ 116055493970999L;

      if ((!isEmpty(xorValue33, var0))
         && (!ArrayUtils.method_7790f1e1264b(charArray3, xorValue31))) {
         int var19 = var0.length();
         int var20 = var19 - 1;
         int length5 = charArray3.length;
         int var22 = length5 - 1;

         for (int var23 = 0; var23 < var19; var23++) {
            boolean advanceSearchIteration = false;

            char var24 = var0.charAt(var23);

            for (int var25 = 0; var25 < length5; var25++) {
               if (charArray3[var25] == var24) {
                  if (var23 >= var20 || var25 >= var22) { advanceSearchIteration = true; break; }

                  java.lang.Integer var10005Arg0____ = null;
                  java.lang.Integer var10005Arg1____ = null;
                  java.lang.Integer var10005Arg2____ = null;

                  var10005Arg2____ = new Integer(var14);
                  var10005Arg1____ = new Integer(var13);
                  var10005Arg0____ = new Integer(var24);

                  if (!CharUtils.isHighSurrogate(var10005Arg0____, var10005Arg1____, var10005Arg2____, var15)
                     || charArray3[var25 + 1] == var0.charAt(var23 + 1)) { advanceSearchIteration = true; break; }
               }
            }
            if (advanceSearchIteration) { continue; }

            return var23;
         }

         return -1;
      }

      return -1;
   }

   public static int method_bc9e3fa224f6(String var0, String var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue34 = var9 ^ 109780416989591L;
      int var11 = (int)((var9 ^ 109780416989591L) >>> 32);
      int var12 = (int)(xorValue34 << 32 >>> 48);
      int var13 = (int)(xorValue34 << 48 >>> 48);
      long xorValue35 = var9 ^ 105339409255963L;

      if ((!isEmpty(xorValue35, var0))
         && (!isEmpty(xorValue35, var1))) {
         int var17 = var0.length();

         for (int var18 = 0; var18 < var17; var18++) {
            char var19 = var0.charAt(var18);
            boolean var20 = var1.indexOf(var19) >= 0;
            if (var18 + 1 < var17) {
               java.lang.Integer var10005Arg0_____ = null;
               java.lang.Integer var10005Arg1_____ = null;
               java.lang.Integer var10005Arg2_____ = null;

               var10005Arg2_____ = new Integer(var12);
               var10005Arg1_____ = new Integer(var11);
               var10005Arg0_____ = new Integer(var19);

               if (CharUtils.isHighSurrogate(var10005Arg0_____, var10005Arg1_____, var10005Arg2_____, var13)) {
                  char var21 = var0.charAt(var18 + 1);
                  if (var20 && var1.indexOf(var21) < 0) {
                     return var18;
                  }
                  continue;
               }
            }

            if (!var20) {
               return var18;
            }
         }

         return -1;
      }

      return -1;
   }

   public static boolean containsOnly(String var0, long var1, char[] charArray4) {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue36 = var7 ^ 111341090417511L;
      byte var13 = 102;

      if (var7 >= 0L && var0 == null) {
         return false;
      }

      int var16 = var0.length();
      byte var10001 = var13;
      if (var7 >= 0L) {
         if (var16 == 0) {
            return true;
         }

         var16 = charArray4.length;
         var10001 = var13;
      }

      if (var7 > 0L) {
         if (var16 == 0) {
            return false;
         }

         var16 = indexOfAnyBut(var0, charArray4, xorValue36);
         var10001 = var13;
      }

      if (var7 > 0L) {
         var10001 = -1;
      }

      return var16 == var10001;
   }

   public static boolean method_74546ed9c1f6(long var0, String var2, String var3) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue37 = var7 ^ 65762257121922L;
      return (var2 != null) && (containsOnly(var2, xorValue37, var3.toCharArray()));
   }

   public static boolean containsNone(long var0, String var2, char[] charArray5) {
      long var9 = var0;

      var9 = a ^ var9;
      long xorValue38 = var9 ^ 106140083406826L;
      int var11 = (int)((var9 ^ 106140083406826L) >>> 32);
      int var12 = (int)(xorValue38 << 32 >>> 48);
      int var13 = (int)(xorValue38 << 48 >>> 48);
      byte var14 = 0;
      if (var2 == null) {
         return true;
      }

      int var15 = var2.length();
      int var16 = var15 - 1;
      int length6 = charArray5.length;
      int var18 = length6 - 1;
      int var19 = 0;

      while (var19 < var15 || var9 < 0L) {
         boolean advanceSearchIteration = false;

         char var20 = var2.charAt(var19);
         char var10000 = 0;
         int var25 = var14;

         {
            while (var25 == 0) {
               int var21 = var10000;

               {
                  while (true) {
                     if (var21 < length6) {
                        var10000 = charArray5[var21];
                     } else {
                        var19++;
                        var10000 = (char)var14;
                        if (var9 > 0L) { advanceSearchIteration = true; break; }
                     }

                     {
                        if (var9 >= 0L) {
                           var25 = var20;
                           if (var9 <= 0L) {
                              break;
                           }
                           {
                              if (var10000 == var20) {
                                 var10000 = var20;
                                 var25 = var11;
                                 java.lang.Integer var10005Arg0______ = null;
                                 java.lang.Integer var10005Arg1______ = null;
                                 java.lang.Integer var10005Arg2______ = null;
                                 var10005Arg2______ = new Integer(var12);
                                 var10005Arg1______ = new Integer(var25);
                                 var10005Arg0______ = new Integer(var10000);
                                 var10000 = (char)(CharUtils.isHighSurrogate(var10005Arg0______, var10005Arg1______, var10005Arg2______, var13) ? 1 : 0);
                                 if (var10000 == 0) {
                                    return false;
                                 }
                                 int var24 = var21;
                                 int var26 = var18;

                                 if (var21 == var18) {
                                    return false;
                                 }

                                 var24 = var19;
                                 var26 = var16;

                                 if (var24 < var26 && charArray5[var21 + 1] == var2.charAt(var19 + 1)) {
                                    return false;
                                 }
                              }
                           }
                        } else {
                           if (var10000 == 0) {
                              return false;
                           }
                           int var24 = var21;
                           int var26 = var18;

                           if (var24 < var26 && charArray5[var21 + 1] == var2.charAt(var19 + 1)) {
                              return false;
                           }
                        }
                     }

                     var21++;
                  }
                  if (advanceSearchIteration) { break; }
               }
            }
            if (advanceSearchIteration) { continue; }
         }

         return ((var10000 & 1) != 0);
      }

      return true;
   }

   public static boolean method_e619622bcebb(long var0, String var2, String var3) {
      long var8 = var0;

      var8 = a ^ var8;
      long xorValue39 = var8 ^ 9961686985218L;
      return (var2 == null) || (containsNone(xorValue39, var2, var3.toCharArray()));
   }

   public static int method_de142a4a2f1f(String var0, long var1, String[] stringArray4) {
      long var8 = var1;

      var8 = a ^ var8;
      byte var11 = 102;
      if (var0 != null && stringArray4 != null) {
         int length7 = stringArray4.length;
         int var13 = Integer.MAX_VALUE;
         int var14 = 0;
         int var15 = 0;

         while (var15 < length7) {
            String var16 = stringArray4[var15];
            String var10000 = var16;
            if (var8 <= 0L) {
               var14 = var10000.indexOf(var16);
               if (var14 == -1) {
                  if (var8 < 0L) {
                     continue;
                  }
               } else if (var14 < var13) {
                  var13 = var14;
               }
            } else { if (var16 != null) {
                  var10000 = var0;
                  var14 = var10000.indexOf(var16);
                  if (var14 != -1 && var14 < var13) {
                     var13 = var14;
                  }
               } }

            var15++;
         }

         int var19 = var13;
         if (var8 >= 0L) {
            int var10001 = var11;

            var10001 = Integer.MAX_VALUE;

            var19 = var13 == var10001 ? -1 : var13;
         }

         return var19;
      }

      return -1;
   }

   public static int lastIndexOfAny(long var0, String var2, String[] stringArray5) {
      long var8 = var0;

      var8 = a ^ var8;

      if (var2 != null && stringArray5 != null) {
         int length8 = stringArray5.length;
         int var13 = -1;
         int var14 = 0;
         int var15 = 0;

         while (var15 < length8) {
            String var16 = stringArray5[var15];
            if (var8 < 0L) {
               continue;
            }
            if (var16 != null) {
               var14 = var2.lastIndexOf(var16);
               if (var8 <= 0L) {
                  continue;
               }
               if (var14 > var13) {
                  var13 = var14;
               }
            }

            var15++;
         }

         return var13;
      }

      return -1;
   }

   public static String method_e60a5c6cc1bc(long var0, String var2, int var3) {
      long var9 = var0;

      int var7 = var3;
      var9 = a ^ var9;
      byte var11 = 0;
      if (var2 == null) {
         return null;
      }

      int var10000 = var7;
      int var10001 = var11;
      if (var9 > 0L) {
         if (var7 < 0) {
            var7 += var2.length();
         }

         var10000 = var7;
         var10001 = var11;
      }

      if (var9 >= 0L) {
         if (var10000 < 0) {
            var7 = 0;
         }

         var10000 = var7;
         var10001 = var2.length();
      }

      return var10000 > var10001 ? "" : var2.substring(var7);
   }

   public static String substring(String var0, int var1, int var2, long var3) {
      int var8 = var1;
      int var12 = var2;
      long var10 = var3;
      var10 = a ^ var10;
      byte var13 = 0;
      if (var0 == null) {
         return null;
      }

      int var10000 = var12;
      int var10001 = var13;
      if (var10 >= 0L) {
         if (var12 < 0) {
            var12 += var0.length();
         }

         var10000 = var8;
         var10001 = var13;
      }

      if (var10 >= 0L) {
         if (var10000 < 0) {
            var8 += var0.length();
         }

         var10000 = var12;
         var10001 = var0.length();
      }

      if (var10 > 0L) {
         if (var10000 > var10001) {
            var12 = var0.length();
         }

         var10000 = var8;

         var10001 = var12;
      }

      if (var10000 > var10001) {
         return "";
      }

      var10000 = var8;

      if (var10 >= 0L) {
         if (var10000 < 0) {
            var8 = 0;
         }

         var10000 = var12;
      }

      if (var10000 < 0) {
         var12 = 0;
      }

      return var0.substring(var8, var12);
   }

   public static String left(String var0, int var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      byte var11 = 102;
      if (var0 == null) {
         return null;
      }

      int var10000 = var1;
      int var10001 = var11;
      if (var9 > 0L) {
         if (var1 < 0) {
            return "";
         }

         var10000 = var0.length();
         var10001 = var1;
      }

      return var10000 <= var10001 ? var0 : var0.substring(0, var1);
   }

   public static String right(String var0, long var1, int var3) {
      long var8 = var1;

      var8 = a ^ var8;
      byte var11 = 102;
      if (var0 == null) {
         return null;
      }

      int var10000 = var3;
      int var10001 = var11;
      if (var8 >= 0L) {
         if (var3 < 0) {
            return "";
         }

         var10000 = var0.length();
         var10001 = var3;
      }

      return var10000 <= var10001 ? var0 : var0.substring(var0.length() - var3);
   }

   public static String mid(long var0, String var2, int var3, int var4) {
      long var9 = var0;

      int var12 = var3;

      var9 = a ^ var9;
      byte var13 = 0;
      if (var2 == null) {
         return null;
      }

      int var10000 = var4;
      int var10001 = var13;
      if (var9 >= 0L) {
         if (var4 < 0) {
            return "";
         }

         var10000 = var12;
         var10001 = var13;
      }

      if (var9 > 0L) {
         if (var10000 > var2.length()) {
            return "";
         }

         var10000 = var12;
         var10001 = var13;
      }

      if (var9 >= 0L) {
         if (var10000 < 0) {
            var12 = 0;
         }

         var10000 = var2.length();
         var10001 = var12 + var4;
      }

      return var10000 <= var10001 ? var2.substring(var12) : var2.substring(var12, var12 + var4);
   }

   public static String substringBefore(String var0, String var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue40 = var9 ^ 31934676908201L;

      if (isEmpty(xorValue40, var0) || var1 == null) {
         return var0;
      }

      if (var1.length() == 0) {
         return "";
      }

      int var14 = var0.indexOf(var1);
      return var14 == -1 ? var0 : var0.substring(0, var14);
   }

   public static String substringAfter(long var0, String var2, String var3) {
      long var8 = var0;

      var8 = a ^ var8;
      long xorValue41 = var8 ^ 8007896996399L;

      if (isEmpty(xorValue41, var2)) {
         return var2;
      }

      int var14 = var2.indexOf(var3);
      return var14 == -1 ? "" : var2.substring(var14 + var3.length());
   }

   public static String substringBeforeLast(String var0, long var1, String var3) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue42 = var9 ^ 52830559748653L;

      if ((!isEmpty(xorValue42, var0))
         && (!isEmpty(xorValue42, var3))) {
         int var14 = var0.lastIndexOf(var3);
         if (var14 == -1) {
            return var0;
         }

         return var0.substring(0, var14);
      }

      return var0;
   }

   public static String substringAfterLast(long var0, String var2, String var3) {
      long var9 = var0;

      var9 = a ^ var9;
      long xorValue43 = var9 ^ 73356903769956L;

      if (isEmpty(xorValue43, var2)) {
         return var2;
      }

      if (isEmpty(xorValue43, var3)) {
         return "";
      }

      int var14 = var2.lastIndexOf(var3);

      int var10001 = -1;
      if (var9 > 0L) {
         if (var14 == -1) {
            return "";
         }

         var10001 = var2.length() - var3.length();
      }

      return var14 != var10001 ? var2.substring(var14 + var3.length()) : "";
   }

   public static String method_4b1110755280(String var0, String var1, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue44 = var7 ^ 19896227530492L;

      return substringBetween(var0, xorValue44, var1, var1);
   }

   public static String substringBetween(String var0, long var1, String var3, String var4) {
      long var9 = var1;

      var9 = a ^ var9;
      byte var13 = 0;
      if (var0 != null) {
         String var10000 = var3;
         if (var9 >= 0L) {
            if (var3 == null) {
               return null;
            }

            var10000 = var4;
         }

         if (var10000 != null) {
            int var14 = var0.indexOf(var3);
            byte var10001 = var13;
            if (var9 >= 0L) {
               var10001 = -1;
            }

            if (var14 != var10001) {
               int var15 = var0.indexOf(var4, var14 + var3.length());
               if (var15 != -1) {
                  return var0.substring(var14 + var3.length(), var15);
               }
            }

            return null;
         }
      }

      return null;
   }

   public static String[] substringsBetween(String var0, String var1, long var2, String var4) {
      long var8 = var2;

      var8 = a ^ var8;
      long xorValue45 = var8 ^ 14289810775626L;
      byte var15 = 0;
      if (var0 != null) {
         int var10000 = (isEmpty(xorValue45, var1) ? 1 : 0);
         if (var8 >= 0L) {
            if (var10000 != 0) {
               return null;
            }

            var10000 = (isEmpty(xorValue45, var4) ? 1 : 0);
         }

         if ((var10000 == 0)) {
            int var16 = var0.length();
            if (var16 == 0) {
               return ArrayUtils.EMPTY_STRING_ARRAY;
            }

            int var17 = var4.length();
            int var18 = var1.length();
            ArrayList arrayList = new ArrayList();
            int var20 = 0;

            while (true) {
               if (var20 < var16 - var17) {
                  int var21 = var0.indexOf(var1, var20);
                  var10000 = var21;
                  if (var8 < 0L) {
                     break;
                  }
                  if (var8 <= 0L) {
                     var21 = var10000;
                     int var22 = var0.indexOf(var4, var21);
                     int var28 = var22;

                     if (!(var22 < 0)) {
                        arrayList.add(var0.substring(var21, var22));
                        var20 = var22 + var17;
                        var28 = var15;

                        continue;
                     }
                  } else { if (!(var21 < 0)) {
                        var10000 = var21 + var18;
                        var21 = var10000;
                        int var22 = var0.indexOf(var4, var21);
                        int var28 = var22;

                        if (!(var22 < 0)) {
                           arrayList.add(var0.substring(var21, var22));
                           var20 = var22 + var17;
                           var28 = var15;

                           continue;
                        }
                     } }
               }

               if (var8 < 0L || var8 <= 0L) {
                  return ((java.lang.String[]) arrayList.toArray(new String[var15]));
               }

               var10000 = (arrayList.isEmpty() ? 1 : 0);
               break;
            }

            if (var10000 != 0) {
               return null;
            }

            return ((java.lang.String[]) arrayList.toArray(new String[arrayList.size()]));
         }
      }

      return null;
   }

   /** @deprecated */
   public static String method_2b4fcbcfc657(String var0, long var1, String var3) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue46 = var9 ^ 47561095081450L;

      return substringBetween(var0, xorValue46, var3, var3);
   }

   /** @deprecated */
   public static String getNestedString(long var0, String var2, String var3, String var4) {
      long var8 = var0;

      var8 = a ^ var8;
      long xorValue47 = var8 ^ 103857449067392L;

      return substringBetween(var2, xorValue47, var3, var4);
   }

   public static String[] method_18b80b641be2(long var0, String var2) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue48 = var7 ^ 103462996655084L;

      final java.lang.Object var10005Arg2_______ = null;
      final int var10005Arg3_______ = -1;
      java.lang.Long var10005Arg1_______ = new Long(xorValue48);

      return method_ace87828d42f(var2, var10005Arg1_______, (String)var10005Arg2_______, var10005Arg3_______);
   }

   public static String[] method_fea40d207ad3(String var0, int var1, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue49 = var7 ^ 102421615982122L;

      final boolean var10005Arg3________ = false;
      java.lang.Integer var10005Arg2________ = new Integer(var1);

      java.lang.Long var10005Arg0________ = new Long(xorValue49);

      return splitWorker(var10005Arg0________, var0, var10005Arg2________, var10005Arg3________);
   }

   public static String[] split(long var0, String var2, String var3) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue50 = var7 ^ 128591621363730L;

      final boolean var10006Arg4__ = false;
      java.lang.Integer var10006Arg3__ = new Integer(-1);

      java.lang.Long var10006Arg0__ = new Long(xorValue50);

      return method_109efd1e0bd5(var10006Arg0__, var2, var3, var10006Arg3__, var10006Arg4__);
   }

   public static String[] method_ace87828d42f(String var0, long var1, String var3, int var4) {
      long var11 = var1;

      var11 = a ^ var11;
      long xorValue51 = var11 ^ 5658603531299L;

      final boolean var10006Arg4___ = false;
      java.lang.Integer var10006Arg3___ = new Integer(var4);

      java.lang.Long var10006Arg0___ = new Long(xorValue51);

      return method_109efd1e0bd5(var10006Arg0___, var0, var3, var10006Arg3___, var10006Arg4___);
   }

   public static String[] method_33511c63f507(long var0, String var2, String var3) {
      long var8 = var0;

      var8 = a ^ var8;
      long xorValue52 = var8 ^ 39560296803589L;

      final boolean var10006Arg4____ = false;
      java.lang.Integer var10006Arg3____ = new Integer(-1);
      java.lang.Long var10006Arg2____ = new Long(xorValue52);

      return splitByWholeSeparatorWorker(var2, var3, var10006Arg2____, var10006Arg3____, var10006Arg4____);
   }

   public static String[] splitByWholeSeparator(String var0, String var1, int var2, long var3) {
      long var10 = var3;
      var10 = a ^ var10;
      long xorValue53 = var10 ^ 33495462342150L;

      final boolean var10006Arg4_____ = false;
      java.lang.Integer var10006Arg3_____ = new Integer(var2);
      java.lang.Long var10006Arg2_____ = new Long(xorValue53);

      return splitByWholeSeparatorWorker(var0, var1, var10006Arg2_____, var10006Arg3_____, var10006Arg4_____);
   }

   public static String[] splitByWholeSeparatorPreserveAllTokens(long var0, String var2, String var3) {
      long var9 = var0;

      var9 = a ^ var9;
      long xorValue54 = var9 ^ 1774655726188L;

      final boolean var10006Arg4______ = true;
      java.lang.Integer var10006Arg3______ = new Integer(-1);
      java.lang.Long var10006Arg2______ = new Long(xorValue54);

      return splitByWholeSeparatorWorker(var2, var3, var10006Arg2______, var10006Arg3______, var10006Arg4______);
   }

   public static String[] method_0532f5d26e23(String var0, String var1, long var2, int var4) {
      long var10 = var2;

      var10 = a ^ var10;
      long xorValue55 = var10 ^ 77756449295992L;

      final boolean var10006Arg4_______ = true;
      java.lang.Integer var10006Arg3_______ = new Integer(var4);
      java.lang.Long var10006Arg2_______ = new Long(xorValue55);

      return splitByWholeSeparatorWorker(var0, var1, var10006Arg2_______, var10006Arg3_______, var10006Arg4_______);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private static String[] splitByWholeSeparatorWorker(String var0, String var1, long var2, int var4, boolean var5) {
      long var12 = var2;

      byte var11 = (byte)(var5 ? 1 : 0);
      var12 = a ^ var12;
      long xorValue56 = var12 ^ 98089707442032L;
      byte var21 = 102;
      if (var0 == null) {
         return null;
      }

      int var22 = var0.length();
      if (var12 >= 0L && var22 == 0) {
         return ArrayUtils.EMPTY_STRING_ARRAY;
      }

      if (var1 != null && !"".equals(var1)) {
         int var23 = var1.length();
         ArrayList arrayList2 = new ArrayList();
         int var25 = 0;
         int var26 = 0;
         int var27 = 0;

         while (true) {
            boolean advanceSearchIteration = false;

            int var10000 = var27;

            while (var10000 < var22) {
               var27 = var0.indexOf(var1, var26);
               if (var12 > 0L) {
                  if (var27 > -1) {
                     var10000 = var27;

                     if (var27 > var26) {
                        var10000 = ++var25;

                        if (var25 == var4) {
                           var27 = var22;
                           arrayList2.add(var0.substring(var26));
                           var10000 = var21;

                           advanceSearchIteration = true; break;
                        }

                        arrayList2.add(var0.substring(var26, var27));
                        var10000 = var27;

                        var26 = var10000 + var23;
                        var10000 = var21;

                        advanceSearchIteration = true; break;
                     }

                     var10000 = var11;

                     if (var10000 != 0) {
                        if (++var25 == var4) {
                           var27 = var22;
                           arrayList2.add(var0.substring(var26));
                           var10000 = var21;
                        } else {
                           arrayList2.add("");
                        }
                     }

                     var10000 = var27;

                     var26 = var10000 + var23;
                     var10000 = var21;

                     advanceSearchIteration = true; break;
                  }

                  ArrayList arrayList3 = arrayList2;

                  arrayList3.add(var0.substring(var26));
                  var27 = var22;

                  advanceSearchIteration = true; break;
               }
               if (var27 != 0) { advanceSearchIteration = true; break; }
               break;
            }
            if (advanceSearchIteration) { continue; }

            while (var12 <= 0L) {
               arrayList2.add(var0.substring(var26));
               var27 = var22;

               advanceSearchIteration = true; break;
            }
            if (advanceSearchIteration) { continue; }

            return ((java.lang.String[]) arrayList2.toArray(new String[arrayList2.size()]));
         }
      } else {
         int var17 = var11;

         Object var19 = null;

         java.lang.Long var10006Arg0________ = null;

         java.lang.Integer var10006Arg3________ = null;
         final boolean var10006Arg4________ = ((((var17 & 1) != 0)));
         var10006Arg3________ = new Integer(var4);

         var10006Arg0________ = new Long(xorValue56);

         return method_109efd1e0bd5(var10006Arg0________, var0, (String)var19, var10006Arg3________, var10006Arg4________);
      }
   }

   public static String[] method_056d0154d6d3(String var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue57 = var7 ^ 137878047881435L;

      final boolean var10006Arg4_________ = true;
      java.lang.Integer var10006Arg3_________ = new Integer(-1);
      java.lang.Object var10006Arg2_________ = null;

      java.lang.Long var10006Arg0_________ = new Long(xorValue57);

      return method_109efd1e0bd5(var10006Arg0_________, var0, (String)var10006Arg2_________, var10006Arg3_________, var10006Arg4_________);
   }

   public static String[] method_8d15f6356ff6(long var0, String var2, int var3) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue58 = var7 ^ 49605246787257L;

      final boolean var10005Arg3_________ = true;
      java.lang.Integer var10005Arg2_________ = new Integer(var3);

      java.lang.Long var10005Arg0_________ = new Long(xorValue58);

      return splitWorker(var10005Arg0_________, var2, var10005Arg2_________, var10005Arg3_________);
   }

   private static String[] splitWorker(long var0, String var2, int var3, boolean var4) {
      long var9 = var0;

      byte var11 = (byte)(var4 ? 1 : 0);
      var9 = a ^ var9;
      byte var13 = 102;
      if (var2 == null) {
         return null;
      }

      int var14 = var2.length();
      if (var14 == 0) {
         return ArrayUtils.EMPTY_STRING_ARRAY;
      }

      ArrayList arrayList4 = new ArrayList();
      int var16 = 0;
      int var17 = 0;
      byte var18 = 0;
      char var19 = 0;

      char var10000;
      while (true) {
         if (var16 >= var14 && var9 >= 0L) {
            var10000 = (char)var18;
            break;
         }

         var10000 = var2.charAt(var16);
         if (var9 < 0L) {
            break;
         }

         if (var9 > 0L) {
            if (var10000 == var3) {
               byte var21 = var18;

               if (var18 == 0) {
                  var10000 = (char)var11;
                  if (var11 != 0) {
                     arrayList4.add(var2.substring(var17, var16));
                     var21 = 0;
                     var18 = var21;
                     var19 = 1;
                  }
               } else {
                  arrayList4.add(var2.substring(var17, var16));
                  var21 = 0;
                  var18 = var21;
                  var19 = 1;
               }

               var17 = ++var16;
               var10000 = (char)var13;

               if (var10000 != 0) {
                  continue;
               }
            }

            var10000 = 0;
         }

         var19 = var10000;
         var18 = 1;
         var16++;
      }

      if (var10000 == 0) {
         char var22 = (char)var11;
         if (var9 > 0L) {
            if (var11 == 0) {
               return ((java.lang.String[]) arrayList4.toArray(new String[arrayList4.size()]));
            }

            var22 = var19;
         }

         if (var22 == 0) {
            return ((java.lang.String[]) arrayList4.toArray(new String[arrayList4.size()]));
         }
      }

      arrayList4.add(var2.substring(var17, var16));
      return ((java.lang.String[]) arrayList4.toArray(new String[arrayList4.size()]));
   }

   public static String[] method_1e5dde56a1de(String var0, String var1, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue59 = var8 ^ 62021893011086L;

      final boolean var10006Arg4__________ = true;
      java.lang.Integer var10006Arg3__________ = new Integer(-1);

      java.lang.Long var10006Arg0__________ = new Long(xorValue59);

      return method_109efd1e0bd5(var10006Arg0__________, var0, var1, var10006Arg3__________, var10006Arg4__________);
   }

   public static String[] splitPreserveAllTokens(String var0, String var1, int var2, long var3) {
      long var9 = var3;
      var9 = a ^ var9;
      long xorValue60 = var9 ^ 111657197576839L;

      final boolean var10006Arg4___________ = true;
      java.lang.Integer var10006Arg3___________ = new Integer(var2);

      java.lang.Long var10006Arg0___________ = new Long(xorValue60);

      return method_109efd1e0bd5(var10006Arg0___________, var0, var1, var10006Arg3___________, var10006Arg4___________);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private static String[] method_109efd1e0bd5(long var0, String var2, String var3, int var4, boolean var5) {
      long var12 = var0;

      byte var10 = (byte)(var5 ? 1 : 0);
      var12 = a ^ var12;
      if (var2 == null) {
         return null;
      }

      int var15 = var2.length();
      if (var15 == 0) {
         return ArrayUtils.EMPTY_STRING_ARRAY;
      }

      int var28;

      ArrayList arrayList5 = new ArrayList();
      int var17 = 1;
      int var18 = 0;
      int var19 = 0;
      int var20 = 0;
      boolean var21 = false;

      if (var12 > 0L && var3 == null) {
         while (true) {
            if (var18 >= var15 || var12 < 0L) {
               var28 = var20;
               if (var12 >= 0L && (var28 != 0 || var10 != 0 && var21)) {
                  arrayList5.add(var2.substring(var19, var18));
               }
               return ((java.lang.String[]) arrayList5.toArray(new String[arrayList5.size()]));
            }

            byte var24 = (byte)(Character.isWhitespace(var2.charAt(var18)) ? 1 : 0);

            if (var24 != 0) {
               int var25 = var20;

               if (var20 == 0) {
                  var28 = var10;
                  if (var10 != 0) {
                     var21 = true;
                     var25 = var17++;

                     if (var25 == var4) {
                        var18 = var15;
                        var21 = false;
                     }

                     arrayList5.add(var2.substring(var19, var18));
                     var25 = 0;

                     var20 = var25;
                  }
               } else {
                  var21 = true;
                  var25 = var17++;

                  if (var25 == var4) {
                     var18 = var15;
                     var21 = false;
                  }

                  arrayList5.add(var2.substring(var19, var18));
                  var25 = 0;

                  var20 = var25;
               }

               var28 = ++var18;

               var19 = var28;

               continue;
            }

            var21 = false;
            var24 = 1;

            var20 = var24;
            var18++;
         }
      }

      int var27 = var3.length();
      int var10001 = 1;
      if (var12 > 0L) {
         if (var27 == 1) {
            char var22 = var3.charAt(0);

            while (var18 < var15) {
               var28 = var2.charAt(var18);

               if (var28 == var22) {
                  int var29 = var20;

                  if (var20 == 0) {
                     var28 = var10;
                     if (var10 != 0) {
                        var21 = true;
                        var29 = var17++;

                        if (var29 == var4) {
                           var18 = var15;
                           var21 = false;
                        }

                        arrayList5.add(var2.substring(var19, var18));
                        var29 = 0;

                        var20 = var29;
                     }
                  } else {
                     var21 = true;
                     var29 = var17++;

                     if (var29 == var4) {
                        var18 = var15;
                        var21 = false;
                     }

                     arrayList5.add(var2.substring(var19, var18));
                     var29 = 0;

                     var20 = var29;
                  }

                  var28 = ++var18;

                  var19 = var28;

                  continue;
               }

               var21 = false;
               var28 = 1;

               var20 = var28;
               var18++;
            }

            var28 = var20;
            if (var12 >= 0L && (var28 != 0 || var10 != 0 && var21)) {
               arrayList5.add(var2.substring(var19, var18));
            }
            return ((java.lang.String[]) arrayList5.toArray(new String[arrayList5.size()]));
         }

         var27 = var18;
         var10001 = var15;
      }

      while (var27 < var10001) {
         var28 = var3.indexOf(var2.charAt(var18));
         if (var12 <= 0L) {
            if (var12 >= 0L && (var28 != 0 || var10 != 0 && var21)) {
               arrayList5.add(var2.substring(var19, var18));
            }
            return ((java.lang.String[]) arrayList5.toArray(new String[arrayList5.size()]));
         }

         if (var28 >= 0) {
            int var31 = var20;

            if (var20 == 0) {
               var28 = var10;
               if (var10 != 0) {
                  var21 = true;
                  var31 = var17++;
                  if (var31 == var4) {
                     var18 = var15;
                     var21 = false;
                  }
                  arrayList5.add(var2.substring(var19, var18));
                  var31 = 0;
                  var20 = var31;
               }
            } else {
               var21 = true;
               var31 = var17++;
               if (var31 == var4) {
                  var18 = var15;
                  var21 = false;
               }
               arrayList5.add(var2.substring(var19, var18));
               var31 = 0;
               var20 = var31;
            }
            var28 = ++var18;

            var19 = var28;

            var27 = var18;
            var10001 = var15;
            continue;
         }

         var21 = false;
         var28 = 1;

         var20 = var28;
         var18++;

         var27 = var18;
         var10001 = var15;
      }

      var28 = var20;

      if (var12 >= 0L && (var28 != 0 || var10 != 0 && var21)) {
         arrayList5.add(var2.substring(var19, var18));
      }

      return ((java.lang.String[]) arrayList5.toArray(new String[arrayList5.size()]));
   }

   public static String[] splitByCharacterType(long var0, String var2) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue61 = var6 ^ 36879874777890L;

      final boolean var10004Arg2 = false;
      java.lang.Long var10004Arg0 = new Long(xorValue61);

      return splitByCharacterType((long)(var10004Arg0), (java.lang.String)(var2), (boolean)(var10004Arg2));
   }

   public static String[] splitByCharacterTypeCamelCase(long var0, String var2) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue62 = var6 ^ 21014148859700L;

      final boolean var10004Arg2_ = true;
      java.lang.Long var10004Arg0_ = new Long(xorValue62);

      return splitByCharacterType((long)(var10004Arg0_), (java.lang.String)(var2), (boolean)(var10004Arg2_));
   }

   private static String[] splitByCharacterType(long var0, String var2, boolean var3) {
      int var21;
      int var20;
      long var8 = var0;

      byte var7 = (byte)(var3 ? 1 : 0);
      var8 = a ^ var8;
      byte var11 = 0;
      if (var2 == null) {
         return null;
      }

      if (var2.length() == 0) {
         return ArrayUtils.EMPTY_STRING_ARRAY;
      }

      char[] charArray6 = var2.toCharArray();
      ArrayList arrayList6 = new ArrayList();
      int var14 = 0;
      int var15 = Character.getType(charArray6[var14]);
      int var16 = var14 + 1;

      ArrayList arrayList7;
      while (true) {
         if (var16 < charArray6.length) {
            int type = Character.getType(charArray6[var16]);
            if (var8 >= 0L) {
               int var10000 = type;

               if (type != var15) {
                  var10000 = var7;

                  if (var10000 != 0) {
                     var20 = type;
                     if (type == 2 && var15 == 1) {
                        int var18 = var16 - 1;
                        int var10001 = var11;
                        if (var8 > 0L) {
                           var10001 = var14;
                        }
                        if (var18 != var10001) {
                           arrayList6.add(new String(charArray6, var14, var18 - var14));
                           var14 = var18;
                        }
                        var21 = var11;
                     } else {
                        arrayList6.add(new String(charArray6, var14, var16 - var14));
                        var20 = var16;
                        var14 = var20;
                     }
                  } else {
                     arrayList6.add(new String(charArray6, var14, var16 - var14));
                     var20 = var16;
                     var14 = var20;
                  }

                  var21 = type;
                  var15 = var21;
               }

               var16++;
               continue;
            }
         } else {
            arrayList7 = arrayList6;
            if (var8 <= 0L) {
               break;
            }

            arrayList6.add(new String(charArray6, var14, charArray6.length - var14));
         }

         arrayList7 = arrayList6;
         break;
      }

      return ((java.lang.String[]) arrayList7.toArray(new String[arrayList6.size()]));
   }

   // Legacy entry retained for reflective and external callers.
   private static String[] method_5dac6c8e12a3(long var0, String var2, boolean var3) {
      return splitByCharacterType(var0, var2, var3);
   }

   /** @deprecated */
   public static String concatenate(long var0, Object[] objectArray5) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue63 = var7 ^ 65756153228992L;

      return join((java.lang.Object[])(objectArray5), (java.lang.String)((String)null), (long)(xorValue63));
   }

   public static String method_a2e2927e3f72(Object[] objectArray6, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue64 = var7 ^ 94180123387814L;

      return join((java.lang.Object[])(objectArray6), (java.lang.String)((String)null), (long)(xorValue64));
   }

   public static String method_590d7fa3ff5d(Object[] objectArray7, long var1, int var3) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue65 = var8 ^ 102765975073110L;
      if (objectArray7 == null) {
         return null;
      }

      final int length9 = objectArray7.length;
      java.lang.Integer var10006Arg3____________ = new Integer(0);
      java.lang.Long var10006Arg2____________ = new Long(xorValue65);
      java.lang.Integer var10006Arg1____________ = new Integer(var3);

      return method_ef4bf56bfa5b(objectArray7, var10006Arg1____________, var10006Arg2____________, var10006Arg3____________, length9);
   }

   public static String method_ef4bf56bfa5b(Object[] objectArray8, int var1, long var2, int var4, int var5) {
      java.lang.Object var27;

      long var11 = var2;

      var11 = a ^ var11;
      long xorValue66 = var11 ^ 84608956871311L;
      long xorValue67 = var11 ^ 136312169971798L;
      if (objectArray8 == null) {
         return null;
      }

      int var20 = var5 - var4;
      int var10000 = var20;
      if (var11 >= 0L) {
         if (var20 <= 0) {
            return "";
         }

         var10000 = var20;
      }

      var20 = var10000 * ((objectArray8[var4] == null ? 16 : objectArray8[var4].toString().length()) + 1);
      StrBuilder strBuilder = new StrBuilder(var20);
      int var22 = var4;

      while (true) {
         while (true) {
            if (var22 < var5) {
               if (var11 > 0L && var22 > var4) {
                  java.lang.Integer var10004Arg0__ = null;

                  var10004Arg0__ = new Integer(var1);

                  strBuilder.method_c030eca8aad1(var10004Arg0__, xorValue66);
               }

               if (var11 < 0L) {
                  continue;
               }

               var27 = objectArray8[var22];
               break;
            }

            var27 = strBuilder.toString();
            if (var11 >= 0L) {
               return (String)var27;
            }
            break;
         }

         if (var27 != null) {
            strBuilder.method_0403f648e3c4(objectArray8[var22], xorValue67);
         }

         var22++;
      }
   }

   public static String join(Object[] objectArray9, String var1, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue68 = var7 ^ 38215077853824L;
      if (objectArray9 == null) {
         return null;
      }

      final int length10 = objectArray9.length;
      java.lang.Integer var10006Arg3_____________ = new Integer(0);
      java.lang.Long var10006Arg2_____________ = new Long(xorValue68);

      return join((java.lang.Object[])(objectArray9), (java.lang.String)(var1), (long)(var10006Arg2_____________), (int)(var10006Arg3_____________), (int)(length10));
   }

   // Legacy entry retained for reflective and external callers.
   public static String method_92fb15554433(Object[] objectArray9, String var1, long var2) {
      return join(objectArray9, var1, var2);
   }

   public static String join(Object[] objectArray10, String var1, long var2, int var4, int var5) {
      java.lang.Object var27;

      String var13 = var1;
      long var10 = var2;

      var10 = a ^ var10;
      long xorValue69 = var10 ^ 35068562014954L;
      long xorValue70 = var10 ^ 120101911097469L;
      if (objectArray10 == null) {
         return null;
      }

      if (var13 == null) {
         var13 = "";
      }

      int var20 = var5 - var4;
      int var10000 = var20;
      if (var10 >= 0L) {
         if (var20 <= 0) {
            return "";
         }

         var10000 = var20;
      }

      var20 = var10000 * ((objectArray10[var4] == null ? 16 : objectArray10[var4].toString().length()) + var13.length());
      StrBuilder strBuilder = new StrBuilder(var20);
      int var22 = var4;

      while (true) {
         while (true) {
            if (var22 < var5) {
               if (var10 > 0L && var22 > var4) {
                  strBuilder.method_3b70779378b4(xorValue69, var13);
               }

               if (var10 < 0L) {
                  continue;
               }

               var27 = objectArray10[var22];
               break;
            }

            var27 = strBuilder.toString();
            if (var10 > 0L) {
               return (String)var27;
            }
            break;
         }

         if (var27 != null) {
            strBuilder.method_0403f648e3c4(objectArray10[var22], xorValue70);
         }

         var22++;
      }
   }

   // Legacy entry retained for reflective and external callers.
   public static String method_e13862bed50d(Object[] objectArray10, String var1, long var2, int var4, int var5) {
      return join(objectArray10, var1, var2, var4, var5);
   }

   public static String method_e72095e805a5(long var0, Iterator iterator2, int var3) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue71 = var7 ^ 74242588742414L;
      long xorValue72 = var7 ^ 62749151800465L;
      long xorValue73 = var7 ^ 128161212326359L;
      if (iterator2 == null) {
         return null;
      }

      if (!iterator2.hasNext()) {
         return "";
      }

      Object var18 = iterator2.next();
      if (!iterator2.hasNext()) {
         return ObjectUtils.toString(xorValue72, var18);
      }

      StrBuilder strBuilder = new StrBuilder(256);
      if (var7 >= 0L && var18 != null) {
         strBuilder.method_0403f648e3c4(var18, xorValue73);
      }

      while (true) {
         Object var10000;

         if (iterator2.hasNext()) {
            java.lang.Integer var10004Arg0___ = null;
            var10004Arg0___ = new Integer(var3);
            var10000 = strBuilder.method_c030eca8aad1(var10004Arg0___, xorValue71);
            if (!(var7 <= 0L)) {
               var10000 = iterator2.next();
            }
         } else {
            if (var7 >= 0L) {
               return strBuilder.toString();
            }
            var10000 = iterator2.next();
         }

         Object var20 = var10000;
         if (var7 >= 0L && var20 != null) {
            strBuilder.method_0403f648e3c4(var20, xorValue73);
         }
      }
   }

   public static String join(Iterator iterator3, String var1, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue74 = var7 ^ 120792867322827L;
      long xorValue75 = var7 ^ 90830472512538L;
      long xorValue76 = var7 ^ 34094144768348L;
      if (iterator3 == null) {
         return null;
      }

      if (!iterator3.hasNext()) {
         return "";
      }

      Object var18 = iterator3.next();
      if (!iterator3.hasNext()) {
         return ObjectUtils.toString(xorValue75, var18);
      }

      StrBuilder strBuilder = new StrBuilder(256);
      if (var18 != null) {
         strBuilder.method_0403f648e3c4(var18, xorValue76);
      }

      while (iterator3.hasNext()) {
         if (var1 != null) {
            strBuilder.method_3b70779378b4(xorValue74, var1);
         }

         Object var20 = iterator3.next();
         if (var20 != null) {
            strBuilder.method_0403f648e3c4(var20, xorValue76);
         }
      }

      return strBuilder.toString();
   }

   // Legacy entry retained for reflective and external callers.
   public static String method_4d029669319d(Iterator iterator3, String var1, long var2) {
      return join(iterator3, var1, var2);
   }

   public static String join(Collection collection, int var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue77 = var9 ^ 90553456736415L;
      if (collection == null) {
         return null;
      }

      final java.util.Iterator iterator4 = collection.iterator();

      java.lang.Long var10004Arg0____ = new Long(xorValue77);

      return method_e72095e805a5(var10004Arg0____, iterator4, var1);
   }

   public static String method_ef6a7c1712b0(Collection collection2, String var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue78 = var9 ^ 48562232751911L;
      if (collection2 == null) {
         return null;
      }

      return join((java.util.Iterator)(collection2.iterator()), (java.lang.String)(var1), (long)(xorValue78));
   }

   /** @deprecated */
   public static String deleteSpaces(String var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue79 = var6 ^ 23648869036865L;
      if (var0 == null) {
         return null;
      }

      return CharSetUtils.delete(var0, " \t\r\n\b", xorValue79);
   }

   public static String deleteWhitespace(long var0, String var2) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue80 = var6 ^ 68071720055084L;
      byte var11 = 102;

      if (isEmpty(xorValue80, var2)) {
         return var2;
      }

      int var12 = var2.length();
      char[] charArray7 = new char[var12];
      int var14 = 0;
      int var15 = 0;

      int var10000;
      int var10001;
      while (true) {
         if (var15 >= var12 && var6 >= 0L) {
            var10000 = var14;
            var10001 = var12;
            break;
         }

         var10000 = (Character.isWhitespace(var2.charAt(var15)) ? 1 : 0);
         var10001 = var11;
         if (var6 < 0L) {
            break;
         }

         if (var10000 == 0) {
            charArray7[var14++] = var2.charAt(var15);
         }

         var15++;
      }

      return var10000 == var10001 ? var2 : new String(charArray7, 0, var14);
   }

   public static String removeStart(long var0, String var2, String var3) {
      long var9 = var0;

      var9 = a ^ var9;
      long xorValue81 = var9 ^ 74166961288149L;

      if (!isEmpty(xorValue81, var2)) {
         boolean var10000 = isEmpty(xorValue81, var3);
         if (var9 > 0L) {
            if (var10000) {
               return var2;
            }

            var10000 = var2.startsWith(var3);
         }

         return var10000 ? var2.substring(var3.length()) : var2;
      }

      return var2;
   }

   public static String removeStartIgnoreCase(long var0, String var2, String var3) {
      long var8 = var0;

      var8 = a ^ var8;
      long xorValue82 = var8 ^ 79065355641975L;
      long xorValue83 = var8 ^ 83721468741798L;

      if (!isEmpty(xorValue83, var2)) {
         boolean var10000 = isEmpty(xorValue83, var3);
         if (var8 >= 0L) {
            if (var10000) {
               return var2;
            }

            var10000 = startsWithIgnoreCase(var2, var3, xorValue82);
         }

         return var10000 ? var2.substring(var3.length()) : var2;
      }

      return var2;
   }

   public static String removeEnd(long var0, String var2, String var3) {
      long var9 = var0;

      var9 = a ^ var9;
      long xorValue84 = var9 ^ 80034249852350L;

      if (!isEmpty(xorValue84, var2)) {
         boolean var10000 = isEmpty(xorValue84, var3);
         if (var9 >= 0L) {
            if (var10000) {
               return var2;
            }

            var10000 = var2.endsWith(var3);
         }

         return var10000 ? var2.substring(0, var2.length() - var3.length()) : var2;
      }

      return var2;
   }

   public static String removeEndIgnoreCase(String var0, long var1, String var3) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue85 = var9 ^ 105656151250936L;
      long xorValue86 = var9 ^ 38064665046536L;

      if (!isEmpty(xorValue86, var0)) {
         boolean var10000 = isEmpty(xorValue86, var3);
         if (var9 > 0L) {
            if (var10000) {
               return var0;
            }

            var10000 = endsWithIgnoreCase(xorValue85, var0, var3);
         }

         return var10000 ? var0.substring(0, var0.length() - var3.length()) : var0;
      }

      return var0;
   }

   public static String remove(long var0, String var2, String var3) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue87 = var7 ^ 91023055975504L;
      long xorValue88 = var7 ^ 104491412627624L;

      if (!isEmpty(xorValue88, var2)) {
         Object[] objectArray11 = new Object[]{null, var3};
         Object[] objectArray12 = objectArray11;
         objectArray11[0] = new Long(xorValue88);
         if (var7 > 0L) {
            if (isEmpty((Long)objectArray11[0], (String)objectArray11[1])) {
               return var2;
            }

            Object[] objectArray13 = new Object[]{null, var2, var3, "", new Integer(-1)};
            objectArray12 = objectArray13;
            objectArray13[0] = new Long(xorValue87);
         }

         Object[] objectArray14 = objectArray12;
         return method_72fb193efac7((Long)objectArray14[0], (String)objectArray14[1], (String)objectArray14[2], (String)objectArray14[3], (Integer)objectArray14[4]);
      }

      return var2;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static String method_b51aa4cafeb7(String var0, long var1, int var3) {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue89 = var7 ^ 61810326016129L;
      byte var13 = 102;

      if (!isEmpty(xorValue89, var0) && var0.indexOf(var3) != -1) {
         char[] charArray8 = var0.toCharArray();
         int var15 = 0;
         int var16 = 0;

         while (var16 < charArray8.length || var7 < 0L) {
            boolean advanceSearchIteration = false;

            do {
               if (var7 > 0L) {
                  char var10000 = charArray8[var16];
                  if (var10000 != var3) {
                     charArray8[var15++] = charArray8[var16];
                  }
               } else {
                  charArray8[var16] = (char)var13;
               }
               var16++;
               advanceSearchIteration = true;
               break;
            } while (var7 < 0L);
            if (advanceSearchIteration) { continue; }
         }

         return new String(charArray8, 0, var15);
      }

      return var0;
   }

   public static String replaceOnce(String var0, String var1, String var2, long var3) {
      long var9 = var3;
      var9 = a ^ var9;
      long xorValue90 = var9 ^ 69226992002086L;

      final int var10006Arg4______________ = 1;
      java.lang.Long var10006Arg0______________ = new Long(xorValue90);

      return method_72fb193efac7(var10006Arg0______________, var0, var1, var2, var10006Arg4______________);
   }

   public static String replace(String var0, long var1, String var3, String var4) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue91 = var8 ^ 132350303396231L;

      final int var10006Arg4_______________ = -1;
      java.lang.Long var10006Arg0_______________ = new Long(xorValue91);

      return method_72fb193efac7(var10006Arg0_______________, var0, var3, var4, var10006Arg4_______________);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static String method_72fb193efac7(long var0, String var2, String var3, String var4, int var5) {
      long var13 = var0;

      int var10 = var5;
      var13 = a ^ var13;
      long xorValue92 = var13 ^ 135992562163332L;
      long xorValue93 = var13 ^ 101591117773719L;
      byte var19 = 0;

      if (!isEmpty(xorValue93, var2) && !isEmpty(xorValue93, var3) && var4 != null && var10 != 0) {
         int var20 = 0;
         int var21 = var2.indexOf(var3, var20);
         byte var10001 = var19;
         if (var13 > 0L) {
            var10001 = -1;
         }

         if (var21 == var10001) {
            return var2;
         }

         int var22 = var3.length();
         int var31 = var4.length() - var22;
         var31 = var31 < 0 ? 0 : var31;
         int var34 = var10;
         byte var10002 = var19;
         if (var13 > 0L) {
            if (var10 < 0) {
               var10001 = 16;
            } else {
               var34 = var10;
               var10002 = var19;

               var10002 = 64;

               var10001 = (byte)(var34 > var10002 ? 64 : var10);
            }
         } else {
            if (var13 >= 0L) {
               var10002 = 64;
            }
            var10001 = (byte)(var34 > var10002 ? 64 : var10);
         }

         var31 *= var10001;
         StrBuilder strBuilder = new StrBuilder(var2.length() + var31);

         while (true) {
            if (var21 != -1) {
               StrBuilder strBuilder3 = strBuilder.method_3b70779378b4(xorValue92, var2.substring(var20, var21)).method_3b70779378b4(xorValue92, var4);
               if (var13 <= 0L) {
                  return strBuilder3.toString();
               }

               var20 = var21 + var22;
               var10--;

               if (var10 != 0) {
                  var21 = var2.indexOf(var3, var20);

                  continue;
               }
            }

            while (true) {
               strBuilder.method_3b70779378b4(xorValue92, var2.substring(var20));
               if (var13 > 0L) {
                  return strBuilder.toString();
               }

               if (var13 >= 0L) {
                  if (var10 != 0) {
                     var21 = var2.indexOf(var3, var20);

                     break;
                  }
               } else if (var10 == 0) {
                  break;
               }
            }
         }
      }

      return var2;
   }

   public static String replaceEach(String var0, String[] stringArray6, long var2, String[] stringArray7) {
      long var10 = var2;

      var10 = a ^ var10;
      long xorValue94 = var10 ^ 55334821407095L;

      java.lang.Integer var10007Arg4 = new Integer(0);
      java.lang.Boolean var10007Arg3 = new Boolean(false);

      return replaceEach((java.lang.String)(var0), (java.lang.String[])(stringArray6), (java.lang.String[])(stringArray7), (boolean)(var10007Arg3), (int)(var10007Arg4), (long)(xorValue94));
   }

   public static String replaceEachRepeatedly(String var0, String[] stringArray8, String[] stringArray9, long var3) {
      long var10 = var3;
      var10 = a ^ var10;
      long xorValue95 = var10 ^ 139114911623845L;
      int var16 = stringArray8 == null ? 0 : stringArray8.length;

      java.lang.Integer var10007Arg4_ = new Integer(var16);
      java.lang.Boolean var10007Arg3_ = new Boolean(true);

      return replaceEach((java.lang.String)(var0), (java.lang.String[])(stringArray8), (java.lang.String[])(stringArray9), (boolean)(var10007Arg3_), (int)(var10007Arg4_), (long)(xorValue95));
   }

   private static String replaceEach(String var0, String[] stringArray10, String[] stringArray11, boolean var3, int var4, long var5) {
      long var12 = var5;
      var12 = a ^ var12;
      long xorValue96 = var12 ^ 89772317896559L;
      long xorValue97 = var12 ^ 92168311405932L;
      long xorValue98 = var12 ^ 24223033457954L;
      if (var0 != null && var0.length() != 0 && stringArray10 != null && stringArray10.length != 0 && stringArray11 != null && stringArray11.length != 0) {
         if (var4 < 0) {
            throw new IllegalStateException("TimeToLive of " + var4 + " is less than 0: " + var0);
         }

         int length11 = stringArray10.length;
         int length12 = stringArray11.length;
         if (length11 != length12) {
            throw new IllegalArgumentException("Search and Replace array lengths don't match: " + length11 + " vs " + length12);
         }

         boolean[] booleanArray = new boolean[length11];
         int var27 = -1;
         int var28 = -1;
         int var29 = -1;

         for (int var30 = 0; var30 < length11; var30++) {
            if (!booleanArray[var30] && stringArray10[var30] != null && stringArray10[var30].length() != 0 && stringArray11[var30] != null) {
               var29 = var0.indexOf(stringArray10[var30]);
               if (var29 == -1) {
                  booleanArray[var30] = true;
               } else if (var27 == -1 || var29 < var27) {
                  var27 = var29;
                  var28 = var30;
               }
            }
         }

         if (var27 == -1) {
            return var0;
         }

         int var43 = 0;
         int var31 = 0;

         for (int var32 = 0; var32 < stringArray10.length; var32++) {
            if (stringArray10[var32] != null && stringArray11[var32] != null) {
               int var33 = stringArray11[var32].length() - stringArray10[var32].length();
               if (var33 > 0) {
                  var31 += 3 * var33;
               }
            }
         }

         var31 = Math.min(var31, var0.length() / 5);
         StrBuilder strBuilder = new StrBuilder(var0.length() + var31);

         while (var27 != -1) {
            for (int var46 = var43; var46 < var27; var46++) {
               char var10001 = var0.charAt(var46);
               java.lang.Integer var10004Arg0_____ = null;

               var10004Arg0_____ = new Integer(var10001);

               strBuilder.method_c030eca8aad1(var10004Arg0_____, xorValue97);
            }

            strBuilder.method_3b70779378b4(xorValue98, stringArray11[var28]);
            var43 = var27 + stringArray10[var28].length();
            var27 = -1;
            var28 = -1;
            int var41 = -1;

            for (int var47 = 0; var47 < length11; var47++) {
               if (!booleanArray[var47] && stringArray10[var47] != null && stringArray10[var47].length() != 0 && stringArray11[var47] != null) {
                  var41 = var0.indexOf(stringArray10[var47], var43);
                  if (var41 == -1) {
                     booleanArray[var47] = true;
                  } else if (var27 == -1 || var41 < var27) {
                     var27 = var41;
                     var28 = var47;
                  }
               }
            }
         }

         int var48 = var0.length();

         for (int var34 = var43; var34 < var48; var34++) {
            char var50 = var0.charAt(var34);
            java.lang.Integer var51Arg0 = null;

            var51Arg0 = new Integer(var50);

            strBuilder.method_c030eca8aad1(var51Arg0, xorValue97);
         }

         String var49 = strBuilder.toString();
         if (!var3) {
            return var49;
         }

         int var52 = var4 - 1;

         java.lang.Boolean var10007Arg3__ = null;
         java.lang.Integer var10007Arg4__ = null;

         var10007Arg4__ = new Integer(var52);
         var10007Arg3__ = new Boolean(var3);

         return replaceEach((java.lang.String)(var49), (java.lang.String[])(stringArray10), (java.lang.String[])(stringArray11), (boolean)(var10007Arg3__), (int)(var10007Arg4__), (long)(xorValue96));
      }

      return var0;
   }

   // Legacy entry retained for reflective and external callers.
   private static String method_a3944d3e5cb5(String var0, String[] stringArray10, String[] stringArray11, boolean var3, int var4, long var5) {
      return replaceEach(var0, stringArray10, stringArray11, var3, var4, var5);
   }

   public static String replaceChars(String var0, int var1, int var2, long var3) {
      return var0 == null ? null : var0.replace((char)var1, (char)var2);
   }

   public static String method_4de9a603ba81(String var0, String var1, String var2, long var3) {
      String var12 = var2;
      long var8 = var3;
      var8 = a ^ var8;
      long xorValue99 = var8 ^ 78793014698564L;
      long xorValue100 = var8 ^ 41470354409241L;

      if ((!isEmpty(xorValue100, var0))
         && (!isEmpty(xorValue100, var1))) {
         if (var12 == null) {
            var12 = "";
         }

         boolean var18 = false;
         int var19 = var12.length();
         int var20 = var0.length();
         StrBuilder strBuilder = new StrBuilder(var20);

         for (int var22 = 0; var22 < var20; var22++) {
            char var23 = var0.charAt(var22);
            int var24 = var1.indexOf(var23);
            if (var24 >= 0) {
               var18 = true;
               if (var24 < var19) {
                  char var10001 = var12.charAt(var24);
                  java.lang.Integer var10004Arg0______ = null;

                  var10004Arg0______ = new Integer(var10001);

                  strBuilder.method_c030eca8aad1(var10004Arg0______, xorValue99);
               }
            } else {
               java.lang.Integer var30Arg0 = null;

               var30Arg0 = new Integer(var23);

               strBuilder.method_c030eca8aad1(var30Arg0, xorValue99);
            }
         }

         if (var18) {
            return strBuilder.toString();
         }

         return var0;
      }

      return var0;
   }

   /** @deprecated */
   public static String overlayString(String var0, long var1, String var3, int var4, int var5) {
      long var11 = var1;

      var11 = a ^ var11;
      long xorValue101 = var11 ^ 34662530680026L;
      StrBuilder strBuilder = new StrBuilder(var4 + var3.length() + var0.length() - var5 + 1);

      strBuilder = strBuilder.method_3b70779378b4(xorValue101, var0.substring(0, var4));

      strBuilder = strBuilder.method_3b70779378b4(xorValue101, var3);

      final java.lang.String var19Arg1 = var0.substring(var5);
      return strBuilder.method_3b70779378b4(xorValue101, var19Arg1).toString();
   }

   public static String overlay(String var0, String var1, long var2, int var4, int var5) {
      String var9 = var1;
      long var12 = var2;
      int var14 = var4;
      int var10 = var5;
      var12 = a ^ var12;
      long xorValue102 = var12 ^ 102050264384423L;
      byte var17 = 0;
      if (var0 == null) {
         return null;
      }

      if (var9 == null) {
         var9 = "";
      }

      int var18 = var0.length();
      int var10000 = var14;
      int var10001 = var17;
      if (var12 > 0L) {
         if (var14 < 0) {
            var14 = 0;
         }

         var10000 = var14;
         var10001 = var17;
      }

      if (var12 > 0L) {
         if (var10000 > var18) {
            var14 = var18;
         }

         var10000 = var10;
         var10001 = var17;
      }

      if (var12 >= 0L) {
         if (var10000 < 0) {
            var10 = 0;
         }

         var10000 = var10;
         var10001 = var18;
      }

      if (var10000 > var10001) {
         var10 = var18;
      }

      int var27 = var17;
      if (var12 > 0L) {
         var27 = var10;
      }

      if (var14 > var27) {
         int var19 = var14;
         var14 = var10;
         var10 = var19;
      }

      StrBuilder strBuilder3 = new StrBuilder(var18 + var14 - var10 + var9.length() + 1).method_3b70779378b4(xorValue102, var0.substring(0, var14)).method_3b70779378b4(xorValue102, var9);

      final java.lang.String var22Arg1 = var0.substring(var10);
      return strBuilder3.method_3b70779378b4(xorValue102, var22Arg1).toString();
   }

   public static String chomp(String var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue103 = var7 ^ 60364612516465L;

      if (isEmpty(xorValue103, var0)) {
         return var0;
      }

      if (var0.length() == 1) {
         char var16 = var0.charAt(0);
         return var16 != '\r' && var16 != '\n' ? var0 : "";
      }

      int var12 = var0.length() - 1;
      char var13 = var0.charAt(var12);
      if (var13 == '\n') {
         if (var0.charAt(var12 - 1) == '\r') {
            var12--;
         }
      } else if (var13 != '\r') {
         var12++;
      }

      return var0.substring(0, var12);
   }

   public static String method_7cbabe7022e4(String var0, String var1, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue104 = var7 ^ 43150101818134L;

      if (isEmpty(xorValue104, var0) || var1 == null) {
         return var0;
      }

      return var0.endsWith(var1) ? var0.substring(0, var0.length() - var1.length()) : var0;
   }

   /** @deprecated */
   public static String chompLast(long var0, String var2) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue105 = var6 ^ 121124216126921L;

      return method_2c90a9705c7a(var2, xorValue105, "\n");
   }

   /** @deprecated */
   public static String method_2c90a9705c7a(String var0, long var1, String var3) {
      if (var0.length() == 0) {
         return var0;
      }

      String var12 = var0.substring(var0.length() - var3.length());
      return var3.equals(var12) ? var0.substring(0, var0.length() - var3.length()) : var0;
   }

   /** @deprecated */
   public static String getChomp(String var0, long var1, String chomp2) {
      int var12 = var0.lastIndexOf(chomp2);
      if (var12 == var0.length() - chomp2.length()) {
         return chomp2;
      }

      return var12 != -1 ? var0.substring(var12) : "";
   }

   /** @deprecated */
   public static String prechomp(long var0, String var2, String var3) {
      int var11 = var2.indexOf(var3);
      return var11 == -1 ? var2 : var2.substring(var11 + var3.length());
   }

   /** @deprecated */
   public static String getPrechomp(String var0, long var1, String var3) {
      int var11 = var0.indexOf(var3);
      return var11 == -1 ? "" : var0.substring(0, var11 + var3.length());
   }

   public static String chop(String var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      if (var0 == null) {
         return null;
      }

      int var10 = var0.length();
      int var10000 = var10;
      if (var7 >= 0L) {
         if (var10 < 2) {
            return "";
         }

         var10000 = var10 - 1;
      }

      int var11 = var10000;
      String var12 = var0.substring(0, var11);
      char var13 = var0.charAt(var11);
      char var15 = var13;
      byte var10001 = 10;
      if (var7 >= 0L) {
         if (var13 != '\n') {
            return var12;
         }

         var15 = var12.charAt(var11 - 1);
         var10001 = 13;
      }

      return var15 == var10001 ? var12.substring(0, var11 - 1) : var12;
   }

   /** @deprecated */
   public static String chopNewline(String var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      int var10 = var0.length() - 1;

      if (var10 <= 0) {
         return "";
      }

      char var11 = var0.charAt(var10);
      char var10000 = var11;
      int var10001 = 10;
      if (var6 > 0L) {
         if (var11 != '\n') {
            var10++;
            return var0.substring(0, var10);
         }

         var10001 = var10 - 1;

         var10000 = var0.charAt(var10001);
         var10001 = 13;
      }

      if (var10000 == var10001) {
         var10--;
      }

      return var0.substring(0, var10);
   }

   /** @deprecated */
   public static String escape(String var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue106 = var7 ^ 82504839506750L;

      return StringEscapeUtils.method_168e1092040d(var0, xorValue106);
   }

   public static String repeat(long var0, String var2, int var3) {
      long var9 = var0;

      var9 = a ^ var9;
      long xorValue107 = var9 ^ 56097592729301L;
      long xorValue108 = var9 ^ 131199783483329L;
      byte var15 = 0;
      if (var2 == null) {
         return null;
      }

      if (var3 <= 0) {
         return "";
      }

      int var16 = var2.length();
      int var10000 = var3;
      byte var10001 = var15;
      if (var9 >= 0L) {
         if (var3 == 1) {
            return var2;
         }

         var10000 = var16;
         var10001 = var15;
      }

      if (var9 >= 0L) {
         if (var10000 == 0) {
            return var2;
         }

         var10000 = var16;
         var10001 = 1;
      }

      if (var10000 == var10001) {
         var10000 = var3;
         if (!(var9 <= 0L)) {
            if (var3 <= 8192) {
               char var32 = var2.charAt(0);
               java.lang.Integer var10004Arg0_______ = null;
               java.lang.Integer var10004Arg1_______ = null;

               var10004Arg1_______ = new Integer(var32);
               var10004Arg0_______ = new Integer(var3);

               return padding(var10004Arg0_______, var10004Arg1_______, xorValue107);
            }
            var10000 = var16 * var3;
         }
      } else {
         var10000 = var16 * var3;
      }

      int var17 = var10000;
      switch (var16) {
         case 1:
         char var18 = var2.charAt(0);
         char[] charArray9 = new char[var17];
         int var28 = var3 - 1;

         while (true) {
            while (var28 < 0) {
               if (var9 > 0L) {
                  return new String(charArray9);
               }
            }

            charArray9[var28] = var18;
            var28--;
         }
         case 2:
         char var20 = var2.charAt(0);
         char var21 = var2.charAt(1);
         char[] charArray10 = new char[var17];
         int var29 = var3 * 2 - 2;

         while (true) {
            while (var29 < 0) {
               if (var9 > 0L) {
                  return new String(charArray10);
               }
            }

            charArray10[var29] = var20;
            charArray10[var29 + 1] = var21;
            var29--;
            var29--;
         }
         default:
         StrBuilder strBuilder = new StrBuilder(var17);
         int var24 = 0;

         while (var24 < var3) {
            if (var9 > 0L) {
               strBuilder.method_3b70779378b4(xorValue108, var2);
               var24++;
            }
         }

         return strBuilder.toString();
      }
   }

   public static String method_8e374224d7fb(String var0, String var1, long var2, int var4) {
      long var11 = var2;

      var11 = a ^ var11;
      long xorValue109 = var11 ^ 104188102517917L;
      long xorValue110 = var11 ^ 77591495242737L;
      if (var0 != null) {
         String var10000 = var1;
         { if (var11 < 0L) {
               final java.lang.String var10004Arg1________ = var10000;
               java.lang.Long var10004Arg0________ = new Long(xorValue109);
               String var18 = repeat(var10004Arg0________, var10004Arg1________, var4);
               return removeEnd(xorValue110, var18, var1);
            }
            { if (var1 != null) {
                  var10000 = var0 + var1;

                  final java.lang.String var10004Arg1________ = var10000;
                  java.lang.Long var10004Arg0________ = new Long(xorValue109);
                  String var18 = repeat(var10004Arg0________, var10004Arg1________, var4);
                  return removeEnd(xorValue110, var18, var1);
               } } }
      }

      java.lang.Long var23Arg0_ = new Long(xorValue109);

      return repeat(var23Arg0_, var0, var4);
   }

   private static String padding(int var0, int var1, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      if (var0 < 0) {
         throw new IndexOutOfBoundsException("Cannot pad a negative amount: " + var0);
      }

      char[] charArray11 = new char[var0];
      int var13 = 0;

      while (true) {
         while (var13 >= charArray11.length) {
            if (var8 >= 0L) {
               return new String(charArray11);
            }
         }

         charArray11[var13] = (char)var1;
         var13++;
      }
   }

   public static String method_4e7a11f25e1a(String var0, long var1, int var3) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue111 = var9 ^ 8001000215172L;

      final int var10005Arg3__________ = 32;
      java.lang.Long var10005Arg2__________ = new Long(xorValue111);
      java.lang.Integer var10005Arg1__________ = new Integer(var3);

      return rightPad(var0, var10005Arg1__________, var10005Arg2__________, var10005Arg3__________);
   }

   public static String rightPad(String var0, int var1, long var2, int var4) {
      long var11 = var2;

      var11 = a ^ var11;
      long xorValue112 = var11 ^ 17136520340883L;
      long xorValue113 = var11 ^ 33217654375612L;
      byte var17 = 0;
      if (var0 == null) {
         return null;
      }

      int var18 = var1 - var0.length();

      short var10001 = var17;
      if (var11 >= 0L) {
         if (var18 <= 0) {
            return var0;
         }

         var10001 = 8192;
      }

      if (var18 > var10001) {
         final java.lang.String var22Arg3 = String.valueOf((char)var4);
         java.lang.Integer var22Arg1_ = new Integer(var1);

         return method_e941610a0dfc(var0, var22Arg1_, xorValue113, var22Arg3);
      }

      java.lang.Integer var10005Arg1___________ = new Integer(var4);
      java.lang.Integer var10005Arg0___________ = new Integer(var18);

      return var0.concat(padding(var10005Arg0___________, var10005Arg1___________, xorValue112));
   }

   public static String method_e941610a0dfc(String var0, int var1, long var2, String var4) {
      long var8 = var2;
      String var10 = var4;
      var8 = a ^ var8;
      long xorValue114 = var8 ^ 33217654375612L;
      long xorValue115 = var8 ^ 39146783359559L;
      byte var17 = 0;
      if (var0 == null) {
         return null;
      }

      if (isEmpty(xorValue115, var10)) {
         var10 = " ";
      }

      int var18 = var10.length();
      int var19 = var0.length();
      int var20 = var1 - var19;
      int var10000 = var20;
      int var10001 = var17;
      if (var8 >= 0L) {
         if (var20 <= 0) {
            return var0;
         }

         var10000 = var18;
         var10001 = 1;
      }

      if (var10000 == var10001) {
         var10000 = var20;
         var10001 = 8192;
         if (!(var8 <= 0L)) {
            if (var20 <= 8192) {
               java.lang.Integer var10005Arg1____________ = null;
               java.lang.Long var10005Arg2____________ = null;
               final int var10005Arg3___________ = (int)var10.charAt(0);
               var10005Arg2____________ = new Long(xorValue114);
               var10005Arg1____________ = new Integer(var1);

               return rightPad(var0, var10005Arg1____________, var10005Arg2____________, var10005Arg3___________);
            }
            var10000 = var20;
            var10001 = var18;

            if (var10000 == var10001) {
               return var0.concat(var10);
            }
            var10000 = var20;
            var10001 = var17;

            var10001 = var18;
         } else {
            if (var10000 == var10001) {
               return var0.concat(var10);
            }
            var10000 = var20;
            var10001 = var17;
            if (var8 >= 0L) {
               var10001 = var18;
            }
         }
      } else {
         var10000 = var20;
         var10001 = var18;
         if (!(var8 < 0L)) {
            if (var10000 == var10001) {
               return var0.concat(var10);
            }
            var10000 = var20;
            var10001 = var17;

            var10001 = var18;
         }
      }

      if (var10000 < var10001) {
         return var0.concat(var10.substring(0, var20));
      }

      char[] charArray12 = new char[var20];
      char[] charArray13 = var10.toCharArray();
      int var23 = 0;

      while (true) {
         while (var23 >= var20) {
            if (var8 > 0L) {
               return var0.concat(new String(charArray12));
            }
         }

         charArray12[var23] = charArray13[var23 % var18];
         var23++;
      }
   }

   public static String method_6c6257d16ab3(String var0, int var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue116 = var9 ^ 32882422343685L;

      java.lang.Integer var10005Arg2_____________ = new Integer(32);
      java.lang.Integer var10005Arg1_____________ = new Integer(var1);

      return method_32010152613b(var0, var10005Arg1_____________, var10005Arg2_____________, xorValue116);
   }

   public static String method_32010152613b(String var0, int var1, int var2, long var3) {
      long var8 = var3;
      var8 = a ^ var8;
      long xorValue117 = var8 ^ 105581973391953L;
      long xorValue118 = var8 ^ 92845604014194L;
      if (var0 == null) {
         return null;
      }

      int var18 = var1 - var0.length();
      if (var18 <= 0) {
         return var0;
      }
      if (var18 > 8192) {
         final java.lang.String var10005Arg3_____________ = String.valueOf((char)var2);
         java.lang.Integer var10005Arg1______________ = new Integer(var1);

         return leftPad(var0, var10005Arg1______________, xorValue118, var10005Arg3_____________);
      }

      java.lang.Integer var10004Arg1_________ = new Integer(var2);
      java.lang.Integer var10004Arg0_________ = new Integer(var18);

      return padding(var10004Arg0_________, var10004Arg1_________, xorValue117).concat(var0);
   }

   public static String leftPad(String var0, int var1, long var2, String var4) {
      long var8 = var2;
      String var11 = var4;
      var8 = a ^ var8;
      long xorValue119 = var8 ^ 92845604014194L;
      long xorValue120 = var8 ^ 6934651363659L;
      byte var17 = 102;
      if (var0 == null) {
         return null;
      }

      if (isEmpty(xorValue120, var11)) {
         var11 = " ";
      }

      int var18 = var11.length();
      int var19 = var0.length();
      int var20 = var1 - var19;
      int var10000 = var20;
      int var10001 = var17;
      if (var8 >= 0L) {
         if (var20 <= 0) {
            return var0;
         }

         var10000 = var18;
         var10001 = 1;
      }

      if (var10000 == var10001) {
         var10000 = var20;
         var10001 = 8192;
         if (!(var8 < 0L)) {
            if (var20 <= 8192) {
               char var10002 = var11.charAt(0);

               java.lang.Integer var10005Arg1_______________ = null;
               java.lang.Integer var10005Arg2_______________ = null;

               var10005Arg2_______________ = new Integer(var10002);
               var10005Arg1_______________ = new Integer(var1);

               return method_32010152613b(var0, var10005Arg1_______________, var10005Arg2_______________, xorValue119);
            }
            var10000 = var20;
            var10001 = var18;
            if (!(var8 <= 0L)) {
               if (var10000 == var10001) {
                  return var11.concat(var0);
               }
               var10000 = var20;
               var10001 = var17;

               var10001 = var18;
            }
         } else {
            if (var10000 == var10001) {
               return var11.concat(var0);
            }
            var10000 = var20;
            var10001 = var17;
         }
      } else {
         var10000 = var20;
         var10001 = var18;
         if (!(var8 <= 0L)) {
            if (var10000 == var10001) {
               return var11.concat(var0);
            }
            var10000 = var20;
            var10001 = var17;

            var10001 = var18;
         }
      }

      if (var10000 < var10001) {
         return var11.substring(0, var20).concat(var0);
      }

      char[] charArray14 = new char[var20];
      char[] charArray15 = var11.toCharArray();
      int var23 = 0;

      while (true) {
         while (var23 >= var20) {
            if (var8 > 0L) {
               return new String(charArray14).concat(var0);
            }
         }

         charArray14[var23] = charArray15[var23 % var18];
         var23++;
      }
   }

   public static int length(long var0, String var2) {
      return var2 == null ? 0 : var2.length();
   }

   public static String center(long var0, String var2, int var3) {
      long var8 = var0;

      var8 = a ^ var8;
      long xorValue121 = var8 ^ 121680369685994L;

      final int var10005Arg3_______________ = 32;
      java.lang.Integer var10005Arg2________________ = new Integer(var3);
      java.lang.Long var10005Arg1________________ = new Long(xorValue121);

      return method_6cd82f047945(var2, var10005Arg1________________, var10005Arg2________________, var10005Arg3_______________);
   }

   public static String method_6cd82f047945(String var0, long var1, int var3, int var4) {
      String var12 = var0;
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue122 = var9 ^ 87997013365650L;
      long xorValue123 = var9 ^ 69935867427920L;
      byte var17 = 102;
      if (var12 != null && var3 > 0) {
         int var18 = var12.length();
         int var19 = var3 - var18;
         int var10000 = var17;
         if (var9 > 0L) {
            var10000 = var19;
         }

         if (var10000 <= 0) {
            return var12;
         }

         int var10001 = var18 + var19 / 2;

         java.lang.Long var10005Slot3 = new Long(xorValue122);
         java.lang.Integer var10005Slot2 = new Integer(var4);
         java.lang.Integer var10005Slot1 = new Integer(var10001);
         java.lang.String var10005Slot0 = var12;

         var12 = method_32010152613b(var10005Slot0, var10005Slot1, var10005Slot2, var10005Slot3);

         java.lang.Integer var10005Slot3__ = new Integer(var4);
         java.lang.Long var10005Slot2__ = new Long(xorValue123);
         java.lang.Integer var10005Slot1__ = new Integer(var3);
         java.lang.String var10005Slot0__ = var12;

         return rightPad(var10005Slot0__, var10005Slot1__, var10005Slot2__, var10005Slot3__);
      }

      return var12;
   }

   public static String method_88db89a749d7(String var0, int var1, String var2, long var3) {
      String var9 = var0;

      String var12 = var2;
      long var10 = var3;
      var10 = a ^ var10;
      long xorValue124 = var10 ^ 125928498296959L;
      long xorValue125 = var10 ^ 96052784651123L;
      long xorValue126 = var10 ^ 786757834071L;
      if (var9 != null && var1 > 0) {
         if (isEmpty(xorValue126, var12)) {
            var12 = " ";
         }

         int var20 = var9.length();
         int var21 = var1 - var20;
         if (var21 <= 0) {
            return var9;
         }

         int var10001 = var20 + var21 / 2;

         java.lang.Long var10005Slot2_ = new Long(xorValue125);
         java.lang.String var10005Slot3_ = var12;
         java.lang.Integer var10005Slot1_ = new Integer(var10001);
         java.lang.String var10005Slot0_ = var9;

         var9 = leftPad(var10005Slot0_, var10005Slot1_, var10005Slot2_, var10005Slot3_);

         java.lang.Long var10005Slot2___ = new Long(xorValue124);
         java.lang.String var10005Slot3___ = var12;
         java.lang.Integer var10005Slot1___ = new Integer(var1);
         java.lang.String var10005Slot0___ = var9;

         return method_e941610a0dfc(var10005Slot0___, var10005Slot1___, var10005Slot2___, var10005Slot3___);
      }

      return var9;
   }

   public static String upperCase(long var0, String var2) {
      return var2 == null ? null : var2.toUpperCase();
   }

   public static String method_f08d7499e1b1(long var0, String var2, Locale locale) {
      return var2 == null ? null : var2.toUpperCase(locale);
   }

   public static String method_632ae0bf38ca(long var0, String var2) {
      return var2 == null ? null : var2.toLowerCase();
   }

   public static String lowerCase(long var0, String var2, Locale locale2) {
      return var2 == null ? null : var2.toLowerCase(locale2);
   }

   public static String capitalize(String var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue127 = var7 ^ 11466387528176L;
      long xorValue128 = var7 ^ 87660279142846L;
      int var14;
      if (var0 != null && (var14 = var0.length()) != 0) {
         StrBuilder strBuilder = new StrBuilder(var14);
         char var10001 = Character.toTitleCase(var0.charAt(0));

         java.lang.Integer var10004Arg0__________ = new Integer(var10001);

         strBuilder = strBuilder.method_c030eca8aad1(var10004Arg0__________, xorValue127);

         final java.lang.String var16Arg1 = var0.substring(1);
         return strBuilder.method_3b70779378b4(xorValue128, var16Arg1).toString();
      }

      return var0;
   }

   /** @deprecated */
   public static String capitalise(long var0, String var2) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue129 = var6 ^ 94226860661892L;

      return capitalize(var2, xorValue129);
   }

   public static String uncapitalize(long var0, String var2) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue130 = var6 ^ 22571621067898L;
      long xorValue131 = var6 ^ 89417382145076L;
      int var14;
      if ((var14 = var2.length()) == 0) {
         return var2;
      }

      StrBuilder strBuilder = new StrBuilder(var14);
      char var10001 = Character.toLowerCase(var2.charAt(0));

      java.lang.Integer var10004Arg0___________ = new Integer(var10001);

      strBuilder = strBuilder.method_c030eca8aad1(var10004Arg0___________, xorValue130);

      final java.lang.String var16Arg1_ = var2.substring(1);
      return strBuilder.method_3b70779378b4(xorValue131, var16Arg1_).toString();
   }

   /** @deprecated */
   public static String uncapitalise(String var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue132 = var7 ^ 66816282610969L;

      return uncapitalize(xorValue132, var0);
   }

   public static String swapCase(String var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue133 = var7 ^ 99825542604020L;
      int var12;
      if (var0 != null && (var12 = var0.length()) != 0) {
         StrBuilder strBuilder = new StrBuilder(var12);

         for (int var15 = 0; var15 < var12; var15++) {
            char var18 = var0.charAt(var15);
            if (Character.isUpperCase(var18)) {
               var18 = Character.toLowerCase(var18);
            } else if (Character.isTitleCase(var18)) {
               var18 = Character.toLowerCase(var18);
            } else if (Character.isLowerCase(var18)) {
               var18 = Character.toUpperCase(var18);
            }

            java.lang.Integer var10004Arg0____________ = null;

            var10004Arg0____________ = new Integer(var18);

            strBuilder.method_c030eca8aad1(var10004Arg0____________, xorValue133);
         }

         return strBuilder.toString();
      }

      return var0;
   }

   /** @deprecated */
   public static String capitaliseAllWords(String var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue134 = var6 ^ 55406492424594L;
      int var9 = (int)((var6 ^ 55406492424594L) >>> 48);
      int var10 = (int)(xorValue134 << 16 >>> 32);
      int var11 = (int)(xorValue134 << 48 >>> 48);
      short var10000 = (short)var9;

      final int var10005Arg2_________________ = (int)((short)var11);

      java.lang.Integer var10005Arg1_________________ = new Integer(var10);
      java.lang.Integer var10005Arg0_________________ = new Integer(var10000);

      return WordUtils.capitalize(var10005Arg0_________________, var10005Arg1_________________, var10005Arg2_________________, var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static int countMatches(long var0, String var2, String var3) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue135 = var7 ^ 168128421021L;
      byte var13 = 102;

      if ((!isEmpty(xorValue135, var2))
         && (!isEmpty(xorValue135, var3))) {
         int var14 = 0;
         int var15 = 0;

         while (true) {
            boolean advanceSearchIteration = false;

            if ((var15 = var2.indexOf(var3, var15)) != -1) {
               var14++;
            } else if (var7 >= 0L) {
               return var14;
            }

            do {
               int var10000 = var15 + var3.length();
               if (var7 > 0L) {
                  var15 = var10000;
                  var10000 = var13;
               }

               if (var10000 != 0) { advanceSearchIteration = true; break; }
            } while (var7 < 0L);
            if (advanceSearchIteration) { continue; }

            return var14;
         }
      }

      return 0;
   }

   public static boolean isAlpha(String var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;

      if (var0 == null) {
         return false;
      }

      int var10 = var0.length();

      for (int var11 = 0; var11 < var10 || var7 < 0L; var11++) {
         boolean letter = Character.isLetter(var0.charAt(var11));

         if (!letter) {
            return false;
         }
      }

      return true;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static boolean isAlphaSpace(String var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      byte var9 = 102;
      if (var0 == null) {
         return false;
      }

      int var10 = var0.length();
      int var11 = 0;

      while (true) {
         byte var10000;
         byte var10001;
         if (var11 < var10) {
            var10000 = (byte)(Character.isLetter(var0.charAt(var11)) ? 1 : 0);
            var10001 = var9;
            if (var6 > 0L) {
               var10001 = var9;
            }
         } else {
            if (var6 > 0L) {
               return true;
            }

            var10000 = (byte)(Character.isLetter(var0.charAt(var11)) ? 1 : 0);
            var10001 = var9;
         }

         while (true) {
            if (var6 >= 0L) { if (var6 > 0L) {
                  if (var10000 == 0) {
                     char var13 = var0.charAt(var11);
                     byte var14 = var9;
                     var14 = 32;
                     if (var13 != var14) {
                        return false;
                     }
                  }
                  var11++;
                  break;
               }
               if (var10000 != 0) {
                  break;
               } } else {
               if (var10000 != var10001) {
                  return false;
               }

               var11++;

               break;
            }

            var10000 = (byte)(Character.isLetter(var0.charAt(var11)) ? 1 : 0);
            var10001 = var9;
         }
      }
   }

   public static boolean isAlphanumeric(String var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;

      if (var0 == null) {
         return false;
      }

      int var10 = var0.length();

      for (int var11 = 0; var11 < var10 || var7 < 0L; var11++) {
         boolean letterOrDigit = Character.isLetterOrDigit(var0.charAt(var11));

         if (!letterOrDigit) {
            return false;
         }
      }

      return true;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static boolean isAlphanumericSpace(long var0, String var2) {
      long var7 = var0;

      var7 = a ^ var7;
      byte var9 = 102;
      if (var2 == null) {
         return false;
      }

      int var10 = var2.length();
      int var11 = 0;

      while (true) {
         byte var10000;
         byte var10001;
         if (var11 < var10) {
            var10000 = (byte)(Character.isLetterOrDigit(var2.charAt(var11)) ? 1 : 0);
            var10001 = var9;
            if (var7 >= 0L) {
               var10001 = var9;
            }
         } else {
            if (var7 >= 0L) {
               return true;
            }

            var10000 = (byte)(Character.isLetterOrDigit(var2.charAt(var11)) ? 1 : 0);
            var10001 = var9;
         }

         while (true) { if (var7 > 0L) {
               if (var10000 == 0) {
                  char var13 = var2.charAt(var11);
                  byte var14 = var9;
                  var14 = 32;
                  if (var13 != var14) {
                     return false;
                  }
               }
               var11++;
               break;
            }

            if (var10000 != var10001) {
               return false;
            }

            var11++;

            break;
         }
      }
   }

   public static boolean isAsciiPrintable(String var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue136 = var6 ^ 18991408705054L;
      if (var0 == null) {
         return false;
      }

      int var12 = var0.length();

      for (int var13 = 0; var13 < var12; var13++) {
         java.lang.Long var10003Arg0 = null;
         final int var10003Arg1 = (int)var0.charAt(var13);
         var10003Arg0 = new Long(xorValue136);

         if (!CharUtils.isAsciiPrintable(var10003Arg0, var10003Arg1)) {
            return false;
         }
      }

      return true;
   }

   public static boolean isNumeric(String var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;

      if (var0 == null) {
         return false;
      }

      int var10 = var0.length();

      for (int var11 = 0; var11 < var10 || var6 < 0L; var11++) {
         boolean digit = Character.isDigit(var0.charAt(var11));

         if (!digit) {
            return false;
         }
      }

      return true;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static boolean isNumericSpace(String var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      byte var9 = 102;
      if (var0 == null) {
         return false;
      }

      int var10 = var0.length();
      int var11 = 0;

      while (true) {
         if (var11 >= var10 && var6 > 0L) {
            return true;
         }
         byte var10000 = (byte)(Character.isDigit(var0.charAt(var11)) ? 1 : 0);
         byte var10001 = var9;
         if (var6 >= 0L) {
            var10001 = var9;
         }

         while (true) { if (var6 > 0L) {
               if (var10000 == 0) {
                  char var13 = var0.charAt(var11);
                  byte var14 = var9;
                  var14 = 32;
                  if (var13 != var14) {
                     return false;
                  }
               }
               var11++;
               break;
            }

            if (var6 >= 0L) {
               var10001 = 32;
            }

            if (var10000 != var10001) {
               return false;
            }

            var11++;

            break;
         }
      }
   }

   public static boolean isWhitespace(long var0, String var2) {
      long var7 = var0;

      var7 = a ^ var7;

      if (var2 == null) {
         return false;
      }

      int var10 = var2.length();

      for (int var11 = 0; var11 < var10 || var7 <= 0L; var11++) {
         boolean whitespace2 = Character.isWhitespace(var2.charAt(var11));

         if (!whitespace2) {
            return false;
         }
      }

      return true;
   }

   public static boolean isAllLowerCase(long var0, String var2) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue137 = var6 ^ 68697547469507L;

      if (isEmpty(xorValue137, var2)) {
         return false;
      }

      int var12 = var2.length();

      for (int var13 = 0; var13 < var12 || var6 < 0L; var13++) {
         boolean lowerCase2 = Character.isLowerCase(var2.charAt(var13));

         if (!lowerCase2) {
            return false;
         }
      }

      return true;
   }

   public static boolean isAllUpperCase(String var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue138 = var7 ^ 36600021342502L;
      if ((var0 != null)
         && (!isEmpty(xorValue138, var0))) {
         int var12 = var0.length();

         for (int var13 = 0; var13 < var12; var13++) {
            if (!Character.isUpperCase(var0.charAt(var13))) {
               return false;
            }
         }

         return true;
      }

      return false;
   }

   public static String method_465b563f7f22(String var0, long var1) {
      return var0 == null ? "" : var0;
   }

   public static String defaultString(String var0, long var1, String var3) {
      return var0 == null ? var3 : var0;
   }

   public static String defaultIfBlank(String var0, long var1, String var3) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue139 = var8 ^ 121075247752911L;

      return isBlank(var0, xorValue139) ? var3 : var0;
   }

   public static String defaultIfEmpty(String var0, String var1, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue140 = var7 ^ 32986540126234L;

      return isEmpty(xorValue140, var0) ? var1 : var0;
   }

   public static String reverse(long var0, String var2) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue141 = var7 ^ 53460341920964L;
      StrBuilder strBuilder = new StrBuilder(var2);

      return strBuilder.reverse(xorValue141).toString();
   }

   public static String reverseDelimited(String var0, int var1, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue142 = var7 ^ 47490611482779L;
      long xorValue143 = var7 ^ 116229005710758L;
      long xorValue144 = var7 ^ 69472012700357L;
      if (var0 == null) {
         return null;
      }

      java.lang.Long var10004Slot2 = new Long(xorValue143);
      java.lang.Integer var10004Slot1 = new Integer(var1);

      String[] stringArray12 = method_fea40d207ad3(var0, var10004Slot1, var10004Slot2);

      ArrayUtils.method_ff4c3e1d5f91(xorValue142, (Object[])stringArray12);

      java.lang.Integer var10004Slot2_ = new Integer(var1);
      java.lang.Long var10004Slot1_ = new Long(xorValue144);

      return method_590d7fa3ff5d((Object[])((java.lang.Object) stringArray12), var10004Slot1_, var10004Slot2_);
   }

   /** @deprecated */
   public static String reverseDelimitedString(String var0, String var1, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue145 = var8 ^ 139277282241176L;
      long xorValue146 = var8 ^ 4149003340603L;
      long xorValue147 = var8 ^ 119840766800516L;
      long xorValue148 = var8 ^ 26218367439205L;
      if (var0 == null) {
         return null;
      }

      String[] stringArray13 = split(xorValue147, var0, var1);

      ArrayUtils.method_ff4c3e1d5f91(xorValue146, (Object[])stringArray13);
      if (var1 == null) {
         final int var10004Arg2______ = 32;
         java.lang.Long var10004Arg1_____________ = new Long(xorValue148);

         return method_590d7fa3ff5d((Object[])((java.lang.Object) stringArray13), var10004Arg1_____________, var10004Arg2______);
      }

      return join((java.lang.Object[])((Object[])stringArray13), (java.lang.String)(var1), (long)(xorValue145));
   }

   public static String method_774d50db0e1d(String var0, int var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue149 = var9 ^ 7127153519665L;
      long var11 = (var9 ^ 7127153519665L) >>> 16;

      char var16 = (char)((int)(xorValue149 << 48 >>> 48));

      java.lang.Integer var10006Arg3________________ = new Integer(0);

      java.lang.Integer var10006Arg1________________ = new Integer(var16);
      java.lang.Long var10006Arg0________________ = new Long(var11);

      return abbreviate(var10006Arg0________________, var10006Arg1________________, var0, var10006Arg3________________, var1);
   }

   public static String abbreviate(long var0, int var2, String var3, int var4, int var5) {
      int var9 = var4;

      long xorValue150 = ((var0 << 16 | (long)var2 << 48 >>> 48) ^ a) ^ 7127153519665L;

      if (var3 == null) {
         return null;
      }

      int var10000 = var5;
      int var10001 = 4;
      if (var2 >= 0) {
         if (var5 < 4) {
            throw new IllegalArgumentException("Minimum abbreviation width is 4");
         }

         var10000 = var3.length();
         var10001 = var5;
      }

      if (var0 >= 0L) {
         if (var10000 <= var10001) {
            return var3;
         }

         var10000 = var9;
         var10001 = var3.length();
      }

      if (var0 >= 0L) {
         if (var10000 > var10001) {
            var9 = var3.length();
         }

         var10000 = var3.length() - var9;
         var10001 = var5 - 3;
      }

      if (var2 > 0) {
         if (var10000 < var10001) {
            var9 = var3.length() - (var5 - 3);
         }

         var10000 = var9;
         var10001 = 4;
      }

      if (var0 > 0L) {
         if (var10000 <= var10001) {
            return var3.substring(0, var5 - 3) + "...";
         }
         var10000 = var5;
         var10001 = 7;
         if (!(var2 < 0)) {
            if (var10000 < var10001) {
               throw new IllegalArgumentException("Minimum abbreviation width with offset is 7");
            }
            var10000 = var9 + (var5 - 3);
            var10001 = var3.length();
         }
      } else {
         if (var10000 < var10001) {
            throw new IllegalArgumentException("Minimum abbreviation width with offset is 7");
         }
         var10000 = var9 + (var5 - 3);
         var10001 = var3.length();
      }

      if (var10000 < var10001) {
         StringBuffer stringBuffer = new StringBuffer().append("...");
         String var22 = var3.substring(var9);
         int var10002 = var5 - 3;

         java.lang.Integer var10005Arg1__________________ = new Integer(var10002);

         return stringBuffer.append(method_774d50db0e1d(var22, var10005Arg1__________________, xorValue150)).toString();
      }

      return "..." + var3.substring(var3.length() - (var5 - 3));
   }

   public static String abbreviateMiddle(long var0, String var2, String var3, int var4) {
      long var10 = var0;

      var10 = a ^ var10;
      long xorValue151 = var10 ^ 29986817718393L;
      long xorValue152 = var10 ^ 66586551426410L;
      byte var17 = 0;

      if (!isEmpty(xorValue152, var2)) {
         int var10000 = (isEmpty(xorValue152, var3) ? 1 : 0);
         int var10001 = var17;
         if (var10 >= 0L) {
            if (var10000 != 0) {
               return var2;
            }

            var10000 = var4;
            var10001 = var2.length();
         }

         if (var10 > 0L) {
            if (var10000 >= var10001) {
               return var2;
            }

            var10000 = var4;
            var10001 = var3.length() + 2;
         }

         if (var10000 >= var10001) {
            int var18 = var4 - var3.length();
            int var19 = var18 / 2 + var18 % 2;
            int var20 = var2.length() - var18 / 2;
            StrBuilder strBuilder = new StrBuilder(var4);

            strBuilder.method_3b70779378b4(xorValue151, var2.substring(0, var19));

            strBuilder.method_3b70779378b4(xorValue151, var3);

            strBuilder.method_3b70779378b4(xorValue151, var2.substring(var20));
            return strBuilder.toString();
         }

         return var2;
      }

      return var2;
   }

   public static String difference(long var0, String var2, String var3) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue153 = var7 ^ 97042970587064L;
      if (var2 == null) {
         return var3;
      }

      int var14 = indexOfDifference(var2, var3, xorValue153);
      return var14 == -1 ? "" : var3.substring(var14);
   }

   public static int indexOfDifference(String var0, String var1, long var2) {
      int var14;

      long var8 = var2;
      var8 = a ^ var8;
      byte var11 = 0;
      if (var0 == var1) {
         return -1;
      }

      String var10000 = var0;
      if (var8 > 0L) {
         if (var0 == null) {
            return 0;
         }

         var10000 = var1;
      }

      if (var10000 != null) {
         int var12 = 0;

         int var10001;

         while (true) {
            if (var12 < var0.length()) {
               var14 = var12;
               var10001 = var1.length();

               if (var8 < 0L) {
                  if (var10001 == 0) {
                     if (var14 < var0.length()) {
                        return var12;
                     }

                     var14 = -1;
                  }
                  return var14;
               }

               if (var12 < var10001) {
                  char var15 = var0.charAt(var12);
                  if (var8 > 0L) {
                     if (var15 != var1.charAt(var12)) {
                        var14 = var11;
                     } else {
                        var12++;
                        var15 = (char)var11;
                        if (var15 == 0) {
                           continue;
                        }
                     }
                  } else {
                     if (var15 == 0) {
                        continue;
                     }

                     return var12;
                  }
               }
            }

            var14 = var12;
            break;
         }

         var10001 = var11;

         if (var8 >= 0L) {
            var10001 = var1.length();
         }

         if (var8 > 0L) {
            if (var14 < var10001) {
               return var12;
            }

            var14 = var12;
            var10001 = var11;
         }

         if (var10001 == 0) {
            if (var14 < var0.length()) {
               return var12;
            }

            var14 = -1;
         }

         return var14;
      }

      return 0;
   }

   public static int indexOfDifference(String[] stringArray14, long var1) {
      int var26;

      long var7 = var1;
      var7 = a ^ var7;
      byte var9 = 102;
      if (stringArray14 != null) {
         int var10000 = stringArray14.length;
         int var10001 = var9;
         if (var7 >= 0L) {
            var10001 = 1;
         }

         if (var10000 > var10001) {
            byte var10 = 0;
            byte var11 = 1;
            int length13 = stringArray14.length;
            int var13 = Integer.MAX_VALUE;
            int var14 = 0;
            int var15 = 0;

            while (true) {
               if (var15 < length13) {
                  if (stringArray14[var15] == null) {
                     var10 = 1;
                     var13 = 0;
                     if (var7 < 0L) {
                        continue;
                     }
                  } else {
                     var11 = 0;
                     var13 = Math.min(stringArray14[var15].length(), var13);
                     var10000 = stringArray14[var15].length();
                     var10001 = var14;
                     var14 = Math.max(var10000, var10001);
                  }
               } else {
                  var10000 = var11;
                  var10001 = var9;
                  if (var7 > 0L) {
                     if (var11 == 0) {
                        if (var14 == 0) {
                           var10000 = var10;

                           if (var10 == 0) {
                              return -1;
                           }
                        }

                        var10000 = var13;

                        if (var10000 == 0) {
                           return 0;
                        }

                        int var20 = -1;
                        int var16 = 0;

                        while (true) {
                           if (var16 < var13) {
                              char var17 = stringArray14[0].charAt(var16);
                              var10000 = 1;
                              var26 = var9;

                              int var18 = 1;

                              while (true) {
                                 if (var18 < length13) {
                                    var10000 = stringArray14[var18].charAt(var16);

                                    var10001 = var17;
                                    if (var10000 != var17) {
                                       var20 = var16;
                                       var10000 = var9;
                                       var10000 = var20;
                                       break;
                                    }
                                 } else {
                                    var10000 = var20;
                                    break;
                                 }

                                 var18++;
                              }

                              var10001 = -1;

                              if (var10000 == var10001) {
                                 var16++;
                                 continue;
                              }
                           }

                           var10000 = var20;
                           var26 = var9;
                           break;
                        }

                        var26 = -1;

                        if (var10000 == var26 && var13 != var14) {
                           return var13;
                        }

                        return var20;
                     }

                     return -1;
                  }

                  var14 = Math.max(var10000, var10001);
               }

               var15++;
            }
         }
      }

      return -1;
   }

   // Legacy entry retained for reflective and external callers.
   public static int method_0d5e1bed1c2a(String[] stringArray14, long var1) {
      return indexOfDifference(stringArray14, var1);
   }

   public static String getCommonPrefix(String[] stringArray15, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue154 = var7 ^ 56681267274941L;
      if (stringArray15 != null && stringArray15.length != 0) {
         int var12 = indexOfDifference((java.lang.String[])(stringArray15), (long)(xorValue154));
         if (var12 == -1) {
            return stringArray15[0] == null ? "" : stringArray15[0];
         }

         return var12 == 0 ? "" : stringArray15[0].substring(0, var12);
      }

      return "";
   }

   // Reconstructed directly from verified normal CFG; scratch variables preserve JVM slots.
   public static int getLevenshteinDistance(long arg0, java.lang.String arg2, java.lang.String arg3) {
      int __lI11 = 0;
      int __lI12 = 0;
      int __lI13 = 0;
      int __lI17 = 0;
      int __lI18 = 0;
      int __lI19 = 0;
      int __lI20 = 0;
      long __lJ0 = 0L;
      long __lJ7 = 0L;
      Object __lR10 = null;
      Object __lR14 = null;
      Object __lR15 = null;
      Object __lR16 = null;
      Object __lR2 = null;
      Object __lR3 = null;
      Object __lR9 = null;
      int __sI0 = 0;
      int __sI1 = 0;
      int __sI2 = 0;
      int __sI3 = 0;
      int __sI4 = 0;
      int __sI5 = 0;
      long __sJ0 = 0L;
      long __sJ1 = 0L;
      long __sJ2 = 0L;
      long __sJ3 = 0L;
      Object __sR0 = null;

      Object __sR2 = null;
      Object __sR3 = null;
      __lJ0 = arg0;
      __lR2 = arg2;
      __lR3 = arg3;
      int __block = 0;
      while (true) {
         switch (__block) {
            case 0: { // original instruction 0
               __sJ0 = __lJ0;
               __lJ7 = __sJ0;
               __sR0 = __lR2;
               __lR10 = __sR0;
               __sR0 = __lR3;
               __lR9 = __sR0;
               __sJ0 = org.apache.commons.lang.StringUtils.a;
               __sJ1 = __lJ7;
               __sJ0 = __sJ0 ^ __sJ1;
               __lJ7 = __sJ0;
               __sI0 = 0;
               __lI11 = __sI0;
               __sR0 = __lR10;
               __block = (__sR0 == null) ? 17 : 14; continue;
            }
            case 14: { // original instruction 14
               __sR0 = __lR9;
               __block = (__sR0 != null) ? 23 : 17; continue;
            }
            case 17: { // original instruction 17
               __sR0 = null; // allocation is completed by its matching constructor below
               Object __shuffle18_0 = __sR0;
               __sR0 = __shuffle18_0;

               __sR2 = "Strings must not be null";
               Object __constructed20 = new java.lang.IllegalArgumentException(((java.lang.String)__sR2));
               __sR0 = __constructed20;
               throw (RuntimeException)__sR0;
            }
            case 23: { // original instruction 23
               __sR0 = __lR10;
               __sI0 = ((java.lang.String)__sR0).length();
               __lI12 = __sI0;
               __sR0 = __lR9;
               __sI0 = ((java.lang.String)__sR0).length();
               __lI13 = __sI0;
               __sI0 = __lI12;
               __sI1 = __lI11;
               __sJ2 = __lJ7;
               __sJ3 = 0L;
               __sI2 = Long.compare(__sJ2, __sJ3);
               __block = (__sI2 < 0) ? 43 : 35; continue;
            }
            case 35: { // original instruction 35
               __block = (__sI0 != 0) ? 40 : 37; continue;
            }
            case 37: { // original instruction 37
               __sI0 = __lI13;
               return __sI0;
            }
            case 40: { // original instruction 40
               __sI0 = __lI13;
               __sI1 = __lI11;
               __block = 43; continue;
            }
            case 43: { // original instruction 43
               __sJ2 = __lJ7;
               __sJ3 = 0L;
               __sI2 = Long.compare(__sJ2, __sJ3);
               __block = (__sI2 < 0) ? 59 : 47; continue;
            }
            case 47: { // original instruction 47
               __block = (__sI0 != 0) ? 52 : 49; continue;
            }
            case 49: { // original instruction 49
               __sI0 = __lI12;
               return __sI0;
            }
            case 52: { // original instruction 52
               __sI0 = __lI12;
               __sJ1 = __lJ7;
               __sJ2 = 0L;
               __sI1 = Long.compare(__sJ1, __sJ2);
               __block = (__sI1 < 0) ? 76 : 57; continue;
            }
            case 57: { // original instruction 57
               __sI1 = __lI13;
               __block = 59; continue;
            }
            case 59: { // original instruction 59
               __block = (__sI0 <= __sI1) ? 72 : 60; continue;
            }
            case 60: { // original instruction 60
               __sR0 = __lR10;
               __lR14 = __sR0;
               __sR0 = __lR9;
               __lR10 = __sR0;
               __sR0 = __lR14;
               __lR9 = __sR0;
               __sI0 = __lI13;
               __lI12 = __sI0;
               __sR0 = __lR9;
               __sI0 = ((java.lang.String)__sR0).length();
               __lI13 = __sI0;
               __block = 72; continue;
            }
            case 72: { // original instruction 72
               __sI0 = __lI12;
               __sI1 = 1;
               __sI0 = __sI0 + __sI1;
               __block = 76; continue;
            }
            case 76: { // original instruction 76
               __sR0 = new int[__sI0];
               __lR14 = __sR0;
               __sI0 = __lI12;
               __sI1 = 1;
               __sI0 = __sI0 + __sI1;
               __sR0 = new int[__sI0];
               __lR15 = __sR0;
               __sI0 = 0;
               __lI17 = __sI0;
               __block = 86; continue;
            }
            case 86: { // original instruction 86
               __sI0 = __lI17;
               __sI1 = __lI12;
               __block = (__sI0 > __sI1) ? 98 : 89; continue;
            }
            case 89: { // original instruction 89
               __sR0 = __lR14;
               __sI1 = __lI17;
               __sI2 = __lI17;
               ((int[])__sR0)[__sI1] = __sI2;
               __lI17 += 1;
               __sI0 = __lI11;
               __block = 96; continue;
            }
            case 96: { // original instruction 96
               __block = (__sI0 == 0) ? 86 : 98; continue;
            }
            case 98: { // original instruction 98
               __sI0 = 1;
               __sJ1 = __lJ7;
               __sJ2 = 0L;
               __sI1 = Long.compare(__sJ1, __sJ2);
               __block = (__sI1 <= 0) ? 96 : 103; continue;
            }
            case 103: { // original instruction 103
               __lI18 = __sI0;
               __block = 105; continue;
            }
            case 105: { // original instruction 105
               __sI0 = __lI18;
               __sI1 = __lI13;
               __block = (__sI0 > __sI1) ? 195 : 109; continue;
            }
            case 109: { // original instruction 109
               __sR0 = __lR9;
               __sI1 = __lI18;
               __sI2 = 1;
               __sI1 = __sI1 - __sI2;
               __sI0 = ((java.lang.String)__sR0).charAt(__sI1);
               __lI19 = __sI0;
               __sR0 = __lR15;
               __sI1 = 0;
               __sI2 = __lI18;
               ((int[])__sR0)[__sI1] = __sI2;
               __sI0 = 1;
               __sI1 = __lI11;
               __block = 122; continue;
            }
            case 122: { // original instruction 122
               __block = (__sI1 != 0) ? 203 : 123; continue;
            }
            case 123: { // original instruction 123
               __lI17 = __sI0;
               __block = 125; continue;
            }
            case 125: { // original instruction 125
               __sI0 = __lI17;
               __sI1 = __lI12;
               __block = (__sI0 > __sI1) ? 180 : 128; continue;
            }
            case 128: { // original instruction 128
               __sR0 = __lR10;
               __sI1 = __lI17;
               __sI2 = 1;
               __sI1 = __sI1 - __sI2;
               __sI0 = ((java.lang.String)__sR0).charAt(__sI1);
               __block = 134; continue;
            }
            case 134: { // original instruction 134
               __sI1 = __lI11;
               __sJ2 = __lJ7;
               __sJ3 = 0L;
               __sI2 = Long.compare(__sJ2, __sJ3);
               __block = (__sI2 <= 0) ? 142 : 139; continue;
            }
            case 139: { // original instruction 139
               __sI1 = __lI19;
               __block = 142; continue;
            }
            case 142: { // original instruction 142
               __sJ2 = __lJ7;
               __sJ3 = 0L;
               __sI2 = Long.compare(__sJ2, __sJ3);
               __block = (__sI2 < 0) ? 122 : 146; continue;
            }
            case 146: { // original instruction 146
               __block = (__sI0 != __sI1) ? 150 : 147; continue;
            }
            case 147: { // original instruction 147
               __sI0 = 0;
               __block = 152; continue;
            }
            case 150: { // original instruction 150
               __sI0 = 1;
               __block = 152; continue;
            }
            case 152: { // original instruction 152
               __lI20 = __sI0;
               __sR0 = __lR15;
               __sI1 = __lI17;
               __sR2 = __lR15;
               __sI3 = __lI17;
               __sI4 = 1;
               __sI3 = __sI3 - __sI4;
               __sI2 = ((int[])__sR2)[__sI3];
               __sI3 = 1;
               __sI2 = __sI2 + __sI3;
               __sR3 = __lR14;
               __sI4 = __lI17;
               __sI3 = ((int[])__sR3)[__sI4];
               __sI4 = 1;
               __sI3 = __sI3 + __sI4;
               __sI2 = java.lang.Math.min(__sI2, __sI3);
               __sR3 = __lR14;
               __sI4 = __lI17;
               __sI5 = 1;
               __sI4 = __sI4 - __sI5;
               __sI3 = ((int[])__sR3)[__sI4];
               __sI4 = __lI20;
               __sI3 = __sI3 + __sI4;
               __sI2 = java.lang.Math.min(__sI2, __sI3);
               ((int[])__sR0)[__sI1] = __sI2;
               __lI17 += 1;
               __block = 125; continue;
            }
            case 180: { // original instruction 180
               __sR0 = __lR14;
               __lR16 = __sR0;
               __sR0 = __lR15;
               __lR14 = __sR0;
               __sR0 = __lR16;
               __lR15 = __sR0;
               __lI18 += 1;
               __sI0 = __lI11;
               __sJ1 = __lJ7;
               __sJ2 = 0L;
               __sI1 = Long.compare(__sJ1, __sJ2);
               __block = (__sI1 <= 0) ? 134 : 192; continue;
            }
            case 192: { // original instruction 192
               __block = 105; continue;
            }
            case 195: { // original instruction 195
               __sJ0 = __lJ7;
               __sJ1 = 0L;
               __sI0 = Long.compare(__sJ0, __sJ1);
               __block = (__sI0 <= 0) ? 109 : 199; continue;
            }
            case 199: { // original instruction 199
               __sR0 = __lR14;
               __sI1 = __lI12;
               __sI0 = ((int[])__sR0)[__sI1];
               __block = 203; continue;
            }
            case 203: { // original instruction 203
               return __sI0;
            }
            default: throw new AssertionError("Unreachable reconstructed block " + __block);
         }
      }
   }

   public static boolean startsWith(long var0, String var2, String var3) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue155 = var7 ^ 124987367167591L;

      final boolean var10005Arg3_________________ = false;
      java.lang.Long var10005Arg0___________________ = new Long(xorValue155);

      return method_5711ecb63fab(var10005Arg0___________________, var2, var3, var10005Arg3_________________);
   }

   public static boolean startsWithIgnoreCase(String var0, String var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue156 = var9 ^ 59951563206929L;

      final boolean var10005Arg3__________________ = true;
      java.lang.Long var10005Arg0____________________ = new Long(xorValue156);

      return method_5711ecb63fab(var10005Arg0____________________, var0, var1, var10005Arg3__________________);
   }

   private static boolean method_5711ecb63fab(long var0, String var2, String var3, boolean var4) {
      long var14 = var0;
      var14 = a ^ var14;
      byte var13 = 0;
      if (var2 == null) {
         String var15 = var2;
         if (var14 > 0L) {
            var15 = var3;
         }
         return var15 == null;
      }
      if (!(var14 < 0L) && var3 == null) {
         if (var14 > 0L) {
            return false;
         }
         return var2 == null;
      }

      int var17 = var3.length();
      int var10001 = var13;
      if (var14 >= 0L) {
         var10001 = var2.length();
      }

      return var17 > var10001 ? false : var2.regionMatches(var4, 0, var3, 0, var3.length());
   }

   public static boolean startsWithAny(String var0, String[] stringArray16, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue157 = var9 ^ 37017912215816L;
      long xorValue158 = var9 ^ 74758977609687L;
      long xorValue159 = var9 ^ 120176166404783L;

      if ((!isEmpty(xorValue159, var0))
         && (!ArrayUtils.method_d10541bb2803((Object[])stringArray16, xorValue158))) {
         for (int var18 = 0; var18 < stringArray16.length; var18++) {
            String var19 = stringArray16[var18];

            if (startsWith(xorValue157, var0, var19)) {
               return true;
            }
         }

         return false;
      }

      return false;
   }

   public static boolean method_e10218415f2e(long var0, String var2, String var3) {
      long var8 = var0;

      var8 = a ^ var8;
      long xorValue160 = var8 ^ 19599838423079L;

      final boolean var10005Arg3___________________ = false;
      java.lang.Long var10005Arg1_____________________ = new Long(xorValue160);

      return endsWith(var2, var10005Arg1_____________________, var3, var10005Arg3___________________);
   }

   public static boolean endsWithIgnoreCase(long var0, String var2, String var3) {
      long var9 = var0;

      var9 = a ^ var9;
      long xorValue161 = var9 ^ 62668012552259L;

      final boolean var10005Arg3____________________ = true;
      java.lang.Long var10005Arg1______________________ = new Long(xorValue161);

      return endsWith(var2, var10005Arg1______________________, var3, var10005Arg3____________________);
   }

   private static boolean endsWith(String var0, long var1, String var3, boolean var4) {
      long var15 = var1;
      var15 = a ^ var15;
      if (var0 == null) {
         String var16 = var0;
         if (var15 >= 0L) {
            var16 = var3;
         }
         return var16 == null;
      }
      if (!(var15 <= 0L) && var3 == null) {
         return false;
      }

      int var18 = var3.length();
      if (var15 >= 0L) {
         if (var18 > var0.length()) {
            return false;
         }

         var18 = var0.length() - var3.length();
      }

      int var14 = var18;
      return var0.regionMatches(var4, var14, var3, 0, var3.length());
   }

   public static String normalizeSpace(String var0, long var1) {
      String var8 = var0;
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue162 = var6 ^ 92733744901738L;
      long xorValue163 = var6 ^ 61830701174258L;

      var8 = method_5e307b91b2df(xorValue162, var8);
      if (var8 != null && var8.length() > 2) {
         StrBuilder strBuilder = new StrBuilder(var8.length());

         for (int var15 = 0; var15 < var8.length(); var15++) {
            char var16 = var8.charAt(var15);
            if (!(Character.isWhitespace(var16))) {
               java.lang.Integer var22Arg0__ = null;

               var22Arg0__ = new Integer(var16);

               strBuilder.method_c030eca8aad1(var22Arg0__, xorValue163);
            } else { if (var15 > 0 && !Character.isWhitespace(var8.charAt(var15 - 1))) {
                  java.lang.Integer var10004Arg0______________ = null;

                  var10004Arg0______________ = new Integer(32);

                  strBuilder.method_c030eca8aad1(var10004Arg0______________, xorValue163);
               } }
         }

         return strBuilder.toString();
      }

      return var8;
   }

   public static boolean endsWithAny(long var0, String var2, String[] stringArray17) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue164 = var7 ^ 33393910888645L;
      long xorValue165 = var7 ^ 100367573021737L;
      long xorValue166 = var7 ^ 129717582768465L;

      if ((!isEmpty(xorValue166, var2))
         && (!ArrayUtils.method_d10541bb2803((Object[])stringArray17, xorValue165))) {
         int var18 = 0;

         while (var18 < stringArray17.length) {
            String var19 = stringArray17[var18];
            if (var7 >= 0L) {
               if (method_e10218415f2e(xorValue164, var2, var19)) {
                  return true;
               }

               var18++;
            }
         }

         return false;
      }

      return false;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
