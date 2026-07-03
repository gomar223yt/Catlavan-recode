package sg;

import catlavan.lib.optifine.Config;
import catlavan.render.BlockLightmapHelper;
import catlavan.render.BlockRenderContext;
import catlavan.render.CustomColors;
import catlavan.render.EmissiveTextureManager;
import catlavan.render.ExtendedVertexBuilder;
import catlavan.render.MatrixStack;
import catlavan.render.RenderLayerCache;
import catlavan.render.ShadersRender;
import catlavan.render.SnowLayerHelper;
import catlavan.util.BlockStateList;
import catlavan.util.KeyValuePair;
import catlavan.util.OptiFineForgeCompat;
import catlavan.util.Reflector;
import java.util.BitSet;
import java.util.List;
import java.util.Random;
import java.util.function.Supplier;

public class Чн implements Supplier {
   Цт blockColors;
   boolean forgeModelData = Reflector.forgeHooksClass.isResolved();
   static float aoLightValueOpaque = 0.19999999F;
   Аж[] OVERLAY_LAYERS;
   static ThreadLocal CACHE_COMBINED_LIGHT;
   static boolean separateAoLightValue = false;
   BlockLightmapHelper LIGHT_CACHE_OF;

   private void renderQuadSmooth(
      В8 var1,
      йщ var2,
      цМ var3,
      5г var4,
      KeyValuePair var5,
      зЦ var6,
      float var7,
      float var8,
      float var9,
      float var10,
      int var11,
      int var12,
      int var13,
      int var14,
      int var15,
      BlockRenderContext var16
   ) {
      int var17 = CustomColors.getBlockQuadColor(var6, var2, var1, var3, var16);
      float var18;
      float var19;
      float var20;
      if (!var6.hasTintIndex() && var17 == -1) {
         var18 = 1.0F;
         var19 = 1.0F;
         var20 = 1.0F;
      } else {
         int var21 = var17 != -1 ? var17 : this.blockColors.getColor(var2, var1, var3, var6.getTintIndex());
         var18 = (float)(var21 >> 16 & 0xFF) / 255.0F;
         var19 = (float)(var21 >> 8 & 0xFF) / 255.0F;
         var20 = (float)(var21 & 0xFF) / 255.0F;
      }

      var4.Х(var5, var6, var4.getTempFloat4(var7, var8, var9, var10), var18, var19, var20, var4.getTempInt4(var11, var12, var13, var14), var15, true);
   }

   public boolean renderModel(В8 var1, УI var2, йщ var3, цМ var4, MatrixStack var5, 5г var6, boolean var7, Random var8, long var9, int var11, ДI var12) {
      boolean var13 = 西ж.isAmbientOcclusionEnabled() && OptiFineForgeCompat.getBlockLightValue(var3, var1, var4) == 0 && var2.isAmbientOcclusion();
      if (this.forgeModelData) {
         var12 = var2.getModelData(var1, var4, var3, var12);
      }

      Ды var14 = var3.getOffset(var1, var4);
      var5.translate(var14.x, var14.y, var14.z);
      if (Config.isShaders()) {
         ExtendedVertexBuilder.injectLightmapVertex(var3, var6);
      }

      if (!Config.isAlternateBlocks()) {
         var9 = 0L;
      }

      BlockRenderContext var15 = var6.getRenderEnv(var3, var4);
      var2 = яЗ.1(var2, var3, var15);
      boolean var16 = var13
         ? this.renderModelSmooth(var1, var2, var3, var4, var5, var6, var7, var8, var9, var11, var12)
         : this.renderModelFlat(var1, var2, var3, var4, var5, var6, var7, var8, var9, var11, var12);
      if (var16) {
         this.renderOverlayModels(var1, var2, var3, var4, var5, var6, var11, var7, var8, var9, var15, var13, var14);
      }

      if (Config.isShaders()) {
         ExtendedVertexBuilder.clearVertexBuilder(var6);
      }

      return var16;
   }

