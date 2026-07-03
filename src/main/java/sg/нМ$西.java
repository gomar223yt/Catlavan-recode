package sg;

public final class нМ$西 implements Runnable {
   int priority;
   Runnable runnable;

   public нМ$西(int var1, Runnable var2) {
      this.priority = var1;
      this.runnable = var2;
   }

   public int getPriority() {
      return this.priority;
   }

   @Override
   public void run() {
      this.runnable.run();
   }
}
