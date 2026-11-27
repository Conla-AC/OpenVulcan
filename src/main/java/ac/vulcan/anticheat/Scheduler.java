package ac.vulcan.anticheat;

import java.lang.invoke.MethodHandles;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;
import me.frep.vulcan.spigot.PermutedKeyState;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.Plugin;

public interface Scheduler {
   long b = PermutedKeyState.createTransform(-3014851251771497508L, -5263514684389721681L, MethodHandles.lookup().lookupClass()).advanceAndExtract(159593629009720L);

   boolean method_d10541bb2803();

   default boolean method_7790f1e1264b() {
      return Bukkit.getServer().isPrimaryThread();
   }

   boolean method_359cd34487c1(Entity entity2);

   boolean method_d102965fe2c4(Location location);

   ScheduledTaskHandle method_c236a1261878(Runnable runnable);

   ScheduledTaskHandle method_5fa80fdc1e9d(long var1, Runnable runnable2, long var4);

   ScheduledTaskHandle method_c0606950611b(long var1, Runnable runnable3, long var4, long var6);

   @Deprecated
   default ScheduledTaskHandle method_4cfb6fd45c9c(Plugin plugin2, Runnable runnable4) {
      return this.method_c236a1261878(runnable4);
   }

   @Deprecated
   default ScheduledTaskHandle method_29691bb4deab(Plugin plugin2, Runnable runnable5, long var3, long xorInput) {
      long xorValue = xorInput ^ 88989825751580L;

      final java.lang.Long var10005Arg2 = var3;
      java.lang.Long var10005Arg0 = xorValue;

      return this.method_5fa80fdc1e9d(var10005Arg0, runnable5, var10005Arg2);
   }

   @Deprecated
   default ScheduledTaskHandle method_1d97313b9973(long xorInput2, Plugin plugin2, Runnable runnable6, long var5, long var7) {
      long xorValue2 = xorInput2 ^ 29779199955390L;

      final java.lang.Long var10006Arg3 = var7;
      java.lang.Long var10006Arg2 = var5;

      java.lang.Long var10006Arg0 = xorValue2;

      return this.method_c0606950611b(var10006Arg0, runnable6, var10006Arg2, var10006Arg3);
   }

   default ScheduledTaskHandle method_c9b9a4f83ea1(Location location, Runnable runnable7) {
      return this.method_c236a1261878(runnable7);
   }

   default ScheduledTaskHandle method_03f71d4aeba0(long xorInput3, Location location, Runnable runnable8, long var5) {
      long xorValue3 = xorInput3 ^ 63822214008973L;

      final java.lang.Long var10005Arg2_ = var5;
      java.lang.Long var10005Arg0_ = xorValue3;

      return this.method_5fa80fdc1e9d(var10005Arg0_, runnable8, var10005Arg2_);
   }

   default ScheduledTaskHandle method_145f1a8317b8(Location location, Runnable runnable9, long var3, long var5, long xorInput4) {
      long xorValue4 = xorInput4 ^ 111467622790746L;

      final java.lang.Long var10006Arg3_ = var5;
      java.lang.Long var10006Arg2_ = var3;

      java.lang.Long var10006Arg0_ = xorValue4;

      return this.method_c0606950611b(var10006Arg0_, runnable9, var10006Arg2_, var10006Arg3_);
   }

   @Deprecated
   default ScheduledTaskHandle method_a9754cf321d6(long var1, Runnable runnable10, long var4) {
      long var12 = var1;

      var12 = b ^ var12;
      long xorValue5 = var12 ^ 134929035741804L;

      final java.lang.Long var10005Arg2__ = var4;
      java.lang.Long var10005Arg0__ = xorValue5;

      return this.method_5fa80fdc1e9d(var10005Arg0__, runnable10, var10005Arg2__);
   }

   @Deprecated
   default ScheduledTaskHandle method_ed2c680f25da(Runnable runnable11) {
      return this.method_c236a1261878(runnable11);
   }