   public static float fixAoLightValue(float var0) {
      return var0 == 0.2F ? aoLightValueOpaque : var0;
   }

   private void renderOverlayModels(
      В8 var1,
      УI var2,
      йщ var3,
      цМ var4,
      MatrixStack var5,
      5г var6,
      int var7,
      boolean var8,
      Random var9,
      long var10,
      BlockRenderContext var12,
      boolean var13,
      Ды var14
   ) {
      if (var12.hasOverlay()) {
         for (int var15 = 0; var15 < OVERLAY_LAYERS.length; var15++) {
            Аж var16 = OVERLAY_LAYERS[var15];
            BlockStateList var17 = var12.getRenderTypeBuffer(var16);
            if (var17.size() > 0) {
               фч var18 = var12.getRenderLayer();
               if (var18 != null) {
                  ЖБ var19 = var18.getBuilder(var16);
                  if (!var19.isDrawing()) {
                     var19.begin(7, лМ.BLOCK);
                  }

                  for (int var20 = 0; var20 < var17.size(); var20++) {
                     зЦ var21 = var17.getPos(var20);
                     List var22 = var17.asSingletonList(var21);
                     йщ var23 = var17.getState(var20);
                     if (var21.getQuadEmissive() != null) {
                        var17.add(var21.getQuadEmissive(), var23);
                     }

                     var12.setBlockContext(var23, var4);
                     if (var13) {
                        this.renderQuadsSmooth(var1, var23, var4, var5, var19, var22, var7, var12);
                     } else {
                        int var24 = Б弟.getPackedLightmapCoords(var1, var23, var4.offset(var21.getFace()));
                        this.renderQuadsFlat(var1, var23, var4, var24, var7, false, var5, var19, var22, var12);
                     }
                  }
               }

               var17.clear();
            }
         }
      }

      if (Config.isBetterSnow() && !var12.isFluid() && SnowLayerHelper.shouldRenderSnowWorld(var1, var3, var4)) {
         УI var25 = SnowLayerHelper.getSnowModel();
         йщ var26 = SnowLayerHelper.getSnowBlockState();
         var5.translate(-var14.x, -var14.y, -var14.z);
         this.renderModel(var1, var25, var26, var4, var5, var6, var8, var9, var10, var7);
      }
   }

   public static void disableCache() {
      ((цХ)CACHE_COMBINED_LIGHT.get()).disable();
   }

