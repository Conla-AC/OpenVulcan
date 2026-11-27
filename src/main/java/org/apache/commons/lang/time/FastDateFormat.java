package org.apache.commons.lang.time;

import java.io.ObjectInputStream;
import java.text.DateFormat;
import java.text.DateFormatSymbols;
import java.text.FieldPosition;
import java.text.Format;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.apache.commons.lang.text.StrBuilder;

public class FastDateFormat extends Format {
   private static final long serialVersionUID = 1L;
   public static final int FULL = 0;
   public static final int LONG = 1;
   public static final int MEDIUM = 2;
   public static final int SHORT = 3;
   private static String cDefaultPattern;
   private static final Map cInstanceCache = new HashMap(7);
   private static final Map cDateInstanceCache = new HashMap(7);
   private static final Map cTimeInstanceCache = new HashMap(7);
   private static final Map cDateTimeInstanceCache = new HashMap(7);
   private static final Map cTimeZoneDisplayCache = new HashMap(7);
   private final String mPattern;
   private final TimeZone mTimeZone;
   private final boolean mTimeZoneForced;
   private final Locale mLocale;
   private final boolean mLocaleForced;
   private transient FastDateFormat$Rule[] mRules;
   private transient int mMaxLengthEstimate;
   private static String[] Vulcan_o = null;
   private static final long a = 67928154021520L;

   public static FastDateFormat method_a91105309637(long var0) {
      long var5 = var0;
      var5 = a ^ var5;
      long xorValue = var5 ^ 16676637171325L;
      long xorValue2 = var5 ^ 98818287205383L;

      return getInstance(getDefaultPattern(xorValue), (TimeZone)null, (Locale)null, xorValue2);
   }

   public static FastDateFormat method_eadb6d0db046(String var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue3 = var7 ^ 134246696520008L;

      return getInstance(var0, (TimeZone)null, (Locale)null, xorValue3);
   }

   public static FastDateFormat method_569f3176f271(String var0, long var1, TimeZone timeZone) {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue4 = var7 ^ 102450180305955L;

      return getInstance(var0, timeZone, (Locale)null, xorValue4);
   }

   public static FastDateFormat method_101fe63fcacf(String var0, Locale locale2, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue5 = var8 ^ 38942238541155L;

      return getInstance(var0, (TimeZone)null, locale2, xorValue5);
   }

   public static synchronized FastDateFormat getInstance(String var0, TimeZone timeZone2, Locale locale3, long var3) {
      long var8 = var3;
      var8 = a ^ var8;
      long xorValue6 = var8 ^ 36263392224523L;
      FastDateFormat fastDateFormat = new FastDateFormat(var0, timeZone2, locale3);
      FastDateFormat fastDateFormat2 = (FastDateFormat)cInstanceCache.get(fastDateFormat);
      if (fastDateFormat2 == null) {
         fastDateFormat2 = fastDateFormat;

         fastDateFormat2.init(xorValue6);
         cInstanceCache.put(fastDateFormat2, fastDateFormat2);
      }

      return fastDateFormat2;
   }

   public static FastDateFormat getDateInstance(long var0, int var2) {
      long var6 = var0;

      var6 = a ^ var6;
      long xorValue7 = var6 ^ 75392458966199L;

      final java.lang.Object var10005Arg1 = null;
      final java.lang.Object var10005Arg2 = null;

      java.lang.Integer var10005Arg0 = new Integer(var2);

      return method_71b44871b7dc(var10005Arg0, (TimeZone)var10005Arg1, (Locale)var10005Arg2, xorValue7);
   }

   public static FastDateFormat method_b8e511765223(int var0, Locale locale4, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue8 = var9 ^ 117880098202612L;

      final java.lang.Object var10005Arg1_ = null;

      java.lang.Integer var10005Arg0_ = new Integer(var0);

      return method_71b44871b7dc(var10005Arg0_, (TimeZone)var10005Arg1_, locale4, xorValue8);
   }

