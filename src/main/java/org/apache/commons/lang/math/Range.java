package org.apache.commons.lang.math;

import me.frep.vulcan.spigot.check.AbstractCheck;
import org.apache.commons.lang.text.StrBuilder;

public abstract class Range {
   private static AbstractCheck[] Vulcan_d = new AbstractCheck[2];
   private static final long b = 68105352442554L;
   private static final String c = "Range[";

   public abstract Number getMinimumNumber(long var1);

   public long getMinimumLong(long xorInput) {
      long xorValue = xorInput ^ 43619917005520L;

      return this.getMinimumNumber(xorValue).longValue();
   }

   public int getMinimumInteger(long xorInput2) {
      long xorValue2 = xorInput2 ^ 63063258306559L;

      return this.getMinimumNumber(xorValue2).intValue();
   }

   public double getMinimumDouble(long xorInput3) {
      long xorValue3 = xorInput3 ^ 28717326550311L;

      return this.getMinimumNumber(xorValue3).doubleValue();
   }

   public float getMinimumFloat(long xorInput4) {
      long xorValue4 = xorInput4 ^ 130576976753583L;

      return this.getMinimumNumber(xorValue4).floatValue();
   }

   public abstract Number getMaximumNumber(long var1);

   public long getMaximumLong(long xorInput5) {
      long xorValue5 = xorInput5 ^ 100149017280576L;

      return this.getMaximumNumber(xorValue5).longValue();
   }

   public int getMaximumInteger(long xorInput6) {
      long xorValue6 = xorInput6 ^ 63823960508386L;

      return this.getMaximumNumber(xorValue6).intValue();
   }

   public double getMaximumDouble(long xorInput7) {
      long xorValue7 = xorInput7 ^ 31449525413277L;

      return this.getMaximumNumber(xorValue7).doubleValue();
   }

   public float getMaximumFloat(long xorInput8) {
      long xorValue8 = xorInput8 ^ 12527358644072L;

      return this.getMaximumNumber(xorValue8).floatValue();
   }

   public abstract boolean containsNumber(long var1, Number var3);

   public boolean containsLong(Number var1, long var2) {
      long var9 = var2;
      var9 = b ^ var9;
      long xorValue9 = var9 ^ 104545472042037L;
      if (var1 == null) {
         return false;
      }

      long var10001 = var1.longValue();

      java.lang.Long var10004Arg0 = new Long(var10001);

      return this.method_4dc680e5a99b(var10004Arg0, xorValue9);
   }

   public boolean method_4dc680e5a99b(long var1, long xorInput9) {
      long xorValue10 = xorInput9 ^ 30212002766001L;
      long xorValue11 = xorInput9 ^ 99076826102322L;
      getRangeControlState();

      return var1 >= this.getMinimumLong(xorValue11) && var1 <= this.getMaximumLong(xorValue10);
   }

   public boolean containsInteger(long var1, Number var3) {
      long var9 = var1;

      var9 = b ^ var9;
      long xorValue12 = var9 ^ 35439063552298L;
      int var10001 = var3.intValue();

      java.lang.Integer var10004Arg0_ = new Integer(var10001);

      return this.method_ff7541db7f4d(var10004Arg0_, xorValue12);
   }

   public boolean method_ff7541db7f4d(int var1, long xorInput10) {
      long xorValue13 = xorInput10 ^ 40882883892917L;
      long xorValue14 = xorInput10 ^ 30401877844667L;
      getRangeControlState();

      return var1 >= this.getMinimumInteger(xorValue13) && var1 <= this.getMaximumInteger(xorValue14);
   }

   public boolean method_876b3faeaf1e(long var1, Number var3) {
      long var8 = var1;

      var8 = b ^ var8;
      long xorValue15 = var8 ^ 54959150075029L;

      final double var10004Arg1__ = var3.doubleValue();
      java.lang.Long var10004Arg0__ = new Long(xorValue15);

      return this.containsDouble(var10004Arg0__, var10004Arg1__);
   }

   public boolean containsDouble(long xorInput11, double var3) {
      long xorValue16 = xorInput11 ^ 84618674126313L;
      long xorValue17 = xorInput11 ^ 19557627400148L;
      long xorValue18 = xorInput11 ^ 46807177431933L;

      double minimumDouble = this.getMinimumDouble(xorValue18);

      java.lang.Double var10004Arg1___ = new Double(minimumDouble);
      java.lang.Long var10004Arg0___ = new Long(xorValue16);

      int var20 = NumberUtils.method_d195f848b52f(var10004Arg0___, var10004Arg1___, var3);
      getRangeControlState();

      double maximumDouble = this.getMaximumDouble(xorValue17);

      java.lang.Double var10005Arg1 = new Double(maximumDouble);
      java.lang.Long var10005Arg0 = new Long(xorValue16);

      int var21 = NumberUtils.method_d195f848b52f(var10005Arg0, var10005Arg1, var3);
      return var20 <= 0 && var21 >= 0;
   }

   public boolean method_825de05f7bed(Number var1, long var2) {
      long var8 = var2;
      var8 = b ^ var8;
      long xorValue19 = var8 ^ 22536215405669L;
      if (var1 == null) {
         return false;
      }

      final float var10004Arg1____ = var1.floatValue();
      java.lang.Long var10004Arg0____ = new Long(xorValue19);

      return this.containsFloat(var10004Arg0____, var10004Arg1____);
   }

