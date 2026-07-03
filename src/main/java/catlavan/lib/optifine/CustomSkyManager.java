package catlavan.lib.optifine;

import catlavan.render.MatrixStack;
import catlavan.render.ShadersRender;
import catlavan.util.DimensionUtil;
import catlavan.util.StringUtil;
import java.io.InputStream;
import java.util.ArrayList;
import sg.OХ;
import sg.Вг;
import sg.Т3;
import sg.ЧУ;
import sg.до;
import sg.у6;
import sg.цЩ;
import sg.诶ы;

public class CustomSkyManager implements OХ {
   static CustomSkyLayer[][] skyLayers;

   public static boolean hasSkyLayers(Вг var0) {
      if (skyLayers == null) {
         return false;
      } else {
         int var1 = DimensionUtil.getDimensionOrdinal(var0);
         if (var1 >= 0 && var1 < skyLayers.length) {
            CustomSkyLayer[] var2 = skyLayers[var1];
            return var2 == null ? false : var2.length > 0;
         } else {
            return false;
         }
      }
   }

   public static void resetSkyLayers() {
      skyLayers = (CustomSkyLayer[][])null;
   }

   public static void reloadSkyLayers() {
      clearSkyLayers();
      if (Config.isFogFancy2()) {
         skyLayers = loadSkyLayersFromDisk();
      }
   }

   public static void renderCustomSky(Вг var0, цЩ var1, MatrixStack var2, float var3) {
      if (skyLayers != null) {
         if (Config.isShaders()) {
            ShadersRender.setRenderStage(ЧУ.CUSTOM_SKY);
         }

         int var4 = DimensionUtil.getDimensionOrdinal(var0);
         if (var4 >= 0 && var4 < skyLayers.length) {
            CustomSkyLayer[] var5 = skyLayers[var4];
            if (var5 != null) {
               long var6 = var0.getDayTime();
               int var8 = (int)(var6 % 24000L);
               float var9 = var0.func_242415_f(var3);
               float var10 = var0.getRainStrength(var3);
               float var11 = var0.getThunderStrength(var3);
               if (var10 > 0.0F) {
                  var11 /= var10;
               }

               for (int var12 = 0; var12 < var5.length; var12++) {
                  CustomSkyLayer var13 = var5[var12];
                  if (var13.isActiveForTime(var0, var8)) {
                     var13.render(var0, var2, var8, var9, var10, var11);
                  }
               }

               float var14 = 1.0F - var10;
               у6.ШШ(var14);
            }
         }
      }
   }

   private static CustomSkyLayer[][] loadSkyLayersFromDisk() {
      CustomSkyLayer[][] var0 = new CustomSkyLayer[10][0];
      String var1 = "optifine/sky/world";
      int var2 = -1;

      for (int var3 = 0; var3 < var0.length; var3++) {
         String var4 = var1 + var3;
         ArrayList var5 = new ArrayList();

         for (int var6 = 0; var6 < 1000; var6++) {
            String var7 = var4 + "/sky" + var6 + ".properties";
            int var8 = 0;
            до var9 = new до(var7);
            InputStream var10 = Config.openResourceStream(var9);
            if (var10 == null) {
               if (++var8 > 10) {
                  break;
               }
            }

            诶ы var11 = new 诶ы();
            var11.load(var10);
            var10.close();
            Config.log("CustomSky properties: " + var7);
            String var12 = var6 + ".png";
            CustomSkyLayer var13 = new CustomSkyLayer(var11, var12);
            if (var13.method4132(var7)) {
               String var14 = StringUtil.ensureEndSuffix(var13.х, ".png");
               до var15 = new до(var14);
               Т3 var16 = TextureUtils.getOrLoadTexture(var15);
               if (var16 == null) {
                  Config.logInfo("CustomSky: Texture not found: " + var15);
               } else {
                  var13.юЕ = var16.getGlTextureId();
                  var5.add(var13);
                  var10.close();
               }
            }
         }

         if (var5.size() > 0) {
            CustomSkyLayer[] var20 = var5.toArray(new CustomSkyLayer[var5.size()]);
            var0[var3] = var20;
            var2 = var3;
         }
      }

      if (var2 < 0) {
         return (CustomSkyLayer[][])null;
      } else {
         int var17 = var2 + 1;
         CustomSkyLayer[][] var18 = new CustomSkyLayer[var17][0];

         for (int var19 = 0; var19 < var18.length; var19++) {
            var18[var19] = var0[var19];
         }

         return var18;
      }
   }

   public static void clearSkyLayers() {
      skyLayers = (CustomSkyLayer[][])null;
   }
}