   private void fillQuadBounds(В8 var1, йщ var2, цМ var3, int[] var4, 弟l var5, float[] var6, BitSet var7) {
      float var8 = 32.0F;
      float var9 = 32.0F;
      float var10 = 32.0F;
      float var11 = -32.0F;
      float var12 = -32.0F;
      float var13 = -32.0F;
      int var14 = var4.length / 4;

      for (int var15 = 0; var15 < 4; var15++) {
         float var16 = Float.intBitsToFloat(var4[var15 * var14]);
         float var17 = Float.intBitsToFloat(var4[var15 * var14 + 1]);
         float var18 = Float.intBitsToFloat(var4[var15 * var14 + 2]);
         var8 = Math.min(var8, var16);
         var9 = Math.min(var9, var17);
         var10 = Math.min(var10, var18);
         var11 = Math.max(var11, var16);
         var12 = Math.max(var12, var17);
         var13 = Math.max(var13, var18);
      }

      if (var6 != null) {
         var6[弟l.WEST.getIndex()] = var8;
         var6[弟l.EAST.getIndex()] = var11;
         var6[弟l.DOWN.getIndex()] = var9;
         var6[弟l.UP.getIndex()] = var12;
         var6[弟l.NORTH.getIndex()] = var10;
         var6[弟l.SOUTH.getIndex()] = var13;
         int var19 = 弟l.VALUES.length;
         var6[弟l.WEST.getIndex() + var19] = 1.0F - var8;
         var6[弟l.EAST.getIndex() + var19] = 1.0F - var11;
         var6[弟l.DOWN.getIndex() + var19] = 1.0F - var9;
         var6[弟l.UP.getIndex() + var19] = 1.0F - var12;
         var6[弟l.NORTH.getIndex() + var19] = 1.0F - var10;
         var6[弟l.SOUTH.getIndex() + var19] = 1.0F - var13;
      }

      float var20 = 1.0E-4F;
      float var21 = 0.9999F;
      switch (ги.$SwitchMap$net$minecraft$util$Direction[var5.ordinal()]) {
         case 1:
            var7.set(1, var8 >= 1.0E-4F || var10 >= 1.0E-4F || var11 <= 0.9999F || var13 <= 0.9999F);
            var7.set(0, var9 == var12 && (var9 < 1.0E-4F || var2.hasOpaqueCollisionShape(var1, var3)));
            break;
         case 2:
            var7.set(1, var8 >= 1.0E-4F || var10 >= 1.0E-4F || var11 <= 0.9999F || var13 <= 0.9999F);
            var7.set(0, var9 == var12 && (var12 > 0.9999F || var2.hasOpaqueCollisionShape(var1, var3)));
            break;
         case 3:
            var7.set(1, var8 >= 1.0E-4F || var9 >= 1.0E-4F || var11 <= 0.9999F || var12 <= 0.9999F);
            var7.set(0, var10 == var13 && (var10 < 1.0E-4F || var2.hasOpaqueCollisionShape(var1, var3)));
            break;
         case 4:
            var7.set(1, var8 >= 1.0E-4F || var9 >= 1.0E-4F || var11 <= 0.9999F || var12 <= 0.9999F);
            var7.set(0, var10 == var13 && (var13 > 0.9999F || var2.hasOpaqueCollisionShape(var1, var3)));
            break;
         case 5:
            var7.set(1, var9 >= 1.0E-4F || var10 >= 1.0E-4F || var12 <= 0.9999F || var13 <= 0.9999F);
            var7.set(0, var8 == var11 && (var8 < 1.0E-4F || var2.hasOpaqueCollisionShape(var1, var3)));
            break;
         case 6:
            var7.set(1, var9 >= 1.0E-4F || var10 >= 1.0E-4F || var12 <= 0.9999F || var13 <= 0.9999F);
            var7.set(0, var8 == var11 && (var11 > 0.9999F || var2.hasOpaqueCollisionShape(var1, var3)));
      }
   }

   public static void updateAoLightValue() {
      aoLightValueOpaque = 1.0F - Config.getAoLevelCombined() * 0.8F;
      separateAoLightValue = Config.isShaders() && ShadersRender.isFabulous();
   }

   private static void renderModelBrightnessColorQuads(KeyValuePair var0, 5г var1, float var2, float var3, float var4, List var5, int var6, int var7) {
      boolean var8 = EmissiveTextureManager.isEmissiveEnabled();

      for (зЦ var10 : var5) {
         if (var8) {
            var10 = EmissiveTextureManager.resolveEmissiveQuad(var10);
            if (var10 == null) {
               continue;
            }
         }

         float var11;
         float var12;
         float var13;
         if (var10.hasTintIndex()) {
            var11 = УХ.clamp(var2, 0.0F, 1.0F);
            var12 = УХ.clamp(var3, 0.0F, 1.0F);
            var13 = УХ.clamp(var4, 0.0F, 1.0F);
         } else {
            var11 = 1.0F;
            var12 = 1.0F;
            var13 = 1.0F;
         }

         var1.Х(var0, var10, var11, var12, var13, var6, var7);
      }
   }

