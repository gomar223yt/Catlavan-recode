package catlavan.network;

import catlavan.lib.optifine.Config;
import java.io.IOException;
import java.io.InputStream;
import java.net.Proxy;
import java.net.URL;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class HttpClient implements PacketErrorHandler {
   static Map connectionPool;

   public static HttpRequestImpl buildGetRequest(String var0, Proxy var1) {
      URL var2 = new URL(var0);
      if (!var2.getProtocol().equals("http")) {
         throw new IOException("Only protocol http is supported: " + var2);
      } else {
         String var3 = var2.getFile();
         String var4 = var2.getHost();
         int var5 = var2.getPort();
         if (var5 <= 0) {
            var5 = 80;
         }

         String var6 = "GET";
         String var7 = "HTTP/1.1";
         LinkedHashMap var8 = new LinkedHashMap();
         var8.put("User-Agent", "Java/" + System.getProperty("java.version"));
         var8.put("Host", var4);
         var8.put("Accept", "text/html, image/gif, image/png");
         var8.put("Connection", "keep-alive");
         byte[] var9 = new byte[0];
         return new HttpRequestImpl(var4, var5, var1, var6, var3, var7, var8, var9);
      }
   }

   private static String buildConnectionKey(String var0, int var1, Proxy var2) {
      return var0 + ":" + var1 + "-" + var2;
   }

   public static boolean hasActiveConnections() {
      for (HttpConnection var1 : connectionPool.values()) {
         if (var1.hasPendingRequests()) {
            return true;
         }
      }

      return false;
   }

   public static byte[] fetchBytes(String var0, Proxy var1) {
      if (var0.startsWith("file:")) {
         URL var4 = new URL(var0);
         InputStream var5 = var4.openStream();
         return Config.readInputStream(var5);
      } else {
         HttpRequestImpl var2 = buildGetRequest(var0, var1);
         HttpRequestDescriptor var3 = executeRequest(var2);
         if (var3.getVersion() / 100 != 2) {
            throw new IOException("HTTP response: " + var3.getVersion());
         } else {
            return var3.getBody();
         }
      }
   }

   public static void initConnectionPool() {
      connectionPool = new HashMap();
   }

   private HttpClient() {
   }

   public static byte[] fetchBytesNoProxy(String var0) {
      return fetchBytes(var0, Proxy.NO_PROXY);
   }

   public static void sendAsync(String var0, ConnectionCallbackInterface var1) {
      sendAsyncWithProxy(var0, var1, Proxy.NO_PROXY);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static HttpRequestDescriptor executeRequest(HttpRequestImpl var0) {
      HashMap var1 = new HashMap();
      String var2 = "Response";
      String var3 = "Exception";
      SyncResponseHandler var4 = new SyncResponseHandler(var1);
      synchronized (var1){} // $VF: monitorenter 
      NetworkRequestTask var6 = new NetworkRequestTask(var0, var4);
      dispatchRequest(var6);
      var1.wait();
      Exception var7 = (Exception)var1.get("Exception");
      if (var7 != null) {
         if (var7 instanceof IOException) {
            throw (IOException)var7;
         } else if (var7 instanceof RuntimeException) {
            throw (RuntimeException)var7;
         } else {
            throw new RuntimeException(var7.getMessage(), var7);
         }
      } else {
         HttpRequestDescriptor var8 = (HttpRequestDescriptor)var1.get("Response");
         if (var8 == null) {
            throw new IOException("Response is null");
         } else {
            // $VF: monitorexit
            return var8;
         }
      }
   }

   private static synchronized HttpConnection getOrCreateConnection(String var0, int var1, Proxy var2) {
      String var3 = buildConnectionKey(var0, var1, var2);
      HttpConnection var4 = (HttpConnection)connectionPool.get(var3);
      if (var4 == null) {
         var4 = new HttpConnection(var0, var1, var2);
         connectionPool.put(var3, var4);
      }

      return var4;
   }

   private static synchronized void removeConnection(String var0, int var1, Proxy var2, HttpConnection var3) {
      String var4 = buildConnectionKey(var0, var1, var2);
      HttpConnection var5 = (HttpConnection)connectionPool.get(var4);
      if (var5 == var3) {
         connectionPool.remove(var4);
      }
   }

   public static void dispatchRequest(NetworkRequestTask var0) {
      HttpRequestImpl var1 = var0.getRequest();

      for (HttpConnection var2 = getOrCreateConnection(var1.getUrl(), var1.getPort(), var1.getProxy());
         !var2.enqueueRequest(var0);
         var2 = getOrCreateConnection(var1.getUrl(), var1.getPort(), var1.getProxy())
      ) {
         removeConnection(var1.getUrl(), var1.getPort(), var1.getProxy(), var2);
      }
   }

   public static void sendAsyncWithProxy(String var0, ConnectionCallbackInterface var1, Proxy var2) {
      HttpRequestImpl var3 = buildGetRequest(var0, var2);
      NetworkRequestTask var4 = new NetworkRequestTask(var3, var1);
      dispatchRequest(var4);
   }
}
