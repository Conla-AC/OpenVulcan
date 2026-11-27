package me.frep.vulcan.spigot.bukkit;

import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.Callable;

public class Metrics$MultiLineChart extends Metrics$CustomChart {
   private final Callable callable;
   private static final String c = "values";

   public Metrics$MultiLineChart(String chartId, Callable callable) {
      super(chartId);
      this.callable = callable;
   }

   @Override
   protected JsonObject getChartData(long key) throws Exception {
      JsonObject data = new JsonObject();
      int branchValue;
      JsonObject values = new JsonObject();
      Map series = (Map)this.callable.call();

      if (key > 0L && series == null) {
         return null;
      }

      if (!series.isEmpty()) {
         byte allSkippedFlag = 1;
         Iterator seriesIterator = series.entrySet().iterator();

         while (true) {
            if (seriesIterator.hasNext()) {
               Entry seriesEntry = (Entry)seriesIterator.next();
               branchValue = (Integer)seriesEntry.getValue();
               if (key >= 0L) {
                  if (branchValue != 0) {
                     allSkippedFlag = 0;
                     values.addProperty((String)seriesEntry.getKey(), (Number)seriesEntry.getValue());
                  }
                  continue;
               }
            } else {
               if (key <= 0L) {
                  break;
               }

               branchValue = allSkippedFlag;
            }

            if (branchValue != 0) {
               return null;
            }

            data.add("values", values);
            break;
         }

         return data;
      }

      return null;
   }

   private static Exception a(Exception failure) {
      return failure;
   }
}
