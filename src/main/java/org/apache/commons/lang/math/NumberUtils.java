package org.apache.commons.lang.math;

import java.math.BigDecimal;
import java.math.BigInteger;
import me.frep.vulcan.spigot.check.AbstractCheck;
import org.apache.commons.lang.StringUtils;

public class NumberUtils {
   public static final Long LONG_ZERO = new Long(0L);
   public static final Long LONG_ONE = new Long(1L);
   public static final Long LONG_MINUS_ONE = new Long(-1L);
   public static final Integer INTEGER_ZERO = new Integer(0);
   public static final Integer INTEGER_ONE = new Integer(1);
   public static final Integer INTEGER_MINUS_ONE = new Integer(-1);
   public static final Short SHORT_ZERO = new Short((short)0);
   public static final Short SHORT_ONE = new Short((short)1);
   public static final Short SHORT_MINUS_ONE = new Short((short)-1);
   public static final Byte BYTE_ZERO = new Byte((byte)0);
   public static final Byte BYTE_ONE = new Byte((byte)1);
   public static final Byte BYTE_MINUS_ONE = new Byte((byte)-1);
   public static final Double DOUBLE_ZERO = new Double(0.0);
   public static final Double DOUBLE_ONE = new Double(1.0);
   public static final Double DOUBLE_MINUS_ONE = new Double(-1.0);
   public static final Float FLOAT_ZERO = new Float(0.0F);
   public static final Float FLOAT_ONE = new Float(1.0F);
   public static final Float FLOAT_MINUS_ONE = new Float(-1.0F);
   private static final long a = 68034502782487L;

   /** @deprecated */
   public static int toInt(String var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue = var7 ^ 36393317764563L;

      return toInt(xorValue, var0);
   }

   // Legacy entry retained for reflective and external callers.
   public static int method_0d5e1bed1c2a(String var0, long var1) {
      return toInt(var0, var1);
   }

   public static int toInt(long var0, String var2) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue2 = var6 ^ 44354567036378L;

      java.lang.Integer var10004Arg1 = new Integer(0);

