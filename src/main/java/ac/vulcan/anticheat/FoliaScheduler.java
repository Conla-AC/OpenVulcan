package ac.vulcan.anticheat;

import io.papermc.paper.threadedregions.scheduler.AsyncScheduler;
import io.papermc.paper.threadedregions.scheduler.GlobalRegionScheduler;
import io.papermc.paper.threadedregions.scheduler.RegionScheduler;
import java.lang.invoke.MethodHandles;
import java.util.concurrent.TimeUnit;
import me.frep.vulcan.spigot.PermutedKeyState;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.Plugin;

public class FoliaScheduler implements Scheduler {
   final Plugin Vulcan_E;
   private final RegionScheduler Vulcan_n = Bukkit.getServer().getRegionScheduler();
   private final GlobalRegionScheduler Vulcan_Q = Bukkit.getServer().getGlobalRegionScheduler();
   private final AsyncScheduler Vulcan_e;
   private static String Vulcan_O;
   private static final long a = PermutedKeyState.createTransform(8750280835526971064L, 3075723555440795992L, MethodHandles.lookup().lookupClass()).advanceAndExtract(222183906740954L);

   public FoliaScheduler(Plugin plugin2) {
      this.Vulcan_e = Bukkit.getServer().getAsyncScheduler();
      this.Vulcan_E = plugin2;
   }

   @Override
   public boolean method_d10541bb2803() {
      return Bukkit.getServer().isGlobalTickThread();
   }

   @Override
   public boolean method_7790f1e1264b() {
      return Bukkit.getServer().isPrimaryThread();
   }

   @Override
   public boolean method_359cd34487c1(Entity entity2) {
      return Bukkit.getServer().isOwnedByCurrentRegion(entity2);
   }

   @Override
   public boolean method_d102965fe2c4(Location location) {
      return Bukkit.getServer().isOwnedByCurrentRegion(location);
   }

   @Override
   public ScheduledTaskHandle method_c236a1261878(Runnable runnable) {
      Runnable runnable2 = runnable;
      return new FoliaTaskHandle(this.Vulcan_Q.run(this.Vulcan_E, ((java.util.function.Consumer<io.papermc.paper.threadedregions.scheduler.ScheduledTask>) (var1x -> runnable2.run()))));
   }

   @Override
   public ScheduledTaskHandle method_5fa80fdc1e9d(long var1, Runnable runnable3, long var4) {
      Runnable runnable4 = runnable3;

      if (var4 <= 0L) {
         return this.method_c236a1261878(runnable4);
      }

      return new FoliaTaskHandle(this.Vulcan_Q.runDelayed(this.Vulcan_E, ((java.util.function.Consumer<io.papermc.paper.threadedregions.scheduler.ScheduledTask>) (var1x -> runnable4.run())), var4));
   }

   @Override
   public ScheduledTaskHandle method_c0606950611b(long xorInput, Runnable runnable5, long var4, long var6) {
      Runnable runnable6 = runnable5;
      long var14 = var4;

      long xorValue = xorInput ^ 116586036830141L;

      final java.lang.Long var10004Arg1 = xorValue;
      java.lang.Long var10004Arg0 = var14;

      var14 = this.method_caa320aa7ade(var10004Arg0, var10004Arg1);
      return new FoliaTaskHandle(this.Vulcan_Q.runAtFixedRate(this.Vulcan_E, ((java.util.function.Consumer<io.papermc.paper.threadedregions.scheduler.ScheduledTask>) (var1x -> runnable6.run())), var14, var6));
   }

   @Override
   public ScheduledTaskHandle method_4cfb6fd45c9c(Plugin plugin2, Runnable runnable7) {
      Runnable runnable8 = runnable7;
      return new FoliaTaskHandle(this.Vulcan_Q.run(plugin2, ((java.util.function.Consumer<io.papermc.paper.threadedregions.scheduler.ScheduledTask>) (var1x -> runnable8.run()))));
   }

   @Override
   public ScheduledTaskHandle method_29691bb4deab(Plugin plugin2, Runnable runnable9, long var3, long var5) {
      Runnable runnable10 = runnable9;

      if (var3 <= 0L) {
         return this.method_4cfb6fd45c9c(plugin2, runnable10);
      }

      return new FoliaTaskHandle(this.Vulcan_Q.runDelayed(plugin2, ((java.util.function.Consumer<io.papermc.paper.threadedregions.scheduler.ScheduledTask>) (var1x -> runnable10.run())), var3));
   }

