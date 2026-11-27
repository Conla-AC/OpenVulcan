package org.apache.commons.lang;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Locale;
import org.apache.commons.lang.exception.NestableRuntimeException;
import org.apache.commons.lang.text.StrBuilder;

public class StringEscapeUtils {
   private static final char CSV_DELIMITER = ',';
   private static final char CSV_QUOTE = '"';
   private static final String CSV_QUOTE_STR = String.valueOf('"');
   private static final char[] CSV_SEARCH_CHARS = new char[]{',', '"', '\r', '\n'};
   private static final long a = 9176972799205L;

   public static String method_168e1092040d(String var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue = var6 ^ 67929064631259L;

      final boolean var10005Arg3 = false;
      java.lang.Long var10005Arg2 = new Long(xorValue);
      java.lang.Boolean var10005Arg1 = new Boolean(false);

      return method_6df9ca90fa03(var0, var10005Arg1, var10005Arg2, var10005Arg3);
   }

   public static void escapeJava(Writer writer, long var1, String var3) throws java.io.IOException {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue2 = var7 ^ 67003978855887L;

      final boolean var10006Arg4 = false;
      java.lang.Long var10006Arg3 = new Long(xorValue2);
      java.lang.Boolean var10006Arg2 = new Boolean(false);

      escapeJavaStyleString(writer, var3, var10006Arg2, var10006Arg3, var10006Arg4);
   }

   public static String method_e13862bed50d(String var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue3 = var7 ^ 69206673524931L;

      final boolean var10005Arg3_ = true;
      java.lang.Long var10005Arg2_ = new Long(xorValue3);
      java.lang.Boolean var10005Arg1_ = new Boolean(true);

      return method_6df9ca90fa03(var0, var10005Arg1_, var10005Arg2_, var10005Arg3_);
   }

   public static void escapeJavaScript(Writer writer2, String var1, long var2) throws java.io.IOException {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue4 = var9 ^ 31483745392377L;

      final boolean var10006Arg4_ = true;
      java.lang.Long var10006Arg3_ = new Long(xorValue4);
      java.lang.Boolean var10006Arg2_ = new Boolean(true);

      escapeJavaStyleString(writer2, var1, var10006Arg2_, var10006Arg3_, var10006Arg4_);
   }

   private static String method_6df9ca90fa03(String var0, boolean var1, long var2, boolean var4) {
      long var9 = var2;

      var9 = a ^ var9;
      long xorValue5 = var9 ^ 43300796880969L;
      if (var0 == null) {
         return null;
      }

      try {
         StringWriter stringWriter = new StringWriter(var0.length() * 2);

         java.lang.Boolean var10006Arg2__ = null;
         java.lang.Long var10006Arg3__ = null;

         var10006Arg3__ = new Long(xorValue5);
         var10006Arg2__ = new Boolean(var1);

         escapeJavaStyleString((Writer)((java.lang.Object) stringWriter), var0, var10006Arg2__, var10006Arg3__, var4);
         return stringWriter.toString();
      } catch (IOException ioException) {
         throw new UnhandledException(ioException);
      }
   }

