package org.apache.commons.lang.text;
import org.apache.commons.lang.text.StrMatcher;
import org.apache.commons.lang.text.StrBuilder;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;

public class StrTokenizer implements ListIterator, Cloneable {
   private static final StrTokenizer CSV_TOKENIZER_PROTOTYPE = new StrTokenizer();
   private static final StrTokenizer TSV_TOKENIZER_PROTOTYPE = new StrTokenizer();
   private char[] chars;
   private String[] tokens;
   private int tokenPos;
   private StrMatcher delimMatcher;
   private StrMatcher quoteMatcher;
   private StrMatcher ignoredMatcher;
   private StrMatcher trimmerMatcher;
   private boolean emptyAsNull;
   private boolean ignoreEmptyTokens;
   private static final long a = 131030181981548L;

   private static StrTokenizer getCSVClone() {
      return (StrTokenizer)CSV_TOKENIZER_PROTOTYPE.clone();
   }

   public static StrTokenizer method_fb0f844be26d() {
      return getCSVClone();
   }

   public static StrTokenizer method_b7419f439d07(String var0, long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue = var7 ^ 37977481497980L;

      StrTokenizer csvclone = getCSVClone();

      csvclone.reset(var0, xorValue);
      return csvclone;
   }

   public static StrTokenizer getCSVInstance(char[] charArray) {
      StrTokenizer csvclone = getCSVClone();

      csvclone.method_d81a37b3f4f8(charArray);
      return csvclone;
   }

   private static StrTokenizer getTSVClone() {
      return (StrTokenizer)TSV_TOKENIZER_PROTOTYPE.clone();
   }

   public static StrTokenizer method_98b5e44aef27() {
      return getTSVClone();
   }

   public static StrTokenizer method_662a9be53c95(String var0, long var1) {
      long var6 = var1;
      var6 = a ^ var6;
      long xorValue2 = var6 ^ 3957389219392L;

      StrTokenizer tsvclone = getTSVClone();

      tsvclone.reset(var0, xorValue2);
      return tsvclone;
   }

   public static StrTokenizer getTSVInstance(char[] charArray2) {
      StrTokenizer tsvclone = getTSVClone();

      tsvclone.method_d81a37b3f4f8(charArray2);
      return tsvclone;
   }

   public StrTokenizer() {
      this.delimMatcher = StrMatcher.splitMatcher();

      this.quoteMatcher = StrMatcher.noneMatcher();

      this.ignoredMatcher = StrMatcher.noneMatcher();

      this.trimmerMatcher = StrMatcher.noneMatcher();
      this.emptyAsNull = false;
      this.ignoreEmptyTokens = true;
      this.chars = null;
   }

   public StrTokenizer(String var1) {
      this.delimMatcher = StrMatcher.splitMatcher();

      this.quoteMatcher = StrMatcher.noneMatcher();

      this.ignoredMatcher = StrMatcher.noneMatcher();

      this.trimmerMatcher = StrMatcher.noneMatcher();
      this.emptyAsNull = false;
      this.ignoreEmptyTokens = true;
      if (var1 != null) {
         this.chars = var1.toCharArray();
      } else {
         this.chars = null;
      }
   }

   public StrTokenizer(String string, char c) {
      this(prepareConstructorState53_0(string, c), string, c);
   }

   private StrTokenizer(ConstructorState53_0 state, String string, char c) {
      this(state.argument0);
      long l2 = state.local_l2;

      java.lang.Long objectArrayArg1 = new Long(l2);
      java.lang.Integer objectArrayArg0 = new Integer(c);

      this.setDelimiterChar(objectArrayArg0, objectArrayArg1);
   }

   private static ConstructorState53_0 prepareConstructorState53_0(String string, char c) {
      long l2 = (a ^ 0x16597D4A77CL) ^ 0x229986875C25L;

      return new ConstructorState53_0(string, l2);
   }

   private static final class ConstructorState53_0 {
      final java.lang.String argument0;
      final long local_l2;
      ConstructorState53_0(java.lang.String argument0, long local_l2) {
         this.argument0 = argument0;
         this.local_l2 = local_l2;
      }
   }

   public StrTokenizer(String var1, String var2) {
      this(prepareConstructorState53_1(var1, var2), var1, var2);
   }

   private StrTokenizer(ConstructorState53_1 state, String var1, String var2) {
      this(state.argument0);
      long local_var52 = state.local_var5;

      this.setDelimiterString(var2, local_var52);
   }

   private static ConstructorState53_1 prepareConstructorState53_1(String var1, String var2) {
      long xorValue3 = (a ^ 18556132708925L) ^ 140200361348723L;

      return new ConstructorState53_1(var1, xorValue3);
   }

   private static final class ConstructorState53_1 {
      final java.lang.String argument0;
      final long local_var5;
      ConstructorState53_1(java.lang.String argument0, long local_var5) {
         this.argument0 = argument0;
         this.local_var5 = local_var5;
      }
   }

   public StrTokenizer(String var1, StrMatcher strMatcher) {
      this(prepareConstructorState53_2(var1, strMatcher), var1, strMatcher);
   }

   private StrTokenizer(ConstructorState53_2 state, String var1, StrMatcher strMatcher) {
      this(state.argument0);
      long local_var53 = state.local_var5;

      this.setDelimiterMatcher(local_var53, strMatcher);
   }

   private static ConstructorState53_2 prepareConstructorState53_2(String var1, StrMatcher strMatcher) {
      long xorValue4 = (a ^ 107077783139134L) ^ 53048444962461L;

      return new ConstructorState53_2(var1, xorValue4);
   }

