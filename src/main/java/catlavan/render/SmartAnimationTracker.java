package catlavan.render;

import catlavan.lib.optifine.Config;
import java.util.BitSet;
import java.util.function.Supplier;
import sg.Фн;
import sg.ХЕ;

public class SmartAnimationTracker implements Supplier {
   BitSet activeTiles;
   BitSet animatedTiles;
   static boolean smartAnimationsEnabled = false;

   public static void markTileActive(int var0) {
      if (var0 >= 0) {
         activeTiles.set(var0);
      }
   }

   public static boolean isAnimated(Фн var0) {
      if (!var0.isTerrain()) {
         return true;
      } else {
         int var1 = var0.getAnimationIndex();
         return var1 < 0 ? false : animatedTiles.get(var1);
      }
   }

   public static void mergeAnimated(BitSet var0) {
      if (var0 != null) {
         animatedTiles.or(var0);
      }
   }

   public static void clearActiveTiles() {
      activeTiles.clear();
   }

   public static boolean isTileActive(int var0) {
      return var0 < 0 ? false : activeTiles.get(var0);
   }

   public static void addAnimatedTile(Фн var0) {
      if (var0.isTerrain()) {
         int var1 = var0.getAnimationIndex();
         if (var1 >= 0) {
            animatedTiles.set(var1);
         }
      }
   }

   public static void loadSettings() {
      smartAnimationsEnabled = Config.getGameSettings().ofSmartAnimations;
   }

   public static boolean isSmartAnimationsActive() {
      return smartAnimationsEnabled && !ShadersRender.isGbuffersPass;
   }

   public static void init() {
      animatedTiles = new BitSet();
      activeTiles = new BitSet();
   }

   public static void onTextureLoaded(ХЕ var0) {
      if (var0.isTerrain()) {
         animatedTiles.clear();
      }
   }
}
