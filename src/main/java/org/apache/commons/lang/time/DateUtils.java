package org.apache.commons.lang.time;

import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.TimeZone;
import org.apache.commons.lang.StringUtils;

public class DateUtils {
   public static final TimeZone UTC_TIME_ZONE = TimeZone.getTimeZone("GMT");
   public static final long MILLIS_PER_SECOND = 1000L;
   public static final long MILLIS_PER_MINUTE = 60000L;
   public static final long MILLIS_PER_HOUR = 3600000L;
   public static final long MILLIS_PER_DAY = 86400000L;
   public static final int SEMI_MONTH = 1001;
   private static final int[][] fields = new int[][]{{14}, {13}, {12}, {11, 10}, {5, 5, 9}, {2, 1001}, {1}, {0}};
   public static final int RANGE_WEEK_SUNDAY = 1;
   public static final int RANGE_WEEK_MONDAY = 2;
   public static final int RANGE_WEEK_RELATIVE = 3;
   public static final int RANGE_WEEK_CENTER = 4;
   public static final int RANGE_MONTH_SUNDAY = 5;
   public static final int RANGE_MONTH_MONDAY = 6;
   private static final int MODIFY_TRUNCATE = 0;
   private static final int MODIFY_ROUND = 1;
   private static final int MODIFY_CEILING = 2;
   /** @deprecated */
   public static final int MILLIS_IN_SECOND = 1000;
   /** @deprecated */
   public static final int MILLIS_IN_MINUTE = 60000;
   /** @deprecated */
   public static final int MILLIS_IN_HOUR = 3600000;
   /** @deprecated */
   public static final int MILLIS_IN_DAY = 86400000;
   private static final long a = 87402596038962L;
   private static final String[] b = new String[]{
      "The field ",
      "The fragment ",
      "ZZ",
      " is not valid.",
      "The range style ",
      " is not supported",
      " cannot be represented is milleseconds",
      "The date must not be null",
      "The date must not be null",
      "Could not truncate ",
      "The unit ",
      "ZZ",
      "GMT",
      "Calendar value too large for accurate calculations",
      " is not supported",
      "Could not find ceiling of for type: ",
      "Date and Patterns must not be null",
      "Unable to parse the date: ",
      "Could not round ",
      "Could not iterate based on "
   };

   public static boolean isSameDay(long var0, Date date2, Date date3) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue = var7 ^ 2428879095199L;
      if (date2 != null) {
         Calendar instance = Calendar.getInstance();
         instance.setTime(date2);
         Calendar instance2 = Calendar.getInstance();
         instance2.setTime(date3);

         return method_876b3faeaf1e(instance, instance2, xorValue);
      }

