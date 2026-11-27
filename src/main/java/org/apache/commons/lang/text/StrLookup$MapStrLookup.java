package org.apache.commons.lang.text;

import java.util.Map;

class StrLookup$MapStrLookup extends StrLookup {
   private final Map map;

   StrLookup$MapStrLookup(Map map2) {
      this.map = map2;
   }

   public String lookup(String var1, long var2) {
      
      if (this.map == null) {
         return null;
      }

      Object var12 = this.map.get(var1);
      return var12 == null ? null : var12.toString();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
