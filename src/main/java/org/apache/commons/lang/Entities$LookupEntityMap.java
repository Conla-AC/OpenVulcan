package org.apache.commons.lang;

import me.frep.vulcan.spigot.PermutedKeyState;

class Entities$LookupEntityMap extends Entities$PrimitiveEntityMap {
   private String[] lookupTable;
   private static final int LOOKUP_TABLE_SIZE = 256;
   private static final long a = PermutedKeyState.createTransform(8811698885262225022L, -3210959895522258945L, null).advanceAndExtract(270946942779612L);

   public String name(int var1, long xorInput) {
      long xorValue = xorInput ^ 79402345891944L;
      long xorValue2 = xorInput ^ 0L;
      if (var1 < 256) {
         return this.lookupTable(xorValue)[var1];
      }

      java.lang.Integer var10004Arg0 = new Integer(var1);

      return super.name(var10004Arg0, xorValue2);
   }

   private String[] lookupTable(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue3 = var7 ^ 36251111833070L;
      if (this.lookupTable == null) {
         this.createLookupTable(xorValue3);
      }

      return this.lookupTable;
   }

   private void createLookupTable(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue4 = var7 ^ 115238573421958L;

      this.lookupTable = new String[256];

      for (int var12 = 0; var12 < 256; var12++) {
         String[] lookupTable2 = this.lookupTable;
         java.lang.Integer var10006Arg0 = null;

         var10006Arg0 = new Integer(var12);

         lookupTable2[var12] = super.name(var10006Arg0, xorValue4);
      }
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
