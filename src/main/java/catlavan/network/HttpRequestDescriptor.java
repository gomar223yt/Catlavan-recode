package catlavan.network;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Predicate;

public class HttpRequestDescriptor implements Predicate {
   int version = 0;
   Map headers;
   String url = null;
   byte[] body;

   public int getVersion() {
      return this.version;
   }

   public Map getHeaders() {
      return this.headers;
   }

   public HttpRequestDescriptor(int var1, String var2, Map var3, byte[] var4) {
      this.headers = new LinkedHashMap();
      this.body = null;
      this.version = var1;
      this.url = var2;
      this.headers = var3;
      this.body = var4;
   }

   public byte[] getBody() {
      return this.body;
   }

   public String getUrl() {
      return this.url;
   }

   public String getHeader(String var1) {
      return (String)this.headers.get(var1);
   }
}
