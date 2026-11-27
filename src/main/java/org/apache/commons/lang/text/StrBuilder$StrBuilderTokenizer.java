package org.apache.commons.lang.text;

import java.util.List;

class StrBuilder$StrBuilderTokenizer extends StrTokenizer {
   private final StrBuilder Vulcan_L;

   StrBuilder$StrBuilderTokenizer(StrBuilder strBuilder) {
      this.Vulcan_L = strBuilder;
   }

   protected List tokenize(long xorInput, char[] charArray, int var4, int var5) {
      long xorValue = xorInput ^ 0L;
      if (charArray == null) {
         char[] buffer2 = this.Vulcan_L.buffer;

         final int strBuilderSize = this.Vulcan_L.size();
         java.lang.Integer var20Arg2 = new Integer(0);

         java.lang.Long var20Arg0 = new Long(xorValue);

         return super.tokenize(var20Arg0, buffer2, var20Arg2, strBuilderSize);
      }

      java.lang.Integer var10006Arg2 = new Integer(var4);

      java.lang.Long var10006Arg0 = new Long(xorValue);

      return super.tokenize(var10006Arg0, charArray, var10006Arg2, var5);
   }

   public String getContent(long xorInput2) {
      long xorValue2 = xorInput2 ^ 0L;

      String content = super.getContent(xorValue2);
      return content == null ? this.Vulcan_L.toString() : content;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
