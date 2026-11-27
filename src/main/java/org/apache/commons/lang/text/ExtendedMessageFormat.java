package org.apache.commons.lang.text;

import java.text.Format;
import java.text.MessageFormat;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.apache.commons.lang.ObjectUtils;
import org.apache.commons.lang.Validate;

public class ExtendedMessageFormat extends MessageFormat {
   private static final long serialVersionUID = -2362048321261811743L;
   private static final int HASH_SEED = 31;
   private static final String DUMMY_PATTERN = "";
   private static final String ESCAPED_QUOTE = "''";
   private static final char START_FMT = ',';
   private static final char END_FE = '}';
   private static final char START_FE = '{';
   private static final char QUOTE = '\'';
   private String toPattern;
   private final Map registry;
   private static final long a = 94439507688280L;

   public ExtendedMessageFormat(String var1) {
      this(var1, Locale.getDefault());
   }

   public ExtendedMessageFormat(String var1, Locale locale) {
      this(var1, locale, null);
   }

   public ExtendedMessageFormat(String var1, Map map) {
      this(var1, Locale.getDefault(), map);
   }

   public ExtendedMessageFormat(String var1, Locale locale2, Map registry2) {
      super("");
      this.setLocale(locale2);
      this.registry = registry2;
      this.applyPattern(var1);
   }

   public String toPattern() {
      return this.toPattern;
   }

