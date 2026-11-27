package org.apache.commons.lang;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;

class Entities {
   private static final String[][] BASIC_ARRAY;
   private static final String[][] APOS_ARRAY = new String[][]{{"apos", "39"}};
   static final String[][] ISO8859_1_ARRAY = new String[][]{
      {"nbsp", "160"},
      {"iexcl", "161"},
      {"cent", "162"},
      {"pound", "163"},
      {"curren", "164"},
      {"yen", "165"},
      {"brvbar", "166"},
      {"sect", "167"},
      {"uml", "168"},
      {"copy", "169"},
      {"ordf", "170"},
      {"laquo", "171"},
      {"not", "172"},
      {"shy", "173"},
      {"reg", "174"},
      {"macr", "175"},
      {"deg", "176"},
      {"plusmn", "177"},
      {"sup2", "178"},
      {"sup3", "179"},
      {"acute", "180"},
      {"micro", "181"},
      {"para", "182"},
      {"middot", "183"},
      {"cedil", "184"},
      {"sup1", "185"},
      {"ordm", "186"},
      {"raquo", "187"},
      {"frac14", "188"},
      {"frac12", "189"},
      {"frac34", "190"},
      {"iquest", "191"},
      {"Agrave", "192"},
      {"Aacute", "193"},
      {"Acirc", "194"},
      {"Atilde", "195"},
      {"Auml", "196"},
      {"Aring", "197"},
      {"AElig", "198"},
      {"Ccedil", "199"},
      {"Egrave", "200"},
      {"Eacute", "201"},
      {"Ecirc", "202"},
      {"Euml", "203"},
      {"Igrave", "204"},
      {"Iacute", "205"},
      {"Icirc", "206"},
      {"Iuml", "207"},
      {"ETH", "208"},
      {"Ntilde", "209"},
      {"Ograve", "210"},
      {"Oacute", "211"},
      {"Ocirc", "212"},
      {"Otilde", "213"},
      {"Ouml", "214"},
      {"times", "215"},
      {"Oslash", "216"},
      {"Ugrave", "217"},
      {"Uacute", "218"},
      {"Ucirc", "219"},
      {"Uuml", "220"},
      {"Yacute", "221"},
      {"THORN", "222"},
      {"szlig", "223"},
      {"agrave", "224"},
      {"aacute", "225"},
      {"acirc", "226"},
      {"atilde", "227"},
      {"auml", "228"},
      {"aring", "229"},
      {"aelig", "230"},
      {"ccedil", "231"},
      {"egrave", "232"},
      {"eacute", "233"},
      {"ecirc", "234"},
      {"euml", "235"},
      {"igrave", "236"},
      {"iacute", "237"},
      {"icirc", "238"},
      {"iuml", "239"},
      {"eth", "240"},
      {"ntilde", "241"},
      {"ograve", "242"},
      {"oacute", "243"},
      {"ocirc", "244"},
      {"otilde", "245"},
      {"ouml", "246"},
      {"divide", "247"},
      {"oslash", "248"},
      {"ugrave", "249"},
      {"uacute", "250"},
      {"ucirc", "251"},
      {"uuml", "252"},
      {"yacute", "253"},
      {"thorn", "254"},
      {"yuml", "255"}
   };
   static final String[][] HTML40_ARRAY = new String[][]{
      {"fnof", "402"},
      {"Alpha", "913"},
      {"Beta", "914"},
      {"Gamma", "915"},
      {"Delta", "916"},
      {"Epsilon", "917"},
      {"Zeta", "918"},
      {"Eta", "919"},
      {"Theta", "920"},
      {"Iota", "921"},
      {"Kappa", "922"},
      {"Lambda", "923"},
      {"Mu", "924"},
      {"Nu", "925"},
      {"Xi", "926"},
      {"Omicron", "927"},
      {"Pi", "928"},
      {"Rho", "929"},
      {"Sigma", "931"},
      {"Tau", "932"},
      {"Upsilon", "933"},
      {"Phi", "934"},
      {"Chi", "935"},
      {"Psi", "936"},
      {"Omega", "937"},
      {"alpha", "945"},
      {"beta", "946"},
      {"gamma", "947"},
      {"delta", "948"},
      {"epsilon", "949"},
      {"zeta", "950"},
      {"eta", "951"},
      {"theta", "952"},
      {"iota", "953"},
      {"kappa", "954"},
      {"lambda", "955"},
      {"mu", "956"},
      {"nu", "957"},
      {"xi", "958"},
      {"omicron", "959"},
      {"pi", "960"},
      {"rho", "961"},
      {"sigmaf", "962"},
      {"sigma", "963"},
      {"tau", "964"},
      {"upsilon", "965"},
      {"phi", "966"},
      {"chi", "967"},
      {"psi", "968"},
      {"omega", "969"},
      {"thetasym", "977"},
      {"upsih", "978"},
      {"piv", "982"},
      {"bull", "8226"},
      {"hellip", "8230"},
      {"prime", "8242"},
      {"Prime", "8243"},
      {"oline", "8254"},
      {"frasl", "8260"},
      {"weierp", "8472"},
      {"image", "8465"},
      {"real", "8476"},
      {"trade", "8482"},
      {"alefsym", "8501"},
      {"larr", "8592"},
      {"uarr", "8593"},
      {"rarr", "8594"},
      {"darr", "8595"},
      {"harr", "8596"},
      {"crarr", "8629"},
      {"lArr", "8656"},
      {"uArr", "8657"},
      {"rArr", "8658"},
      {"dArr", "8659"},
      {"hArr", "8660"},
      {"forall", "8704"},
      {"part", "8706"},
      {"exist", "8707"},
      {"empty", "8709"},
      {"nabla", "8711"},
      {"isin", "8712"},
      {"notin", "8713"},
      {"ni", "8715"},
      {"prod", "8719"},
      {"sum", "8721"},
      {"minus", "8722"},
      {"lowast", "8727"},
      {"radic", "8730"},
      {"prop", "8733"},
      {"infin", "8734"},
      {"ang", "8736"},
      {"and", "8743"},
      {"or", "8744"},
      {"cap", "8745"},
      {"cup", "8746"},
      {"int", "8747"},
      {"there4", "8756"},
      {"sim", "8764"},
      {"cong", "8773"},
      {"asymp", "8776"},
      {"ne", "8800"},
      {"equiv", "8801"},
      {"le", "8804"},
      {"ge", "8805"},
      {"sub", "8834"},
      {"sup", "8835"},
      {"sube", "8838"},
      {"supe", "8839"},
      {"oplus", "8853"},
      {"otimes", "8855"},
      {"perp", "8869"},
      {"sdot", "8901"},
      {"lceil", "8968"},
      {"rceil", "8969"},
      {"lfloor", "8970"},
      {"rfloor", "8971"},
      {"lang", "9001"},
      {"rang", "9002"},
      {"loz", "9674"},
      {"spades", "9824"},
      {"clubs", "9827"},
      {"hearts", "9829"},
      {"diams", "9830"},
      {"OElig", "338"},
      {"oelig", "339"},
      {"Scaron", "352"},
      {"scaron", "353"},
      {"Yuml", "376"},
      {"circ", "710"},
      {"tilde", "732"},
      {"ensp", "8194"},
      {"emsp", "8195"},
      {"thinsp", "8201"},
      {"zwnj", "8204"},
      {"zwj", "8205"},
      {"lrm", "8206"},
      {"rlm", "8207"},
      {"ndash", "8211"},
      {"mdash", "8212"},
      {"lsquo", "8216"},
      {"rsquo", "8217"},
      {"sbquo", "8218"},
      {"ldquo", "8220"},
      {"rdquo", "8221"},
      {"bdquo", "8222"},
      {"dagger", "8224"},
      {"Dagger", "8225"},
      {"permil", "8240"},
      {"lsaquo", "8249"},
      {"rsaquo", "8250"},
      {"euro", "8364"}
   };
   public static final Entities XML;
   public static final Entities HTML32;
   public static final Entities HTML40;
   private final Entities$EntityMap map;
   private static final long a = 94552385816825L;

