package catlavan.lib.optifine;

import catlavan.render.NaturalTexturesTransformer;
import java.io.InputStream;
import java.util.ArrayList;
import sg.OХ;
import sg.Фн;
import sg.ХЕ;
import sg.до;
import sg.зЦ;
import sg.цМ;

public class NaturalTexturesManager implements OХ {
   static NaturalTexturesTransformer[] textureEntries;

   public static зЦ getVariantQuad(цМ var0, зЦ var1) {
      Фн var2 = var1.getSprite();
      if (var2 == null) {
         return var1;
      } else {
         NaturalTexturesTransformer var3 = getEntry(var2);
         if (var3 == null) {
            return var1;
         } else {
            int var4 = ConnectedTextureManager.facingToInt(var1.getFace());
            int var5 = Config.getChunkPositionHash(var0, var4);
            int var6 = 0;
            boolean var7 = false;
            if (var3.юЮ > 1) {
               var6 = var5 & 3;
            }

            if (var3.юЮ == 2) {
               var6 = var6 / 2 * 2;
            }

            if (var3.юв) {
               var7 = (var5 & 4) != 0;
            }

            return var3.rotateQuad(var1, var6, var7);
         }
      }
   }

   public static void resetEntries() {
      textureEntries = new NaturalTexturesTransformer[0];
   }

   public static void loadNaturalProperties() {
      textureEntries = new NaturalTexturesTransformer[0];
      if (Config.isNaturalTextures()) {
         String var0 = "optifine/natural.properties";
         до var1 = new до(var0);
         if (!Config.hasResource(var1)) {
            Config.log("NaturalTextures: configuration \"" + var0 + "\" not found");
            return;
         }

         boolean var2 = Config.isVanillaResourcePack(var1);
         InputStream var3 = Config.openResourceStream(var1);
         ArrayList var4 = new ArrayList(256);
         String var5 = Config.method9030(var3);
         var3.close();
         String[] var6 = Config.tokenize(var5, "\n\r");
         if (var2) {
            Config.log("Natural Textures: Parsing default configuration \"" + var0 + "\"");
            Config.log("Natural Textures: Valid only for textures from default resource pack");
         } else {
            Config.log("Natural Textures: Parsing configuration \"" + var0 + "\"");
         }

         int var7 = 0;
         ХЕ var8 = TextureUtils.getBlockAtlas();

         for (int var9 = 0; var9 < var6.length; var9++) {
            String var10 = var6[var9].trim();
            if (!var10.startsWith("#")) {
               String[] var11 = Config.tokenize(var10, "=");
               if (var11.length != 2) {
                  Config.warn("Natural Textures: Invalid \"" + var0 + "\" line: " + var10);
               } else {
                  String var12 = var11[0].trim();
                  String var13 = var11[1].trim();
                  Фн var14 = var8.getUploadedSprite("minecraft:block/" + var12);
                  if (var14 == null) {
                     Config.warn("Natural Textures: Texture not found: \"" + var0 + "\" line: " + var10);
                  } else {
                     int var15 = var14.getIndexInMap();
                     if (var15 < 0) {
                        Config.warn("Natural Textures: Invalid \"" + var0 + "\" line: " + var10);
                     } else {
                        if (var2 && !Config.isVanillaResourcePack(new до("textures/block/" + var12 + ".png"))) {
                           return;
                        }

                        NaturalTexturesTransformer var16 = new NaturalTexturesTransformer(var13);
                        if (var16.isEnabled()) {
                           while (var4.size() <= var15) {
                              var4.add(null);
                           }

                           var4.set(var15, var16);
                           var7++;
                        }
                     }
                  }
               }
            }
         }

         textureEntries = var4.toArray(new NaturalTexturesTransformer[var4.size()]);
         if (var7 > 0) {
            Config.log("NaturalTextures: " + var7);
         }
      }
   }

   public static NaturalTexturesTransformer getEntry(Фн var0) {
      if (!(var0 instanceof Фн)) {
         return null;
      } else {
         int var1 = var0.getIndexInMap();
         return var1 >= 0 && var1 < textureEntries.length ? textureEntries[var1] : null;
      }
   }
}
