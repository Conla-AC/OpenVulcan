package me.frep.vulcan.spigot.tick;

import ac.vulcan.anticheat.Scheduler;
import ac.vulcan.anticheat.ScheduledTaskHandle;
import me.frep.vulcan.spigot.jday.JDay;
import me.frep.vulcan.spigot.config.Stats;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.ConfirmationProcessor;
import me.frep.vulcan.spigot.Vulcan;
import me.frep.vulcan.spigot.config.Config;
import me.frep.vulcan.spigot.data.PlayerData;
import me.frep.vulcan.spigot.data.manager.PlayerDataManager;

public class TickManager implements Runnable {
   private int ticks = 0;
   private int Vulcan_N = 0;
   private static ScheduledTaskHandle task;
   private long Vulcan_u = Long.MAX_VALUE;
   private long Vulcan_X = Long.MAX_VALUE;
   private long Vulcan_O = Long.MAX_VALUE;
   static final boolean Vulcan_M = !TickManager.class.desiredAssertionStatus();
   private static String[] Vulcan_k = new String[]{null};
   private static final long a = 48927612644079L;

   public void start(long var1) {
      long var7 = var1;
      var7 = a ^ var7;
      long xorValue = var7 ^ 105080220501287L;
      getTickManagerControlState();
      assert task == null : "TickProcessor has already been started!";
      Scheduler scheduler = Vulcan.getScheduler();

      final java.lang.Long var10006Arg3 = 1L;
      java.lang.Long var10006Arg2 = 0L;

      java.lang.Long var10006Arg0 = xorValue;

      task = scheduler.method_c0606950611b(var10006Arg0, (Runnable)((java.lang.Object) this), var10006Arg2, var10006Arg3);
   }

   public void stop(long var1) {
      getTickManagerControlState();
      if (task == null) { return; }

      task.method_8e002d680cab();
      task = null;
   }

   @Override
   public void run() {
      long var3 = 0x355023D13BE2L;
      long var10001 = 0x56FC780C3B8L;
      int var5 = (int)((0x56FC780C3B8L) >>> 32);
      int var6 = (int)(var10001 << 32 >>> 32);
      getTickManagerControlState();
      this.ticks++;
      PlayerDataManager playerDataManager = Vulcan.INSTANCE.getPlayerDataManager();

      for (PlayerData playerData : ((java.lang.Iterable<PlayerData>) (java.lang.Iterable<?>) playerDataManager.getAllData())) {
         ConfirmationProcessor confirmationProcessor = playerData.getConfirmationProcessor();
         java.lang.Long var10004Arg0 = null;
         final java.lang.Boolean var10004Arg1 = true;
         var10004Arg0 = var3;

         confirmationProcessor.sendConfirmation(var10004Arg0, var10004Arg1);
      }

      if (this.ticks % 200 == 0) {
         this.Vulcan_N = 0;
      }

      if (Config.PUNISHMENT_STATISTIC_BROADCAST && this.ticks % Config.PUNISHMENT_STATISTIC_BROADCAST_INTERVAL == 0) {
         Config.PUNISHMENT_STATISTIC_BROADCAST_MESSAGE.forEach(((java.util.function.Consumer<java.lang.String>) (var0 -> {
               ServerUtil.broadcast(var0.replaceAll("%amount%", Integer.toString(Stats.getPunishments())));
         })));
      }

      if (Config.RUN_JUDGEMENT_DAY_AT_INTERVAL && this.ticks % Config.JUDGEMENT_DAY_INTERVAL == 0) {
         JDay.executeBanWave();
      }

      if (Config.Vulcan_y4 && this.ticks % Config.Vulcan_yz == 0) {
         Vulcan.INSTANCE.method_70ae2d1514ac(0);
      }

      long currentTimeMillis2 = System.currentTimeMillis();
      this.Vulcan_X = currentTimeMillis2 - this.Vulcan_u;
      this.Vulcan_u = currentTimeMillis2;
      if ((!(this.ticks > 500) || (!(this.Vulcan_X > 90L) && !(this.Vulcan_X < 10L)))) { return; }

      this.Vulcan_N++;
      this.Vulcan_O = System.currentTimeMillis();
      if (!(Config.Vulcan_MC)) { return; }

      java.lang.Integer var17Arg0 = null;
      final java.lang.String var17Arg1 = "Potential lag spike detected! delay=" + this.Vulcan_X + " spikes=" + this.Vulcan_N;
      final java.lang.Integer var17Arg2 = var6;
      var17Arg0 = var5;

      ServerUtil.logError(var17Arg0, var17Arg1, var17Arg2);
   }

   public int getTicks() {
      return this.ticks;
   }

   public int method_63922237cd48() {
      return this.Vulcan_N;
   }

   public long method_845aef5172f8() {
      return this.Vulcan_u;
   }

   public long method_c402f5c43a56() {
      return this.Vulcan_X;
   }

   public long method_23be0e99c15b() {
      return this.Vulcan_O;
   }

   public static void setTickManagerControlState(String[] stringArray) {
      Vulcan_k = stringArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_c5fa9856636f(String[] stringArray) {
      setTickManagerControlState(stringArray);
   }

   public static String[] getTickManagerControlState() {
      return Vulcan_k;
   }

   // Legacy entry retained for reflective and external callers.
   public static String[] method_7aa955bd79c0() {
      return getTickManagerControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
