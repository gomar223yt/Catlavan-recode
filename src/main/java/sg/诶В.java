package sg;

import java.util.concurrent.Executor;

public abstract class 诶В extends щГ implements AutoCloseable, Executor, Г9 {
   int running;

   protected boolean isTaskRunning() {
      return this.running != 0;
   }

   public 诶В(String var1) {
      super(var1);
   }

   @Override
   protected boolean shouldDeferTasks() {
      return this.isTaskRunning() || super.shouldDeferTasks();
   }

   @Override
   protected void run(Runnable var1) {
      this.running++;
      super.run(var1);
      this.running--;
   }
}