   private static void escapeJavaStyleString(Writer writer3, String var1, boolean var2, long var3, boolean var5) throws java.io.IOException {
      byte var12 = (byte)(var2 ? 1 : 0);
      long var13 = var3;
      byte var11 = (byte)(var5 ? 1 : 0);
      var13 = a ^ var13;
      byte var15 = 102;
      if (writer3 == null) {
         throw new IllegalArgumentException("The Writer must not be null");
      }

      if (var1 == null) { return; }

      int var16 = var1.length();
      int var17 = 0;

      while (var17 < var16) {
         boolean escapeBranchComplete2 = false;

         boolean escapeBranchComplete1 = false;

         char var18 = var1.charAt(var17);
         char var10000 = var18;
         short var10001 = 4095;
         if (var13 > 0L) {
            if (var18 > 4095) {
               StringBuffer stringBuffer = new StringBuffer().append("\\u");
               final int var19Arg0 = (int)var18;
               writer3.write(stringBuffer.append(hex(var19Arg0)).toString());
               var10000 = (char)var15;
               escapeBranchComplete1 = true;
            }
            if (!escapeBranchComplete1) {
               var10000 = var18;
               var10001 = 255;
            }
         }
         if (!escapeBranchComplete1) {
            boolean escapeBranchComplete = false;

            if (var13 >= 0L) {
               if (var10000 > var10001) {
                  StringBuffer stringBuffer2 = new StringBuffer().append("\\u0");
                  final int var20Arg0 = (int)var18;
                  writer3.write(stringBuffer2.append(hex(var20Arg0)).toString());
                  var10000 = (char)var15;
                  if (var13 <= 0L) {
                     escapeBranchComplete2 = true;
                  }
                  if (!escapeBranchComplete2) {
                     escapeBranchComplete1 = true;
                  }
               }
               if (!escapeBranchComplete2 && !escapeBranchComplete1) {
                  var10000 = var18;
                  var10001 = 127;
               }
            }
            if (!escapeBranchComplete2 && !escapeBranchComplete1) {
               if (var10000 > var10001) {
                  StringBuffer stringBuffer3 = new StringBuffer().append("\\u00");
                  final int var21Arg0 = (int)var18;
                  writer3.write(stringBuffer3.append(hex(var21Arg0)).toString());
                  var10000 = (char)var15;
                  if (var13 < 0L) {
                     escapeBranchComplete2 = true;
                  }
                  if (!escapeBranchComplete2) {
                     escapeBranchComplete1 = true;
                  }
               }
               if (!escapeBranchComplete2 && !escapeBranchComplete1) {
                  var10000 = var18;
                  if (!(var13 < 0L)) {
                     var10001 = 32;
                     if (!(var10000 >= var10001)) {
                        var10000 = var18;
                        var10001 = var15;
                        switch (var10000) {
                           case '\b':
                           writer3.write(92);
                           writer3.write(98);
                           var10000 = (char)var15;
                           if (var13 <= 0L) {
                              escapeBranchComplete2 = true; break;
                           }
                           if (escapeBranchComplete2) { break; }
                           escapeBranchComplete1 = true;
                           break;
                           case '\t':
                           writer3.write(92);
                           writer3.write(116);
                           var10000 = (char)var15;
                           ;
                           escapeBranchComplete1 = true; break;
                           case '\n':
                           writer3.write(92);
                           writer3.write(110);
                           var10000 = (char)var15;
                           ;
                           escapeBranchComplete1 = true; break;
                           case '\u000b':
                           default:
                           var10000 = var18;
                           break;
                           case '\f':
                           writer3.write(92);
                           writer3.write(102);
                           var10000 = (char)var15;
                           ;
                           escapeBranchComplete1 = true; break;
                           case '\r':
                           writer3.write(92);
                           writer3.write(114);
                           var10000 = (char)var15;
                           if (var13 <= 0L) {
                              escapeBranchComplete2 = true; break;
                           }
                           if (escapeBranchComplete2) { break; }
                           escapeBranchComplete1 = true;
                           break;
                        }
                        if (!escapeBranchComplete2 && !escapeBranchComplete1) {
                           var10001 = 15;
                           if (var10000 > var10001) {
                              StringBuffer stringBuffer4 = new StringBuffer().append("\\u00");
                              final int var22Arg0 = (int)var18;
                              writer3.write(stringBuffer4.append(hex(var22Arg0)).toString());
                              var10000 = (char)var15;
                              escapeBranchComplete1 = true;
                           }
                           if (!escapeBranchComplete1) {
                              StringBuffer stringBuffer5 = new StringBuffer().append("\\u000");
                              final int var23Arg0 = (int)var18;
                              writer3.write(stringBuffer5.append(hex(var23Arg0)).toString());
                              var10000 = (char)var15;
                              if (var10000 != 0) {
                                 escapeBranchComplete1 = true;
                              }
                           }
                        }
                     }
                     if (!escapeBranchComplete2 && !escapeBranchComplete1) {
                        var10000 = var18;
                     }
                  }
                  if (!escapeBranchComplete2 && !escapeBranchComplete1) {
                     switch (var10000) {
                        case '"':
                        {
                           writer3.write(92);
                           writer3.write(34);
                           var10000 = (char)var15;
                           if (var13 <= 0L) {
                              escapeBranchComplete2 = true; break;
                           }
                           if (escapeBranchComplete2) { break; }
                           escapeBranchComplete1 = true;
                           break;
                        }
                        case '\'':
                        var10000 = (char)var12;
                        break;
                        case '/':
                        var10000 = (char)var11;
                        if (var13 >= 0L) {
                           if (var11 != 0) {
                              writer3.write(92);
                           }

                           writer3.write(47);
                           var10000 = (char)var15;
                        }
                        if (var13 <= 0L) {
                           escapeBranchComplete2 = true; break;
                        }
                        if (escapeBranchComplete2) { break; }
                        if (var10000 != 0) {
                           escapeBranchComplete1 = true; break;
                        }
                        if (escapeBranchComplete1) { break; }
                        escapeBranchComplete = true;
                        break;
                        case '\\':
                        writer3.write(92);
                        writer3.write(92);
                        var10000 = (char)var15;
                        if (var13 <= 0L) {
                           escapeBranchComplete2 = true; break;
                        }
                        if (escapeBranchComplete2) { break; }
                        escapeBranchComplete1 = true;
                        break;
                        default:
                        escapeBranchComplete = true; break;
                     }
                     if (!escapeBranchComplete2 && !escapeBranchComplete1 && !escapeBranchComplete) {
                        if (var13 >= 0L) {
                           if (var10000 != 0) {
                              writer3.write(92);
                           }

                           writer3.write(39);
                           var10000 = (char)var15;
                        }
                        if (var13 <= 0L) {
                           escapeBranchComplete2 = true;
                        }
                        if (!escapeBranchComplete2 && var10000 != 0) {
                           escapeBranchComplete1 = true;
                        }
                     }
                  }
               }
            }

            if (!escapeBranchComplete2 && !escapeBranchComplete1 && !escapeBranchComplete) {
               writer3.write(92);
               writer3.write(34);
               var10000 = (char)var15;
               if (var13 <= 0L) {
                  escapeBranchComplete2 = true;
               }
               if (!escapeBranchComplete2) {
                  escapeBranchComplete1 = true;
               }
            }

            if (!escapeBranchComplete2 && !escapeBranchComplete1) {
               writer3.write(var18);
            }
         }

         if (!escapeBranchComplete2) {
            var17++;
            var10000 = (char)var15;
         }

         if (var10000 == 0) {
            break;
         }
      }
   }

