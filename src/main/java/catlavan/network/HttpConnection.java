package catlavan.network;

import catlavan.lib.optifine.Config;
import java.io.BufferedOutputStream;
import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Proxy;
import java.net.Socket;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;
import sg.0_;

public class HttpConnection implements 0_ {
   Pattern urlPattern;
   InputStream inputStream;
   List responseQueue;
   OutputStream outputStream;
   List requestQueue;
   boolean closed;
   Socket socket;
   HttpPipelineSenderThread readerThread;
   HttpPipelineReceiver writerThread;
   int requestCount;
   int maxRequests;
   String host = null;
   int port = 0;
   Proxy proxy = Proxy.NO_PROXY;
   boolean responseReceived;
   long keepAliveTimeout;
   long lastActivityTime;

   private String resolveUrl(String var1, HttpRequestImpl var2) {
      if (urlPattern.matcher(var1).matches()) {
         return var1;
      } else if (var1.startsWith("//")) {
         return "http:" + var1;
      } else {
         String var3 = var2.getUrl();
         if (var2.getPort() != 80) {
            var3 = var3 + ":" + var2.getPort();
         }

         if (var1.startsWith("/")) {
            return "http://" + var3 + var1;
         } else {
            String var4 = var2.method3796();
            int var5 = var4.lastIndexOf("/");
            return var5 >= 0 ? "http://" + var3 + var4.substring(0, var5 + 1) + var1 : "http://" + var3 + "/" + var1;
         }
      }
   }

   public synchronized InputStream getInputStream() {
      while (this.inputStream == null) {
         this.checkTimeout();
         this.wait(1000L);
      }

      return this.inputStream;
   }

   public synchronized NetworkRequestTask dequeueResponse() {
      if (this.responseQueue.size() <= 0 && this.outputStream != null) {
         this.outputStream.flush();
      }

      return this.waitAndDequeue(this.responseQueue, true);
   }

   public synchronized boolean hasPendingRequests() {
      return this.requestQueue.size() > 0;
   }

   public synchronized void attachSocket(Socket var1) {
      if (!this.closed) {
         if (this.socket != null) {
            throw new IllegalArgumentException("Already connected");
         }

         this.socket = var1;
         this.socket.setTcpNoDelay(true);
         this.inputStream = this.socket.getInputStream();
         this.outputStream = new BufferedOutputStream(this.socket.getOutputStream());
         this.updateLastActivity();
         this.notifyAll();
      }
   }

   private synchronized void handleErrorInternal(Exception var1) {
      if (!this.closed) {
         this.closed = true;
         this.notifyRequestError(var1);
         if (this.readerThread != null) {
            this.readerThread.interrupt();
         }

         if (this.writerThread != null) {
            this.writerThread.interrupt();
         }

         if (this.socket != null) {
            this.socket.close();
         }

         this.socket = null;
         this.inputStream = null;
         this.outputStream = null;
      }
   }

   public static void initPattern() {
      urlPattern = Pattern.compile("^[a-zA-Z]+://.*");
   }

   public synchronized boolean isExhausted() {
      return this.closed ? true : this.requestCount >= this.maxRequests;
   }

   public HttpConnection(String var1, int var2, Proxy var3) {
      this.requestQueue = new LinkedList();
      this.responseQueue = new LinkedList();
      this.socket = null;
      this.inputStream = null;
      this.outputStream = null;
      this.readerThread = null;
      this.writerThread = null;
      this.requestCount = 0;
      this.responseReceived = false;
      this.keepAliveTimeout = 5000L;
      this.maxRequests = 1000;
      this.lastActivityTime = System.currentTimeMillis();
      this.closed = false;
      this.host = var1;
      this.port = var2;
      this.proxy = var3;
      this.readerThread = new HttpPipelineSenderThread(this);
      this.readerThread.start();
      this.writerThread = new HttpPipelineReceiver(this);
      this.writerThread.start();
   }

   public String getHost() {
      return this.host;
   }

   private void parseKeepAliveHeader(HttpRequestDescriptor var1) {
      String var2 = var1.getHeader("Connection");
      if (var2 != null && !var2.toLowerCase().equals("keep-alive")) {
         this.handleErrorInternal(new EOFException("Connection not keep-alive"));
      }

      String var3 = var1.getHeader("Keep-Alive");
      if (var3 != null) {
         String[] var4 = Config.tokenize(var3, ",;");

         for (int var5 = 0; var5 < var4.length; var5++) {
            String var6 = var4[var5];
            String[] var7 = this.splitOnChar(var6, '=');
            if (var7.length >= 2) {
               if (var7[0].equals("timeout")) {
                  int var8 = Config.parseInt(var7[1], -1);
                  if (var8 > 0) {
                     this.keepAliveTimeout = (long)(var8 * 1000);
                  }
               }

               if (var7[0].equals("max")) {
                  int var9 = Config.parseInt(var7[1], -1);
                  if (var9 > 0) {
                     this.maxRequests = var9;
                  }
               }
            }
         }
      }
   }

