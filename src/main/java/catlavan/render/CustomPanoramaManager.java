package catlavan.render;

import catlavan.lib.optifine.Config;
import catlavan.util.MathUtil2;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Properties;
import java.util.Random;
import sg.ВI;
import sg.до;
import sg.诶ы;

public class CustomPanoramaManager {
   static ВI currentPanorama;
   Random field_Random;

   public static void reset() {
      currentPanorama = null;
      field_Random = new Random();
   }

   private static int pickWeightedRandom(int[] var0) {
      int var1 = MathUtil2.sum(var0);
      int var2 = field_Random.nextInt(var1);
      int var3 = 0;

      for (int var4 = 0; var4 < var0.length; var4++) {
         var3 += var0[var4];
         if (var3 > var2) {
            return var4;
         }
      }

      return var0.length - 1;
   }

   private static int[] buildWeightsArray(Properties[] var0) {
      int[] var1 = new int[var0.length];

      for (int var2 = 0; var2 < var1.length; var2++) {
         Properties var3 = var0[var2];
         if (var3 == null) {
            var3 = var0[0];
         }

         if (var3 == null) {
            var1[var2] = 1;
         } else {
            String var4 = var3.getProperty("weight", (String)null);
            var1[var2] = Config.parseInt(var4, 1);
         }
      }

      return var1;
   }

   private static Properties[] loadPropertiesArray(String[] var0) {
      Properties[] var1 = new Properties[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         String var3 = var0[var2];
         if (var2 == 0) {
            var3 = "optifine/gui";
         } else {
            Config.log("CustomPanorama: " + var3);
         }

         до var4 = new до(var3 + "/background.properties");
         InputStream var5 = Config.openResourceStream(var4);
         if (var5 != null) {
            诶ы var6 = new 诶ы();
            var6.load(var5);
            Config.log("CustomPanorama: " + var4.getPath());
            var1[var2] = var6;
            var5.close();
         }
      }

      return var1;
   }

   private static String[] scanPanoramaDirs() {
      ArrayList var0 = new ArrayList();
      var0.add("textures/gui/title/background");

      for (int var1 = 0; var1 < 100; var1++) {
         String var2 = "optifine/gui/background" + var1;
         String var3 = var2 + "/panorama_0.png";
         до var4 = new до(var3);
         if (Config.hasResource(var4)) {
            var0.add(var2);
         }
      }

      return var0.toArray(new String[var0.size()]);
   }

   public static void reload() {
      currentPanorama = null;
      String[] var0 = scanPanoramaDirs();
      if (var0.length > 1) {
         Properties[] var1 = loadPropertiesArray(var0);
         int[] var2 = buildWeightsArray(var1);
         int var3 = pickWeightedRandom(var2);
         String var4 = var0[var3];
         Object var5 = var1[var3];
         if (var5 == null) {
            var5 = var1[0];
         }

         if (var5 == null) {
            var5 = new 诶ы();
         }

         ВI var6 = new ВI(var4, (Properties)var5);
         currentPanorama = var6;
      }
   }

   public static ВI getPanorama() {
      return currentPanorama;
   }
}
