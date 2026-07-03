package catlavan.util;

import catlavan.lib.optifine.Config;
import catlavan.render.ShadersRender;
import com.mojang.serialization.Codec;
import com.mojang.serialization.Decoder;
import com.mojang.serialization.Encoder;
import com.mojang.serialization.Keyable;
import java.lang.invoke.StringConcatFactory;
import java.util.HashMap;
import sg.НЙ;
import sg.Ъл;
import sg.йЙ;
import sg.йй;
import sg.щ6;
import sg.西Ъ;

public class OptiFineCrashReporter implements Encoder, Decoder, Iterable, Codec, Keyable, йй {
   public static void addOptiFineDetails(西Ъ var0) {
      var0.addDetail("OptiFine Version", Config.method3401());
      var0.addDetail("OptiFine Build", Config.getBuildDate());
      if (Config.getGameSettings() != null) {
         var0.addDetail("Render Distance Chunks", Config.getRenderDistanceChunks() + "");
         var0.addDetail("Mipmaps", Config.getMipmapLevels() + "");
         var0.addDetail("Anisotropic Filtering", Config.getAfLevel() + "");
         var0.addDetail("Antialiasing", Config.getAaLevel() + "");
         var0.addDetail("Multitexture", Config.isFogEnabled() + "");
      }

      var0.addDetail("Shaders", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001">(ShadersRender.getCurrentShaderPackName()));
      var0.addDetail("OpenGlVersion", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001">(Config.glVersionString));
      var0.addDetail("OpenGlRenderer", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001">(Config.glRenderer));
      var0.addDetail("OpenGlVendor", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001">(Config.glVendor));
      var0.addDetail("CpuCount", Config.getCpuCount() + "");
   }

   public static void handleCrashReport(НЙ var0, 西Ъ var1) {
      Throwable var2 = var0.getCrashCause();
      if (var2 != null) {
         if (!var2.getClass().getName().contains(".fml.client.SplashProgress")) {
            if (var2.getClass() != Throwable.class) {
               addOptiFineDetails(var1);
               щ6 var3 = Config.getGameSettings();
               if (var3 != null) {
                  if (var3.snooper) {
                     String var4 = "http://optifine.net/crashReport";
                     String var5 = buildCrashReportText(var0);
                     byte[] var6 = var5.getBytes("ASCII");
                     йЙ var7 = new йЙ();
                     HashMap var8 = new HashMap();
                     var8.put("OF-Version", Config.method3401());
                     var8.put("OF-Summary", buildCrashSummary(var0));
                     Ъл var9 = new Ъл(var4, var8, var6, var7);
                     var9.setPriority(10);
                     var9.start();
                     Thread.sleep(1000L);
                  }
               }
            }
         }
      }
   }

   private static String buildCrashSummary(НЙ var0) {
      Throwable var1 = var0.getCrashCause();
      if (var1 == null) {
         return "Unknown";
      } else {
         StackTraceElement[] var2 = var1.getStackTrace();
         String var3 = "unknown";
         if (var2.length > 0) {
            var3 = var2[0].toString().trim();
         }

         return var1.getClass().getName() + ": " + var1.getMessage() + " (" + var0.getDescription() + ") [" + var3 + "]";
      }
   }

   private static String buildCrashReportText(НЙ var0) {
      StringBuffer var1 = new StringBuffer();
      var1.append("OptiFineVersion: " + Config.method3401() + "\n");
      var1.append("Summary: " + buildCrashSummary(var0) + "\n");
      var1.append("\n");
      var1.append(var0.getCompleteReport());
      var1.append("\n");
      return var1.toString();
   }
}