      return method_b7fe5716c215(var2, var10004Arg1, xorValue2);
   }

   /** @deprecated */
   public static int stringToInt(String var0, long var1, int var3) {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue3 = var7 ^ 85247827541536L;

      java.lang.Integer var10004Arg1_ = new Integer(var3);

      return method_b7fe5716c215(var0, var10004Arg1_, xorValue3);
   }

   public static int method_b7fe5716c215(String var0, int var1, long var2) {
      Range.getRangeControlState();
      if (var0 == null) {
         return var1;
      }

      try {
         return Integer.parseInt(var0);
      } catch (NumberFormatException numberFormatException) {
         return var1;
      }
   }

   public static long toLong(String var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue4 = var6 ^ 37434362328892L;

      final long var10004Arg2__ = 0L;
      java.lang.Long var10004Arg0__ = new Long(xorValue4);

      return toLong(var10004Arg0__, var0, var10004Arg2__);
   }

   // Legacy entry retained for reflective and external callers.
   public static long method_195d6ea95dd1(String var0, long var1) {
      return toLong(var0, var1);
   }

   public static long toLong(long var0, String var2, long var3) {
      Range.getRangeControlState();
      if (var2 == null) {
         return var3;
      }

      try {
         return Long.parseLong(var2);
      } catch (NumberFormatException numberFormatException2) {
         return var3;
      }
   }

   public static float toFloat(long var0, String var2) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue5 = var6 ^ 11367755979693L;

      java.lang.Float var10004Arg1___ = new Float(0.0F);

      return method_e3e949fa693a(var2, var10004Arg1___, xorValue5);
   }

   public static float method_e3e949fa693a(String var0, float var1, long var2) {
      Range.getRangeControlState();
      if (var0 == null) {
         return var1;
      }

      try {
         return Float.parseFloat(var0);
      } catch (NumberFormatException numberFormatException3) {
         return var1;
      }
   }

   public static double toDouble(String var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue6 = var6 ^ 73386586815213L;

      java.lang.Double var10004Arg1____ = new Double(0.0);

      return max(var0, var10004Arg1____, xorValue6);
   }

   public static double max(String var0, double var1, long var3) {
      Range.getRangeControlState();
      if (var0 == null) {
         return var1;
      }

      try {
         return Double.parseDouble(var0);
      } catch (NumberFormatException numberFormatException4) {
         return var1;
      }
   }

   public static byte toByte(long var0, String var2) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue7 = var7 ^ 61809821993064L;
      int var9 = (int)((var7 ^ 61809821993064L) >>> 32);
      int var10 = (int)(xorValue7 << 32 >>> 48);
      int var11 = (int)(xorValue7 << 48 >>> 48);
      short var10003 = (short)var10;

      final int var10006Arg4 = (int)((short)var11);
      java.lang.Integer var10006Arg3 = new Integer(var10003);
      java.lang.Integer var10006Arg2 = new Integer(var9);
      java.lang.Integer var10006Arg1 = new Integer(0);

      return toByte(var2, var10006Arg1, var10006Arg2, var10006Arg3, var10006Arg4);
   }

   // Legacy entry retained for reflective and external callers.
   public static byte method_4ec598087534(long var0, String var2) {
      return toByte(var0, var2);
   }

   public static byte toByte(String var0, int var1, int var2, int var3, int var4) {
      Range.getRangeControlState();
      if (var0 == null) {
         return (byte)var1;
      }

      try {
         return Byte.parseByte(var0);
      } catch (NumberFormatException numberFormatException5) {
         return (byte)var1;
      }
   }

   public static short toShort(String var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue8 = var7 ^ 56712962415950L;

      java.lang.Integer var10004Arg1_____ = new Integer(0);

      return method_43d2395de4de(var0, var10004Arg1_____, xorValue8);
   }

   public static short method_43d2395de4de(String var0, int var1, long var2) {
      Range.getRangeControlState();
      if (var0 == null) {
         return (short)var1;
      }

      try {
         return Short.parseShort(var0);
      } catch (NumberFormatException numberFormatException6) {
         return (short)var1;
      }
   }

   public static Number createNumber(long xorInput, String var2) {
      int var77;

      int var73;
      int var88;
      int var75;
      int var89;
      int var90;
      int var79;
      int var85;

      long xorValue17 = a ^ xorInput;
      long xorValue9 = xorValue17 ^ 135993877665599L;
      long xorValue18 = xorValue17 ^ 33984568683219L;
      long xorValue10 = xorValue17 ^ 52842433712305L;
      long xorValue11 = xorValue17 ^ 17468952107926L;
      long xorValue12 = xorValue17 ^ 82841260108901L;
      long xorValue13 = xorValue17 ^ 42993533753151L;
      long xorValue14 = xorValue17 ^ 63859795142577L;
      long xorValue15 = xorValue17 ^ 72283150290639L;
      long xorValue16 = xorValue17 ^ 119521544283070L;
      AbstractCheck[] abstractCheckArray = Range.getRangeControlState();

      boolean var10000 = StringUtils.isBlank(var2, xorValue18);
      if (xorValue17 > 0L) {
         if (var10000) {
            throw new NumberFormatException("A blank string is not a valid number");
         }

         var10000 = var2.startsWith("--");
      }

      if (var10000) {
         return null;
      }

      String var72 = var2;
      Object[] objectArray = abstractCheckArray;
      if (!(xorValue17 <= 0L)) {
         var10000 = var2.startsWith("0x");

         if (!(var10000)) {
            var10000 = var2.startsWith("-0x");

            if (!var10000) {
               String var29;
               String var30;

               char var28 = var2.charAt(var2.length() - 1);
               int var32 = var2.indexOf(46);
               int var33 = var2.indexOf(101) + var2.indexOf(69) + 1;
               var73 = var32;
               var88 = -1;
               if (var32 > -1) {
                  var75 = var33;
                  var89 = -1;

                  if (var33 <= -1) {
                     var72 = var2.substring(var32 + 1);
                  } else {
                     var75 = var33;
                     var89 = var32;
                     if (var75 < var89) {
                        throw new NumberFormatException(var2 + " is not a valid number.");
                     }
                     var75 = var33;
                     var89 = var2.length();
                     if (var75 > var89) {
                        throw new NumberFormatException(var2 + " is not a valid number.");
                     }
                     var72 = var2.substring(var32 + 1, var33);
                  }
                  var30 = var72;

                  var29 = var2.substring(0, var32);
               } else {
                  var73 = var33;
                  var88 = -1;

                  if (var73 <= var88) {
                     var72 = var2;
                  } else {
                     var73 = var33;
                     var88 = var2.length();
                     if (var73 > var88) {
                        throw new NumberFormatException(var2 + " is not a valid number.");
                     }
                     var72 = var2.substring(0, var33);
                  }
                  var29 = var72;

                  var30 = null;
               }

               if (!Character.isDigit(var28)) {
                  var77 = var28;
                  var90 = 46;

                  if (var28 != '.') {
                     String var31;
                     if (var33 > -1 && var33 < var2.length() - 1) {
                        var31 = var2.substring(var33 + 1, var2.length() - 1);
                     } else {
                        var31 = null;
                     }

                     String var34 = var2.substring(0, var2.length() - 1);
                     boolean allZeros = isAllZeros(var29, xorValue9);

                     if (allZeros) {
                        allZeros = isAllZeros(var31, xorValue9);
                        if (allZeros) {
                           var79 = 1;
                        } else {
                           var79 = 0;
                        }
                     } else {
                        var79 = 0;
                     }

                     int var35 = var79;

                     switch (var28) {
                        case 'D':
                        case 'd':
                        break;
                        case 'F':
                        case 'f':
                        try {
                           Float var36 = createFloat(var34, xorValue16);
                           int var81 = (var36.isInfinite() ? 1 : 0);

                           if (var81 != 0) {
                              break;
                           }

                           float var93;
                           var81 = (var93 = var36 - 0.0F) == 0.0F ? 0 : (var93 < 0.0F ? -1 : 1);

                           if (var81 != 0) {
                              return var36;
                           }

                           var81 = var35;

                           if ((var81 == 0)) {
                              break;
                           }

                           return var36;
                        } catch (NumberFormatException numberFormatException7) {
                           break;
                        }
                        case 'L':
                        case 'l':
                        {
                           var72 = var30;
                           if (var30 == null) {
                              var72 = var31;
                              if (var72 == null) {
                                 var72 = var34;

                                 if (((var72.charAt(0) == '-' && isDigits(var34.substring(1), xorValue15)) || isDigits(var34, xorValue15))) {
                                    try {
                                       return createLong(xorValue11, var34);
                                    } catch (NumberFormatException numberFormatException10) {
                                       return createBigInteger(var34, xorValue13);
                                    }
                                 }
                              }
                           }
                           StringBuffer stringBuffer = new StringBuffer().append(var2);
                           throw new NumberFormatException(stringBuffer.append(" is not a valid number.").toString());
                        }
                        default:
                        throw new NumberFormatException(var2 + " is not a valid number.");
                     }

                     try {
                        Double var70 = createDouble(xorValue14, var34);
                        int var82 = (var70.isInfinite() ? 1 : 0);

                        if (var82 == 0) {
                           double var94;
                           var82 = (var94 = var70.floatValue() - 0.0) == 0.0 ? 0 : (var94 < 0.0 ? -1 : 1);

                           if (var82 != 0) {
                              return var70;
                           }

                           var82 = var35;

                           if (var82 != 0) {
                              return var70;
                           }
                        }
                     } catch (NumberFormatException numberFormatException8) {
                     }

                     try {
                        return createBigDecimal(xorValue12, var34);
                     } catch (NumberFormatException numberFormatException9) {
                        throw new NumberFormatException(var2 + " is not a valid number.");
                     }
                  }
               }

               var77 = var33;
               var90 = -1;

               String var66;
               if (var77 > var90 && var33 < var2.length() - 1) {
                  var66 = var2.substring(var33 + 1, var2.length());
               } else {
                  var66 = null;
               }

               if (var30 == null) {
                  var72 = var66;
                  objectArray = abstractCheckArray;

                  if (var66 == null) {
                     try {
                        return createInteger(var2, xorValue10);
                     } catch (NumberFormatException numberFormatException11) {
                        try {
                           return createLong(xorValue11, var2);
                        } catch (NumberFormatException numberFormatException12) {
                           return createBigInteger(var2, xorValue13);
                        }
                     }
                  }
               }

               var72 = var29;
               Object[] objectArray2 = new Object[2];
               objectArray = objectArray2;
               objectArray2[1] = new Long(xorValue9);

               objectArray[0] = var72;
               Object[] objectArray3 = objectArray;
               boolean allZeros2 = isAllZeros((String)objectArray3[0], (Long)objectArray3[1]);

               if (allZeros2) {
                  allZeros2 = isAllZeros(var66, xorValue9);
                  if (allZeros2) {
                     var85 = 1;
                  } else {
                     var85 = 0;
                  }
               } else {
                  var85 = 0;
               }

               int var67 = var85;

               try {
                  Float var68 = createFloat(var2, xorValue16);
                  int var86 = (var68.isInfinite() ? 1 : 0);

                  if (var86 == 0) {
                     float var95;
                     var86 = (var95 = var68 - 0.0F) == 0.0F ? 0 : (var95 < 0.0F ? -1 : 1);

                     if (var86 != 0) {
                        return var68;
                     }

                     var86 = var67;

                     if (var86 != 0) {
                        return var68;
                     }
                  }
               } catch (NumberFormatException numberFormatException13) {
               }

               try {
                  Double var69 = createDouble(xorValue14, var2);
                  int var87 = (var69.isInfinite() ? 1 : 0);

                  if (var87 == 0) {
                     double var96;
                     var87 = (var96 = var69 - 0.0) == 0.0 ? 0 : (var96 < 0.0 ? -1 : 1);

                     if (var87 != 0) {
                        return var69;
                     }

                     var87 = var67;

                     if (var87 != 0) {
                        return var69;
                     }
                  }
               } catch (NumberFormatException numberFormatException14) {
               }

               return createBigDecimal(xorValue12, var2);
            }
         }

         var72 = var2;
         Object[] objectArray4 = new Object[2];
         objectArray = objectArray4;
         objectArray4[1] = new Long(xorValue10);
      }

      objectArray[0] = var72;
      Object[] objectArray5 = objectArray;
      return createInteger((String)objectArray5[0], (Long)objectArray5[1]);
   }

   private static boolean isAllZeros(String var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      AbstractCheck[] abstractCheckArray = Range.getRangeControlState();
      if (var0 == null) {
         return true;
      }

      int var10 = var0.length() - 1;

      int var12;
      while (true) {
         if (!(var10 >= 0) && var7 >= 0L) {
            var12 = var0.length();
            break;
         }

         var12 = var0.charAt(var10);
         if (var7 <= 0L) {
            break;
         }

         if (var12 != 48) {
            return false;
         }

         var10--;
      }

      return var12 > 0;
   }

   public static Float createFloat(String var0, long var1) {
      Range.getRangeControlState();
      return var0 == null ? null : Float.valueOf(var0);
   }

   public static Double createDouble(long var0, String var2) {
      Range.getRangeControlState();
      return var2 == null ? null : Double.valueOf(var2);
   }

   public static Integer createInteger(String var0, long var1) {
      Range.getRangeControlState();
      return var0 == null ? null : Integer.decode(var0);
   }

   public static Long createLong(long var0, String var2) {
      Range.getRangeControlState();
      return var2 == null ? null : Long.valueOf(var2);
   }

   public static BigInteger createBigInteger(String var0, long var1) {
      return var0 == null ? null : new BigInteger(var0);
   }

   public static BigDecimal createBigDecimal(long var0, String var2) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue19 = var6 ^ 114760882038945L;
      Range.getRangeControlState();

      if (StringUtils.isBlank(var2, xorValue19)) {
         throw new NumberFormatException("A blank string is not a valid number");
      }

      return new BigDecimal(var2);
   }

   public static long method_0c126507de0a(long var0, long[] longArray) {
      long var7 = var0;

      var7 = a ^ var7;
      AbstractCheck[] abstractCheckArray = Range.getRangeControlState();
      if (longArray == null) {
         throw new IllegalArgumentException("The Array must not be null");
      }

      if (longArray.length == 0) {
         throw new IllegalArgumentException("Array cannot be empty.");
      }

      long var10 = longArray[0];

      for (int var12 = 1; var12 < longArray.length || var7 <= 0L; var12++) {
         long var10000 = longArray[var12];

         if (var10000 < var10) {
            var10 = longArray[var12];
         }
      }

      return var10;
   }

   public static int method_fe328c4aed6b(long var0, int[] intArray) {
      long var6 = var0;

      var6 = a ^ var6;
      AbstractCheck[] abstractCheckArray = Range.getRangeControlState();
      if (intArray == null) {
         throw new IllegalArgumentException("The Array must not be null");
      }

      if (intArray.length == 0) {
         throw new IllegalArgumentException("Array cannot be empty.");
      }

      int var10 = intArray[0];

      for (int var11 = 1; var11 < intArray.length || var6 <= 0L; var11++) {
         int var10000 = intArray[var11];

         if (var10000 < var10) {
            var10 = intArray[var11];
         }
      }

      return var10;
   }

   public static short min(long var0, short[] shortArray) {
      long var6 = var0;

      var6 = a ^ var6;
      AbstractCheck[] abstractCheckArray = Range.getRangeControlState();
      if (shortArray == null) {
         throw new IllegalArgumentException("The Array must not be null");
      }

      if (shortArray.length == 0) {
         throw new IllegalArgumentException("Array cannot be empty.");
      }

      short var10 = shortArray[0];

      for (int var11 = 1; var11 < shortArray.length || var6 <= 0L; var11++) {
         short var10000 = shortArray[var11];

         if (var10000 < var10) {
            var10 = shortArray[var11];
         }
      }

      return var10;
   }

   public static byte method_18351327c5c1(long var0, byte[] byteArray) {
      long var7 = var0;

      var7 = a ^ var7;
      AbstractCheck[] abstractCheckArray = Range.getRangeControlState();
      if (byteArray == null) {
         throw new IllegalArgumentException("The Array must not be null");
      }

      if (byteArray.length == 0) {
         throw new IllegalArgumentException("Array cannot be empty.");
      }

      byte var10 = byteArray[0];

      for (int var11 = 1; var11 < byteArray.length || var7 <= 0L; var11++) {
         byte var10000 = byteArray[var11];

         if (var10000 < var10) {
            var10 = byteArray[var11];
         }
      }

      return var10;
   }

   public static double method_6813e3de49c3(double[] doubleArray, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      Range.getRangeControlState();
      if (doubleArray == null) {
         throw new IllegalArgumentException("The Array must not be null");
      }

      if (doubleArray.length == 0) {
         throw new IllegalArgumentException("Array cannot be empty.");
      }

      double var10 = doubleArray[0];

      for (int var12 = 1; var12 < doubleArray.length || var7 <= 0L; var12++) {
         byte var10000 = (byte)(Double.isNaN(doubleArray[var12]) ? 1 : 0);
         if (var7 >= 0L) {
            if (var10000 != 0) {
               return Double.NaN;
            }

            double var14;
            var10000 = (byte)((var14 = doubleArray[var12] - var10) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1));
         }

         if (var10000 < 0) {
            var10 = doubleArray[var12];
         }
      }

      return var10;
   }

   public static float method_bb25a08d3466(long var0, float[] floatArray) {
      long var7 = var0;

      var7 = a ^ var7;
      Range.getRangeControlState();
      if (floatArray == null) {
         throw new IllegalArgumentException("The Array must not be null");
      }

      if (floatArray.length == 0) {
         throw new IllegalArgumentException("Array cannot be empty.");
      }

      float var10 = floatArray[0];

      for (int var11 = 1; var11 < floatArray.length || var7 <= 0L; var11++) {
         byte var10000 = (byte)(Float.isNaN(floatArray[var11]) ? 1 : 0);
         if (var7 >= 0L) {
            if (var10000 != 0) {
               return Float.NaN;
            }

            float var13;
            var10000 = (byte)((var13 = floatArray[var11] - var10) == 0.0F ? 0 : (var13 < 0.0F ? -1 : 1));
         }

         if (var10000 < 0) {
            var10 = floatArray[var11];
         }
      }

      return var10;
   }

   public static long method_0c471c0d9424(long var0, long[] longArray2) {
      long var7 = var0;

      var7 = a ^ var7;
      AbstractCheck[] abstractCheckArray = Range.getRangeControlState();
      if (longArray2 == null) {
         throw new IllegalArgumentException("The Array must not be null");
      }

      if (longArray2.length == 0) {
         throw new IllegalArgumentException("Array cannot be empty.");
      }

      long var10 = longArray2[0];

      for (int var12 = 1; var12 < longArray2.length || var7 <= 0L; var12++) {
         long var10000 = longArray2[var12];

         if (var10000 > var10) {
            var10 = longArray2[var12];
         }
      }

      return var10;
   }

   public static int max(int[] intArray2, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      AbstractCheck[] abstractCheckArray = Range.getRangeControlState();
      if (intArray2 == null) {
         throw new IllegalArgumentException("The Array must not be null");
      }

      if (intArray2.length == 0) {
         throw new IllegalArgumentException("Array cannot be empty.");
      }

      int var10 = intArray2[0];

      for (int var11 = 1; var11 < intArray2.length || var6 < 0L; var11++) {
         int var10000 = intArray2[var11];

         if (var10000 > var10) {
            var10 = intArray2[var11];
         }
      }

      return var10;
   }

   public static short method_0b99a8926660(short[] shortArray2, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      AbstractCheck[] abstractCheckArray = Range.getRangeControlState();
      if (shortArray2 == null) {
         throw new IllegalArgumentException("The Array must not be null");
      }

      if (shortArray2.length == 0) {
         throw new IllegalArgumentException("Array cannot be empty.");
      }

      short var10 = shortArray2[0];

      for (int var11 = 1; var11 < shortArray2.length || var7 <= 0L; var11++) {
         short var10000 = shortArray2[var11];

         if (var10000 > var10) {
            var10 = shortArray2[var11];
         }
      }

      return var10;
   }

   public static byte method_2d496e8df5f8(long var0, byte[] byteArray2) {
      long var7 = var0;

      var7 = a ^ var7;
      AbstractCheck[] abstractCheckArray = Range.getRangeControlState();
      if (byteArray2 == null) {
         throw new IllegalArgumentException("The Array must not be null");
      }

      if (byteArray2.length == 0) {
         throw new IllegalArgumentException("Array cannot be empty.");
      }

      byte var10 = byteArray2[0];

      for (int var11 = 1; var11 < byteArray2.length || var7 < 0L; var11++) {
         byte var10000 = byteArray2[var11];

         if (var10000 > var10) {
            var10 = byteArray2[var11];
         }
      }

      return var10;
   }

   public static double method_4e7b5a0357c0(long var0, double[] doubleArray2) {
      long var7 = var0;

      var7 = a ^ var7;
      Range.getRangeControlState();
      if (doubleArray2 == null) {
         throw new IllegalArgumentException("The Array must not be null");
      }

      if (doubleArray2.length == 0) {
         throw new IllegalArgumentException("Array cannot be empty.");
      }

      double var10 = doubleArray2[0];

      for (int var12 = 1; var12 < doubleArray2.length || var7 < 0L; var12++) {
         byte var10000 = (byte)(Double.isNaN(doubleArray2[var12]) ? 1 : 0);
         if (var7 > 0L) {
            if (var10000 != 0) {
               return Double.NaN;
            }

            double var14;
            var10000 = (byte)((var14 = doubleArray2[var12] - var10) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1));
         }

         if (var10000 > 0) {
            var10 = doubleArray2[var12];
         }
      }

      return var10;
   }

   public static float max(float[] floatArray2, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      Range.getRangeControlState();
      if (floatArray2 == null) {
         throw new IllegalArgumentException("The Array must not be null");
      }

      if (floatArray2.length == 0) {
         throw new IllegalArgumentException("Array cannot be empty.");
      }

      float var10 = floatArray2[0];

      for (int var11 = 1; var11 < floatArray2.length || var6 < 0L; var11++) {
         byte var10000 = (byte)(Float.isNaN(floatArray2[var11]) ? 1 : 0);
         if (var6 >= 0L) {
            if (var10000 != 0) {
               return Float.NaN;
            }

            float var13;
            var10000 = (byte)((var13 = floatArray2[var11] - var10) == 0.0F ? 0 : (var13 < 0.0F ? -1 : 1));
         }

         if (var10000 > 0) {
            var10 = floatArray2[var11];
         }
      }

      return var10;
   }

   public static long method_caa320aa7ade(long var0, long var2, long var4, long var6) {
      long var11 = var0;

      Range.getRangeControlState();
      if (var2 < var11) {
         var11 = var2;
      }

      if (var4 < var11) {
         var11 = var4;
      }

      return var11;
   }

   public static int method_bdd9fb3f0a0c(int var0, int var1, int var2, long var3) {
      int var11 = var0;

      Range.getRangeControlState();
      if (var1 < var11) {
         var11 = var1;
      }

      if (var2 < var11) {
         var11 = var2;
      }

      return var11;
   }

   public static short method_6685f6357b84(int var0, long var1, int var3, int var4) {
      int var8 = var0;

      Range.getRangeControlState();
      if (var3 < var8) {
         var8 = var3;
      }

      if (var4 < var8) {
         var8 = var4;
      }

      return (short)var8;
   }

   public static byte method_0a45b2ca34b7(int var0, int var1, int var2, long var3) {
      int var12 = var0;

      Range.getRangeControlState();
      if (var1 < var12) {
         var12 = var1;
      }

      if (var2 < var12) {
         var12 = var2;
      }

      return (byte)var12;
   }

   public static double method_5cfcfd3b336e(double var0, double var2, double var4) {
      return Math.min(Math.min(var0, var2), var4);
   }

   public static float method_b3fbf4b54472(float var0, float var1, float var2) {
      return Math.min(Math.min(var0, var1), var2);
   }

   public static long method_d7e32c9a46e7(long var0, long var2, long var4, long var6) {
      long var11 = var0;

      Range.getRangeControlState();
      if (var2 > var11) {
         var11 = var2;
      }

      if (var4 > var11) {
         var11 = var4;
      }

      return var11;
   }

   public static int method_b301803b7660(int var0, int var1, long var2, int var4) {
      int var8 = var0;

      Range.getRangeControlState();
      if (var1 > var8) {
         var8 = var1;
      }

      if (var4 > var8) {
         var8 = var4;
      }

      return var8;
   }

   public static short max(int var0, long var1, int var3, int var4) {
      int var10 = var0;

      Range.getRangeControlState();
      if (var3 > var10) {
         var10 = var3;
      }

      if (var4 > var10) {
         var10 = var4;
      }

      return (short)var10;
   }

   public static byte method_57033de438a0(int var0, int var1, long var2, int var4) {
      int var8 = var0;

      Range.getRangeControlState();
      if (var1 > var8) {
         var8 = var1;
      }

      if (var4 > var8) {
         var8 = var4;
      }

      return (byte)var8;
   }

   public static double method_44f46fd41dae(double var0, double var2, double var4) {
      return Math.max(Math.max(var0, var2), var4);
   }

   public static float method_d58fe7664103(float var0, float var1, float var2) {
      return Math.max(Math.max(var0, var1), var2);
   }

   public static int method_d195f848b52f(long var0, double var2, double var4) {
      long var9 = var0;

      var9 = a ^ var9;
      Range.getRangeControlState();
      if (var2 < var4) {
         return -1;
      }

      double var22;
      int var10000 = (var22 = var2 - var4) == 0.0 ? 0 : (var22 < 0.0 ? -1 : 1);
      if (var9 > 0L) {
         if (var10000 <= 0) {
            long var16 = Double.doubleToLongBits(var2);
            long var18 = Double.doubleToLongBits(var4);
            long var23;
            int var21 = (var23 = var16 - var18) == 0L ? 0 : (var23 < 0L ? -1 : 1);

            if (var21 == 0) {
               return 0;
            }

            long var24;
            var21 = (var24 = var16 - var18) == 0L ? 0 : (var24 < 0L ? -1 : 1);

            if (var21 < 0) {
               return -1;
            }

            return 1;
         }

         var10000 = 1;
      }

      return var10000;
   }

   public static int compare(float var0, float var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      Range.getRangeControlState();
      if (var0 < var1) {
         return -1;
      }

      if (var0 > var1) {
         return 1;
      }

      int var12 = Float.floatToIntBits(var0);
      int var13 = Float.floatToIntBits(var1);

      if (var9 >= 0L && var12 == var13) {
         return 0;
      }

      return var12 < var13 ? -1 : 1;
   }

   public static boolean isDigits(String var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue20 = var6 ^ 97222143407504L;
      Range.getRangeControlState();

      if (StringUtils.isEmpty(xorValue20, var0)) {
         return false;
      }

      for (int var12 = 0; var12 < var0.length(); var12++) {
         if (!Character.isDigit(var0.charAt(var12))) {
            return false;
         }
      }

      return true;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static boolean isNumber(long var0, String var2) {
      char var28;
      int var35;
      char var26;
      int var33;
      int var34;
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue21 = var7 ^ 134757210673481L;
      AbstractCheck[] abstractCheckArray = Range.getRangeControlState();

      if (StringUtils.isEmpty(xorValue21, var2)) {
         return false;
      }

      char[] charArray = var2.toCharArray();
      int length2 = charArray.length;
      byte var14 = 0;
      boolean var15 = false;
      byte var16 = 0;
      byte var17 = 0;
      int var18 = charArray[0] == '-' ? 1 : 0;
      if (length2 > var18 + 1 && charArray[var18] == '0' && charArray[var18 + 1] == 'x') {
         int var23 = var18 + 2;
         if (var7 > 0L) {
            if (var23 == length2) {
               return false;
            }

            if (var23 >= charArray.length && var7 > 0L) {
               return true;
            }
         } else ;

         while (true) {
            char var30 = charArray[var23];
            byte var36 = 48;

            if (var7 >= 0L) {
               if (var30 >= '0') {
                  var30 = charArray[var23];
                  var36 = 57;
                  if (var7 > 0L) {
                     if (var30 > '9') {
                        var30 = charArray[var23];
                        var36 = 97;
                        if (var30 >= var36) {
                           var30 = charArray[var23];
                           if (var30 > 'f' && (charArray[var23] < 'A' || charArray[var23] > 'F')) {
                              break;
                           }
                        } else {
                           if (charArray[var23] < 'A' || charArray[var23] > 'F') {
                              break;
                           }
                        }
                     }
                  } else {
                     if (var30 >= var36) {
                        var30 = charArray[var23];
                        if (var30 > 'f' && (charArray[var23] < 'A' || charArray[var23] > 'F')) {
                           break;
                        }
                     } else {
                        if (charArray[var23] < 'A' || charArray[var23] > 'F') {
                           break;
                        }
                     }
                  }
               } else {
                  var30 = charArray[var23];
                  var36 = 97;
                  if (var30 >= var36) {
                     var30 = charArray[var23];
                     if (var30 > 'f' && (charArray[var23] < 'A' || charArray[var23] > 'F')) {
                        break;
                     }
                  } else {
                     if (charArray[var23] < 'A' || charArray[var23] > 'F') {
                        break;
                     }
                  }
               }
            } else {
               if (var30 >= var36) {
                  var30 = charArray[var23];
                  if (var30 < 'f' || charArray[var23] > 'F') {
                     break;
                  }
               } else {
                  if (charArray[var23] < 'A' || charArray[var23] > 'F') {
                     break;
                  }
               }
            }
            var23++;

            if (var23 >= charArray.length && var7 > 0L) {
               return true;
            }
         }

         return false;
      }

      length2--;
      int var19 = var18;

      int var29;
      while (true) {
         int var10001;
         if (var19 >= length2) {
            var29 = var19;
            var10001 = length2 + 1;
            if (!(var7 < 0L)) {
               if ((!(var19 >= var10001) && var16 != 0)) {
                  var29 = var17;
                  if (!(var7 <= 0L)) { if (var17 == 0) {
                        var29 = charArray[var19];
                        var10001 = 48;
                        if (var29 >= var10001) {
                           var28 = charArray[var19];
                           var35 = 57;

                           if (var28 <= '9') {
                              var17 = 1;
                              var16 = 0;
                           } else {
                              var28 = charArray[var19];
                              var35 = 46;

                              if (var28 == var35) {
                                 if (var15 || var14 != 0) {
                                    return false;
                                 }
                                 var15 = true;
                              } else {
                                 var28 = charArray[var19];
                                 var35 = 101;

                                 if (var28 != var35) {
                                    var28 = charArray[var19];
                                    var35 = 69;

                                    if (var28 != var35) {
                                       var28 = charArray[var19];
                                       var35 = 43;
                                       if (var28 != var35) {
                                          var29 = charArray[var19];

                                          if (var29 != 45) {
                                             var29 = 0;
                                             break;
                                          }
                                       }
                                       var28 = (char)var16;
                                       if (var28 == 0) {
                                          return false;
                                       }
                                       var16 = 0;
                                       var17 = 0;
                                    } else {
                                       var28 = (char)var14;
                                       if (var28 != 0) {
                                          return false;
                                       }
                                       var28 = (char)var17;
                                       if (var28 == 0) {
                                          return false;
                                       }
                                       var14 = 1;
                                       var16 = 1;
                                    }
                                 } else {
                                    var28 = (char)var14;

                                    if (var28 != 0) {
                                       return false;
                                    }

                                    var28 = (char)var17;

                                    if (var28 == 0) {
                                       return false;
                                    }
                                    var14 = 1;
                                    var16 = 1;
                                 }
                              }
                           }
                        } else {
                           var28 = charArray[var19];
                           var35 = 46;

                           if (var28 == var35) {
                              if (var15 || var14 != 0) {
                                 return false;
                              }
                              var15 = true;
                           } else {
                              var28 = charArray[var19];
                              var35 = 101;

                              if (var28 != var35) {
                                 var28 = charArray[var19];
                                 var35 = 69;

                                 if (var28 != var35) {
                                    var28 = charArray[var19];
                                    var35 = 43;
                                    if (var28 != var35) {
                                       var29 = charArray[var19];

                                       if (var29 != 45) {
                                          var29 = 0;
                                          break;
                                       }
                                    }
                                    var28 = (char)var16;
                                    if (var28 == 0) {
                                       return false;
                                    }
                                    var16 = 0;
                                    var17 = 0;
                                 } else {
                                    var28 = (char)var14;
                                    if (var28 != 0) {
                                       return false;
                                    }
                                    var28 = (char)var17;
                                    if (var28 == 0) {
                                       return false;
                                    }
                                    var14 = 1;
                                    var16 = 1;
                                 }
                              } else {
                                 var28 = (char)var14;

                                 if (var28 != 0) {
                                    return false;
                                 }

                                 var28 = (char)var17;

                                 if (var28 == 0) {
                                    return false;
                                 }
                                 var14 = 1;
                                 var16 = 1;
                              }
                           }
                        }

                        var19++;
                        continue;
                     }

                     var29 = var19;
                  }
               } else {
                  if (var7 > 0L) {
                     var29 = var19;
                  } else {
                     var28 = (char)var14;

                     if (var28 == 0) {
                        return false;
                     }
                     var14 = 1;
                     var16 = 1;

                     var19++;
                     continue;
                  }
               }
            } else {
               if (var29 >= var10001) {
                  var28 = charArray[var19];
                  var35 = 57;
                  if (var28 == var35) {
                     if (var15) {
                        return false;
                     }

                     continue;
                  }
                  var28 = charArray[var19];
                  if (var28 == 0) {
                     return false;
                  }
                  var14 = 1;
                  var16 = 1;
               } else {
                  var28 = charArray[var19];
                  var35 = 46;
                  if (var28 != var35) {
                     var29 = charArray[var19];

                     break;
                  }
                  var28 = (char)var16;
                  if (var28 == 0) {
                     return false;
                  }
                  var16 = 0;
                  var17 = 0;
               }
               continue;
            }
         } else {
            var29 = charArray[var19];
            var10001 = 48;

            if (var29 >= var10001) {
               var28 = charArray[var19];
               var35 = 57;
               if (!(var7 < 0L)) {
                  if (var28 <= '9') {
                     var17 = 1;
                     var16 = 0;
                     if (var7 <= 0L) {
                        continue;
                     }
                  } else {
                     var28 = charArray[var19];
                     var35 = 46;
                     if (!(var7 <= 0L)) {
                        if (var28 == var35) {
                           if (var15 || var14 != 0) {
                              return false;
                           }
                           var15 = true;
                        } else {
                           var28 = charArray[var19];
                           var35 = 101;

                           if (var28 != var35) {
                              var28 = charArray[var19];
                              var35 = 69;

                              if (var28 != var35) {
                                 var28 = charArray[var19];
                                 var35 = 43;
                                 if (var28 != var35) {
                                    var29 = charArray[var19];

                                    if (var29 != 45) {
                                       var29 = 0;
                                       break;
                                    }
                                 }
                                 var28 = (char)var16;
                                 if (var28 == 0) {
                                    return false;
                                 }
                                 var16 = 0;
                                 var17 = 0;
                              } else {
                                 var28 = (char)var14;
                                 if (var28 != 0) {
                                    return false;
                                 }
                                 var28 = (char)var17;
                                 if (var28 == 0) {
                                    return false;
                                 }
                                 var14 = 1;
                                 var16 = 1;
                              }
                           } else {
                              var28 = (char)var14;

                              if (var28 != 0) {
                                 return false;
                              }

                              var28 = (char)var17;

                              if (var28 == 0) {
                                 return false;
                              }
                              var14 = 1;
                              var16 = 1;
                           }
                        }
                     } else {
                        if (var28 != var35) {
                           var29 = charArray[var19];

                           break;
                        }
                        var28 = (char)var16;

                        if (var28 == 0) {
                           return false;
                        }
                        var16 = 0;
                        var17 = 0;

                        continue;
                     }
                  }
               } else {
                  if (var28 == var35) {
                     if (var15) {
                        return false;
                     }

                     continue;
                  }
                  var28 = charArray[var19];

                  if (var28 == 0) {
                     return false;
                  }
                  var14 = 1;
                  var16 = 1;

                  continue;
               }
            } else {
               var28 = charArray[var19];
               var35 = 46;
               if (!(var7 <= 0L)) {
                  if (var28 == var35) {
                     if (var15 || var14 != 0) {
                        return false;
                     }
                     var15 = true;
                  } else {
                     var28 = charArray[var19];
                     var35 = 101;

                     if (var28 != var35) {
                        var28 = charArray[var19];
                        var35 = 69;

                        if (var28 != var35) {
                           var28 = charArray[var19];
                           var35 = 43;
                           if (var28 != var35) {
                              var29 = charArray[var19];

                              if (var29 != 45) {
                                 var29 = 0;
                                 break;
                              }
                           }
                           var28 = (char)var16;
                           if (var28 == 0) {
                              return false;
                           }
                           var16 = 0;
                           var17 = 0;
                        } else {
                           var28 = (char)var14;
                           if (var28 != 0) {
                              return false;
                           }
                           var28 = (char)var17;
                           if (var28 == 0) {
                              return false;
                           }
                           var14 = 1;
                           var16 = 1;
                        }
                     } else {
                        var28 = (char)var14;

                        if (var28 != 0) {
                           return false;
                        }

                        var28 = (char)var17;

                        if (var28 == 0) {
                           return false;
                        }
                        var14 = 1;
                        var16 = 1;
                     }
                  }
               } else {
                  if (var28 != var35) {
                     var29 = charArray[var19];

                     break;
                  }
                  var28 = (char)var16;

                  if (var28 == 0) {
                     return false;
                  }
                  var16 = 0;
                  var17 = 0;

                  continue;
               }
            }

            var19++;
            continue;
         }

         int var32;

         if (var7 > 0L) {
            var32 = charArray.length;
            if (var29 < var32) {
               var29 = charArray[var19];
               var32 = 48;
            } else {
               var29 = var16;

               if (var29 != 0) {
                  return false;
               }

               var29 = var17;

               return var29 != 0;
            }
         } else {
            if (var7 >= 0L) {
               if (var29 != 0) {
                  return false;
               }

               var29 = var17;
            }
            return var29 != 0;
         }

         if (var29 >= var32) {
            var26 = charArray[var19];
            var33 = 57;

            if (var26 <= '9') {
               return true;
            }
         }

         var26 = charArray[var19];
         var33 = 101;

         if (var26 == var33) {
            return false;
         }

         var26 = charArray[var19];
         var33 = 69;

         if (var26 == var33) {
            return false;
         }

         var26 = charArray[var19];

         var33 = 46;

         if (var26 == var33) {
            if (!var15 && var14 == 0) {
               return ((var17 & 1) != 0);
            }

            return false;
         }

         var26 = (char)var16;

         if (var26 == 0) {
            if (charArray[var19] == 'd' || charArray[var19] == 'D' || charArray[var19] == 'f') {
               return ((var17 & 1) != 0);
            }

            var26 = charArray[var19];
            var34 = 70;

            if (var26 == 'F') {
               return ((var17 & 1) != 0);
            }
         }

         var26 = charArray[var19];

         var34 = 108;

         if (var26 != var34 && charArray[var19] != 'L') {
            return false;
         }

         var26 = (char)var17;

         if (var26 == 0) {
            return false;
         }

         var26 = (char)var14;

         return var26 == 0;
      }

      return ((var29 & 1) != 0);
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
