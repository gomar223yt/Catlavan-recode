package catlavan.util;

import catlavan.lib.optifine.Config;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import sg.西ж;

public class OptiFineHttpUtil implements Runnable {
   static String serverBaseUrl = "http://s.optifine.net";

   public static String postRequest(String var0, Map var1, byte[] var2) {
      HttpURLConnection var3 = null;
      URL var5 = new URL(var0);
      var3 = (HttpURLConnection)var5.openConnection(西ж.getInstance().getProxy());
      var3.setRequestMethod("POST");
      if (var1 != null) {
         for (String var7 : var1.keySet()) {
            String var8 = var1.get(var7) + "";
            var3.setRequestProperty(var7, var8);
         }
      }

      var3.setRequestProperty("Content-Type", "text/plain");
      var3.setRequestProperty("Content-Length", var2.length + "");
      var3.setRequestProperty("Content-Language", "en-US");
      var3.setUseCaches(false);
      var3.setDoInput(true);
      var3.setDoOutput(true);
      OutputStream var14 = var3.getOutputStream();
      var14.write(var2);
      var14.flush();
      var14.close();
      InputStream var15 = var3.getInputStream();
      InputStreamReader var16 = new InputStreamReader(var15, "ASCII");
      BufferedReader var9 = new BufferedReader(var16);
      StringBuffer var10 = new StringBuffer();

      String var11;
      while ((var11 = var9.readLine()) != null) {
         var10.append(var11);
         var10.append('\r');
      }

      var9.close();
      String var4 = var10.toString();
      if (var3 != null) {
         var3.disconnect();
      }

      return var4;
   }

   public static void clearServerUrl() {
      serverBaseUrl = null;
   }

   public static synchronized String getServerBaseUrl() {
      if (serverBaseUrl == null) {
         boolean var0 = Config.method2341(System.getProperty("player.models.local"), false);
         if (var0) {
            File var1 = 西ж.getInstance().gameDir;
            File var2 = new File(var1, "playermodels");
            serverBaseUrl = var2.toURI().toURL().toExternalForm();
         }

         if (serverBaseUrl == null) {
            serverBaseUrl = "http://s.optifine.net";
         }
      }

      return serverBaseUrl;
   }

   public static byte[] method9865(String var0) {
      HttpURLConnection var1 = null;
      URL var3 = new URL(var0);
      var1 = (HttpURLConnection)var3.openConnection(西ж.getInstance().getProxy());
      var1.setDoInput(true);
      var1.setDoOutput(false);
      var1.connect();
      if (var1.getResponseCode() / 100 != 2) {
         if (var1.getErrorStream() != null) {
            Config.readInputStream(var1.getErrorStream());
         }

         throw new IOException("HTTP response: " + var1.getResponseCode());
      } else {
         InputStream var4 = var1.getInputStream();
         byte[] var5 = new byte[var1.getContentLength()];
         int var6 = 0;

         do {
            int var7 = var4.read(var5, var6, var5.length - var6);
            if (var7 < 0) {
               throw new IOException("Input stream closed: " + var0);
            }

            var6 += var7;
         } while (var6 < var5.length);

         if (var1 != null) {
            var1.disconnect();
         }

         return var5;
      }
   }
}
