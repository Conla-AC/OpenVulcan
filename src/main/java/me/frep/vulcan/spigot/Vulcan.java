package me.frep.vulcan.spigot;

import ac.vulcan.anticheat.Scheduler;
import ac.vulcan.anticheat.UniversalScheduler;
import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.event.PacketListenerPriority;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.logging.Level;
import java.util.logging.Logger;
import me.frep.vulcan.api.VulcanAPI$Factory;
import me.frep.vulcan.spigot.api.VulcanSpigotAPI;
import me.frep.vulcan.spigot.reset.ResetManager;
import me.frep.vulcan.spigot.bukkit.Metrics;
import me.frep.vulcan.spigot.check.manager.CheckManager;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.PlayerLoginHandler;
import me.frep.vulcan.spigot.alert.AlertManager;
import me.frep.vulcan.spigot.packet.processor.ReceivingPacketProcessor;
import me.frep.vulcan.spigot.packet.processor.SendingPacketProcessor;
import me.frep.vulcan.spigot.data.manager.PlayerDataManager;
import me.frep.vulcan.spigot.tick.TickManager;
import me.frep.vulcan.spigot.punishment.PunishmentManager;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginManager;
import me.frep.vulcan.spigot.command.impl.AlertsCommand;
import me.frep.vulcan.spigot.command.impl.JDayCommand;
import me.frep.vulcan.spigot.command.impl.LogsCommand;
import me.frep.vulcan.spigot.command.impl.PunishLogs;
import me.frep.vulcan.spigot.command.impl.VulcanCommand;
import me.frep.vulcan.spigot.command.tab.VulcanTabCompleter;
import me.frep.vulcan.spigot.config.Stats;
import me.frep.vulcan.spigot.event.EventProcessor;
import me.frep.vulcan.spigot.event.EventProcessor1_11;
import me.frep.vulcan.spigot.event.EventProcessor1_13;
import me.frep.vulcan.spigot.hook.mcmmo.McMMOHook;
import me.frep.vulcan.spigot.hook.mythicmobs.MythicMobsHook;
import me.frep.vulcan.spigot.hook.placeholderapi.PlaceholderAPIExtension;
import me.frep.vulcan.spigot.listener.PlayerListener;
import me.frep.vulcan.spigot.util.CacheUtil;
import me.frep.vulcan.spigot.util.ServerUtil;

public enum Vulcan {
   INSTANCE;

   private VulcanPlugin plugin;
   private long startTime;
   private final String spigot = "1937262";
   private final String nonce = "9379992";
   private final String resource = "83626";
   private final Logger logger = Bukkit.getLogger();
   private boolean floodgate1;
   private boolean floodgate2;
   private boolean placeHolderAPI;
   private boolean mcMMO;
   private boolean crackShot;
   private boolean libsDisguises;
   private boolean mythicMobs;
   private boolean gSit;
   private boolean brewery;
   private boolean mythicMobsLatest;
   private boolean Vulcan_L;
   private boolean Vulcan_t;
   private final Map<Integer, Integer> fishingRodPulledBoats = new HashMap<>();
   private final TickManager tickManager = new TickManager();
   private final ResetManager resetManager = new ResetManager();
   private final PluginManager pluginManager = Bukkit.getServer().getPluginManager();
   private final ReceivingPacketProcessor receivingPacketProcessor = new ReceivingPacketProcessor();
   private final SendingPacketProcessor sendingPacketProcessor = new SendingPacketProcessor();
   private final PlayerLoginHandler unresolvedManager = new PlayerLoginHandler();
   private final PlayerDataManager playerDataManager = new PlayerDataManager();
   private final AlertManager alertManager = new AlertManager();
   private final PunishmentManager punishmentManager = new PunishmentManager();
   private final ExecutorService judgementExecutor = Executors.newSingleThreadExecutor();
   private final ExecutorService alertExecutor = Executors.newSingleThreadExecutor();
   private final ExecutorService logExecutor = Executors.newSingleThreadExecutor();
   private final ExecutorService Vulcan_p = Executors.newSingleThreadExecutor();
   private static Scheduler Vulcan_N;
   private final Map<java.util.UUID, String> Vulcan_D = new HashMap<>();
   private int Vulcan_e = 0;
   private int Vulcan_g = 0;
   private int Vulcan_H = 0;
   private static final Vulcan[] Vulcan_f = new Vulcan[]{INSTANCE};
   static final boolean Vulcan_A = !Vulcan.class.desiredAssertionStatus();
   private static int[] Vulcan_W = null;
   private static final long a = 86529758853361L;
   private static final String[] b = new String[]{
      "vulcan",
      "LibsDisguises",
      "Crackshot",
      "mcMMO",
      "true",
      "Registered mcMMO listener!",
      "PlaceholderAPI found. Enabling hook!",
      " detected!",
      "vulcan",
      "com.viaversion.handlePingsAsInvAcknowledgements",
      "Registered MythicMobs listener!",
      "INSTANCE",
      "logs",
      "MythicMobs",
      "PlaceholderAPI",
      "punishlogs",
      "BStats enabled!",
      "vulcan:bungee",
      "GrimAC",
      "Floodgate 1.0 found. Enabling hook!",
      "Brewery found. Enabling hook!",
      "MythicMobs found. Enabling hook!",
      "floodgate-bukkit",
      "floodgate",
      "Floodgate 2.0 found. Enabling hook!",
      "LibsDisguises found. Enabling hook!",
      "[Vulcan] ",
      "alerts",
      "jday",
      "MythicMobs",
      "Brewery",
      "Error while shutting down Vulcan.",
      "Error while starting Vulcan!",
      "GSitPro",
      "Starting Vulcan... Server Version: ",
      "GSit",
      "mcMMO found. Enabling hook!"
   };