   public synchronized NetworkRequestTask dequeueRequest() {
      return this.waitAndDequeue(this.requestQueue, false);
   }

   private NetworkRequestTask waitAndDequeue(List var1, boolean var2) {
      while (var1.size() <= 0) {
         this.checkTimeout();
         this.wait(1000L);
      }

      this.updateLastActivity();
      return var2 ? (NetworkRequestTask)var1.remove(0) : (NetworkRequestTask)var1.get(0);
   }

   private void notifyRequestError(Exception var1) {
      if (this.requestQueue.size() > 0) {
         if (!this.responseReceived) {
            NetworkRequestTask var2 = (NetworkRequestTask)this.requestQueue.remove(0);
            var2.getHandler().onFailure(var2.getRequest(), var1);
            var2.setCompleted(true);
         }

         while (this.requestQueue.size() > 0) {
            NetworkRequestTask var3 = (NetworkRequestTask)this.requestQueue.remove(0);
            HttpClient.dispatchRequest(var3);
         }
      }
   }

   public synchronized boolean enqueueRequest(NetworkRequestTask var1) {
      if (this.isExhausted()) {
         return false;
      } else {
         this.addToQueue(var1, this.requestQueue);
         this.addToQueue(var1, this.responseQueue);
         this.requestCount++;
         return true;
      }
   }

   public HttpConnection(String var1, int var2) {
      this(var1, var2, Proxy.NO_PROXY);
   }

   private void updateLastActivity() {
      this.lastActivityTime = System.currentTimeMillis();
   }

   public synchronized OutputStream getOutputStream() {
      while (this.outputStream == null) {
         this.checkTimeout();
         this.wait(1000L);
      }

      return this.outputStream;
   }

   private void checkTimeout() {
      if (this.socket != null) {
         long var1 = this.keepAliveTimeout;
         if (this.requestQueue.size() > 0) {
            var1 = 5000L;
         }

         long var3 = System.currentTimeMillis();
         if (var3 > this.lastActivityTime + var1) {
            this.handleErrorInternal(new InterruptedException("Timeout " + var1));
         }
      }
   }

   public synchronized void onRequestException(NetworkRequestTask var1, Exception var2) {
      this.handleErrorInternal(var2);
   }

   private void addToQueue(NetworkRequestTask var1, List var2) {
      var2.add(var1);
      this.notifyAll();
   }

   public synchronized void onResponseReceived(NetworkRequestTask var1, HttpRequestDescriptor var2) {
      if (!this.closed) {
         this.responseReceived = true;
         this.updateLastActivity();
         if (this.requestQueue.size() <= 0 || this.requestQueue.get(0) != var1) {
            throw new IllegalArgumentException("Response out of order: " + var1);
         }

         this.requestQueue.remove(0);
         var1.setCompleted(true);
         String var3 = var2.getHeader("Location");
         if (var2.getVersion() / 100 == 3 && var3 != null && var1.getRequest().getReadTimeout() < 5) {
            var3 = this.resolveUrl(var3, var1.getRequest());
            HttpRequestImpl var7 = HttpClient.buildGetRequest(var3, var1.getRequest().getProxy());
            var7.setReadTimeout(var1.getRequest().getReadTimeout() + 1);
            NetworkRequestTask var5 = new NetworkRequestTask(var7, var1.getHandler());
            HttpClient.dispatchRequest(var5);
         } else {
            ConnectionCallbackInterface var4 = var1.getHandler();
            var4.onSuccess(var1.getRequest(), var2);
         }

         this.parseKeepAliveHeader(var2);
      }
   }

   public synchronized void failRequest(NetworkRequestTask var1, Exception var2) {
      this.handleErrorInternal(var2);
   }

   public int getRequestCount() {
      return this.requestCount;
   }

   public Proxy getProxy() {
      return this.proxy;
   }

   private String[] splitOnChar(String var1, char var2) {
      int var3 = var1.indexOf(var2);
      if (var3 < 0) {
         return new String[]{var1};
      } else {
         String var4 = var1.substring(0, var3);
         String var5 = var1.substring(var3 + 1);
         return new String[]{var4, var5};
      }
   }

   public int getPort() {
      return this.port;
   }

   public synchronized void onRequestSent(NetworkRequestTask var1) {
      if (!this.closed) {
         this.updateLastActivity();
      }
   }

   static {
      Oо = 0;
      O9 = 0;
   }
}
