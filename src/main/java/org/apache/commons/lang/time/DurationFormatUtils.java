package org.apache.commons.lang.time;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.text.StrBuilder;

public class DurationFormatUtils {
   public static final String ISO_EXTENDED_FORMAT_PATTERN = "'P'yyyy'Y'M'M'd'DT'H'H'm'M's.S'S'";
   static final Object y = "y";
   static final Object M = "M";
   static final Object d = "d";
   static final Object H = "H";
   static final Object m = "m";
   static final Object s = "s";
   static final Object S = "S";
   private static final long a = 60005755152096L;
   private static final String[] b = new String[]{
      "'P'yyyy'Y'M'M'd'DT'H'H'm'M's.S'S'",
      " 0 hours",
      " 0 seconds",
      " 0 days",
      " 0 hours",
      " 0 seconds",
      " 1 second",
      " 1 hours",
      " 1 days",
      " 1 day",
      " 0 minutes",
      " 0 minutes",
      " 1 minutes",
      "'P'yyyy'Y'M'M'd'DT'H'H'm'M's.S'S'",
      " 1 minute",
      " 1 hour",
      " 0 days",
      "H:mm:ss.SSS",
      " 1 seconds",
      "d' days 'H' hours 'm' minutes 's' seconds'"
   };

   public static String formatDurationHMS(long var0, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue = var9 ^ 6189808597827L;

      java.lang.Long var10004Arg0 = new Long(var0);

      return method_72fb193efac7(var10004Arg0, xorValue, "H:mm:ss.SSS");
   }

   public static String formatDurationISO(long var0, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue2 = var9 ^ 133344690029898L;

      final boolean var10005Arg3 = false;
      java.lang.Long var10005Arg2 = new Long(xorValue2);

      java.lang.Long var10005Arg0 = new Long(var0);

      return formatDuration(var10005Arg0, "'P'yyyy'Y'M'M'd'DT'H'H'm'M's.S'S'", var10005Arg2, var10005Arg3);
   }

   public static String method_72fb193efac7(long var0, long var2, String var4) {
      long var10 = var2;

      var10 = a ^ var10;
      long xorValue3 = var10 ^ 97190900398112L;

      final boolean var10005Arg3_ = true;
      java.lang.Long var10005Arg2_ = new Long(xorValue3);

      java.lang.Long var10005Arg0_ = new Long(var0);

      return formatDuration(var10005Arg0_, var4, var10005Arg2_, var10005Arg3_);
   }

   public static String formatDuration(long var0, String var2, long var3, boolean var5) {
      long var9 = var0;

      long var12 = var3;

      var12 = a ^ var12;
      long xorValue4 = var12 ^ 45600187708083L;
      long xorValue5 = var12 ^ 129228356503818L;
      long key = var12 ^ 37459910576100L;

      DurationFormatUtils$Token[] tokens = lexx(var2, xorValue5);
      int var23 = 0;
      int var24 = 0;
      Object var21 = null;
      int var25 = 0;
      int var26 = 0;
      int var27 = 0;

      if (DurationFormatUtils$Token.containsTokenWithValue(tokens, d, key)) {
         var23 = (int)(var9 / 86400000L);
         var9 -= var23 * 86400000L;
      }

      boolean var10000 = DurationFormatUtils$Token.containsTokenWithValue(tokens, H, key);
      if (var12 > 0L) {
         if (var10000) {
            var24 = (int)(var9 / 3600000L);
            var9 -= var24 * 3600000L;
         }

         var10000 = DurationFormatUtils$Token.containsTokenWithValue(tokens, m, key);
      }

      if (var12 >= 0L) {
         if (var10000) {
            var25 = (int)(var9 / 60000L);
            var9 -= var25 * 60000L;
         }

         var10000 = DurationFormatUtils$Token.containsTokenWithValue(tokens, s, key);
      }

      if (var10000) {
         var26 = (int)(var9 / 1000L);
         var9 -= var26 * 1000L;
      }

      Object[] objectArray = (Object[])var21;
      if (var12 > 0L) {
         if (DurationFormatUtils$Token.containsTokenWithValue(tokens, S, key)) {
            var27 = (int)var9;
         }

         Object[] objectArray2 = new Object[]{null, null, null, null, null, null, null, null, null, new Boolean(var5)};
         objectArray2[8] = new Integer(var27);
         objectArray2[7] = new Integer(var26);
         objectArray2[6] = new Integer(var25);
         objectArray2[5] = new Integer(var24);
         objectArray2[4] = new Integer(var23);
         objectArray2[3] = new Integer(0);
         objectArray2[2] = new Integer(0);
         objectArray = objectArray2;
         objectArray2[1] = new Long(xorValue4);
      }

      objectArray[0] = tokens;
      Object[] objectArray3 = objectArray;
      return format(
         (DurationFormatUtils$Token[])objectArray3[0],
         (Long)objectArray3[1],
         (Integer)objectArray3[2],
         (Integer)objectArray3[3],
         (Integer)objectArray3[4],
         (Integer)objectArray3[5],
         (Integer)objectArray3[6],
         (Integer)objectArray3[7],
         (Integer)objectArray3[8],
         (Boolean)objectArray3[9]
      );
   }

