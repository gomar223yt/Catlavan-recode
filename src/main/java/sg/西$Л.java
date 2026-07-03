package sg;

import catlavan.util.ClientInitializer;

class 西$Л extends Thread implements Runnable {
   @Override
   public void run() {
      ClientInitializer.preInit();
      西ж var1 = 西ж.getInstance();
      if (var1 != null) {
         4г var2 = var1.getIntegratedServer();
         if (var2 != null) {
            var2.initiateShutdown(true);
         }
      }
   }

   西$Л(String var1) {
      super(var1);
   }
}
