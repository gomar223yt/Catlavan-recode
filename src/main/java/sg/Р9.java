package sg;

import catlavan.lib.optifine.Config;
import java.io.InputStream;
import java.lang.invoke.StringConcatFactory;
import java.net.HttpURLConnection;
import java.net.URL;

public class Р9 extends Thread implements Runnable {
   @Override
   public void run() {
      HttpURLConnection var1 = null;
      Config.log("Checking for new version");
      URL var2 = new URL("http://optifine.net/version/1.16.5/HD_U.txt");
      var1 = (HttpURLConnection)var2.openConnection();
      if (Config.getGameSettings().snooper) {
         var1.setRequestProperty("OF-MC-Version", "1.16.5");
         var1.setRequestProperty("OF-MC-Brand", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001">(ик.getClientModName()));
         var1.setRequestProperty("OF-Edition", "HD_U");
         var1.setRequestProperty("OF-Release", "G8");
         var1.setRequestProperty(
            "OF-Java-Version", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001">(System.getProperty("java.version"))
         );
         var1.setRequestProperty("OF-CpuCount", Config.getCpuCount() + "");
         var1.setRequestProperty("OF-OpenGL-Version", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001">(Config.glVersionString));
         var1.setRequestProperty("OF-OpenGL-Vendor", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001">(Config.glVendor));
      }

      var1.setDoInput(true);
      var1.setDoOutput(false);
      var1.connect();
      InputStream var3 = var1.getInputStream();
      String var4 = Config.method9030(var3);
      var3.close();
      String[] var5 = Config.tokenize(var4, "\n\r");
      if (var5.length >= 1) {
         String var6 = var5[0].trim();
         Config.log("Version found: " + var6);
         if (Config.compareVersions(var6, "G8") <= 0) {
            if (var1 != null) {
               var1.disconnect();
            }
         } else {
            Config.setServerName(var6);
            if (var1 != null) {
               var1.disconnect();
            }
         }
      } else {
         if (var1 != null) {
            var1.disconnect();
         }
      }
   }

   public Р9() {
      super("VersionCheck");
   }
}