   private static final class ConstructorState53_2 {
      final java.lang.String argument0;
      final long local_var5;
      ConstructorState53_2(java.lang.String argument0, long local_var5) {
         this.argument0 = argument0;
         this.local_var5 = local_var5;
      }
   }

   public StrTokenizer(String var1, char var2, char var3) {
      this(prepareConstructorState53_3(var1, var2, var3), var1, var2, var3);
   }

   private StrTokenizer(ConstructorState53_3 state, String var1, char var2, char var3) {
      this(state.argument0, state.argument1);
      long local_var62 = state.local_var6;

      java.lang.Integer var10004Arg0 = new Integer(var3);

      this.setQuoteChar(var10004Arg0, local_var62);
   }

   private static ConstructorState53_3 prepareConstructorState53_3(String var1, char var2, char var3) {
      long xorValue5 = (a ^ 62802751964552L) ^ 30772875500663L;

      return new ConstructorState53_3(var1, var2, xorValue5);
   }

   private static final class ConstructorState53_3 {
      final java.lang.String argument0;
      final char argument1;
      final long local_var6;
      ConstructorState53_3(java.lang.String argument0, char argument1, long local_var6) {
         this.argument0 = argument0;
         this.argument1 = argument1;
         this.local_var6 = local_var6;
      }
   }

   public StrTokenizer(String var1, StrMatcher strMatcher, StrMatcher strMatcher2) {
      this(prepareConstructorState53_4(var1, strMatcher, strMatcher2), var1, strMatcher, strMatcher2);
   }

   private StrTokenizer(ConstructorState53_4 state, String var1, StrMatcher strMatcher, StrMatcher strMatcher2) {
      this(state.argument0, state.argument1);
      long local_var63 = state.local_var6;

      this.setQuoteMatcher(strMatcher2, local_var63);
   }

   private static ConstructorState53_4 prepareConstructorState53_4(String var1, StrMatcher strMatcher, StrMatcher strMatcher2) {
      long xorValue6 = (a ^ 99922105788360L) ^ 123475236666193L;

      return new ConstructorState53_4(var1, strMatcher, xorValue6);
   }

   private static final class ConstructorState53_4 {
      final java.lang.String argument0;
      final org.apache.commons.lang.text.StrMatcher argument1;
      final long local_var6;
      ConstructorState53_4(java.lang.String argument0, org.apache.commons.lang.text.StrMatcher argument1, long local_var6) {
         this.argument0 = argument0;
         this.argument1 = argument1;
         this.local_var6 = local_var6;
      }
   }

   public StrTokenizer(char[] chars2) {
      this.delimMatcher = StrMatcher.splitMatcher();

      this.quoteMatcher = StrMatcher.noneMatcher();

      this.ignoredMatcher = StrMatcher.noneMatcher();

      this.trimmerMatcher = StrMatcher.noneMatcher();
      this.emptyAsNull = false;
      this.ignoreEmptyTokens = true;
      this.chars = chars2;
   }

   public StrTokenizer(char[] charArray3, char var2) {
      this(prepareConstructorState53_5(charArray3, var2), charArray3, var2);
   }

   private StrTokenizer(ConstructorState53_5 state, char[] charArray4, char var2) {
      this(state.argument0);
      long local_var54 = state.local_var5;

      java.lang.Integer var10004Arg0_ = new Integer(var2);

      this.setDelimiterChar(var10004Arg0_, local_var54);
   }

   private static ConstructorState53_5 prepareConstructorState53_5(char[] charArray5, char var2) {
      long xorValue7 = (a ^ 117689133413582L) ^ 80220118732695L;

      return new ConstructorState53_5(charArray5, xorValue7);
   }

   private static final class ConstructorState53_5 {
      final char[] argument0;
      final long local_var5;
      ConstructorState53_5(char[] argument0, long local_var5) {
         this.argument0 = argument0;
         this.local_var5 = local_var5;
      }
   }

   public StrTokenizer(char[] charArray6, String var2) {
      this(prepareConstructorState53_6(charArray6, var2), charArray6, var2);
   }

   private StrTokenizer(ConstructorState53_6 state, char[] charArray7, String var2) {
      this(state.argument0);
      long local_var55 = state.local_var5;

      this.setDelimiterString(var2, local_var55);
   }

   private static ConstructorState53_6 prepareConstructorState53_6(char[] charArray8, String var2) {
      long xorValue8 = (a ^ 26733557933580L) ^ 131060846819906L;

      return new ConstructorState53_6(charArray8, xorValue8);
   }

   private static final class ConstructorState53_6 {
      final char[] argument0;
      final long local_var5;
      ConstructorState53_6(char[] argument0, long local_var5) {
         this.argument0 = argument0;
         this.local_var5 = local_var5;
      }
   }

   public StrTokenizer(char[] charArray9, StrMatcher strMatcher) {
      this(prepareConstructorState53_7(charArray9, strMatcher), charArray9, strMatcher);
   }

   private StrTokenizer(ConstructorState53_7 state, char[] charArray10, StrMatcher strMatcher) {
      this(state.argument0);
      long local_var56 = state.local_var5;

      this.setDelimiterMatcher(local_var56, strMatcher);
   }

   private static ConstructorState53_7 prepareConstructorState53_7(char[] charArray11, StrMatcher strMatcher) {
      long xorValue9 = (a ^ 137207161837594L) ^ 50129661439417L;

      return new ConstructorState53_7(charArray11, xorValue9);
   }

   private static final class ConstructorState53_7 {
      final char[] argument0;
      final long local_var5;
      ConstructorState53_7(char[] argument0, long local_var5) {
         this.argument0 = argument0;
         this.local_var5 = local_var5;
      }
   }