   public boolean renderModelFlat(В8 var1, УI var2, йщ var3, цМ var4, MatrixStack var5, 5г var6, boolean var7, Random var8, long var9, int var11, ДI var12) {
      boolean var13 = false;
      BlockRenderContext var14 = var6.getRenderEnv(var3, var4);
      Аж var15 = var6.getRenderType();

      for (弟l var19 : 弟l.VALUES) {
         if (!var7 || ки.1(var3, var1, var4, var19, var14)) {
            var8.setSeed(var9);
            List var20 = this.forgeModelData ? var2.getQuads(var3, var19, var8, var12) : var2.getQuads(var3, var19, var8);
            int var21 = Б弟.getPackedLightmapCoords(var1, var3, var4.offset(var19));
            var20 = яЗ.1(var20, var1, var3, var4, var19, var15, var9, var14);
            this.renderQuadsFlat(var1, var3, var4, var21, var11, false, var5, var6, var20, var14);
            var13 = true;
         }
      }

      var8.setSeed(var9);
      List var22 = this.forgeModelData ? var2.getQuads(var3, (弟l)null, var8, var12) : var2.getQuads(var3, (弟l)null, var8);
      if (!var22.isEmpty()) {
         var22 = яЗ.1(var22, var1, var3, var4, (弟l)null, var15, var9, var14);
         this.renderQuadsFlat(var1, var3, var4, -1, var11, true, var5, var6, var22, var14);
         var13 = true;
      }

      return var13;
   }

   private void renderQuadsFlat(В8 var1, йщ var2, цМ var3, int var4, int var5, boolean var6, MatrixStack var7, 5г var8, List var9, BlockRenderContext var10) {
      BitSet var11 = var10.getStateFlags();
      int var12 = var9.size();

      for (int var13 = 0; var13 < var12; var13++) {
         зЦ var14 = (зЦ)var9.get(var13);
         if (var6) {
            this.fillQuadBounds(var1, var2, var3, var14.getVertexData(), var14.getFace(), (float[])null, var11);
            цМ var15 = var11.get(0) ? var3.offset(var14.getFace()) : var3;
            var4 = Б弟.getPackedLightmapCoords(var1, var2, var15);
         }

         if (var14.getSprite().isSpriteEmissive) {
            var4 = 4Щ.MAX_BRIGHTNESS;
         }

         float var16 = var1.func_230487_a_(var14.getFace(), var14.applyDiffuseLighting());
         this.renderQuadSmooth(var1, var2, var3, var8, var7.peek(), var14, var16, var16, var16, var16, var4, var4, var4, var4, var5, var10);
      }
   }

   public boolean renderModelSmooth(В8 var1, УI var2, йщ var3, цМ var4, MatrixStack var5, 5г var6, boolean var7, Random var8, long var9, int var11, ДI var12) {
      boolean var13 = false;
      BlockRenderContext var14 = var6.getRenderEnv(var3, var4);
      Аж var15 = var6.getRenderType();

      for (弟l var19 : 弟l.VALUES) {
         if (!var7 || ки.1(var3, var1, var4, var19, var14)) {
            var8.setSeed(var9);
            List var20 = this.forgeModelData ? var2.getQuads(var3, var19, var8, var12) : var2.getQuads(var3, var19, var8);
            var20 = яЗ.1(var20, var1, var3, var4, var19, var15, var9, var14);
            this.renderQuadsSmooth(var1, var3, var4, var5, var6, var20, var11, var14);
            var13 = true;
         }
      }

      var8.setSeed(var9);
      List var21 = this.forgeModelData ? var2.getQuads(var3, (弟l)null, var8, var12) : var2.getQuads(var3, (弟l)null, var8);
      if (!var21.isEmpty()) {
         var21 = яЗ.1(var21, var1, var3, var4, (弟l)null, var15, var9, var14);
         this.renderQuadsSmooth(var1, var3, var4, var5, var6, var21, var11, var14);
         var13 = true;
      }

      return var13;
   }

   public static boolean isSeparateAoLightValue() {
      return separateAoLightValue;
   }

   public Чн(Цт var1) {
      this.blockColors = var1;
   }

   public boolean renderModelFlat(В8 var1, УI var2, йщ var3, цМ var4, MatrixStack var5, 5г var6, boolean var7, Random var8, long var9, int var11) {
      return this.renderModelFlat(var1, var2, var3, var4, var5, var6, var7, var8, var9, var11, й.INSTANCE);
   }

