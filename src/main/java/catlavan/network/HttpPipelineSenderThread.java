package catlavan.network;

import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.Map;

public class HttpPipelineSenderThread extends Thread implements Runnable {
   static Charset ASCII_CHARSET;
   HttpConnection connection = null;

   private void writeString(OutputStream var1, String var2) {
      byte[] var3 = var2.getBytes(ASCII_CHARSET);
      var1.write(var3);
   }

   private void writeRequest(HttpRequestImpl var1, OutputStream var2) {
      this.writeString(var2, var1.getMethod() + " " + var1.method3796() + " " + var1.getContentType() + "\r\n");
      Map var3 = var1.method7503();

      for (String var5 : var3.keySet()) {
         String var6 = (String)var1.method7503().get(var5);
         this.writeString(var2, var5 + ": " + var6 + "\r\n");
      }

      this.writeString(var2, "\r\n");
   }

   public HttpPipelineSenderThread(HttpConnection var1) {
      super("HttpPipelineSender");
      this.connection = var1;
   }

   private void connectSocket() {
      String var1 = this.connection.getHost();
      int var2 = this.connection.getPort();
      Proxy var3 = this.connection.getProxy();
      Socket var4 = new Socket(var3);
      var4.connect(new InetSocketAddress(var1, var2), 5000);
      this.connection.attachSocket(var4);
   }

   @Override
   public void run() {
      NetworkRequestTask var1 = null;
      this.connectSocket();

      while (!Thread.interrupted()) {
         var1 = this.connection.dequeueResponse();
         HttpRequestImpl var2 = var1.getRequest();
         OutputStream var3 = this.connection.getOutputStream();
         this.writeRequest(var2, var3);
         this.connection.onRequestSent(var1);
      }
   }

   public static void initCharset() {
      ASCII_CHARSET = Charset.forName("ASCII");
   }
}