   public static FastDateFormat method_d9aa44ef1245(int var0, TimeZone timeZone3, long var2) {
      long var7 = var2;
      var7 = a ^ var7;
      long xorValue9 = var7 ^ 122954835435394L;

      final java.lang.Object var10005Arg2__ = null;

      java.lang.Integer var10005Arg0__ = new Integer(var0);

      return method_71b44871b7dc(var10005Arg0__, timeZone3, (Locale)var10005Arg2__, xorValue9);
   }

   public static synchronized FastDateFormat method_71b44871b7dc(int var0, TimeZone timeZone4, Locale locale5, long var3) {
      Locale locale6 = locale5;
      long var11 = var3;
      var11 = a ^ var11;
      long xorValue10 = var11 ^ 34298210629958L;

      Object var16 = new Integer(var0);
      if (timeZone4 != null) {
         var16 = new FastDateFormat$Pair(var16, timeZone4);
      }

      if (locale6 == null) {
         locale6 = Locale.getDefault();
      }

      FastDateFormat$Pair fastDateFormat$Pair = new FastDateFormat$Pair(var16, locale6);
      FastDateFormat fastDateFormat = (FastDateFormat)cDateInstanceCache.get(fastDateFormat$Pair);
      if (fastDateFormat == null) {
         try {
            fastDateFormat = getInstance(((SimpleDateFormat)DateFormat.getDateInstance(var0, locale6)).toPattern(), timeZone4, locale6, xorValue10);
            cDateInstanceCache.put(fastDateFormat$Pair, fastDateFormat);
         } catch (ClassCastException classCastException) {
            throw new IllegalArgumentException("No date pattern for locale: " + locale6);
         }
      }

      return fastDateFormat;
   }

   public static FastDateFormat method_8f895b8c0f54(int var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue11 = var6 ^ 82534825732493L;

      final java.lang.Object var10005Arg2___ = null;
      final java.lang.Object var10005Arg3___ = null;
      java.lang.Integer var10005Arg0___ = new Integer(var0);

      return method_4380f5fa30b3(var10005Arg0___, xorValue11, (TimeZone)var10005Arg2___, (Locale)var10005Arg3___);
   }

   public static FastDateFormat method_a519935b035a(int var0, long var1, Locale locale7) {
      long var7 = var1;

      var7 = a ^ var7;
      long xorValue12 = var7 ^ 83160290651745L;

      final java.lang.Object var10005Arg2____ = null;

      java.lang.Integer var10005Arg0____ = new Integer(var0);

      return method_4380f5fa30b3(var10005Arg0____, xorValue12, (TimeZone)var10005Arg2____, locale7);
   }

   public static FastDateFormat getTimeInstance(long var0, int var2, TimeZone timeZone5) {
      long var9 = var0;

      var9 = a ^ var9;
      long xorValue13 = var9 ^ 61110661642627L;

      final java.lang.Object var10005Arg3_____ = null;
      java.lang.Integer var10005Arg0_____ = new Integer(var2);

      return method_4380f5fa30b3(var10005Arg0_____, xorValue13, timeZone5, (Locale)var10005Arg3_____);
   }

   public static synchronized FastDateFormat method_4380f5fa30b3(int var0, long var1, TimeZone timeZone6, Locale locale8) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue14 = var8 ^ 105334723604174L;

      Object var16 = new Integer(var0);
      if (timeZone6 != null) {
         var16 = new FastDateFormat$Pair(var16, timeZone6);
      }

      FastDateFormat$Pair fastDateFormat$Pair2 = new FastDateFormat$Pair(var16, locale8);
      FastDateFormat fastDateFormat = (FastDateFormat)cTimeInstanceCache.get(fastDateFormat$Pair2);
      if (fastDateFormat == null) {
         try {
            fastDateFormat = getInstance(((SimpleDateFormat)DateFormat.getTimeInstance(var0, locale8)).toPattern(), timeZone6, locale8, xorValue14);
            cTimeInstanceCache.put(fastDateFormat$Pair2, fastDateFormat);
         } catch (ClassCastException classCastException2) {
            throw new IllegalArgumentException("No date pattern for locale: " + locale8);
         }
      }