   static void fillWithHtml40Entities(Entities entities, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue = var7 ^ 81059931527311L;
      String[][] stringArrayArray = BASIC_ARRAY;

      entities.addEntities(xorValue, stringArrayArray);
      stringArrayArray = ISO8859_1_ARRAY;

      entities.addEntities(xorValue, stringArrayArray);
      stringArrayArray = HTML40_ARRAY;

      entities.addEntities(xorValue, stringArrayArray);
   }

   public Entities() {
      this.map = new Entities$LookupEntityMap();
   }

   Entities(Entities$EntityMap map2) {
      this.map = map2;
   }

   public void addEntities(long var1, String[][] stringArrayArray2) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue2 = var8 ^ 57646817332156L;

      for (int var13 = 0; var13 < stringArrayArray2.length; var13++) {
         java.lang.Long var10005Arg0 = null;
         final java.lang.Object var10005Arg1 = stringArrayArray2[var13][0];
         final int var10005Arg2 = Integer.parseInt(stringArrayArray2[var13][1]);
         var10005Arg0 = new Long(xorValue2);

         this.addEntity(var10005Arg0, (String)var10005Arg1, var10005Arg2);
      }
   }

   public void addEntity(long var1, String var3, int var4) {
      long var11 = var1;

      var11 = a ^ var11;
      long xorValue3 = var11 ^ 7909363034818L;
      int var13 = (int)((var11 ^ 7909363034818L) >>> 32);
      int var14 = (int)(xorValue3 << 32 >>> 48);
      int var15 = (int)(xorValue3 << 48 >>> 48);

      short var10004 = (short)var14;

      java.lang.Integer var10007Arg3 = new Integer(var10004);
      java.lang.Integer var10007Arg2 = new Integer(var13);
      java.lang.Integer var10007Arg1 = new Integer(var4);

      this.map.add(var3, var10007Arg1, var10007Arg2, var10007Arg3, var15);
   }

   public String entityName(int var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue4 = var9 ^ 48947382022534L;

      java.lang.Integer var10004Arg0 = new Integer(var1);

      return this.map.name(var10004Arg0, xorValue4);
   }

   public int entityValue(long var1, String var3) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue5 = var9 ^ 71483078006368L;

      return this.map.value(xorValue5, var3);
   }

   public String method_b28ef42f614b(long var1, String var3) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue6 = var8 ^ 90268527844122L;

      StringWriter stringWriter = this.createStringWriter(var3);

      try {
         this.escape((Writer)stringWriter, var3, xorValue6);
      } catch (IOException ioException) {
         throw new UnhandledException(ioException);
      }

      return stringWriter.toString();
   }

   public void escape(Writer writer, String var2, long var3) throws java.io.IOException {
      long var11 = var3;
      var11 = a ^ var11;
      long xorValue7 = var11 ^ 93980776010418L;

      int var16 = var2.length();

      for (int var17 = 0; var17 < var16; var17++) {
         char var18 = var2.charAt(var17);
         java.lang.Integer var10004Arg0_ = null;

         var10004Arg0_ = new Integer(var18);

         String var19 = this.entityName(var10004Arg0_, xorValue7);
         if (var19 == null) {
            if (var18 > 127) {
               writer.write("&#");
               writer.write(Integer.toString(var18, 10));
               writer.write(59);
            } else {
               writer.write(var18);
            }
         } else {
            writer.write(38);
            writer.write(var19);
            writer.write(59);
         }
      }
   }

   public String method_0159eb9af424(long var1, String var3) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue8 = var9 ^ 89360216151847L;
      int var13 = var3.indexOf(38);
      if (var13 < 0) {
         return var3;
      }

      StringWriter stringWriter2 = this.createStringWriter(var3);

      try {
         java.lang.Long var10006Arg2 = null;

         var10006Arg2 = new Long(xorValue8);

         this.doUnescape((Writer)((java.lang.Object) stringWriter2), var3, var10006Arg2, var13);
      } catch (IOException ioException2) {
         throw new UnhandledException(ioException2);
      }

      return stringWriter2.toString();
   }

   private StringWriter createStringWriter(String var1) {
      return new StringWriter((int)(var1.length() + var1.length() * 0.1));
   }

   public void unescape(long var1, Writer writer2, String var4) throws java.io.IOException {
      long var11 = var1;

      var11 = a ^ var11;
      long xorValue9 = var11 ^ 6774932043216L;

      int var16 = var4.indexOf(38);
      if (var16 < 0) {
         writer2.write(var4);
      } else {
         java.lang.Long var10006Arg2_ = new Long(xorValue9);

         this.doUnescape(writer2, var4, var10006Arg2_, var16);
      }
   }

   private void doUnescape(Writer writer3, String var2, long var3, int var5) throws java.io.IOException {
      long var11 = var3;

      var11 = a ^ var11;
      long xorValue10 = var11 ^ 128803863510270L;
      writer3.write(var2, 0, var5);
      int var18 = var2.length();
      int var19 = var5;
      byte var17 = 102;

      while (var19 < var18) {
         {
            char var20 = var2.charAt(var19);
            int var10000 = var20;
            if (var11 > 0L) {
               if (var20 != '&') {
                  writer3.write(var20);

                  var19++;
                  continue;
               }

               var10000 = var19 + 1;
            }

            int var21 = var10000;
            int var22 = var2.indexOf(59, var21);
            byte var10001 = var17;
            if (var11 > 0L) {
               var10001 = -1;
            }

            if (var22 == var10001) {
               writer3.write(var20);
               if (var11 <= 0L) {
                  continue;
               }
            } else {
               int var23 = var2.indexOf(38, var19 + 1);
               int var35 = -1;
               if (var11 >= 0L) {
                  if (var23 != -1) {
                     var35 = var22;
                     if (var23 < var35) {
                        writer3.write(var20);
                        if (var11 <= 0L) {
                           continue;
                        }
                     } else {
                        String var24 = var2.substring(var21, var22);
                        int var25 = -1;
                        int var26 = var24.length();
                        if (var26 > 0) {
                           int var32 = var24.charAt(0);
                           if (var11 > 0L) {
                              if (var32 == 35) {
                                 var10000 = var26;
                                 var10001 = 1;
                                 if (!(var26 <= 1)) {
                                    char var27 = var24.charAt(1);
                                    try {
                                       switch (var27) {
                                          case 'X':
                                          case 'x':
                                          var25 = Integer.parseInt(var24.substring(2), 16);
                                          var10000 = var17;
                                          ;
                                          break;
                                          default:
                                          var25 = Integer.parseInt(var24.substring(1), 10);
                                       }

                                       var10000 = var25;

                                       char var37 = (char)var17;

                                       var37 = '\uffff';

                                       if (var10000 > var37) {
                                          var25 = -1;
                                       }
                                    } catch (NumberFormatException numberFormatException) {
                                       var25 = -1;
                                    }
                                    var32 = var17;
                                 }
                              } else {
                                 var32 = this.entityValue(xorValue10, var24);

                                 var25 = var32;
                              }
                           } else {
                              var25 = var32;
                           }
                        }
                        var10000 = var25;
                        var10001 = -1;
                        if (var10000 == var10001) {
                           writer3.write(38);
                           writer3.write(var24);
                           writer3.write(59);
                           if (!(var11 < 0L)) {
                              var19 = var22;
                           }
                        } else {
                           writer3.write(var25);

                           var19 = var22;
                        }
                        if (var11 < 0L) {
                           continue;
                        }
                     }
                  } else {
                     String var24 = var2.substring(var21, var22);
                     int var25 = -1;
                     int var26 = var24.length();
                     if (var26 > 0) {
                        int var32 = var24.charAt(0);
                        if (var11 > 0L) {
                           if (var32 == 35) {
                              var10000 = var26;
                              var10001 = 1;
                              if (!(var26 <= 1)) {
                                 char var27 = var24.charAt(1);
                                 try {
                                    switch (var27) {
                                       case 'X':
                                       case 'x':
                                       var25 = Integer.parseInt(var24.substring(2), 16);
                                       var10000 = var17;
                                       ;
                                       break;
                                       default:
                                       var25 = Integer.parseInt(var24.substring(1), 10);
                                    }

                                    var10000 = var25;

                                    char var37 = (char)var17;

                                    var37 = '\uffff';

                                    if (var10000 > var37) {
                                       var25 = -1;
                                    }
                                 } catch (NumberFormatException numberFormatException) {
                                    var25 = -1;
                                 }
                                 var32 = var17;
                              }
                           } else {
                              var32 = this.entityValue(xorValue10, var24);

                              var25 = var32;
                           }
                        } else {
                           var25 = var32;
                        }
                     }
                     var10000 = var25;
                     var10001 = -1;
                     if (var10000 == var10001) {
                        writer3.write(38);
                        writer3.write(var24);
                        writer3.write(59);
                        if (!(var11 < 0L)) {
                           var19 = var22;
                        }
                     } else {
                        writer3.write(var25);

                        var19 = var22;
                     }
                     if (var11 < 0L) {
                        continue;
                     }
                  }
               } else {
                  if (var23 < var35) {
                     writer3.write(var20);

                     continue;
                  }

                  String var24 = var2.substring(var21, var22);
                  int var25 = -1;
                  int var26 = var24.length();
                  if (var26 > 0) {
                     int var32 = var24.charAt(0);

                     var25 = var32;
                  }
                  var10000 = var25;
                  var10001 = -1;
                  if (var10000 == var10001) {
                     writer3.write(38);
                     writer3.write(var24);
                     writer3.write(59);
                  } else {
                     writer3.write(var25);

                     var19 = var22;
                  }

                  continue;
               }
            }
         }

         var19++;
      }
   }

   static {
      long var10 = 6758528102884L;
      long var12 = 29008655327634L;
      String[][] basiC_ARRAY = new String[4][];
      String[] stringArray = new String[2];

      stringArray[0] = "quot";
      stringArray[1] = "34";
      basiC_ARRAY[0] = stringArray;
      basiC_ARRAY[1] = new String[]{"amp", "38"};
      basiC_ARRAY[2] = new String[]{"lt", "60"};
      basiC_ARRAY[3] = new String[]{"gt", "62"};
      BASIC_ARRAY = basiC_ARRAY;
      Entities entities2 = new Entities();
      String[][] stringArrayArray3 = BASIC_ARRAY;

      entities2.addEntities(var10, stringArrayArray3);
      stringArrayArray3 = APOS_ARRAY;

      entities2.addEntities(var10, stringArrayArray3);
      XML = entities2;
      entities2 = new Entities();
      stringArrayArray3 = BASIC_ARRAY;

      entities2.addEntities(var10, stringArrayArray3);
      stringArrayArray3 = ISO8859_1_ARRAY;

      entities2.addEntities(var10, stringArrayArray3);
      HTML32 = entities2;
      entities2 = new Entities();

      fillWithHtml40Entities(entities2, var12);
      HTML40 = entities2;
   }

   private static Exception a(Exception exception) {
      return exception;
   }
}
