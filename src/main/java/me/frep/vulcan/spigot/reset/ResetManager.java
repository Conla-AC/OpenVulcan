package me.frep.vulcan.spigot.reset;

import ac.vulcan.anticheat.Scheduler;
import ac.vulcan.anticheat.ScheduledTaskHandle;
import me.frep.vulcan.api.event.VulcanViolationResetEvent;
import me.frep.vulcan.spigot.util.ServerUtil;
import me.frep.vulcan.spigot.SchedulerUtil;
import me.frep.vulcan.spigot.Vulcan;
import me.frep.vulcan.spigot.config.Config;
import org.bukkit.Bukkit;

public class ResetManager implements Runnable {
   private static ScheduledTaskHandle task;
   static final boolean Vulcan_Z = !ResetManager.class.desiredAssertionStatus();
   private static boolean Vulcan_N = false;
   private static final long a = 16901851584413L;

   public static void reset(long var0) { if (!(Config.VIOLATION_RESET)) { return; }

      if (Config.ENABLE_API) {
         VulcanViolationResetEvent vulcanViolationResetEvent = new VulcanViolationResetEvent();

         if (ServerUtil.isHigherThan1_13()) {
            SchedulerUtil.runTask((Runnable)(((java.lang.Runnable) (() -> Bukkit.getPluginManager().callEvent(vulcanViolationResetEvent)))));
         } else {
            Bukkit.getPluginManager().callEvent(vulcanViolationResetEvent);
         }

         if (vulcanViolationResetEvent.isCancelled()) {
            return;
         }
      }

      Vulcan.INSTANCE.getPlayerDataManager().getAllData().parallelStream().forEach(((java.util.function.Consumer<me.frep.vulcan.spigot.data.PlayerData>) (var0x -> {
            var0x.setTotalViolations((Integer)0);

            var0x.setCombatViolations((Integer)0);

            var0x.setMovementViolations((Integer)0);

            var0x.setPlayerViolations((Integer)0);

            var0x.setAutoClickerViolations((Integer)0);

            var0x.setScaffoldViolations((Integer)0);

            var0x.setTimerViolations((Integer)0);

            var0x.getChecks().forEach(((java.util.function.Consumer<me.frep.vulcan.spigot.check.AbstractCheck>) (var0xx -> {
               var0xx.setVl(0);

               var0xx.resetBuffer();
         })));
      })));
      if (Config.VIOLATION_RESET_MESSAGE_ENABLED) {
         Vulcan.INSTANCE.getAlertManager().sendMessage(Config.VIOLATION_RESET_MESSAGE);
      }
   }

   public void start(long var1) {
      assert task == null : "ResetProcessor has already been started!";

      int var10 = Config.getInt("violation-reset.interval-in-minutes");
      Scheduler scheduler = Vulcan.getScheduler();
      long var14 = var10 * 1200L;

      final java.lang.Long var10005Arg2 = var10 * 1200L;
      java.lang.Long var10005Arg1 = var14;

      task = scheduler.method_8ca7858d06ac((Runnable)((java.lang.Object) this), var10005Arg1, var10005Arg2);
   }

   public void stop(long var1) { if (task == null) { return; }

      task.method_8e002d680cab();
      task = null;
   }

   @Override
   public void run() {
      long var3 = 0x76A81F795368L;

      reset((Long)var3);
   }

   public static void setResetManagerControlState(boolean var0) {
      Vulcan_N = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_4c86d27349a6(boolean var0) {
      setResetManagerControlState(var0);
   }

   public static boolean getResetManagerControlState() {
      return Vulcan_N;
   }

   // Legacy entry retained for reflective and external callers.
   public static boolean method_cd6366838753() {
      return getResetManagerControlState();
   }

   public static boolean method_3089d6bd2bff() {
      return true;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
