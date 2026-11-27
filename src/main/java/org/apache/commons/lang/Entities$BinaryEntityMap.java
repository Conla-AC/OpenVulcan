package org.apache.commons.lang;

import me.frep.vulcan.spigot.PermutedKeyState;

class Entities$BinaryEntityMap extends Entities$ArrayEntityMap {
   private static final long b = PermutedKeyState.createTransform(4563395930136645653L, -4631648453748486640L, null).advanceAndExtract(204091115943895L);

   public Entities$BinaryEntityMap() {
   }

   public Entities$BinaryEntityMap(int var1) {
      super(var1);
   }

   private int binarySearch(long var1, int var3) {
      long var9 = var1;

      var9 = b ^ var9;
      int var12 = 0;

      int var13 = this.size - 1;

      int var17;
      while (true) {
         if (var12 <= var13) {
            var17 = var12 + var13 >>> 1;
         } else {
            var17 = var12;
            if (var9 >= 0L) {
               var17 = -(var12 + 1);
               break;
            }
         }

         int var14 = var17;
         int var15 = this.values[var14];
         var17 = var15;
         if (var9 <= 0L) {
            break;
         }

         if (var15 < var3) {
            var12 = var14 + 1;
         } else {
            if (var15 <= var3) {
               return var14;
            }

            var13 = var14 - 1;
         }
      }

      return var17;
   }

   public void add(String var1, int var2, int var3, int var4, int var5) {
      long var15 = (long)var3 << 32 | (long)var4 << 48 >>> 32 | (long)var5 << 48 >>> 48;
      long xorValue = var15 ^ 289969096849L;
      long xorValue2 = var15 ^ 107066758850800L;

      final int var10004Arg1 = ((this.size + 1));
      java.lang.Long var10004Arg0 = new Long(xorValue);

      this.ensureCapacity(var10004Arg0, var10004Arg1);

      java.lang.Long var10005Arg0 = new Long(xorValue2);

      int var22 = this.binarySearch(var10005Arg0, var2);
      if (var22 > 0) { return; }

      var22 = -(var22 + 1);
      System.arraycopy(this.values, var22, this.values, var22 + 1, this.size - var22);
      this.values[var22] = var2;
      System.arraycopy(this.names, var22, this.names, var22 + 1, this.size - var22);
      this.names[var22] = var1;
      this.size++;
   }

   public String name(int var1, long xorInput) {
      long xorValue3 = xorInput ^ 12043319441830L;

      java.lang.Long var10004Arg0_ = new Long(xorValue3);

      int var13 = this.binarySearch(var10004Arg0_, var1);
      return var13 < 0 ? null : this.names[var13];
   }

   private static RuntimeException b(RuntimeException runtimeException) {
      return runtimeException;
   }
}