   @Override
   public ScheduledTaskHandle method_1d97313b9973(long xorInput2, Plugin plugin2, Runnable runnable11, long var5, long var7) {
      Runnable runnable12 = runnable11;
      long var13 = var5;

      long xorValue2 = xorInput2 ^ 124370708925955L;

      final java.lang.Long var10004Arg1_ = xorValue2;
      java.lang.Long var10004Arg0_ = var13;

      var13 = this.method_caa320aa7ade(var10004Arg0_, var10004Arg1_);
      return new FoliaTaskHandle(this.Vulcan_Q.runAtFixedRate(plugin2, ((java.util.function.Consumer<io.papermc.paper.threadedregions.scheduler.ScheduledTask>) (var1x -> runnable12.run())), var13, var7));
   }

   @Override
   public ScheduledTaskHandle method_c9b9a4f83ea1(Location location, Runnable runnable13) {
      Runnable runnable14 = runnable13;
      return new FoliaTaskHandle(this.Vulcan_n.run(this.Vulcan_E, location, ((java.util.function.Consumer<io.papermc.paper.threadedregions.scheduler.ScheduledTask>) (var1x -> runnable14.run()))));
   }

   @Override
   public ScheduledTaskHandle method_03f71d4aeba0(long var1, Location location, Runnable runnable15, long var5) {
      Runnable runnable16 = runnable15;

      if (var5 <= 0L) {
         return this.method_c236a1261878(runnable16);
      }

      return new FoliaTaskHandle(this.Vulcan_n.runDelayed(this.Vulcan_E, location, ((java.util.function.Consumer<io.papermc.paper.threadedregions.scheduler.ScheduledTask>) (var1x -> runnable16.run())), var5));
   }

   @Override
   public ScheduledTaskHandle method_145f1a8317b8(Location location, Runnable runnable17, long var3, long var5, long xorInput3) {
      Runnable runnable18 = runnable17;
      long var13 = var3;

      long xorValue3 = xorInput3 ^ 16947290892775L;

      final java.lang.Long var10004Arg1__ = xorValue3;
      java.lang.Long var10004Arg0__ = var13;

      var13 = this.method_caa320aa7ade(var10004Arg0__, var10004Arg1__);
      return new FoliaTaskHandle(this.Vulcan_n.runAtFixedRate(this.Vulcan_E, location, ((java.util.function.Consumer<io.papermc.paper.threadedregions.scheduler.ScheduledTask>) (var1x -> runnable18.run())), var13, var5));
   }

   @Override
   public ScheduledTaskHandle method_e8e261e0dfeb(Entity entity2, Runnable runnable19) {
      Runnable runnable20 = runnable19;
      return new FoliaTaskHandle(entity2.getScheduler().run(this.Vulcan_E, ((java.util.function.Consumer<io.papermc.paper.threadedregions.scheduler.ScheduledTask>) (var1x -> runnable20.run())), null));
   }

   @Override
   public ScheduledTaskHandle method_efaa550d009d(Entity entity2, long var2, Runnable runnable21, long var5) {
      Runnable runnable22 = runnable21;

      if (var5 <= 0L) {
         return this.method_e8e261e0dfeb(entity2, runnable22);
      }

      return new FoliaTaskHandle(entity2.getScheduler().runDelayed(this.Vulcan_E, ((java.util.function.Consumer<io.papermc.paper.threadedregions.scheduler.ScheduledTask>) (var1x -> runnable22.run())), null, var5));
   }

   @Override
   public ScheduledTaskHandle method_8cb0de4f6768(Entity entity2, long xorInput4, Runnable runnable23, long var5, long var7) {
      Runnable runnable24 = runnable23;
      long var17 = var5;

      long xorValue4 = xorInput4 ^ 16814491542913L;

      final java.lang.Long var10004Arg1___ = xorValue4;
      java.lang.Long var10004Arg0___ = var17;

      var17 = this.method_caa320aa7ade(var10004Arg0___, var10004Arg1___);
      return new FoliaTaskHandle(entity2.getScheduler().runAtFixedRate(this.Vulcan_E, ((java.util.function.Consumer<io.papermc.paper.threadedregions.scheduler.ScheduledTask>) (var1x -> runnable24.run())), null, var17, var7));
   }

   @Override
   public ScheduledTaskHandle method_0bdd085d56f6(Runnable runnable25) {
      Runnable runnable26 = runnable25;
      return new FoliaTaskHandle(this.Vulcan_e.runNow(this.Vulcan_E, ((java.util.function.Consumer<io.papermc.paper.threadedregions.scheduler.ScheduledTask>) (var1x -> runnable26.run()))));
   }