   public final void applyPattern(String var1) {
      long xorValue = a ^ 39723084207098L;
      long xorValue2 = xorValue ^ 113323040922930L;
      long xorValue3 = xorValue ^ 96845816842249L;
      long xorValue4 = xorValue ^ 7860739411175L;
      long xorValue5 = xorValue ^ 80501382575121L;
      long xorValue6 = xorValue ^ 100719465952670L;
      long xorValue7 = xorValue ^ 14171084682335L;
      long xorValue8 = xorValue ^ 104309211598949L;
      int var16 = (int)((xorValue ^ 104309211598949L) >>> 48);
      int var17 = (int)(xorValue8 << 16 >>> 32);
      int var18 = (int)(xorValue8 << 48 >>> 48);
      long xorValue9 = xorValue ^ 81354799892012L;
      long xorValue10 = xorValue ^ 66763988492346L;
      long xorValue11 = xorValue ^ 82581861775312L;
      long xorValue12 = xorValue ^ 85939809344314L;
      if (this.registry == null) {
         super.applyPattern(var1);
         this.toPattern = super.toPattern();
      } else {
         ArrayList arrayList = new ArrayList();
         ArrayList arrayList2 = new ArrayList();
         StrBuilder strBuilder = new StrBuilder(var1.length());
         ParsePosition parsePosition = new ParsePosition(0);
         char[] charArray = var1.toCharArray();
         int var33 = 0;

         while (parsePosition.getIndex() < var1.length()) {
            switch (charArray[parsePosition.getIndex()]) {
               case '\'':
               java.lang.Long var10007Arg0_ = null;

               final java.text.ParsePosition parsePosition2 = parsePosition;
               final org.apache.commons.lang.text.StrBuilder strBuilder6 = strBuilder;
               final java.lang.Boolean var10007Arg4_ = new Boolean(true);
               var10007Arg0_ = new Long(xorValue12);

               this.appendQuotedString(var10007Arg0_, var1, parsePosition2, strBuilder6, var10007Arg4_);
               break;
               case '{':
               var33++;

               final java.text.ParsePosition parsePosition3 = parsePosition;
               final java.lang.Long var39Arg2_ = new Long(xorValue3);
               this.seekNonWs(var1, parsePosition3, var39Arg2_);
               int index = parsePosition.getIndex();
               final java.text.ParsePosition parsePosition4 = parsePosition;

               java.lang.Long var41Slot1 = new Long(xorValue9);
               java.text.ParsePosition parsePosition5 = this.next(parsePosition4);
               int var35 = this.readArgumentIndex(var1, var41Slot1, parsePosition5);
               java.lang.Integer var10004Slot0 = null;
               java.lang.Long var10004Slot1 = new Long(xorValue5);
               var10004Slot0 = new Integer(123);

               StrBuilder strBuilder2 = strBuilder.method_c030eca8aad1(var10004Slot0, var10004Slot1);
               java.lang.Long var10004Slot0_ = null;
               java.lang.Integer var10004Slot1_ = new Integer(var35);
               var10004Slot0_ = new Long(xorValue10);

               strBuilder2.method_e90d8bbded4e(var10004Slot0_, var10004Slot1_);

               final java.text.ParsePosition parsePosition6 = parsePosition;
               final java.lang.Long var44Arg2 = new Long(xorValue3);
               this.seekNonWs(var1, parsePosition6, var44Arg2);
               Format format2 = null;
               String var37 = null;
               if (charArray[parsePosition.getIndex()] == ',') {
                  var37 = this.parseFormatDescription(var1, xorValue6, this.next(parsePosition));

                  format2 = this.getFormat(var37, xorValue2);
                  if (format2 == null) {
                     java.lang.Integer var10004Slot0__ = null;
                     java.lang.Long var10004Slot1__ = new Long(xorValue5);
                     var10004Slot0__ = new Integer(44);

                     strBuilder2 = strBuilder.method_c030eca8aad1(var10004Slot0__, var10004Slot1__);

                     strBuilder2.method_3b70779378b4(xorValue7, var37);
                  }
               }

               arrayList.add(format2);
               arrayList2.add(format2 == null ? null : var37);
               java.lang.Long var10003Slot0 = null;
               java.lang.Boolean var10003Slot1 = new Boolean(arrayList.size() == var33);
               var10003Slot0 = new Long(xorValue4);

               Validate.method_1173c48e35d2(var10003Slot0, var10003Slot1);
               java.lang.Long var10003Slot0_ = null;
               java.lang.Boolean var10003Slot1_ = new Boolean(arrayList2.size() == var33);
               var10003Slot0_ = new Long(xorValue4);

               Validate.method_1173c48e35d2(var10003Slot0_, var10003Slot1_);
               if (charArray[parsePosition.getIndex()] != '}') {
                  throw new IllegalArgumentException("Unreadable format element at position " + index);
               }
               default:
               char var61 = charArray[parsePosition.getIndex()];
               java.lang.Integer var66Arg0 = null;
               final java.lang.Long var66Arg1 = new Long(xorValue5);
               var66Arg0 = new Integer(var61);

               strBuilder.method_c030eca8aad1(var66Arg0, var66Arg1);
               final java.text.ParsePosition parsePosition7 = parsePosition;
               this.next(parsePosition7);
            }
         }

         super.applyPattern(strBuilder.toString());

         final java.lang.String var54Arg1 = super.toPattern();

         this.toPattern = this.insertFormats(xorValue11, var54Arg1, arrayList2);
         short var62 = (short)var16;
         java.lang.Integer var10006Arg0 = null;

         java.lang.Integer var10006Arg2 = null;

         var10006Arg2 = new Integer(var17);

         var10006Arg0 = new Integer(var62);

         if (this.containsElements(var10006Arg0, (Collection)((java.lang.Object) arrayList), var10006Arg2, var18)) {
            Format[] formats = this.getFormats();
            int var57 = 0;

            for (Format format3 : ((java.lang.Iterable<Format>) (java.lang.Iterable<?>) arrayList)) {
               if (format3 != null) {
                  formats[var57] = format3;
               }

               var57++;
            }

            super.setFormats(formats);
         }
      }
   }

   public void setFormat(int var1, Format format4) {
      throw new UnsupportedOperationException();
   }

   public void setFormatByArgumentIndex(int var1, Format format5) {
      throw new UnsupportedOperationException();
   }

   public void setFormats(Format[] formatArray) {
      throw new UnsupportedOperationException();
   }

   public void setFormatsByArgumentIndex(Format[] formatArray2) {
      throw new UnsupportedOperationException();
   }

   public boolean equals(Object var1) {
      long xorValue13 = (a ^ 25492711825490L) ^ 76494839622747L;
      if (var1 == this) {
         return true;
      }

      if (var1 == null || !super.equals(var1) || ObjectUtils.notEqual(this.getClass(), xorValue13, var1.getClass())) {
         return false;
      }

      ExtendedMessageFormat extendedMessageFormat = (ExtendedMessageFormat)var1;
      String toPattern2 = extendedMessageFormat.toPattern;

      if (ObjectUtils.notEqual(this.toPattern, xorValue13, toPattern2)) {
         return false;
      }

      Map registry3 = extendedMessageFormat.registry;

      return !ObjectUtils.notEqual(((java.lang.Object) this.registry), xorValue13, ((java.lang.Object) registry3));
   }

