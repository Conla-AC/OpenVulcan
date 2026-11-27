package me.frep.vulcan.spigot.bukkit;

import com.google.gson.JsonObject;
import java.util.logging.Level;
import org.bukkit.Bukkit;

public abstract class Metrics$CustomChart {
   final String chartId;
   private static String[] obfuscationState = null;
   private static final long a = 3685063056459L;
   private static final String[] b = new String[]{"ChartId cannot be null or empty!", "data", "chartId", "Failed to get data for custom chart with id "};

   Metrics$CustomChart(String chartId) {
      super();

      if (chartId != null && !chartId.isEmpty()) {
         this.chartId = chartId;
      } else {
         throw new IllegalArgumentException("ChartId cannot be null or empty!");
      }
   }

   private JsonObject getRequestJsonObject(long key) {
      long mixedKey = key;
      mixedKey = a ^ mixedKey;
      long dataKey = mixedKey ^ 53815537991621L;
      
      JsonObject request = new JsonObject();
      
      request.addProperty("chartId", this.chartId);

      try {
         
         JsonObject data = this.getChartData((Long)dataKey);
         if (data == null) {
            return null;
         }

         request.add("data", data);
         return request;
      } catch (Throwable failure) {
         if (Metrics.access$100()) {
            Bukkit.getLogger().log(Level.WARNING, "Failed to get data for custom chart with id " + this.chartId, failure);
         }

         return null;
      }
   }

   protected abstract JsonObject getChartData(long key) throws Exception;

   static JsonObject access$getRequestJsonObject(long key, Metrics$CustomChart chart) {
      long mixedKey = key;
      
      mixedKey = a ^ mixedKey;
      long requestKey = mixedKey ^ 131452714500275L;
      
      return chart.getRequestJsonObject((Long)requestKey);
   }

   public static void setObfuscationState(String[] state) {
      obfuscationState = state;
   }

   public static String[] getObfuscationState() {
      return obfuscationState;
   }

   private static Throwable a(Throwable failure) {
      return failure;
   }

}
