package org.apache.commons.lang.builder;

import me.frep.vulcan.spigot.PermutedKeyState;

final class IDKey {
   private final Object value;
   private final int id;
   private static final long a = PermutedKeyState.createTransform(5102401737321580347L, -4674936010487536192L, null).advanceAndExtract(270819364468866L);

   public IDKey(Object value2) {
      this.id = System.identityHashCode(value2);
      this.value = value2;
   }

   public int hashCode() {
      return this.id;
   }

   public boolean equals(Object var1) {
      if (!(var1 instanceof IDKey)) {
         return false;
      }

      IDKey idkey = (IDKey)var1;
      return this.id != idkey.id ? false : this.value == idkey.value;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