   public void enable(VulcanPlugin vulcanPlugin) {
      long var4 = 0x141BD9154AD4L;
      long var6 = 0x24199D5F0B0EL;
      long var8 = 0x788263526D0L;
      long var10 = 0x5E5121ADE995L;
      long var12 = 0x5127FF749953L;
      long var14 = 0x614356868E58L;

      this.plugin = vulcanPlugin;
      assert vulcanPlugin != null : "Error while starting Vulcan!";

      this.Vulcan_L = ServerUtil.isFoliaServer();

      Vulcan_N = UniversalScheduler.method_042be8d38825((Plugin)vulcanPlugin);
      this.getPlugin().saveDefaultConfig();

      Config.initialize((Long)var12);

      Config.updateConfig((Long)var8);

      Stats.initialize((Long)var14);

      CheckManager.setup((Long)var4);

      this.tickManager.start((Long)var10);

      this.resetManager.start((Long)var6);
      StringBuilder stringBuilder = new StringBuilder();

      stringBuilder = stringBuilder.append("Starting Vulcan... Server Version: ");

      this.log(stringBuilder.append(ServerUtil.getServerVersion().getReleaseName()).append(" detected!").toString());
      PacketEvents.getAPI().getEventManager().registerListener(new VulcanPacketListener(), PacketListenerPriority.HIGHEST);

      if (this.pluginManager.getPlugin("GrimAC") != null) {
         this.Vulcan_t = true;
      }

      if (this.pluginManager.getPlugin("floodgate-bukkit") != null) {
         this.floodgate1 = true;
         this.log("Floodgate 1.0 found. Enabling hook!");
      }

      if (this.pluginManager.getPlugin("floodgate") != null) {
         this.floodgate2 = true;
         this.log("Floodgate 2.0 found. Enabling hook!");
      }

      if (this.pluginManager.getPlugin("mcMMO") != null) {
         this.mcMMO = true;
         this.log("mcMMO found. Enabling hook!");
      }

      if (this.pluginManager.getPlugin("Crackshot") != null) {
         this.crackShot = true;
      }

      if (this.pluginManager.getPlugin("LibsDisguises") != null) {
         this.libsDisguises = true;
         this.log("LibsDisguises found. Enabling hook!");
      }

      if (this.pluginManager.getPlugin("MythicMobs") != null) {
         PluginManager pluginManager2 = Bukkit.getPluginManager();

         Plugin plugin2 = pluginManager2.getPlugin("MythicMobs");
         this.mythicMobsLatest = plugin2.getDescription().getVersion().startsWith("5");
         this.mythicMobs = true;
         this.log("MythicMobs found. Enabling hook!");
      }

      if (this.pluginManager.getPlugin("GSit") == null && this.pluginManager.getPlugin("GSitPro") != null) {
      }

      if (this.pluginManager.getPlugin("Brewery") != null) {
         this.brewery = true;
         this.log("Brewery found. Enabling hook!");
      }

      VulcanAPI$Factory.setApi(new VulcanSpigotAPI());
      VulcanPlugin plugin3 = this.getPlugin();

      plugin3.getCommand("punishlogs").setExecutor(new PunishLogs());
      this.getPlugin().getCommand("alerts").setExecutor(new AlertsCommand());
      this.getPlugin().getCommand("vulcan").setExecutor(new VulcanCommand());
      this.getPlugin().getCommand("vulcan").setTabCompleter(new VulcanTabCompleter());
      this.getPlugin().getCommand("jday").setExecutor(new JDayCommand());
      this.getPlugin().getCommand("logs").setExecutor(new LogsCommand());
      this.getPlugin().getServer().getMessenger().registerOutgoingPluginChannel(vulcanPlugin, "vulcan:bungee");
      if (Config.BSTATS
         && ServerUtil.isHigherThan1_7()) {
         new Metrics(vulcanPlugin, 10297);

         this.log("BStats enabled!");
      }

      this.startTime = System.currentTimeMillis();
      this.pluginManager.registerEvents(new PlayerListener(), vulcanPlugin);
      this.pluginManager.registerEvents(new EventProcessor(), vulcanPlugin);
      if (this.mcMMO && Config.HOOK_MCMMO) {
         this.pluginManager.registerEvents(new McMMOHook(), vulcanPlugin);
         this.log("Registered mcMMO listener!");
      }

      if (this.mythicMobs && Config.HOOK_MYTHICMOBS) {
         this.pluginManager.registerEvents(new MythicMobsHook(), vulcanPlugin);
         this.log("Registered MythicMobs listener!");
      }

      if (this.gSit && Config.HOOK_GSIT) {
      }

      if (ServerUtil.isHigherThan1_11()) {
         Bukkit.getPluginManager().registerEvents(new EventProcessor1_11(), vulcanPlugin);
      }

      if (ServerUtil.isHigherThan1_13()) {
         Bukkit.getPluginManager().registerEvents(new EventProcessor1_13(), vulcanPlugin);
      }

      System.setProperty("com.viaversion.handlePingsAsInvAcknowledgements", "true");
      if (this.getPluginManager().getPlugin("PlaceholderAPI") == null) { return; }

      this.placeHolderAPI = true;
      new PlaceholderAPIExtension().register();
      this.log("PlaceholderAPI found. Enabling hook!");
   }