   @Override
   public ScheduledTaskHandle method_baeb90de4219(long xorInput5, Runnable runnable27, long var4) {
      Runnable runnable28 = runnable27;
      long var12 = var4;
      long xorValue5 = xorInput5 ^ 9723620160672L;

      final java.lang.Long var10004Arg1____ = xorValue5;
      java.lang.Long var10004Arg0____ = var12;

      var12 = this.method_caa320aa7ade(var10004Arg0____, var10004Arg1____);
      return new FoliaTaskHandle(this.Vulcan_e.runDelayed(this.Vulcan_E, ((java.util.function.Consumer<io.papermc.paper.threadedregions.scheduler.ScheduledTask>) (var1x -> runnable28.run())), var12 * 50L, TimeUnit.MILLISECONDS));
   }

   @Override
   public ScheduledTaskHandle method_8ca7858d06ac(Runnable runnable29, long var2, long var4) {
      Runnable runnable30 = runnable29;

      return new FoliaTaskHandle(this.Vulcan_e.runAtFixedRate(this.Vulcan_E, ((java.util.function.Consumer<io.papermc.paper.threadedregions.scheduler.ScheduledTask>) (var1x -> runnable30.run())), var2 * 50L, var4 * 50L, TimeUnit.MILLISECONDS));
   }

   @Override
   public ScheduledTaskHandle method_28ba381d025f(Plugin plugin2, Runnable runnable31) {
      Runnable runnable32 = runnable31;
      return new FoliaTaskHandle(this.Vulcan_e.runNow(plugin2, ((java.util.function.Consumer<io.papermc.paper.threadedregions.scheduler.ScheduledTask>) (var1x -> runnable32.run()))));
   }

   @Override
   public ScheduledTaskHandle method_f3b2a997a90b(long xorInput6, Plugin plugin2, Runnable runnable33, long var5) {
      Runnable runnable34 = runnable33;
      long var14 = var5;
      long xorValue6 = xorInput6 ^ 97284860073832L;

      final java.lang.Long var10004Arg1_____ = xorValue6;
      java.lang.Long var10004Arg0_____ = var14;

      var14 = this.method_caa320aa7ade(var10004Arg0_____, var10004Arg1_____);
      return new FoliaTaskHandle(this.Vulcan_e.runDelayed(plugin2, ((java.util.function.Consumer<io.papermc.paper.threadedregions.scheduler.ScheduledTask>) (var1x -> runnable34.run())), var14 * 50L, TimeUnit.MILLISECONDS));
   }

   @Override
   public ScheduledTaskHandle method_e295a36d9a7b(Plugin plugin2, long xorInput7, Runnable runnable35, long var5, long var7) {
      Runnable runnable36 = runnable35;
      long var14 = var5;

      long xorValue7 = xorInput7 ^ 46846434722804L;

      final java.lang.Long var10005Arg1 = xorValue7;
      java.lang.Long var10005Arg0 = var14;

      var14 = this.method_caa320aa7ade(var10005Arg0, var10005Arg1);
      return new FoliaTaskHandle(this.Vulcan_e.runAtFixedRate(plugin2, ((java.util.function.Consumer<io.papermc.paper.threadedregions.scheduler.ScheduledTask>) (var1x -> runnable36.run())), var14 * 50L, var7 * 50L, TimeUnit.MILLISECONDS));
   }

   @Override
   public void method_59667dda3802(Runnable runnable37) {
      this.Vulcan_Q.execute(this.Vulcan_E, runnable37);
   }

   @Override
   public void method_7bee1f025315(Location location, Runnable runnable38) {
      this.Vulcan_n.execute(this.Vulcan_E, location, runnable38);
   }

   @Override
   public void method_f0d060076202(Entity entity2, Runnable runnable39) {
      entity2.getScheduler().execute(this.Vulcan_E, runnable39, null, 1L);
   }

   @Override
   public void method_ff4c3e1d5f91() {
      this.Vulcan_Q.cancelTasks(this.Vulcan_E);
      this.Vulcan_e.cancelTasks(this.Vulcan_E);
   }

   @Override
   public void method_95ae6bbf2482(Plugin plugin2) {
      this.Vulcan_Q.cancelTasks(plugin2);
      this.Vulcan_e.cancelTasks(plugin2);
   }

   private long method_caa320aa7ade(long var1, long var3) {
      long var11 = var3;
      var11 = a ^ var11;
      return var1 <= 0L ? 1L : var1;
   }

   public static void setFoliaSchedulerControlState(String var0) {
      Vulcan_O = var0;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_da68513fa70b(String var0) {
      setFoliaSchedulerControlState(var0);
   }

   public static String getFoliaSchedulerControlState() {
      return Vulcan_O;
   }

   // Legacy entry retained for reflective and external callers.
   public static String method_26ee2ec27cfa() {
      return getFoliaSchedulerControlState();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
