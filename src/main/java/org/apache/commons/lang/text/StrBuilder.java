package org.apache.commons.lang.text;

import java.io.Reader;
import java.io.Writer;
import java.util.Collection;
import java.util.Iterator;
import org.apache.commons.lang.ArrayUtils;
import org.apache.commons.lang.SystemUtils;

public class StrBuilder implements Cloneable {
   static final int CAPACITY = 32;
   private static final long serialVersionUID = 7628716375283629643L;
   protected char[] buffer;
   protected int size;
   private String newLine;
   private String nullText;
   private static boolean Vulcan_F = true;
   private static final long a = 130396390760702L;

   public StrBuilder() {
      this(32);
   }

   public StrBuilder(int var1) {
      if (var1 <= 0) {
         var1 = 32;
      }

      this.buffer = new char[var1];
   }

   public StrBuilder(String var1) {
      super();

      long xorValue = (a ^ 129419733243716L) ^ 138587737484103L;

      if (var1 == null) {
         this.buffer = new char[32];
      } else {
         this.buffer = new char[var1.length() + 32];

         this.method_3b70779378b4(xorValue, var1);
      }
   }

   public String getNewLineText() {
      return this.newLine;
   }

   public StrBuilder setNewLineText(String newLine2) {
      this.newLine = newLine2;
      return this;
   }

   public String getNullText() {
      return this.nullText;
   }

   public StrBuilder setNullText(long var1, String var3) {
      String nullText2 = var3;

      if (nullText2 != null && nullText2.length() == 0) {
         nullText2 = null;
      }

      this.nullText = nullText2;
      return this;
   }

   public int length() {
      return this.size;
   }

   public StrBuilder setLength(int size2, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue2 = var8 ^ 5303559939974L;
      if (size2 < this.size) {
         this.size = size2;
      } else if (size2 > this.size) {
         java.lang.Long var10004Arg0 = null;

         var10004Arg0 = new Long(xorValue2);

         this.ensureCapacity(var10004Arg0, size2);
         int size3 = this.size;

         this.size = size2;

         for (int var16 = size3; var16 < size2; var16++) {
            this.buffer[var16] = 0;
         }
      }

      return this;
   }

   public int capacity() {
      return this.buffer.length;
   }

   public StrBuilder ensureCapacity(long var1, int var3) {
      if (var3 > this.buffer.length) {
         char[] buffer2 = this.buffer;
         this.buffer = new char[var3 * 2];
         System.arraycopy(buffer2, 0, this.buffer, 0, this.size);
      }

      return this;
   }

   public StrBuilder minimizeCapacity(long var1) {
      if (this.buffer.length > this.length()) {
         char[] buffer3 = this.buffer;

         this.buffer = new char[this.length()];
         System.arraycopy(buffer3, 0, this.buffer, 0, this.size);
      }

      return this;
   }

   public int size() {
      return this.size;
   }

   public boolean isEmpty(long var1) {
      return this.size == 0;
   }

   public StrBuilder clear() {
      this.size = 0;
      return this;
   }

   public char charAt(long var1, int var3) {
      if ((var3 >= 0)
         && (var3 < this.length())) {
         return this.buffer[var3];
      }

      throw new StringIndexOutOfBoundsException(var3);
   }

   public StrBuilder setCharAt(long var1, int var3, int var4) {
      if ((var3 >= 0)
         && (var3 < this.length())) {
         this.buffer[var3] = (char)var4;
         return this;
      }

      throw new StringIndexOutOfBoundsException(var3);
   }

   public StrBuilder deleteCharAt(int var1, long var2) { if (var1 >= 0 && var1 < this.size) {
         int var10002 = var1 + 1;

         final int var10005Arg2 = 1;
         java.lang.Integer var10005Arg1 = new Integer(var10002);
         java.lang.Integer var10005Arg0 = new Integer(var1);

         this.deleteImpl(var10005Arg0, var10005Arg1, var10005Arg2);
         return this;
      }

      throw new StringIndexOutOfBoundsException(var1);
   }

   public char[] toCharArray(long var1) {
      if (this.size == 0) {
         return ArrayUtils.EMPTY_CHAR_ARRAY;
      }

      char[] charArray = new char[this.size];
      System.arraycopy(this.buffer, 0, charArray, 0, this.size);
      return charArray;
   }

   public char[] method_435189ea4e56(long var1, int var3, int var4) {
      long var11 = var1;

      int var10 = var4;
      var11 = a ^ var11;
      long xorValue3 = var11 ^ 103121342820623L;

      final int var10006Arg2 = var10;
      java.lang.Long var10006Arg1 = new Long(xorValue3);
      java.lang.Integer var10006Arg0 = new Integer(var3);

      var10 = this.validateRange(var10006Arg0, var10006Arg1, var10006Arg2);
      int var16 = var10 - var3;
      if (var16 == 0) {
         return ArrayUtils.EMPTY_CHAR_ARRAY;
      }

      char[] charArray2 = new char[var16];
      System.arraycopy(this.buffer, var3, charArray2, 0, var16);
      return charArray2;
   }

   public char[] getChars(long var1, char[] charArray3) {
      char[] charArray4;

      long var9 = var1;
      char[] chars = charArray3;
      var9 = a ^ var9;
      int var12 = this.length();
      if (chars != null) {
         charArray4 = chars;
         if (!(var9 < 0L)) {
            if (!(chars.length >= var12)) {
               chars = new char[var12];
            }
            charArray4 = this.buffer;
         }
      } else {
         chars = new char[var12];

         charArray4 = this.buffer;
      }

      System.arraycopy(charArray4, 0, chars, 0, var12);
      return chars;
   }

   public void method_02770f516353(int var1, int var2, long var3, char[] charArray5, int var6) {
      long var13 = var3;

      var13 = a ^ var13;
      byte var17 = 0;
      if (var1 < 0) {
         throw new StringIndexOutOfBoundsException(var1);
      }

      int var10000 = var2;
      int var10001 = var17;
      if (var13 >= 0L) {
         if (var2 < 0) {
            throw new StringIndexOutOfBoundsException(var2);
         }

         var10000 = var2;

         var10001 = this.length();
      }

      if (var13 > 0L) {
         if (var10000 > var10001) {
            throw new StringIndexOutOfBoundsException(var2);
         }

         var10000 = var1;
         var10001 = var2;
      }

      if (var10000 > var10001) {
         throw new StringIndexOutOfBoundsException("end < start");
      }

      System.arraycopy(this.buffer, var1, charArray5, var6, var2 - var1);
   }

   public StrBuilder appendNewLine(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue4 = var7 ^ 113374657140547L;
      if (this.newLine == null) {
         String linE_SEPARATOR = SystemUtils.LINE_SEPARATOR;

         this.method_3b70779378b4(xorValue4, linE_SEPARATOR);
         return this;
      }

      String newLine3 = this.newLine;

      return this.method_3b70779378b4(xorValue4, newLine3);
   }

   public StrBuilder appendNull(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue5 = var7 ^ 8641255888959L;
      if (this.nullText == null) {
         return this;
      }

      String nullText3 = this.nullText;

      return this.method_3b70779378b4(xorValue5, nullText3);
   }

   public StrBuilder method_0403f648e3c4(Object var1, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue6 = var8 ^ 128666959686312L;
      long xorValue7 = var8 ^ 4699367199337L;
      if (var1 == null) {
         return this.appendNull(xorValue6);
      }

      return this.method_3b70779378b4(xorValue7, var1.toString());
   }

   public StrBuilder method_3b70779378b4(long var1, String var3) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue8 = var8 ^ 28836823038358L;
      int var16 = var3.length();
      if (var16 > 0) {
         int var17 = this.length();

         final int var10004Arg1_ = ((var17 + var16));
         java.lang.Long var10004Arg0_ = new Long(xorValue8);

         this.ensureCapacity(var10004Arg0_, var10004Arg1_);
         var3.getChars(0, var16, this.buffer, var17);
         this.size += var16;
      }

