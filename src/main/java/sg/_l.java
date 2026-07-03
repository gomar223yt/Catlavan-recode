package sg;

class _l extends Thread implements Runnable {
   @Override
   public void run() {
      while (true) {
         Thread.sleep(2147483647L);
      }
   }

   _l(String var1) {
      super(var1);
   }
}
