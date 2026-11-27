package org.apache.commons.lang.time;

import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import me.frep.vulcan.spigot.PermutedKeyState;

public class DateFormatUtils {
   public static final FastDateFormat ISO_DATETIME_FORMAT;
   public static final FastDateFormat ISO_DATETIME_TIME_ZONE_FORMAT;
   public static final FastDateFormat ISO_DATE_FORMAT;
   public static final FastDateFormat ISO_DATE_TIME_ZONE_FORMAT;
   public static final FastDateFormat ISO_TIME_FORMAT;
   public static final FastDateFormat ISO_TIME_TIME_ZONE_FORMAT;
   public static final FastDateFormat ISO_TIME_NO_T_FORMAT;
   public static final FastDateFormat ISO_TIME_NO_T_TIME_ZONE_FORMAT;
   public static final FastDateFormat SMTP_DATETIME_FORMAT;
   private static final long a = PermutedKeyState.createTransform(-4126845843096349117L, -4503207871425780330L, null).advanceAndExtract(104047451805116L);

   public static String method_88c6b7688420(long var0, String var2, long var3) {
      
      long var11 = var3;
      var11 = a ^ var11;
      long xorValue = var11 ^ 64771930753238L;
      Date date = new Date(var0);
      Object var15 = null;
      TimeZone utC_TIME_ZONE = DateUtils.UTC_TIME_ZONE;
      
      return method_9751713f40c3(xorValue, date, var2, utC_TIME_ZONE, (Locale)var15);
   }

   public static String method_e72095e805a5(Date date2, long var1, String var3) {
      
      long var8 = var1;
      
      var8 = a ^ var8;
      long xorValue2 = var8 ^ 101426630089717L;
      TimeZone utC_TIME_ZONE2 = DateUtils.UTC_TIME_ZONE;
      
      return method_9751713f40c3(xorValue2, date2, var3, utC_TIME_ZONE2, (Locale)null);
   }

   public static String formatUTC(long var0, String var2, Locale locale, long var4) {
      
      long var11 = var4;
      var11 = a ^ var11;
      long xorValue3 = var11 ^ 17344528557748L;
      Date date3 = new Date(var0);
      
      TimeZone utC_TIME_ZONE3 = DateUtils.UTC_TIME_ZONE;
      
      return method_9751713f40c3(xorValue3, date3, var2, utC_TIME_ZONE3, locale);
   }

   public static String method_45a8aa252e41(Date date4, String var1, Locale locale2, int var3, int var4, int var5) {
      
      long xorValue4 = (((long)var3 << 48 | (long)var4 << 32 >>> 16 | (long)var5 << 48 >>> 48) ^ a) ^ 43582636619348L;
      TimeZone utC_TIME_ZONE4 = DateUtils.UTC_TIME_ZONE;
      
      return method_9751713f40c3(xorValue4, date4, var1, utC_TIME_ZONE4, locale2);
   }

   public static String method_5c0c232f1134(long var0, long var2, String var4) {
      
      long var11 = var2;
      
      var11 = a ^ var11;
      long xorValue5 = var11 ^ 32746143646272L;
      Date date5 = new Date(var0);
      Object var15 = null;
      Object var16 = null;
      
      return method_9751713f40c3(xorValue5, date5, var4, (TimeZone)var16, (Locale)var15);
   }

   public static String method_42fcbd8d6667(Date date6, long var1, String var3) {
      
      long var8 = var1;
      
      var8 = a ^ var8;
      long xorValue6 = var8 ^ 109211507802496L;
      
      return method_9751713f40c3(xorValue6, date6, var3, (TimeZone)null, (Locale)null);
   }

   public static String method_e941610a0dfc(Calendar calendar, long var1, String var3) {
      
      long var7 = var1;
      
      var7 = a ^ var7;
      long xorValue7 = var7 ^ 81432267176947L;
      
      return method_590d7fa3ff5d(xorValue7, calendar, var3, (TimeZone)null, (Locale)null);
   }

   public static String method_36a95aec5147(long var0, String var2, TimeZone timeZone, long var4) {
      
      long var12 = var4;
      var12 = a ^ var12;
      long xorValue8 = var12 ^ 13536649298267L;
      Date date7 = new Date(var0);
      Object var17 = null;
      
      return method_9751713f40c3(xorValue8, date7, var2, timeZone, (Locale)var17);
   }

   public static String method_d26fa53e979c(Date date8, String var1, TimeZone timeZone2, long var3) {
      
      long var11 = var3;
      var11 = a ^ var11;
      long xorValue9 = var11 ^ 97809704598577L;
      
      return method_9751713f40c3(xorValue9, date8, var1, timeZone2, (Locale)null);
   }

