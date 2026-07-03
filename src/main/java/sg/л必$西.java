package sg;

import java.util.concurrent.Executor;

final class л必$西 extends щГ implements AutoCloseable, Executor, Г9 {
   л必 this$0;

   @Override
   protected Runnable wrapTask(Runnable var1) {
      return var1;
   }

   @Override
   protected boolean shouldDeferTasks() {
      return true;
   }

   @Override
   protected void run(Runnable var1) {
      this.this$0.world.getProfiler().func_230035_c_("runTask");
      super.run(var1);
   }

   @Override
   protected boolean driveOne() {
      if (this.this$0.func_217235_l()) {
         return true;
      } else {
         this.this$0.lightManager.func_215588_z_();
         return super.driveOne();
      }
   }

   private л必$西(л必 var1, Вг var2) {
      this.this$0 = var1;
      super("Chunk source main thread executor for " + var2.getDimensionKey().getLocation());
   }

   @Override
   protected Thread getExecutionThread() {
      return this.this$0.mainThread;
   }

   @Override
   protected boolean canRun(Runnable var1) {
      return true;
   }
}
