package ac.vulcan.anticheat;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.Plugin;

public class BukkitScheduler implements Scheduler {
   final Plugin Vulcan_x;
   private static String Vulcan_V;

   public BukkitScheduler(Plugin plugin2) {
      this.Vulcan_x = plugin2;
   }

   @Override
   public boolean method_d10541bb2803() {
      return Bukkit.getServer().isPrimaryThread();
   }

   @Override
   public boolean method_359cd34487c1(Entity entity2) {
      return Bukkit.getServer().isPrimaryThread();
   }

   @Override
   public boolean method_d102965fe2c4(Location location) {
      return Bukkit.getServer().isPrimaryThread();
   }

   @Override
   public ScheduledTaskHandle method_c236a1261878(Runnable runnable) {
      return new BukkitTaskHandle(Bukkit.getScheduler().runTask(this.Vulcan_x, runnable));
   }

   @Override
   public ScheduledTaskHandle method_5fa80fdc1e9d(long var1, Runnable runnable2, long var4) {
      return new BukkitTaskHandle(Bukkit.getScheduler().runTaskLater(this.Vulcan_x, runnable2, var4));
   }

   @Override
   public ScheduledTaskHandle method_c0606950611b(long var1, Runnable runnable3, long var4, long var6) {
      return new BukkitTaskHandle(Bukkit.getScheduler().runTaskTimer(this.Vulcan_x, runnable3, var4, var6));
   }

   @Override
   public ScheduledTaskHandle method_0bdd085d56f6(Runnable runnable4) {
      return new BukkitTaskHandle(Bukkit.getScheduler().runTaskAsynchronously(this.Vulcan_x, runnable4));
   }

   @Override
   public ScheduledTaskHandle method_baeb90de4219(long var1, Runnable runnable5, long var4) {
      return new BukkitTaskHandle(Bukkit.getScheduler().runTaskLaterAsynchronously(this.Vulcan_x, runnable5, var4));
   }

   @Override
   public ScheduledTaskHandle method_8ca7858d06ac(Runnable runnable6, long var2, long var4) {
      return new BukkitTaskHandle(Bukkit.getScheduler().runTaskTimerAsynchronously(this.Vulcan_x, runnable6, var2, var4));
   }

   @Override
   public ScheduledTaskHandle method_4cfb6fd45c9c(Plugin plugin2, Runnable runnable7) {
      return new BukkitTaskHandle(Bukkit.getScheduler().runTask(plugin2, runnable7));
   }

   @Override
   public ScheduledTaskHandle method_29691bb4deab(Plugin plugin2, Runnable runnable8, long var3, long var5) {
      return new BukkitTaskHandle(Bukkit.getScheduler().runTaskLater(plugin2, runnable8, var3));
   }

   @Override
   public ScheduledTaskHandle method_1d97313b9973(long var1, Plugin plugin2, Runnable runnable9, long var5, long var7) {
      return new BukkitTaskHandle(Bukkit.getScheduler().runTaskTimer(plugin2, runnable9, var5, var7));
   }

   @Override
   public ScheduledTaskHandle method_28ba381d025f(Plugin plugin2, Runnable runnable10) {
      return new BukkitTaskHandle(Bukkit.getScheduler().runTaskAsynchronously(plugin2, runnable10));
   }

   @Override
   public ScheduledTaskHandle method_f3b2a997a90b(long var1, Plugin plugin2, Runnable runnable11, long var5) {
      return new BukkitTaskHandle(Bukkit.getScheduler().runTaskLaterAsynchronously(plugin2, runnable11, var5));
   }

   @Override
   public ScheduledTaskHandle method_e295a36d9a7b(Plugin plugin2, long var2, Runnable runnable12, long var5, long var7) {
      return new BukkitTaskHandle(Bukkit.getScheduler().runTaskTimerAsynchronously(plugin2, runnable12, var5, var7));
   }

   @Override
   public void method_59667dda3802(Runnable runnable13) {
      Bukkit.getScheduler().scheduleSyncDelayedTask(this.Vulcan_x, runnable13);
   }

   @Override
   public void method_ff4c3e1d5f91() {
      Bukkit.getScheduler().cancelTasks(this.Vulcan_x);
   }

   @Override
   public void method_95ae6bbf2482(Plugin plugin2) {
      Bukkit.getScheduler().cancelTasks(plugin2);
   }

   public static void setBukkitSchedulerControlState(String var0) {
      Vulcan_V = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_1b68f4ea2e37(String var0) {
      setBukkitSchedulerControlState(var0);
   }

   public static String getBukkitSchedulerControlState() {
      return Vulcan_V;
   }

   // Legacy entry retained for reflective and external callers.
   public static String method_4a044627f7d8() {
      return getBukkitSchedulerControlState();
   }
}