   public static String formatDurationWords(long var0, long var2, boolean var4, boolean var5) {
      long var13 = var2;

      var13 = a ^ var13;
      long xorValue6 = var13 ^ 119928681752152L;
      long xorValue7 = var13 ^ 132990679634367L;
      String[] stringArray = b;

      java.lang.Long var10005Arg0__ = new Long(var0);

      String var20 = method_72fb193efac7(var10005Arg0__, xorValue6, "d' days 'H' hours 'm' minutes 's' seconds'");

      if (var4) {
         int var10000;

         var20 = " " + var20;
         stringArray = b;
         final java.lang.String var24Arg0 = var20;

         String var21 = StringUtils.replaceOnce(var24Arg0, " 0 days", "", xorValue7);
         if (var21.length() != var20.length()) {
            var20 = var21;
            stringArray = b;
            final java.lang.String var25Arg0 = var20;

            var21 = StringUtils.replaceOnce(var25Arg0, " 0 hours", "", xorValue7);
            if (var21.length() != var20.length()) {
               var20 = var21;
               stringArray = b;
               final java.lang.String var26Arg0 = var20;

               var21 = StringUtils.replaceOnce(var26Arg0, " 0 minutes", "", xorValue7);
               var20 = var21;
               var10000 = var21.length();
               if (!(var13 <= 0L)) {
                  if (var10000 != var20.length()) {
                     stringArray = b;
                     final java.lang.String var27Arg0 = var21;

                     var20 = StringUtils.replaceOnce(var27Arg0, " 0 seconds", "", xorValue7);
                  }
                  var10000 = var20.length();
               }
            } else {
               var10000 = var20.length();
            }
         } else {
            var10000 = var20.length();
         }

         if (var10000 != 0) {
            var20 = var20.substring(1);
         }
      }

      if (var5) {
         stringArray = b;
         final java.lang.String var28Arg0 = var20;

         String var45 = StringUtils.replaceOnce(var28Arg0, " 0 seconds", "", xorValue7);
         if (var45.length() != var20.length()) {
            var20 = var45;
            stringArray = b;
            final java.lang.String var29Arg0 = var20;

            var45 = StringUtils.replaceOnce(var29Arg0, " 0 minutes", "", xorValue7);
            if (var45.length() != var20.length()) {
               var20 = var45;
               stringArray = b;
               final java.lang.String var30Arg0 = var20;

               var45 = StringUtils.replaceOnce(var30Arg0, " 0 hours", "", xorValue7);
               if (var45.length() != var20.length()) {
                  stringArray = b;
                  final java.lang.String var31Arg0 = var45;

                  var20 = StringUtils.replaceOnce(var31Arg0, " 0 days", "", xorValue7);
               }
            }
         }
      }

      var20 = " " + var20;
      stringArray = b;
      final java.lang.String var32Arg0 = var20;

      var20 = StringUtils.replaceOnce(var32Arg0, " 1 seconds", " 1 second", xorValue7);
      final java.lang.String var33Arg0 = var20;

      var20 = StringUtils.replaceOnce(var33Arg0, " 1 minutes", " 1 minute", xorValue7);
      final java.lang.String var34Arg0 = var20;

      var20 = StringUtils.replaceOnce(var34Arg0, " 1 hours", " 1 hour", xorValue7);
      final java.lang.String var35Arg0 = var20;

      var20 = StringUtils.replaceOnce(var35Arg0, " 1 days", " 1 day", xorValue7);
      return var20.trim();
   }

   public static String formatPeriodISO(long var0, long var2, long var4) {
      long var13 = var4;
      var13 = a ^ var13;
      long xorValue8 = var13 ^ 34604041018778L;

      final boolean var10007Arg4 = false;
      final java.util.TimeZone timeZone = TimeZone.getDefault();
      java.lang.Long var10007Arg3 = new Long(xorValue8);

      java.lang.Long var10007Arg1 = new Long(var2);
      java.lang.Long var10007Arg0 = new Long(var0);

      return formatPeriod(var10007Arg0, var10007Arg1, "'P'yyyy'Y'M'M'd'DT'H'H'm'M's.S'S'", var10007Arg3, var10007Arg4, timeZone);
   }

