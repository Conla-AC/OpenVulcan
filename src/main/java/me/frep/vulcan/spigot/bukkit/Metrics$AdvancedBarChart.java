package me.frep.vulcan.spigot.bukkit;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.Callable;

public class Metrics$AdvancedBarChart extends Metrics$CustomChart {
   private final Callable callable;
   private static final String c = "values";

   public Metrics$AdvancedBarChart(String chartId, Callable callable) {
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
         byte allSkippedFlag = 1;
         Iterator seriesIterator = series.entrySet().iterator();

         while (true) {
            boolean advanceSeriesIteration = false;

            int branchValue;
            if (seriesIterator.hasNext()) {
               Entry seriesEntry = (Entry)seriesIterator.next();
               branchValue = ((int[])seriesEntry.getValue()).length;
               if (key > 0L) {
                  if (branchValue == 0) {
                     continue;
                  }

                  allSkippedFlag = 0;
                  JsonArray valueArray = new JsonArray();
                  int[] seriesValues = (int[])seriesEntry.getValue();
                  int valueCount = seriesValues.length;
                  int valueIndex = 0;

                  while (true) {
                     if (valueIndex < valueCount) {
                        int value = seriesValues[valueIndex];
                        valueArray.add(new JsonPrimitive(value));
                        valueIndex++;

                        continue;
                     }

                     values.add((String)seriesEntry.getKey(), valueArray);

                     advanceSeriesIteration = true; break;
                  }
                  if (advanceSeriesIteration) { continue; }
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
