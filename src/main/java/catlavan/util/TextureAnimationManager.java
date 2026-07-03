package catlavan.util;

import catlavan.lib.optifine.Config;
import catlavan.lib.optifine.TextureUtils;
import catlavan.render.AnimatedTextureData;
import catlavan.render.SmartAnimationTracker;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Properties;
import java.util.concurrent.ThreadFactory;
import javax.imageio.ImageIO;
import sg.Ж诶;
import sg.ЩС;
import sg.до;
import sg.щ6;
import sg.юп;
import sg.诶ы;

public class TextureAnimationManager implements ThreadFactory {
   static int activeAnimationCount = 0;
   static AnimatedTextureData[] animations;
   static int lastFrameCount = 58894;

   public static int method5083() {
      return activeAnimationCount;
   }

   private static byte[] loadTextureBytes(String var0, int var1) {
      byte[] var2 = readImageBytes(var0, var1);
      if (var2 == null) {
         var2 = readImageBytes("/anim" + var0, var1);
      }

      return var2;
   }

   public static void init() {
      animations = null;
      activeAnimationCount = 0;
      Ж诶[] var0 = Config.getEnabledResourcePacks();
      animations = loadAnimationsFromPacks(var0);
      update();
   }

   public static void clear() {
      animations = null;
   }

   private static AnimatedTextureData createAnimationFromProperties(Properties var0, до var1) {
      String var2 = var0.getProperty("from");
      String var3 = var0.getProperty("to");
      int var4 = Config.parseInt(var0.getProperty("x"), -1);
      int var5 = Config.parseInt(var0.getProperty("y"), -1);
      int var6 = Config.parseInt(var0.getProperty("w"), -1);
      int var7 = Config.parseInt(var0.getProperty("h"), -1);
      if (var2 == null || var3 == null) {
         Config.warn("TextureAnimation: Source or target texture not specified");
         return null;
      } else if (var4 >= 0 && var5 >= 0 && var6 >= 0 && var7 >= 0) {
         var2 = var2.trim();
         var3 = var3.trim();
         String var8 = TextureUtils.getParentPath(var1.getPath());
         var2 = TextureUtils.resolveRelativePath(var2, var8);
         var3 = TextureUtils.resolveRelativePath(var3, var8);
         byte[] var9 = loadTextureBytes(var2, var6);
         if (var9 == null) {
            Config.warn("TextureAnimation: Source texture not found: " + var3);
            return null;
         } else {
            int var10 = var9.length / 4;
            int var11 = var10 / (var6 * var7);
            int var12 = var11 * var6 * var7;
            if (var10 != var12) {
               Config.warn("TextureAnimation: Source texture has invalid number of frames: " + var2 + ", frames: " + (float)var10 / (float)(var6 * var7));
               return null;
            } else {
               до var13 = new до(var3);
               InputStream var14 = Config.openResourceStream(var13);
               if (var14 == null) {
                  Config.warn("TextureAnimation: Target texture not found: " + var3);
                  return null;
               } else {
                  BufferedImage var15 = readImage(var14);
                  if (var4 + var6 <= var15.getWidth() && var5 + var7 <= var15.getHeight()) {
                     return new AnimatedTextureData(var2, var9, var3, var13, var4, var5, var6, var7, var0);
                  } else {
                     Config.warn("TextureAnimation: Animation coordinates are outside the target texture: " + var3);
                     return null;
                  }
               }
            }
         }
      } else {
         Config.warn("TextureAnimation: Invalid coordinates");
         return null;
      }
   }

   private static BufferedImage resizeImage(BufferedImage var0, int var1, int var2) {
      BufferedImage var3 = new BufferedImage(var1, var2, 2);
      Graphics2D var4 = var3.createGraphics();
      var4.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
      var4.drawImage(var0, 0, 0, var1, var2, (ImageObserver)null);
      return var3;
   }

