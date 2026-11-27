package me.frep.vulcan.spigot;

public final class SchedulerUtil {
   private static final String a = "This is a utility class and cannot be instantiated";

   public static void runTask(Runnable runnable) {
      Vulcan.getScheduler().method_c236a1261878(runnable);
   }

   private SchedulerUtil() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