   public int hashCode() {
      long xorValue14 = (a ^ 78892405312874L) ^ 13301426908272L;
      int var5 = super.hashCode();
      int var10000 = 31 * var5;

      var5 = var10000 + ObjectUtils.hashCode(xorValue14, ((java.lang.Object) this.registry));
      var10000 = 31 * var5;
      String toPattern3 = this.toPattern;

      return var10000 + ObjectUtils.hashCode(xorValue14, ((java.lang.Object) toPattern3));
   }

   private Format getFormat(String var1, long var2) {
      if (this.registry != null) {
         String var12 = var1;
         String var13 = null;
         int var14 = var1.indexOf(44);
         if (var14 > 0) {
            var12 = var1.substring(0, var14).trim();
            var13 = var1.substring(var14 + 1).trim();
         }

         FormatFactory formatFactory = (FormatFactory)this.registry.get(var12);
         if (formatFactory != null) {
            return formatFactory.getFormat(new Object[]{var12, var13, this.getLocale()});
         }
      }

      return null;
   }

   private int readArgumentIndex(String var1, long var2, ParsePosition parsePosition8) {
      long var10 = var2;

      var10 = a ^ var10;
      long xorValue15 = var10 ^ 74823266923901L;
      long xorValue16 = var10 ^ 93659193395557L;
      int index = parsePosition8.getIndex();

      this.seekNonWs(var1, parsePosition8, xorValue15);
      StrBuilder strBuilder = new StrBuilder();
      boolean var20 = false;

      while (!var20 && parsePosition8.getIndex() < var1.length()) {
         {
            char var21 = var1.charAt(parsePosition8.getIndex());
            if (Character.isWhitespace(var21)) {
               this.seekNonWs(var1, parsePosition8, xorValue15);
               var21 = var1.charAt(parsePosition8.getIndex());
               if (var21 != ',' && var21 != '}') {
                  var20 = true;
               } else {
                  if ((var21 == ',' || var21 == '}')
                     && (strBuilder.length() > 0)) {
                     try {
                        return Integer.parseInt(strBuilder.toString());
                     } catch (NumberFormatException numberFormatException) {
                     }
                  }
                  var20 = !Character.isDigit(var21);
                  java.lang.Integer var10004Arg0 = null;
                  var10004Arg0 = new Integer(var21);
                  strBuilder.method_c030eca8aad1(var10004Arg0, xorValue16);
               }
            } else {
               if ((var21 == ',' || var21 == '}')
                  && (strBuilder.length() > 0)) {
                  try {
                     return Integer.parseInt(strBuilder.toString());
                  } catch (NumberFormatException numberFormatException) {
                  }
               }
               var20 = !Character.isDigit(var21);
               java.lang.Integer var10004Arg0 = null;
               var10004Arg0 = new Integer(var21);
               strBuilder.method_c030eca8aad1(var10004Arg0, xorValue16);
            }
         }

         this.next(parsePosition8);
      }

      if (var20) {
         throw new IllegalArgumentException("Invalid format argument index at position " + index + ": " + var1.substring(index, parsePosition8.getIndex()));
      }

      throw new IllegalArgumentException("Unterminated format element at position " + index);
   }

   private String parseFormatDescription(String var1, long var2, ParsePosition parsePosition9) {
      long var10 = var2;

      var10 = a ^ var10;
      long xorValue17 = var10 ^ 98836650591988L;
      long xorValue18 = var10 ^ 95014712592079L;

      int index = parsePosition9.getIndex();

      this.seekNonWs(var1, parsePosition9, xorValue18);
      int index2 = parsePosition9.getIndex();
      int var20 = 1;

      while (parsePosition9.getIndex() < var1.length()) {
         switch (var1.charAt(parsePosition9.getIndex())) {
            case '\'':
            java.lang.String var10006Arg0___ = null;
            java.lang.Long var10006Arg1___ = null;

            final java.lang.Boolean var10006Arg3___ = new Boolean(false);
            var10006Arg1___ = new Long(xorValue17);
            var10006Arg0___ = var1;

            this.getQuotedString(var10006Arg0___, var10006Arg1___, parsePosition9, var10006Arg3___);
            break;
            case '{':
            var20++;
            break;
            case '}':
            if (--var20 == 0) {
               return var1.substring(index2, parsePosition9.getIndex());
            }
         }

         this.next(parsePosition9);
      }

      throw new IllegalArgumentException("Unterminated format element at position " + index);
   }

