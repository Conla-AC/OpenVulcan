package ac.vulcan.anticheat;

import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;

public class PaperScheduler extends FoliaScheduler {
   private static String[] Vulcan_d;

   public PaperScheduler(Plugin plugin2) {
      super(plugin2);
   }

   @Override
   public boolean method_d10541bb2803() {
      return Bukkit.getServer().isPrimaryThread();
   }

   public static void setPaperSchedulerControlState(String[] stringArray) {
      Vulcan_d = stringArray;
   }

   // Legacy entry retained for reflective and external callers.
   public static void method_a3fb0c27c543(String[] stringArray) {
      setPaperSchedulerControlState(stringArray);
   }

   public static String[] getPaperSchedulerControlState() {
      return Vulcan_d;
   }

   // Legacy entry retained for reflective and external callers.
   public static String[] method_19b8bb22e7d7() {
      return getPaperSchedulerControlState();
   }

   static {
      getPaperSchedulerControlState();
   }
}
