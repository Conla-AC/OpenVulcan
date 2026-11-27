package org.apache.commons.lang;
import org.apache.commons.lang.math.NumberUtils;

public class BooleanUtils {
   private static final long a = 102322940249260L;

   public static Boolean negate(long var0, Boolean var2) { if (var2 == null) {
         return null;
      }

      return var2 ? Boolean.FALSE : Boolean.TRUE;
   }

   public static boolean isTrue(long var0, Boolean var2) {
      return var2 == null ? false : var2;
   }

   public static boolean isNotTrue(long var0, Boolean var2) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue = var7 ^ 60396133360702L;

      return !isTrue(xorValue, var2);
   }

   public static boolean isFalse(Boolean var0, long var1) {
      return var0 == null ? false : !var0;
   }

   public static boolean isNotFalse(Boolean var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue2 = var6 ^ 8095070174380L;

      return !isFalse(var0, xorValue2);
   }

   public static Boolean method_dcb7879f918d(long var0, boolean var2) {
      return var2 ? Boolean.TRUE : Boolean.FALSE;
   }

   public static boolean method_c25a68d47cdb(Boolean var0, long var1) {
      return var0 == null ? false : var0;
   }

   public static boolean toBooleanDefaultIfNull(Boolean var0, boolean var1, long var2) {
      return var0 == null ? var1 : var0;
   }

   public static boolean method_359cd34487c1(int var0, long var1) {
      return var0 != 0;
   }

   public static Boolean method_178b9579deb0(long var0, int var2) {
      return var2 == 0 ? Boolean.FALSE : Boolean.TRUE;
   }

   public static Boolean method_9b938bf6ea45(long var0, Integer var2) { if (var2 == null) {
         return null;
      }

      return var2 == 0 ? Boolean.FALSE : Boolean.TRUE;
   }

   public static boolean toBoolean(int var0, long var1, int var3, int var4) {
      long var8 = var1;

      var8 = a ^ var8;
      byte var13 = 102;
      if (var0 == var3) {
         return true;
      }

      int var10001 = var13;
      if (var8 > 0L) {
         var10001 = var4;
      }

      if (var0 == var10001) {
         return false;
      }

      throw new IllegalArgumentException("The Integer did not match either specified value");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_124233772c92(int var0, long var1, int var3, int var4) {
      return toBoolean(var0, var1, var3, var4);
   }

   public static boolean toBoolean(Integer var0, Integer var1, Integer var2, long var3) {
      long var8 = var3;
      var8 = a ^ var8;

      if (var0 == null) {
         Integer var10000 = var1;
         if (var8 > 0L) {
            if (var1 == null) {
               return true;
            }

            var10000 = var2;
         }

         if (var10000 == null) {
            return false;
         }
      } else {
         boolean var15 = var0.equals(var1);
         if (var8 >= 0L) {
            if (var15) {
               return true;
            }

            var15 = var0.equals(var2);
         }

         if (var15) {
            return false;
         }
      }

      throw new IllegalArgumentException("The Integer did not match either specified value");
   }

   public static Boolean toBooleanObject(int var0, long var1, int var3, int var4, int var5) {
      long var9 = var1;

      var9 = a ^ var9;
      if (var0 == var3) {
         return Boolean.TRUE;
      }

      int var10001 = var4;
      if (var9 >= 0L) {
         if (var0 == var4) {
            return Boolean.FALSE;
         }

         var10001 = var5;
      }

      if (var0 == var10001) {
         return null;
      }

      throw new IllegalArgumentException("The Integer did not match any specified value");
   }

   public static Boolean toBooleanObject(long var0, Integer var2, Integer var3, Integer var4, Integer var5) {
      long var11 = var0;

      var11 = a ^ var11;

      if (var2 == null) {
         Integer var10000 = var3;
         if (var11 >= 0L) {
            if (var3 == null) {
               return Boolean.TRUE;
            }

            var10000 = var4;
         }

         if (var10000 == null) {
            return Boolean.FALSE;
         }

         var10000 = var5;

         if (var10000 == null) {
            return null;
         }
      } else {
         boolean var17 = var2.equals(var3);
         if (var11 > 0L) {
            if (var17) {
               return Boolean.TRUE;
            }

            var17 = var2.equals(var4);
         }

         if (var17) {
            return Boolean.FALSE;
         }

         var17 = var2.equals(var5);

         if (var17) {
            return null;
         }
      }

      throw new IllegalArgumentException("The Integer did not match any specified value");
   }

   // Legacy entry retained for reflective and external callers.
   public static Boolean method_6037c5a1c99d(long var0, Integer var2, Integer var3, Integer var4, Integer var5) {
      return toBooleanObject(var0, var2, var3, var4, var5);
   }

   public static int method_d9c87e547811(boolean var0, long var1) {
      return var0 ? 1 : 0;
   }

   public static Integer method_142fb6e67049(long var0, boolean var2) {
      return var2 ? NumberUtils.INTEGER_ONE : NumberUtils.INTEGER_ZERO;
   }

   public static Integer toIntegerObject(Boolean var0, long var1) { if (var0 == null) {
         return null;
      }

      return var0 ? NumberUtils.INTEGER_ONE : NumberUtils.INTEGER_ZERO;
   }

   public static int method_432f07758a15(boolean var0, int var1, int var2, long var3) {
      return var0 ? var1 : var2;
   }

   public static int toInteger(Boolean var0, int var1, int var2, int var3, long var4) { if (var0 == null) {
         return var3;
      }

      return var0 ? var1 : var2;
   }

   public static Integer method_46672efe1d8b(boolean var0, Integer var1, long var2, Integer var4) {
      return var0 ? var1 : var4;
   }

   public static Integer method_842ca065b55a(long var0, Boolean var2, Integer var3, Integer var4, Integer var5) { if (var2 == null) {
         return var5;
      }

      return var2 ? var3 : var4;
   }

   public static Boolean toBooleanObject(String var0, long var1) {
      char var36;
      char var37;
      char var33;
      char var34;
      char var35;
      char var30;
      char var31;
      char var32;
      char var26;
      char var27;
      char var28;
      char var29;

      long var6 = var1;
      var6 = a ^ var6;

      if (var0 == "true") {
         return Boolean.TRUE;
      }

      if (var6 >= 0L && var0 == null) {
         return null;
      }

      switch (var0.length()) {
         case 1:
         char var19 = var0.charAt(0);
         char var38 = var19;
         byte var50 = 121;
         if (var6 >= 0L) {
            if (var19 == 'y') {
               return Boolean.TRUE;
            }

            var38 = var19;
            var50 = 89;
         }

         if (var6 > 0L) {
            if (var38 == var50) {
               return Boolean.TRUE;
            }

            var38 = var19;
            var50 = 116;
         }

         if (var6 >= 0L) {
            if (var38 == var50) {
               return Boolean.TRUE;
            }

            var38 = var19;
            var50 = 84;
         }

         if (var6 > 0L) {
            if (var38 == var50) {
               return Boolean.TRUE;
            }

            var38 = var19;
            var50 = 110;
         }

         if (var6 > 0L) {
            if (var38 == var50) {
               return Boolean.FALSE;
            }

            var38 = var19;
            var50 = 78;
         }

         {
            if (var6 > 0L) {
               if (var38 == var50) {
                  return Boolean.FALSE;
               }

               var38 = var19;
               var50 = 102;
            }

            if (var38 == var50) {
               return Boolean.FALSE;
            }

            var38 = var19;
            var50 = 70;
         }

         if (var38 == var50) {
            return Boolean.FALSE;
         }
         break;
         case 2:
         char var18;
         char var22;
         byte var48;
         {
            var18 = var0.charAt(0);
            var22 = var0.charAt(1);
            var36 = var18;
            var48 = 111;
            if (var6 > 0L) {
               if (var18 == 'o' || var18 == 'O') {
                  var36 = var22;
                  var48 = 110;
                  if (var36 == var48) {
                     return Boolean.TRUE;
                  }
                  var36 = var22;
                  var48 = 78;
                  if (var36 == var48) {
                     return Boolean.TRUE;
                  }
               }
               var36 = var18;
               var48 = 110;
            } else {
               if (!(var6 < 0L)) {
                  if (var36 == var48) {
                     return Boolean.TRUE;
                  }
                  var36 = var18;
                  var48 = 110;
               }
            }
         }

         {
            if (var36 != var48) {
               var37 = var18;
               var48 = 78;

               if (!(var6 <= 0L)) {
                  if (var18 != 'N') {
                     break;
                  }
                  var37 = var22;
                  var48 = 111;
               }
               if (var37 == var48) {
                  return Boolean.FALSE;
               }
               var37 = var22;
               var48 = 79;
            } else {
               var37 = var22;
               var48 = 111;
               if (!(var6 <= 0L)) {
                  if (var37 == var48) {
                     return Boolean.FALSE;
                  }
                  var37 = var22;
                  var48 = 79;
               }
            }
         }

         if (var37 == var48) {
            return Boolean.FALSE;
         }
         break;
         case 3:
         char var17;
         char var21;
         char var24;
         byte var45;
         {
            var17 = var0.charAt(0);
            var21 = var0.charAt(1);
            var24 = var0.charAt(2);
            var33 = var17;
            var45 = 121;
            if (var6 >= 0L) {
               if ((var17 == 'y' || var17 == 'Y')) {
                  var33 = var21;
                  var45 = 101;

                  if ((var33 == var45 || var21 == 'E')) {
                     var33 = var24;
                     var45 = 115;

                     if (var33 == var45) {
                        return Boolean.TRUE;
                     }

                     var33 = var24;
                     var45 = 83;

                     if (!(var6 <= 0L)) {
                        if (var33 == var45) {
                           return Boolean.TRUE;
                        }
                        var33 = var17;
                        var45 = 111;
                     }
                  } else {
                     var33 = var17;
                     var45 = 111;
                  }
               } else {
                  var33 = var17;
                  var45 = 111;
               }
            }
         }

         {
            if (var33 != var45) {
               var34 = var17;
               var45 = 79;
               if (!(var6 <= 0L)) {
                  if (var17 != 'O') {
                     break;
                  }
                  var34 = var21;
                  var45 = 102;
               }
            } else {
               var34 = var21;
               var45 = 102;
            }
         }

         {
            if (var34 != var45) {
               var35 = var21;
               var45 = 70;

               if (!(var6 < 0L)) {
                  if (var21 != 'F') {
                     break;
                  }
                  var35 = var24;
                  var45 = 102;
               }
               if (var35 == var45) {
                  return Boolean.FALSE;
               }
               var35 = var24;
               var45 = 70;
            } else {
               var35 = var24;
               var45 = 102;
               if (!(var6 < 0L)) {
                  if (var35 == var45) {
                     return Boolean.FALSE;
                  }
                  var35 = var24;
                  var45 = 70;
               }
            }
         }

         if (var35 == var45) {
            return Boolean.FALSE;
         }
         break;
         case 4:
         char var20;
         char var23;
         char var25;
         byte var42;
         {
            char var16 = var0.charAt(0);
            var20 = var0.charAt(1);
            var23 = var0.charAt(2);
            var25 = var0.charAt(3);
            if (var16 != 't') {
               var30 = var16;
               var42 = 84;
               if (!(var6 <= 0L)) {
                  if (var16 != 'T') {
                     break;
                  }
                  var30 = var20;
                  var42 = 114;
               }
            } else {
               var30 = var20;
               var42 = 114;
            }
         }

         {
            if (var30 != var42) {
               var31 = var20;
               var42 = 82;
               if (!(var6 < 0L)) {
                  if (var20 != 'R') {
                     break;
                  }
                  var31 = var23;
                  var42 = 117;
               }
            } else {
               var31 = var23;
               var42 = 117;
            }
         }

         {
            if (var31 != var42) {
               var32 = var23;
               var42 = 85;

               if (!(var6 <= 0L)) {
                  if (var23 != 'U') {
                     break;
                  }
                  var32 = var25;
                  var42 = 101;
               }
               if (var32 == var42) {
                  return Boolean.TRUE;
               }
               var32 = var25;
               var42 = 69;
            } else {
               var32 = var25;
               var42 = 101;
               if (!(var6 <= 0L)) {
                  if (var32 == var42) {
                     return Boolean.TRUE;
                  }
                  var32 = var25;
                  var42 = 69;
               }
            }
         }

         if (var32 == var42) {
            return Boolean.TRUE;
         }
         break;
         case 5:
         char var11;
         char var12;
         char var13;
         char var14;
         byte var10001;
         {
            char var10 = var0.charAt(0);
            var11 = var0.charAt(1);
            var12 = var0.charAt(2);
            var13 = var0.charAt(3);
            var14 = var0.charAt(4);
            if (var10 != 'f') {
               var26 = var10;
               var10001 = 70;
               if (!(var6 <= 0L)) {
                  if (var10 != 'F') {
                     return null;
                  }
                  var26 = var11;
                  var10001 = 97;
               }
            } else {
               var26 = var11;
               var10001 = 97;
            }
         }

         {
            if (var26 != var10001) {
               var27 = var11;
               var10001 = 65;
               if (!(var6 < 0L)) {
                  if (var11 != 'A') {
                     return null;
                  }
                  var27 = var12;
                  var10001 = 108;
               }
            } else {
               var27 = var12;
               var10001 = 108;
            }
         }

         {
            if (var27 != var10001) {
               var28 = var12;
               var10001 = 76;
               if (!(var6 <= 0L)) {
                  if (var12 != 'L') {
                     return null;
                  }
                  var28 = var13;
                  var10001 = 115;
               }
            } else {
               var28 = var13;
               var10001 = 115;
            }
         }

         {
            if (var28 != var10001) {
               var29 = var13;
               var10001 = 83;

               if (!(var6 < 0L)) {
                  if (var13 != 'S') {
                     return null;
                  }
                  var29 = var14;
                  var10001 = 101;
               }
               if (var29 == var10001) {
                  return Boolean.FALSE;
               }
               var29 = var14;
               var10001 = 69;
            } else {
               var29 = var14;
               var10001 = 101;
               if (!(var6 < 0L)) {
                  if (var29 == var10001) {
                     return Boolean.FALSE;
                  }
                  var29 = var14;
                  var10001 = 69;
               }
            }
         }

         if (var29 == var10001) {
            return Boolean.FALSE;
         }
      }

      return null;
   }

   // Legacy entry retained for reflective and external callers.
   public static Boolean method_c5c3cb5c1f8b(String var0, long var1) {
      return toBooleanObject(var0, var1);
   }

   public static Boolean toBooleanObject(String var0, long var1, String var3, String var4, String var5) {
      long var13 = var1;

      var13 = a ^ var13;

      if (var0 == null) {
         String var10000 = var3;
         if (var13 >= 0L) {
            if (var3 == null) {
               return Boolean.TRUE;
            }
            var10000 = var4;
            if (!(var13 <= 0L)) {
               if (var10000 == null) {
                  return Boolean.FALSE;
               }
               var10000 = var5;
            }
         } else {
            if (var10000 == null) {
               return Boolean.FALSE;
            }
            var10000 = var5;
         }

         if (var10000 == null) {
            return null;
         }
      } else {
         boolean var17 = var0.equals(var3);
         if (var13 >= 0L) {
            if (var17) {
               return Boolean.TRUE;
            }

            var17 = var0.equals(var4);
         }

         if (var17) {
            return Boolean.FALSE;
         }

         var17 = var0.equals(var5);

         if (var17) {
            return null;
         }
      }

      throw new IllegalArgumentException("The String did not match any specified value");
   }

   // Legacy entry retained for reflective and external callers.
   public static Boolean method_508b524999a4(String var0, long var1, String var3, String var4, String var5) {
      return toBooleanObject(var0, var1, var3, var4, var5);
   }

   public static boolean toBoolean(long var0, String var2) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue3 = var6 ^ 94376918604504L;
      long xorValue4 = var6 ^ 125985556209744L;

      return method_c25a68d47cdb(toBooleanObject((java.lang.String)(var2), (long)(xorValue3)), xorValue4);
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_5aca63fd4d7c(long var0, String var2) {
      return toBoolean(var0, var2);
   }

   public static boolean toBoolean(String var0, String var1, String var2, long var3) {
      long var9 = var3;
      var9 = a ^ var9;

      if (var0 == null) {
         String var10000 = var1;
         if (var9 >= 0L) {
            if (var1 == null) {
               return true;
            }

            var10000 = var2;
         }

         if (var10000 == null) {
            return false;
         }
      } else {
         boolean var15 = var0.equals(var1);
         if (var9 > 0L) {
            if (var15) {
               return true;
            }

            var15 = var0.equals(var2);
         }

         if (var15) {
            return false;
         }
      }

      throw new IllegalArgumentException("The String did not match either specified value");
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_f038306c7960(String var0, String var1, String var2, long var3) {
      return toBoolean(var0, var1, var2, var3);
   }

   public static String toStringTrueFalse(Boolean var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue5 = var6 ^ 76491934426639L;

      final java.lang.Object var12Arg3 = null;

      return method_4e7a11f25e1a(var0, "true", "false", (String)var12Arg3, xorValue5);
   }

   public static String method_465b563f7f22(long var0, Boolean var2) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue6 = var7 ^ 95136129508564L;

      final java.lang.Object var12Arg3_ = null;

      return method_4e7a11f25e1a(var2, "on", "off", (String)var12Arg3_, xorValue6);
   }

   public static String method_9a7a44dae0ae(Boolean var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue7 = var7 ^ 19563626907863L;

      final java.lang.Object var12Arg3__ = null;

      return method_4e7a11f25e1a(var0, "yes", "no", (String)var12Arg3__, xorValue7);
   }

   public static String method_4e7a11f25e1a(Boolean var0, String var1, String var2, String var3, long var4) { if (var0 == null) {
         return var3;
      }

      return var0 ? var1 : var2;
   }

   public static String method_88c6b7688420(long var0, boolean var2) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue8 = var7 ^ 29371486091527L;

      java.lang.Boolean var10005Arg0 = new Boolean(var2);

      return toString(var10005Arg0, xorValue8, "true", "false");
   }

   public static String toStringOnOff(long var0, boolean var2) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue9 = var6 ^ 45700460176773L;

      java.lang.Boolean var10005Arg0_ = new Boolean(var2);

      return toString(var10005Arg0_, xorValue9, "on", "off");
   }

   public static String toStringYesNo(long var0, boolean var2) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue10 = var7 ^ 117832977775821L;

      java.lang.Boolean var10005Arg0__ = new Boolean(var2);

      return toString(var10005Arg0__, xorValue10, "yes", "no");
   }

   public static String toString(boolean var0, long var1, String var3, String var4) {
      return var0 ? var3 : var4;
   }

   public static boolean xor(boolean[] booleanArray, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      byte var9 = 102;
      if (booleanArray == null) {
         throw new IllegalArgumentException("The Array must not be null");
      }

      if (booleanArray.length == 0) {
         throw new IllegalArgumentException("Array is empty");
      }

      int var10 = 0;
      int var11 = 0;

      int var10000;
      byte var10001;
      while (true) {
         if (var11 >= booleanArray.length && var6 >= 0L) {
            var10000 = var10;
            var10001 = var9;
            break;
         }

         var10000 = (booleanArray[var11] ? 1 : 0);
         var10001 = var9;
         if (var6 < 0L) {
            break;
         }

         byte var13 = var9;

         if (var10000 != 0) {
            var10000 = var10;
            var13 = var9;
            if (var6 > 0L) {
               var13 = 1;
            }
            if (var10000 >= var13) {
               return false;
            }
            var10++;
         }

         var11++;
      }

      if (var6 >= 0L) {
         var10001 = 1;
      }

      return var10000 == var10001;
   }

   public static Boolean method_d986080d0fa3(long var0, Boolean[] booleanArray2) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue11 = var7 ^ 1793744125422L;
      long xorValue12 = var7 ^ 50818095892075L;
      if (booleanArray2.length == 0) {
         throw new IllegalArgumentException("Array is empty");
      }

      Object var14 = null;

      try {
         var14 = ArrayUtils.toPrimitive((long)(xorValue11), (java.lang.Boolean[])(booleanArray2));
      } catch (NullPointerException nullPointerException) {
         throw new IllegalArgumentException("The array must not contain any null elements");
      }

      final java.lang.Object var16Arg0 = var14;

      return xor((boolean[])var16Arg0, xorValue12) ? Boolean.TRUE : Boolean.FALSE;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