   private static String hex(int var0) {
      return Integer.toHexString(var0).toUpperCase(Locale.ENGLISH);
   }

   public static String unescapeJava(String var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue6 = var7 ^ 131226173286153L;
      if (var0 == null) {
         return null;
      }

      try {
         StringWriter stringWriter2 = new StringWriter(var0.length());

         method_06ebb690ab46(xorValue6, (Writer)stringWriter2, var0);
         return stringWriter2.toString();
      } catch (IOException ioException2) {
         throw new UnhandledException(ioException2);
      }
   }

   public static void method_06ebb690ab46(long var0, Writer writer4, String var3) throws java.io.IOException {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue7 = var7 ^ 60194007735653L;
      long xorValue8 = var7 ^ 120411691107131L;
      byte var15 = 102;
      if (writer4 == null) {
         throw new IllegalArgumentException("The Writer must not be null");
      }

      int var16 = var3.length();
      StrBuilder strBuilder = new StrBuilder(4);
      byte var18 = 0;
      byte var19 = 0;
      int var20 = 0;

      while (true) {
         char var10000;
         if (var20 < var16) {
            char var21 = var3.charAt(var20);
            var10000 = (char)var19;
            if (var7 > 0L) {
               if (var19 != 0) {
                  java.lang.Integer var10004Slot0 = null;
                  java.lang.Long var10004Slot1 = new Long(xorValue8);
                  var10004Slot0 = new Integer(var21);

                  strBuilder.method_c030eca8aad1(var10004Slot0, var10004Slot1);

                  if (strBuilder.length() == 4) {
                     try {
                        int var22 = Integer.parseInt(strBuilder.toString(), 16);
                        writer4.write((char)var22);
                        java.lang.Integer var10004Slot0_ = null;
                        java.lang.Long var10004Slot1_ = new Long(xorValue7);
                        var10004Slot0_ = new Integer(0);

                        strBuilder.setLength(var10004Slot0_, var10004Slot1_);
                        var19 = 0;
                        var18 = 0;
                     } catch (NumberFormatException numberFormatException) {
                        throw new NestableRuntimeException("Unable to parse unicode value: " + strBuilder, numberFormatException);
                     }
                  }

                  var20++;
                  continue;
               }

               var10000 = (char)var18;

               if (var10000 != 0) {
                  var18 = 0;
                  var10000 = (char)var15;

                  var10000 = var21;

                  switch (var21) {
                     case '"':
                     writer4.write(34);
                     {
                        var20++;
                        continue;
                     }
                     case '\'':
                     {
                        writer4.write(39);
                        var20++;
                        continue;
                     }
                     case '\\':
                     writer4.write(92);
                     var10000 = (char)var15;
                     {
                        if (var10000 != 0) {
                           var20++;
                           continue;
                        }

                        writer4.write(39);
                        var20++;
                        continue;
                     }
                     case 'b':
                     writer4.write(8);
                     {
                        var20++;
                        continue;
                     }
                     case 'f':
                     writer4.write(12);
                     {
                        var20++;
                        continue;
                     }
                     case 'n':
                     writer4.write(10);
                     {
                        var20++;
                        continue;
                     }
                     case 'r':
                     writer4.write(13);
                     {
                        var20++;
                        continue;
                     }
                     case 't':
                     writer4.write(9);
                     {
                        var20++;
                        continue;
                     }
                     case 'u':
                     var19 = 1;
                     {
                        var20++;
                        continue;
                     }

                     default:
                     writer4.write(var21);
                  }

                  var10000 = (char)var15;

                  var20++;
                  continue;
               }

               var10000 = var21;

               if (var10000 != '\\') {
                  writer4.write(var21);

                  var20++;
                  continue;
               }

               var18 = 1;

               var10000 = (char)var15;

               if (var10000 != 0) {
                  var20++;
                  continue;
               }

               writer4.write(var21);

               var20++;
               continue;
            }
         } else {
            if (var7 < 0L) {
               break;
            }

            var10000 = (char)var18;
         }

         if (var10000 != 0) {
            writer4.write(92);
         }
         break;
      }
   }

