package catlavan.util;

import catlavan.config.PropertyValueParser;
import catlavan.lib.optifine.Config;
import catlavan.render.ShadersRender;
import java.io.InputStream;
import java.lang.constant.Constable;
import java.util.ArrayList;
import java.util.List;
import sg.до;
import sg.西ж;
import sg.诶Ч;
import sg.诶ы;

public class ShaderEntityIdMapping implements Constable, Comparable {
   boolean pendingLoad;
   static int[] entityShaderIdMap;

   private static void parseEntityProperties(InputStream var0, String var1, List var2) {
      if (var0 != null) {
         var0 = 诶Ч.ь(var0, var1, true);
         诶ы var3 = new 诶ы();
         var3.load(var0);
         var0.close();
         Config.log("[Shaders] Parsing entity mappings: " + var1);
         PropertyValueParser var4 = new PropertyValueParser("Shaders");

         for (String var6 : var3.keySet()) {
            String var7 = var3.getProperty(var6);
            String var8 = "entity.";
            if (!var6.startsWith(var8)) {
               Config.warn("[Shaders] Invalid entity ID: " + var6);
            } else {
               String var9 = StringUtil.removePrefix(var6, var8);
               int var10 = Config.parseInt(var9, -1);
               if (var10 < 0) {
                  Config.warn("[Shaders] Invalid entity alias ID: " + var10);
               } else {
                  int[] var11 = var4.method1747(var7);
                  if (var11 != null && var11.length >= 1) {
                     for (int var12 = 0; var12 < var11.length; var12++) {
                        int var13 = var11[var12];
                        addMapping(var2, var13, var10);
                     }
                  } else {
                     Config.warn("[Shaders] Invalid entity ID mapping: " + var6 + "=" + var7);
                  }
               }
            }
         }
      }
   }

   public static void loadIfPending() {
      if (pendingLoad) {
         pendingLoad = false;
         loadFromShaderProgram(ShadersRender.getCurrentShaderPack());
      }
   }

   public static void loadFromShaderProgram(ResourcePackAccessor var0) {
      resetMap();
      if (var0 != null) {
         if (Reflector.loaderGetActiveModList.3ч() && 西ж.getInstance().getResourceManager() == null) {
            Config.log("[Shaders] Delayed loading of entity mappings after resources are loaded");
            pendingLoad = true;
         } else {
            ArrayList var1 = new ArrayList();
            String var2 = "/shaders/entity.properties";
            InputStream var3 = var0.openStream(var2);
            if (var3 != null) {
               parseEntityProperties(var3, var2, var1);
            }

            loadResourcePackMappings(var1);
            if (var1.size() > 0) {
               entityShaderIdMap = listToArray(var1);
            }
         }
      }
   }

   public static int getShaderIdForEntity(int var0) {
      if (entityShaderIdMap == null) {
         return -1;
      } else {
         return var0 >= 0 && var0 < entityShaderIdMap.length ? entityShaderIdMap[var0] : -1;
      }
   }

   private static int[] listToArray(List var0) {
      int[] var1 = new int[var0.size()];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = (Integer)var0.get(var2);
      }

      return var1;
   }

   public static void clearMap() {
      entityShaderIdMap = null;
   }

   private static void loadResourcePackMappings(List var0) {
      String[] var1 = OptiFineForgeCompat.getForgeModIds();

      for (int var2 = 0; var2 < var1.length; var2++) {
         String var3 = var1[var2];
         до var4 = new до(var3, "shaders/entity.properties");
         InputStream var5 = Config.openResourceStream(var4);
         parseEntityProperties(var5, var4.toString(), var0);
      }
   }

   private static void addMapping(List var0, int var1, int var2) {
      while (var0.size() <= var1) {
         var0.add(-1);
      }

      var0.set(var1, var2);
   }

   public static void resetMap() {
      entityShaderIdMap = null;
   }
}
