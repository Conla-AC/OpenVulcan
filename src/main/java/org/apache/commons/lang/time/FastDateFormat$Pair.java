package org.apache.commons.lang.time;

import me.frep.vulcan.spigot.PermutedKeyState;

class FastDateFormat$Pair {
   private final Object mObj1;
   private final Object mObj2;
   private static final long a = PermutedKeyState.createTransform(-4588750798492981282L, 8708028916116396559L, null).advanceAndExtract(275338277536337L);

   public FastDateFormat$Pair(Object mObj12, Object mObj22) {
      this.mObj1 = mObj12;
      this.mObj2 = mObj22;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      }

      if (!(var1 instanceof FastDateFormat$Pair)) {
         return false;
      }

      FastDateFormat$Pair fastDateFormat$Pair = (FastDateFormat$Pair)var1;
      return (this.mObj1 == null ? fastDateFormat$Pair.mObj1 == null : this.mObj1.equals(fastDateFormat$Pair.mObj1))
         && (this.mObj2 == null ? fastDateFormat$Pair.mObj2 == null : this.mObj2.equals(fastDateFormat$Pair.mObj2));
   }

   public int hashCode() {
      return (this.mObj1 == null ? 0 : this.mObj1.hashCode()) + (this.mObj2 == null ? 0 : this.mObj2.hashCode());
   }

   public String toString() {
      return "[" + this.mObj1 + ':' + this.mObj2 + ']';
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