      throw new IllegalArgumentException("The date must not be null");
   }

   public static boolean method_876b3faeaf1e(Calendar calendar, Calendar calendar2, long var2) {
      long var9 = var2;
      var9 = a ^ var9;

      if (calendar != null) {
         Calendar calendar3 = calendar2;
         if (var9 >= 0L) {
            if (calendar2 == null) {
               throw new IllegalArgumentException("The date must not be null");
            }

            calendar3 = calendar;
         }

         int var13 = calendar3.get(0);
         int var10001 = calendar2.get(0);
         if (var9 >= 0L) {
            if (var13 != var10001) {
               return false;
            }

            var13 = calendar.get(1);
            var10001 = calendar2.get(1);
         }

         return var13 == var10001 && calendar.get(6) == calendar2.get(6);
      }

      throw new IllegalArgumentException("The date must not be null");
   }

   public static boolean isSameInstant(Date date4, long var1, Date date5) {
      long var8 = var1;

      var8 = a ^ var8;
      if (date4 != null) {
         Date date6 = date5;
         if (var8 > 0L) {
            if (date5 == null) {
               throw new IllegalArgumentException("The date must not be null");
            }

            date6 = date4;
         }

         return date6.getTime() == date5.getTime();
      }

      throw new IllegalArgumentException("The date must not be null");
   }

   public static boolean method_8815c52b06f4(long var0, Calendar calendar4, Calendar calendar5) {
      long var9 = var0;

      var9 = a ^ var9;
      if (calendar4 != null) {
         Calendar calendar6 = calendar5;
         if (var9 > 0L) {
            if (calendar5 == null) {
               throw new IllegalArgumentException("The date must not be null");
            }

            calendar6 = calendar4;
         }

         return calendar6.getTime().getTime() == calendar5.getTime().getTime();
      }

      throw new IllegalArgumentException("The date must not be null");
   }

   public static boolean isSameLocalTime(long var0, Calendar calendar7, Calendar calendar8) {
      long var9 = var0;

      var9 = a ^ var9;

      if (calendar7 != null) {
         Calendar calendar9 = calendar8;
         if (var9 > 0L) {
            if (calendar8 == null) {
               throw new IllegalArgumentException("The date must not be null");
            }

            calendar9 = calendar7;
         }

         int var13 = calendar9.get(14);
         int var10001 = calendar8.get(14);
         if (var9 >= 0L) {
            if (var13 != var10001) {
               return false;
            }

            var13 = calendar7.get(13);
            var10001 = calendar8.get(13);
         }

         if (var9 >= 0L) {
            if (var13 != var10001) {
               return false;
            }

            var13 = calendar7.get(12);
            var10001 = calendar8.get(12);
         }

         if (var9 > 0L) {
            if (var13 != var10001) {
               return false;
            }

            var13 = calendar7.get(10);
            var10001 = calendar8.get(10);
         }

         if (var9 >= 0L) {
            if (var13 != var10001) {
               return false;
            }

            var13 = calendar7.get(6);
            var10001 = calendar8.get(6);
         }

         if (var9 > 0L) {
            if (var13 != var10001) {
               return false;
            }

            var13 = calendar7.get(1);
            var10001 = calendar8.get(1);
         }

         if (var13 == var10001) {
            if (var9 >= 0L && calendar7.get(0) != calendar8.get(0)) {
               return false;
            }

            if (calendar7.getClass() == calendar8.getClass()) {
               return true;
            }
         }

         return false;
      }

      throw new IllegalArgumentException("The date must not be null");
   }

   public static Date parseDate(String var0, String[] stringArray, long var2) throws ParseException {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue2 = var9 ^ 59941690420470L;

      java.lang.Boolean var10005Arg2 = new Boolean(true);

      return parseDateWithLeniency(var0, stringArray, var10005Arg2, xorValue2);
   }

   public static Date parseDateStrictly(long var0, String var2, String[] stringArray2) throws ParseException {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue3 = var7 ^ 41254257701484L;

      java.lang.Boolean var10005Arg2_ = new Boolean(false);

      return parseDateWithLeniency(var2, stringArray2, var10005Arg2_, xorValue3);
   }

   private static Date parseDateWithLeniency(String var0, String[] stringArray3, boolean var2, long var3) throws ParseException {
      long var11 = var3;
      var11 = a ^ var11;
      long xorValue4 = var11 ^ 134891960613368L;
      long xorValue5 = var11 ^ 128289325712041L;
      if (var0 != null && stringArray3 != null) {
         SimpleDateFormat simpleDateFormat = new SimpleDateFormat();
         simpleDateFormat.setLenient(var2);
         ParsePosition parsePosition = new ParsePosition(0);

         for (int var20 = 0; var20 < stringArray3.length; var20++) {
            String var21 = stringArray3[var20];
            if (stringArray3[var20].endsWith("ZZ")) {
               var21 = var21.substring(0, var21.length() - 1);
            }

            simpleDateFormat.applyPattern(var21);
            parsePosition.setIndex(0);
            String var22 = var0;
            if (stringArray3[var20].endsWith("ZZ")) {
               java.lang.String var10004Slot0 = null;
               java.lang.Long var10004Slot1 = null;
               java.lang.Integer var10004Slot2 = new Integer(0);
               var10004Slot1 = new Long(xorValue4);
               var10004Slot0 = var22;

               int var23 = indexOfSignChars(var10004Slot0, var10004Slot1, var10004Slot2);

               while (var23 >= 0) {
                  java.lang.String var10004Slot0__ = null;
                  java.lang.Long var10004Slot1__ = null;
                  java.lang.Integer var10004Slot2__ = new Integer(var23);
                  var10004Slot1__ = new Long(xorValue5);
                  var10004Slot0__ = var22;

                  var22 = reformatTimezone(var10004Slot0__, var10004Slot1__, var10004Slot2__);
                  java.lang.String var10004Slot0___ = null;
                  java.lang.Long var10004Slot1___ = null;
                  java.lang.Integer var10004Slot2___ = new Integer(++var23);
                  var10004Slot1___ = new Long(xorValue4);
                  var10004Slot0___ = var22;

                  var23 = indexOfSignChars(var10004Slot0___, var10004Slot1___, var10004Slot2___);
               }
            }

            Date date7 = simpleDateFormat.parse(var22, parsePosition);
            if (date7 != null && parsePosition.getIndex() == var22.length()) {
               return date7;
            }
         }

         throw new ParseException("Unable to parse the date: " + var0, -1);
      }

      throw new IllegalArgumentException("Date and Patterns must not be null");
   }

   private static int indexOfSignChars(String var0, long var1, int var3) {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue6 = var7 ^ 68904516319527L;

      java.lang.Integer var10006Arg2 = new Integer(43);

      java.lang.Long var10006Arg0 = new Long(xorValue6);

      int var14 = StringUtils.method_bdd9fb3f0a0c(var10006Arg0, var0, var10006Arg2, var3);
      if (var14 < 0) {
         java.lang.Integer var10005Arg2__ = new Integer(45);

         java.lang.Long var10005Arg0__ = new Long(xorValue6);

         var14 = StringUtils.method_bdd9fb3f0a0c(var10005Arg0__, var0, var10005Arg2__, var3);
      }

      return var14;
   }

   private static String reformatTimezone(String var0, long var1, int var3) {
      long var9 = var1;

      var9 = a ^ var9;

      String var12 = var0;
      if (var3 >= 0) {
         int var14 = var3 + 5;
         if (var9 >= 0L) {
            if (var14 >= var0.length()) {
               return var12;
            }

            var14 = (Character.isDigit(var0.charAt(var3 + 1)) ? 1 : 0);
         }

         if (var14 != 0
            && Character.isDigit(var0.charAt(var3 + 2))
            && var0.charAt(var3 + 3) == ':'
            && Character.isDigit(var0.charAt(var3 + 4))
            && Character.isDigit(var0.charAt(var3 + 5))) {
            var12 = var0.substring(0, var3 + 3) + var0.substring(var3 + 4);
         }
      }

      return var12;
   }

   public static Date addYears(long var0, Date date8, int var3) {
      long var8 = var0;

      var8 = a ^ var8;
      long xorValue7 = var8 ^ 3682563689030L;

      java.lang.Long var10005Arg2___ = new Long(xorValue7);
      java.lang.Integer var10005Arg1___ = new Integer(1);

      return add(date8, var10005Arg1___, var10005Arg2___, var3);
   }

   public static Date addMonths(Date date9, int var1, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue8 = var7 ^ 105087332114171L;

      java.lang.Long var10005Arg2____ = new Long(xorValue8);
      java.lang.Integer var10005Arg1____ = new Integer(2);

      return add(date9, var10005Arg1____, var10005Arg2____, var1);
   }

   public static Date addWeeks(Date date10, int var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue9 = var9 ^ 8788609747138L;

      java.lang.Long var10005Arg2_____ = new Long(xorValue9);
      java.lang.Integer var10005Arg1_____ = new Integer(3);

      return add(date10, var10005Arg1_____, var10005Arg2_____, var1);
   }

   public static Date addDays(Date date11, int var1, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue10 = var7 ^ 112456271206499L;

      java.lang.Long var10005Arg2______ = new Long(xorValue10);
      java.lang.Integer var10005Arg1______ = new Integer(5);

      return add(date11, var10005Arg1______, var10005Arg2______, var1);
   }

   public static Date addHours(Date date12, long var1, int var3) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue11 = var8 ^ 22928609071884L;

      java.lang.Long var10005Arg2_______ = new Long(xorValue11);
      java.lang.Integer var10005Arg1_______ = new Integer(11);

      return add(date12, var10005Arg1_______, var10005Arg2_______, var3);
   }

   public static Date addMinutes(Date date13, int var1, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue12 = var7 ^ 24687018993859L;

      java.lang.Long var10005Arg2________ = new Long(xorValue12);
      java.lang.Integer var10005Arg1________ = new Integer(12);

      return add(date13, var10005Arg1________, var10005Arg2________, var1);
   }

   public static Date addSeconds(Date date14, int var1, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue13 = var8 ^ 12199970352370L;

      java.lang.Long var10005Arg2_________ = new Long(xorValue13);
      java.lang.Integer var10005Arg1_________ = new Integer(13);

      return add(date14, var10005Arg1_________, var10005Arg2_________, var1);
   }

   public static Date addMilliseconds(Date date15, int var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue14 = var9 ^ 117168809459427L;

      java.lang.Long var10005Arg2__________ = new Long(xorValue14);
      java.lang.Integer var10005Arg1__________ = new Integer(14);

      return add(date15, var10005Arg1__________, var10005Arg2__________, var1);
   }

   /** @deprecated */
   public static Date add(Date date16, int var1, long var2, int var4) {
      if (date16 == null) {
         throw new IllegalArgumentException("The date must not be null");
      }

      Calendar instance = Calendar.getInstance();
      instance.setTime(date16);
      instance.add(var1, var4);
      return instance.getTime();
   }

   public static Date setYears(Date date17, int var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue15 = var9 ^ 18554518485863L;

      java.lang.Integer var10005Arg2___________ = new Integer(var1);
      java.lang.Integer var10005Arg1___________ = new Integer(1);

      return set(date17, var10005Arg1___________, var10005Arg2___________, xorValue15);
   }

   public static Date setMonths(Date date18, long var1, int var3, int var4) {
      long xorValue16 = ((var1 << 32 | (long)var4 << 32 >>> 32) ^ a) ^ 52599358205883L;

      java.lang.Integer var10005Arg2____________ = new Integer(var3);
      java.lang.Integer var10005Arg1____________ = new Integer(2);

      return set(date18, var10005Arg1____________, var10005Arg2____________, xorValue16);
   }

   public static Date setDays(Date date19, long var1, int var3) {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue17 = var7 ^ 50018665228394L;

      java.lang.Integer var10005Arg2_____________ = new Integer(var3);
      java.lang.Integer var10005Arg1_____________ = new Integer(5);

      return set(date19, var10005Arg1_____________, var10005Arg2_____________, xorValue17);
   }

   public static Date setHours(long var0, Date date20, int var3) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue18 = var7 ^ 107875173352412L;

      java.lang.Integer var10005Arg2______________ = new Integer(var3);
      java.lang.Integer var10005Arg1______________ = new Integer(11);

      return set(date20, var10005Arg1______________, var10005Arg2______________, xorValue18);
   }

   public static Date setMinutes(long var0, Date date21, int var3) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue19 = var7 ^ 121501900692044L;

      java.lang.Integer var10005Arg2_______________ = new Integer(var3);
      java.lang.Integer var10005Arg1_______________ = new Integer(12);

      return set(date21, var10005Arg1_______________, var10005Arg2_______________, xorValue19);
   }

   public static Date setSeconds(long var0, Date date22, int var3) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue20 = var7 ^ 83154633239836L;

      java.lang.Integer var10005Arg2________________ = new Integer(var3);
      java.lang.Integer var10005Arg1________________ = new Integer(13);

      return set(date22, var10005Arg1________________, var10005Arg2________________, xorValue20);
   }

   public static Date setMilliseconds(Date date23, int var1, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue21 = var8 ^ 14832877679205L;

      java.lang.Integer var10005Arg2_________________ = new Integer(var1);
      java.lang.Integer var10005Arg1_________________ = new Integer(14);

      return set(date23, var10005Arg1_________________, var10005Arg2_________________, xorValue21);
   }

   private static Date set(Date date24, int var1, int var2, long var3) {
      if (date24 == null) {
         throw new IllegalArgumentException("The date must not be null");
      }

      Calendar instance = Calendar.getInstance();
      instance.setLenient(false);
      instance.setTime(date24);
      instance.set(var1, var2);
      return instance.getTime();
   }

   public static Calendar toCalendar(Date date25) {
      Calendar instance = Calendar.getInstance();
      instance.setTime(date25);
      return instance;
   }

   public static Date method_a0e5319be02c(Date date26, int var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue22 = var9 ^ 34109680264735L;
      if (date26 == null) {
         throw new IllegalArgumentException("The date must not be null");
      }

      Calendar instance = Calendar.getInstance();
      instance.setTime(date26);

      final int var10005Arg3__________________ = 1;
      java.lang.Integer var10005Arg2__________________ = new Integer(var1);
      java.lang.Long var10005Arg1__________________ = new Long(xorValue22);

      modify(instance, var10005Arg1__________________, var10005Arg2__________________, var10005Arg3__________________);
      return instance.getTime();
   }

   public static Calendar round(Calendar calendar10, int var1, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue23 = var8 ^ 139983710828772L;
      if (calendar10 == null) {
         throw new IllegalArgumentException("The date must not be null");
      }

      Calendar calendar11 = (Calendar)calendar10.clone();

      final int var10005Arg3___________________ = 1;
      java.lang.Integer var10005Arg2___________________ = new Integer(var1);
      java.lang.Long var10005Arg1___________________ = new Long(xorValue23);

      modify(calendar11, var10005Arg1___________________, var10005Arg2___________________, var10005Arg3___________________);
      return calendar11;
   }

   public static Date method_f47c1a5a70fb(long var0, Object var2, int var3) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue24 = var7 ^ 58272847852100L;
      long xorValue25 = var7 ^ 93089328721087L;
      if (var2 == null) {
         throw new IllegalArgumentException("The date must not be null");
      }
      if (var2 instanceof Date) {
         Date date27 = (Date)var2;

         java.lang.Integer var19Arg1 = new Integer(var3);

         return method_a0e5319be02c(date27, var19Arg1, xorValue24);
      }
      if (var2 instanceof Calendar) {
         Calendar calendar12 = (Calendar)var2;

         java.lang.Integer var10004Arg1 = new Integer(var3);

         return round(calendar12, var10004Arg1, xorValue25).getTime();
      }

      throw new ClassCastException("Could not round " + var2);
   }

   public static Date truncate(int var0, int var1, Date date28, int var3, int var4) {
      long xorValue26 = (((long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ a) ^ 112836602058295L;
      if (date28 == null) {
         throw new IllegalArgumentException("The date must not be null");
      }

      Calendar instance = Calendar.getInstance();
      instance.setTime(date28);

      final int var10005Arg3____________________ = 0;
      java.lang.Integer var10005Arg2____________________ = new Integer(var3);
      java.lang.Long var10005Arg1____________________ = new Long(xorValue26);

      modify(instance, var10005Arg1____________________, var10005Arg2____________________, var10005Arg3____________________);
      return instance.getTime();
   }

   public static Calendar method_a4235e85fdeb(Calendar calendar13, long var1, int var3) {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue27 = var7 ^ 121874477439113L;
      if (calendar13 == null) {
         throw new IllegalArgumentException("The date must not be null");
      }

      Calendar calendar14 = (Calendar)calendar13.clone();

      final int var10005Arg3_____________________ = 0;
      java.lang.Integer var10005Arg2_____________________ = new Integer(var3);
      java.lang.Long var10005Arg1_____________________ = new Long(xorValue27);

      modify(calendar14, var10005Arg1_____________________, var10005Arg2_____________________, var10005Arg3_____________________);
      return calendar14;
   }

   public static Date method_e91c5acf539b(long var0, Object var2, int var3) {
      long var8 = var0;

      var8 = a ^ var8;
      long xorValue28 = var8 ^ 62922935124798L;
      long xorValue29 = var8 ^ 54415864647040L;
      int var13 = (int)((var8 ^ 54415864647040L) >>> 32);
      int var14 = (int)(xorValue29 << 32 >>> 48);
      int var15 = (int)(xorValue29 << 48 >>> 48);
      if (var2 == null) {
         throw new IllegalArgumentException("The date must not be null");
      }
      if (var2 instanceof Date) {
         Date date29 = (Date)var2;

         final int var10006Arg4 = (int)((char)var15);
         java.lang.Integer var10006Arg3_ = new Integer(var3);

         java.lang.Integer var10006Arg1_ = new Integer(var14);
         java.lang.Integer var10006Arg0_ = new Integer(var13);

         return truncate(var10006Arg0_, var10006Arg1_, date29, var10006Arg3_, var10006Arg4);
      }
      if (var2 instanceof Calendar) {
         Calendar calendar15 = (Calendar)var2;

         java.lang.Long var10004Arg1_ = new Long(xorValue28);

         return method_a4235e85fdeb(calendar15, var10004Arg1_, var3).getTime();
      }

      throw new ClassCastException("Could not truncate " + var2);
   }

   public static Date method_9c631d236253(Date date30, int var1, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue30 = var8 ^ 64800250741698L;
      if (date30 == null) {
         throw new IllegalArgumentException("The date must not be null");
      }

      Calendar instance = Calendar.getInstance();
      instance.setTime(date30);

      final int var10005Arg3______________________ = 2;
      java.lang.Integer var10005Arg2______________________ = new Integer(var1);
      java.lang.Long var10005Arg1______________________ = new Long(xorValue30);

      modify(instance, var10005Arg1______________________, var10005Arg2______________________, var10005Arg3______________________);
      return instance.getTime();
   }

   public static Calendar ceiling(Calendar calendar16, long var1, int var3) {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue31 = var7 ^ 14781704736721L;
      if (calendar16 == null) {
         throw new IllegalArgumentException("The date must not be null");
      }

      Calendar calendar17 = (Calendar)calendar16.clone();

      final int var10005Arg3_______________________ = 2;
      java.lang.Integer var10005Arg2_______________________ = new Integer(var3);
      java.lang.Long var10005Arg1_______________________ = new Long(xorValue31);

      modify(calendar17, var10005Arg1_______________________, var10005Arg2_______________________, var10005Arg3_______________________);
      return calendar17;
   }

   public static Date method_388a4e59f070(Object var0, int var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue32 = var9 ^ 127975415119085L;
      long xorValue33 = var9 ^ 74742103519486L;
      if (var0 == null) {
         throw new IllegalArgumentException("The date must not be null");
      }
      if (var0 instanceof Date) {
         Date date31 = (Date)var0;

         java.lang.Integer var19Arg1_ = new Integer(var1);

         return method_9c631d236253(date31, var19Arg1_, xorValue32);
      }
      if (var0 instanceof Calendar) {
         Calendar calendar18 = (Calendar)var0;

         java.lang.Long var10004Arg1__ = new Long(xorValue33);

         return ceiling(calendar18, var10004Arg1__, var1).getTime();
      }

      throw new ClassCastException("Could not find ceiling of for type: " + var0.getClass());
   }

   private static void modify(Calendar calendar19, long var1, int var3, int var4) {
      long var9 = var1;

      var9 = a ^ var9;

      if (calendar19.get(1) > 280000000) {
         throw new ArithmeticException("Calendar value too large for accurate calculations");
      }

      { if (var3 == 14) { return; }
         {
            Date time2 = calendar19.getTime();
            long time3 = time2.getTime();
            byte var17 = 0;
            int var18 = calendar19.get(14);
            int var10000 = 0;
            int var10001 = var4;
            if (var9 > 0L) {
               if (0 != var4) {
                  var10000 = var18;
                  var10001 = 500;
                  if (!(var10000 >= var10001)) {
                     time3 -= var18;
                  }
               } else {
                  time3 -= var18;
               }
            } else {
               if (!(var10000 >= var10001)) {
                  time3 -= var18;
               }
            }

            if (var3 == 13) {
               var17 = 1;
            }

            int var19 = calendar19.get(13);
            int var30 = var17;
            if (var9 > 0L) {
               if (var17 == 0) {
                  int var31 = 0;
                  int var39 = var4;

                  if (0 != var4) {
                     var31 = var19;
                     var39 = 30;
                     if (!(var31 >= var39)) {
                        time3 -= var19 * 1000L;
                     }
                  } else {
                     time3 -= var19 * 1000L;
                  }
               }

               var30 = var3;
            }

            if (var30 == 12) {
               var17 = 1;
            }

            {
               int var20 = calendar19.get(12);
               if (var17 == 0) {
                  if (0 != var4) {
                     var30 = var20;
                     if (!(var9 <= 0L)) {
                        if (!(var20 >= 30)) {
                           time3 -= var20 * 60000L;
                        }
                        long var44;
                        var30 = (var44 = time2.getTime() - time3) == 0L ? 0 : (var44 < 0L ? -1 : 1);
                     }
                  } else {
                     time3 -= var20 * 60000L;

                     long var44;
                     var30 = (var44 = time2.getTime() - time3) == 0L ? 0 : (var44 < 0L ? -1 : 1);
                  }
               } else {
                  long var44;
                  var30 = (var44 = time2.getTime() - time3) == 0L ? 0 : (var44 < 0L ? -1 : 1);
               }
            }

            if (var30 != 0) {
               time2.setTime(time3);
               calendar19.setTime(time2);
            }

            byte var21 = 0;
            int var22 = 0;

            while (true) {
               boolean advanceEntryIteration = false;

               if (var22 >= fields.length && var9 >= 0L) {
                  StringBuffer stringBuffer = new StringBuffer();

                  throw new IllegalArgumentException(stringBuffer.append("The field ").append(var3).append(" is not supported").toString());
               }

               int var23 = 0;

               int var42 = 0;

               boolean skipRemaining = false;

               while (true) {
                  if (var23 < fields[var22].length) {
                     var30 = fields[var22][var23];
                     var42 = var3;
                     while (var9 <= 0L) {
                     }
                     if (var9 > 0L) {
                        if (var30 != var3) {
                           var23++;
                           continue;
                        }

                        var30 = var4;
                        var42 = 2;
                     }
                     if (var9 >= 0L) {
                        if (var30 != var42) {
                           int var34 = var4;
                           if (var9 > 0L) {
                              if (var4 != 1) {
                                 return;
                              }

                              var34 = var21;
                           }

                           if (var34 == 0) {
                              return;
                           }
                        }

                        var30 = var3;
                        var42 = 1001;
                     }
                     if (var30 == var42) {
                        byte var41 = 5;
                        if (var9 >= 0L && var9 >= 0L) {
                           if (calendar19.get(5) == 1) {
                              calendar19.add(5, 15);
                              return;
                           }

                           calendar19.add(5, -15);

                           var41 = 2;
                        }

                        calendar19.add(var41, 1);
                        if (var9 >= 0L) {
                           return;
                        }
                     }
                     var30 = var3;
                     if (var9 < 0L) {
                        skipRemaining = true; break;
                     }
                  } else {
                     int var29 = 0;
                     byte var24 = 0;
                     var30 = var3;
                     if (var9 > 0L) {
                        switch (var3) {
                           case 1001:
                           if (fields[var22][0] != 5) {
                              break;
                           }

                           var29 = calendar19.get(5) - 1;
                           if (var29 >= 15) {
                              var29 -= 15;
                           }

                           var21 = (byte)(var29 > 7 ? 1 : 0);
                           var24 = 1;
                           {
                              break;
                           }
                           case 9:
                           var30 = fields[var22][0];
                           ;

                           if (var30 == 11) {
                              var29 = calendar19.get(11);
                              if (var29 >= 12) {
                                 var29 -= 12;
                              }

                              var21 = (byte)(var29 >= 6 ? 1 : 0);
                              var24 = 1;
                           }
                        }

                        var30 = var24;

                        if (var30 == 0) {
                           int actualMinimum = calendar19.getActualMinimum(fields[var22][0]);
                           int actualMaximum = calendar19.getActualMaximum(fields[var22][0]);
                           int var38 = calendar19.get(fields[var22][0]);
                           int var43 = actualMinimum;

                           var29 = var38 - actualMinimum;
                           var38 = var29;
                           var43 = (actualMaximum - actualMinimum) / 2;

                           var21 = (byte)(var38 > var43 ? 1 : 0);
                        }

                        var30 = var29;

                        if (var30 != 0) {
                           calendar19.set(fields[var22][0], calendar19.get(fields[var22][0]) - var29);
                        }

                        var22++;
                        advanceEntryIteration = true; break;
                     }
                  }
                  if (skipRemaining) { break; }
                  var42 = 9;
                  break;
               }
               if (!skipRemaining && advanceEntryIteration) { continue; }

               if (!skipRemaining) {
                  if (var30 != var42) {
                     calendar19.add(fields[var22][0], 1);
                     break;
                  }
                  var42 = 11;
                  if (var9 < 0L) {
                     calendar19.add(var42, 1);
                     break;
                  }
                  var30 = calendar19.get(11);
               }

               if (var30 == 0) {
                  calendar19.add(11, 12);
                  break;
               }

               calendar19.add(11, -12);

               var42 = 5;

               calendar19.add(var42, 1);

               break;
            }
         } }
   }

   public static Iterator method_0de1b93239cb(Date date32, long var1, int var3) {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue34 = var7 ^ 61613260262050L;
      if (date32 == null) {
         throw new IllegalArgumentException("The date must not be null");
      }

      Calendar instance = Calendar.getInstance();
      instance.setTime(date32);

      java.lang.Long var10004Arg1___ = new Long(xorValue34);

      return iterator(instance, var10004Arg1___, var3);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static Iterator iterator(Calendar calendar21, long var1, int var3) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue35 = var9 ^ 45058298391708L;

      if (calendar21 == null) {
         throw new IllegalArgumentException("The date must not be null");
      }

      Calendar calendar22;
      Calendar calendar23;
      int var10000;
      int var10001;

      int var16 = 1;
      int var17 = 7;
      switch (var3) {
         case 1:
         case 2:
         case 3:
         case 4:
         java.util.Calendar calendar24 = null;
         java.lang.Long var27Slot1 = null;
         java.lang.Integer var27Slot2 = new Integer(5);
         var27Slot1 = new Long(xorValue35);
         calendar24 = calendar21;

         calendar22 = method_a4235e85fdeb(calendar24, var27Slot1, var27Slot2);
         java.util.Calendar calendar25 = null;
         java.lang.Long var27Slot1_ = null;
         java.lang.Integer var27Slot2_ = new Integer(5);
         var27Slot1_ = new Long(xorValue35);
         calendar25 = calendar21;

         calendar23 = method_a4235e85fdeb(calendar25, var27Slot1_, var27Slot2_);
         switch (var3) {
            case 1:
            default:
            {
               var10000 = var16;
               var10001 = 1;
               if (var9 >= 0L) {
                  if (var10000 < var10001) {
                     var16 += 7;
                  }

                  var10000 = var16;
                  var10001 = 7;
               }
               if (var9 >= 0L) {
                  if (var10000 > var10001) {
                     var16 -= 7;
                  }

                  var10000 = var17;
                  var10001 = 1;
               }
               if (var9 > 0L) {
                  if (var10000 < var10001) {
                     var17 += 7;
                  }

                  var10000 = var17;
                  var10001 = 7;

                  if (var17 > 7) {
                     var17 -= 7;
                  }
               } else if (var10000 > var10001) {
                  var17 -= 7;
               }
               var10000 = calendar22.get(7);
               var10001 = var16;
               while (var9 >= 0L) {
                  if (var10000 == var10001) {
                     var10000 = calendar23.get(7);
                     var10001 = var17;
                     break;
                  }

                  calendar22.add(5, -1);
                  var10000 = calendar22.get(7);
                  var10001 = var16;
               }
               while (var10000 != var10001) {
                  calendar23.add(5, 1);
                  var10000 = calendar23.get(7);
                  var10001 = var17;
               }
               return new DateUtils$DateIterator(calendar22, calendar23);
            }
            case 2:
            var16 = 2;
            var17 = 1;
            ;
            {
               var10000 = var16;
               var10001 = 1;
               if (var9 >= 0L) {
                  if (var10000 < var10001) {
                     var16 += 7;
                  }

                  var10000 = var16;
                  var10001 = 7;
               }
               if (var9 >= 0L) {
                  if (var10000 > var10001) {
                     var16 -= 7;
                  }

                  var10000 = var17;
                  var10001 = 1;
               }
               if (var9 > 0L) {
                  if (var10000 < var10001) {
                     var17 += 7;
                  }

                  var10000 = var17;
                  var10001 = 7;

                  if (var17 > 7) {
                     var17 -= 7;
                  }
               } else if (var10000 > var10001) {
                  var17 -= 7;
               }
               var10000 = calendar22.get(7);
               var10001 = var16;
               while (var9 >= 0L) {
                  if (var10000 == var10001) {
                     var10000 = calendar23.get(7);
                     var10001 = var17;
                     break;
                  }

                  calendar22.add(5, -1);
                  var10000 = calendar22.get(7);
                  var10001 = var16;
               }
               while (var10000 != var10001) {
                  calendar23.add(5, 1);
                  var10000 = calendar23.get(7);
                  var10001 = var17;
               }
               return new DateUtils$DateIterator(calendar22, calendar23);
            }
            case 3:
            var16 = calendar21.get(7);
            var17 = var16 - 1;
            if (var9 > 0L) {
               var10000 = var16;
               var10001 = 1;

               if (var10000 < var10001) {
                  var16 += 7;
               }

               var10000 = var16;
               var10001 = 7;

               if (var10000 > var10001) {
                  var16 -= 7;
               }

               var10000 = var17;
               var10001 = 1;

               if (var10000 < var10001) {
                  var17 += 7;
               }

               var10000 = var17;
               var10001 = 7;

               if (var17 > 7) {
                  var17 -= 7;
               }

               var10000 = calendar22.get(7);
               var10001 = var16;
               while (var9 >= 0L) {
                  if (var10000 == var10001) {
                     var10000 = calendar23.get(7);
                     var10001 = var17;
                     break;
                  }

                  calendar22.add(5, -1);
                  var10000 = calendar22.get(7);
                  var10001 = var16;
               }
               while (var10000 != var10001) {
                  calendar23.add(5, 1);
                  var10000 = calendar23.get(7);
                  var10001 = var17;
               }
               return new DateUtils$DateIterator(calendar22, calendar23);
            }
            break;
            case 4:
            var16 = calendar21.get(7) - 3;
         }

         var17 = calendar21.get(7) + 3;
         break;
         case 5:
         case 6:
         java.util.Calendar calendar26 = null;
         java.lang.Long var10004Arg1_____ = null;
         final java.lang.Integer var10004Arg2_____ = new Integer(2);
         var10004Arg1_____ = new Long(xorValue35);
         calendar26 = calendar21;

         calendar22 = method_a4235e85fdeb(calendar26, var10004Arg1_____, var10004Arg2_____);
         calendar23 = (Calendar)calendar22.clone();
         calendar23.add(2, 1);
         calendar23.add(5, -1);
         var10000 = var3;
         var10001 = 6;
         if (var9 < 0L) {
            if (var10000 > var10001) {
               var17 -= 7;
            }
            var10000 = calendar22.get(7);
            var10001 = var16;
            while (var9 >= 0L) {
               if (var10000 == var10001) {
                  var10000 = calendar23.get(7);
                  var10001 = var17;
                  break;
               }

               calendar22.add(5, -1);
               var10000 = calendar22.get(7);
               var10001 = var16;
            }
            while (var10000 != var10001) {
               calendar23.add(5, 1);
               var10000 = calendar23.get(7);
               var10001 = var17;
            }
            return new DateUtils$DateIterator(calendar22, calendar23);
         }

         if (var3 == 6) {
            var16 = 2;
            var17 = 1;
         }
         break;
         default:
         StringBuffer stringBuffer2 = new StringBuffer();
         String[] stringArray4 = b;
         throw new IllegalArgumentException(stringBuffer2.append("The range style ").append(var3).append(" is not valid.").toString());
      }

      var10000 = var16;
      var10001 = 1;

      if (var9 >= 0L) {
         if (var10000 < var10001) {
            var16 += 7;
         }

         var10000 = var16;
         var10001 = 7;
      }

      if (var9 >= 0L) {
         if (var10000 > var10001) {
            var16 -= 7;
         }

         var10000 = var17;
         var10001 = 1;
      }

      if (var9 > 0L) {
         if (var10000 < var10001) {
            var17 += 7;
         }

         var10000 = var17;
         var10001 = 7;

         if (var17 > 7) {
            var17 -= 7;
         }
      } else if (var10000 > var10001) {
         var17 -= 7;
      }

      var10000 = calendar22.get(7);
      var10001 = var16;

      while (var9 >= 0L) {
         if (var10000 == var10001) {
            var10000 = calendar23.get(7);
            var10001 = var17;
            break;
         }

         calendar22.add(5, -1);
         var10000 = calendar22.get(7);
         var10001 = var16;
      }

      while (var10000 != var10001) {
         calendar23.add(5, 1);
         var10000 = calendar23.get(7);
         var10001 = var17;
      }

      return new DateUtils$DateIterator(calendar22, calendar23);
   }

   public static Iterator method_6fdc575eaaca(Object var0, int var1, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue36 = var7 ^ 10617440342158L;
      long xorValue37 = var7 ^ 139497921520414L;
      if (var0 == null) {
         throw new IllegalArgumentException("The date must not be null");
      }
      if (var0 instanceof Date) {
         Date date33 = (Date)var0;

         java.lang.Long var19Arg1__ = new Long(xorValue37);

         return method_0de1b93239cb(date33, var19Arg1__, var1);
      }
      if (var0 instanceof Calendar) {
         Calendar calendar27 = (Calendar)var0;

         java.lang.Long var10004Arg1____ = new Long(xorValue36);

         return iterator(calendar27, var10004Arg1____, var1);
      }

      throw new ClassCastException("Could not iterate based on " + var0);
   }

   public static long getFragmentInMilliseconds(Date date34, long var1, int var3) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue38 = var8 ^ 79955844115615L;

      final int var10005Arg3________________________ = 14;
      java.lang.Integer var10005Arg2________________________ = new Integer(var3);
      java.lang.Long var10005Arg1________________________ = new Long(xorValue38);

      return method_3acf1b4fb1e7(date34, var10005Arg1________________________, var10005Arg2________________________, var10005Arg3________________________);
   }

   public static long method_d6dcf450d763(long var0, Date date35, int var3) {
      long var7 = var0;

      var7 = a ^ var7;
      long xorValue39 = var7 ^ 74021963007915L;

      final int var10005Arg3_________________________ = 13;
      java.lang.Integer var10005Arg2_________________________ = new Integer(var3);
      java.lang.Long var10005Arg1_________________________ = new Long(xorValue39);

      return method_3acf1b4fb1e7(date35, var10005Arg1_________________________, var10005Arg2_________________________, var10005Arg3_________________________);
   }

   public static long getFragmentInMinutes(Date date36, int var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue40 = var9 ^ 40907828995536L;

      final int var10005Arg3__________________________ = 12;
      java.lang.Integer var10005Arg2__________________________ = new Integer(var1);
      java.lang.Long var10005Arg1__________________________ = new Long(xorValue40);

      return method_3acf1b4fb1e7(date36, var10005Arg1__________________________, var10005Arg2__________________________, var10005Arg3__________________________);
   }

   public static long getFragmentInHours(long var0, Date date37, int var3) {
      long var9 = var0;

      var9 = a ^ var9;
      long xorValue41 = var9 ^ 36754748874867L;

      final int var10005Arg3___________________________ = 11;
      java.lang.Integer var10005Arg2___________________________ = new Integer(var3);
      java.lang.Long var10005Arg1___________________________ = new Long(xorValue41);

      return method_3acf1b4fb1e7(date37, var10005Arg1___________________________, var10005Arg2___________________________, var10005Arg3___________________________);
   }

   public static long method_928ea2caa118(long var0, Date date38, int var3) {
      long var8 = var0;

      var8 = a ^ var8;
      long xorValue42 = var8 ^ 109319340029547L;

      final int var10005Arg3____________________________ = 6;
      java.lang.Integer var10005Arg2____________________________ = new Integer(var3);
      java.lang.Long var10005Arg1____________________________ = new Long(xorValue42);

      return method_3acf1b4fb1e7(date38, var10005Arg1____________________________, var10005Arg2____________________________, var10005Arg3____________________________);
   }

   public static long method_92e37028fc36(Calendar calendar28, int var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue43 = var9 ^ 108102516638539L;

      final int var10005Arg3_____________________________ = 14;
      java.lang.Long var10005Arg2_____________________________ = new Long(xorValue43);
      java.lang.Integer var10005Arg1_____________________________ = new Integer(var1);

      return getFragment(calendar28, var10005Arg1_____________________________, var10005Arg2_____________________________, var10005Arg3_____________________________);
   }

   public static long getFragmentInSeconds(long var0, Calendar calendar29, int var3) {
      long var9 = var0;

      var9 = a ^ var9;
      long xorValue44 = var9 ^ 128280827479166L;

      final int var10005Arg3______________________________ = 13;
      java.lang.Long var10005Arg2______________________________ = new Long(xorValue44);
      java.lang.Integer var10005Arg1______________________________ = new Integer(var3);

      return getFragment(calendar29, var10005Arg1______________________________, var10005Arg2______________________________, var10005Arg3______________________________);
   }

   public static long method_8d069e7b1a83(Calendar calendar30, int var1, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue45 = var7 ^ 8132957503253L;

      final int var10005Arg3_______________________________ = 12;
      java.lang.Long var10005Arg2_______________________________ = new Long(xorValue45);
      java.lang.Integer var10005Arg1_______________________________ = new Integer(var1);

      return getFragment(calendar30, var10005Arg1_______________________________, var10005Arg2_______________________________, var10005Arg3_______________________________);
   }

   public static long method_3f2c2fc2d68e(Calendar calendar31, long var1, int var3) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue46 = var8 ^ 11353366932094L;

      final int var10005Arg3________________________________ = 11;
      java.lang.Long var10005Arg2________________________________ = new Long(xorValue46);
      java.lang.Integer var10005Arg1________________________________ = new Integer(var3);

      return getFragment(calendar31, var10005Arg1________________________________, var10005Arg2________________________________, var10005Arg3________________________________);
   }

   public static long getFragmentInDays(Calendar calendar32, int var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue47 = var9 ^ 8993837357808L;

      final int var10005Arg3_________________________________ = 6;
      java.lang.Long var10005Arg2_________________________________ = new Long(xorValue47);
      java.lang.Integer var10005Arg1_________________________________ = new Integer(var1);

      return getFragment(calendar32, var10005Arg1_________________________________, var10005Arg2_________________________________, var10005Arg3_________________________________);
   }

   private static long method_3acf1b4fb1e7(Date date39, long var1, int var3, int var4) {
      long var11 = var1;

      var11 = a ^ var11;
      long xorValue48 = var11 ^ 8289267373949L;
      if (date39 == null) {
         throw new IllegalArgumentException("The date must not be null");
      }

      Calendar instance = Calendar.getInstance();
      instance.setTime(date39);

      java.lang.Long var10005Arg2__________________________________ = new Long(xorValue48);
      java.lang.Integer var10005Arg1__________________________________ = new Integer(var3);

      return getFragment(instance, var10005Arg1__________________________________, var10005Arg2__________________________________, var4);
   }

   private static long getFragment(Calendar calendar33, int var1, long var2, int var4) {
      long var11 = var2;

      var11 = a ^ var11;
      long xorValue49 = var11 ^ 96785175751356L;
      if (calendar33 == null) {
         throw new IllegalArgumentException("The date must not be null");
      }

      long millisPerUnit;
      long var18;
      {
         java.lang.Long var10003Arg0 = null;

         var10003Arg0 = new Long(xorValue49);

         millisPerUnit = getMillisPerUnit(var10003Arg0, var4);
         var18 = 0L;
         long var10000;
         switch (var1) {
            case 1:
            var10000 = var18 + calendar33.get(6) * 86400000L / millisPerUnit;
            if (var11 > 0L) {
               var18 = var10000;
               {
                  long fragment2;
                  switch (var1) {
                     case 1:
                     case 2:
                     case 5:
                     case 6:
                     var18 += calendar33.get(11) * 3600000L / millisPerUnit;
                     case 11:
                     var18 += calendar33.get(12) * 60000L / millisPerUnit;
                     case 12:
                     var18 += calendar33.get(13) * 1000L / millisPerUnit;
                     case 13:
                     fragment2 = var18 + calendar33.get(14) * 1 / millisPerUnit;
                     ;

                     var18 = fragment2;
                     case 14:
                     fragment2 = var18;
                     break;
                     case 3:
                     case 4:
                     case 7:
                     case 8:
                     case 9:
                     case 10:
                     default:
                     throw new IllegalArgumentException("The fragment " + var1 + " is not supported");
                  }
                  return fragment2;
               }
            }
            break;
            case 2:
            var10000 = var18 + calendar33.get(5) * 86400000L / millisPerUnit;
            break;
            default:
            {
               long fragment2;
               switch (var1) {
                  case 1:
                  case 2:
                  case 5:
                  case 6:
                  var18 += calendar33.get(11) * 3600000L / millisPerUnit;
                  case 11:
                  var18 += calendar33.get(12) * 60000L / millisPerUnit;
                  case 12:
                  var18 += calendar33.get(13) * 1000L / millisPerUnit;
                  case 13:
                  fragment2 = var18 + calendar33.get(14) * 1 / millisPerUnit;
                  if (var11 <= 0L) {
                     break;
                  }

                  var18 = fragment2;
                  case 14:
                  fragment2 = var18;
                  break;
                  case 3:
                  case 4:
                  case 7:
                  case 8:
                  case 9:
                  case 10:
                  default:
                  throw new IllegalArgumentException("The fragment " + var1 + " is not supported");
               }
               return fragment2;
            }
         }

         var18 = var10000;
      }

      long fragment2;
      switch (var1) {
         case 1:
         case 2:
         case 5:
         case 6:
         var18 += calendar33.get(11) * 3600000L / millisPerUnit;
         case 11:
         var18 += calendar33.get(12) * 60000L / millisPerUnit;
         case 12:
         var18 += calendar33.get(13) * 1000L / millisPerUnit;
         case 13:
         fragment2 = var18 + calendar33.get(14) * 1 / millisPerUnit;
         if (var11 <= 0L) {
            break;
         }

         var18 = fragment2;
         case 14:
         fragment2 = var18;
         break;
         case 3:
         case 4:
         case 7:
         case 8:
         case 9:
         case 10:
         default:
         throw new IllegalArgumentException("The fragment " + var1 + " is not supported");
      }

      return fragment2;
   }

   public static boolean method_4dc680e5a99b(Calendar calendar34, int var1, int var2, int var3, Calendar calendar35, int var5) {
      long xorValue50 = (((long)var1 << 56 | (long)var2 << 32 >>> 8 | (long)var3 << 40 >>> 40) ^ a) ^ 90464385211948L;

      java.lang.Integer var10005Arg2___________________________________ = new Integer(var5);

      return truncatedCompareTo(calendar34, calendar35, var10005Arg2___________________________________, xorValue50) == 0;
   }

   public static boolean truncatedEquals(Date date40, Date date41, long var2, int var4) {
      long var8 = var2;

      var8 = a ^ var8;
      long xorValue51 = var8 ^ 110101947781794L;

      java.lang.Long var10005Arg2____________________________________ = new Long(xorValue51);

      return method_7fd71d4f843e(date40, date41, var10005Arg2____________________________________, var4) == 0;
   }

   public static int truncatedCompareTo(Calendar calendar36, Calendar calendar37, int var2, long var3) {
      long var8 = var3;
      var8 = a ^ var8;
      long xorValue52 = var8 ^ 40113843862573L;

      java.lang.Integer var10004Slot2_ = new Integer(var2);
      java.lang.Long var10004Slot1_ = new Long(xorValue52);

      Calendar calendar38 = method_a4235e85fdeb(calendar36, var10004Slot1_, var10004Slot2_);

      java.lang.Integer var10004Slot2____ = new Integer(var2);
      java.lang.Long var10004Slot1____ = new Long(xorValue52);

      Calendar calendar39 = method_a4235e85fdeb(calendar37, var10004Slot1____, var10004Slot2____);
      return calendar38.getTime().compareTo(calendar39.getTime());
   }

   public static int method_7fd71d4f843e(Date date42, Date date43, long var2, int var4) {
      long var8 = var2;

      var8 = a ^ var8;
      long xorValue53 = var8 ^ 51383400583590L;
      int var13 = (int)((var8 ^ 51383400583590L) >>> 32);
      int var14 = (int)(xorValue53 << 32 >>> 48);
      int var15 = (int)(xorValue53 << 48 >>> 48);

      java.lang.Integer var10006Slot4 = new Integer((char)var15);
      java.lang.Integer var10006Slot3 = new Integer(var4);

      java.lang.Integer var10006Slot1 = new Integer(var14);
      java.lang.Integer var10006Slot0 = new Integer(var13);

      Date date44 = truncate(var10006Slot0, var10006Slot1, date42, var10006Slot3, var10006Slot4);

      java.lang.Integer var10006Slot4_ = new Integer((char)var15);
      java.lang.Integer var10006Slot3_ = new Integer(var4);

      java.lang.Integer var10006Slot1_ = new Integer(var14);
      java.lang.Integer var10006Slot0_ = new Integer(var13);

      Date date45 = truncate(var10006Slot0_, var10006Slot1_, date43, var10006Slot3_, var10006Slot4_);
      return date44.compareTo(date45);
   }

   private static long getMillisPerUnit(long var0, int var2) {
      long var7 = var0;

      var7 = a ^ var7;
      long millisPerUnit2 = Long.MAX_VALUE;

      switch (var2) {
         case 5:
         case 6:
         millisPerUnit2 = 86400000L;
         ;
         break;
         case 7:
         case 8:
         case 9:
         case 10:
         default:
         throw new IllegalArgumentException("The unit " + var2 + " cannot be represented is milleseconds");
         case 11:
         if (var7 < 0L) {
            return 3600000L;
         }

         millisPerUnit2 = 3600000L;
         break;
         case 12:
         if (var7 <= 0L) {
            return 60000L;
         }

         millisPerUnit2 = 60000L;
         break;
         case 13:
         if (var7 <= 0L) {
            return 1000L;
         }

         millisPerUnit2 = 1000L;
         break;
         case 14:
         if (var7 <= 0L) {
            return 1L;
         }

         millisPerUnit2 = 1L;
      }

      return millisPerUnit2;
   }

   private static Exception a(Exception exception) {
      return exception;
   }
}
