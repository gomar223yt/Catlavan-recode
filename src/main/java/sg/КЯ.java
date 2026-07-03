package sg;

public class КЯ implements Runnable {
   boolean isDemo;
   String version;
   String versionType;
   boolean disableMultiplayer;
   boolean disableChat;

   public КЯ(boolean var1, String var2, String var3, boolean var4, boolean var5) {
      this.isDemo = var1;
      this.version = var2;
      this.versionType = var3;
      this.disableMultiplayer = var4;
      this.disableChat = var5;
   }
}