   public StrTokenizer(char[] charArray12, char var2, char var3) {
      this(prepareConstructorState53_8(charArray12, var2, var3), charArray12, var2, var3);
   }

   private StrTokenizer(ConstructorState53_8 state, char[] charArray13, char var2, char var3) {
      this(state.argument0, state.argument1);
      long local_var64 = state.local_var6;

      java.lang.Integer var10004Arg0__ = new Integer(var3);

      this.setQuoteChar(var10004Arg0__, local_var64);
   }

   private static ConstructorState53_8 prepareConstructorState53_8(char[] charArray14, char var2, char var3) {
      long xorValue10 = (a ^ 66324589712635L) ^ 33744961719556L;

      return new ConstructorState53_8(charArray14, var2, xorValue10);
   }

   private static final class ConstructorState53_8 {
      final char[] argument0;
      final char argument1;
      final long local_var6;
      ConstructorState53_8(char[] argument0, char argument1, long local_var6) {
         this.argument0 = argument0;
         this.argument1 = argument1;
         this.local_var6 = local_var6;
      }
   }

   public StrTokenizer(char[] charArray15, StrMatcher strMatcher, StrMatcher strMatcher2) {
      this(prepareConstructorState53_9(charArray15, strMatcher, strMatcher2), charArray15, strMatcher, strMatcher2);
   }

   private StrTokenizer(ConstructorState53_9 state, char[] charArray16, StrMatcher strMatcher, StrMatcher strMatcher2) {
      this(state.argument0, state.argument1);
      long local_var65 = state.local_var6;

      this.setQuoteMatcher(strMatcher2, local_var65);
   }

   private static ConstructorState53_9 prepareConstructorState53_9(char[] charArray17, StrMatcher strMatcher, StrMatcher strMatcher2) {
      long xorValue11 = (a ^ 95564165560372L) ^ 136642105205933L;

      return new ConstructorState53_9(charArray17, strMatcher, xorValue11);
   }

   private static final class ConstructorState53_9 {
      final char[] argument0;
      final org.apache.commons.lang.text.StrMatcher argument1;
      final long local_var6;
      ConstructorState53_9(char[] argument0, org.apache.commons.lang.text.StrMatcher argument1, long local_var6) {
         this.argument0 = argument0;
         this.argument1 = argument1;
         this.local_var6 = local_var6;
      }
   }

   public int size(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue12 = var7 ^ 44265481534662L;

      this.checkTokenized(xorValue12);
      return this.tokens.length;
   }

   public String nextToken(long var1) {
      return this.hasNext() ? this.tokens[this.tokenPos++] : null;
   }

   public String previousToken(long var1) {
      return this.hasPrevious() ? this.tokens[--this.tokenPos] : null;
   }

   public String[] getTokenArray(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue13 = var7 ^ 69177193638673L;

      this.checkTokenized(xorValue13);
      return this.tokens.clone();
   }

   public List getTokenList(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue14 = var7 ^ 59686729321326L;

      this.checkTokenized(xorValue14);

      ArrayList tokenList = new ArrayList(this.tokens.length);

      for (int var13 = 0; var13 < this.tokens.length; var13++) {
         tokenList.add(this.tokens[var13]);
      }

      return tokenList;
   }

   public StrTokenizer method_56764fafbeb7() {
      this.tokenPos = 0;
      this.tokens = null;
      return this;
   }

   public StrTokenizer reset(String var1, long var2) {
      long var8 = var2;
      var8 = a ^ var8;

      this.method_56764fafbeb7();
      if (var1 != null) {
         if (var8 <= 0L) {
            return this;
         }

         this.chars = var1.toCharArray();
      } else {
         this.chars = null;
      }

      return this;
   }

   public StrTokenizer method_d81a37b3f4f8(char[] chars3) {
      this.method_56764fafbeb7();
      this.chars = chars3;
      return this;
   }

   public boolean hasNext() {
      long xorValue15 = (a ^ 73696440243849L) ^ 25744667482668L;

      this.checkTokenized(xorValue15);
      return this.tokenPos < this.tokens.length;
   }

   public Object next() { if (this.hasNext()) {
         return this.tokens[this.tokenPos++];
      }

      throw new NoSuchElementException();
   }

   public int nextIndex() {
      return this.tokenPos;
   }

   public boolean hasPrevious() {
      long xorValue16 = (a ^ 104064677173778L) ^ 11861055182519L;

      this.checkTokenized(xorValue16);
      return this.tokenPos > 0;
   }

   public Object previous() { if (this.hasPrevious()) {
         return this.tokens[--this.tokenPos];
      }

      throw new NoSuchElementException();
   }

   public int previousIndex() {
      return this.tokenPos - 1;
   }

   public void remove() {
      throw new UnsupportedOperationException("remove() is unsupported");
   }

   public void set(Object var1) {
      throw new UnsupportedOperationException("set() is unsupported");
   }

   public void add(Object var1) {
      throw new UnsupportedOperationException("add() is unsupported");
   }

   private void checkTokenized(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue17 = var7 ^ 55134389792171L;
      if (this.tokens == null) {
         if (this.chars == null) {
            final int var10006Arg3 = 0;
            java.lang.Integer var10006Arg2 = new Integer(0);
            java.lang.Object var10006Arg1 = null;
            java.lang.Long var10006Arg0 = new Long(xorValue17);

            List list = this.tokenize(var10006Arg0, (char[])var10006Arg1, var10006Arg2, var10006Arg3);
            this.tokens = ((java.lang.String[]) list.toArray(new String[list.size()]));
         } else {
            char[] chars4 = this.chars;

            final int length2 = this.chars.length;
            java.lang.Integer var17Arg2 = new Integer(0);

            java.lang.Long var17Arg0 = new Long(xorValue17);

            List list2 = this.tokenize(var17Arg0, chars4, var17Arg2, length2);
            this.tokens = ((java.lang.String[]) list2.toArray(new String[list2.size()]));
         }
      }
   }

