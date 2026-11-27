package org.apache.commons.lang.text;

import java.io.Writer;
import me.frep.vulcan.spigot.PermutedKeyState;

class StrBuilder$StrBuilderWriter extends Writer {
   private final StrBuilder Vulcan_J;
   private static final long a = PermutedKeyState.createTransform(6523490093847251085L, 3917056225237649207L, null).advanceAndExtract(195163199002771L);

   StrBuilder$StrBuilderWriter(StrBuilder strBuilder) {
      this.Vulcan_J = strBuilder;
   }

   public void close() {
   }

   public void flush() {
   }

   public void write(int var1) {
      long xorValue = (a ^ 57686526240385L) ^ 73764560801016L;

      char var10001 = (char)var1;

      java.lang.Integer var10004Arg0 = new Integer(var10001);

      this.Vulcan_J.method_c030eca8aad1(var10004Arg0, xorValue);
   }

   public void write(char[] charArray) {
      long xorValue2 = (a ^ 125497592314183L) ^ 15429074426056L;

      this.Vulcan_J.method_d7307b374cbb(charArray, xorValue2);
   }

   public void write(char[] charArray2, int var2, int var3) {
      long xorValue3 = (a ^ 114966219923847L) ^ 77568123591041L;

      java.lang.Long var10006Arg2 = new Long(xorValue3);
      java.lang.Integer var10006Arg1 = new Integer(var2);

      this.Vulcan_J.method_97aa77e333f8(charArray2, var10006Arg1, var10006Arg2, var3);
   }

   public void write(String var1) {
      long xorValue4 = (a ^ 78092479934224L) ^ 129413843289383L;

      this.Vulcan_J.method_3b70779378b4(xorValue4, var1);
   }

   public void write(String var1, int var2, int var3) {
      long xorValue5 = (a ^ 91480159056757L) ^ 37797063895496L;

      java.lang.Integer var10006Arg2_ = new Integer(var3);
      java.lang.Integer var10006Arg1_ = new Integer(var2);

      this.Vulcan_J.method_73b0f2fad2d7(var1, var10006Arg1_, var10006Arg2_, xorValue5);
   }
}
