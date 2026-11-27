package org.apache.commons.lang;

import me.frep.vulcan.spigot.PermutedKeyState;

class Entities$ArrayEntityMap implements Entities$EntityMap {
   protected final int growBy;
   protected int size = 0;
   protected String[] names;
   protected int[] values;
   private static final long a = PermutedKeyState.createTransform(-2310289751225842945L, 8816485913706156746L, null).advanceAndExtract(81502579108308L);

   public Entities$ArrayEntityMap() {
      this.growBy = 100;
      this.names = new String[this.growBy];
      this.values = new int[this.growBy];
   }

   public Entities$ArrayEntityMap(int growBy2) {
      this.growBy = growBy2;
      this.names = new String[growBy2];
      this.values = new int[growBy2];
   }

   public void add(String var1, int var2, int var3, int var4, int var5) {
      long xorValue = ((long)var3 << 32 | (long)var4 << 48 >>> 32 | (long)var5 << 48 >>> 48) ^ 289969096849L;

      final int var10004Arg1 = ((this.size + 1));
      java.lang.Long var10004Arg0 = new Long(xorValue);

      this.ensureCapacity(var10004Arg0, var10004Arg1);
      this.names[this.size] = var1;
      this.values[this.size] = var2;
      this.size++;
   }

   protected void ensureCapacity(long var1, int var3) {
      long var8 = var1;

      var8 = a ^ var8;
      if (var3 <= this.names.length) { return; }

      int var12 = Math.max(var3, this.size + this.growBy);
      String[] names2 = new String[var12];
      System.arraycopy(this.names, 0, names2, 0, this.size);
      this.names = names2;
      int[] values2 = new int[var12];
      System.arraycopy(this.values, 0, values2, 0, this.size);
      this.values = values2;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public String name(int var1, long var2) {
      int var12 = 0;
      byte var11 = 102;

      while (var12 < this.size || var2 < 0L) {
         boolean advanceEntryIteration = false;

         do {
            int var10000 = this.values[var12];
            if (var2 > 0L) {
               if (var10000 == var1) {
                  return this.names[var12];
               }

               var12++;
               var10000 = var11;
            }

            if (var10000 != 0) { advanceEntryIteration = true; break; }
         } while (var2 < 0L);
         if (advanceEntryIteration) { continue; }

         return null;
      }

      return null;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public int value(long var1, String var3) {
      int var12 = 0;
      byte var11 = 0;

      while (var12 < this.size || var1 < 0L) {
         boolean advanceEntryIteration = false;

         do {
            byte var10000 = (byte)(this.names[var12].equals(var3) ? 1 : 0);

            if (var1 > 0L) {
               if (var10000 != 0) {
                  return this.values[var12];
               }

               var12++;
               var10000 = var11;
            }

            if (var10000 == 0) { advanceEntryIteration = true; break; }
         } while (var1 < 0L);
         if (advanceEntryIteration) { continue; }

         return -1;
      }

      return -1;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
