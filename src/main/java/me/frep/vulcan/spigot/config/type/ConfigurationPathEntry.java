package me.frep.vulcan.spigot.config.type;
import me.frep.vulcan.spigot.PermutedKeyState;

import java.lang.invoke.MethodHandles;

class ConfigurationPathEntry {
   private final Object key;
   private final Object value;
   private static final long a = PermutedKeyState.createTransform(3945480572296891486L, 7951701001516993278L, MethodHandles.lookup().lookupClass()).advanceAndExtract(133561755178543L);

   ConfigurationPathEntry(Object key2, Object value2) {
      this.key = key2;
      this.value = value2;
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof ConfigurationPathEntry
      && this.key.equals(((ConfigurationPathEntry)var1).key)
      && this.value.equals(((ConfigurationPathEntry)var1).value);
   }

   @Override
   public int hashCode() {
      return this.key.hashCode();
   }

   static Object getEntryKey(ConfigurationPathEntry configurationPathEntry) {
      return configurationPathEntry.key;
   }

   // Legacy entry retained for reflective and external callers.
   static Object method_18466af029ae(ConfigurationPathEntry configurationPathEntry) {
      return getEntryKey(configurationPathEntry);
   }

   static Object getEntryValue(ConfigurationPathEntry configurationPathEntry2) {
      return configurationPathEntry2.value;
   }

   // Legacy entry retained for reflective and external callers.
   static Object method_4207340be8c0(ConfigurationPathEntry configurationPathEntry2) {
      return getEntryValue(configurationPathEntry2);
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
