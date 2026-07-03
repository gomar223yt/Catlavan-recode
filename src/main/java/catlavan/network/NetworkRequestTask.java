package catlavan.network;

public class NetworkRequestTask implements Runnable {
   HttpRequestImpl request = null;
   ConnectionCallbackInterface handler = null;
   boolean completed = false;

   public HttpRequestImpl getRequest() {
      return this.request;
   }

   public NetworkRequestTask(HttpRequestImpl var1, ConnectionCallbackInterface var2) {
      this.request = var1;
      this.handler = var2;
   }

   public void setCompleted(boolean var1) {
      this.completed = var1;
   }

   public ConnectionCallbackInterface getHandler() {
      return this.handler;
   }

   public boolean isCompleted() {
      return this.completed;
   }
}