   public static String unescapeJavaScript(String var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue9 = var6 ^ 26149544565391L;

      return unescapeJava(var0, xorValue9);
   }

   public static void method_241c7ed8f8e0(Writer writer5, long var1, String var3) throws java.io.IOException {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue10 = var7 ^ 34557366554676L;

      method_06ebb690ab46(xorValue10, writer5, var3);
   }

   public static String escapeHtml(String var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue11 = var7 ^ 132033320536896L;
      if (var0 == null) {
         return null;
      }

      try {
         StringWriter stringWriter3 = new StringWriter((int)(var0.length() * 1.5));

         method_7c7538289bdb((Writer)stringWriter3, var0, xorValue11);
         return stringWriter3.toString();
      } catch (IOException ioException3) {
         throw new UnhandledException(ioException3);
      }
   }

   public static void method_7c7538289bdb(Writer writer6, String var1, long var2) throws java.io.IOException {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue12 = var9 ^ 38123046397468L;
      if (writer6 == null) {
         throw new IllegalArgumentException("The Writer must not be null.");
      }

      if (var1 != null) {
         Entities.HTML40.escape(writer6, var1, xorValue12);
      }
   }

   public static String method_7c7d2374de76(String var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue13 = var6 ^ 39014508645839L;
      if (var0 == null) {
         return null;
      }

      try {
         StringWriter stringWriter4 = new StringWriter((int)(var0.length() * 1.5));

         unescapeHtml(xorValue13, (Writer)stringWriter4, var0);
         return stringWriter4.toString();
      } catch (IOException ioException4) {
         throw new UnhandledException(ioException4);
      }
   }

   public static void unescapeHtml(long var0, Writer writer7, String var3) throws java.io.IOException {
      long var8 = var0;

      var8 = a ^ var8;
      long xorValue14 = var8 ^ 91301744729895L;
      if (writer7 == null) {
         throw new IllegalArgumentException("The Writer must not be null.");
      }

      if (var8 >= 0L) {
         Entities.HTML40.unescape(xorValue14, writer7, var3);
      }
   }

   public static void escapeXml(Writer writer8, long var1, String var3) throws java.io.IOException {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue15 = var8 ^ 56839374330838L;
      if (writer8 == null) {
         throw new IllegalArgumentException("The Writer must not be null.");
      }

      if (var8 > 0L) {
         Entities.XML.escape(writer8, var3, xorValue15);
      }
   }

   public static String method_796ead56d64e(String var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue16 = var6 ^ 104668532932042L;
      if (var0 == null) {
         return null;
      }

      return Entities.XML.method_b28ef42f614b(xorValue16, var0);
   }

   public static void method_c12f9b1db1d5(Writer writer9, String var1, long var2) throws java.io.IOException {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue17 = var8 ^ 84166424641416L;
      if (writer9 == null) {
         throw new IllegalArgumentException("The Writer must not be null.");
      }

      if (var1 != null) {
         Entities.XML.unescape(xorValue17, writer9, var1);
      }
   }