      return this;
   }

   public StrBuilder method_73b0f2fad2d7(String var1, int var2, int var3, long var4) {
      long var10 = var4;
      var10 = a ^ var10;
      long xorValue9 = var10 ^ 75029062723765L;
      long xorValue10 = var10 ^ 98805635254556L;
      if (var1 == null) {
         return this.appendNull(xorValue9);
      }

      if (var2 >= 0 && var2 <= var1.length()) { if (var3 >= 0 && var2 + var3 <= var1.length()) {
            if (var3 > 0) {
               int var20 = this.length();

               final int var10004Arg1__ = ((var20 + var3));
               java.lang.Long var10004Arg0__ = new Long(xorValue10);

               this.ensureCapacity(var10004Arg0__, var10004Arg1__);
               var1.getChars(var2, var2 + var3, this.buffer, var20);
               this.size += var3;
            }

            return this;
         }

         throw new StringIndexOutOfBoundsException("length must be valid");
      }

      throw new StringIndexOutOfBoundsException("startIndex must be valid");
   }

   public StrBuilder method_80b47f8f16d1(int var1, int var2, int var3, StringBuffer stringBuffer) {
      long xorValue11 = (((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a) ^ 53026657421179L;
      int var20 = stringBuffer.length();
      if (var20 > 0) {
         int var21 = this.length();

         final int var10004Arg1___ = ((var21 + var20));
         java.lang.Long var10004Arg0___ = new Long(xorValue11);

         this.ensureCapacity(var10004Arg0___, var10004Arg1___);
         stringBuffer.getChars(0, var20, this.buffer, var21);
         this.size += var20;
      }

      return this;
   }

   public StrBuilder method_bf17e1e60ec7(StringBuffer stringBuffer2, int var2, long var3, int var5) {
      long var12 = var3;

      var12 = a ^ var12;
      long xorValue12 = var12 ^ 75921208148029L;
      long xorValue13 = var12 ^ 97775514526100L;

      if (stringBuffer2 == null) {
         return this.appendNull(xorValue12);
      }

      int var10000 = var2;
      if (var12 > 0L) {
         if (var2 < 0) {
            throw new StringIndexOutOfBoundsException("startIndex must be valid");
         }

         var10000 = var2;
      }

      if (var12 >= 0L) {
         if (var10000 > stringBuffer2.length()) {
            throw new StringIndexOutOfBoundsException("startIndex must be valid");
         }

         var10000 = var5;
      }

      if (var12 >= 0L) {
         if (var10000 < 0) {
            throw new StringIndexOutOfBoundsException("length must be valid");
         }

         var10000 = var2 + var5;
      }

      if (var12 >= 0L) {
         if (var10000 > stringBuffer2.length()) {
            throw new StringIndexOutOfBoundsException("length must be valid");
         }

         var10000 = var5;
      }

      if (var10000 > 0) {
         int var20 = this.length();

         final int var10004Arg1____ = ((var20 + var5));
         java.lang.Long var10004Arg0____ = new Long(xorValue13);

         this.ensureCapacity(var10004Arg0____, var10004Arg1____);
         stringBuffer2.getChars(var2, var2 + var5, this.buffer, var20);
         this.size += var5;
      }

      return this;
   }

   public StrBuilder method_82d57c0eef23(StrBuilder strBuilder, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue14 = var9 ^ 82057302871560L;
      long xorValue15 = var9 ^ 95935040892833L;
      if (strBuilder == null) {
         return this.appendNull(xorValue14);
      }

      int strBuilderLength = strBuilder.length();
      if (strBuilderLength > 0) {
         int var17 = this.length();

         final int var10004Arg1_____ = ((var17 + strBuilderLength));
         java.lang.Long var10004Arg0_____ = new Long(xorValue15);

         this.ensureCapacity(var10004Arg0_____, var10004Arg1_____);
         System.arraycopy(strBuilder.buffer, 0, this.buffer, var17, strBuilderLength);
         this.size += strBuilderLength;
      }

      return this;
   }

   public StrBuilder method_85b09d54db31(long var1, StrBuilder strBuilder, int var4, int var5) {
      long var10 = var1;

      var10 = a ^ var10;
      long xorValue16 = var10 ^ 114004532365445L;
      long xorValue17 = var10 ^ 24742476232054L;
      long xorValue18 = var10 ^ 134476865513772L;

      if (strBuilder == null) {
         return this.appendNull(xorValue16);
      }

      int var10000 = var4;
      if (var10 > 0L) {
         if (var4 < 0) {
            throw new StringIndexOutOfBoundsException("startIndex must be valid");
         }

         var10000 = var4;
      }

      if (var10 > 0L) {
         if (var10000 > strBuilder.length()) {
            throw new StringIndexOutOfBoundsException("startIndex must be valid");
         }

         var10000 = var5;
      }

      if (var10 >= 0L) {
         if (var10000 < 0) {
            throw new StringIndexOutOfBoundsException("length must be valid");
         }

         var10000 = var4 + var5;
      }

      if (var10 > 0L) {
         if (var10000 > strBuilder.length()) {
            throw new StringIndexOutOfBoundsException("length must be valid");
         }

         var10000 = var5;
      }

      if (var10000 > 0) {
         int var22 = this.length();

         final int var10004Arg1______ = ((var22 + var5));
         java.lang.Long var10004Arg0______ = new Long(xorValue18);

         this.ensureCapacity(var10004Arg0______, var10004Arg1______);
         int var10002 = var4 + var5;

         final char[] buffer4 = this.buffer;

         java.lang.Long var10007Arg2 = new Long(xorValue17);
         java.lang.Integer var10007Arg1 = new Integer(var10002);
         java.lang.Integer var10007Arg0 = new Integer(var4);

         strBuilder.method_02770f516353(var10007Arg0, var10007Arg1, var10007Arg2, buffer4, var22);
         this.size += var5;
      }

      return this;
   }

   public StrBuilder method_d7307b374cbb(char[] charArray6, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue19 = var8 ^ 80564220203911L;
      long xorValue20 = var8 ^ 93064354935342L;
      if (charArray6 == null) {
         return this.appendNull(xorValue19);
      }

      int length2 = charArray6.length;
      if (length2 > 0) {
         int var17 = this.length();

         final int var10004Arg1_______ = ((var17 + length2));
         java.lang.Long var10004Arg0_______ = new Long(xorValue20);

         this.ensureCapacity(var10004Arg0_______, var10004Arg1_______);
         System.arraycopy(charArray6, 0, this.buffer, var17, length2);
         this.size += length2;
      }

      return this;
   }

   public StrBuilder method_97aa77e333f8(char[] charArray7, int var2, long var3, int var5) {
      long var10 = var3;

      var10 = a ^ var10;
      long xorValue21 = var10 ^ 30158028409358L;
      long xorValue22 = var10 ^ 7199925021607L;

      if (charArray7 == null) {
         return this.appendNull(xorValue21);
      }

      int var10000 = var2;
      if (var10 >= 0L) {
         if (var2 < 0) {
            throw new StringIndexOutOfBoundsException("Invalid startIndex: " + var5);
         }

         var10000 = var2;
      }

      if (var10 >= 0L) {
         if (var10000 > charArray7.length) {
            throw new StringIndexOutOfBoundsException("Invalid startIndex: " + var5);
         }

         var10000 = var5;
      }

      if (var10 > 0L) {
         if (var10000 < 0) {
            throw new StringIndexOutOfBoundsException("Invalid length: " + var5);
         }

         var10000 = var2 + var5;
      }

      if (var10 > 0L) {
         if (var10000 > charArray7.length) {
            throw new StringIndexOutOfBoundsException("Invalid length: " + var5);
         }

         var10000 = var5;
      }

      if (var10000 > 0) {
         int var20 = this.length();

         final int var10004Arg1________ = ((var20 + var5));
         java.lang.Long var10004Arg0________ = new Long(xorValue22);

         this.ensureCapacity(var10004Arg0________, var10004Arg1________);
         System.arraycopy(charArray7, var2, this.buffer, var20, var5);
         this.size += var5;
      }

      return this;
   }

   public StrBuilder append(boolean var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue23 = var9 ^ 125936054721867L;

      if (var1) {
         final int var10004Arg1_________ = ((this.size + 4));
         java.lang.Long var10004Arg0_________ = new Long(xorValue23);
         this.ensureCapacity(var10004Arg0_________, var10004Arg1_________);
         this.buffer[this.size++] = 't';
         this.buffer[this.size++] = 'r';
         this.buffer[this.size++] = 'u';
      } else {
         final int var16Arg1 = ((this.size + 5));
         java.lang.Long var16Arg0 = new Long(xorValue23);
         this.ensureCapacity(var16Arg0, var16Arg1);
         this.buffer[this.size++] = 'f';
         this.buffer[this.size++] = 'a';
         this.buffer[this.size++] = 'l';
         this.buffer[this.size++] = 's';
      }
      this.buffer[this.size++] = 'e';

      return this;
   }

   public StrBuilder method_c030eca8aad1(int var1, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue24 = var8 ^ 105477395446232L;

      int var13 = this.length();

      final int var10004Arg1__________ = ((var13 + 1));
      java.lang.Long var10004Arg0__________ = new Long(xorValue24);

      this.ensureCapacity(var10004Arg0__________, var10004Arg1__________);
      this.buffer[this.size++] = (char)var1;
      return this;
   }

   public StrBuilder method_e90d8bbded4e(long var1, int var3) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue25 = var9 ^ 77805533246619L;

      return this.method_3b70779378b4(xorValue25, String.valueOf(var3));
   }

   public StrBuilder method_4caa5d409e0d(long var1, long var3) {
      long var11 = var3;
      var11 = a ^ var11;
      long xorValue26 = var11 ^ 83899623703056L;

      return this.method_3b70779378b4(xorValue26, String.valueOf(var1));
   }

   public StrBuilder method_e98e5c3191d4(long var1, float var3) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue27 = var9 ^ 66326287632350L;

      return this.method_3b70779378b4(xorValue27, String.valueOf(var3));
   }

   public StrBuilder method_9227bad3783d(double var1, long var3) {
      long var11 = var3;
      var11 = a ^ var11;
      long xorValue28 = var11 ^ 87312735532107L;

      return this.method_3b70779378b4(xorValue28, String.valueOf(var1));
   }

   public StrBuilder method_e3c81af022d5(Object var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue29 = var9 ^ 98228099641963L;
      long xorValue30 = var9 ^ 63830508631873L;

      return this.method_0403f648e3c4(var1, xorValue30).appendNewLine(xorValue29);
   }

   public StrBuilder method_882373599577(String var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue31 = var9 ^ 127253727914753L;
      long xorValue32 = var9 ^ 108000435559612L;

      return this.method_3b70779378b4(xorValue31, var1).appendNewLine(xorValue32);
   }

   public StrBuilder method_de8b3330086a(long var1, String var3, int var4, int var5) {
      long var11 = var1;

      var11 = a ^ var11;
      long xorValue33 = var11 ^ 122115743761944L;
      long xorValue34 = var11 ^ 67568249159983L;

      java.lang.Integer var10006Arg2_ = new Integer(var5);
      java.lang.Integer var10006Arg1_ = new Integer(var4);

      return this.method_73b0f2fad2d7(var3, var10006Arg1_, var10006Arg2_, xorValue33).appendNewLine(xorValue34);
   }

   public StrBuilder method_c021362d2fd0(long var1, StringBuffer stringBuffer3) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue35 = var8 ^ 119897549908843L;
      int var11 = (int)((var8 ^ 119897549908843L) >>> 48);
      int var12 = (int)(xorValue35 << 16 >>> 32);
      int var13 = (int)(xorValue35 << 48 >>> 48);
      long xorValue36 = var8 ^ 95170837865019L;
      short var19 = (short)var11;

      java.lang.Integer var10006Arg1__ = new Integer(var12);
      java.lang.Integer var10006Arg0__ = new Integer(var19);

      return this.method_80b47f8f16d1(var10006Arg0__, var10006Arg1__, var13, stringBuffer3).appendNewLine(xorValue36);
   }

   public StrBuilder method_45fa9cbe360b(long var1, StringBuffer stringBuffer4, int var4, int var5) {
      long var13 = var1;

      var13 = a ^ var13;
      long xorValue37 = var13 ^ 101755067354446L;
      long xorValue38 = var13 ^ 17428278665969L;

      java.lang.Long var10006Arg2___ = new Long(xorValue38);
      java.lang.Integer var10006Arg1___ = new Integer(var4);

      return this.method_bf17e1e60ec7(stringBuffer4, var10006Arg1___, var10006Arg2___, var5).appendNewLine(xorValue37);
   }

   public StrBuilder replaceImpl(long var1, StrBuilder strBuilder) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue39 = var9 ^ 106604668693713L;
      long xorValue40 = var9 ^ 66018165689691L;

      return this.method_82d57c0eef23(strBuilder, xorValue40).appendNewLine(xorValue39);
   }

   public StrBuilder method_94bf0e761631(StrBuilder strBuilder, long var2, int var4, int var5) {
      long var11 = var2;

      var11 = a ^ var11;
      long xorValue41 = var11 ^ 112857761055848L;
      long xorValue42 = var11 ^ 25656746189679L;

      java.lang.Integer var10006Arg2____ = new Integer(var4);

      java.lang.Long var10006Arg0____ = new Long(xorValue41);

      return this.method_85b09d54db31(var10006Arg0____, strBuilder, var10006Arg2____, var5).appendNewLine(xorValue42);
   }

   public StrBuilder method_ffcd9d649a21(long var1, char[] charArray8) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue43 = var9 ^ 81222927455214L;
      long xorValue44 = var9 ^ 25032451207147L;

      return this.method_d7307b374cbb(charArray8, xorValue43).appendNewLine(xorValue44);
   }

   public StrBuilder method_127d2dad589f(char[] charArray9, long var2, int var4, int var5) {
      long var10 = var2;

      var10 = a ^ var10;
      long xorValue45 = var10 ^ 3225000814423L;
      long xorValue46 = var10 ^ 17446086804187L;

      java.lang.Long var10006Arg2_____ = new Long(xorValue46);
      java.lang.Integer var10006Arg1_____ = new Integer(var4);

      return this.method_97aa77e333f8(charArray9, var10006Arg1_____, var10006Arg2_____, var5).appendNewLine(xorValue45);
   }

   public StrBuilder method_92cdd6b6ce15(boolean var1, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue47 = var8 ^ 65040235110242L;
      long xorValue48 = var8 ^ 72644538059778L;

      java.lang.Boolean var10004Arg0___________ = new Boolean(var1);

      return this.append(var10004Arg0___________, xorValue47).appendNewLine(xorValue48);
   }

   public StrBuilder method_c566975d0ab1(long var1, int var3) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue49 = var8 ^ 57508564385750L;
      long xorValue50 = var8 ^ 105677017204773L;

      java.lang.Integer var10004Arg0____________ = new Integer(var3);

      return this.method_c030eca8aad1(var10004Arg0____________, xorValue49).appendNewLine(xorValue50);
   }

   public StrBuilder method_6e7117fe9235(long var1, int var3) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue51 = var8 ^ 43639061957651L;
      long xorValue52 = var8 ^ 7069948751819L;

      java.lang.Long var10004Arg0_____________ = new Long(xorValue51);

      return this.method_e90d8bbded4e(var10004Arg0_____________, var3).appendNewLine(xorValue52);
   }

   public StrBuilder appendln(long var1, long var3) {
      long var11 = var3;
      var11 = a ^ var11;
      long xorValue53 = var11 ^ 123253343550744L;
      long xorValue54 = var11 ^ 100374873417803L;

      java.lang.Long var10004Arg0______________ = new Long(var1);

      return this.method_4caa5d409e0d(var10004Arg0______________, xorValue54).appendNewLine(xorValue53);
   }

   public StrBuilder method_d74e2b18717e(long var1, float var3) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue55 = var9 ^ 16132124300591L;
      long xorValue56 = var9 ^ 94437194843570L;

      java.lang.Long var10004Arg0_______________ = new Long(xorValue55);

      return this.method_e98e5c3191d4(var10004Arg0_______________, var3).appendNewLine(xorValue56);
   }

   public StrBuilder method_277a251bc178(long var1, double var3) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue57 = var9 ^ 4803926955565L;
      long xorValue58 = var9 ^ 48561263981861L;

      java.lang.Double var10004Arg0________________ = new Double(var3);

      return this.method_9227bad3783d(var10004Arg0________________, xorValue57).appendNewLine(xorValue58);
   }

   public StrBuilder appendAll(long var1, Object[] objectArray) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue59 = var9 ^ 52822116376757L;
      if (objectArray.length > 0) {
         int var14 = 0;

         while (var14 < objectArray.length) {
            if (var9 > 0L) {
               this.method_0403f648e3c4(objectArray[var14], xorValue59);
               var14++;
            }
         }
      }

      return this;
   }

   public StrBuilder method_d0591464cc93(Collection collection, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue60 = var8 ^ 98232797626037L;
      if (collection != null && collection.size() > 0) {
         Iterator iterator2 = collection.iterator();

         while (iterator2.hasNext()) {
            this.method_0403f648e3c4(iterator2.next(), xorValue60);
         }
      }

      return this;
   }

   public StrBuilder method_8238cf5a9517(long var1, Iterator iterator3) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue61 = var8 ^ 103668563851381L;

      while (iterator3.hasNext()) {
         this.method_0403f648e3c4(iterator3.next(), xorValue61);
      }

      return this;
   }

   public StrBuilder appendWithSeparators(Object[] objectArray2, String var2, long var3) {
      long var9 = var3;
      var9 = a ^ var9;
      long xorValue62 = var9 ^ 126964514446024L;
      long xorValue63 = var9 ^ 1818186328159L;
      if (objectArray2 != null && objectArray2.length > 0) {
         String var23 = var2 == null ? "" : var2;

         this.method_0403f648e3c4(objectArray2[0], xorValue63);

         for (int var18 = 1; var18 < objectArray2.length; var18++) {
            this.method_3b70779378b4(xorValue62, var23);

            this.method_0403f648e3c4(objectArray2[var18], xorValue63);
         }
      }

      return this;
   }

   public StrBuilder method_55905071bb12(Collection collection2, String var2, long var3) {
      long var11 = var3;
      var11 = a ^ var11;
      long xorValue64 = var11 ^ 21935859982822L;
      long xorValue65 = var11 ^ 106846869623665L;
      if (collection2 != null && collection2.size() > 0) {
         String var21 = var2 == null ? "" : var2;
         Iterator iterator4 = collection2.iterator();

         while (iterator4.hasNext()) {
            this.method_0403f648e3c4(iterator4.next(), xorValue65);
            if (iterator4.hasNext()) {
               this.method_3b70779378b4(xorValue64, var21);
            }
         }
      }

      return this;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public StrBuilder method_184e5ea88155(Iterator iterator5, long var2, String var4) {
      long var11 = var2;
      String var9 = var4;
      var11 = a ^ var11;
      long xorValue66 = var11 ^ 8382673771806L;
      long xorValue67 = var11 ^ 128925537349513L;

      if (iterator5 != null) {
         var9 = var9;
         if (!iterator5.hasNext() && var11 >= 0L) {
            return this;
         }
      } else if (var11 >= 0L) {
         return this;
      }

      boolean hasNext2;
      do {
         if (var11 > 0L) {
            this.method_0403f648e3c4(iterator5.next(), xorValue67);
         }

         if (var11 > 0L) {
            hasNext2 = iterator5.hasNext();
            if (hasNext2) {
               this.method_3b70779378b4(xorValue66, var9);
            }
         }
         hasNext2 = iterator5.hasNext();
      } while (hasNext2 || var11 < 0L);

      return this;
   }

   public StrBuilder appendSeparator(long var1, String var3) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue68 = var8 ^ 126352906504511L;

      return this.method_1c87e06bd35d(var3, xorValue68, (String)null);
   }

   public StrBuilder method_1c87e06bd35d(String var1, long var2, String var4) {
      long var10 = var2;

      var10 = a ^ var10;
      long xorValue69 = var10 ^ 14005247324191L;
      long xorValue70 = var10 ^ 132124631913625L;

      String var17 = this.isEmpty(xorValue69) ? var4 : var1;
      if (var10 >= 0L && var17 != null) {
         this.method_3b70779378b4(xorValue70, var17);
      }

      return this;
   }

   public StrBuilder method_570505637729(long var1, int var3) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue71 = var9 ^ 6155699803519L;

      if (this.size() > 0) {
         java.lang.Integer var10004Arg0_________________ = new Integer(var3);

         this.method_c030eca8aad1(var10004Arg0_________________, xorValue71);
      }

      return this;
   }

   public StrBuilder method_da4b1c59fca9(int var1, long var2, int var4) {
      long var10 = var2;

      var10 = a ^ var10;
      long xorValue72 = var10 ^ 50624007065002L;
      StrBuilder strBuilder = this;
      Object[] objectArray3 = new Object[0];
      if (var10 >= 0L) {
         if (this.size() > 0) {
            java.lang.Integer var20Arg0 = new Integer(var1);

            strBuilder = this.method_c030eca8aad1(var20Arg0, xorValue72);
            if (var10 <= 0L) {
               return strBuilder;
            }

            return this;
         }

         strBuilder = this;
         Object[] objectArray4 = new Object[]{null, new Long(xorValue72)};
         objectArray3 = objectArray4;
         objectArray4[0] = new Integer(var4);
      }

      Object[] objectArray5 = objectArray3;
      strBuilder.method_c030eca8aad1((Integer)objectArray5[0], (Long)objectArray5[1]);
      return this;
   }

   public StrBuilder method_b2bb89693b27(long var1, String var3, int var4) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue73 = var9 ^ 56523215298294L;
      if (var3 != null && var4 > 0) {
         this.method_3b70779378b4(xorValue73, var3);
      }

      return this;
   }

   public StrBuilder method_0741da9a7196(int var1, long var2, int var4) {
      long var9 = var2;

      var9 = a ^ var9;
      long xorValue74 = var9 ^ 52336315058813L;
      if (var4 > 0) {
         java.lang.Integer var10004Arg0__________________ = new Integer(var1);

         this.method_c030eca8aad1(var10004Arg0__________________, xorValue74);
      }

      return this;
   }

   public StrBuilder appendPadding(long var1, int var3, int var4) {
      long var10 = var1;

      var10 = a ^ var10;
      long xorValue75 = var10 ^ 2043023911577L;
      if (var3 >= 0) {
         java.lang.Long var10004Arg0___________________ = null;
         final int var10004Arg1___________________ = ((this.size + var3));
         var10004Arg0___________________ = new Long(xorValue75);

         this.ensureCapacity(var10004Arg0___________________, var10004Arg1___________________);
         int var16 = 0;

         while (var16 < var3) {
            if (var10 > 0L) {
               this.buffer[this.size++] = (char)var4;
               var16++;
            }
         }
      }

      return this;
   }

   public StrBuilder method_66d2cbf4acb8(Object var1, long var2, int var4, int var5) {
      long var11 = var2;

      var11 = a ^ var11;
      long xorValue76 = var11 ^ 13234150004521L;
      if (var4 > 0) {
         java.lang.Long var10004Arg0____________________ = null;
         final int var10004Arg1____________________ = ((this.size + var4));
         var10004Arg0____________________ = new Long(xorValue76);

         this.ensureCapacity(var10004Arg0____________________, var10004Arg1____________________);
         String var10000;
         if (var1 == null) {
            var10000 = this.getNullText();
         } else {
            var10000 = var1.toString();
         }

         String var18 = var10000;
         if (var18 == null) {
            var18 = "";
         }

         {
            int var19 = var18.length();
            int var25 = var19;
            if (var11 >= 0L) {
               if (var19 >= var4) {
                  var18.getChars(var19 - var4, var19, this.buffer, this.size);
               } else {
                  var25 = var4 - var19;
                  int var20 = var25;
                  for (int var21 = 0; var21 < var20; var21++) {
                     if (var11 <= 0L) {
                        this.size += var4;
                        return this;
                     }

                     this.buffer[this.size + var21] = (char)var5;
                  }
                  var18.getChars(0, var19, this.buffer, this.size + var20);
               }
            } else {
               int var20 = var25;
               for (int var21 = 0; var21 < var20; var21++) {
                  this.size += var4;
                  return this;
               }
               var18.getChars(0, var19, this.buffer, this.size + var20);
            }
         }

         this.size += var4;
      }

      return this;
   }

   public StrBuilder appendFixedWidthPadLeft(int var1, int var2, int var3, long var4) {
      long var12 = var4;
      var12 = a ^ var12;
      long xorValue77 = var12 ^ 37980016806857L;
      String var10001 = String.valueOf(var1);

      java.lang.Integer var10006Arg2______ = new Integer(var2);
      java.lang.Long var10006Arg1______ = new Long(xorValue77);

      return this.method_66d2cbf4acb8(((java.lang.Object) var10001), var10006Arg1______, var10006Arg2______, var3);
   }

   public StrBuilder method_12afcb080919(long var1, Object var3, int var4, int var5) {
      long var13 = var1;

      var13 = a ^ var13;
      long xorValue78 = var13 ^ 65570486042908L;
      if (var4 > 0) {
         java.lang.Long var10004Arg0_____________________ = null;
         final int var10004Arg1_____________________ = ((this.size + var4));
         var10004Arg0_____________________ = new Long(xorValue78);

         this.ensureCapacity(var10004Arg0_____________________, var10004Arg1_____________________);
         String var10000;
         if (var3 == null) {
            var10000 = this.getNullText();
         } else {
            var10000 = var3.toString();
         }

         String var18 = var10000;
         if (var18 == null) {
            var18 = "";
         }

         {
            int var19 = var18.length();
            int var25 = var19;
            if (var13 > 0L) {
               if (var19 >= var4) {
                  var18.getChars(0, var4, this.buffer, this.size);
               } else {
                  var25 = var4 - var19;
                  int var20 = var25;
                  var18.getChars(0, var19, this.buffer, this.size);
                  for (int var21 = 0; var21 < var20; var21++) {
                     this.buffer[this.size + var19 + var21] = (char)var5;
                  }
               }
            } else {
               int var20 = var25;
               var18.getChars(0, var19, this.buffer, this.size);
               for (int var21 = 0; var21 < var20; var21++) {
                  if (var13 < 0L) {
                     return this;
                  }

                  this.buffer[this.size + var19 + var21] = (char)var5;
               }
            }
         }

         this.size += var4;
      }

      return this;
   }

   public StrBuilder appendFixedWidthPadRight(int var1, int var2, long var3, int var5) {
      long var11 = var3;

      var11 = a ^ var11;
      long xorValue79 = var11 ^ 63757048049576L;
      String var10002 = String.valueOf(var1);

      java.lang.Integer var10006Arg2_______ = new Integer(var2);

      java.lang.Long var10006Arg0_______ = new Long(xorValue79);

      return this.method_12afcb080919(var10006Arg0_______, ((java.lang.Object) var10002), var10006Arg2_______, var5);
   }

   public StrBuilder method_3fe0f4607cc3(int var1, Object var2, long var3) {
      long var9 = var3;
      var9 = a ^ var9;
      long xorValue80 = var9 ^ 140436339104058L;
      if (var2 == null) {
         String nullText4 = this.nullText;

         java.lang.Long var18Arg0_ = new Long(xorValue80);

         return this.method_c87b254adcba(var18Arg0_, var1, nullText4);
      }

      final java.lang.String var10005Arg2_ = var2.toString();
      java.lang.Long var10005Arg0_ = new Long(xorValue80);

      return this.method_c87b254adcba(var10005Arg0_, var1, var10005Arg2_);
   }

   public StrBuilder method_c87b254adcba(long var1, int var3, String var4) {
      long var11 = var1;

      var11 = a ^ var11;
      long xorValue81 = var11 ^ 100761575245974L;
      long xorValue82 = var11 ^ 93070243073414L;

      java.lang.Long var10005Arg0__ = new Long(xorValue81);

      this.validateIndex(var10005Arg0__, var3);
      int var18 = var4.length();
      if (var18 > 0) {
         int size4 = this.size + var18;

         java.lang.Long var10004Arg0______________________ = new Long(xorValue82);

         this.ensureCapacity(var10004Arg0______________________, size4);
         System.arraycopy(this.buffer, var3, this.buffer, var3 + var18, this.size - var3);
         this.size = size4;
         var4.getChars(0, var18, this.buffer, var3);
      }

      return this;
   }

   public StrBuilder insert(long var1, int var3, char[] charArray10) {
      long var10 = var1;

      var10 = a ^ var10;
      long xorValue83 = var10 ^ 77151148575207L;
      long xorValue84 = var10 ^ 80448460901623L;

      java.lang.Long var10005Arg0___ = new Long(xorValue83);

      this.validateIndex(var10005Arg0___, var3);
      byte var19 = 1;
      int length3 = charArray10.length;
      int var10000 = var19;
      if (var10 >= 0L) {
         var10000 = length3;
      }

      if (var10000 > 0) {
         final int var10004Arg1_______________________ = ((this.size + length3));
         java.lang.Long var10004Arg0_______________________ = new Long(xorValue84);

         this.ensureCapacity(var10004Arg0_______________________, var10004Arg1_______________________);
         System.arraycopy(this.buffer, var3, this.buffer, var3 + length3, this.size - var3);
         System.arraycopy(charArray10, 0, this.buffer, var3, length3);
         this.size += length3;
      }

      return this;
   }

   public StrBuilder method_93012e427130(int var1, char[] charArray11, long var3, int var5, int var6) {
      long var13 = var3;

      var13 = a ^ var13;
      long xorValue85 = var13 ^ 126084974584350L;
      long xorValue86 = var13 ^ 105073513613942L;
      long xorValue87 = var13 ^ 138184285382414L;

      java.lang.Integer var10004Slot1 = new Integer(var1);
      java.lang.Long var10004Slot0 = new Long(xorValue85);

      this.validateIndex(var10004Slot0, var10004Slot1);
      if (var13 >= 0L && charArray11 == null) {
         String nullText5 = this.nullText;

         java.lang.Long var10005Arg0____ = new Long(xorValue86);

         return this.method_c87b254adcba(var10005Arg0____, var1, nullText5);
      }

      int var10000 = var5;
      if (var13 > 0L) {
         if (var5 < 0) {
            throw new StringIndexOutOfBoundsException("Invalid offset: " + var5);
         }

         var10000 = var5;
      }

      if (var13 >= 0L) {
         if (var10000 > charArray11.length) {
            throw new StringIndexOutOfBoundsException("Invalid offset: " + var5);
         }

         var10000 = var6;
      }

      if (var13 > 0L) {
         if (var10000 < 0) {
            throw new StringIndexOutOfBoundsException("Invalid length: " + var6);
         }

         var10000 = var5 + var6;
      }

      if (var10000 > charArray11.length) {
         throw new StringIndexOutOfBoundsException("Invalid length: " + var6);
      }

      var10000 = var6;

      if (var10000 > 0) {
         java.lang.Integer var10004Slot1__ = new Integer(this.size + var6);
         java.lang.Long var10004Slot0__ = new Long(xorValue87);

         this.ensureCapacity(var10004Slot0__, var10004Slot1__);
         System.arraycopy(this.buffer, var1, this.buffer, var1 + var6, this.size - var1);
         System.arraycopy(charArray11, var5, this.buffer, var1, var6);
         this.size += var6;
      }

      return this;
   }

   public StrBuilder method_3a3e6dd4b1b1(int var1, long var2, boolean var4) {
      int var11 = var1;
      long var9 = var2;

      var9 = a ^ var9;
      long xorValue88 = var9 ^ 117711241581239L;
      long xorValue89 = var9 ^ 110016453203879L;

      final int var10005Arg1_____ = var11;
      java.lang.Long var10005Arg0_____ = new Long(xorValue88);

      this.validateIndex(var10005Arg0_____, var10005Arg1_____);
      if (var4) {
         final int var10004Arg1________________________ = ((this.size + 4));
         java.lang.Long var10004Arg0________________________ = new Long(xorValue89);

         this.ensureCapacity(var10004Arg0________________________, var10004Arg1________________________);
         System.arraycopy(this.buffer, var11, this.buffer, var11 + 4, this.size - var11);
         this.buffer[var11++] = 't';
         this.buffer[var11++] = 'r';
         this.buffer[var11++] = 'u';
         this.buffer[var11] = 'e';
         if (var9 < 0L) {
            return this;
         }

         this.size += 4;
      } else {
         final int var35Arg1 = ((this.size + 5));
         java.lang.Long var35Arg0 = new Long(xorValue89);

         this.ensureCapacity(var35Arg0, var35Arg1);
         System.arraycopy(this.buffer, var11, this.buffer, var11 + 5, this.size - var11);
         this.buffer[var11++] = 'f';
         this.buffer[var11++] = 'a';
         this.buffer[var11++] = 'l';
         this.buffer[var11++] = 's';
         this.buffer[var11] = 'e';
         this.size += 5;
      }

      return this;
   }

   public StrBuilder method_351aec290324(long var1, int var3, int var4) {
      long var10 = var1;

      var10 = a ^ var10;
      long xorValue90 = var10 ^ 48806843984114L;
      long xorValue91 = var10 ^ 38904916372962L;

      java.lang.Integer var10004Slot1_ = new Integer(var3);
      java.lang.Long var10004Slot0_ = new Long(xorValue90);

      this.validateIndex(var10004Slot0_, var10004Slot1_);

      java.lang.Integer var10004Slot1___ = new Integer(this.size + 1);
      java.lang.Long var10004Slot0___ = new Long(xorValue91);

      this.ensureCapacity(var10004Slot0___, var10004Slot1___);
      System.arraycopy(this.buffer, var3, this.buffer, var3 + 1, this.size - var3);
      this.buffer[var3] = (char)var4;
      this.size++;
      return this;
   }

   public StrBuilder method_1631562c0964(int var1, int var2, long var3) {
      long var9 = var3;
      var9 = a ^ var9;
      long xorValue92 = var9 ^ 127658061996670L;

      final java.lang.String var10005Arg2___ = String.valueOf(var2);
      java.lang.Long var10005Arg0______ = new Long(xorValue92);

      return this.method_c87b254adcba(var10005Arg0______, var1, var10005Arg2___);
   }

   public StrBuilder method_80f6e01c62a5(long var1, int var3, long var4) {
      long var12 = var1;

      var12 = a ^ var12;
      long xorValue93 = var12 ^ 35951464456672L;

      final java.lang.String var10005Arg2____ = String.valueOf(var4);
      java.lang.Long var10005Arg0_______ = new Long(xorValue93);

      return this.method_c87b254adcba(var10005Arg0_______, var3, var10005Arg2____);
   }

   public StrBuilder method_c038f39d78ae(int var1, float var2, long var3) {
      long var10 = var3;
      var10 = a ^ var10;
      long xorValue94 = var10 ^ 39010667018055L;

      final java.lang.String var10005Arg2_____ = String.valueOf(var2);
      java.lang.Long var10005Arg0________ = new Long(xorValue94);

      return this.method_c87b254adcba(var10005Arg0________, var1, var10005Arg2_____);
   }

   public StrBuilder method_9210890c1c93(long var1, int var3, double var4) {
      long var10 = var1;

      var10 = a ^ var10;
      long xorValue95 = var10 ^ 130111393396230L;

      final java.lang.String var10005Arg2______ = String.valueOf(var4);
      java.lang.Long var10005Arg0_________ = new Long(xorValue95);

      return this.method_c87b254adcba(var10005Arg0_________, var3, var10005Arg2______);
   }

   private void deleteImpl(int var1, int var2, int var3) {
      System.arraycopy(this.buffer, var2, this.buffer, var1, this.size - var2);
      this.size -= var3;
   }

   public StrBuilder delete(int var1, long var2, int var4) {
      long var11 = var2;
      int var9 = var4;
      var11 = a ^ var11;
      long xorValue96 = var11 ^ 30526933043536L;

      java.lang.Integer var10005Slot2 = new Integer(var9);
      java.lang.Long var10005Slot1 = new Long(xorValue96);
      java.lang.Integer var10005Slot0 = new Integer(var1);

      var9 = this.validateRange(var10005Slot0, var10005Slot1, var10005Slot2);
      int var15 = var9 - var1;
      if (var15 > 0) {
         java.lang.Integer var10005Slot2____ = new Integer(var15);
         java.lang.Integer var10005Slot1____ = new Integer(var9);
         java.lang.Integer var10005Slot0____ = new Integer(var1);

         this.deleteImpl(var10005Slot0____, var10005Slot1____, var10005Slot2____);
      }

      return this;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public StrBuilder method_567dd4175e9e(int var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      int var17 = 0;
      byte var11 = 0;

      while (var17 < this.size || var9 < 0L) {
         boolean advanceSearchIteration = false;

         do {
            char var10000 = this.buffer[var17];
            if (var9 >= 0L) {
               if (var10000 == var1) {
                  int var13 = var17;
                  do {
                     var17++;
                  } while (var17 < this.size && this.buffer[var17] == var1);
                  int var14 = var17 - var13;
                  java.lang.Integer var10005Arg0__________ = null;
                  java.lang.Integer var10005Arg1__________ = null;
                  var10005Arg1__________ = new Integer(var17);
                  var10005Arg0__________ = new Integer(var13);
                  this.deleteImpl(var10005Arg0__________, var10005Arg1__________, var14);
                  var17 -= var14;
               }
               var17++;
               advanceSearchIteration = true;
               break;
            }
            if (var10000 == 0) { advanceSearchIteration = true; break; }
         } while (var9 < 0L);
         if (advanceSearchIteration) { continue; }

         return this;
      }

      return this;
   }

   public StrBuilder deleteFirst(int var1, long var2) {
      char var15;

      long var8 = var2;
      var8 = a ^ var8;
      int var12 = 0;
      byte var11 = 0;

      while (var12 < this.size) {
         boolean advanceSearchIteration = false;

         {
            do {
               int var10001 = var11;
               if (var8 >= 0L) {
                  var10001 = var11;
               }

               {
                  if (var8 >= 0L) {
                     var15 = this.buffer[var12];
                     if (!(var8 <= 0L)) {
                        if (var15 != var1) {
                           var12++;
                           var15 = (char)var11;
                        } else {
                           var10001 = var12;
                           int var10002 = var12 + 1;
                           java.lang.Integer var10005Arg0___________ = null;
                           java.lang.Integer var10005Arg1___________ = null;
                           final int var10005Arg2________ = 1;
                           var10005Arg1___________ = new Integer(var10002);
                           var10005Arg0___________ = new Integer(var10001);
                           this.deleteImpl(var10005Arg0___________, var10005Arg1___________, var10005Arg2________);
                           var15 = (char)var11;

                           return this;
                        }
                     }
                  } else {
                     int var10002 = var12 + 1;
                     java.lang.Integer var10005Arg0___________ = null;
                     java.lang.Integer var10005Arg1___________ = null;
                     final int var10005Arg2________ = 1;
                     var10005Arg1___________ = new Integer(var10002);
                     var10005Arg0___________ = new Integer(var10001);
                     this.deleteImpl(var10005Arg0___________, var10005Arg1___________, var10005Arg2________);
                     var15 = (char)var11;
                  }
               }

               if (var15 == 0) { advanceSearchIteration = true; break; }
            } while (var8 < 0L);
            if (advanceSearchIteration) { continue; }
         }

         return this;
      }

      return this;
   }

   public StrBuilder deleteAll(String var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue97 = var9 ^ 69591273878261L;
      int var14 = var1 == null ? 0 : var1.length();
      if (var14 > 0) {
         java.lang.Long var10005Slot0_ = null;

         java.lang.Integer var10005Slot2_ = new Integer(0);
         var10005Slot0_ = new Long(xorValue97);

         int var15 = this.indexOf(var10005Slot0_, var1, var10005Slot2_);

         while (var15 >= 0) {
            int var10002 = var15 + var14;
            java.lang.Integer var10005Slot0_____ = null;
            java.lang.Integer var10005Slot1_____ = null;
            java.lang.Integer var10005Slot2_____ = new Integer(var14);
            var10005Slot1_____ = new Integer(var10002);
            var10005Slot0_____ = new Integer(var15);

            this.deleteImpl(var10005Slot0_____, var10005Slot1_____, var10005Slot2_____);
            java.lang.Long var10005Slot0______ = null;

            java.lang.Integer var10005Slot2______ = new Integer(var15);
            var10005Slot0______ = new Long(xorValue97);

            var15 = this.indexOf(var10005Slot0______, var1, var10005Slot2______);
         }
      }

      return this;
   }

   public StrBuilder method_c37db994183c(long var1, String var3) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue98 = var8 ^ 94663188551129L;
      int var14 = var3.length();
      if (var14 > 0) {
         java.lang.Integer var10005Slot2__ = new Integer(0);
         java.lang.Long var10005Slot0__ = new Long(xorValue98);

         int var15 = this.indexOf(var10005Slot0__, var3, var10005Slot2__);
         if (var8 > 0L && var15 >= 0) {
            int var10002 = var15 + var14;

            java.lang.Integer var10005Slot2_______ = new Integer(var14);
            java.lang.Integer var10005Slot1_______ = new Integer(var10002);
            java.lang.Integer var10005Slot0_______ = new Integer(var15);

            this.deleteImpl(var10005Slot0_______, var10005Slot1_______, var10005Slot2_______);
         }
      }

      return this;
   }

   public StrBuilder method_cf8e3831888c(StrMatcher strMatcher, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue99 = var8 ^ 46404432518102L;
      int size5 = this.size;

      final int var10008Arg5 = -1;
      java.lang.Integer var10008Arg4 = new Integer(size5);
      java.lang.Integer var10008Arg3 = new Integer(0);
      java.lang.Object var10008Arg2 = null;

      java.lang.Long var10008Arg0 = new Long(xorValue99);

      return this.method_96d5355fd168(var10008Arg0, strMatcher, (String)var10008Arg2, var10008Arg3, var10008Arg4, var10008Arg5);
   }

   public StrBuilder method_0117a5fb93d8(long var1, StrMatcher strMatcher) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue100 = var8 ^ 88238321729884L;
      int size6 = this.size;

      final int var10008Arg5_ = 1;
      java.lang.Integer var10008Arg4_ = new Integer(size6);
      java.lang.Integer var10008Arg3_ = new Integer(0);
      java.lang.Object var10008Arg2_ = null;

      java.lang.Long var10008Arg0_ = new Long(xorValue100);

      return this.method_96d5355fd168(var10008Arg0_, strMatcher, (String)var10008Arg2_, var10008Arg3_, var10008Arg4_, var10008Arg5_);
   }

   private void replaceImpl(long var1, int var3, int var4, int var5, String var6, int var7) {
      long var16 = var1;

      var16 = a ^ var16;
      long xorValue101 = var16 ^ 69342557136555L;

      int size7 = this.size - var5 + var7;
      if (var7 != var5) {
         java.lang.Long var10004Arg0_________________________ = new Long(xorValue101);

         this.ensureCapacity(var10004Arg0_________________________, size7);
         System.arraycopy(this.buffer, var4, this.buffer, var3 + var7, this.size - var4);
         this.size = size7;
      }

      if (var7 > 0) {
         var6.getChars(0, var7, this.buffer, var3);
      }
   }

   public StrBuilder replace(int var1, int var2, long var3, String var5) {
      int var12 = var2;
      long var13 = var3;

      var13 = a ^ var13;
      long xorValue102 = var13 ^ 131261457050921L;
      long xorValue103 = var13 ^ 79250352877633L;

      final int var10006Arg2________ = var12;
      java.lang.Long var10006Arg1________ = new Long(xorValue103);
      java.lang.Integer var10006Arg0________ = new Integer(var1);

      var12 = this.validateRange(var10006Arg0________, var10006Arg1________, var10006Arg2________);
      int var20 = var5.length();
      int var10004 = var12 - var1;

      java.lang.Integer var10008Arg3__ = new Integer(var10004);
      java.lang.Integer var10008Arg2__ = new Integer(var12);
      java.lang.Integer var10008Arg1__ = new Integer(var1);
      java.lang.Long var10008Arg0__ = new Long(xorValue102);

      this.replaceImpl(var10008Arg0__, var10008Arg1__, var10008Arg2__, var10008Arg3__, var5, var20);
      return this;
   }

   public StrBuilder method_787038ea1c55(long var1, int var3, int var4) {
      long var9 = var1;

      var9 = a ^ var9;
      byte var13 = 1;
      if (var3 != var4) {
         int var14 = 0;

         while (var14 < this.size) {
            char var16;

            char[] buffer5 = this.buffer;
            int var10001 = var14;
            int var10002 = var13;
            if (var9 > 0L) {
               var16 = this.buffer[var14];
               if (var16 == var3) {
                  buffer5 = this.buffer;
                  var10001 = var14;
                  var10002 = var4;
                  buffer5[var10001] = (char)var10002;
               }
            } else {
               buffer5[var10001] = (char)var10002;
            }

            var14++;
            var16 = (char)var13;
         }
      }

      return this;
   }

   public StrBuilder method_4670196ee436(long var1, int var3, int var4) {
      long var11 = var1;

      var11 = a ^ var11;
      byte var13 = 1;
      if (var3 != var4) {
         int var14 = 0;

         while (var14 < this.size) {
            boolean advanceSearchIteration = false;

            do {
               char var16;

               char[] buffer6 = this.buffer;
               int var10001 = var14;
               int var10002 = var13;
               if (var11 >= 0L) {
                  var16 = this.buffer[var14];
                  if (var16 != var3) {
                     var14++;
                     var16 = (char)var13;
                  } else {
                     buffer6 = this.buffer;
                     var10001 = var14;
                     var10002 = var4;
                     buffer6[var10001] = (char)var10002;
                     var16 = (char)var13;

                     return this;
                  }
               } else {
                  buffer6[var10001] = (char)var10002;
                  var16 = (char)var13;
               }

               if (var16 != 0) { advanceSearchIteration = true; break; }
            } while (var11 <= 0L);
            if (advanceSearchIteration) { continue; }

            return this;
         }
      }

      return this;
   }

   public StrBuilder replaceAll(String var1, String var2, long var3) {
      long var10 = var3;
      var10 = a ^ var10;
      long xorValue104 = var10 ^ 62122695828640L;
      long xorValue105 = var10 ^ 57488763972960L;
      int var18 = var1 == null ? 0 : var1.length();
      if (var18 > 0) {
         int var19 = var2 == null ? 0 : var2.length();
         java.lang.Long var10005Slot0___ = null;

         java.lang.Integer var10005Slot2___ = new Integer(0);
         var10005Slot0___ = new Long(xorValue105);

         int var20 = this.indexOf(var10005Slot0___, var1, var10005Slot2___);

         while (var20 >= 0) {
            int var10003 = var20 + var18;
            java.lang.Long var10008Arg0___ = null;
            java.lang.Integer var10008Arg1___ = null;
            java.lang.Integer var10008Arg2___ = null;
            java.lang.Integer var10008Arg3___ = null;

            var10008Arg3___ = new Integer(var18);
            var10008Arg2___ = new Integer(var10003);
            var10008Arg1___ = new Integer(var20);
            var10008Arg0___ = new Long(xorValue104);

            this.replaceImpl(var10008Arg0___, var10008Arg1___, var10008Arg2___, var10008Arg3___, var2, var19);
            java.lang.Long var10005Slot0________ = null;

            java.lang.Integer var10005Slot2________ = new Integer(var20 + var19);
            var10005Slot0________ = new Long(xorValue105);

            var20 = this.indexOf(var10005Slot0________, var1, var10005Slot2________);
         }
      }

      return this;
   }

   public StrBuilder replaceFirst(String var1, String var2, long var3) {
      long var11 = var3;
      var11 = a ^ var11;
      long xorValue106 = var11 ^ 20970537131340L;
      long xorValue107 = var11 ^ 35028159943820L;
      int var18 = var1 == null ? 0 : var1.length();
      if (var18 > 0) {
         final int var10005Arg2_________ = 0;
         java.lang.Long var10005Arg0____________ = new Long(xorValue107);

         int var19 = this.indexOf(var10005Arg0____________, var1, var10005Arg2_________);
         if (var19 >= 0) {
            int var20 = var2 == null ? 0 : var2.length();
            int var10003 = var19 + var18;

            java.lang.Integer var10008Arg3____ = new Integer(var18);
            java.lang.Integer var10008Arg2____ = new Integer(var10003);
            java.lang.Integer var10008Arg1____ = new Integer(var19);
            java.lang.Long var10008Arg0____ = new Long(xorValue106);

            this.replaceImpl(var10008Arg0____, var10008Arg1____, var10008Arg2____, var10008Arg3____, var2, var20);
         }
      }

      return this;
   }

   public StrBuilder method_ae4dcb811b3e(long var1, StrMatcher strMatcher, String var4) {
      long var10 = var1;

      var10 = a ^ var10;
      long xorValue108 = var10 ^ 36434866538169L;
      int size8 = this.size;

      final int var10008Arg5_____ = -1;
      java.lang.Integer var10008Arg4_____ = new Integer(size8);
      java.lang.Integer var10008Arg3_____ = new Integer(0);

      java.lang.Long var10008Arg0_____ = new Long(xorValue108);

      return this.method_96d5355fd168(var10008Arg0_____, strMatcher, var4, var10008Arg3_____, var10008Arg4_____, var10008Arg5_____);
   }

   public StrBuilder method_d6c147d51c72(StrMatcher strMatcher, String var2, long var3) {
      long var9 = var3;
      var9 = a ^ var9;
      long xorValue109 = var9 ^ 132391675287046L;
      int size9 = this.size;

      final int var10008Arg5______ = 1;
      java.lang.Integer var10008Arg4______ = new Integer(size9);
      java.lang.Integer var10008Arg3______ = new Integer(0);

      java.lang.Long var10008Arg0______ = new Long(xorValue109);

      return this.method_96d5355fd168(var10008Arg0______, strMatcher, var2, var10008Arg3______, var10008Arg4______, var10008Arg5______);
   }

   public StrBuilder method_96d5355fd168(long var1, StrMatcher strMatcher, String var4, int var5, int var6, int var7) {
      long var12 = var1;

      int var16 = var6;

      var12 = a ^ var12;
      long xorValue110 = var12 ^ 69796573931151L;
      long xorValue111 = var12 ^ 70141616400801L;

      final int var10005Arg2__________ = var16;
      java.lang.Long var10005Arg1_____________ = new Long(xorValue111);
      java.lang.Integer var10005Arg0_____________ = new Integer(var5);

      var16 = this.validateRange(var10005Arg0_____________, var10005Arg1_____________, var10005Arg2__________);

      java.lang.Long var10008Arg4_______ = new Long(xorValue110);
      java.lang.Integer var10008Arg3_______ = new Integer(var16);
      java.lang.Integer var10008Arg2_______ = new Integer(var5);

      return this.method_c921817c9a49(strMatcher, var4, var10008Arg2_______, var10008Arg3_______, var10008Arg4_______, var7);
   }

   private StrBuilder method_c921817c9a49(StrMatcher strMatcher, String var2, int var3, int var4, long var5, int var7) {
      int var12 = var4;
      long var16 = var5;
      int var14 = var7;
      var16 = a ^ var16;
      long xorValue112 = var16 ^ 80658528891576L;
      long xorValue113 = var16 ^ 106729744756494L;
      byte var23 = 1;

      if (strMatcher != null && this.size != 0) {
         int var24 = var2 == null ? 0 : var2.length();
         char[] buffer7 = this.buffer;
         int var26 = var3;
         while (var26 < var12 && var14 != 0 || var16 <= 0L) {
            java.lang.Integer var10007Arg1_ = null;
            java.lang.Integer var10007Arg2_ = null;
            java.lang.Long var10007Arg3_ = null;
            final int var10007Arg4_ = var12;
            var10007Arg3_ = new Long(xorValue113);
            var10007Arg2_ = new Integer(var3);
            var10007Arg1_ = new Integer(var26);

            int match = strMatcher.isMatch(buffer7, var10007Arg1_, var10007Arg2_, var10007Arg3_, var10007Arg4_);
            int var10000 = var23;
            if (var16 > 0L) {
               var10000 = match;
            }

            if (var10000 > 0) {
               int var10003 = var26 + match;
               java.lang.Long var10008Arg0________ = null;
               java.lang.Integer var10008Arg1________ = null;
               java.lang.Integer var10008Arg2________ = null;
               java.lang.Integer var10008Arg3________ = null;

               var10008Arg3________ = new Integer(match);
               var10008Arg2________ = new Integer(var10003);
               var10008Arg1________ = new Integer(var26);
               var10008Arg0________ = new Long(xorValue112);

               this.replaceImpl(var10008Arg0________, var10008Arg1________, var10008Arg2________, var10008Arg3________, var2, var24);
               var12 = var12 - match + var24;
               var26 = var26 + var24 - 1;
               if (var16 <= 0L) {
                  continue;
               }

               if (var14 > 0) {
                  var14--;
               }
            }

            var26++;
         }
      }
      return this;
   }

   public StrBuilder reverse(long var1) {
      if (this.size == 0) {
         return this;
      }

      int var10 = this.size / 2;
      char[] buffer8 = this.buffer;
      int var12 = 0;

      for (int var13 = this.size - 1; var12 < var10; var13--) {
         char var14 = buffer8[var12];
         buffer8[var12] = buffer8[var13];
         buffer8[var13] = var14;
         var12++;
      }

      return this;
   }

   public StrBuilder trim(int var1, int var2, int var3) {
      long xorValue114 = (((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a) ^ 32089226972118L;
      byte var15 = 0;
      if (this.size == 0) {
         return this;
      }

      int size10 = this.size;
      char[] buffer9 = this.buffer;

      int var18;
      for (var18 = 0; var18 < size10; var18++) {
         char var10000 = buffer9[var18];

         if (var10000 > ' ') {
            break;
         }
      }

      int var21;
      {
         int var10001;
         while (true) {
            var21 = var18;
            var10001 = size10;
            if (var1 >= 0) {
               if (var18 < size10) {
                  var21 = buffer9[size10 - 1];
                  var10001 = 32;
                  if (var2 <= 0) {
                     break;
                  }
                  if (!(var3 < 0)) {
                     if (var21 <= 32) {
                        size10--;
                        continue;
                     }
                     var21 = size10;
                     var10001 = var15;
                  }
               } else {
                  var21 = size10;
                  var10001 = var15;
               }
            }

            if (var10001 != 0) {
               if (var21 > 0) {
                  java.lang.Integer var22Arg0 = null;
                  java.lang.Long var22Arg1 = null;
                  final int var22Arg2 = var18;
                  var22Arg1 = new Long(xorValue114);
                  var22Arg0 = new Integer(0);

                  this.delete(var22Arg0, var22Arg1, var22Arg2);
               }
               return this;
            }

            var10001 = this.size;
            break;
         }

         if (var21 < var10001) {
            java.lang.Integer var10005Arg0______________ = null;
            java.lang.Long var10005Arg1______________ = null;
            final int size11 = this.size;
            var10005Arg1______________ = new Long(xorValue114);
            var10005Arg0______________ = new Integer(size10);

            this.delete(var10005Arg0______________, var10005Arg1______________, size11);
         }

         var21 = var18;
      }

      if (var21 > 0) {
         java.lang.Integer var22Arg0 = null;
         java.lang.Long var22Arg1 = null;
         final int var22Arg2 = var18;
         var22Arg1 = new Long(xorValue114);
         var22Arg0 = new Integer(0);

         this.delete(var22Arg0, var22Arg1, var22Arg2);
      }

      return this;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public boolean startsWith(String var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      byte var11 = 0;
      if (var1 == null) {
         return false;
      }

      int var12 = var1.length();

      int var10001 = var11;
      if (var9 >= 0L) {
         if (var12 == 0) {
            return true;
         }

         var10001 = var11;
      }

      if (var9 >= 0L) {
         var10001 = this.size;
      }

      if (var12 > var10001) {
         return false;
      }

      int var13 = 0;

      while (var13 < var12 || var9 < 0L) {
         boolean advanceSearchIteration = false;

         do {
            char var15 = this.buffer[var13];

            if (var9 > 0L) {
               if (var15 != var1.charAt(var13)) {
                  return false;
               }

               var13++;
               var15 = (char)var11;
            }

            if (var15 == 0) { advanceSearchIteration = true; break; }
         } while (var9 < 0L);
         if (advanceSearchIteration) { continue; }

         return true;
      }

      return true;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public boolean endsWith(long var1, String var3) {
      long var9 = var1;

      var9 = a ^ var9;
      byte var11 = 0;
      if (var3 == null) {
         return false;
      }

      int var12 = var3.length();
      int var10000 = var12;
      int var10001 = var11;
      if (var9 > 0L) {
         if (var12 == 0) {
            return true;
         }

         var10000 = var12;

         var10001 = this.size;
      }

      if (var10000 > var10001) {
         return false;
      }

      var10000 = this.size - var12;

      int var13 = var10000;
      int var14 = 0;

      while (var14 < var12 || var9 <= 0L) {
         boolean advanceSearchIteration = false;

         do {
            char var16 = this.buffer[var13];

            if (var9 > 0L) {
               if (var16 != var3.charAt(var14)) {
                  return false;
               }

               var14++;
               var13++;
               var16 = (char)var11;
            }

            if (var16 == 0) { advanceSearchIteration = true; break; }
         } while (var9 <= 0L);
         if (advanceSearchIteration) { continue; }

         return true;
      }

      return true;
   }

   public String substring(long var1, int var3) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue115 = var8 ^ 50586343655890L;

      final int size12 = this.size;
      java.lang.Long var10005Arg1_______________ = new Long(xorValue115);
      java.lang.Integer var10005Arg0_______________ = new Integer(var3);

      return this.method_2c90a9705c7a(var10005Arg0_______________, var10005Arg1_______________, size12);
   }

   public String method_2c90a9705c7a(int var1, long var2, int var4) {
      long var11 = var2;
      int var9 = var4;
      var11 = a ^ var11;
      long xorValue116 = var11 ^ 138189107420061L;

      final int var10005Arg2_____________ = var9;
      java.lang.Long var10005Arg1________________ = new Long(xorValue116);
      java.lang.Integer var10005Arg0________________ = new Integer(var1);

      var9 = this.validateRange(var10005Arg0________________, var10005Arg1________________, var10005Arg2_____________);
      return new String(this.buffer, var1, var9 - var1);
   }

   public String leftString(int var1, long var2) { if (var1 <= 0) {
         return "";
      }

      return var1 >= this.size ? new String(this.buffer, 0, this.size) : new String(this.buffer, 0, var1);
   }

   public String rightString(long var1, int var3) { if (var3 <= 0) {
         return "";
      }

      return var3 >= this.size ? new String(this.buffer, 0, this.size) : new String(this.buffer, this.size - var3, var3);
   }

   public String midString(int var1, long var2, int var4) {
      int var10 = var1;
      long var11 = var2;

      var11 = a ^ var11;
      byte var13 = 0;
      if (var10 < 0) {
         var10 = 0;
      }

      int var10000 = var4;
      int var10001 = var13;
      if (var11 >= 0L) {
         if (var4 <= 0) {
            return "";
         }

         var10000 = var10;
         var10001 = this.size;
      }

      if (var11 >= 0L) {
         if (var10000 >= var10001) {
            return "";
         }

         var10000 = this.size;
         var10001 = var10 + var4;
      }

      return var10000 <= var10001 ? new String(this.buffer, var10, this.size - var10) : new String(this.buffer, var10, var4);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public boolean method_51ebbc1b29b8(int var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      char[] buffer10 = this.buffer;
      byte var11 = 1;
      int var13 = 0;

      while (var13 < this.size || var9 < 0L) {
         boolean advanceSearchIteration = false;

         do {
            char var10000 = buffer10[var13];

            if (var9 > 0L) {
               if (var10000 == var1) {
                  return true;
               }

               var13++;
               var10000 = (char)var11;
            }

            if (var10000 != 0) { advanceSearchIteration = true; break; }
         } while (var9 < 0L);
         if (advanceSearchIteration) { continue; }

         return false;
      }

      return false;
   }

   public boolean method_124233772c92(String var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue117 = var9 ^ 57962139166369L;

      final int var10005Arg2______________ = 0;
      java.lang.Long var10005Arg0_________________ = new Long(xorValue117);

      return this.indexOf(var10005Arg0_________________, var1, var10005Arg2______________) >= 0;
   }

   public boolean contains(StrMatcher strMatcher, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue118 = var8 ^ 16015510340385L;

      final int var10005Arg2_______________ = 0;
      java.lang.Long var10005Arg0__________________ = new Long(xorValue118);

      return this.method_289993d923af(var10005Arg0__________________, strMatcher, var10005Arg2_______________) >= 0;
   }

   public int method_a889866462b3(long var1, int var3) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue119 = var8 ^ 6164993554484L;

      java.lang.Integer var10005Arg1___________________ = new Integer(0);
      java.lang.Integer var10005Arg0___________________ = new Integer(var3);

      return this.method_3791941251f1(var10005Arg0___________________, var10005Arg1___________________, xorValue119);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public int method_3791941251f1(int var1, int var2, long var3) {
      long var11 = var3;
      var11 = a ^ var11;
      byte var13 = 1;
      int var16 = var2 < 0 ? 0 : var2;
      int var10001 = var13;
      if (var11 >= 0L) {
         var10001 = this.size;
      }

      if (var16 >= var10001) {
         return -1;
      }

      char[] buffer11 = this.buffer;
      int var15 = var16;

      while (var15 < this.size || var11 < 0L) {
         boolean advanceSearchIteration = false;

         do {
            char var10000 = buffer11[var15];

            if (var11 >= 0L) {
               if (var10000 == var1) {
                  return var15;
               }

               var15++;
               var10000 = (char)var13;
            }

            if (var10000 != 0) { advanceSearchIteration = true; break; }
         } while (var11 < 0L);
         if (advanceSearchIteration) { continue; }

         return -1;
      }

      return -1;
   }

   public int method_a0318c346b21(String var1, long var2) {
      long var8 = var2;
      var8 = a ^ var8;
      long xorValue120 = var8 ^ 44718100580225L;

      final int var10005Arg2_________________ = 0;
      java.lang.Long var10005Arg0____________________ = new Long(xorValue120);

      return this.indexOf(var10005Arg0____________________, var1, var10005Arg2_________________);
   }

   public int indexOf(long var1, String var3, int var4) {
      long var10 = var1;

      var10 = a ^ var10;
      long xorValue121 = var10 ^ 61890304992163L;
      byte var15 = 0;
      int var23 = var4 < 0 ? 0 : var4;

      if (var3 != null && var23 < this.size) {
         int var16 = var3.length();
         int var10001 = var15;
         if (var10 > 0L) {
            if (var16 == 1) {
               char var26 = var3.charAt(0);
               java.lang.Integer var10005Arg0_____________________ = null;
               java.lang.Integer var10005Arg1_____________________ = null;

               var10005Arg1_____________________ = new Integer(var23);
               var10005Arg0_____________________ = new Integer(var26);

               return this.method_3791941251f1(var10005Arg0_____________________, var10005Arg1_____________________, xorValue121);
            }

            var10001 = var15;
         }
         if (var10 > 0L) {
            if (var16 == 0) {
               return var23;
            }

            var10001 = var15;
         }
         if (var10 >= 0L) {
            var10001 = this.size;
         }
         if (var16 > var10001) {
            return -1;
         }
         char[] buffer12 = this.buffer;
         int var18 = this.size - var16 + 1;
         int var19 = var23;
         while (var19 < var18) {
            boolean advanceSearchIteration = false;

            for (int var20 = 0; var20 < var16; var20++) {
               char var24 = var3.charAt(var20);
               char var25 = (char)var15;
               if (var10 > 0L) {
                  var25 = buffer12[var19 + var20];
               }

               if (var24 != var25) {
                  if (var10 >= 0L) {
                     var19++;
                  }
                  advanceSearchIteration = true; break;
               }
            }
            if (advanceSearchIteration) { continue; }

            return var19;
         }
      }
      return -1;
   }

   public int method_1e843d29bf58(StrMatcher strMatcher, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue122 = var9 ^ 138201517892514L;

      final int var10005Arg2___________________ = 0;
      java.lang.Long var10005Arg0______________________ = new Long(xorValue122);

      return this.method_289993d923af(var10005Arg0______________________, strMatcher, var10005Arg2___________________);
   }

   public int method_289993d923af(long var1, StrMatcher strMatcher, int var4) {
      long var11 = var1;

      var11 = a ^ var11;
      long xorValue123 = var11 ^ 1717011426966L;

      if (strMatcher != null && var4 < this.size) {
         int size13 = this.size;
         char[] buffer13 = this.buffer;
         for (int var18 = var4; var18 < size13 || var11 <= 0L; var18++) {
            java.lang.Integer var10007Arg1__ = null;
            java.lang.Integer var10007Arg2__ = null;
            java.lang.Long var10007Arg3__ = null;

            var10007Arg3__ = new Long(xorValue123);
            var10007Arg2__ = new Integer(var4);
            var10007Arg1__ = new Integer(var18);

            int match2 = strMatcher.isMatch(buffer13, var10007Arg1__, var10007Arg2__, var10007Arg3__, size13);

            if (match2 > 0) {
               return var18;
            }
         }
      }
      return -1;
   }

   public int method_2b42622f4f73(long var1, int var3) {
      long var9 = var1;

      var9 = a ^ var9;
      long xorValue124 = var9 ^ 69176848677904L;

      final int var10005Arg2____________________ = ((this.size - 1));
      java.lang.Integer var10005Arg1_______________________ = new Integer(var3);
      java.lang.Long var10005Arg0_______________________ = new Long(xorValue124);

      return this.method_f3fe1a83f4d7(var10005Arg0_______________________, var10005Arg1_______________________, var10005Arg2____________________);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public int method_f3fe1a83f4d7(long var1, int var3, int var4) {
      long var11 = var1;

      var11 = a ^ var11;
      byte var13 = 1;
      int var15 = var4 >= this.size ? this.size - 1 : var4;
      if (var15 < 0) {
         return -1;
      }

      int var14 = var15;

      while (var14 >= 0 || var11 < 0L) {
         boolean advanceSearchIteration = false;

         do {
            char var10000 = this.buffer[var14];

            if (var11 > 0L) {
               if (var10000 == var3) {
                  return var14;
               }

               var14--;
               var10000 = (char)var13;
            }

            if (var10000 != 0) { advanceSearchIteration = true; break; }
         } while (var11 < 0L);
         if (advanceSearchIteration) { continue; }

         return -1;
      }

      return -1;
   }

   public int method_649efd84bbc4(long var1, String var3) {
      long var8 = var1;

      var8 = a ^ var8;
      long xorValue125 = var8 ^ 87777545619277L;

      final int var10005Arg2_____________________ = ((this.size - 1));
      java.lang.Long var10005Arg0________________________ = new Long(xorValue125);

      return this.lastIndexOf(var10005Arg0________________________, var3, var10005Arg2_____________________);
   }

   public int lastIndexOf(long var1, String var3, int var4) {
      long var10 = var1;

      var10 = a ^ var10;
      long xorValue126 = var10 ^ 30660715194634L;
      byte var15 = 1;
      int var20 = var4 >= this.size ? this.size - 1 : var4;
      if (var3 != null && var20 >= 0) {
         int var16 = var3.length();
         if (var16 > 0) {
            if (var10 < 0L || var10 <= 0L) {
               return var16 == 0 ? var20 : -1;
            }

            if (var16 <= this.size) {
               int var22 = var16;

               int var10001 = 1;

               if (var16 == 1) {
                  char var10002 = var3.charAt(0);
                  java.lang.Long var10005Arg0_________________________ = null;
                  java.lang.Integer var10005Arg1_________________________ = null;

                  var10005Arg1_________________________ = new Integer(var10002);
                  var10005Arg0_________________________ = new Long(xorValue126);

                  return this.method_f3fe1a83f4d7(var10005Arg0_________________________, var10005Arg1_________________________, var20);
               }

               var22 = var20;
               var10001 = var16;

               var22 = var22 - var10001 + 1;

               int var17 = var22;

               while (true) {
                  boolean advanceSearchIteration = false;

                  byte var10000;
                  if (var17 >= 0) {
                     var10000 = 0;
                  } else {
                     var10000 = var15;

                     return -1;
                  }

                  for (int var18 = var10000; var18 < var16; var18++) {
                     char var23 = var3.charAt(var18);
                     char var24 = (char)var15;

                     var24 = this.buffer[var17 + var18];

                     if (var23 != var24) {
                        var17--;

                        advanceSearchIteration = true; break;
                     }
                  }
                  if (advanceSearchIteration) { continue; }

                  return var17;
               }
            }
         }

         return var16 == 0 ? var20 : -1;
      }

      return -1;
   }

   public int method_0655d7747128(StrMatcher strMatcher, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      long xorValue127 = var9 ^ 55431419634165L;
      int size14 = this.size;

      java.lang.Integer var10005Arg1__________________________ = new Integer(size14);

      return this.method_bdd9fb3f0a0c(strMatcher, var10005Arg1__________________________, xorValue127);
   }

   public int method_bdd9fb3f0a0c(StrMatcher strMatcher, int var2, long var3) {
      long var10 = var3;
      var10 = a ^ var10;
      long xorValue128 = var10 ^ 122761576077233L;
      int var21 = var2 >= this.size ? this.size - 1 : var2;

      if (strMatcher != null && var21 >= 0) {
         char[] buffer14 = this.buffer;
         int var17 = var21 + 1;
         for (int var18 = var21; var18 >= 0; var18--) {
            java.lang.Integer var10007Arg1___ = null;
            java.lang.Integer var10007Arg2___ = null;
            java.lang.Long var10007Arg3___ = null;

            var10007Arg3___ = new Long(xorValue128);
            var10007Arg2___ = new Integer(0);
            var10007Arg1___ = new Integer(var18);

            if (strMatcher.isMatch(buffer14, var10007Arg1___, var10007Arg2___, var10007Arg3___, var17) > 0) {
               return var18;
            }
         }
      }
      return -1;
   }

   public StrTokenizer asTokenizer() {
      return new StrBuilder$StrBuilderTokenizer(this);
   }

   public Reader asReader() {
      return new StrBuilder$StrBuilderReader(this);
   }

   public Writer asWriter() {
      return new StrBuilder$StrBuilderWriter(this);
   }

   public boolean equalsIgnoreCase(long var1, StrBuilder strBuilder) {
      long var9 = var1;

      var9 = a ^ var9;

      if (this == strBuilder) {
         return true;
      }

      if (this.size != strBuilder.size) {
         return false;
      }

      char[] buffer15 = this.buffer;
      char[] buffer16 = strBuilder.buffer;
      int var14 = this.size - 1;

      while (var14 >= 0) {
         char var15 = buffer15[var14];
         char var16 = buffer16[var14];
         if (var9 >= 0L) {
            if (var15 != var16 && Character.toUpperCase(var15) != Character.toUpperCase(var16)) {
               return false;
            }

            var14--;
         }
      }

      return true;
   }

   public boolean equals(StrBuilder strBuilder, long var2) {
      if (this == strBuilder) {
         return true;
      }

      if (this.size != strBuilder.size) {
         return false;
      }

      char[] buffer17 = this.buffer;
      char[] buffer18 = strBuilder.buffer;

      for (int var14 = this.size - 1; var14 >= 0; var14--) {
         if (buffer17[var14] != buffer18[var14]) {
            return false;
         }
      }

      return true;
   }

   public boolean equals(Object strBuilder2) {
      long xorValue129 = (a ^ 4192534890451L) ^ 37666641491119L;
      return (strBuilder2 instanceof StrBuilder) && (this.equals((((StrBuilder)strBuilder2)), xorValue129));
   }

   public int hashCode() {
      char[] buffer19 = this.buffer;
      int var5 = 0;

      for (int var6 = this.size - 1; var6 >= 0; var6--) {
         var5 = 31 * var5 + buffer19[var6];
      }

      return var5;
   }

   public String toString() {
      return new String(this.buffer, 0, this.size);
   }

   public StringBuffer toStringBuffer() {
      return new StringBuffer(this.size).append(this.buffer, 0, this.size);
   }

   public Object clone() throws CloneNotSupportedException {
      StrBuilder strBuilder = (StrBuilder)super.clone();
      strBuilder.buffer = new char[this.buffer.length];
      System.arraycopy(this.buffer, 0, strBuilder.buffer, 0, this.buffer.length);
      return strBuilder;
   }

   protected int validateRange(int var1, long var2, int var4) {
      long var11 = var2;
      int var9 = var4;
      var11 = a ^ var11;

      if (var1 < 0) {
         throw new StringIndexOutOfBoundsException(var1);
      }

      int var10000 = var9;
      int var10001 = this.size;
      if (var11 >= 0L) {
         if (var9 > this.size) {
            var9 = this.size;
         }

         var10000 = var1;

         var10001 = var9;
      }

      if (var10000 > var10001) {
         throw new StringIndexOutOfBoundsException("end < start");
      }

      return var9;
   }

   protected void validateIndex(long var1, int var3) {
      if (var3 < 0 || var3 > this.size) {
         throw new StringIndexOutOfBoundsException(var3);
      }
   }

   public static void setStrBuilderControlState(boolean var0) {
      Vulcan_F = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_2c1619d127a8(boolean var0) {
      setStrBuilderControlState(var0);
   }

   public static boolean getStrBuilderControlState() {
      return Vulcan_F;
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_fbec83c88d67() {
      return getStrBuilderControlState();
   }

   public static boolean method_5b238df1eeed() {
      return false;
   }

   private static StringIndexOutOfBoundsException a(StringIndexOutOfBoundsException stringIndexOutOfBoundsException) {
      return stringIndexOutOfBoundsException;
   }
}
