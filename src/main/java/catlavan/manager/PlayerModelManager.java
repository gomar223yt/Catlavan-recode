package catlavan.manager;

import catlavan.config.JsonConfigDownloadCallback;
import catlavan.render.CosmeticLayerContainer;
import catlavan.render.MatrixStack;
import catlavan.util.OptiFineHttpUtil;
import catlavan.util.ResourceDownloadThread;
import it.unimi.dsi.fastutil.longs.Long2FloatFunction;
import it.unimi.dsi.fastutil.longs.Long2FloatMap;
import it.unimi.dsi.fastutil.longs.Long2FloatSortedMap;
import java.util.HashMap;
import java.util.Map;
import java.util.SequencedMap;
import java.util.SortedMap;
import java.util.function.Function;
import java.util.function.LongToDoubleFunction;
import sg.Иц;
import sg.ШС;
import sg.ЫК;
import sg.п7;
import sg.西ж;

public class PlayerModelManager
   implements Function,
   it.unimi.dsi.fastutil.Function,
   LongToDoubleFunction,
   Long2FloatFunction,
   Map,
   Long2FloatMap,
   SequencedMap,
   SortedMap,
   Long2FloatSortedMap {
   static Map playerModelCache;
   static boolean reloadEnabled = false;
   long lastReloadTime;

   public static void applyModel(ШС var0, Иц var1, MatrixStack var2, ЫК var3, int var4, int var5) {
      CosmeticLayerContainer var6 = getModelData(var1);
      if (var6 != null) {
         var6.render(var0, var1, var2, var3, var4, var5);
      }
   }

   private static Map getOrCreateCache() {
      if (playerModelCache == null) {
         playerModelCache = new HashMap();
      }

      return playerModelCache;
   }

   public static void clearCache() {
      playerModelCache = null;
      reloadEnabled = Boolean.getBoolean("player.models.reload");
      lastReloadTime = System.currentTimeMillis();
   }

   public static synchronized CosmeticLayerContainer getModelData(Иц var0) {
      if (reloadEnabled && System.currentTimeMillis() > lastReloadTime + 5000L) {
         п7 var1 = 西ж.getInstance().player;
         if (var1 != null) {
            putModelData(var1.getNameClear(), (CosmeticLayerContainer)null);
            lastReloadTime = System.currentTimeMillis();
         }
      }

      String var6 = var0.getNameClear();
      if (var6 == null) {
         return null;
      } else {
         CosmeticLayerContainer var2 = (CosmeticLayerContainer)getOrCreateCache().get(var6);
         if (var2 == null) {
            var2 = new CosmeticLayerContainer();
            getOrCreateCache().put(var6, var2);
            JsonConfigDownloadCallback var3 = new JsonConfigDownloadCallback(var6);
            String var4 = OptiFineHttpUtil.getServerBaseUrl() + "/users/" + var6 + ".cfg";
            ResourceDownloadThread var5 = new ResourceDownloadThread(var4, var3);
            var5.start();
         }

         return var2;
      }
   }

   public static synchronized void putModelData(String var0, CosmeticLayerContainer var1) {
      getOrCreateCache().put(var0, var1);
   }
}
