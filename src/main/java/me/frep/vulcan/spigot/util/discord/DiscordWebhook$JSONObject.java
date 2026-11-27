package me.frep.vulcan.spigot.util.discord;
import me.frep.vulcan.spigot.PermutedKeyState;
import me.frep.vulcan.spigot.util.discord.DiscordWebhook;
import me.frep.vulcan.spigot.util.discord.DiscordWebhook$ConstructorAccess;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.Set;
import java.util.Map.Entry;

class DiscordWebhook$JSONObject {
   private final HashMap map;
   final DiscordWebhook webhook;
   private static final long a = PermutedKeyState.createTransform(-6340715385078380364L, -1223182388514446165L, MethodHandles.lookup().lookupClass()).advanceAndExtract(70436156933656L);

   private DiscordWebhook$JSONObject(DiscordWebhook discordWebhook) {
      this.webhook = discordWebhook;
      this.map = new HashMap();
   }

   void put(String var1, Object var2, long var3) {
      
      long var10 = var3;
      var10 = a ^ var10;
      if (var2 != null) {
         this.map.put(var1, var2);
      }
   }

   @Override
   public String toString() {
      StringBuilder stringBuilder = new StringBuilder();
      
      Set set = this.map.entrySet();
      stringBuilder.append("{");
      int var6 = 0;

      for (Entry entry : ((java.lang.Iterable<Entry>) (java.lang.Iterable<?>) set)) {
         Object value = entry.getValue();
         final java.lang.String key = (String)entry.getKey();
         stringBuilder.append(this.quote(key)).append(":");
         if (value instanceof String) {
            final java.lang.String value2 = String.valueOf(value);
            stringBuilder.append(this.quote(value2));
         } else if (value instanceof Integer) {
            stringBuilder.append(Integer.valueOf(String.valueOf(value)));
         } else if (value instanceof Boolean) {
            stringBuilder.append(value);
         } else if (value instanceof DiscordWebhook$JSONObject) {
            stringBuilder.append(value.toString());
         } else if (value.getClass().isArray()) {
            stringBuilder.append("[");
            int length = Array.getLength(value);

            for (int var11 = 0; var11 < length; var11++) {
               stringBuilder.append(Array.get(value, var11).toString()).append(var11 != length - 1 ? "," : "");
            }

            stringBuilder.append("]");
         }

         var6++;
         stringBuilder.append(var6 == set.size() ? "}" : ",");
      }

      return stringBuilder.toString();
   }

   private String quote(String var1) {
      
      return "\"" + var1 + "\"";
   }

   DiscordWebhook$JSONObject(DiscordWebhook discordWebhook, DiscordWebhook$ConstructorAccess discordWebhook$ConstructorAccess) {
      this(discordWebhook);
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