   public static String format(Calendar calendar2, String var1, long var2, TimeZone timeZone3) {
      
      long var10 = var2;
      
      var10 = a ^ var10;
      long xorValue10 = var10 ^ 57290319868662L;
      
      return method_590d7fa3ff5d(xorValue10, calendar2, var1, timeZone3, (Locale)null);
   }

   public static String method_dd5d7fa98ca6(long var0, String var2, Locale locale3, long var4) {
      
      long var13 = var4;
      var13 = a ^ var13;
      long xorValue11 = var13 ^ 111134584432527L;
      Date date9 = new Date(var0);
      
      Object var18 = null;
      
      return method_9751713f40c3(xorValue11, date9, var2, (TimeZone)var18, locale3);
   }

   public static String method_6df9ca90fa03(Date date10, String var1, Locale locale4, long var3) {
      
      long var8 = var3;
      var8 = a ^ var8;
      long xorValue12 = var8 ^ 44267496055498L;
      
      return method_9751713f40c3(xorValue12, date10, var1, (TimeZone)null, locale4);
   }

   public static String method_59c2fa49f8a1(long var0, Calendar calendar3, String var3, Locale locale5) {
      long var8 = var0;
      
      var8 = a ^ var8;
      long xorValue13 = var8 ^ 78460090503994L;
      
      return method_590d7fa3ff5d(xorValue13, calendar3, var3, (TimeZone)null, locale5);
   }

   public static String method_898ee11e4119(long var0, long var2, String var4, TimeZone timeZone4, Locale locale6) {
      
      long var13 = var2;
      
      var13 = a ^ var13;
      long xorValue14 = var13 ^ 68499910563968L;
      Date date11 = new Date(var0);
      
      return method_9751713f40c3(xorValue14, date11, var4, timeZone4, locale6);
   }

   public static String method_9751713f40c3(long var0, Date date12, String var3, TimeZone timeZone5, Locale locale7) {
      long var12 = var0;
      
      var12 = a ^ var12;
      long xorValue15 = var12 ^ 38724459406026L;
      long xorValue16 = var12 ^ 74045202375146L;
      
      return FastDateFormat.getInstance(var3, timeZone5, locale7, xorValue15).method_d26fa53e979c(xorValue16, date12);
   }

   public static String method_590d7fa3ff5d(long var0, Calendar calendar4, String var3, TimeZone timeZone6, Locale locale8) {
      long var10 = var0;
      
      var10 = a ^ var10;
      long xorValue17 = var10 ^ 49407745272606L;
      long xorValue18 = var10 ^ 65711124444390L;
      
      return FastDateFormat.getInstance(var3, timeZone6, locale8, xorValue18).method_4e7a11f25e1a(calendar4, xorValue17);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
      // Strings verified from the original initializer; keep business initialization below.
      long xorValue19 = a ^ 112417084654738L;
      long xorValue20 = xorValue19 ^ 118335394108546L;
      long xorValue21 = xorValue19 ^ 55878996875433L;
      String[] decodedStrings = new String[]{"EEE, dd MMM yyyy HH:mm:ss Z", "yyyy-MM-dd'T'HH:mm:ssZZ", "HH:mm:ssZZ", "yyyy-MM-dd'T'HH:mm:ss", "'T'HH:mm:ss", "yyyy-MM-dd", "HH:mm:ss", "yyyy-MM-ddZZ", "'T'HH:mm:ssZZ"};
      ISO_DATETIME_FORMAT = FastDateFormat.method_eadb6d0db046(decodedStrings[3], xorValue21);
      
      ISO_DATETIME_TIME_ZONE_FORMAT = FastDateFormat.method_eadb6d0db046(decodedStrings[1], xorValue21);
      
      ISO_DATE_FORMAT = FastDateFormat.method_eadb6d0db046(decodedStrings[5], xorValue21);
      
      ISO_DATE_TIME_ZONE_FORMAT = FastDateFormat.method_eadb6d0db046(decodedStrings[7], xorValue21);
      
      ISO_TIME_FORMAT = FastDateFormat.method_eadb6d0db046(decodedStrings[4], xorValue21);
      
      ISO_TIME_TIME_ZONE_FORMAT = FastDateFormat.method_eadb6d0db046(decodedStrings[8], xorValue21);
      
      ISO_TIME_NO_T_FORMAT = FastDateFormat.method_eadb6d0db046(decodedStrings[6], xorValue21);
      
      ISO_TIME_NO_T_TIME_ZONE_FORMAT = FastDateFormat.method_eadb6d0db046(decodedStrings[2], xorValue21);
      
      SMTP_DATETIME_FORMAT = FastDateFormat.method_101fe63fcacf(decodedStrings[0], Locale.US, xorValue20);
   }
}