      return fastDateFormat;
   }

   public static FastDateFormat method_fc9b03ec188b(long var0, int var2, int var3) {
      long var9 = var0;

      var9 = a ^ var9;
      long xorValue15 = var9 ^ 30091467994557L;

      final java.lang.Object var10006Arg3 = null;
      final java.lang.Object var10006Arg4 = null;
      java.lang.Long var10006Arg1 = new Long(xorValue15);
      java.lang.Integer var10006Arg0 = new Integer(var2);

      return method_f37c673e466c(var10006Arg0, var10006Arg1, var3, (TimeZone)var10006Arg3, (Locale)var10006Arg4);
   }

   public static FastDateFormat getDateTimeInstance(int var0, long var1, int var3, Locale locale9) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue16 = var8 ^ 135565567186760L;

      final java.lang.Object var10006Arg3_ = null;

      java.lang.Long var10006Arg1_ = new Long(xorValue16);
      java.lang.Integer var10006Arg0_ = new Integer(var0);

      return method_f37c673e466c(var10006Arg0_, var10006Arg1_, var3, (TimeZone)var10006Arg3_, locale9);
   }

   public static FastDateFormat method_31d87bb3bee5(int var0, int var1, TimeZone timeZone7, long var3) {
      long var8 = var3;
      var8 = a ^ var8;
      long xorValue17 = var8 ^ 136632382144211L;

      final java.lang.Object var10006Arg4__ = null;
      java.lang.Long var10006Arg1__ = new Long(xorValue17);
      java.lang.Integer var10006Arg0__ = new Integer(var0);

      return method_f37c673e466c(var10006Arg0__, var10006Arg1__, var1, timeZone7, (Locale)var10006Arg4__);
   }

   public static synchronized FastDateFormat method_f37c673e466c(int var0, long var1, int var3, TimeZone timeZone8, Locale locale10) {
      long var13 = var1;

      var13 = a ^ var13;
      long xorValue18 = var13 ^ 40672581790821L;

      FastDateFormat$Pair fastDateFormat$Pair3 = new FastDateFormat$Pair(new Integer(var0), new Integer(var3));
      if (timeZone8 != null) {
         fastDateFormat$Pair3 = new FastDateFormat$Pair(fastDateFormat$Pair3, timeZone8);
      }

      FastDateFormat$Pair fastDateFormat$Pair4 = new FastDateFormat$Pair(fastDateFormat$Pair3, locale10);
      FastDateFormat fastDateFormat = (FastDateFormat)cDateTimeInstanceCache.get(fastDateFormat$Pair4);
      if (fastDateFormat == null) {
         try {
            fastDateFormat = getInstance(((SimpleDateFormat)DateFormat.getDateTimeInstance(var0, var3, locale10)).toPattern(), timeZone8, locale10, xorValue18);
            cDateTimeInstanceCache.put(fastDateFormat$Pair4, fastDateFormat);
         } catch (ClassCastException classCastException3) {
            throw new IllegalArgumentException("No date time pattern for locale: " + locale10);
         }
      }

      return fastDateFormat;
   }

   static synchronized String getTimeZoneDisplay(long var0, TimeZone timeZone9, boolean var3, int var4, Locale locale11) {
      FastDateFormat$TimeZoneDisplayKey fastDateFormat$TimeZoneDisplayKey = new FastDateFormat$TimeZoneDisplayKey(timeZone9, var3, var4, locale11);
      String timeZoneDisplay = (String)cTimeZoneDisplayCache.get(fastDateFormat$TimeZoneDisplayKey);
      if (timeZoneDisplay == null) {
         timeZoneDisplay = timeZone9.getDisplayName(var3, var4, locale11);
         cTimeZoneDisplayCache.put(fastDateFormat$TimeZoneDisplayKey, timeZoneDisplay);
      }

      return timeZoneDisplay;
   }

   private static synchronized String getDefaultPattern(long var0) {
      if (cDefaultPattern == null) {
         cDefaultPattern = new SimpleDateFormat().toPattern();
      }

      return cDefaultPattern;
   }

   protected FastDateFormat(String mPattern2, TimeZone mTimeZone2, Locale mLocale2) {
      if (mPattern2 == null) {
         throw new IllegalArgumentException("The pattern must not be null");
      }

      this.mPattern = mPattern2;
      this.mTimeZoneForced = mTimeZone2 != null;
      if (mTimeZone2 == null) {
         mTimeZone2 = TimeZone.getDefault();
      }

      this.mTimeZone = mTimeZone2;
      this.mLocaleForced = mLocale2 != null;
      if (mLocale2 == null) {
         mLocale2 = Locale.getDefault();
      }

      this.mLocale = mLocale2;
   }

   protected void init(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue19 = var7 ^ 60479629402023L;
      long xorValue20 = var7 ^ 135920308279920L;

      List list = this.parsePattern(xorValue20);
      this.mRules = ((org.apache.commons.lang.time.FastDateFormat$Rule[]) list.toArray(new FastDateFormat$Rule[list.size()]));
      int mMaxLengthEstimate2 = 0;
      int length2 = this.mRules.length;

      while (--length2 >= 0) {
         FastDateFormat$Rule fastDateFormat$Rule = this.mRules[length2];

         mMaxLengthEstimate2 += fastDateFormat$Rule.estimateLength(xorValue19);
      }

      this.mMaxLengthEstimate = mMaxLengthEstimate2;
   }

   protected List parsePattern(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue21 = var7 ^ 122171016100800L;
      long xorValue22 = var7 ^ 129234128313709L;
      DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(this.mLocale);
      ArrayList arrayList = new ArrayList();
      String[] eras = dateFormatSymbols.getEras();
      String[] months = dateFormatSymbols.getMonths();
      String[] shortMonths = dateFormatSymbols.getShortMonths();
      String[] weekdays = dateFormatSymbols.getWeekdays();
      String[] shortWeekdays = dateFormatSymbols.getShortWeekdays();
      String[] amPmStrings = dateFormatSymbols.getAmPmStrings();
      int mPatternLength = this.mPattern.length();
      int[] intArray = new int[1];

      for (int var44 = 0; var44 < mPatternLength; var44++) {
         intArray[0] = var44;

         String var24 = this.parseToken(this.mPattern, intArray, xorValue21);
         var44 = intArray[0];
         int var25 = var24.length();
         if (var25 == 0) {
            break;
         }

         char var27 = var24.charAt(0);
         FastDateFormat$Rule fastDateFormat$Rule2;
         switch (var27) {
            case '\'':
            String var28 = var24.substring(1);
            if (var28.length() == 1) {
               fastDateFormat$Rule2 = new FastDateFormat$CharacterLiteral(var28.charAt(0));
            } else {
               fastDateFormat$Rule2 = new FastDateFormat$StringLiteral(var28);
            }
            break;
            case '(':
            case ')':
            case '*':
            case '+':
            case ',':
            case '-':
            case '.':
            case '/':
            case '0':
            case '1':
            case '2':
            case '3':
            case '4':
            case '5':
            case '6':
            case '7':
            case '8':
            case '9':
            case ':':
            case ';':
            case '<':
            case '=':
            case '>':
            case '?':
            case '@':
            case 'A':
            case 'B':
            case 'C':
            case 'I':
            case 'J':
            case 'L':
            case 'N':
            case 'O':
            case 'P':
            case 'Q':
            case 'R':
            case 'T':
            case 'U':
            case 'V':
            case 'X':
            case 'Y':
            case '[':
            case '\\':
            case ']':
            case '^':
            case '_':
            case '`':
            case 'b':
            case 'c':
            case 'e':
            case 'f':
            case 'g':
            case 'i':
            case 'j':
            case 'l':
            case 'n':
            case 'o':
            case 'p':
            case 'q':
            case 'r':
            case 't':
            case 'u':
            case 'v':
            case 'x':
            default:
            throw new IllegalArgumentException("Illegal pattern component: " + var24);
            case 'D':
            java.lang.Integer var54Arg0 = null;
            java.lang.Long var54Arg1 = null;
            final java.lang.Integer var54Arg2 = new Integer(var25);
            var54Arg1 = new Long(xorValue22);
            var54Arg0 = new Integer(6);

            fastDateFormat$Rule2 = this.selectNumberRule(var54Arg0, var54Arg1, var54Arg2);
            break;
            case 'E':
            fastDateFormat$Rule2 = new FastDateFormat$TextField(7, var25 < 4 ? shortWeekdays : weekdays);
            break;
            case 'F':
            java.lang.Integer var53Arg0 = null;
            java.lang.Long var53Arg1 = null;
            final java.lang.Integer var53Arg2 = new Integer(var25);
            var53Arg1 = new Long(xorValue22);
            var53Arg0 = new Integer(8);

            fastDateFormat$Rule2 = this.selectNumberRule(var53Arg0, var53Arg1, var53Arg2);
            break;
            case 'G':
            fastDateFormat$Rule2 = new FastDateFormat$TextField(0, eras);
            break;
            case 'H':
            java.lang.Integer var52Arg0 = null;
            java.lang.Long var52Arg1 = null;
            final java.lang.Integer var52Arg2 = new Integer(var25);
            var52Arg1 = new Long(xorValue22);
            var52Arg0 = new Integer(11);

            fastDateFormat$Rule2 = this.selectNumberRule(var52Arg0, var52Arg1, var52Arg2);
            break;
            case 'K':
            java.lang.Integer var51Arg0 = null;
            java.lang.Long var51Arg1 = null;
            final java.lang.Integer var51Arg2 = new Integer(var25);
            var51Arg1 = new Long(xorValue22);
            var51Arg0 = new Integer(10);

            fastDateFormat$Rule2 = this.selectNumberRule(var51Arg0, var51Arg1, var51Arg2);
            break;
            case 'M':
            if (var25 >= 4) {
               fastDateFormat$Rule2 = new FastDateFormat$TextField(2, months);
            } else if (var25 == 3) {
               fastDateFormat$Rule2 = new FastDateFormat$TextField(2, shortMonths);
            } else if (var25 == 2) {
               fastDateFormat$Rule2 = FastDateFormat$TwoDigitMonthField.INSTANCE;
            } else {
               fastDateFormat$Rule2 = FastDateFormat$UnpaddedMonthField.INSTANCE;
            }
            break;
            case 'S':
            java.lang.Integer var50Arg0 = null;
            java.lang.Long var50Arg1 = null;
            final java.lang.Integer var50Arg2 = new Integer(var25);
            var50Arg1 = new Long(xorValue22);
            var50Arg0 = new Integer(14);

            fastDateFormat$Rule2 = this.selectNumberRule(var50Arg0, var50Arg1, var50Arg2);
            break;
            case 'W':
            java.lang.Integer var49Arg0 = null;
            java.lang.Long var49Arg1 = null;
            final java.lang.Integer var49Arg2 = new Integer(var25);
            var49Arg1 = new Long(xorValue22);
            var49Arg0 = new Integer(4);

            fastDateFormat$Rule2 = this.selectNumberRule(var49Arg0, var49Arg1, var49Arg2);
            break;
            case 'Z':
            if (var25 == 1) {
               fastDateFormat$Rule2 = FastDateFormat$TimeZoneNumberRule.INSTANCE_NO_COLON;
            } else {
               fastDateFormat$Rule2 = FastDateFormat$TimeZoneNumberRule.INSTANCE_COLON;
            }
            break;
            case 'a':
            fastDateFormat$Rule2 = new FastDateFormat$TextField(9, amPmStrings);
            break;
            case 'd':
            java.lang.Integer var48Arg0 = null;
            java.lang.Long var48Arg1 = null;
            final java.lang.Integer var48Arg2 = new Integer(var25);
            var48Arg1 = new Long(xorValue22);
            var48Arg0 = new Integer(5);

            fastDateFormat$Rule2 = this.selectNumberRule(var48Arg0, var48Arg1, var48Arg2);
            break;
            case 'h':
            java.lang.Integer var55Arg0 = null;
            java.lang.Long var55Arg1 = null;
            final java.lang.Integer var55Arg2 = new Integer(var25);
            var55Arg1 = new Long(xorValue22);
            var55Arg0 = new Integer(10);

            fastDateFormat$Rule2 = new FastDateFormat$TwelveHourField(this.selectNumberRule(var55Arg0, var55Arg1, var55Arg2));
            break;
            case 'k':
            java.lang.Integer var10007Arg0 = null;
            java.lang.Long var10007Arg1 = null;
            final java.lang.Integer var10007Arg2 = new Integer(var25);
            var10007Arg1 = new Long(xorValue22);
            var10007Arg0 = new Integer(11);

            fastDateFormat$Rule2 = new FastDateFormat$TwentyFourHourField(this.selectNumberRule(var10007Arg0, var10007Arg1, var10007Arg2));
            break;
            case 'm':
            java.lang.Integer var47Arg0 = null;
            java.lang.Long var47Arg1 = null;
            final java.lang.Integer var47Arg2 = new Integer(var25);
            var47Arg1 = new Long(xorValue22);
            var47Arg0 = new Integer(12);

            fastDateFormat$Rule2 = this.selectNumberRule(var47Arg0, var47Arg1, var47Arg2);
            break;
            case 's':
            java.lang.Integer var46Arg0 = null;
            java.lang.Long var46Arg1 = null;
            final java.lang.Integer var46Arg2 = new Integer(var25);
            var46Arg1 = new Long(xorValue22);
            var46Arg0 = new Integer(13);

            fastDateFormat$Rule2 = this.selectNumberRule(var46Arg0, var46Arg1, var46Arg2);
            break;
            case 'w':
            java.lang.Integer var45Arg0 = null;
            java.lang.Long var45Arg1 = null;
            final java.lang.Integer var45Arg2 = new Integer(var25);
            var45Arg1 = new Long(xorValue22);
            var45Arg0 = new Integer(3);

            fastDateFormat$Rule2 = this.selectNumberRule(var45Arg0, var45Arg1, var45Arg2);
            break;
            case 'y':
            if (var25 >= 4) {
               java.lang.Integer var10005Arg0______ = null;
               java.lang.Long var10005Arg1______ = null;

               var10005Arg1______ = new Long(xorValue22);
               var10005Arg0______ = new Integer(1);

               fastDateFormat$Rule2 = this.selectNumberRule(var10005Arg0______, var10005Arg1______, var25);
            } else {
               fastDateFormat$Rule2 = FastDateFormat$TwoDigitYearField.INSTANCE;
            }
            break;
            case 'z':
            if (var25 >= 4) {
               fastDateFormat$Rule2 = new FastDateFormat$TimeZoneNameRule(this.mTimeZone, this.mTimeZoneForced, this.mLocale, 1);
            } else {
               fastDateFormat$Rule2 = new FastDateFormat$TimeZoneNameRule(this.mTimeZone, this.mTimeZoneForced, this.mLocale, 0);
            }
         }

         arrayList.add(fastDateFormat$Rule2);
      }

      return arrayList;
   }

   protected String parseToken(String var1, int[] intArray2, long var3) {
      long var11 = var3;
      var11 = a ^ var11;
      long xorValue23 = var11 ^ 130313607702225L;
      StrBuilder strBuilder = new StrBuilder();
      int var16 = intArray2[0];
      int var17 = var1.length();
      char var18 = var1.charAt(var16);
      if (var18 >= 'A' && var18 <= 'Z' || var18 >= 'a' && var18 <= 'z') {
         java.lang.Integer var30Slot0 = null;
         java.lang.Long var30Slot1 = new Long(xorValue23);
         var30Slot0 = new Integer(var18);

         strBuilder.method_c030eca8aad1(var30Slot0, var30Slot1);

         while (var16 + 1 < var17) {
            if (var1.charAt(var16 + 1) != var18) {
               break;
            }

            java.lang.Integer var30Slot0_ = null;
            java.lang.Long var30Slot1_ = new Long(xorValue23);
            var30Slot0_ = new Integer(var18);

            strBuilder.method_c030eca8aad1(var30Slot0_, var30Slot1_);
            var16++;
         }
      } else {
         java.lang.Integer var10004Slot0 = null;
         java.lang.Long var10004Slot1 = new Long(xorValue23);
         var10004Slot0 = new Integer(39);

         strBuilder.method_c030eca8aad1(var10004Slot0, var10004Slot1);
         boolean var19 = false;

         while (var16 < var17) {
            var18 = var1.charAt(var16);
            if (var18 == '\'') {
               if (var16 + 1 < var17 && var1.charAt(var16 + 1) == '\'') {
                  var16++;
                  java.lang.Integer var10004Slot0_ = null;
                  java.lang.Long var10004Slot1_ = new Long(xorValue23);
                  var10004Slot0_ = new Integer(var18);

                  strBuilder.method_c030eca8aad1(var10004Slot0_, var10004Slot1_);
               } else {
                  var19 = !var19;
               }
            } else {
               if (!var19 && (var18 >= 'A' && var18 <= 'Z' || var18 >= 'a' && var18 <= 'z')) {
                  var16--;
                  break;
               }

               java.lang.Integer var10004Slot0__ = null;
               java.lang.Long var10004Slot1__ = new Long(xorValue23);
               var10004Slot0__ = new Integer(var18);

               strBuilder.method_c030eca8aad1(var10004Slot0__, var10004Slot1__);
            }

            var16++;
         }
      }

      intArray2[0] = var16;
      return strBuilder.toString();
   }

   protected FastDateFormat$NumberRule selectNumberRule(int var1, long var2, int var4) {
      switch (var4) {
         case 1:
         return new FastDateFormat$UnpaddedNumberField(var1);
         case 2:
         return new FastDateFormat$TwoDigitNumberField(var1);
         default:
         return new FastDateFormat$PaddedNumberField(var1, var4);
      }
   }

   public StringBuffer format(Object var1, StringBuffer stringBuffer, FieldPosition fieldPosition) {
      long xorValue24 = a ^ 112393526319997L;
      long xorValue25 = xorValue24 ^ 44159954984214L;
      long xorValue26 = xorValue24 ^ 422362051229L;
      long xorValue27 = xorValue24 ^ 3582204770695L;
      if (var1 instanceof Date) {
         return this.method_c2b5ec8273d3((((Date)var1)), stringBuffer, xorValue27);
      }
      if (var1 instanceof Calendar) {
         return this.format((((Calendar)var1)), xorValue26, stringBuffer);
      }
      if (var1 instanceof Long) {
         long var10001 = (Long)var1;

         java.lang.Long var10005Arg0_______ = new Long(var10001);

         return this.method_b22b68958c82(var10005Arg0_______, xorValue25, stringBuffer);
      }

      throw new IllegalArgumentException("Unknown class: " + (var1 == null ? "<null>" : var1.getClass().getName()));
   }

   public String method_9751713f40c3(long var1, int var3, int var4, int var5) {
      long xorValue28 = (((long)var3 << 32 | (long)var4 << 48 >>> 32 | (long)var5 << 48 >>> 48) ^ a) ^ 45441239246627L;

      return this.method_d26fa53e979c(xorValue28, (Date)new Date(var1));
   }

   public String method_d26fa53e979c(long var1, Date date2) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue29 = var8 ^ 21967152636324L;
      GregorianCalendar gregorianCalendar = new GregorianCalendar(this.mTimeZone, this.mLocale);
      gregorianCalendar.setTime(date2);

      final java.lang.StringBuffer stringBuffer2 = new StringBuffer(this.mMaxLengthEstimate);
      return this.applyRules((Calendar)((java.lang.Object) gregorianCalendar), xorValue29, stringBuffer2).toString();
   }

   public String method_4e7a11f25e1a(Calendar calendar, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue30 = var9 ^ 12610822686913L;

      final java.lang.StringBuffer stringBuffer3 = new StringBuffer(this.mMaxLengthEstimate);
      return this.format(calendar, xorValue30, stringBuffer3).toString();
   }

   public StringBuffer method_b22b68958c82(long var1, long var3, StringBuffer stringBuffer4) {
      long var12 = var3;

      var12 = a ^ var12;
      long xorValue31 = var12 ^ 24928109296129L;

      return this.method_c2b5ec8273d3((Date)new Date(var1), stringBuffer4, xorValue31);
   }

   public StringBuffer method_c2b5ec8273d3(Date date3, StringBuffer stringBuffer5, long var3) {
      long var11 = var3;
      var11 = a ^ var11;
      long xorValue32 = var11 ^ 89227534360631L;
      GregorianCalendar gregorianCalendar2 = new GregorianCalendar(this.mTimeZone);
      gregorianCalendar2.setTime(date3);

      return this.applyRules((Calendar)gregorianCalendar2, xorValue32, stringBuffer5);
   }

   public StringBuffer format(Calendar calendar2, long var2, StringBuffer stringBuffer6) {
      Calendar calendar3 = calendar2;
      long var11 = var2;

      var11 = a ^ var11;
      long xorValue33 = var11 ^ 90188907473709L;
      if (this.mTimeZoneForced) {
         calendar3.getTime();
         calendar3 = (Calendar)calendar3.clone();
         calendar3.setTimeZone(this.mTimeZone);
      }

      return this.applyRules(calendar3, xorValue33, stringBuffer6);
   }

   protected StringBuffer applyRules(Calendar calendar4, long var2, StringBuffer stringBuffer7) {
      long var9 = var2;

      var9 = a ^ var9;
      long xorValue34 = var9 ^ 85771330610888L;
      int var13 = (int)((var9 ^ 85771330610888L) >>> 32);
      int var14 = (int)(xorValue34 << 32 >>> 32);
      FastDateFormat$Rule[] mRules2 = this.mRules;
      int length3 = this.mRules.length;
      FastDateFormat$Rule fastDateFormat$Rule3 = null;
      int var18 = 0;

      while (true) {
         while (var18 >= length3) {
            if (var9 > 0L) {
               return stringBuffer7;
            }
         }

         fastDateFormat$Rule3 = mRules2[var18];

         java.lang.Integer var10006Arg1___ = null;

         var10006Arg1___ = new Integer(var13);

         fastDateFormat$Rule3.appendTo(stringBuffer7, var10006Arg1___, var14, calendar4);
         var18++;
      }
   }

   public Object parseObject(String var1, ParsePosition parsePosition) {
      parsePosition.setIndex(0);
      parsePosition.setErrorIndex(0);
      return null;
   }

   public String getPattern() {
      return this.mPattern;
   }

   public TimeZone getTimeZone() {
      return this.mTimeZone;
   }

   public boolean getTimeZoneOverridesCalendar() {
      return this.mTimeZoneForced;
   }

   public Locale getLocale() {
      return this.mLocale;
   }

   public int getMaxLengthEstimate() {
      return this.mMaxLengthEstimate;
   }

   public boolean equals(Object var1) {
      if (!(var1 instanceof FastDateFormat)) {
         return false;
      }

      FastDateFormat fastDateFormat = (FastDateFormat)var1;
      return (this.mPattern == fastDateFormat.mPattern || this.mPattern.equals(fastDateFormat.mPattern))
      && (this.mTimeZone == fastDateFormat.mTimeZone || this.mTimeZone.equals(fastDateFormat.mTimeZone))
      && (this.mLocale == fastDateFormat.mLocale || this.mLocale.equals(fastDateFormat.mLocale))
      && this.mTimeZoneForced == fastDateFormat.mTimeZoneForced
      && this.mLocaleForced == fastDateFormat.mLocaleForced;
   }

   public int hashCode() {
      int var4 = 0;
      var4 += this.mPattern.hashCode();
      var4 += this.mTimeZone.hashCode();
      var4 += this.mTimeZoneForced ? 1 : 0;
      var4 += this.mLocale.hashCode();
      return var4 + (this.mLocaleForced ? 1 : 0);
   }

   public String toString() {
      return "FastDateFormat[" + this.mPattern + "]";
   }

   private void readObject(ObjectInputStream objectInputStream, long xorValue35) throws java.io.IOException, ClassNotFoundException {
      xorValue35 = a ^ xorValue35;
      long xorValue36 = xorValue35 ^ 131650585397938L;
      objectInputStream.defaultReadObject();

      this.init(xorValue36);
   }

   public static void setFastDateFormatControlState(String[] stringArray) {
      Vulcan_o = stringArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_fe4a083f1e12(String[] stringArray) {
      setFastDateFormatControlState(stringArray);
   }

   public static String[] getFastDateFormatControlState() {
      return Vulcan_o;
   }

   // Legacy entry retained for reflective and external callers.
   public static String[] method_9d1ecdf6f23f() {
      return getFastDateFormatControlState();
   }

   private static ClassCastException a(ClassCastException classCastException4) {
      return classCastException4;
   }
}
