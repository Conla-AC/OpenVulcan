package me.frep.vulcan.spigot.bukkit;

import com.google.gson.JsonObject;
import java.util.concurrent.Callable;

public class Metrics$SingleLineChart extends Metrics$CustomChart {
   private final Callable callable;
   private static final String c = "value";

   public Metrics$SingleLineChart(String chartId, Callable callable) {
      super(chartId);
      this.callable = callable;
   }

   @Override
   protected JsonObject getChartData(long key) throws Exception {
      
      JsonObject data = new JsonObject();
      int value = (Integer)this.callable.call();
      if (value == 0) {
         return null;
      }

      data.addProperty("value", value);
      return data;
   }

   private static Exception a(Exception failure) {
      return failure;
   }
}
