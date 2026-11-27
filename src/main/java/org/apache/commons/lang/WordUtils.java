package org.apache.commons.lang;

import me.frep.vulcan.spigot.PermutedKeyState;

public class WordUtils {
   private static final long a = PermutedKeyState.createTransform(-5989196053330268127L, 6928644622789434612L, null).advanceAndExtract(36069808606163L);

   public static String method_9adf9d0b97c9(String var0, int var1, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue = var8 ^ 67753286536353L;

      final java.lang.Object var10006Arg3 = null;
      final boolean var10006Arg4 = false;
      java.lang.Long var10006Arg2 = new Long(xorValue);
      java.lang.Integer var10006Arg1 = new Integer(var1);

      return wrap(var0, var10006Arg1, var10006Arg2, (String)var10006Arg3, var10006Arg4);
   }

   public static String wrap(String var0, int var1, long var2, String var4, boolean var5) {
      int var9 = var1;
      long var11 = var2;
      String var13 = var4;
      byte var14 = (byte)(var5 ? 1 : 0);
      var11 = a ^ var11;
      byte var15 = 102;
      if (var0 == null) {
         return null;
      }

      if (var13 == null) {
         var13 = SystemUtils.LINE_SEPARATOR;
      }

      byte var10001 = var15;
      if (var11 > 0L) {
         var10001 = 1;
      }

      if (var9 < var10001) {
         var9 = 1;
      }

      int var16 = var0.length();
      int var17 = 0;
      StringBuffer stringBuffer = new StringBuffer(var16 + 32);

      while (true) {
         do {
            if (var16 - var17 <= var9) {
               stringBuffer.append(var0.substring(var17));
               if (var11 >= 0L) {
                  return stringBuffer.toString();
               }
            }

            int var22 = var15;
            if (var11 >= 0L) {
               var22 = var17;
            }

            if (var0.charAt(var22) != ' ') {
               int var19 = var0.lastIndexOf(32, var9 + var17);
               int var21 = var19;
               if (var11 >= 0L) {
                  if (var19 >= var17) {
                     stringBuffer.append(var0.substring(var17, var19));
                     stringBuffer.append(var13);
                     var17 = var19 + 1;

                     break;
                  }

                  var21 = var14;
               }

               if (var11 >= 0L) {
                  if (var21 != 0) {
                     stringBuffer.append(var0.substring(var17, var9 + var17));
                     stringBuffer.append(var13);
                     var17 += var9;

                     break;
                  }

                  var19 = var0.indexOf(32, var9 + var17);
                  var21 = var19;
               }

               if (var21 >= 0) {
                  stringBuffer.append(var0.substring(var17, var19));
                  stringBuffer.append(var13);
                  var17 = var19 + 1;
               } else {
                  stringBuffer.append(var0.substring(var17));
                  var17 = var16;
               }
               break;
            }

            var17++;
         } while (var11 < 0L);
      }
   }

   public static String capitalize(int var0, int var1, int var2, String var3) {
      long xorValue2 = (((long)var0 << 48 | (long)var1 << 32 >>> 16 | (long)var2 << 48 >>> 48) ^ a) ^ 53882307318773L;

      return method_e72095e805a5(var3, xorValue2, (char[])null);
   }

   public static String method_e72095e805a5(String var0, long var1, char[] charArray) {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue3 = var7 ^ 124177175775614L;
      byte var13 = 0;
      int length2 = charArray.length;
      if (var0 != null && var0.length() != 0 && length2 != 0) {
         int var15 = var0.length();
         StringBuffer stringBuffer2 = new StringBuffer(var15);
         byte var17 = 1;
         int var18 = 0;

         while (var18 < var15) {
            int var10001 = var13;
            if (var7 >= 0L) {
               var10001 = var18;
            }

            char var19 = var0.charAt(var10001);
            java.lang.Integer var10004Arg0 = null;
            var10004Arg0 = new Integer(var19);
            byte var10000 = (byte)(isDelimiter(var10004Arg0, xorValue3, charArray) ? 1 : 0);

            if (var7 > 0L) {
               if (var10000 != 0) {
                  stringBuffer2.append(var19);
                  var17 = 1;
                  var10000 = var13;
               } else {
                  var10000 = var17;
                  if (var10000 != 0) {
                     stringBuffer2.append(Character.toTitleCase(var19));
                     var17 = 0;
                     var10000 = var13;
                  } else {
                     stringBuffer2.append(var19);
                  }
               }
               var18++;
            } else {
               if (var10000 != 0) {
                  stringBuffer2.append(Character.toTitleCase(var19));
                  var17 = 0;
               } else {
                  stringBuffer2.append(var19);
                  var18++;
               }
            }
            var10000 = var13;
         }

         return stringBuffer2.toString();
      }

      return var0;
   }

