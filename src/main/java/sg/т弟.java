package sg;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ForkJoinWorkerThread;

class т弟 extends ForkJoinWorkerThread implements Runnable {
   т弟(ForkJoinPool var1) {
      super(var1);
   }

   @Override
   protected void onTermination(Throwable var1) {
      if (var1 != null) {
         诶У.LOGGER.warn("{} died", this.getName(), var1);
      } else {
         诶У.LOGGER.debug("{} shutdown", this.getName());
      }

      super.onTermination(var1);
   }
}
