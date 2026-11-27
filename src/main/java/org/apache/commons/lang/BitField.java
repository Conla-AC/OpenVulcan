package org.apache.commons.lang;

import me.frep.vulcan.spigot.PermutedKeyState;

public class BitField {
   private final int _mask;
   private final int _shift_count;
   private static final long a = PermutedKeyState.createTransform(-8774388651102830565L, 6488105248487459536L, null).advanceAndExtract(194076339032369L);

   public BitField(int _mask2) {
      super();

      this._mask = _mask2;
      int _shift_count2 = 0;
      int var6 = _mask2;
      if (var6 != 0) {
         while ((var6 & 1) == 0) {
            _shift_count2++;
            var6 >>= 1;
         }
      }

      this._shift_count = _shift_count2;
   }

   public int getValue(int var1) {
      return this.getRawValue(var1) >> this._shift_count;
   }

   public short getShortValue(int var1) {
      return (short)this.getValue(var1);
   }

   public int getRawValue(int var1) {
      return var1 & this._mask;
   }

   public short getShortRawValue(int var1) {
      return (short)this.getRawValue(var1);
   }

   public boolean isSet(int var1, long var2) {
      long var9 = var2;
      var9 = a ^ var9;
      return (var1 & this._mask) != 0;
   }

   public boolean isAllSet(int var1, int var2, int var3, int var4) {
      return (var1 & this._mask) == this._mask;
   }

   public int setValue(int var1, int var2) {
      return var1 & ~this._mask | var2 << this._shift_count & this._mask;
   }

   public short setShortValue(int var1, int var2) {
      java.lang.Integer var10004Arg0 = new Integer(var1);

      return (short)this.setValue((int)var10004Arg0, var2);
   }

   public int clear(int var1) {
      return var1 & ~this._mask;
   }

   public short clearShort(int var1) {
      return (short)this.clear(var1);
   }

   public byte clearByte(int var1) {
      return (byte)this.clear(var1);
   }

   public int set(int var1) {
      return var1 | this._mask;
   }

   public short setShort(int var1) {
      return (short)this.set(var1);
   }

   public byte setByte(int var1) {
      return (byte)this.set(var1);
   }

   public int setBoolean(long var1, int var3, boolean var4) {
      long var11 = var1;

      var11 = a ^ var11;
      int var10000;
      if (var4) {
         var10000 = this.set(var3);
      } else {
         var10000 = this.clear(var3);
      }

      return var10000;
   }

   public short setShortBoolean(int var1, boolean var2, long var3) {
      long var10 = var3;
      var10 = a ^ var10;
      short var10000;
      if (var2) {
         var10000 = this.setShort(var1);
      } else {
         var10000 = this.clearShort(var1);
      }

      return var10000;
   }

   public byte setByteBoolean(int var1, boolean var2, long var3) {
      long var10 = var3;
      var10 = a ^ var10;
      byte var10000;
      if (var2) {
         var10000 = this.setByte(var1);
      } else {
         var10000 = this.clearByte(var1);
      }

      return var10000;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
