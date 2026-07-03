package catlavan.util;

import catlavan.config.PropertyValueParser;
import catlavan.lib.optifine.Config;
import catlavan.render.RenderLayerCache;
import catlavan.render.ShaderBlockProperties;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import sg.O0;
import sg.Аж;
import sg.йщ;
import sg.цМ;
import sg.юп;
import sg.诶ы;

public class CustomBlockLayersManager implements Runnable {
   static boolean active = false;
   static Аж[] blockLayerMap;

   private static void parseBlockProperties(String var0, Properties var1, List var2) {
      Config.log("CustomBlockLayers: " + var0);
      parseLayerEntry("solid", RenderLayerCache.solid, var1, var2);
      parseLayerEntry("cutout", RenderLayerCache.cutout, var1, var2);
      parseLayerEntry("cutout_mipped", RenderLayerCache.cutoutMipped, var1, var2);
      parseLayerEntry("translucent", RenderLayerCache.translucent, var1, var2);
   }

   public static boolean isActive() {
      return active;
   }

   public static void reset() {
      blockLayerMap = null;
      active = false;
   }

   public static void init() {
      blockLayerMap = null;
      active = false;
      ArrayList var0 = new ArrayList();
      String var1 = "optifine/block.properties";
      Properties var2 = юп.9(var1, "CustomBlockLayers");
      if (var2 != null) {
         parseBlockProperties(var1, var2, var0);
      }

      if (Config.isShaders()) {
         诶ы var3 = ShaderBlockProperties.method3199();
         if (var3 != null) {
            String var4 = "shaders/block.properties";
            parseBlockProperties(var4, var3, var0);
         }
      }

      if (!var0.isEmpty()) {
         blockLayerMap = var0.toArray(new Аж[var0.size()]);
         active = true;
      }
   }

   private static void parseLayerEntry(String var0, Аж var1, Properties var2, List var3) {
      String var4 = "layer." + var0;
      String var5 = var2.getProperty(var4);
      if (var5 != null) {
         PropertyValueParser var6 = new PropertyValueParser("CustomBlockLayers");
         BlockFilter[] var7 = var6.parseBlockEntries(var5);
         if (var7 != null) {
            for (int var8 = 0; var8 < var7.length; var8++) {
               BlockFilter var9 = var7[var8];
               int var10 = var9.getBlockId();
               if (var10 > 0) {
                  while (var3.size() < var10 + 1) {
                     var3.add((Аж)null);
                  }

                  if (var3.get(var10) != null) {
                     Config.warn("CustomBlockLayers: Block layer is already set, block: " + var10 + ", layer: " + var0);
                  }

                  var3.set(var10, var1);
               }
            }
         }
      }
   }

   public static Аж getLayerForBlock(O0 var0, йщ var1, цМ var2) {
      if (blockLayerMap == null) {
         return null;
      } else if (var1.isOpaqueCube(var0, var2)) {
         return null;
      } else {
         int var3 = var1.getBlockId();
         return var3 > 0 && var3 < blockLayerMap.length ? blockLayerMap[var3] : null;
      }
   }
}
