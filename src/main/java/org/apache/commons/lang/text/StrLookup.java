package org.apache.commons.lang.text;

import java.util.Map;

public abstract class StrLookup {
   private static final StrLookup NONE_LOOKUP = new StrLookup$MapStrLookup(null);
   private static final StrLookup SYSTEM_PROPERTIES_LOOKUP;

   public static StrLookup noneLookup() {
      return NONE_LOOKUP;
   }

   public static StrLookup systemPropertiesLookup() {
      return SYSTEM_PROPERTIES_LOOKUP;
   }

   public static StrLookup mapLookup(Map map) {
      
      return new StrLookup$MapStrLookup(map);
   }

   protected StrLookup() {
   }

   public abstract String lookup(String var1, long var2);

   static {
      Object systeM_PROPERTIES_LOOKUP = null;

      try {
         systeM_PROPERTIES_LOOKUP = new StrLookup$MapStrLookup(System.getProperties());
      } catch (SecurityException securityException) {
         systeM_PROPERTIES_LOOKUP = NONE_LOOKUP;
      }

      SYSTEM_PROPERTIES_LOOKUP = (StrLookup)systeM_PROPERTIES_LOOKUP;
   }
}