   public void disable(VulcanPlugin vulcanPlugin) {
      long var4 = 0x4A5196B4D43FL;
      long var6 = 0x7C1158400577L;

      this.plugin = vulcanPlugin;
      assert vulcanPlugin != null : "Error while shutting down Vulcan.";

      this.tickManager.stop((Long)var6);

      this.resetManager.stop((Long)var4);
      this.judgementExecutor.shutdownNow();
      this.logExecutor.shutdownNow();
      this.alertExecutor.shutdownNow();

      Vulcan_N.method_95ae6bbf2482((Plugin)vulcanPlugin);
   }

   public void method_083739154880() {
      long var3 = 0x788263526D0L;
      long unusedKey = 0x1CDD11463835L;
      long var7 = 0x42A18EC3F764L;
      long unusedKey2 = 0x121C46204E34L;

      Config.reload((Long)var7);

      Config.updateConfig((Long)var3);

      CacheUtil.resetConfigValues((Long)unusedKey2);

      CacheUtil.updateCheckValues((Long)unusedKey);
      INSTANCE.getPlugin().reloadConfig();
   }

   public void log(String var1) {
      Bukkit.getLogger().log(Level.INFO, "[Vulcan] " + var1);
   }

   public long getStartTime() {
      return this.startTime;
   }

   public String getSpigot() {
      return this.spigot;
   }

   public String getNonce() {
      return this.nonce;
   }

   public String getResource() {
      return this.resource;
   }

   public Logger getLogger() {
      return this.logger;
   }

   public boolean isFloodgate1() {
      return this.floodgate1;
   }

   public boolean isFloodgate2() {
      return this.floodgate2;
   }

   public boolean isPlaceHolderAPI() {
      return this.placeHolderAPI;
   }

   public boolean isMcMMO() {
      return this.mcMMO;
   }

   public boolean isCrackShot() {
      return this.crackShot;
   }

