package org.apache.commons.lang;

import java.util.HashMap;
import java.util.Map;

class Entities$PrimitiveEntityMap implements Entities$EntityMap {
   private final Map mapNameToValue = new HashMap();
   private final IntHashMap mapValueToName = new IntHashMap();

   public void add(String var1, int var2, int var3, int var4, int var5) {
      long xorValue = ((long)var3 << 32 | (long)var4 << 48 >>> 32 | (long)var5 << 48 >>> 48) ^ 73102526058730L;
      this.mapNameToValue.put(var1, new Integer(var2));

      java.lang.Long var10005Arg0 = new Long(xorValue);

      this.mapValueToName.put(var10005Arg0, var2, ((java.lang.Object) var1));
   }

   public String name(int var1, long xorInput) {
      long xorValue2 = xorInput ^ 11827559659687L;

      java.lang.Integer var10004Arg0 = new Integer(var1);

      return (String)this.mapValueToName.get(var10004Arg0, xorValue2);
   }

   public int value(long var1, String var3) {
      Object var12 = this.mapNameToValue.get(var3);
      return var12 == null ? -1 : (Integer)var12;
   }

   private static RuntimeException b(RuntimeException runtimeException) {
      return runtimeException;
   }
}