   public boolean containsFloat(long xorInput12, float var3) {
      long xorValue20 = xorInput12 ^ 110775549810987L;
      long xorValue21 = xorInput12 ^ 99124493460454L;
      long xorValue22 = xorInput12 ^ 40436921942527L;
      getRangeControlState();

      float var10001 = this.getMinimumFloat(xorValue22);

      java.lang.Long var10005Slot2 = new Long(xorValue21);
      java.lang.Float var10005Slot1 = new Float(var3);
      java.lang.Float var10005Slot0 = new Float(var10001);

      int var18 = NumberUtils.compare(var10005Slot0, var10005Slot1, var10005Slot2);

      var10001 = this.getMaximumFloat(xorValue20);

      java.lang.Long var10005Slot2_ = new Long(xorValue21);
      java.lang.Float var10005Slot1_ = new Float(var3);
      java.lang.Float var10005Slot0_ = new Float(var10001);

      int var19 = NumberUtils.compare(var10005Slot0_, var10005Slot1_, var10005Slot2_);
      return var18 <= 0 && var19 >= 0;
   }

   public boolean containsRange(Range range, long xorInput13) {
      long xorValue23 = xorInput13 ^ 81579720392944L;
      long xorValue24 = xorInput13 ^ 25334662623662L;
      long xorValue25 = xorInput13 ^ 131863377568995L;
      getRangeControlState();
      if (range == null) {
         return false;
      }

      return this.containsNumber(xorValue24, range.getMinimumNumber(xorValue25))
      && this.containsNumber(xorValue24, range.getMaximumNumber(xorValue23));
   }

   public boolean overlapsRange(long xorInput14, Range range) {
      long xorValue26 = xorInput14 ^ 47918547951468L;
      long xorValue27 = xorInput14 ^ 130481204424242L;
      long xorValue28 = xorInput14 ^ 24513517550463L;
      getRangeControlState();

      return ((range.containsNumber(xorValue27, this.getMinimumNumber(xorValue28)) || range.containsNumber(xorValue27, this.getMaximumNumber(xorValue26))) || this.containsNumber(xorValue27, range.getMinimumNumber(xorValue28)));
   }

   public boolean equals(Object var1) {
      long xorValue29 = b ^ 62289157206954L;
      long xorValue30 = xorValue29 ^ 100355918974465L;
      long xorValue31 = xorValue29 ^ 112813647391250L;
      getRangeControlState();
      if (var1 == this) {
         return true;
      }

      if (var1 != null && var1.getClass() == this.getClass()) {
         Range range = (Range)var1;
         Number var10000 = this.getMinimumNumber(xorValue31);
         if (var10000.equals(range.getMinimumNumber(xorValue31))) {
            var10000 = this.getMaximumNumber(xorValue30);

            if (var10000.equals(range.getMaximumNumber(xorValue30))) {
               return true;
            }
         }
      }
      return false;
   }

   public int hashCode() {
      long xorValue32 = b ^ 7475564818582L;
      long xorValue33 = xorValue32 ^ 111255617719613L;
      long xorValue34 = xorValue32 ^ 97788353636654L;
      int var7 = 17;
      var7 = 37 * var7 + this.getClass().hashCode();
      int var10000 = 37 * var7;

      var7 = var10000 + this.getMinimumNumber(xorValue34).hashCode();
      var10000 = 37 * var7;

      return var10000 + this.getMaximumNumber(xorValue33).hashCode();
   }

   public String toString() {
      long xorValue35 = b ^ 37617727644112L;
      long xorValue36 = xorValue35 ^ 72386082462843L;
      long xorValue37 = xorValue35 ^ 108715612442519L;
      long xorValue38 = xorValue35 ^ 43104649220057L;
      long xorValue39 = xorValue35 ^ 136383016302696L;
      long xorValue40 = xorValue35 ^ 17859512630528L;
      StrBuilder strBuilder = new StrBuilder(32);

      strBuilder.method_3b70779378b4(xorValue37, "Range[");

      strBuilder.method_0403f648e3c4(this.getMinimumNumber(xorValue39), xorValue40);

      java.lang.Long var10004Slot1 = new Long(xorValue38);
      java.lang.Integer var10004Slot0 = new Integer(44);

      strBuilder.method_c030eca8aad1(var10004Slot0, var10004Slot1);

      strBuilder.method_0403f648e3c4(this.getMaximumNumber(xorValue36), xorValue40);

      java.lang.Long var10004Slot1_ = new Long(xorValue38);
      java.lang.Integer var10004Slot0_ = new Integer(93);

      strBuilder.method_c030eca8aad1(var10004Slot0_, var10004Slot1_);
      return strBuilder.toString();
   }

   public static void setRangeControlState(AbstractCheck[] abstractCheckArray) {
      Vulcan_d = abstractCheckArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_ea6eebab7992(AbstractCheck[] abstractCheckArray) {
      setRangeControlState(abstractCheckArray);
   }

   public static AbstractCheck[] getRangeControlState() {
      return Vulcan_d;
   }

   // Legacy entry retained for reflective and external callers.
   public static AbstractCheck[] method_73755fdb1825() {
      return getRangeControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