   protected List tokenize(long var1, char[] charArray18, int var4, int var5) {
      long xorValue18 = var1 ^ 82434746548061L;
      long xorValue19 = var1 ^ 59609475332868L;

      if (charArray18 != null && var5 != 0) {
         StrBuilder strBuilder = new StrBuilder();
         ArrayList arrayList = new ArrayList();
         int var22 = var4;

         while (true) {
            while (var22 < 0 || var22 >= var5) {
               if (var1 >= 0L) {
                  return arrayList;
               }
            }

            java.lang.Integer var10008Arg1 = null;
            java.lang.Integer var10008Arg2 = null;

            var10008Arg2 = new Integer(var5);
            var10008Arg1 = new Integer(var22);

            var22 = this.readNextToken(
               charArray18, var10008Arg1, var10008Arg2, xorValue18, strBuilder, (List)((java.lang.Object) arrayList)
            );
            if (var1 >= 0L && var22 >= var5) {
               final java.lang.String var24Arg1 = "";

               this.addToken((List)((java.lang.Object) arrayList), "", xorValue19);
            }
         }
      } else {
         return Collections.EMPTY_LIST;
      }
   }

   private void addToken(List list3, String var2, long var3) {
      String var10 = var2;
      long var11 = var3;
      var11 = a ^ var11;

      if (var10 == null || var10.length() == 0) {
         boolean var10000 = this.isIgnoreEmptyTokens();
         if (var11 > 0L) {
            if (var10000) {
               return;
            }

            var10000 = this.isEmptyTokenAsNull();
         }

         if (var10000) {
            var10 = null;
         }
      }

      list3.add(var10);
   }

