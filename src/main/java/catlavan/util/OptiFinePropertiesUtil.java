package catlavan.util;

import catlavan.lib.optifine.Config;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.io.InputStream;
import java.util.Properties;
import java.util.concurrent.Executor;
import sg.1ж;
import sg.ДТ;
import sg.Щ;
import sg.Ъх;
import sg.до;
import sg.衣ь;
import sg.西ж;
import sg.诶У;
import sg.诶ы;

public class OptiFinePropertiesUtil implements Ъх, 1ж {
   public static Properties loadProperties(до var0) {
      String var1 = var0.getPath();
      诶ы var2 = new 诶ы();
      String var3 = ".png";
      if (!var1.endsWith(var3)) {
         return var2;
      } else {
         String var4 = var1.substring(0, var1.length() - var3.length()) + ".properties";
         до var5 = new до(var0.getNamespace(), var4);
         InputStream var6 = Config.getResourceInputStream(Config.getResourceManager(), var5);
         if (var6 == null) {
            return var2;
         } else {
            Config.logInfo("Loading " + var4);
            var2.load(var6);
            var6.close();
            return var2;
         }
      }
   }

   public static float getFloatProperty(Properties var0, String var1, float var2) {
      String var3 = var0.getProperty(var1);
      if (var3 == null) {
         return var2;
      } else {
         float var4 = Config.parseFloat(var3, Float.MIN_VALUE);
         if (var4 == Float.MIN_VALUE) {
            Config.warn("Invalid value for " + var1 + ": " + var3);
            return var2;
         } else {
            return var4;
         }
      }
   }

   public static до remapToOptiFine(до var0) {
      if (!Config.isDroppedItemsFancy()) {
         return var0;
      } else if (var0 == null) {
         return var0;
      } else if (!Config.isMainThread()) {
         return var0;
      } else {
         String var1 = var0.getPath();
         String var2 = "textures/";
         String var3 = "optifine/";
         if (!var1.startsWith(var2)) {
            return var0;
         } else {
            var1 = var1.substring(var2.length());
            var1 = var3 + var1;
            до var4 = new до(var0.getNamespace(), var1);
            return Config.resourceExists(Config.getResourceManager(), var4) ? var4 : var0;
         }
      }
   }

   public static boolean getBooleanProperty(Properties var0, String var1, boolean var2) {
      String var3 = var0.getProperty(var1);
      if (var3 == null) {
         return var2;
      } else {
         String var4 = var3.toLowerCase().trim();
         if (var4.equals("true") || var4.equals("on")) {
            return true;
         } else if (!var4.equals("false") && !var4.equals("off")) {
            Config.warn("Invalid value for " + var1 + ": " + var3);
            return var2;
         } else {
            return false;
         }
      }
   }

   public static Int2ObjectMap buildCharWidthMap(Properties var0) {
      Int2ObjectOpenHashMap var1 = new Int2ObjectOpenHashMap();

      for (String var3 : var0.keySet()) {
         String var4 = "width.";
         if (var3.startsWith(var4)) {
            String var5 = var3.substring(var4.length());
            int var6 = Config.parseInt(var5, -1);
            if (var6 >= 0) {
               String var7 = var0.getProperty(var3);
               float var8 = Config.parseFloat(var7, -1.0F);
               if (var8 >= 0.0F) {
                  char var9 = (char)var6;
                  var1.put(var9, new Float(var8));
               }
            }
         }
      }

      return var1;
   }

   public static void reloadResources() {
      ДТ var0 = new ДТ();
      Executor var1 = 诶У.getServerExecutor();
      西ж var2 = 西ж.getInstance();
      Щ var3 = (Щ)Reflector.getField(var2, Reflector.gameRendererScreenField);
      if (var3 != null) {
         var3.getReloadListener().reload(var0, Config.getResourceManager(), 衣ь.INSTANCE, 衣ь.INSTANCE, var1, var2);
      }
   }
}
