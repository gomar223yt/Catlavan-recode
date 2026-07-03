package catlavan.render;

import catlavan.lib.optifine.Config;
import catlavan.lib.optifine.TextureUtils;
import java.io.InputStream;
import java.util.Set;
import java.util.function.Supplier;
import sg.Йл;
import sg.Т3;
import sg.Фн;
import sg.ХЕ;
import sg.до;
import sg.зЦ;
import sg.цЩ;
import sg.西ж;
import sg.诶ы;

public class EmissiveTextureManager implements Supplier {
   static String emissiveSuffix;
   static String emissiveFileSuffix;
   static boolean isEnabled = false;
   boolean isActive;
   boolean hasEmissive;
   static boolean isRenderingEmissive = false;
   до missingSpritePath;
   до fallbackSpritePath;
   int renderDepth;
   static цЩ textureManager;

   public static void resetState() {
      emissiveSuffix = null;
      emissiveFileSuffix = null;
      isEnabled = false;
      isActive = false;
      hasEmissive = false;
      isRenderingEmissive = false;
      missingSpritePath = TextureUtils.field_Lsg;
      fallbackSpritePath = TextureUtils.EMPTY_CTM_LOCATION;
      renderDepth = 0;
   }

   private static void logWarning(String var0) {
      Config.warn("EmissiveTextures: " + var0);
   }

   public static void clear() {
      RenderBufferFlusher.flushBuffers();
      isRenderingEmissive = false;
   }

   public static boolean method1476(до var0) {
      return emissiveFileSuffix == null ? false : var0.getPath().endsWith(emissiveFileSuffix);
   }

   public static void onAtlasStitch(ХЕ var0) {
      for (Фн var2 : var0.getRegisteredSprites()) {
         linkEmissiveSprites(var2, var0);
      }
   }

   public static String getEmissiveSuffix() {
      return emissiveSuffix;
   }

   public static void load() {
      textureManager = 西ж.getInstance().getTextureManager();
      isEnabled = false;
      emissiveSuffix = null;
      emissiveFileSuffix = null;
      if (Config.isEmissiveTextures()) {
         String var0 = "optifine/emissive.properties";
         до var1 = new до(var0);
         InputStream var2 = Config.openResourceStream(var1);
         if (var2 == null) {
            return;
         }

         logInfo("Loading " + var0);
         诶ы var3 = new 诶ы();
         var3.load(var2);
         var2.close();
         emissiveSuffix = var3.getProperty("suffix.emissive");
         if (emissiveSuffix != null) {
            emissiveFileSuffix = emissiveSuffix + ".png";
         }

         isEnabled = emissiveSuffix != null;
      }
   }

   public static boolean isEmissiveEnabled() {
      return isEnabled;
   }

   private static void linkEmissiveSprites(Фн var0, ХЕ var1) {
      if (var0.spriteEmissive != null) {
         Фн var2 = var1.getUploadedSprite(var0.getName());
         if (var2 != null) {
            Фн var3 = var1.getUploadedSprite(var0.spriteEmissive.getName());
            if (var3 != null) {
               var3.isSpriteEmissive = true;
               var2.spriteEmissive = var3;
            }
         }
      }
   }

   public static Фн resolveEmissiveSprite(Фн var0) {
      if (!isActive) {
         return var0;
      } else {
         Фн var1 = var0.spriteEmissive;
         if (!isRenderingEmissive) {
            if (var1 != null) {
               hasEmissive = true;
            }

            return var0;
         } else {
            if (var1 == null) {
               var1 = var0.getAtlasTexture().getSprite(fallbackSpritePath);
            }

            return var1;
         }
      }
   }

   public static boolean hasEmissiveSprite() {
      return renderDepth > 0 ? false : hasEmissive;
   }

   public static void beginEmissivePass() {
      isRenderingEmissive = true;
   }

   private static void logInfo(String var0) {
      Config.log("EmissiveTextures: " + var0);
   }

   public static зЦ resolveEmissiveQuad(зЦ var0) {
      if (!isActive) {
         return var0;
      } else {
         зЦ var1 = var0.getQuadEmissive();
         if (!isRenderingEmissive) {
            if (var1 != null) {
               hasEmissive = true;
            }

            return var0;
         } else {
            return var1;
         }
      }
   }

   private static void registerEmissiveSprite(ХЕ var0, до var1) {
      String var2 = getEmissiveSuffix();
      if (var2 != null && !var1.getPath().endsWith(var2)) {
         до var3 = new до(var1.getNamespace(), var1.getPath() + var2);
         до var4 = var0.getSpritePath(var3);
         if (Config.hasResource(var4)) {
            Фн var5 = var0.registerSprite(var1);
            Фн var6 = var0.registerSprite(var3);
            var6.isSpriteEmissive = true;
            var5.spriteEmissive = var6;
            var0.registerSprite(fallbackSpritePath);
         }
      }
   }

   public static void onAtlasStitchSet(ХЕ var0, Set var1) {
      if (isEnabled) {
         for (до var3 : var1) {
            registerEmissiveSprite(var0, var3);
         }
      }
   }

   public static void checkEmissiveLocation(до var0, Йл var1) {
      if (var0 != null && var1 != null) {
         var1.isEmissive = false;
         var1.locationEmissive = null;
         if (emissiveFileSuffix != null) {
            String var2 = var0.getPath();
            if (var2.endsWith(".png")) {
               if (var2.endsWith(emissiveFileSuffix)) {
                  var1.isEmissive = true;
               } else {
                  String var3 = var2.substring(0, var2.length() - ".png".length()) + emissiveFileSuffix;
                  до var4 = new до(var0.getNamespace(), var3);
                  if (Config.hasResource(var4)) {
                     var1.locationEmissive = var4;
                  }
               }
            }
         }
      }
   }

   public static void endEmissivePass() {
      if (renderDepth > 0) {
         renderDepth--;
      } else {
         isActive = false;
         hasEmissive = false;
      }
   }

   public static void pushRenderDepth() {
      if (isActive) {
         renderDepth++;
      } else {
         isActive = true;
         hasEmissive = false;
      }
   }

   public static boolean isRenderingEmissivePass() {
      return isRenderingEmissive;
   }

   public static до resolveEmissiveLocation(до var0) {
      if (!isActive) {
         return var0;
      } else {
         Т3 var1 = textureManager.getTexture(var0);
         if (var1 instanceof ХЕ) {
            return var0;
         } else {
            до var2 = null;
            if (var1 instanceof Йл) {
               var2 = ((Йл)var1).locationEmissive;
            }

            if (!isRenderingEmissive) {
               if (var2 != null) {
                  hasEmissive = true;
               }

               return var0;
            } else {
               if (var2 == null) {
                  var2 = missingSpritePath;
               }

               return var2;
            }
         }
      }
   }
}