   private String insertFormats(long var1, String var3, ArrayList arrayList3) {
      long var10 = var1;

      var10 = a ^ var10;
      long xorValue19 = var10 ^ 70513133542637L;
      int var13 = (int)((var10 ^ 70513133542637L) >>> 48);
      int var14 = (int)(xorValue19 << 16 >>> 32);
      int var15 = (int)(xorValue19 << 48 >>> 48);
      long xorValue20 = var10 ^ 96519986886809L;
      long xorValue21 = var10 ^ 19913778411735L;
      long xorValue22 = var10 ^ 95666574789284L;
      long xorValue23 = var10 ^ 37689614576818L;
      long xorValue24 = var10 ^ 88882536847282L;
      short var45 = (short)var13;
      java.lang.Integer var10006Arg0_ = null;

      java.lang.Integer var10006Arg2_ = null;

      var10006Arg2_ = new Integer(var14);

      var10006Arg0_ = new Integer(var45);

      if (!this.containsElements(var10006Arg0_, (Collection)((java.lang.Object) arrayList3), var10006Arg2_, var15)) {
         return var3;
      }

      StrBuilder strBuilder = new StrBuilder(var3.length() * 2);
      ParsePosition parsePosition11 = new ParsePosition(0);
      int var29 = -1;
      int var30 = 0;

      while (parsePosition11.getIndex() < var3.length()) {
         char var31 = var3.charAt(parsePosition11.getIndex());
         switch (var31) {
            case '\'':
            java.lang.Long var10007Arg0__ = null;

            final java.text.ParsePosition parsePosition12 = parsePosition11;
            final org.apache.commons.lang.text.StrBuilder strBuilder7 = strBuilder;
            final java.lang.Boolean var10007Arg4__ = new Boolean(false);
            var10007Arg0__ = new Long(xorValue24);

            this.appendQuotedString(var10007Arg0__, var3, parsePosition12, strBuilder7, var10007Arg4__);
            break;
            case '{':
            if (++var30 == 1) {
               var29++;
               java.lang.Integer var46Slot0 = null;
               java.lang.Long var46Slot1 = new Long(xorValue20);
               var46Slot0 = new Integer(123);

               StrBuilder strBuilder2 = strBuilder.method_c030eca8aad1(var46Slot0, var46Slot1);

               final java.text.ParsePosition parsePosition13 = this.next(parsePosition11);
               java.lang.Long var46Slot0_ = null;
               java.lang.Integer var46Slot1_ = new Integer(this.readArgumentIndex(var3, xorValue22, parsePosition13));
               var46Slot0_ = new Long(xorValue23);

               strBuilder2.method_e90d8bbded4e(var46Slot0_, var46Slot1_);
               String var32 = (String)arrayList3.get(var29);
               if (var32 != null) {
                  java.lang.Integer var46Slot0__ = null;
                  java.lang.Long var46Slot1__ = new Long(xorValue20);
                  var46Slot0__ = new Integer(44);

                  strBuilder2 = strBuilder.method_c030eca8aad1(var46Slot0__, var46Slot1__);

                  strBuilder2.method_3b70779378b4(xorValue21, var32);
               }
            }
            break;
            case '}':
            var30--;
            default:
            java.lang.Integer var10004Arg0__ = null;
            final java.lang.Long var10004Arg1__ = new Long(xorValue20);
            var10004Arg0__ = new Integer(var31);

            strBuilder.method_c030eca8aad1(var10004Arg0__, var10004Arg1__);
            final java.text.ParsePosition parsePosition14 = parsePosition11;
            this.next(parsePosition14);
         }
      }

      return strBuilder.toString();
   }

