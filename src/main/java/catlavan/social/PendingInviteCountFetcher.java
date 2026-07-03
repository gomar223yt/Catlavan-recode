package catlavan.social;

import catlavan.network.RealmsTaskScheduler;
import sg.УЯ;
import sg.и;

class PendingInviteCountFetcher implements Runnable {
   RealmsTaskScheduler realmsClient;

   @Override
   public void run() {
      if (this.realmsClient.isNotPaused()) {
         this.fetchAndStorePendingInviteCount();
      }
   }

   private void fetchAndStorePendingInviteCount() {
      и var1 = и.Х();
      this.realmsClient.pendingInviteCount = var1.Ш();
      this.realmsClient.notificationFlags.put(УЯ.PENDING_INVITE, true);
   }

   private PendingInviteCountFetcher(RealmsTaskScheduler var1) {
      this.realmsClient = var1;
      super();
   }
}