   public boolean renderModelSmooth(В8 var1, УI var2, йщ var3, цМ var4, MatrixStack var5, 5г var6, boolean var7, Random var8, long var9, int var11) {
      return this.renderModelSmooth(var1, var2, var3, var4, var5, var6, var7, var8, var9, var11, й.INSTANCE);
   }

   public static void enableCache() {
      ((цХ)CACHE_COMBINED_LIGHT.get()).enable();
   }

   public boolean renderModel(В8 var1, УI var2, йщ var3, цМ var4, MatrixStack var5, 5г var6, boolean var7, Random var8, long var9, int var11) {
      return this.renderModel(var1, var2, var3, var4, var5, var6, var7, var8, var9, var11, й.INSTANCE);
   }

   public static void _73/* $VF was: 873*/() {
      CACHE_COMBINED_LIGHT = ThreadLocal.withInitial(() -> new цХ());
      aoLightValueOpaque = 0.2F;
      separateAoLightValue = false;
      LIGHT_CACHE_OF = new BlockLightmapHelper();
      OVERLAY_LAYERS = new Аж[]{RenderLayerCache.cutout, RenderLayerCache.cutoutMipped, RenderLayerCache.translucent};
   }

   private void renderQuadsSmooth(В8 var1, йщ var2, цМ var3, MatrixStack var4, 5г var5, List var6, int var7, BlockRenderContext var8) {
      float[] var9 = var8.getQuadUvData();
      BitSet var10 = var8.getStateFlags();
      вТ var11 = var8.getBlockColors();
      int var12 = var6.size();

      for (int var13 = 0; var13 < var12; var13++) {
         зЦ var14 = (зЦ)var6.get(var13);
         this.fillQuadBounds(var1, var2, var3, var14.getVertexData(), var14.getFace(), var9, var10);
         var11.renderBlockModel(var1, var2, var3, var14.getFace(), var9, var10, var14.applyDiffuseLighting());
         if (var14.getSprite().isSpriteEmissive) {
            var11.setMaxBlockLight();
         }

         this.renderQuadSmooth(
            var1,
            var2,
            var3,
            var5,
            var4.peek(),
            var14,
            var11.vertexColorMultiplier[0],
            var11.vertexColorMultiplier[1],
            var11.vertexColorMultiplier[2],
            var11.vertexColorMultiplier[3],
            var11.vertexBrightness[0],
            var11.vertexBrightness[1],
            var11.vertexBrightness[2],
            var11.vertexBrightness[3],
            var7,
            var8
         );
      }
   }

   public void renderModel(KeyValuePair var1, 5г var2, йщ var3, УI var4, float var5, float var6, float var7, int var8, int var9, ДI var10) {
      Random var11 = new Random();
      long var12 = 42L;

      for (弟l var17 : 弟l.VALUES) {
         var11.setSeed(42L);
         if (this.forgeModelData) {
            renderModelBrightnessColorQuads(var1, var2, var5, var6, var7, var4.getQuads(var3, var17, var11, var10), var8, var9);
         } else {
            renderModelBrightnessColorQuads(var1, var2, var5, var6, var7, var4.getQuads(var3, var17, var11), var8, var9);
         }
      }

      var11.setSeed(42L);
      if (this.forgeModelData) {
         renderModelBrightnessColorQuads(var1, var2, var5, var6, var7, var4.getQuads(var3, (弟l)null, var11, var10), var8, var9);
      } else {
         renderModelBrightnessColorQuads(var1, var2, var5, var6, var7, var4.getQuads(var3, (弟l)null, var11), var8, var9);
      }
   }

   public void renderModelBrightnessColor(KeyValuePair var1, 5г var2, йщ var3, УI var4, float var5, float var6, float var7, int var8, int var9) {
      this.renderModel(var1, var2, var3, var4, var5, var6, var7, var8, var9, й.INSTANCE);
   }
}
