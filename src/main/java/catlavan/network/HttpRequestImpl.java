package catlavan.network;

import java.net.Proxy;
import java.util.LinkedHashMap;
import java.util.Map;

public class HttpRequestImpl implements PacketErrorHandler {
   String path;
   int readTimeout;
   String method;
   Proxy proxy;
   String url = null;
   int port = 0;
   String contentType;
   Map headers;
   byte[] body;

   public String method3796() {
      return this.path;
   }

   public void setReadTimeout(int var1) {
      this.readTimeout = var1;
   }

   public String getMethod() {
      return this.method;
   }

   public Proxy getProxy() {
      return this.proxy;
   }

   public String getUrl() {
      return this.url;
   }

   public HttpRequestImpl(String var1, int var2, Proxy var3, String var4, String var5, String var6, Map var7, byte[] var8) {
      this.proxy = Proxy.NO_PROXY;
      this.method = null;
      this.path = null;
      this.contentType = null;
      this.headers = new LinkedHashMap();
      this.body = null;
      this.readTimeout = 0;
      this.url = var1;
      this.port = var2;
      this.proxy = var3;
      this.method = var4;
      this.path = var5;
      this.contentType = var6;
      this.headers = var7;
      this.body = var8;
   }

   public int getReadTimeout() {
      return this.readTimeout;
   }

   public int getPort() {
      return this.port;
   }

   public Map method7503() {
      return this.headers;
   }

   public String getContentType() {
      return this.contentType;
   }

   public byte[] getBody() {
      return this.body;
   }
}
