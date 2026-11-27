package ac.vulcan.anticheat;

import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.PermutedKeyState;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;

public class BukkitTaskHandle implements ScheduledTaskHandle {
   BukkitTask Vulcan_m;
   boolean Vulcan_I;
   private static final long a = PermutedKeyState.createTransform(4285798479114186040L, -5690173783863244895L, MethodHandles.lookup().lookupClass()).advanceAndExtract(168869356444165L);

   public BukkitTaskHandle(BukkitTask bukkitTask) {
      super();

      this.Vulcan_m = bukkitTask;
      this.Vulcan_I = false;
   }

   public BukkitTaskHandle(BukkitTask bukkitTask, boolean var2) {
      
      this.Vulcan_m = bukkitTask;
      this.Vulcan_I = var2;
   }

   @Override
   public void method_8e002d680cab() {
      this.Vulcan_m.cancel();
   }

   @Override
   public boolean method_5aca63fd4d7c() {
      return this.Vulcan_m.isCancelled();
   }

   @Override
   public Plugin method_bf655a63e070() {
      return this.Vulcan_m.getOwner();
   }

   @Override
   public boolean method_15e979a5ad00(long var1) {
      return Bukkit.getServer().getScheduler().isCurrentlyRunning(this.Vulcan_m.getTaskId());
   }

   @Override
   public boolean method_d102965fe2c4() {
      return this.Vulcan_I;
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
