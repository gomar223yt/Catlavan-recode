package sg;

public class Вц implements 2о, ШЪ {
   ОЮ server;
   я衣 networkManager;

   @Override
   public void onDisconnect(щЖ var1) {
   }

   public Вц(ОЮ var1, я衣 var2) {
      this.server = var1;
      this.networkManager = var2;
   }

   @Override
   public void processHandshake(Я0 var1) {
      this.networkManager.setConnectionState(var1.getRequestedState());
      this.networkManager.setNetHandler(new СО(this.server, this.networkManager));
   }

   @Override
   public я衣 getNetworkManager() {
      return this.networkManager;
   }
}
