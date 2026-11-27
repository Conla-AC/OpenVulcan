/*
 * Decompiled with CFR 0.152.
 *
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  org.bukkit.Bukkit
 *  org.bukkit.configuration.file.YamlConfiguration
 *  org.bukkit.entity.Player
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.plugin.RegisteredServiceProvider
 *  org.bukkit.plugin.ServicePriority
 */
package me.frep.vulcan.spigot.bukkit;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;
import me.frep.vulcan.spigot.PermutedKeyState;
import me.frep.vulcan.spigot.RuntimeSymbolResolver;
import me.frep.vulcan.spigot.bukkit.Metrics$CustomChart;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.ServicePriority;

public class Metrics {
   private final ThreadFactory threadFactory = runnable -> new Thread(runnable, "bStats-Metrics");
   private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1, this.threadFactory);
   public static final int B_STATS_VERSION = 1;
   private static final String URL = "https://bStats.org/submitData/bukkit";
   private boolean enabled;
   private static boolean logFailedRequests;
   private static boolean logSentData;
   private static boolean logResponseStatusText;
   private static String serverUUID;
   private final Plugin plugin;
   private final int pluginId;
   private final List<Metrics$CustomChart> charts = new ArrayList<>();
   private static final long a;

   public Metrics(Plugin plugin, int n) {
      if (plugin == null) {
         throw new IllegalArgumentException("Plugin cannot be null!");
      }
      this.plugin = plugin;
      this.pluginId = n;
      File file = new File(plugin.getDataFolder().getParentFile(), "bStats");
      File file2 = new File(file, "config.yml");
      YamlConfiguration yamlConfiguration = YamlConfiguration.loadConfiguration(file2);
      if (!yamlConfiguration.isSet("serverUuid")) {
         yamlConfiguration.addDefault("enabled", (Object)true);
         yamlConfiguration.addDefault("serverUuid", (Object)UUID.randomUUID().toString());
         yamlConfiguration.addDefault("logFailedRequests", (Object)false);
         yamlConfiguration.addDefault("logSentData", (Object)false);
         yamlConfiguration.addDefault("logResponseStatusText", (Object)false);
         yamlConfiguration.options().header("bStats collects some data for plugin authors like how many servers are using their plugins.\nTo honor their work, you should not disable it.\nThis has nearly no effect on the server performance!\nCheck out https://bStats.org/ to learn more :)").copyDefaults(true);
         try {
            yamlConfiguration.save(file2);
         }
         catch (IOException iOException) {
            // empty catch block
         }
      }
      this.enabled = yamlConfiguration.getBoolean("enabled", true);
      serverUUID = yamlConfiguration.getString("serverUuid");
      logFailedRequests = yamlConfiguration.getBoolean("logFailedRequests", false);
      logSentData = yamlConfiguration.getBoolean("logSentData", false);
      logResponseStatusText = yamlConfiguration.getBoolean("logResponseStatusText", false);
      if (this.enabled) {
         boolean bl = false;
         for (Class clazz : Bukkit.getServicesManager().getKnownServices()) {
            try {
               clazz.getField(RuntimeSymbolResolver.c(clazz, "B_STATS_VERSION"));
               bl = true;
               break;
            }
            catch (NoSuchFieldException noSuchFieldException) {
            }
         }
         Bukkit.getServicesManager().register(Metrics.class, this, plugin, ServicePriority.Normal);
         if (!bl) {
            this.startSubmitting();
         }
      }
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public void addCustomChart(Metrics$CustomChart recovered_52a2a46f43) {
      if (recovered_52a2a46f43 == null) {
         throw new IllegalArgumentException("Chart cannot be null!");
      }
      this.charts.add(recovered_52a2a46f43);
   }

   private void startSubmitting() {
      Runnable runnable = ((java.lang.Runnable) (() -> {
            if (!this.plugin.isEnabled()) {
               this.scheduler.shutdown();
               return;
         }
            Bukkit.getScheduler().runTask(this.plugin, ((java.lang.Runnable) (this::submitData)));
      }));
      long l = (long)(60000.0 * (3.0 + Math.random() * 3.0));
      long l2 = (long)(60000.0 * (Math.random() * 30.0));
      this.scheduler.schedule(runnable, l, TimeUnit.MILLISECONDS);
      this.scheduler.scheduleAtFixedRate(runnable, l + l2, 1800000L, TimeUnit.MILLISECONDS);
   }

   public JsonObject getPluginData() {
      long l2 = (a ^ 0x3A4D67D5A9BDL) ^ 0x2AD0E0B15EA0L;
      JsonObject jsonObject = new JsonObject();
      String string = this.plugin.getDescription().getName();
      String string2 = this.plugin.getDescription().getVersion();
      jsonObject.addProperty("pluginName", string);
      jsonObject.addProperty("id", (Number)this.pluginId);
      jsonObject.addProperty("pluginVersion", string2);
      JsonArray jsonArray = new JsonArray();
      for (Metrics$CustomChart recovered_52a2a46f43 : ((java.lang.Iterable<Metrics$CustomChart>) (java.lang.Iterable<?>) this.charts)) {
         java.lang.Long objectArrayArg0 = null;

         objectArrayArg0 = l2;

         JsonObject jsonObject2 = Metrics$CustomChart.access$getRequestJsonObject(objectArrayArg0, recovered_52a2a46f43);
         if (jsonObject2 == null) continue;
         jsonArray.add((JsonElement)jsonObject2);
      }
      jsonObject.add("customCharts", (JsonElement)jsonArray);
      return jsonObject;
   }

   private JsonObject getServerData() {
      int n;
      try {
         Method method = Class.forName("org.bukkit.Server").getMethod("getOnlinePlayers", new Class[0]);
         n = method.getReturnType().equals(Collection.class) ? ((Collection)method.invoke((Object)Bukkit.getServer(), new Object[0])).size() : ((Player[])method.invoke((Object)Bukkit.getServer(), new Object[0])).length;
      }
      catch (Exception exception) {
         n = Bukkit.getOnlinePlayers().size();
      }
      int n2 = Bukkit.getOnlineMode() ? 1 : 0;
      String string = Bukkit.getVersion();
      String string2 = Bukkit.getName();
      String string3 = System.getProperty("java.version");
      String string4 = System.getProperty("os.name");
      String string5 = System.getProperty("os.arch");
      String string6 = System.getProperty("os.version");
      int n3 = Runtime.getRuntime().availableProcessors();
      JsonObject jsonObject = new JsonObject();
      jsonObject.addProperty("serverUUID", serverUUID);
      jsonObject.addProperty("playerAmount", (Number)n);
      jsonObject.addProperty("onlineMode", (Number)n2);
      jsonObject.addProperty("bukkitVersion", string);
      jsonObject.addProperty("bukkitName", string2);
      jsonObject.addProperty("javaVersion", string3);
      jsonObject.addProperty("osName", string4);
      jsonObject.addProperty("osArch", string5);
      jsonObject.addProperty("osVersion", string6);
      jsonObject.addProperty("coreCount", (Number)n3);
      return jsonObject;
   }

   private void submitData() {
      JsonObject jsonObject = this.getServerData();
      JsonArray jsonArray = new JsonArray();
      for (Class clazz : Bukkit.getServicesManager().getKnownServices()) {
         try {
            clazz.getField(RuntimeSymbolResolver.c(clazz, "B_STATS_VERSION"));
            for (RegisteredServiceProvider registeredServiceProvider : ((java.lang.Iterable<RegisteredServiceProvider>) (java.lang.Iterable<?>) Bukkit.getServicesManager().getRegistrations(clazz))) {
               try {
                  Class[] classArray = new Class[]{};
                  Class clazz3 = registeredServiceProvider.getService();
                  Object object = clazz3.getMethod(RuntimeSymbolResolver.b("getPluginData", clazz3, classArray), classArray).invoke(registeredServiceProvider.getProvider(), new Object[0]);
                  if (object instanceof JsonObject) {
                     jsonArray.add((JsonElement)((JsonObject)object));
                     continue;
                  }
                  try {
                     Class<?> clazz4 = Class.forName("org.json.simple.JSONObject");
                     if (!object.getClass().isAssignableFrom(clazz4)) continue;
                     Method method = clazz4.getDeclaredMethod("toJSONString", new Class[0]);
                     method.setAccessible(true);
                     String string = (String)method.invoke(object, new Object[0]);
                     JsonObject jsonObject2 = new JsonParser().parse(string).getAsJsonObject();
                     jsonArray.add((JsonElement)jsonObject2);
                  }
                  catch (ClassNotFoundException classNotFoundException) {
                     if (!logFailedRequests) continue;
                     this.plugin.getLogger().log(Level.SEVERE, "Encountered unexpected exception", classNotFoundException);
                  }
               }
               catch (IllegalAccessException | NoSuchMethodException | NullPointerException | InvocationTargetException exception) {}
            }
         }
         catch (NoSuchFieldException noSuchFieldException) {
         }
      }
      jsonObject.add("plugins", (JsonElement)jsonArray);
      new Thread(((java.lang.Runnable) (() -> {
            try {
               Metrics.sendData(this.plugin, jsonObject);
         }
            catch (Exception exception) {
               if (logFailedRequests) {
                  this.plugin.getLogger().log(Level.WARNING, "Could not submit plugin stats of " + this.plugin.getName(), exception);
            }
         }
      }))).start();
   }

   /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
   private static void sendData(Plugin plugin, JsonObject jsonObject) throws java.io.IOException, java.lang.IllegalAccessException, java.net.MalformedURLException, java.net.ProtocolException {
      Object object;
      {
         boolean skipResourceClose1 = false;
         {
            Object object2;
            HttpsURLConnection httpsURLConnection;
            {
               boolean skipResourceClose = false;
               {
                  if (jsonObject == null) {
                     throw new IllegalArgumentException("Data cannot be null!");
                  }
                  if (Bukkit.isPrimaryThread()) {
                     throw new IllegalAccessException("This method must not be called from the main thread!");
                  }
                  if (logSentData) {
                     plugin.getLogger().info("Sending data to bStats: " + jsonObject);
                  }
                  httpsURLConnection = (HttpsURLConnection)new URL(URL).openConnection();
                  byte[] byArray = Metrics.compress(jsonObject.toString());
                  httpsURLConnection.setRequestMethod("POST");
                  httpsURLConnection.addRequestProperty("Accept", "application/json");
                  httpsURLConnection.addRequestProperty("Connection", "close");
                  httpsURLConnection.addRequestProperty("Content-Encoding", "gzip");
                  httpsURLConnection.addRequestProperty("Content-Length", String.valueOf(byArray.length));
                  httpsURLConnection.setRequestProperty("Content-Type", "application/json");
                  httpsURLConnection.setRequestProperty("User-Agent", "MC-Server/1");
                  httpsURLConnection.setDoOutput(true);
                  object = new DataOutputStream(httpsURLConnection.getOutputStream());
                  object2 = null;
                  try {
                     ((FilterOutputStream)object).write(byArray);
                     if (object == null) {
                        skipResourceClose = true;
                     }
                  }
                  catch (Throwable throwable) {
                     try {
                        object2 = throwable;
                        throw throwable;
                     }
                     catch (Throwable throwable2) {
                        if (object == null) throw throwable2;
                        if (object2 == null) {
                           ((FilterOutputStream)object).close();
                           throw throwable2;
                        }
                        try {
                           ((FilterOutputStream)object).close();
                           throw throwable2;
                        }
                        catch (Throwable throwable3) {
                           ((Throwable)object2).addSuppressed(throwable3);
                           throw throwable2;
                        }
                     }
                  }
                  if (!skipResourceClose) {
                     ((FilterOutputStream)object).close();
                  }
               }
            }
            object = new StringBuilder();
            object2 = new BufferedReader(new InputStreamReader(httpsURLConnection.getInputStream()));
            Throwable throwable = null;
            try {
               String string;
               while ((string = ((BufferedReader)object2).readLine()) != null) {
                  ((StringBuilder)object).append(string);
               }
               if (object2 == null) {
                  skipResourceClose1 = true;
               }
            }
            catch (Throwable throwable4) {
               try {
                  throwable = throwable4;
                  throw throwable4;
               }
               catch (Throwable throwable5) {
                  if (object2 == null) throw throwable5;
                  if (throwable == null) {
                     ((BufferedReader)object2).close();
                     throw throwable5;
                  }
                  try {
                     ((BufferedReader)object2).close();
                     throw throwable5;
                  }
                  catch (Throwable throwable6) {
                     throwable.addSuppressed(throwable6);
                     throw throwable5;
                  }
               }
            }
            if (!skipResourceClose1) {
               ((BufferedReader)object2).close();
            }
         }
      }
      if (!logResponseStatusText) return;
      plugin.getLogger().info("Sent data to bStats and received response: " + object);
   }

   /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
   private static byte[] compress(String string) throws java.io.IOException {
      if (string == null) {
         return null;
      }
      ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
      GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
      Throwable throwable = null;
      try {
         gZIPOutputStream.write(string.getBytes(StandardCharsets.UTF_8));
         if (gZIPOutputStream == null) return byteArrayOutputStream.toByteArray();
      }
      catch (Throwable throwable2) {
         try {
            throwable = throwable2;
            throw throwable2;
         }
         catch (Throwable throwable3) {
            if (gZIPOutputStream == null) throw throwable3;
            if (throwable != null) {
               try {
                  gZIPOutputStream.close();
                  throw throwable3;
               }
               catch (Throwable throwable4) {
                  throwable.addSuppressed(throwable4);
               }
               throw throwable3;
            }

            gZIPOutputStream.close();

            throw throwable3;
         }
      }
      gZIPOutputStream.close();
      return byteArrayOutputStream.toByteArray();
   }

   static boolean access$100() {
      return logFailedRequests;
   }

   static {
      a = PermutedKeyState.createTransform(-8635823821643631774L, 2855849887136437703L, MethodHandles.lookup().lookupClass()).advanceAndExtract(107031054967098L);
      if (System.getProperty("bstats.relocatecheck") == null || !System.getProperty("bstats.relocatecheck").equals("false")) {
         String string = new String(new byte[]{111, 114, 103, 46, 98, 115, 116, 97, 116, 115, 46, 98, 117, 107, 107, 105, 116});
         String string2 = new String(new byte[]{121, 111, 117, 114, 46, 112, 97, 99, 107, 97, 103, 101});
         if (Metrics.class.getPackage().getName().equals(string) || Metrics.class.getPackage().getName().equals(string2)) {
            throw new IllegalStateException("bStats Metrics class has not been relocated correctly!");
         }
      }
   }

   private static Throwable a(Throwable throwable) {
      return throwable;
   }
}