   @Deprecated
   default ScheduledTaskHandle method_5f2e5d87f9ec(long var1, Runnable runnable12, long var4, long var6) {
      long var12 = var1;

      var12 = b ^ var12;
      long xorValue6 = var12 ^ 45048774737833L;

      final java.lang.Long var10006Arg3__ = var6;
      java.lang.Long var10006Arg2__ = var4;

      java.lang.Long var10006Arg0__ = xorValue6;

      return this.method_c0606950611b(var10006Arg0__, runnable12, var10006Arg2__, var10006Arg3__);
   }

   default ScheduledTaskHandle method_e8e261e0dfeb(Entity entity2, Runnable runnable13) {
      return this.method_c236a1261878(runnable13);
   }

   default ScheduledTaskHandle method_efaa550d009d(Entity entity2, long xorInput5, Runnable runnable14, long var5) {
      long xorValue7 = xorInput5 ^ 11230045487242L;

      final java.lang.Long var10005Arg2___ = var5;
      java.lang.Long var10005Arg0___ = xorValue7;

      return this.method_5fa80fdc1e9d(var10005Arg0___, runnable14, var10005Arg2___);
   }

   default ScheduledTaskHandle method_8cb0de4f6768(Entity entity2, long xorInput6, Runnable runnable15, long var5, long var7) {
      long xorValue8 = xorInput6 ^ 111334687783484L;

      final java.lang.Long var10006Arg3___ = var7;
      java.lang.Long var10006Arg2___ = var5;

      java.lang.Long var10006Arg0___ = xorValue8;

      return this.method_c0606950611b(var10006Arg0___, runnable15, var10006Arg2___, var10006Arg3___);
   }

   ScheduledTaskHandle method_0bdd085d56f6(Runnable runnable16);

   ScheduledTaskHandle method_baeb90de4219(long var1, Runnable runnable17, long var4);

   ScheduledTaskHandle method_8ca7858d06ac(Runnable runnable18, long var2, long var4);

   @Deprecated
   default ScheduledTaskHandle method_28ba381d025f(Plugin plugin2, Runnable runnable19) {
      return this.method_0bdd085d56f6(runnable19);
   }

   @Deprecated
   default ScheduledTaskHandle method_f3b2a997a90b(long xorInput7, Plugin plugin2, Runnable runnable20, long var5) {
      long xorValue9 = xorInput7 ^ 88704251732936L;

      final java.lang.Long var10005Arg2____ = var5;
      java.lang.Long var10005Arg0____ = xorValue9;

      return this.method_baeb90de4219(var10005Arg0____, runnable20, var10005Arg2____);
   }

   @Deprecated
   default ScheduledTaskHandle method_e295a36d9a7b(Plugin plugin2, long var2, Runnable runnable21, long var5, long var7) {
      final java.lang.Long var10005Arg2_____ = var7;
      java.lang.Long var10005Arg1_____ = var5;

      return this.method_8ca7858d06ac(runnable21, var10005Arg1_____, var10005Arg2_____);
   }

   default Future method_67179c3c3813(Callable callable) {
      Callable callable2 = callable;
      CompletableFuture completableFuture = new CompletableFuture();

      this.method_59667dda3802((Runnable)(((java.lang.Runnable) (() -> {
            try {
               completableFuture.complete(callable2.call());
         } catch (Exception exception) {
               throw new RuntimeException(exception);
         }
      }))));
      return completableFuture;
   }

   void method_59667dda3802(Runnable runnable22);

   default void method_7bee1f025315(Location location, Runnable runnable23) {
      this.method_59667dda3802(runnable23);
   }

   default void method_f0d060076202(Entity entity2, Runnable runnable24) {
      this.method_59667dda3802(runnable24);
   }

   void method_ff4c3e1d5f91();

   void method_95ae6bbf2482(Plugin plugin2);
}
