package sg;

import java.util.concurrent.ThreadFactory;

class Цс implements ThreadFactory {
   @Override
   public Thread newThread(Runnable var1) {
      Thread var2 = new Thread(var1, "BotManager-Async");
      var2.setDaemon(true);
      return var2;
   }
}