   public static String method_d26fa53e979c(long var0, long var2, long var4, String var6) {
      long var15 = var4;

      var15 = a ^ var15;
      long xorValue9 = var15 ^ 80541075646270L;

      final boolean var10007Arg4_ = true;
      final java.util.TimeZone timeZone2 = TimeZone.getDefault();
      java.lang.Long var10007Arg3_ = new Long(xorValue9);

      java.lang.Long var10007Arg1_ = new Long(var2);
      java.lang.Long var10007Arg0_ = new Long(var0);

      return formatPeriod(var10007Arg0_, var10007Arg1_, var6, var10007Arg3_, var10007Arg4_, timeZone2);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static String formatPeriod(long var0, long var2, String var4, long var5, boolean var7, TimeZone timeZone3) {
      java.lang.Object[] objectArray4 = null;
      java.lang.Object[] objectArray5 = null;
      boolean var50 = false;
      java.lang.Object[] objectArray6;
      java.lang.Object[] objectArray7 = null;
      java.lang.Object[] objectArray8 = null;

      long var12 = var5;

      var12 = a ^ var12;
      long xorValue10 = var12 ^ 60461939363775L;
      long xorValue11 = var12 ^ 116600457835526L;
      long key2 = var12 ^ 67713015724776L;

      DurationFormatUtils$Token[] tokens2 = lexx(var4, xorValue11);
      Calendar instance = Calendar.getInstance(timeZone3);
      Object var27 = null;
      instance.setTime(new Date(var0));
      Calendar instance2 = Calendar.getInstance(timeZone3);
      instance2.setTime(new Date(var2));
      int var31 = instance2.get(14) - instance.get(14);
      int var32 = instance2.get(13) - instance.get(13);
      int var33 = instance2.get(12) - instance.get(12);
      int var34 = instance2.get(11) - instance.get(11);
      int var35 = instance2.get(5) - instance.get(5);
      int var36 = instance2.get(2) - instance.get(2);
      int var37 = instance2.get(1) - instance.get(1);

      int var53 = 0;

      boolean skipRemainingNormalization7 = false;

      boolean skipRemainingNormalization6 = false;

      boolean skipRemainingNormalization5 = false;

      boolean skipRemainingNormalization4 = false;

      boolean skipRemainingNormalization3 = false;

      boolean skipRemainingNormalization2 = false;

      boolean skipRemainingNormalization1 = false;

      boolean skipRemainingNormalization = false;

      while (true) {
         boolean stopEntry = false;
         if (var31 < 0) {
            var31 += 1000;
            var32--;
            if (var12 > 0L) {
               continue;
            }
            break;
         }

         while (true) {
            if (var32 >= 0) { stopEntry = true; break; }
            var32 += 60;
            var33--;
            if (var12 <= 0L) {
               skipRemainingNormalization = true; break;
            }

            if (skipRemainingNormalization) { break; }
         }
         if (skipRemainingNormalization || stopEntry) { break; }
      }
      if (!skipRemainingNormalization) {
         while (true) {
            if (var12 > 0L) {
               if (var33 >= 0) {
                  break;
               }

               var33 += 60;
               var34--;
            }
            objectArray4 = (Object[])var27;
            if (var12 < 0L) {
               skipRemainingNormalization1 = true; break;
            }

            if (skipRemainingNormalization1) { break; }
         }
      }

      if (!skipRemainingNormalization1) {
         while (true) {
            if (var12 > 0L) {
               if (var34 >= 0) {
                  Object[] objectArray9 = new Object[]{null, M, new Long(key2)};
                  objectArray4 = objectArray9;
                  objectArray9[0] = tokens2;
                  break;
               }

               var34 += 24;
               var35--;
            }
            objectArray5 = (Object[])var27;
            if (var12 < 0L) {
               skipRemainingNormalization2 = true; break;
            }

            if (skipRemainingNormalization2) { break; }
         }
      }

      if (!skipRemainingNormalization2) {
         Object[] objectArray10 = objectArray4;
         var50 = DurationFormatUtils$Token.containsTokenWithValue((DurationFormatUtils$Token[])objectArray10[0], objectArray10[1], (Long)objectArray10[2]);
         if (var12 <= 0L) {
            skipRemainingNormalization3 = true;
         }
         if (!skipRemainingNormalization3) {
            if (var50) {
               while (true) {
                  if (var35 < 0) {
                     var35 += instance.getActualMaximum(5);
                     var36--;
                     instance.add(2, 1);
                     objectArray6 = (Object[])var27;

                     continue;
                  }

                  while (var36 < 0) {
                     var36 += 12;
                     var37--;
                     objectArray7 = (Object[])var27;
                  }

                  Object[] objectArray11 = new Object[]{null, y, new Long(key2)};
                  objectArray6 = objectArray11;
                  objectArray11[0] = tokens2;
                  break;
               }
               Object[] objectArray12 = objectArray6;
               if (DurationFormatUtils$Token.containsTokenWithValue((DurationFormatUtils$Token[])objectArray12[0], objectArray12[1], (Long)objectArray12[2])) {
                  Object[] objectArray13 = new Object[]{null, d, new Long(key2)};
                  objectArray7 = objectArray13;
                  objectArray13[0] = tokens2;
                  skipRemainingNormalization5 = true;
               }
               if (!skipRemainingNormalization5) {
                  var53 = var37;
                  if (var37 == 0) {
                     skipRemainingNormalization4 = true;
                  }
                  if (!skipRemainingNormalization4) {
                     while (true) {
                        if (var37 == 0) {
                           skipRemainingNormalization4 = true; break;
                        }
                        if (skipRemainingNormalization4) { break; }
                        var36 += 12 * var37;
                        var37 = 0;
                     }
                  }
               }
            }
            if (!skipRemainingNormalization5 && !skipRemainingNormalization4) {
               Object[] objectArray14 = new Object[]{null, y, new Long(key2)};
               objectArray5 = objectArray14;
               objectArray14[0] = tokens2;
            }
         }
      }

      if (!skipRemainingNormalization5 && !skipRemainingNormalization4 && !skipRemainingNormalization3) {
         Object[] objectArray15 = objectArray5;
         var50 = DurationFormatUtils$Token.containsTokenWithValue((DurationFormatUtils$Token[])objectArray15[0], objectArray15[1], (Long)objectArray15[2]);
      }

      if (!skipRemainingNormalization5 && !skipRemainingNormalization4) {
         if (!var50) {
            int var38 = instance2.get(1);
            if (var36 < 0) {
               var38--;
            }

            while (true) {
               int var55 = instance.get(1);
               int var10001 = var38;
               if (var12 > 0L) {
                  if (var55 == var38) {
                     var37 = 0;
                     break;
                  }

                  var55 = var35;
                  var10001 = instance.getActualMaximum(6) - instance.get(6);
               }

               var35 = var55 + var10001;

               int var56 = ((instance instanceof GregorianCalendar) ? 1 : 0);

               if (var12 >= 0L) {
                  if (var56 != 0 && instance.get(2) == 1 && instance.get(5) == 29) {
                     var35++;
                  }

                  instance.add(1, 1);
                  var56 = var35;
               }

               var35 = var56 + instance.get(6);
            }
         }
         while (true) {
            int var57 = instance.get(2);
            int var60 = instance2.get(2);
            if (var12 > 0L) {
               if (var57 == var60) {
                  var36 = 0;
                  var53 = var35;
                  break;
               }

               var57 = var35;
               var60 = instance.getActualMaximum(5);
            }

            var53 = var57 + var60;
            if (var12 < 0L) {
               break;
            }

            var35 = var53;
            instance.add(2, 1);
         }
         while (true) {
            if (var12 > 0L) {
               if (var53 >= 0) {
                  break;
               }

               var53 = var35 + instance.getActualMaximum(5);
            }
            var35 = var53;
            var36--;
            instance.add(2, 1);
            objectArray8 = (Object[])var27;
            if (var12 <= 0L) {
               skipRemainingNormalization6 = true; break;
            }
            if (skipRemainingNormalization6) { break; }
            var53 = var35;
         }
      }

      if (!skipRemainingNormalization6 && !skipRemainingNormalization5) {
         Object[] objectArray16 = new Object[]{null, d, new Long(key2)};
         objectArray7 = objectArray16;
         objectArray16[0] = tokens2;
      }

      if (!skipRemainingNormalization6) {
         Object[] objectArray17 = objectArray7;
         var53 = (DurationFormatUtils$Token.containsTokenWithValue((DurationFormatUtils$Token[])objectArray17[0], objectArray17[1], (Long)objectArray17[2]) ? 1 : 0);
         if (var12 < 0L) {
            skipRemainingNormalization7 = true;
         }
         if (!skipRemainingNormalization7) {
            if (var53 == 0) {
               var34 += 24 * var35;
               var35 = 0;
            }
            Object[] objectArray18 = new Object[]{null, H, new Long(key2)};
            objectArray8 = objectArray18;
            objectArray18[0] = tokens2;
         }
      }

      if (!skipRemainingNormalization7) {
         Object[] objectArray19 = objectArray8;
         var53 = (DurationFormatUtils$Token.containsTokenWithValue((DurationFormatUtils$Token[])objectArray19[0], objectArray19[1], (Long)objectArray19[2]) ? 1 : 0);
      }

      if (var12 >= 0L) {
         if (var53 == 0) {
            var33 += 60 * var34;
            var34 = 0;
         }

         final java.lang.Object target = m;

         var53 = (DurationFormatUtils$Token.containsTokenWithValue(tokens2, target, key2) ? 1 : 0);
      }

      if (var53 == 0) {
         var32 += 60 * var33;
         var33 = 0;
      }

      Object[] objectArray20 = (Object[])var27;
      if (var12 >= 0L) {
         if (!DurationFormatUtils$Token.containsTokenWithValue(tokens2, s, key2)) {
            var31 += 1000 * var32;
            var32 = 0;
         }

         Object[] objectArray21 = new Object[]{null, null, null, null, null, null, null, null, null, new Boolean(var7)};
         objectArray21[8] = new Integer(var31);
         objectArray21[7] = new Integer(var32);
         objectArray21[6] = new Integer(var33);
         objectArray21[5] = new Integer(var34);
         objectArray21[4] = new Integer(var35);
         objectArray21[3] = new Integer(var36);
         objectArray21[2] = new Integer(var37);
         objectArray20 = objectArray21;
         objectArray21[1] = new Long(xorValue10);
      }

      objectArray20[0] = tokens2;
      Object[] objectArray22 = objectArray20;
      return format(
         (DurationFormatUtils$Token[])objectArray22[0],
         (Long)objectArray22[1],
         (Integer)objectArray22[2],
         (Integer)objectArray22[3],
         (Integer)objectArray22[4],
         (Integer)objectArray22[5],
         (Integer)objectArray22[6],
         (Integer)objectArray22[7],
         (Integer)objectArray22[8],
         (Boolean)objectArray22[9]
      );
   }

   static String format(
      DurationFormatUtils$Token[] durationFormatUtils$TokenArray, long var1, int var3, int var4, int var5, int var6, int var7, int var8, int var9, boolean var10
   ) {
      long var19 = var1;

      int var21 = var9;

      var19 = a ^ var19;
      long xorValue12 = var19 ^ 108594262830364L;
      long xorValue13 = var19 ^ 25501301481782L;
      StrBuilder strBuilder = new StrBuilder();
      boolean var31 = false;
      Object var29 = null;

      for (DurationFormatUtils$Token durationFormatUtils$Token : durationFormatUtils$TokenArray) {
         Object value = durationFormatUtils$Token.getValue();

         int count = durationFormatUtils$Token.getCount();
         Object var10000 = value;
         Object var10001 = var29;
         if (var19 > 0L) {
            if (value instanceof StringBuffer) {
               strBuilder.method_3b70779378b4(xorValue13, value.toString());

               continue;
            }

            var10000 = value;
            var10001 = y;
         }

         if (var19 > 0L) {
            if (var10000 == var10001) {
               if (var10) {
                  var10001 = Integer.toString(var3);
                  java.lang.Object var80Arg0 = null;
                  java.lang.Integer var80Arg1 = null;
                  java.lang.Integer var80Arg2 = null;

                  var80Arg2 = new Integer(48);
                  var80Arg1 = new Integer(count);
                  var80Arg0 = var10001;

                  var10001 = StringUtils.method_32010152613b((String)var80Arg0, var80Arg1, var80Arg2, xorValue12);
               } else {
                  var10001 = Integer.toString(var3);
               }

               strBuilder.method_3b70779378b4(xorValue13, (String)var10001);
               var31 = false;

               continue;
            }

            var10000 = value;
            var10001 = M;
         }

         if (var19 >= 0L) {
            if (var10000 == var10001) {
               if (var10) {
                  var10001 = Integer.toString(var4);
                  java.lang.Object var79Arg0 = null;
                  java.lang.Integer var79Arg1 = null;
                  java.lang.Integer var79Arg2 = null;

                  var79Arg2 = new Integer(48);
                  var79Arg1 = new Integer(count);
                  var79Arg0 = var10001;

                  var10001 = StringUtils.method_32010152613b((String)var79Arg0, var79Arg1, var79Arg2, xorValue12);
               } else {
                  var10001 = Integer.toString(var4);
               }

               strBuilder.method_3b70779378b4(xorValue13, (String)var10001);
               var31 = false;

               continue;
            }

            var10000 = value;
            var10001 = d;
         }

         if (var19 > 0L) {
            if (var10000 == var10001) {
               if (var10) {
                  var10001 = Integer.toString(var5);
                  java.lang.Object var78Arg0 = null;
                  java.lang.Integer var78Arg1 = null;
                  java.lang.Integer var78Arg2 = null;

                  var78Arg2 = new Integer(48);
                  var78Arg1 = new Integer(count);
                  var78Arg0 = var10001;

                  var10001 = StringUtils.method_32010152613b((String)var78Arg0, var78Arg1, var78Arg2, xorValue12);
               } else {
                  var10001 = Integer.toString(var5);
               }

               strBuilder.method_3b70779378b4(xorValue13, (String)var10001);
               var31 = false;

               continue;
            }

            var10000 = value;
            var10001 = H;
         }

         if (var19 >= 0L) {
            if (var10000 == var10001) {
               if (var10) {
                  var10001 = Integer.toString(var6);
                  java.lang.Object var77Arg0 = null;
                  java.lang.Integer var77Arg1 = null;
                  java.lang.Integer var77Arg2 = null;

                  var77Arg2 = new Integer(48);
                  var77Arg1 = new Integer(count);
                  var77Arg0 = var10001;

                  var10001 = StringUtils.method_32010152613b((String)var77Arg0, var77Arg1, var77Arg2, xorValue12);
               } else {
                  var10001 = Integer.toString(var6);
               }

               strBuilder.method_3b70779378b4(xorValue13, (String)var10001);
               var31 = false;

               continue;
            }

            var10000 = value;
            var10001 = m;
         }

         if (var19 > 0L) {
            if (var10000 == var10001) {
               if (var10) {
                  var10001 = Integer.toString(var7);
                  java.lang.Object var76Arg0 = null;
                  java.lang.Integer var76Arg1 = null;
                  java.lang.Integer var76Arg2 = null;

                  var76Arg2 = new Integer(48);
                  var76Arg1 = new Integer(count);
                  var76Arg0 = var10001;

                  var10001 = StringUtils.method_32010152613b((String)var76Arg0, var76Arg1, var76Arg2, xorValue12);
               } else {
                  var10001 = Integer.toString(var7);
               }

               strBuilder.method_3b70779378b4(xorValue13, (String)var10001);
               var31 = false;

               continue;
            }

            var10000 = value;
            var10001 = s;
         }

         if (var10000 == var10001) {
            if (var10) {
               var10001 = Integer.toString(var8);
               java.lang.Object var10006Arg0 = null;
               java.lang.Integer var10006Arg1 = null;
               java.lang.Integer var10006Arg2 = null;

               var10006Arg2 = new Integer(48);
               var10006Arg1 = new Integer(count);
               var10006Arg0 = var10001;

               var10001 = StringUtils.method_32010152613b((String)var10006Arg0, var10006Arg1, var10006Arg2, xorValue12);
            } else {
               var10001 = Integer.toString(var8);
            }

            strBuilder.method_3b70779378b4(xorValue13, (String)var10001);
            var31 = true;

            continue;
         }

         var10000 = value;
         var10001 = S;

         if (var10000 == var10001) {
            {
               {
                  boolean var58 = var31;
                  if (var19 < 0L) {
                     if (var58) {
                        var10000 = Integer.toString(var21);
                        java.lang.Object var10005Arg0___ = null;
                        java.lang.Integer var10005Arg1___ = null;
                        java.lang.Integer var10005Arg2___ = null;

                        var10005Arg2___ = new Integer(48);
                        var10005Arg1___ = new Integer(count);
                        var10005Arg0___ = var10000;

                        var10000 = StringUtils.method_32010152613b((String)var10005Arg0___, var10005Arg1___, var10005Arg2___, xorValue12);
                     } else {
                        var10000 = Integer.toString(var21);
                     }
                     String var37 = (String)var10000;
                     strBuilder.method_3b70779378b4(xorValue13, var37.substring(1));
                  } else { if (var31) {
                        var21 += 1000;
                        var58 = var10;
                        if (var58) {
                           var10000 = Integer.toString(var21);
                           java.lang.Object var10005Arg0___ = null;
                           java.lang.Integer var10005Arg1___ = null;
                           java.lang.Integer var10005Arg2___ = null;

                           var10005Arg2___ = new Integer(48);
                           var10005Arg1___ = new Integer(count);
                           var10005Arg0___ = var10000;

                           var10000 = StringUtils.method_32010152613b((String)var10005Arg0___, var10005Arg1___, var10005Arg2___, xorValue12);
                        } else {
                           var10000 = Integer.toString(var21);
                        }
                        String var37 = (String)var10000;
                        strBuilder.method_3b70779378b4(xorValue13, var37.substring(1));

                        var31 = false;
                        continue;
                     } }
               }

               if (var10) {
                  var10001 = Integer.toString(var21);
                  java.lang.Object var75Arg0 = null;
                  java.lang.Integer var75Arg1 = null;
                  java.lang.Integer var75Arg2 = null;

                  var75Arg2 = new Integer(48);
                  var75Arg1 = new Integer(count);
                  var75Arg0 = var10001;

                  var10001 = StringUtils.method_32010152613b((String)var75Arg0, var75Arg1, var75Arg2, xorValue12);
               } else {
                  var10001 = Integer.toString(var21);
               }

               strBuilder.method_3b70779378b4(xorValue13, (String)var10001);
            }

            var31 = false;
         }
      }

      return strBuilder.toString();
   }

   static DurationFormatUtils$Token[] lexx(String var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      char[] charArray = var0.toCharArray();
      ArrayList arrayList = new ArrayList(charArray.length);
      byte var12 = 0;
      StringBuffer stringBuffer = null;
      DurationFormatUtils$Token durationFormatUtils$Token2 = null;
      Object var9 = null;

      for (char var17 : charArray) {
         char var10000 = (char)var12;
         if (var6 > 0L) {
            if (var12 != 0) {
               var10000 = var17;
               if (var10000 != '\'') {
                  stringBuffer.append(var17);

                  continue;
               }
            }
         } else {
            if (var10000 != '\'') {
               stringBuffer.append(var17);

               continue;
            }
         }

         Object var24;

         Object var18 = null;
         char var23 = var17;
         if (var6 > 0L) {
            switch (var17) {
               case '\'':
               var23 = (char)var12;
               break;
               case 'H':
               var18 = H;
               {
                  if (var6 >= 0L && var18 != null) {
                     DurationFormatUtils$Token durationFormatUtils$Token3Continuation6 = durationFormatUtils$Token2;

                     if (durationFormatUtils$Token2 != null) {
                        durationFormatUtils$Token3Continuation6 = durationFormatUtils$Token2;

                        if (durationFormatUtils$Token2.getValue() == var18) {
                           durationFormatUtils$Token2.increment();
                        } else {
                           durationFormatUtils$Token3Continuation6 = new DurationFormatUtils$Token(var18);
                           DurationFormatUtils$Token durationFormatUtils$Token4Continuation7 = durationFormatUtils$Token3Continuation6;
                           arrayList.add(durationFormatUtils$Token4Continuation7);
                           durationFormatUtils$Token2 = durationFormatUtils$Token4Continuation7;
                        }
                     } else {
                        durationFormatUtils$Token3Continuation6 = new DurationFormatUtils$Token(var18);

                        DurationFormatUtils$Token durationFormatUtils$Token4Continuation9 = durationFormatUtils$Token3Continuation6;
                        arrayList.add(durationFormatUtils$Token4Continuation9);
                        durationFormatUtils$Token2 = durationFormatUtils$Token4Continuation9;
                     }

                     stringBuffer = null;
                  }
                  continue;
               }
               case 'M':
               var18 = M;
               {
                  if (var6 >= 0L && var18 != null) {
                     DurationFormatUtils$Token durationFormatUtils$Token3Continuation10 = durationFormatUtils$Token2;

                     if (durationFormatUtils$Token2 != null) {
                        durationFormatUtils$Token3Continuation10 = durationFormatUtils$Token2;

                        if (durationFormatUtils$Token2.getValue() == var18) {
                           durationFormatUtils$Token2.increment();
                        } else {
                           durationFormatUtils$Token3Continuation10 = new DurationFormatUtils$Token(var18);
                           DurationFormatUtils$Token durationFormatUtils$Token4Continuation11 = durationFormatUtils$Token3Continuation10;
                           arrayList.add(durationFormatUtils$Token4Continuation11);
                           durationFormatUtils$Token2 = durationFormatUtils$Token4Continuation11;
                        }
                     } else {
                        durationFormatUtils$Token3Continuation10 = new DurationFormatUtils$Token(var18);

                        DurationFormatUtils$Token durationFormatUtils$Token4Continuation13 = durationFormatUtils$Token3Continuation10;
                        arrayList.add(durationFormatUtils$Token4Continuation13);
                        durationFormatUtils$Token2 = durationFormatUtils$Token4Continuation13;
                     }

                     stringBuffer = null;
                  }
                  continue;
               }
               case 'S':
               var18 = S;
               {
                  if (var6 >= 0L && var18 != null) {
                     DurationFormatUtils$Token durationFormatUtils$Token3Continuation14 = durationFormatUtils$Token2;

                     if (durationFormatUtils$Token2 != null) {
                        durationFormatUtils$Token3Continuation14 = durationFormatUtils$Token2;

                        if (durationFormatUtils$Token2.getValue() == var18) {
                           durationFormatUtils$Token2.increment();
                        } else {
                           durationFormatUtils$Token3Continuation14 = new DurationFormatUtils$Token(var18);
                           DurationFormatUtils$Token durationFormatUtils$Token4Continuation15 = durationFormatUtils$Token3Continuation14;
                           arrayList.add(durationFormatUtils$Token4Continuation15);
                           durationFormatUtils$Token2 = durationFormatUtils$Token4Continuation15;
                        }
                     } else {
                        durationFormatUtils$Token3Continuation14 = new DurationFormatUtils$Token(var18);

                        DurationFormatUtils$Token durationFormatUtils$Token4Continuation17 = durationFormatUtils$Token3Continuation14;
                        arrayList.add(durationFormatUtils$Token4Continuation17);
                        durationFormatUtils$Token2 = durationFormatUtils$Token4Continuation17;
                     }

                     stringBuffer = null;
                  }
                  continue;
               }
               case 'd':
               var18 = d;
               {
                  if (var6 >= 0L && var18 != null) {
                     DurationFormatUtils$Token durationFormatUtils$Token3Continuation18 = durationFormatUtils$Token2;

                     if (durationFormatUtils$Token2 != null) {
                        durationFormatUtils$Token3Continuation18 = durationFormatUtils$Token2;

                        if (durationFormatUtils$Token2.getValue() == var18) {
                           durationFormatUtils$Token2.increment();
                        } else {
                           durationFormatUtils$Token3Continuation18 = new DurationFormatUtils$Token(var18);
                           DurationFormatUtils$Token durationFormatUtils$Token4Continuation19 = durationFormatUtils$Token3Continuation18;
                           arrayList.add(durationFormatUtils$Token4Continuation19);
                           durationFormatUtils$Token2 = durationFormatUtils$Token4Continuation19;
                        }
                     } else {
                        durationFormatUtils$Token3Continuation18 = new DurationFormatUtils$Token(var18);

                        DurationFormatUtils$Token durationFormatUtils$Token4Continuation21 = durationFormatUtils$Token3Continuation18;
                        arrayList.add(durationFormatUtils$Token4Continuation21);
                        durationFormatUtils$Token2 = durationFormatUtils$Token4Continuation21;
                     }

                     stringBuffer = null;
                  }
                  continue;
               }
               case 'm':
               var18 = m;
               {
                  if (var6 >= 0L && var18 != null) {
                     DurationFormatUtils$Token durationFormatUtils$Token3Continuation22 = durationFormatUtils$Token2;

                     if (durationFormatUtils$Token2 != null) {
                        durationFormatUtils$Token3Continuation22 = durationFormatUtils$Token2;

                        if (durationFormatUtils$Token2.getValue() == var18) {
                           durationFormatUtils$Token2.increment();
                        } else {
                           durationFormatUtils$Token3Continuation22 = new DurationFormatUtils$Token(var18);
                           DurationFormatUtils$Token durationFormatUtils$Token4Continuation23 = durationFormatUtils$Token3Continuation22;
                           arrayList.add(durationFormatUtils$Token4Continuation23);
                           durationFormatUtils$Token2 = durationFormatUtils$Token4Continuation23;
                        }
                     } else {
                        durationFormatUtils$Token3Continuation22 = new DurationFormatUtils$Token(var18);

                        DurationFormatUtils$Token durationFormatUtils$Token4Continuation25 = durationFormatUtils$Token3Continuation22;
                        arrayList.add(durationFormatUtils$Token4Continuation25);
                        durationFormatUtils$Token2 = durationFormatUtils$Token4Continuation25;
                     }

                     stringBuffer = null;
                  }
                  continue;
               }
               case 's':
               var18 = s;
               {
                  if (var6 >= 0L && var18 != null) {
                     DurationFormatUtils$Token durationFormatUtils$Token3Continuation26 = durationFormatUtils$Token2;

                     if (durationFormatUtils$Token2 != null) {
                        durationFormatUtils$Token3Continuation26 = durationFormatUtils$Token2;

                        if (durationFormatUtils$Token2.getValue() == var18) {
                           durationFormatUtils$Token2.increment();
                        } else {
                           durationFormatUtils$Token3Continuation26 = new DurationFormatUtils$Token(var18);
                           DurationFormatUtils$Token durationFormatUtils$Token4Continuation27 = durationFormatUtils$Token3Continuation26;
                           arrayList.add(durationFormatUtils$Token4Continuation27);
                           durationFormatUtils$Token2 = durationFormatUtils$Token4Continuation27;
                        }
                     } else {
                        durationFormatUtils$Token3Continuation26 = new DurationFormatUtils$Token(var18);

                        DurationFormatUtils$Token durationFormatUtils$Token4Continuation29 = durationFormatUtils$Token3Continuation26;
                        arrayList.add(durationFormatUtils$Token4Continuation29);
                        durationFormatUtils$Token2 = durationFormatUtils$Token4Continuation29;
                     }

                     stringBuffer = null;
                  }
                  continue;
               }
               case 'y':
               var24 = y;
               {
                  var18 = var24;
                  if (var6 >= 0L && var18 != null) {
                     DurationFormatUtils$Token durationFormatUtils$Token3Continuation13 = durationFormatUtils$Token2;

                     if (durationFormatUtils$Token2 != null) {
                        durationFormatUtils$Token3Continuation13 = durationFormatUtils$Token2;

                        if (durationFormatUtils$Token2.getValue() == var18) {
                           durationFormatUtils$Token2.increment();
                        } else {
                           durationFormatUtils$Token3Continuation13 = new DurationFormatUtils$Token(var18);
                           DurationFormatUtils$Token durationFormatUtils$Token4Continuation14 = durationFormatUtils$Token3Continuation13;
                           arrayList.add(durationFormatUtils$Token4Continuation14);
                           durationFormatUtils$Token2 = durationFormatUtils$Token4Continuation14;
                        }
                     } else {
                        durationFormatUtils$Token3Continuation13 = new DurationFormatUtils$Token(var18);

                        DurationFormatUtils$Token durationFormatUtils$Token4Continuation16 = durationFormatUtils$Token3Continuation13;
                        arrayList.add(durationFormatUtils$Token4Continuation16);
                        durationFormatUtils$Token2 = durationFormatUtils$Token4Continuation16;
                     }

                     stringBuffer = null;
                  }
                  continue;
               }
               default:
               if (stringBuffer == null) {
                  stringBuffer = new StringBuffer();
                  arrayList.add(new DurationFormatUtils$Token(stringBuffer));
               }

               stringBuffer.append(var17);
               {
                  if (var6 >= 0L && var18 != null) {
                     DurationFormatUtils$Token durationFormatUtils$Token3Continuation30 = durationFormatUtils$Token2;

                     if (durationFormatUtils$Token2 != null) {
                        durationFormatUtils$Token3Continuation30 = durationFormatUtils$Token2;

                        if (durationFormatUtils$Token2.getValue() == var18) {
                           durationFormatUtils$Token2.increment();
                        } else {
                           durationFormatUtils$Token3Continuation30 = new DurationFormatUtils$Token(var18);
                           DurationFormatUtils$Token durationFormatUtils$Token4Continuation31 = durationFormatUtils$Token3Continuation30;
                           arrayList.add(durationFormatUtils$Token4Continuation31);
                           durationFormatUtils$Token2 = durationFormatUtils$Token4Continuation31;
                        }
                     } else {
                        durationFormatUtils$Token3Continuation30 = new DurationFormatUtils$Token(var18);

                        DurationFormatUtils$Token durationFormatUtils$Token4Continuation33 = durationFormatUtils$Token3Continuation30;
                        arrayList.add(durationFormatUtils$Token4Continuation33);
                        durationFormatUtils$Token2 = durationFormatUtils$Token4Continuation33;
                     }

                     stringBuffer = null;
                  }
                  continue;
               }
            }
         }

         if (var23 != 0) {
            stringBuffer = null;
            var12 = 0;

            if (var6 >= 0L && var18 != null) {
               DurationFormatUtils$Token durationFormatUtils$Token3Continuation34 = durationFormatUtils$Token2;

               if (durationFormatUtils$Token2 != null) {
                  durationFormatUtils$Token3Continuation34 = durationFormatUtils$Token2;
                  if (!(var6 <= 0L)) {
                     if (durationFormatUtils$Token2.getValue() == var18) {
                        durationFormatUtils$Token2.increment();
                     } else {
                        durationFormatUtils$Token3Continuation34 = new DurationFormatUtils$Token(var18);
                        DurationFormatUtils$Token durationFormatUtils$Token4Continuation35 = durationFormatUtils$Token3Continuation34;
                        arrayList.add(durationFormatUtils$Token4Continuation35);
                        durationFormatUtils$Token2 = durationFormatUtils$Token4Continuation35;
                     }
                  } else {
                     DurationFormatUtils$Token durationFormatUtils$Token4Continuation36 = durationFormatUtils$Token3Continuation34;
                     arrayList.add(durationFormatUtils$Token4Continuation36);
                     durationFormatUtils$Token2 = durationFormatUtils$Token4Continuation36;
                  }
               } else {
                  durationFormatUtils$Token3Continuation34 = new DurationFormatUtils$Token(var18);

                  DurationFormatUtils$Token durationFormatUtils$Token4Continuation37 = durationFormatUtils$Token3Continuation34;
                  arrayList.add(durationFormatUtils$Token4Continuation37);
                  durationFormatUtils$Token2 = durationFormatUtils$Token4Continuation37;
               }

               stringBuffer = null;
            }
            continue;
         }

         stringBuffer = new StringBuffer();
         arrayList.add(new DurationFormatUtils$Token(stringBuffer));
         var12 = 1;
         var24 = var9;
         if (var6 >= 0L) {
            if (var6 >= 0L && var18 != null) {
               DurationFormatUtils$Token durationFormatUtils$Token3Continuation38 = durationFormatUtils$Token2;

               if (durationFormatUtils$Token2 != null) {
                  durationFormatUtils$Token3Continuation38 = durationFormatUtils$Token2;
                  if (!(var6 <= 0L)) {
                     if (durationFormatUtils$Token2.getValue() == var18) {
                        durationFormatUtils$Token2.increment();
                     } else {
                        durationFormatUtils$Token3Continuation38 = new DurationFormatUtils$Token(var18);
                        DurationFormatUtils$Token durationFormatUtils$Token4Continuation39 = durationFormatUtils$Token3Continuation38;
                        arrayList.add(durationFormatUtils$Token4Continuation39);
                        durationFormatUtils$Token2 = durationFormatUtils$Token4Continuation39;
                     }
                  } else {
                     DurationFormatUtils$Token durationFormatUtils$Token4Continuation40 = durationFormatUtils$Token3Continuation38;
                     arrayList.add(durationFormatUtils$Token4Continuation40);
                     durationFormatUtils$Token2 = durationFormatUtils$Token4Continuation40;
                  }
               } else {
                  durationFormatUtils$Token3Continuation38 = new DurationFormatUtils$Token(var18);

                  DurationFormatUtils$Token durationFormatUtils$Token4Continuation41 = durationFormatUtils$Token3Continuation38;
                  arrayList.add(durationFormatUtils$Token4Continuation41);
                  durationFormatUtils$Token2 = durationFormatUtils$Token4Continuation41;
               }

               stringBuffer = null;
            }
            continue;
         }

         var18 = var24;
      }

      return ((org.apache.commons.lang.time.DurationFormatUtils$Token[]) arrayList.toArray(new DurationFormatUtils$Token[arrayList.size()]));
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
