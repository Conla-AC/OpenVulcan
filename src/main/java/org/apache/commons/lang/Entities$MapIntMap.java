package org.apache.commons.lang;

import java.util.Map;

abstract class Entities$MapIntMap implements Entities$EntityMap {
   protected final Map mapNameToValue;
   protected final Map mapValueToName;

   Entities$MapIntMap(Map mapNameToValue2, Map mapValueToName2) {
      this.mapNameToValue = mapNameToValue2;
      this.mapValueToName = mapValueToName2;
   }

   public void add(String var1, int var2, int var3, int var4, int var5) {
      
      this.mapNameToValue.put(var1, new Integer(var2));
      this.mapValueToName.put(new Integer(var2), var1);
   }

   public String name(int var1, long var2) {
      
      return (String)this.mapValueToName.get(new Integer(var1));
   }

   public int value(long var1, String var3) {
      
      Object var12 = this.mapNameToValue.get(var3);
      return var12 == null ? -1 : (Integer)var12;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
