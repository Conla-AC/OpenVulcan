package me.frep.vulcan.spigot.bukkit;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.Callable;

public class Metrics$SimpleBarChart extends Metrics$CustomChart {
   private final Callable callable;
   private static final String c = "values";

   public Metrics$SimpleBarChart(String chartId, Callable callable) {
      super(chartId);
      this.callable = callable;
   }

   @Override
   protected JsonObject getChartData(long key) throws Exception {
      JsonObject data = new JsonObject();

      JsonObject values = new JsonObject();
      Map series = (Map)this.callable.call();

      if (key > 0L && series == null) {
         return null;
      }

      if (!series.isEmpty()) {
         Iterator seriesIterator = series.entrySet().iterator();

         while (true) {
            if (seriesIterator.hasNext()) {
               Entry seriesEntry = (Entry)seriesIterator.next();
               JsonArray valueArray = new JsonArray();
               valueArray.add(new JsonPrimitive((Number)seriesEntry.getValue()));
               values.add((String)seriesEntry.getKey(), valueArray);
               if (key >= 0L) {
                  continue;
               }
               break;
            }

            data.add("values", values);
            break;
         }

         if (key <= 0L) {
            Metrics$CustomChart.setObfuscationState(new String[0]);
         }

         return data;
      }

      return null;
   }

   private static Exception a(Exception failure) {
      return failure;
   }
}
