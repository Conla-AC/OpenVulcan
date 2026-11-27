package me.frep.vulcan.spigot.bukkit;

import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.Callable;

public class Metrics$DrilldownPie extends Metrics$CustomChart {
   private final Callable callable;
   private static final String c = "values";

   public Metrics$DrilldownPie(String chartId, Callable callable) {
      super(chartId);
      this.callable = callable;
   }

   @Override
   public JsonObject getChartData(long key) throws Exception {
      com.google.gson.JsonObject result;

      JsonObject data = new JsonObject();

      JsonObject values = new JsonObject();
      Map series = (Map)this.callable.call();

      if (key > 0L && series == null) {
         return null;
      }

      if (!series.isEmpty()) {
         boolean allSkipped = true;
         Iterator seriesIterator = series.entrySet().iterator();

         while (true) {
            boolean advanceSeriesIteration = false;

            if (!seriesIterator.hasNext()) {
               if (key >= 0L && key >= 0L) {
                  if (allSkipped) {
                     return null;
                  }

                  data.add("values", values);
               }

               result = data;
               break;
            }

            Entry seriesEntry = (Entry)seriesIterator.next();
            result = new JsonObject();
            if (key <= 0L) {
               break;
            }

            JsonObject groupValues = result;
            boolean groupSkipped = true;
            Iterator groupIterator = ((Map)series.get(seriesEntry.getKey())).entrySet().iterator();

            while (true) {
               if (groupIterator.hasNext()) {
                  Entry groupEntry = (Entry)groupIterator.next();
                  groupValues.addProperty((String)groupEntry.getKey(), (Number)groupEntry.getValue());
                  groupSkipped = false;

                  continue;
               }

               if (groupSkipped) { advanceSeriesIteration = true; break; }

               allSkipped = false;

               values.add((String)seriesEntry.getKey(), groupValues);

               break;
            }
            if (advanceSeriesIteration) { continue; }
         }

         return result;
      }

      return null;
   }

   private static Exception a(Exception failure) {
      return failure;
   }
}
