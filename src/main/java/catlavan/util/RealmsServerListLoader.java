package catlavan.util;

import catlavan.network.RealmsTaskScheduler;
import java.util.List;
import sg.См;
import sg.УЯ;
import sg.и;
import sg.西ж;

class RealmsServerListLoader implements Runnable {
   RealmsTaskScheduler serverListHolder;

   private RealmsServerListLoader(RealmsTaskScheduler var1) {
      this.serverListHolder = var1;
      super();
   }

   @Override
   public void run() {
      if (this.serverListHolder.isNotPaused()) {
         this.loadServerList();
      }
   }

   private void loadServerList() {
      и var1 = и.Х();
      List var2 = var1.Х().юГ;
      if (var2 != null) {
         var2.sort(new См(西ж.getInstance().getSession().getUsername()));
         this.serverListHolder.updateServerList(var2);
         this.serverListHolder.notificationFlags.put(УЯ.SERVER_LIST, true);
      } else {
         RealmsTaskScheduler.LOGGER.warn("Realms server list was null or empty");
      }
   }
}
