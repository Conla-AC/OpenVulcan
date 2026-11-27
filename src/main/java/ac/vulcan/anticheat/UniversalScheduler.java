package ac.vulcan.anticheat;

import org.bukkit.plugin.Plugin;

public class UniversalScheduler {
   public static final boolean Vulcan_g = ClassPresence.method_d102965fe2c4("io.papermc.paper.threadedregions.RegionizedServer");
   public static final boolean Vulcan_L = ClassPresence.method_d102965fe2c4("io.canvasmc.canvas.server.ThreadedServer");
   public static final boolean Vulcan_f = ClassPresence.method_d102965fe2c4("io.papermc.paper.threadedregions.scheduler.ScheduledTask");

   public static Scheduler method_042be8d38825(Plugin plugin2) {
      
      return !Vulcan_g && !Vulcan_L ? (Vulcan_f ? new PaperScheduler(plugin2) : new BukkitScheduler(plugin2)) : new FoliaScheduler(plugin2);
   }

   static {
      
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
