package catlavan.social;

import catlavan.network.RealmsTaskScheduler;
import sg.УЯ;
import sg.и;

class TrialAvailabilityFetcher implements Runnable {
   RealmsTaskScheduler realmsClient;

   @Override
   public void run() {
      if (this.realmsClient.isNotPaused()) {
         this.fetchAndStoreTrialAvailability();
      }
   }

   private void fetchAndStoreTrialAvailability() {
      и var1 = и.Х();
      this.realmsClient.hasPendingInvite = var1.必();
      this.realmsClient.notificationFlags.put(УЯ.TRIAL_AVAILABLE, true);
   }

   private TrialAvailabilityFetcher(RealmsTaskScheduler var1) {
      this.realmsClient = var1;
      super();
   }
}
