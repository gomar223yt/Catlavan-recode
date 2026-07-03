package catlavan.util;

import catlavan.network.RealmsTaskScheduler;
import sg.Ип;
import sg.Рш;
import sg.УЯ;
import sg.и;
import sg.Ип.西;

class NewsCheckerTask implements Runnable {
   RealmsTaskScheduler context;

   private NewsCheckerTask(RealmsTaskScheduler var1) {
      this.context = var1;
      super();
   }

   private void checkNews() {
      и var1 = и.Х();
      Рш var2 = null;
      var2 = var1.Х();
      西 var3 = Ип.Ц();
      if (var2 != null) {
         String var4 = var2.ыМ;
         if (var4 != null && !var4.equals(var3.field_225185_a)) {
            var3.field_225186_b = true;
            var3.field_225185_a = var4;
            Ип.Ц(var3);
         }
      }

      this.context.hasUnreadNews = var3.field_225186_b;
      this.context.currentServerAddress = var3.field_225185_a;
      this.context.notificationFlags.put(УЯ.UNREAD_NEWS, true);
   }

   @Override
   public void run() {
      if (this.context.isNotPaused()) {
         this.checkNews();
      }
   }
}
