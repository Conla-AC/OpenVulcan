package ac.vulcan.anticheat;

import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.PermutedKeyState;
import org.bukkit.plugin.Plugin;

public abstract class UniversalRunnable implements Runnable {
   ScheduledTaskHandle Vulcan_p;
   private static final long a = PermutedKeyState.createTransform(-1339998469178759855L, 5360786607511562799L, MethodHandles.lookup().lookupClass()).advanceAndExtract(2935006727159L);

   public synchronized void method_a3d397ef3c34() {
      this.method_1f8856d7b392();

      this.Vulcan_p.method_8e002d680cab();
   }

   public synchronized boolean method_d10541bb2803() {
      this.method_1f8856d7b392();

      return this.Vulcan_p.method_5aca63fd4d7c();
   }

   public synchronized ScheduledTaskHandle method_2d1a790613a1(Plugin plugin2) {
      this.method_95ae6bbf2482();

      Scheduler scheduler = UniversalScheduler.method_042be8d38825(plugin2);

      return this.method_c5e04578703d(scheduler.method_c236a1261878((Runnable)((java.lang.Object) this)));
   }

   public synchronized ScheduledTaskHandle method_f6064e9cd013(Plugin plugin2) {
      this.method_95ae6bbf2482();

      Scheduler scheduler2 = UniversalScheduler.method_042be8d38825(plugin2);

      return this.method_c5e04578703d(scheduler2.method_0bdd085d56f6((Runnable)((java.lang.Object) this)));
   }

   public synchronized ScheduledTaskHandle method_b9a46d0621e0(long var1, Plugin plugin2, long var4) {
      long var10 = var1;

      var10 = a ^ var10;
      long xorValue = var10 ^ 34818261702018L;

      this.method_95ae6bbf2482();

      Scheduler scheduler3 = UniversalScheduler.method_042be8d38825(plugin2);

      final java.lang.Long var10006Arg2 = var4;
      java.lang.Long var10006Arg0 = xorValue;

      return this.method_c5e04578703d(scheduler3.method_5fa80fdc1e9d(var10006Arg0, (Runnable)((java.lang.Object) this), var10006Arg2));
   }

   public synchronized ScheduledTaskHandle method_5fa80fdc1e9d(Plugin plugin2, long var2, long var4) {
      long var13 = var4;
      var13 = a ^ var13;
      long xorValue2 = var13 ^ 104887816005241L;

      this.method_95ae6bbf2482();

      Scheduler scheduler4 = UniversalScheduler.method_042be8d38825(plugin2);

      final java.lang.Long var10006Arg2_ = var2;
      java.lang.Long var10006Arg0_ = xorValue2;

      return this.method_c5e04578703d(scheduler4.method_baeb90de4219(var10006Arg0_, (Runnable)((java.lang.Object) this), var10006Arg2_));
   }

   public synchronized ScheduledTaskHandle method_b4dfe75c58b8(Plugin plugin2, long var2, long var4, long var6) {
      long var17 = var6;
      var17 = a ^ var17;
      long xorValue3 = var17 ^ 106137082468443L;

      this.method_95ae6bbf2482();

      Scheduler scheduler5 = UniversalScheduler.method_042be8d38825(plugin2);

      final java.lang.Long var10007Arg3 = var4;
      java.lang.Long var10007Arg2 = var2;

      java.lang.Long var10007Arg0 = xorValue3;

      return this.method_c5e04578703d(scheduler5.method_c0606950611b(var10007Arg0, (Runnable)((java.lang.Object) this), var10007Arg2, var10007Arg3));
   }

   public synchronized ScheduledTaskHandle method_91663f77ac03(Plugin plugin2, long var2, long var4) {
      this.method_95ae6bbf2482();

      Scheduler scheduler6 = UniversalScheduler.method_042be8d38825(plugin2);

      final java.lang.Long var10006Arg2__ = var4;
      java.lang.Long var10006Arg1__ = var2;

      return this.method_c5e04578703d(scheduler6.method_8ca7858d06ac((Runnable)((java.lang.Object) this), var10006Arg1__, var10006Arg2__));
   }

   private void method_1f8856d7b392() {
      if (this.Vulcan_p == null) {
         throw new IllegalStateException("Not scheduled yet");
      }
   }

   private void method_95ae6bbf2482() {
      if (this.Vulcan_p != null) {
         throw new IllegalStateException("Already scheduled");
      }
   }

   private ScheduledTaskHandle method_c5e04578703d(ScheduledTaskHandle scheduledTaskHandle) {
      this.Vulcan_p = scheduledTaskHandle;
      return scheduledTaskHandle;
   }

   private static IllegalStateException a(IllegalStateException illegalStateException) {
      return illegalStateException;
   }
}
