package org.apache.commons.lang.text;

import java.io.Reader;
import me.frep.vulcan.spigot.PermutedKeyState;

class StrBuilder$StrBuilderReader extends Reader {
   private int pos;
   private int mark;
   private final StrBuilder Vulcan_x;
   private static final long a = PermutedKeyState.createTransform(-2532347151332266667L, -590434372385897828L, null).advanceAndExtract(237719601027904L);

   StrBuilder$StrBuilderReader(StrBuilder strBuilder) {
      this.Vulcan_x = strBuilder;
   }

   public void close() {
   }

   public int read() {
      long xorValue = (a ^ 138932902290970L) ^ 130053838035524L;
      if (!this.ready()) {
         return -1;
      }

      final int var10004Arg1 = ((this.pos++));
      java.lang.Long var10004Arg0 = new Long(xorValue);

      return this.Vulcan_x.charAt(var10004Arg0, var10004Arg1);
   }

   public int read(char[] charArray, int var2, int var3) {
      long xorValue2 = (a ^ 84919714222301L) ^ 114776538078319L;
      if (var2 < 0 || var3 < 0 || var2 > charArray.length || var2 + var3 > charArray.length || var2 + var3 < 0) {
         throw new IndexOutOfBoundsException();
      }

      if (var3 == 0) {
         return 0;
      }

      int var10000 = this.pos;

      if (var10000 >= this.Vulcan_x.size()) {
         return -1;
      }

      var10000 = this.pos + var3;

      if (var10000 > this.Vulcan_x.size()) {
         var3 = this.Vulcan_x.size() - this.pos;
      }

      int pos2 = this.pos;
      int var10002 = this.pos + var3;

      java.lang.Long var10007Arg2 = new Long(xorValue2);
      java.lang.Integer var10007Arg1 = new Integer(var10002);
      java.lang.Integer var10007Arg0 = new Integer(pos2);

      this.Vulcan_x.method_02770f516353(var10007Arg0, var10007Arg1, var10007Arg2, charArray, var2);
      this.pos += var3;
      return var3;
   }

   public long skip(long var1) {
      long var10000 = this.pos + var1;

      if (var10000 > this.Vulcan_x.size()) {
         var1 = this.Vulcan_x.size() - this.pos;
      }

      if (var1 < 0L) {
         return 0L;
      }

      this.pos = (int)(this.pos + var1);
      return var1;
   }

   public boolean ready() {
      int pos3 = this.pos;

      return pos3 < this.Vulcan_x.size();
   }

   public boolean markSupported() {
      return true;
   }

   public void mark(int var1) {
      this.mark = this.pos;
   }

   public void reset() {
      this.pos = this.mark;
   }

   private static IndexOutOfBoundsException a(IndexOutOfBoundsException indexOutOfBoundsException) {
      return indexOutOfBoundsException;
   }
}