   public static String unescapeXml(String var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue18 = var7 ^ 35773193000231L;
      if (var0 == null) {
         return null;
      }

      return Entities.XML.method_0159eb9af424(xorValue18, var0);
   }

   public static String escapeSql(String var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue19 = var6 ^ 43139657666464L;
      if (var0 == null) {
         return null;
      }

      return StringUtils.replace(var0, xorValue19, "'", "''");
   }

   public static String escapeXml(String var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue20 = var6 ^ 8132360853244L;
      long xorValue21 = var6 ^ 123914370887856L;
      char[] csV_SEARCH_CHARS = CSV_SEARCH_CHARS;

      if (StringUtils.containsNone(xorValue21, var0, csV_SEARCH_CHARS)) {
         return var0;
      }

      try {
         StringWriter stringWriter5 = new StringWriter();

         escapeCsv((Writer)stringWriter5, var0, xorValue20);
         return stringWriter5.toString();
      } catch (IOException ioException5) {
         throw new UnhandledException(ioException5);
      }
   }

   public static void escapeCsv(Writer writer10, String var1, long var2) throws java.io.IOException {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue22 = var7 ^ 140251221838505L;
      char[] csV_SEARCH_CHARS2 = CSV_SEARCH_CHARS;

      if (!(StringUtils.containsNone(xorValue22, var1, csV_SEARCH_CHARS2))) {
         writer10.write(34);

         for (int var14 = 0; var14 < var1.length(); var14++) {
            char var15 = var1.charAt(var14);
            if (var15 == '"') {
               writer10.write(34);
            }

            writer10.write(var15);
         }

         writer10.write(34);
      } else { if (var1 != null) {
            writer10.write(var1);
         } }
   }

   public static String unescapeCsv(int var0, int var1, int var2, String var3) {
      long xorValue23 = (((long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var2 << 48 >>> 48) ^ a) ^ 125463524860881L;

      try {
         StringWriter stringWriter6 = new StringWriter();

         method_69384d0846eb((Writer)stringWriter6, xorValue23, var3);
         return stringWriter6.toString();
      } catch (IOException ioException6) {
         throw new UnhandledException(ioException6);
      }
   }

   public static void method_69384d0846eb(Writer writer11, long xorInput, String var3) throws java.io.IOException {
      int var10000;
      int var10001;

      String var10;
      {
         String var20;
         int var22;
         int var10002;
         var10 = var3;
         long xorValue26 = a ^ xorInput;
         long xorValue24 = xorValue26 ^ 37841092583744L;
         long xorValue25 = xorValue26 ^ 115169180402736L;
         byte var15 = 102;
         var10000 = var10.length();
         var10001 = 2;
         if (xorValue26 >= 0L) {
            if (var10000 < 2) {
               writer11.write(var10);
               return;
            }

            var10000 = var10.charAt(0);
            var10001 = 34;
         }
         if (var10000 == var10001) {
            var20 = var10;
            var22 = var10.length() - 1;
            var10002 = var15;
            if (!(xorValue26 < 0L)) {
               var10000 = var10.charAt(var22);
               var10001 = 34;
               if (var10000 == var10001) {
                  var20 = var10;
                  var22 = 1;
                  var10002 = var10.length() - 1;
                  String var16 = var20.substring(var22, var10002);
                  byte var21 = var15;
                  if (xorValue26 > 0L) {
                     char[] csV_SEARCH_CHARS3 = CSV_SEARCH_CHARS;
                     final long var17Arg0 = xorValue25;

                     var21 = (byte)(StringUtils.method_00f182505dec(var17Arg0, var16, csV_SEARCH_CHARS3) ? 1 : 0);
                  }
                  if (var21 != 0) {
                     String var24 = CSV_QUOTE_STR + CSV_QUOTE_STR;
                     String csV_QUOTE_STR = CSV_QUOTE_STR;

                     var10 = StringUtils.replace(var16, xorValue24, var24, csV_QUOTE_STR);
                  }
                  writer11.write(var10);
                  return;
               }
            } else {
               String var16 = var20.substring(var22, var10002);

               {
                  String var24 = CSV_QUOTE_STR + CSV_QUOTE_STR;
                  String csV_QUOTE_STR = CSV_QUOTE_STR;

                  var10 = StringUtils.replace(var16, xorValue24, var24, csV_QUOTE_STR);
               }
               writer11.write(var10);
               return;
            }
         }
      }

      writer11.write(var10);
   }

   private static Exception a(Exception exception2) {
      return exception2;
   }
}
