package org.apache.commons.lang;

import java.math.BigDecimal;
import java.math.BigInteger;

/** @deprecated */
public final class NumberUtils {
   private static final long a = 53871566946090L;

   public static int method_2b42622f4f73(String var0) {
      return stringToInt(var0, 0);
   }

   public static int stringToInt(String var0, int var1) {
      try {
         return Integer.parseInt(var0);
      } catch (NumberFormatException numberFormatException) {
         return var1;
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static Number createNumber(int var0, int var1, String var2, int var3) {
      boolean var62;

      java.lang.String var65;
      int var74;
      java.lang.String var77;
      java.lang.String var68;
      int var70;

      long xorValue = ((long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long xorValue2 = xorValue ^ 35625913921758L;
      long xorValue3 = xorValue ^ 110774516818052L;
      byte var17 = 102;
      if (var2 == null) {
         return null;
      }

      int var10000 = var2.length();
      byte var10001 = var17;
      if (var3 < 0) {
         if (var10000 == 0) {
            throw new NumberFormatException("\"\" is not a valid number.");
         }

         var10000 = var2.length();
         var10001 = var17;
      }

      if (var1 > 0) {
         var10001 = 1;
      }

      {
         if (var10000 == var10001) {
            var62 = Character.isDigit(var2.charAt(0));
            if (!(var1 <= 0)) {
               if (!var62) {
                  throw new NumberFormatException(var2 + " is not a valid number.");
               }
               var62 = var2.startsWith("--");
               if (!(var3 >= 0)) {
                  if (var62) {
                     return null;
                  }
                  var10001 = var17;

                  var62 = var2.startsWith("0x");
               }
            } else {
               if (var62) {
                  return null;
               }
               var10001 = var17;
               if (var1 < 0) {
                  Object[] objectArray2 = new Object[var10001];
                  objectArray2[0] = var2;
                  return createInteger((String)objectArray2[0]);
               }
               var62 = var2.startsWith("0x");
            }
         } else {
            var62 = var2.startsWith("--");
            if (!(var3 >= 0)) {
               if (var62) {
                  return null;
               }
               var10001 = var17;
               if (var1 < 0) {
                  Object[] objectArray2 = new Object[var10001];
                  objectArray2[0] = var2;
                  return createInteger((String)objectArray2[0]);
               }
               var62 = var2.startsWith("0x");
            }
         }

         if (var3 <= 0) {
            if (var62) {
               var10001 = 1;
               Object[] objectArray2Continuation1 = new Object[var10001];
               objectArray2Continuation1[0] = var2;
               return createInteger((String)objectArray2Continuation1[0]);
            }

            var62 = var2.startsWith("-0x");
         }

         if (!var62) {
            String var19;
            String var20;

            char var18 = var2.charAt(var2.length() - 1);
            int var22 = var2.indexOf(46);
            int var23 = var2.indexOf(101) + var2.indexOf(69) + 1;
            if (var22 > -1) {
               int var64 = var23;
               int var81 = -1;

               if (var3 <= 0) {
                  if (var23 <= -1) {
                     var65 = var2.substring(var22 + 1);
                  } else {
                     var64 = var23;
                     var81 = var22;
                     if (var64 < var81) {
                        throw new NumberFormatException(var2 + " is not a valid number.");
                     }
                     var65 = var2.substring(var22 + 1, var23);
                  }
               } else {
                  if (var64 < var81) {
                     throw new NumberFormatException(var2 + " is not a valid number.");
                  }
                  var65 = var2.substring(var22 + 1, var23);
               }
               var20 = var65;

               var19 = var2.substring(0, var22);
               var10000 = var17;
               if (!(var0 <= 0)) {
                  var10000 = (Character.isDigit(var18) ? 1 : 0);
               }
            } else {
               String var67;

               if (var23 > -1) {
                  var67 = var2.substring(0, var23);
               } else {
                  var67 = var2;
               }
               var19 = var67;

               var20 = null;

               var10000 = (Character.isDigit(var18) ? 1 : 0);
            }

            byte var82 = var17;
            if (var0 >= 0) {
               if (var10000 == 0) {
                  String var55;
                  if (var23 > -1 && var23 < var2.length() - 1) {
                     var55 = var2.substring(var23 + 1, var2.length() - 1);
                  } else {
                     var55 = null;
                  }

                  String var56 = var2.substring(0, var2.length() - 1);
                  boolean allZeros = isAllZeros(xorValue3, var19);
                  if (var1 > 0) {
                     if (allZeros) {
                        allZeros = isAllZeros(xorValue3, var55);
                        if (allZeros) {
                           var74 = 1;
                        } else {
                           var74 = 0;
                        }
                     } else {
                        var74 = 0;
                     }
                  } else {
                     if (allZeros) {
                        var74 = 1;
                     } else {
                        var74 = 0;
                     }
                  }

                  int var58 = var74;

                  switch (var18) {
                     case 'D':
                     case 'd':
                     break;
                     case 'F':
                     case 'f':
                     try {
                        Float var26 = createFloat(var56);
                        int var78 = (var26.isInfinite() ? 1 : 0);
                        if (var1 > 0) {
                           if (var78 != 0) {
                              break;
                           }

                           float var88;
                           var78 = (var88 = var26 - 0.0F) == 0.0F ? 0 : (var88 < 0.0F ? -1 : 1);
                        }

                        if (var3 <= 0) {
                           if (var78 != 0) {
                              return var26;
                           }

                           var78 = var58;
                        }

                        if ((var78 == 0)) {
                           break;
                        }

                        return var26;
                     } catch (NumberFormatException numberFormatException2) {
                        break;
                     }
                     case 'L':
                     case 'l':
                     {
                        String var75Continuation1 = var20;
                        byte var83Continuation2 = var17;
                        if (var1 > 0) {
                           if (var20 == null) {
                              var75Continuation1 = var55;
                              var83Continuation2 = var17;
                              if (var75Continuation1 == null) {
                                 var75Continuation1 = var56;
                                 var83Continuation2 = 0;
                                 char var76Continuation3 = var75Continuation1.charAt(var83Continuation2);
                                 byte var84Continuation4 = var17;
                                 if (var3 <= 0) {
                                    var84Continuation4 = 45;
                                 }
                                 if (var76Continuation3 != var84Continuation4 || !(isDigits(var56.substring(1), xorValue2))) {
                                    var77 = var56;
                                    var10001 = var17;

                                    if (isDigits(var56, xorValue2)) {
                                       try {
                                          var77 = var56;
                                          var10001 = 1;
                                       } catch (NumberFormatException numberFormatException5Continuation5) {
                                          return createBigInteger(var56);
                                       }
                                       try {
                                          Object[] objectArrayContinuation6 = new Object[var10001];
                                          objectArrayContinuation6[0] = var77;

                                          return createLong((String)objectArrayContinuation6[0]);
                                       } catch (NumberFormatException numberFormatException6Continuation7) {
                                          return createBigInteger(var56);
                                       }
                                    }
                                 } else {
                                    try {
                                       var77 = var56;
                                       var10001 = 1;
                                    } catch (NumberFormatException numberFormatException5Continuation10) {
                                       return createBigInteger(var56);
                                    }

                                    try {
                                       Object[] objectArrayContinuation11 = new Object[var10001];
                                       objectArrayContinuation11[0] = var77;

                                       return createLong((String)objectArrayContinuation11[0]);
                                    } catch (NumberFormatException numberFormatException6Continuation12) {
                                       return createBigInteger(var56);
                                    }
                                 }
                              }
                           }
                        } else {
                           if (var75Continuation1 == null) {
                              var75Continuation1 = var56;
                              var83Continuation2 = 0;
                              char var76Continuation13 = var75Continuation1.charAt(var83Continuation2);
                              byte var84Continuation14 = var17;
                              if (var3 <= 0) {
                                 var84Continuation14 = 45;
                              }
                              if (var76Continuation13 != var84Continuation14 || !(isDigits(var56.substring(1), xorValue2))) {
                                 var77 = var56;
                                 var10001 = var17;

                                 try {
                                    Object[] objectArrayContinuation18 = new Object[var10001];
                                    objectArrayContinuation18[0] = var77;

                                    return createLong((String)objectArrayContinuation18[0]);
                                 } catch (NumberFormatException numberFormatException6Continuation19) {
                                    return createBigInteger(var56);
                                 }
                              } else {
                                 try {
                                    var77 = var56;
                                    var10001 = 1;
                                 } catch (NumberFormatException numberFormatException5Continuation20) {
                                    return createBigInteger(var56);
                                 }

                                 try {
                                    Object[] objectArrayContinuation21 = new Object[var10001];
                                    objectArrayContinuation21[0] = var77;

                                    return createLong((String)objectArrayContinuation21[0]);
                                 } catch (NumberFormatException numberFormatException6Continuation22) {
                                    return createBigInteger(var56);
                                 }
                              }
                           }
                        }

                        StringBuffer stringBufferContinuation23 = new StringBuffer().append(var2);
                        throw new NumberFormatException(stringBufferContinuation23.append(" is not a valid number.").toString());
                     }
                     default:
                     throw new NumberFormatException(var2 + " is not a valid number.");
                  }

                  try {
                     Double var59 = createDouble(var56);
                     int var79 = (var59.isInfinite() ? 1 : 0);

                     if (var79 == 0) {
                        double var89;
                        var79 = (var89 = var59.floatValue() - 0.0) == 0.0 ? 0 : (var89 < 0.0 ? -1 : 1);
                        if (var1 >= 0) {
                           if (var79 != 0) {
                              return var59;
                           }

                           var79 = var58;
                        }
                        if (var79 != 0) {
                           return var59;
                        }
                     }
                  } catch (NumberFormatException numberFormatException3) {
                  }

                  try {
                     return createBigDecimal(var56);
                  } catch (NumberFormatException numberFormatException4) {
                     throw new NumberFormatException(var2 + " is not a valid number.");
                  }
               }

               var10000 = var23;
               var82 = -1;
            }

            String var21;
            if (var10000 > var82 && var23 < var2.length() - 1) {
               var21 = var2.substring(var23 + 1, var2.length());
            } else {
               var21 = null;
            }

            if (var20 == null) {
               var68 = var21;
               if (!(var3 >= 0)) {
                  if (var21 == null) {
                     try {
                        return createInteger(var2);
                     } catch (NumberFormatException numberFormatException7) {
                        try {
                           return createLong(var2);
                        } catch (NumberFormatException numberFormatException8) {
                           return createBigInteger(var2);
                        }
                     }
                  }
                  var68 = var19;
               }
            } else {
               var68 = var19;
            }

            boolean allZeros2 = isAllZeros(xorValue3, var68);
            if (var3 <= 0) {
               if (allZeros2) {
                  allZeros2 = isAllZeros(xorValue3, var21);
                  if (allZeros2) {
                     var70 = 1;
                  } else {
                     var70 = 0;
                  }
               } else {
                  var70 = 0;
               }
            } else {
               if (allZeros2) {
                  var70 = 1;
               } else {
                  var70 = 0;
               }
            }

            int var24 = var70;

            try {
               Float var25 = createFloat(var2);
               int var71 = (var25.isInfinite() ? 1 : 0);
               if (var0 < 0) {
                  if (var3 <= 0) {
                     if (var71 != 0) {
                        return var25;
                     }

                     var71 = var24;
                  }
                  if (var71 != 0) {
                     return var25;
                  }
               } else { if (var71 == 0) {
                     float var90;
                     var71 = (var90 = var25 - 0.0F) == 0.0F ? 0 : (var90 < 0.0F ? -1 : 1);
                     if (var3 <= 0) {
                        if (var71 != 0) {
                           return var25;
                        }

                        var71 = var24;
                     }
                     if (var71 != 0) {
                        return var25;
                     }
                  } }
            } catch (NumberFormatException numberFormatException9) {
            }

            try {
               Double var57 = createDouble(var2);
               int var72 = (var57.isInfinite() ? 1 : 0);
               if (var3 >= 0) {
                  if (var1 > 0) {
                     if (var72 != 0) {
                        return var57;
                     }

                     var72 = var24;
                  }
                  if (var72 != 0) {
                     return var57;
                  }
               } else { if (var72 == 0) {
                     double var91;
                     var72 = (var91 = var57 - 0.0) == 0.0 ? 0 : (var91 < 0.0 ? -1 : 1);
                     if (var1 > 0) {
                        if (var72 != 0) {
                           return var57;
                        }

                        var72 = var24;
                     }
                     if (var72 != 0) {
                        return var57;
                     }
                  } }
            } catch (NumberFormatException numberFormatException10) {
            }

            return createBigDecimal(var2);
         }

         var10001 = 1;
      }

      Object[] objectArray2 = new Object[var10001];
      objectArray2[0] = var2;

      return createInteger((String)objectArray2[0]);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private static boolean isAllZeros(long var0, String var2) {
      long var7 = var0;

      var7 = a ^ var7;
      byte var9 = 102;
      if (var2 == null) {
         return true;
      }

      int var10 = var2.length() - 1;

      int var13;
      while (true) {
         boolean advanceEntryIteration = false;

         if (!(var10 >= 0) && var7 >= 0L) {
            var13 = var2.length();
            break;
         }

         do {
            char var12 = var2.charAt(var10);
            if (var7 < 0L) {
               return var12 > 0;
            }

            if (var7 > 0L) {
               if (var12 != '0') {
                  return false;
               }

               var10--;
               var12 = (char)var9;
            }

            if (var12 != 0) { advanceEntryIteration = true; break; }
         } while (var7 < 0L);
         if (advanceEntryIteration) { continue; }

         var13 = var2.length();
         break;
      }

      return var13 > 0;
   }

   public static Float createFloat(String var0) {
      return Float.valueOf(var0);
   }

   public static Double createDouble(String var0) {
      return Double.valueOf(var0);
   }

   public static Integer createInteger(String var0) {
      return Integer.decode(var0);
   }

   public static Long createLong(String var0) {
      return Long.valueOf(var0);
   }

   public static BigInteger createBigInteger(String var0) {
      return new BigInteger(var0);
   }

   public static BigDecimal createBigDecimal(String var0) {
      return new BigDecimal(var0);
   }

   public static long method_b2ea30dc56dc(long var0, long var2, long var4, long var6) {
      long var11 = var0;

      if (var2 < var11) {
         var11 = var2;
      }

      if (var4 < var11) {
         var11 = var4;
      }

      return var11;
   }

   public static int minimum(int var0, long var1, int var3, int var4) {
      int var10 = var0;
      long var11 = var1;

      var11 = a ^ var11;
      byte var13 = 0;
      if (var3 < var10) {
         var10 = var3;
      }

      int var10001 = var13;
      if (var11 >= 0L) {
         var10001 = var10;
      }

      if (var4 < var10001) {
         var10 = var4;
      }

      return var10;
   }

   public static long maximum(long var0, long var2, long var4, long var6) {
      long var11 = var0;

      if (var2 > var11) {
         var11 = var2;
      }

      if (var4 > var11) {
         var11 = var4;
      }

      return var11;
   }

   public static int method_d195f848b52f(int var0, int var1, int var2, long var3) {
      int var8 = var0;

      long var9 = var3;
      var9 = a ^ var9;
      byte var13 = 102;
      if (var1 > var8) {
         var8 = var1;
      }

      int var10001 = var13;
      if (var9 >= 0L) {
         var10001 = var8;
      }

      if (var2 > var10001) {
         var8 = var2;
      }

      return var8;
   }

   public static int method_b70c74d6b0b9(double var0, long var2, double var4) {
      long var11 = var2;

      var11 = a ^ var11;

      if (var0 < var4) {
         return -1;
      }

      double var22;
      int var10000 = (var22 = var0 - var4) == 0.0 ? 0 : (var22 < 0.0 ? -1 : 1);
      if (var11 >= 0L) {
         if (var10000 <= 0) {
            long var16 = Double.doubleToLongBits(var0);
            long var18 = Double.doubleToLongBits(var4);
            long var23;
            int var21 = (var23 = var16 - var18) == 0L ? 0 : (var23 < 0L ? -1 : 1);
            if (var11 > 0L) {
               if (var21 == 0) {
                  return 0;
               }

               long var24;
               var21 = (var24 = var16 - var18) == 0L ? 0 : (var24 < 0L ? -1 : 1);
            }

            if (var21 < 0) {
               return -1;
            }

            return 1;
         }

         var10000 = 1;
      }

      return var10000;
   }

   public static int compare(float var0, long var1, float var3) {
      long var9 = var1;

      var9 = a ^ var9;
      byte var11 = 0;
      if (var0 < var3) {
         return -1;
      }

      if (var0 > var3) {
         return 1;
      }

      int var12 = Float.floatToIntBits(var0);
      int var13 = Float.floatToIntBits(var3);

      int var10001 = var13;
      if (var9 >= 0L) {
         if (var12 == var13) {
            return 0;
         }

         var10001 = var11;
         if (var9 > 0L) {
            var10001 = var13;
         }
      }

      return var12 < var10001 ? -1 : 1;
   }

   public static boolean isDigits(String var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;

      if (var0 != null && var0.length() != 0) {
         for (int var10 = 0; var10 < var0.length() || var6 < 0L; var10++) {
            boolean digit = Character.isDigit(var0.charAt(var10));

            if (!digit) {
               return false;
            }
         }

         return true;
      }

      return false;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Irreducible bytecode has more than 5 nodes in sequence and was not entirely decomposed
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean isNumber(long var0, String var2) {
      int var39;
      char var26 = 0;
      int var37;
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue4 = var6 ^ 24469093366903L;
      byte var11 = 0;

      if (StringUtils.isEmpty(xorValue4, var2)) {
         return false;
      }

      char[] charArray = var2.toCharArray();
      int length2 = charArray.length;
      byte var14 = 0;
      boolean var15 = false;
      byte var16 = 0;
      byte var17 = 0;
      int var10000 = charArray[0];
      int var10001 = var11;
      if (var6 > 0L) {
         var10001 = 45;
      }

      int var18 = var10000 == var10001 ? 1 : 0;
      int var35 = var11;
      if (var6 > 0L) {
         var35 = var18 + 1;
      }

      { if (length2 > var35 && charArray[var18] == '0' && charArray[var18 + 1] == 'x') {
            int var23 = var18 + 2;
            int var33 = var23;
            int var40 = length2;
            if (var6 > 0L) {
               if (var23 == length2) {
                  return false;
               }

               var33 = var23;
               var40 = charArray.length;
            }

            while (true) {
               if (var6 >= 0L) {
                  if (var33 >= var40 && var6 > 0L) {
                     var33 = 1;
                     break;
                  }
                  var33 = charArray[var23];
               } else if (var40 != 0) {
                  break;
               }

               while (true) {
                  byte var41 = 48;
                  if (var6 >= 0L) {
                     if (var33 >= 48) {
                        var33 = charArray[var23];
                        var41 = 57;
                        if (var33 <= 57) {
                           var23++;

                           break;
                        }
                     }
                     var33 = charArray[var23];
                     var41 = 97;
                  }

                  if (var33 >= var41) {
                     var10000 = charArray[var23];
                     var10001 = (byte)102;
                     if (var6 >= 0L) {
                        if (var10000 <= 'f') {
                           var23++;

                           break;
                        }

                        var10000 = charArray[var23];
                        var10001 = (byte)65;
                     }
                  } else {
                     var10000 = charArray[var23];
                     var10001 = (byte)65;
                  }

                  if (var6 >= 0L) {
                     if (var10000 < var10001) {
                        return false;
                     }

                     var10000 = charArray[var23];
                  } else if (var10001 != 0) {
                     return ((var10000 & 1) != 0);
                  }

                  if (var6 >= 0L) {
                     if (var10000 > 'F') {
                        return false;
                     }

                     var23++;

                     break;
                  }
                  if (var10000 == 0) {
                     break;
                  }

                  var33 = charArray[var23];
               }

               var33 = var23;
               var40 = charArray.length;
            }

            return ((var33 & 1) != 0);
         }
         {
            length2--;
            int var19 = var18;

            while (true) {
               boolean stopEntry = false;

               {
                  while (true) {
                     if (var19 >= length2) {
                        var10000 = var19;
                        var10001 = length2 + 1;
                        if (var6 > 0L) {
                           if (var19 >= var10001) {
                              var10000 = var19;
                              stopEntry = true; break;
                           }

                           if (var16 == 0) {
                              var10000 = var19;
                              stopEntry = true; break;
                           }

                           var10000 = var17;

                           if (var17 != 0) {
                              var10000 = var19;
                              stopEntry = true; break;
                           }

                           var10000 = charArray[var19];
                           var10001 = 48;
                        }
                     } else {
                        var10000 = charArray[var19];
                        var10001 = 48;
                     }

                     {
                        if (var10000 >= var10001) {
                           var26 = charArray[var19];
                           var37 = 57;
                           if (!(var6 < 0L)) {
                              if (var26 <= '9') {
                                 var17 = 1;
                                 var16 = 0;

                                 var19++;

                                 continue;
                              }
                              var26 = charArray[var19];
                              var37 = 46;
                              if (!(var6 <= 0L)) {
                                 if (var26 == var37) {
                                    if (var15) {
                                       return false;
                                    }

                                    byte var27 = var14;

                                    if (var14 != 0) {
                                       return false;
                                    }

                                    var15 = true;
                                    var27 = var11;

                                    var19++;

                                    continue;
                                 }
                                 var26 = charArray[var19];

                                 var37 = 101;
                              }
                           } else {
                              if (var26 == var37) {
                                 if (var15) {
                                    return false;
                                 }

                                 byte var27 = var14;

                                 if (var27 == 0) {
                                    continue;
                                 }

                                 var26 = (char)var14;
                                 break;
                              }
                              var26 = charArray[var19];

                              break;
                           }
                        } else {
                           var26 = charArray[var19];
                           var37 = 46;
                           if (!(var6 <= 0L)) {
                              if (var26 == var37) {
                                 if (var15) {
                                    return false;
                                 }

                                 byte var27 = var14;

                                 if (var14 != 0) {
                                    return false;
                                 }

                                 var15 = true;
                                 var27 = var11;

                                 var19++;

                                 continue;
                              }
                              var26 = charArray[var19];

                              var37 = 101;
                           }
                        }
                     }

                     if (var6 >= 0L) {
                        if (var26 == var37) {
                           var26 = (char)var14;
                           break;
                        }

                        var26 = charArray[var19];
                        var37 = 69;
                     }

                     if (var6 < 0L) {
                        if (var37 != 0 || var6 < 0L) {
                           return ((var26 & 1) != 0);
                        }
                        if (var26 != '-') {
                           return false;
                        }
                        byte var29 = var16;
                        if (var29 == 0) {
                           continue;
                        }
                     } else { if (var26 != var37) {
                           char var43 = charArray[var19];
                           if (var43 != '+') {
                              var43 = charArray[var19];

                              if (var43 != '-') {
                                 return false;
                              }
                           }
                           byte var28 = var16;
                           if (var6 > 0L) {
                              if (var16 == 0) {
                                 return false;
                              }

                              var16 = 0;
                              var17 = 0;
                              var28 = var11;
                           }
                           if (var6 > 0L) {
                              if (var28 != 0) {
                                 return false;
                              }

                              var19++;

                              continue;
                           }
                           if (var28 == 0) {
                              continue;
                           }
                        } }
                     var26 = (char)var14;

                     break;
                  }
                  if (stopEntry) { break; }
               }

               while (true) {
                  byte var30;

                  if (var6 > 0L) {
                     if (var26 != 0) {
                        return false;
                     }
                     var30 = var17;
                     if (var17 == 0) {
                        return false;
                     }
                  } else {
                     if (var26 == 0) {
                        return false;
                     }
                  }
                  var14 = 1;
                  var16 = 1;
                  var30 = var11;

                  if (var6 > 0L) {
                     var19++;
                  }
                  break;
               }
            }

            if (var6 >= 0L) {
               var10001 = charArray.length;
               if (!(var6 <= 0L)) {
                  if (var10000 < var10001) {
                     var10000 = charArray[var19];
                     var10001 = 48;
                  } else {
                     var10000 = var16;

                     if (var10000 != 0) {
                        return false;
                     }

                     var10000 = var17;

                     return var10000 != 0;
                  }
               }
            } else {
               return var10000 != 0;
            }

            if (var6 > 0L) {
               if (var10000 >= var10001) {
                  var10000 = charArray[var19];
                  var10001 = 57;

                  if (var10000 <= 57) {
                     return true;
                  }
               }

               var10000 = charArray[var19];
               var10001 = var11;
            }

            if (var6 > 0L) {
               if (var10001 != 0) {
                  return ((var10000 & 1) != 0);
               }

               var10001 = 101;
            }

            if (var6 > 0L) {
               if (var10000 == var10001) {
                  return false;
               }

               var10000 = charArray[var19];
               var10001 = var11;
            }

            if (var6 >= 0L) {
               if (var10001 == 0) {
                  if (var10000 == 69) {
                     return false;
                  }

                  var10000 = var16;
               }

               var10001 = var11;
            }

            if (var6 > 0L) {
               if (var10001 == 0) {
                  if (var10000 == 0) {
                     if (charArray[var19] == 'd' || charArray[var19] == 'D' || charArray[var19] == 'f') {
                        return ((var17 & 1) != 0);
                     }

                     var10000 = charArray[var19];
                     var39 = 70;

                     if (var10000 == 70) {
                        return ((var17 & 1) != 0);
                     }
                  }

                  var10000 = charArray[var19];
               }

               var10001 = var11;
            }

            var39 = 108;

            if (var6 >= 0L) {
               if (var10000 != var39) {
                  var10000 = charArray[var19];
                  var39 = var11;
                  if (var10000 != 76) {
                     return false;
                  }
               }
            } else {
               if (var10000 != 76) {
                  return false;
               }
            }

            var10000 = var17;

            var10001 = var11;

            if (var6 > 0L) {
               if (var10000 == 0) {
                  return false;
               }

               var10000 = var14;

               var10001 = var11;
            }

            return (boolean)(var10001 != 0 ? var10000 : var10000 == 0);
         } }
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