   private int readNextToken(char[] charArray19, int var2, int var3, long var4, StrBuilder strBuilder, List list4) {
      int var13 = var2;

      long var14 = var4;

      var14 = a ^ var14;
      long xorValue20 = var14 ^ 3131447360850L;
      long xorValue21 = var14 ^ 13075677800757L;
      long xorValue22 = var14 ^ 48225823862089L;
      byte var25 = 0;

      {
         int var48;
         int var53;
         while (true) {
            if (var13 < var3) {
               StrMatcher ignoredMatcher2 = this.getIgnoredMatcher();
               java.lang.Object var10007Slot0 = null;
               java.lang.Integer var10007Slot1 = null;
               java.lang.Integer var10007Slot2 = null;
               java.lang.Long var10007Slot3 = null;
               java.lang.Integer var10007Slot4 = new Integer(var3);
               var10007Slot3 = new Long(xorValue22);
               var10007Slot2 = new Integer(var13);
               var10007Slot1 = new Integer(var13);
               var10007Slot0 = charArray19;

               var48 = ignoredMatcher2.isMatch((char[])var10007Slot0, var10007Slot1, var10007Slot2, var10007Slot3, var10007Slot4);

               StrMatcher trimmerMatcher2 = this.getTrimmerMatcher();

               java.lang.Integer var10008Arg1_ = null;
               java.lang.Integer var10008Arg2_ = null;
               java.lang.Long var10008Arg3_ = null;

               var10008Arg3_ = new Long(xorValue22);
               var10008Arg2_ = new Integer(var13);
               var10008Arg1_ = new Integer(var13);

               int var26 = Math.max(
                  var48, trimmerMatcher2.isMatch(charArray19, var10008Arg1_, var10008Arg2_, var10008Arg3_, var3)
               );

               if (var26 != 0) {
                  StrMatcher delimiterMatcher = this.getDelimiterMatcher();
                  java.lang.Object var10007Slot0_ = null;
                  java.lang.Integer var10007Slot1_ = null;
                  java.lang.Integer var10007Slot2_ = null;
                  java.lang.Long var10007Slot3_ = null;
                  java.lang.Integer var10007Slot4_ = new Integer(var3);
                  var10007Slot3_ = new Long(xorValue22);
                  var10007Slot2_ = new Integer(var13);
                  var10007Slot1_ = new Integer(var13);
                  var10007Slot0_ = charArray19;

                  var48 = delimiterMatcher.isMatch((char[])var10007Slot0_, var10007Slot1_, var10007Slot2_, var10007Slot3_, var10007Slot4_);
                  var53 = var25;
                  if (var14 <= 0L) {
                     break;
                  }

                  if (var48 <= 0) {
                     StrMatcher quoteMatcher2 = this.getQuoteMatcher();
                     java.lang.Object var10007Slot0__ = null;
                     java.lang.Integer var10007Slot1__ = null;
                     java.lang.Integer var10007Slot2__ = null;
                     java.lang.Long var10007Slot3__ = null;
                     java.lang.Integer var10007Slot4__ = new Integer(var3);
                     var10007Slot3__ = new Long(xorValue22);
                     var10007Slot2__ = new Integer(var13);
                     var10007Slot1__ = new Integer(var13);
                     var10007Slot0__ = charArray19;
                     int var50 = quoteMatcher2.isMatch((char[])var10007Slot0__, var10007Slot1__, var10007Slot2__, var10007Slot3__, var10007Slot4__);

                     if (!(var50 > 0)) {
                        var50 = var13 + var26;
                        var13 = var50;
                        var50 = var25;

                        continue;
                     }
                  }
               }
            }

            if (var14 < 0L) {
               StrMatcher delimiterMatcher2 = this.getDelimiterMatcher();
               java.lang.Object var56Slot0 = null;
               java.lang.Integer var56Slot1 = null;
               java.lang.Integer var56Slot2 = null;
               java.lang.Long var56Slot3 = null;
               java.lang.Integer var56Slot4 = new Integer(var3);
               var56Slot3 = new Long(xorValue22);
               var56Slot2 = new Integer(var13);
               var56Slot1 = new Integer(var13);
               var56Slot0 = charArray19;
               int match = delimiterMatcher2.isMatch((char[])var56Slot0, var56Slot1, var56Slot2, var56Slot3, var56Slot4);
               { if (match > 0) {
                     final java.lang.String var39Arg1 = "";

                     this.addToken(list4, "", xorValue21);
                     return var13 + match;
                  }
                  {
                     delimiterMatcher2 = this.getQuoteMatcher();
                     java.lang.Object var56Slot0_ = null;
                     java.lang.Integer var56Slot1_ = null;
                     java.lang.Integer var56Slot2_ = null;
                     java.lang.Long var56Slot3_ = null;
                     java.lang.Integer var56Slot4_ = new Integer(var3);
                     var56Slot3_ = new Long(xorValue22);
                     var56Slot2_ = new Integer(var13);
                     var56Slot1_ = new Integer(var13);
                     var56Slot0_ = charArray19;

                     int match2 = delimiterMatcher2.isMatch((char[])var56Slot0_, var56Slot1_, var56Slot2_, var56Slot3_, var56Slot4_);
                     { if (match2 > 0) {
                           int var10003 = var13 + match2;

                           java.lang.Long var58Arg1 = null;
                           java.lang.Integer var58Arg2 = null;
                           java.lang.Integer var58Arg3 = null;

                           java.lang.Integer var58Arg6 = null;

                           var58Arg6 = new Integer(var13);

                           var58Arg3 = new Integer(var3);
                           var58Arg2 = new Integer(var10003);
                           var58Arg1 = new Long(xorValue20);

                           return this.readWithQuotes(
                              charArray19,
                              var58Arg1,
                              var58Arg2,
                              var58Arg3,
                              strBuilder,
                              list4,
                              var58Arg6,
                              match2
                           );
                        }
                        {
                           java.lang.Long var10010Arg1 = null;
                           java.lang.Integer var10010Arg2 = null;
                           java.lang.Integer var10010Arg3 = null;

                           java.lang.Integer var10010Arg6 = null;
                           final int var10010Arg7 = 0;
                           var10010Arg6 = new Integer(0);

                           var10010Arg3 = new Integer(var3);
                           var10010Arg2 = new Integer(var13);
                           var10010Arg1 = new Long(xorValue20);

                           return this.readWithQuotes(
                              charArray19,
                              var10010Arg1,
                              var10010Arg2,
                              var10010Arg3,
                              strBuilder,
                              list4,
                              var10010Arg6,
                              var10010Arg7
                           );
                        } }
                  } }
            }

            var48 = var13;
            var53 = var25;
            break;
         }

         if (var14 > 0L) {
            var53 = var3;
         }

         if (var48 >= var53) {
            final java.lang.String var36Arg1 = "";

            this.addToken(list4, "", xorValue21);
            return -1;
         }
      }

      StrMatcher delimiterMatcher2 = this.getDelimiterMatcher();
      java.lang.Object var56Slot0 = null;
      java.lang.Integer var56Slot1 = null;
      java.lang.Integer var56Slot2 = null;
      java.lang.Long var56Slot3 = null;
      java.lang.Integer var56Slot4 = new Integer(var3);
      var56Slot3 = new Long(xorValue22);
      var56Slot2 = new Integer(var13);
      var56Slot1 = new Integer(var13);
      var56Slot0 = charArray19;

      int match = delimiterMatcher2.isMatch((char[])var56Slot0, var56Slot1, var56Slot2, var56Slot3, var56Slot4);
      { if (match > 0) {
            final java.lang.String var39Arg1 = "";

            this.addToken(list4, "", xorValue21);
            return var13 + match;
         }
         {
            delimiterMatcher2 = this.getQuoteMatcher();
            java.lang.Object var56Slot0_ = null;
            java.lang.Integer var56Slot1_ = null;
            java.lang.Integer var56Slot2_ = null;
            java.lang.Long var56Slot3_ = null;
            java.lang.Integer var56Slot4_ = new Integer(var3);
            var56Slot3_ = new Long(xorValue22);
            var56Slot2_ = new Integer(var13);
            var56Slot1_ = new Integer(var13);
            var56Slot0_ = charArray19;

            int match2 = delimiterMatcher2.isMatch((char[])var56Slot0_, var56Slot1_, var56Slot2_, var56Slot3_, var56Slot4_);
            { if (match2 > 0) {
                  int var10003 = var13 + match2;

                  java.lang.Long var58Arg1 = null;
                  java.lang.Integer var58Arg2 = null;
                  java.lang.Integer var58Arg3 = null;

                  java.lang.Integer var58Arg6 = null;

                  var58Arg6 = new Integer(var13);

                  var58Arg3 = new Integer(var3);
                  var58Arg2 = new Integer(var10003);
                  var58Arg1 = new Long(xorValue20);

                  return this.readWithQuotes(
                     charArray19,
                     var58Arg1,
                     var58Arg2,
                     var58Arg3,
                     strBuilder,
                     list4,
                     var58Arg6,
                     match2
                  );
               }
               {
                  java.lang.Long var10010Arg1 = null;
                  java.lang.Integer var10010Arg2 = null;
                  java.lang.Integer var10010Arg3 = null;

                  java.lang.Integer var10010Arg6 = null;
                  final int var10010Arg7 = 0;
                  var10010Arg6 = new Integer(0);

                  var10010Arg3 = new Integer(var3);
                  var10010Arg2 = new Integer(var13);
                  var10010Arg1 = new Long(xorValue20);

                  return this.readWithQuotes(
                     charArray19,
                     var10010Arg1,
                     var10010Arg2,
                     var10010Arg3,
                     strBuilder,
                     list4,
                     var10010Arg6,
                     var10010Arg7
                  );
               } }
         } }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private int readWithQuotes(char[] charArray20, long var2, int var4, int var5, StrBuilder strBuilder, List list5, int var8, int var9) {
      long var21 = var2;

      var21 = a ^ var21;
      long xorValue23 = var21 ^ 72706168342218L;
      long xorValue24 = var21 ^ 24858230833074L;
      long xorValue25 = var21 ^ 66131200960889L;
      long xorValue26 = var21 ^ 138635716098315L;
      long xorValue27 = var21 ^ 87934092078541L;
      long xorValue28 = var21 ^ 103554826419575L;

      strBuilder.clear();
      int var36 = var4;
      int var35 = 0;
      boolean var37 = var9 > 0;
      int var38 = 0;

      while (true) {
         boolean advanceTokenIteration = false;

         int var10000 = var36;

         while (true) {
            if (var10000 >= var5) {
               java.lang.Integer var10007Arg0 = null;
               java.lang.Long var10007Arg1 = null;
               final int var10007Arg2 = var38;
               var10007Arg1 = new Long(xorValue23);
               var10007Arg0 = new Integer(0);
               this.addToken(list5, strBuilder.method_2c90a9705c7a(var10007Arg0, var10007Arg1, var10007Arg2), xorValue26);
               if (var21 > 0L) {
                  return -1;
               }
            }
            int var71 = var37 ? 1 : 0;

            while (true) {
               if (var71 != 0) {
                  java.lang.Long var10008Slot0 = null;
                  java.lang.Object var10008Slot1 = null;
                  java.lang.Integer var10008Slot2 = null;
                  java.lang.Integer var10008Slot3 = null;
                  java.lang.Integer var10008Slot4 = null;
                  java.lang.Integer var10008Slot5 = new Integer(var9);
                  var10008Slot4 = new Integer(var8);
                  var10008Slot3 = new Integer(var5);
                  var10008Slot2 = new Integer(var36);
                  var10008Slot1 = charArray20;
                  var10008Slot0 = new Long(xorValue25);

                  var10000 = (this.isQuote(
                     var10008Slot0, (char[])var10008Slot1, var10008Slot2, var10008Slot3, var10008Slot4, var10008Slot5
                  ) ? 1 : 0);
                  if (var21 > 0L) {
                     if (var10000 != 0) {
                        int var10003 = var36 + var9;
                        java.lang.Long var10008Slot0_ = null;
                        java.lang.Object var10008Slot1_ = null;
                        java.lang.Integer var10008Slot2_ = null;
                        java.lang.Integer var10008Slot3_ = null;
                        java.lang.Integer var10008Slot4_ = null;
                        java.lang.Integer var10008Slot5_ = new Integer(var9);
                        var10008Slot4_ = new Integer(var8);
                        var10008Slot3_ = new Integer(var5);
                        var10008Slot2_ = new Integer(var10003);
                        var10008Slot1_ = charArray20;
                        var10008Slot0_ = new Long(xorValue25);
                        var71 = (this.isQuote(
                           var10008Slot0_, (char[])var10008Slot1_, var10008Slot2_, var10008Slot3_, var10008Slot4_, var10008Slot5_
                        ) ? 1 : 0);
                        if (var71 != 0) {
                           java.lang.Integer var10006Arg1_ = null;
                           java.lang.Long var10006Arg2_ = null;

                           var10006Arg2_ = new Long(xorValue27);
                           var10006Arg1_ = new Integer(var36);

                           strBuilder.method_97aa77e333f8(charArray20, var10006Arg1_, var10006Arg2_, var9);
                           var36 += var9 * 2;

                           var38 = strBuilder.size();
                           var71 = var35;

                           advanceTokenIteration = true; break;
                        }

                        var37 = false;
                        var71 = var36;

                        var36 = var71 + var9;
                     } else {
                        char var80 = charArray20[var36++];
                        java.lang.Integer var86Arg0 = null;
                        var86Arg0 = new Integer(var80);
                        strBuilder.method_c030eca8aad1(var86Arg0, xorValue24);
                        var38 = strBuilder.size();
                        var10000 = var35;
                     }
                     advanceTokenIteration = true;
                     break;
                  }

                  break;
               }

               StrMatcher delimiterMatcher = this.getDelimiterMatcher();
               java.lang.Object var89Slot0 = null;
               java.lang.Integer var89Slot1 = null;
               java.lang.Integer var89Slot2 = null;
               java.lang.Long var89Slot3 = null;
               java.lang.Integer var89Slot4 = new Integer(var5);
               var89Slot3 = new Long(xorValue28);
               var89Slot2 = new Integer(var4);
               var89Slot1 = new Integer(var36);
               var89Slot0 = charArray20;

               int match3 = delimiterMatcher.isMatch((char[])var89Slot0, var89Slot1, var89Slot2, var89Slot3, var89Slot4);
               int var75 = match3;
               if (var21 > 0L) {
                  if (match3 > 0) {
                     java.lang.Integer var89Slot0_ = null;
                     java.lang.Long var89Slot1_ = null;
                     java.lang.Integer var89Slot2_ = new Integer(var38);
                     var89Slot1_ = new Long(xorValue23);
                     var89Slot0_ = new Integer(0);

                     this.addToken(list5, strBuilder.method_2c90a9705c7a(var89Slot0_, var89Slot1_, var89Slot2_), xorValue26);
                     return var36 + match3;
                  }

                  var75 = var9;
               }

               if (var75 > 0) {
                  java.lang.Long var95Arg0 = null;

                  java.lang.Integer var95Arg2 = null;
                  java.lang.Integer var95Arg3 = null;
                  java.lang.Integer var95Arg4 = null;

                  var95Arg4 = new Integer(var8);
                  var95Arg3 = new Integer(var5);
                  var95Arg2 = new Integer(var36);

                  var95Arg0 = new Long(xorValue25);

                  if (this.isQuote(var95Arg0, charArray20, var95Arg2, var95Arg3, var95Arg4, var9)) {
                     var37 = true;
                     var36 += var9;
                     var10000 = var35;
                     if (var21 >= 0L) { advanceTokenIteration = true; break; }
                     break;
                  }
               }

               StrMatcher ignoredMatcher2 = this.getIgnoredMatcher();
               java.lang.Object var89Slot0__ = null;
               java.lang.Integer var89Slot1__ = null;
               java.lang.Integer var89Slot2__ = null;
               java.lang.Long var89Slot3_ = null;
               java.lang.Integer var89Slot4_ = new Integer(var5);
               var89Slot3_ = new Long(xorValue28);
               var89Slot2__ = new Integer(var4);
               var89Slot1__ = new Integer(var36);
               var89Slot0__ = charArray20;

               int match4 = ignoredMatcher2.isMatch((char[])var89Slot0__, var89Slot1__, var89Slot2__, var89Slot3_, var89Slot4_);
               if (match4 > 0) {
                  var36 += match4;
                  var10000 = var35;
                  if (var21 >= 0L) { advanceTokenIteration = true; break; }
                  break;
               }

               StrMatcher trimmerMatcher2 = this.getTrimmerMatcher();
               java.lang.Object var89Slot0___ = null;
               java.lang.Integer var89Slot1___ = null;
               java.lang.Integer var89Slot2___ = null;
               java.lang.Long var89Slot3__ = null;
               java.lang.Integer var89Slot4__ = new Integer(var5);
               var89Slot3__ = new Long(xorValue28);
               var89Slot2___ = new Integer(var4);
               var89Slot1___ = new Integer(var36);
               var89Slot0___ = charArray20;

               int match5 = trimmerMatcher2.isMatch((char[])var89Slot0___, var89Slot1___, var89Slot2___, var89Slot3__, var89Slot4__);
               int var78 = match5;
               if (var21 >= 0L) {
                  if (match5 > 0) {
                     java.lang.Integer var88Arg1 = null;
                     java.lang.Long var88Arg2 = null;

                     var88Arg2 = new Long(xorValue27);
                     var88Arg1 = new Integer(var36);

                     strBuilder.method_97aa77e333f8(charArray20, var88Arg1, var88Arg2, match5);
                     var36 += match5;
                     if (var21 > 0L) { advanceTokenIteration = true; break; }
                  } else {
                     char var81 = charArray20[var36++];
                     java.lang.Integer var87Arg0 = null;

                     var87Arg0 = new Integer(var81);

                     strBuilder.method_c030eca8aad1(var87Arg0, xorValue24);
                  }

                  var38 = strBuilder.size();
                  var78 = var35;
               }

               if (var78 == 0) { advanceTokenIteration = true; break; }

               java.lang.Integer var89Slot0____ = null;
               java.lang.Long var89Slot1____ = null;
               java.lang.Integer var89Slot2____ = new Integer(var38);
               var89Slot1____ = new Long(xorValue23);
               var89Slot0____ = new Integer(0);

               this.addToken(list5, strBuilder.method_2c90a9705c7a(var89Slot0____, var89Slot1____, var89Slot2____), xorValue26);
               if (var21 > 0L) {
                  return -1;
               }

               var71 = var37 ? 1 : 0;
            }
            if (advanceTokenIteration) { break; }
         }
         if (advanceTokenIteration) { continue; }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private boolean isQuote(long var1, char[] charArray21, int var4, int var5, int var6, int var7) {
      long var17 = var1;

      var17 = a ^ var17;
      int var20 = 0;
      byte var19 = 0;

      while (var20 < var7 || var17 < 0L) {
         boolean advanceTokenIteration = false;

         do {
            int var10000 = var4 + var20;

            if (var17 < 0L) {
               return ((var10000 & 1) != 0);
            }

            if (var10000 >= var5) {
               return false;
            }

            char var22 = charArray21[var4 + var20];

            if (var22 != charArray21[var6 + var20]) {
               return false;
            }

            var20++;
            var22 = (char)var19;

            if (var22 == 0) { advanceTokenIteration = true; break; }
         } while (var17 < 0L);
         if (advanceTokenIteration) { continue; }

         return true;
      }

      return true;
   }

   public StrMatcher getDelimiterMatcher() {
      return this.delimMatcher;
   }

   public StrTokenizer setDelimiterMatcher(long var1, StrMatcher strMatcher) {
      if (strMatcher == null) {
         this.delimMatcher = StrMatcher.noneMatcher();
      } else {
         this.delimMatcher = strMatcher;
      }

      return this;
   }

   public StrTokenizer setDelimiterChar(int var1, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue29 = var8 ^ 6092254716822L;

      return this.setDelimiterMatcher(xorValue29, StrMatcher.charMatcher(var1));
   }

   public StrTokenizer setDelimiterString(String var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue30 = var9 ^ 80354424702081L;
      long xorValue31 = var9 ^ 33651029448564L;

      return this.setDelimiterMatcher(xorValue30, StrMatcher.stringMatcher(xorValue31, var1));
   }

   public StrMatcher getQuoteMatcher() {
      return this.quoteMatcher;
   }

   public StrTokenizer setQuoteMatcher(StrMatcher strMatcher, long var2) {
      if (strMatcher != null) {
         this.quoteMatcher = strMatcher;
      }

      return this;
   }

   public StrTokenizer setQuoteChar(int var1, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue32 = var8 ^ 140073154324490L;

      return this.setQuoteMatcher(StrMatcher.charMatcher(var1), xorValue32);
   }

   public StrMatcher getIgnoredMatcher() {
      return this.ignoredMatcher;
   }

   public StrTokenizer setIgnoredMatcher(StrMatcher strMatcher, long var2) {
      if (strMatcher != null) {
         this.ignoredMatcher = strMatcher;
      }

      return this;
   }

   public StrTokenizer setIgnoredChar(long var1, int var3) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue33 = var9 ^ 128642382494926L;

      return this.setIgnoredMatcher(StrMatcher.charMatcher(var3), xorValue33);
   }

   public StrMatcher getTrimmerMatcher() {
      return this.trimmerMatcher;
   }

   public StrTokenizer setTrimmerMatcher(StrMatcher strMatcher, long var2) {
      if (strMatcher != null) {
         this.trimmerMatcher = strMatcher;
      }

      return this;
   }

   public boolean isEmptyTokenAsNull() {
      return this.emptyAsNull;
   }

   public StrTokenizer setEmptyTokenAsNull(boolean emptyAsNull2) {
      this.emptyAsNull = emptyAsNull2;
      return this;
   }

   public boolean isIgnoreEmptyTokens() {
      return this.ignoreEmptyTokens;
   }

   public StrTokenizer setIgnoreEmptyTokens(boolean ignoreEmptyTokens2) {
      this.ignoreEmptyTokens = ignoreEmptyTokens2;
      return this;
   }

   public String getContent(long var1) {
      return this.chars == null ? null : new String(this.chars);
   }

   public Object clone() {
      long xorValue34 = (a ^ 121601183065113L) ^ 86741177537946L;

      try {
         return this.cloneReset(xorValue34);
      } catch (CloneNotSupportedException cloneNotSupportedException) {
         return null;
      }
   }

   Object cloneReset(long var1) throws CloneNotSupportedException {
      StrTokenizer strTokenizer = (StrTokenizer)super.clone();
      if (strTokenizer.chars != null) {
         strTokenizer.chars = strTokenizer.chars.clone();
      }

      strTokenizer.method_56764fafbeb7();
      return strTokenizer;
   }

   public String toString() {
      long xorValue35 = (a ^ 82302339480552L) ^ 105370033623375L;
      if (this.tokens == null) {
         return "StrTokenizer[not tokenized yet]";
      }

      StringBuffer stringBuffer = new StringBuffer().append("StrTokenizer");

      return stringBuffer.append(this.getTokenList(xorValue35)).toString();
   }

   static {
      long var10 = 78248130605481L;
      long var12 = 112987787631418L;
      long var14 = 42289992718543L;
      long var16 = 102838352212469L;
      StrTokenizer strTokenizer2 = CSV_TOKENIZER_PROTOTYPE;

      strTokenizer2.setDelimiterMatcher(var14, StrMatcher.commaMatcher());
      strTokenizer2 = CSV_TOKENIZER_PROTOTYPE;

      strTokenizer2.setQuoteMatcher(StrMatcher.doubleQuoteMatcher(), var16);
      strTokenizer2 = CSV_TOKENIZER_PROTOTYPE;

      strTokenizer2.setIgnoredMatcher(StrMatcher.noneMatcher(), var10);
      strTokenizer2 = CSV_TOKENIZER_PROTOTYPE;

      strTokenizer2.setTrimmerMatcher(StrMatcher.trimMatcher(), var12);
      strTokenizer2 = CSV_TOKENIZER_PROTOTYPE;

      strTokenizer2.setEmptyTokenAsNull(false);
      strTokenizer2 = CSV_TOKENIZER_PROTOTYPE;

      strTokenizer2.setIgnoreEmptyTokens(false);
      strTokenizer2 = TSV_TOKENIZER_PROTOTYPE;

      strTokenizer2.setDelimiterMatcher(var14, StrMatcher.tabMatcher());
      strTokenizer2 = TSV_TOKENIZER_PROTOTYPE;

      strTokenizer2.setQuoteMatcher(StrMatcher.doubleQuoteMatcher(), var16);
      strTokenizer2 = TSV_TOKENIZER_PROTOTYPE;

      strTokenizer2.setIgnoredMatcher(StrMatcher.noneMatcher(), var10);
      strTokenizer2 = TSV_TOKENIZER_PROTOTYPE;

      strTokenizer2.setTrimmerMatcher(StrMatcher.trimMatcher(), var12);
      strTokenizer2 = TSV_TOKENIZER_PROTOTYPE;

      strTokenizer2.setEmptyTokenAsNull(false);
      strTokenizer2 = TSV_TOKENIZER_PROTOTYPE;

      strTokenizer2.setIgnoreEmptyTokens(false);
   }

   private static Exception a(Exception exception) {
      return exception;
   }
}
