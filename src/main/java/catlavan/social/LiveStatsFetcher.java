package catlavan.social;

import catlavan.network.RealmsTaskScheduler;
import sg.УЯ;
import sg.и;

class LiveStatsFetcher implements Runnable {
   RealmsTaskScheduler realmsClient;

   private void fetchAndStoreLiveStats() {
      и var1 = и.Х();
      this.realmsClient.serverInfo = var1.Х();
      this.realmsClient.notificationFlags.put(УЯ.LIVE_STATS, true);
   }

   @Override
   public void run() {
      if (this.realmsClient.isNotPaused()) {
         this.fetchAndStoreLiveStats();
      }
   }

   private LiveStatsFetcher(RealmsTaskScheduler var1) {
      this.realmsClient = var1;
      super();
   }
}