   public static String capitalizeFully(long var0, String var2) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue4 = var7 ^ 117006713099455L;

      return method_e0bbe9656fc2(var2, xorValue4, (char[])null);
   }

   public static String method_e0bbe9656fc2(String var0, long var1, char[] charArray2) {
      String var7 = var0;
      long var8 = var1;
      var8 = a ^ var8;
      long xorValue5 = var8 ^ 108144769154129L;
      int length3 = charArray2.length;
      if (var7 != null) {
         if (var8 < 0L || var7.length() == 0) {
            return var7;
         }
         if (!(var8 <= 0L)) {
            if (length3 != 0) {
               var7 = var7.toLowerCase();
            } else {
               return var7;
            }
         }
      } else {
         return var7;
      }

      return method_e72095e805a5(var7, xorValue5, charArray2);
   }

   public static String method_4b1110755280(String var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue6 = var7 ^ 4748759910184L;

      return uncapitalize(var0, xorValue6, (char[])null);
   }

   public static String uncapitalize(String var0, long var1, char[] charArray4) {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue7 = var7 ^ 46154506935238L;
      byte var13 = 102;
      int length4 = charArray4.length;
      if (var0 != null && var0.length() != 0 && length4 != 0) {
         int var15 = var0.length();
         StringBuffer stringBuffer3 = new StringBuffer(var15);
         byte var17 = 1;
         int var18 = 0;

         while (var18 < var15) {
            int var10001 = var13;
            if (var7 >= 0L) {
               var10001 = var18;
            }

            char var19 = var0.charAt(var10001);
            java.lang.Integer var10004Arg0_ = null;
            var10004Arg0_ = new Integer(var19);
            byte var10000 = (byte)(isDelimiter(var10004Arg0_, xorValue7, charArray4) ? 1 : 0);

            if (var7 > 0L) {
               if (var10000 != 0) {
                  stringBuffer3.append(var19);
                  var17 = 1;
                  var10000 = var13;
               } else {
                  var10000 = var17;
                  if (var10000 != 0) {
                     stringBuffer3.append(Character.toLowerCase(var19));
                     var17 = 0;
                     var10000 = var13;
                  } else {
                     stringBuffer3.append(var19);
                  }
               }
               var18++;
            } else {
               if (var10000 != 0) {
                  stringBuffer3.append(Character.toLowerCase(var19));
                  var17 = 0;
               } else {
                  stringBuffer3.append(var19);
                  var18++;
               }
            }
            var10000 = var13;
         }

         return stringBuffer3.toString();
      }

      return var0;
   }

   public static String swapCase(String var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      byte var9 = 0;
      int var10;
      if (var0 != null && (var10 = var0.length()) != 0) {
         StringBuffer stringBuffer4 = new StringBuffer(var10);
         byte var12 = 1;
         char var13 = 0;
         char var14 = 0;
         int var15 = 0;

         while (true) {
            byte var20;
            {
               if (var15 < var10) {
                  int var17;
                  if (var6 >= 0L) {
                     var17 = var15;
                  } else {
                     var17 = var9;
                  }
                  {
                     var13 = var0.charAt(var17);
                     boolean upperCase = Character.isUpperCase(var13);
                     boolean var18;
                     if (var6 > 0L) {
                        if (upperCase) {
                           var14 = Character.toLowerCase(var13);
                        } else {
                           var18 = Character.isTitleCase(var13);
                           boolean var21;
                           {
                              if (var18) {
                                 var14 = Character.toLowerCase(var13);
                              } else {
                                 var21 = Character.isLowerCase(var13);
                                 if (var21) {
                                    byte var23;

                                    if (var12 != 0) {
                                       var14 = Character.toTitleCase(var13);
                                    } else {
                                       var14 = Character.toUpperCase(var13);
                                       var23 = var9;
                                    }
                                 } else {
                                    var14 = var13;
                                 }
                              }
                           }
                        }
                     } else {
                        var18 = upperCase;

                        boolean var21;
                        if (var6 >= 0L) {
                           if (var18) {
                              var14 = Character.toLowerCase(var13);
                           } else {
                              var21 = Character.isLowerCase(var13);
                              if (var21) {
                                 if (var12 != 0) {
                                    var14 = Character.toTitleCase(var13);

                                    var20 = var9;

                                    while (var20 != 0) {
                                       var12 = Character.isWhitespace(var13) ? (byte)1 : (byte)0;
                                       var15++;
                                       var20 = var9;
                                    }
                                    continue;
                                 }

                                 var14 = Character.toUpperCase(var13);
                                 byte var23 = var9;
                              } else {
                                 var14 = var13;
                              }
                           }
                        } else {
                           var21 = var18;

                           { if (var21) {
                                 byte var23 = var12;

                                 var20 = var23;

                                 while (var20 != 0) {
                                    var12 = Character.isWhitespace(var13) ? (byte)1 : (byte)0;
                                    var15++;
                                    var20 = var9;
                                 }
                                 continue;
                              }

                              var14 = var13;
                           }
                        }
                     }
                  }
                  StringBuffer stringBuffer5 = stringBuffer4.append(var14);
               } else {
                  if (var6 > 0L) {
                     return stringBuffer4.toString();
                  }
               }
               var12 = Character.isWhitespace(var13) ? (byte)1 : (byte)0;
               var15++;
               var20 = var9;
            }

            while (var20 != 0) {
               if (var6 > 0L) {
                  return stringBuffer4.toString();
               }

               var12 = Character.isWhitespace(var13) ? (byte)1 : (byte)0;
               var15++;
               var20 = var9;
            }
         }
      } else {
         return var0;
      }
   }

   public static String initials(String var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue8 = var7 ^ 33000022784108L;

      return method_4f9b37cd9bc9(var0, xorValue8, (char[])null);
   }

   public static String method_4f9b37cd9bc9(String var0, long var1, char[] charArray5) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue9 = var8 ^ 118291275696189L;
      byte var13 = 0;
      if (var0 != null && var0.length() != 0) {
         if (charArray5.length == 0) {
            return "";
         }

         int var14 = var0.length();
         char[] charArray6 = new char[var14 / 2 + 1];
         int var16 = 0;
         boolean var17 = true;
         int var18 = 0;

         while (var18 < var14) {
            int var10001 = var13;
            if (var8 >= 0L) {
               var10001 = var18;
            }

            char var19 = var0.charAt(var10001);
            java.lang.Integer var10004Arg0__ = null;
            var10004Arg0__ = new Integer(var19);
            boolean var22 = isDelimiter(var10004Arg0__, xorValue9, charArray5);
            if (var8 >= 0L) {
               if (var22) {
                  var17 = true;
                  if (var8 <= 0L) {
                     continue;
                  }
               } else {
                  var22 = var17;
                  if (var22) {
                     charArray6[var16++] = var19;
                     var17 = false;
                  }
               }
            } else {
               if (var22) {
                  charArray6[var16++] = var19;
                  var17 = false;
               }
            }

            var18++;
         }

         return new String(charArray6, 0, var16);
      }

      return var0;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private static boolean isDelimiter(int var0, long var1, char[] charArray7) {
      long var7 = var1;

      var7 = a ^ var7;
      byte var11 = 102;
      if (charArray7 == null) {
         return Character.isWhitespace((char)var0);
      }

      int var12 = 0;
      int length5 = charArray7.length;

      while (var12 < length5 || var7 < 0L) {
         boolean advanceEntryIteration = false;

         do {
            int var10000 = var0;

            if (var7 >= 0L) {
               if (var0 == charArray7[var12]) {
                  return true;
               }

               var12++;
               var10000 = var11;
            }

            if (var10000 != 0) { advanceEntryIteration = true; break; }
         } while (var7 < 0L);
         if (advanceEntryIteration) { continue; }

         return false;
      }

      return false;
   }

   public static String abbreviate(String var0, int var1, int var2, String var3, long var4) {
      int var9 = var1;
      int var10 = var2;

      long var11 = var4;
      var11 = a ^ var11;
      long xorValue10 = var11 ^ 18860739847043L;
      long xorValue11 = var11 ^ 138159973892617L;
      if (var0 == null) {
         return null;
      }

      if (var0.length() == 0) {
         return "";
      }

      if (var9 > var0.length()) {
         var9 = var0.length();
      }

      if (var10 == -1 || var10 > var0.length()) {
         var10 = var0.length();
      }

      if (var10 < var9) {
         var10 = var9;
      }

      StringBuffer stringBuffer6 = new StringBuffer();

      java.lang.Integer var10005Arg2 = new Integer(var9);

      int var21 = StringUtils.method_e64a46780ce1(var0, " ", var10005Arg2, xorValue11);
      if (var21 == -1) {
         stringBuffer6.append(var0.substring(0, var10));
         if (var10 != var0.length()) {
            stringBuffer6.append(StringUtils.method_465b563f7f22(var3, xorValue10));
         }
      } else {
         if (var21 > var10) {
            stringBuffer6.append(var0.substring(0, var10));
         } else {
            stringBuffer6.append(var0.substring(0, var21));
         }
         stringBuffer6.append(StringUtils.method_465b563f7f22(var3, xorValue10));
      }

      return stringBuffer6.toString();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