   private void seekNonWs(String var1, ParsePosition parsePosition15, long var3) {
      long var10 = var3;
      var10 = a ^ var10;
      long xorValue25 = var10 ^ 27231386697265L;
      int var15 = 0;
      char[] charArray2 = var1.toCharArray();

      do {
         StrMatcher strMatcher = StrMatcher.splitMatcher();

         java.lang.Long var10005Arg1 = null;
         final int index3 = parsePosition15.getIndex();
         var10005Arg1 = new Long(xorValue25);

         var15 = strMatcher.isMatch(charArray2, var10005Arg1, index3);
         parsePosition15.setIndex(parsePosition15.getIndex() + var15);
      } while (var15 > 0 && parsePosition15.getIndex() < var1.length());
   }

   private ParsePosition next(ParsePosition parsePosition16) {
      parsePosition16.setIndex(parsePosition16.getIndex() + 1);
      return parsePosition16;
   }

   private StrBuilder appendQuotedString(long var1, String var3, ParsePosition parsePosition17, StrBuilder strBuilder, boolean var6) {
      long var13 = var1;

      var13 = a ^ var13;
      long xorValue26 = var13 ^ 91234547782771L;
      long xorValue27 = var13 ^ 12748278269452L;

      int index = parsePosition17.getIndex();
      char[] charArray3 = var3.toCharArray();
      if (var6 && charArray3[index] == '\'') {
         this.next(parsePosition17);
         StrBuilder strBuilder3;
         if (strBuilder == null) {
            strBuilder3 = null;
         } else {
            java.lang.Integer var38Arg0 = null;

            var38Arg0 = new Integer(39);

            strBuilder3 = strBuilder.method_c030eca8aad1(var38Arg0, xorValue26);
         }

         return strBuilder3;
      }

      int index4 = index;

      for (int index2 = parsePosition17.getIndex(); index2 < var3.length(); index2++) {
         if (var6 && var3.substring(index2).startsWith("''")) {
            java.lang.Integer var39Arg1 = null;
            java.lang.Long var39Arg2 = null;
            final int var39Arg3 = ((parsePosition17.getIndex() - index4));
            var39Arg2 = new Long(xorValue27);
            var39Arg1 = new Integer(index4);

            StrBuilder strBuilder4 = strBuilder.method_97aa77e333f8(charArray3, var39Arg1, var39Arg2, var39Arg3);
            java.lang.Integer var10004Arg0_ = null;

            var10004Arg0_ = new Integer(39);

            strBuilder4.method_c030eca8aad1(var10004Arg0_, xorValue26);

            parsePosition17.setIndex(index2 + "''".length());
            index4 = parsePosition17.getIndex();
         } else {
            switch (charArray3[parsePosition17.getIndex()]) {
               case '\'':

               this.next(parsePosition17);
               StrBuilder strBuilder5;
               if (strBuilder == null) {
                  strBuilder5 = null;
               } else {
                  java.lang.Integer var10006Arg1__ = null;
                  java.lang.Long var10006Arg2__ = null;
                  final int var10006Arg3__ = ((parsePosition17.getIndex() - index4));
                  var10006Arg2__ = new Long(xorValue27);
                  var10006Arg1__ = new Integer(index4);

                  strBuilder5 = strBuilder.method_97aa77e333f8(charArray3, var10006Arg1__, var10006Arg2__, var10006Arg3__);
               }

               return strBuilder5;
               default:

               this.next(parsePosition17);
            }
         }
      }

      throw new IllegalArgumentException("Unterminated quoted string at position " + index);
   }

   private void getQuotedString(String var1, long var2, ParsePosition parsePosition20, boolean var5) {
      long var12 = var2;

      var12 = a ^ var12;
      long xorValue28 = var12 ^ 83939955877968L;

      final java.lang.Object strBuilder8 = null;

      java.lang.Long var10007Arg0 = new Long(xorValue28);

      this.appendQuotedString(var10007Arg0, var1, parsePosition20, (StrBuilder)strBuilder8, var5);
   }

   private boolean containsElements(int var1, Collection collection, int var3, int var4) {
      if (collection != null && collection.size() != 0) {
         Iterator iterator2 = collection.iterator();
         while (iterator2.hasNext()) {
            if (iterator2.next() != null) {
               return true;
            }
         }
      }
      return false;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
