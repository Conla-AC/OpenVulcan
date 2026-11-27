package me.frep.vulcan.spigot.bukkit;

import com.google.gson.JsonObject;
import java.util.concurrent.Callable;

public class Metrics$SimplePie extends Metrics$CustomChart {
   private final Callable callable;
   private static final String c = "value";

   public Metrics$SimplePie(String chartId, Callable callable) {
      super(chartId);
      this.callable = callable;
   }

   @Override
   protected JsonObject getChartData(long key) throws Exception {
      JsonObject data = new JsonObject();

      String value = (String)this.callable.call();

      if (key > 0L && value == null) {
         return null;
      }

      if (!value.isEmpty()) {
         data.addProperty("value", value);
         return data;
      }

      return null;
   }

   private static Exception a(Exception failure) {
      return failure;
   }
}