   public boolean isLibsDisguises() {
      return this.libsDisguises;
   }

   public boolean isMythicMobs() {
      return this.mythicMobs;
   }

   public boolean isGSit() {
      return this.gSit;
   }

   public boolean isBrewery() {
      return this.brewery;
   }

   public boolean isMythicMobsLatest() {
      return this.mythicMobsLatest;
   }

   public boolean method_4e4356ff6d51() {
      return this.Vulcan_L;
   }

   public boolean method_fbec83c88d67() {
      return this.Vulcan_t;
   }

   public Map<Integer, Integer> getFishingRodPulledBoats() {
      return this.fishingRodPulledBoats;
   }

   public TickManager getTickManager() {
      return this.tickManager;
   }

   public ResetManager getResetManager() {
      return this.resetManager;
   }

   public PluginManager getPluginManager() {
      return this.pluginManager;
   }

   public ReceivingPacketProcessor getReceivingPacketProcessor() {
      return this.receivingPacketProcessor;
   }

   public SendingPacketProcessor getSendingPacketProcessor() {
      return this.sendingPacketProcessor;
   }

   public PlayerLoginHandler getUnresolvedManager() {
      return this.unresolvedManager;
   }

   public PlayerDataManager getPlayerDataManager() {
      return this.playerDataManager;
   }

   public AlertManager getAlertManager() {
      return this.alertManager;
   }

   public PunishmentManager getPunishmentManager() {
      return this.punishmentManager;
   }

   public ExecutorService getJudgementExecutor() {
      return this.judgementExecutor;
   }

   public ExecutorService getAlertExecutor() {
      return this.alertExecutor;
   }

   public ExecutorService getLogExecutor() {
      return this.logExecutor;
   }

   public ExecutorService method_046ceea8e372() {
      return this.Vulcan_p;
   }

   public Map<java.util.UUID, String> method_e7847aa0a26f() {
      return this.Vulcan_D;
   }

   public VulcanPlugin getPlugin() {
      return this.plugin;
   }

   public void setFloodgate1(boolean floodgate12) {
      this.floodgate1 = floodgate12;
   }

   public void setFloodgate2(boolean floodgate22) {
      this.floodgate2 = floodgate22;
   }

   public void setPlaceHolderAPI(boolean placeHolderAPI2) {
      this.placeHolderAPI = placeHolderAPI2;
   }

   public void setMcMMO(boolean mcMMO2) {
      this.mcMMO = mcMMO2;
   }

   public void setCrackShot(boolean crackShot2) {
      this.crackShot = crackShot2;
   }

   public void setLibsDisguises(boolean libsDisguises2) {
      this.libsDisguises = libsDisguises2;
   }

   public void setMythicMobs(boolean mythicMobs2) {
      this.mythicMobs = mythicMobs2;
   }

   public void setGSit(boolean gSit2) {
      this.gSit = gSit2;
   }

   public void setBrewery(boolean brewery2) {
      this.brewery = brewery2;
   }

   public void setMythicMobsLatest(boolean mythicMobsLatest2) {
      this.mythicMobsLatest = mythicMobsLatest2;
   }

   public void method_d21894cefe34(boolean var1) {
      this.Vulcan_L = var1;
   }

   public void method_e0bcc77832a2(boolean var1) {
      this.Vulcan_t = var1;
   }

   public static Scheduler getScheduler() {
      return Vulcan_N;
   }

   public int method_3d9dcf001abc() {
      return this.Vulcan_e;
   }

   public int method_b9575bbeb4d0() {
      return this.Vulcan_g;
   }

   public int method_f68414393973() {
      return this.Vulcan_H;
   }

   public void method_a650e8c3bb6a(int var1) {
      this.Vulcan_e = var1;
   }

   public void method_32d2deee298c(int var1) {
      this.Vulcan_g = var1;
   }

   public void method_70ae2d1514ac(int var1) {
      this.Vulcan_H = var1;
   }

   public static void setVulcanControlState(int[] intArray) {
      Vulcan_W = intArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_633c4ef5e040(int[] intArray) {
      setVulcanControlState(intArray);
   }

   public static int[] getVulcanControlState() {
      return Vulcan_W;
   }

   // Legacy entry retained for reflective and external callers.
   public static int[] method_7a0d14c141d9() {
      return getVulcanControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
