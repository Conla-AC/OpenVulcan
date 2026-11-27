package ac.vulcan.anticheat;

import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import io.papermc.paper.threadedregions.scheduler.ScheduledTask.ExecutionState;
import org.bukkit.plugin.Plugin;

public class FoliaTaskHandle implements ScheduledTaskHandle {
   private final ScheduledTask Vulcan_c;

   public FoliaTaskHandle(ScheduledTask scheduledTask) {
      this.Vulcan_c = scheduledTask;
   }

   @Override
   public void method_8e002d680cab() {
      this.Vulcan_c.cancel();
   }

   @Override
   public boolean method_5aca63fd4d7c() {
      return this.Vulcan_c.isCancelled();
   }

   @Override
   public Plugin method_bf655a63e070() {
      return this.Vulcan_c.getOwningPlugin();
   }

   @Override
   public boolean method_15e979a5ad00(long var1) {
      
      ExecutionState executionState = this.Vulcan_c.getExecutionState();
      
      ExecutionState executionState3 = ExecutionState.RUNNING;
      if (var1 >= 0L) {
         if (executionState == ExecutionState.RUNNING) {
            return true;
         }

         executionState3 = ExecutionState.CANCELLED_RUNNING;
      }

      return executionState == executionState3;
   }

   @Override
   public boolean method_d102965fe2c4() {
      return this.Vulcan_c.isRepeatingTask();
   }

   private static RuntimeException a(RuntimeException runtimeException) {
      return runtimeException;
   }
}