   private static AnimatedTextureData[] loadAnimationsFromPacks(Ж诶[] var0) {
      ArrayList var1 = new ArrayList();

      for (int var2 = 0; var2 < var0.length; var2++) {
         Ж诶 var3 = var0[var2];
         AnimatedTextureData[] var4 = loadAnimationsFromPack(var3);
         if (var4 != null) {
            var1.addAll(Arrays.asList(var4));
         }
      }

      return var1.toArray(new AnimatedTextureData[var1.size()]);
   }

   public static int getAnimationCount() {
      return animations == null ? 0 : animations.length;
   }

   public static void update() {
      if (animations != null && Config.isAnimatedTextures()) {
         int var0 = 0;

         for (int var1 = 0; var1 < animations.length; var1++) {
            AnimatedTextureData var2 = animations[var1];
            var2.uploadFrame();
            if (var2.isActive()) {
               var0++;
            }
         }

         int var3 = Config.getMc().worldRenderer.getFrameCount();
         if (var3 != lastFrameCount) {
            activeAnimationCount = var0;
            lastFrameCount = var3;
         }

         if (SmartAnimationTracker.isSmartAnimationsActive()) {
            SmartAnimationTracker.clearActiveTiles();
         }
      } else {
         activeAnimationCount = 0;
      }
   }

   private static AnimatedTextureData[] loadAnimationsFromPack(Ж诶 var0) {
      String[] var1 = юп.9(var0, "optifine/anim/", ".properties", (String[])null);
      if (var1.length <= 0) {
         return null;
      } else {
         ArrayList var2 = new ArrayList();

         for (int var3 = 0; var3 < var1.length; var3++) {
            String var4 = var1[var3];
            Config.log("Texture animation: " + var4);
            до var5 = new до(var4);
            InputStream var6 = var0.getResourceStream(ЩС.CLIENT_RESOURCES, var5);
            诶ы var7 = new 诶ы();
            var7.load(var6);
            var6.close();
            AnimatedTextureData var8 = createAnimationFromProperties(var7, var5);
            if (var8 != null) {
               до var9 = new до(var8.getTextureName());
               if (!Config.resourcePackContains(var0, var9)) {
                  Config.log("Skipped: " + var4 + ", target texture not loaded from same resource pack");
               } else {
                  var2.add(var8);
               }
            }
         }

         return var2.toArray(new AnimatedTextureData[var2.size()]);
      }
   }

   private static byte[] readImageBytes(String var0, int var1) {
      щ6 var2 = Config.getGameSettings();
      до var3 = new до(var0);
      InputStream var4 = Config.openResourceStream(var3);
      if (var4 == null) {
         return null;
      } else {
         BufferedImage var5 = readImage(var4);
         var4.close();
         if (var5 == null) {
            return null;
         } else {
            if (var1 > 0 && var5.getWidth() != var1) {
               double var6 = (double)(var5.getHeight() / var5.getWidth());
               int var8 = (int)((double)var1 * var6);
               var5 = resizeImage(var5, var1, var8);
            }

            int var15 = var5.getWidth();
            int var7 = var5.getHeight();
            int[] var16 = new int[var15 * var7];
            byte[] var9 = new byte[var15 * var7 * 4];
            var5.getRGB(0, 0, var15, var7, var16, 0, var15);

            for (int var10 = 0; var10 < var16.length; var10++) {
               int var11 = var16[var10] >> 24 & 0xFF;
               int var12 = var16[var10] >> 16 & 0xFF;
               int var13 = var16[var10] >> 8 & 0xFF;
               int var14 = var16[var10] & 0xFF;
               var9[var10 * 4 + 0] = (byte)var12;
               var9[var10 * 4 + 1] = (byte)var13;
               var9[var10 * 4 + 2] = (byte)var14;
               var9[var10 * 4 + 3] = (byte)var11;
            }

            return var9;
         }
      }
   }

   private static BufferedImage readImage(InputStream var0) {
      BufferedImage var1 = ImageIO.read(var0);
      var0.close();
      return var1;
   }

   public static void reset() {
      animations = null;
      activeAnimationCount = 0;
      lastFrameCount = 0;
   }
}
