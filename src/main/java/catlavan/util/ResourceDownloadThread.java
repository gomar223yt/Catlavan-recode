package catlavan.util;

import catlavan.network.HttpClient;
import catlavan.network.PacketErrorHandler;
import sg.西ж;

public class ResourceDownloadThread extends Thread implements Runnable {
   PacketErrorHandler callback;
   String url = null;

   public PacketErrorHandler getCallback() {
      return this.callback;
   }

   @Override
   public void run() {
      byte[] var1 = HttpClient.fetchBytes(this.url, 西ж.getInstance().getProxy());
      this.callback.onComplete(this.url, var1, (Throwable)null);
   }

   public ResourceDownloadThread(String var1, PacketErrorHandler var2) {
      this.callback = null;
      this.url = var1;
      this.callback = var2;
   }

   public String getUrl() {
      return this.url;
   }
}
