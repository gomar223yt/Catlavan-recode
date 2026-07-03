package sg;

import catlavan.lib.optifine.Config;
import catlavan.lib.optifine.ConnectedTextureManager;
import catlavan.lib.optifine.NaturalTexturesManager;
import catlavan.module.render.SmartLeavesModelHandler;
import catlavan.render.BetterGrassRenderer;
import catlavan.render.BlockRenderContext;
import catlavan.render.RenderLayerCache;
import com.google.common.collect.ImmutableList;
import java.util.List;

public class яЗ implements Зц {
   List П;

   public static void Мж() {
      П = ImmutableList.of();
   }

   public static УI _/* $VF was: 1*/(УI var0, йщ var1, BlockRenderContext var2) {
      if (var2.isTransparentBlock()) {
         var0 = SmartLeavesModelHandler.getModelForState(var0, var1);
      }

      return var0;
   }

   public static List _/* $VF was: 1*/(List var0, В8 var1, йщ var2, цМ var3, 弟l var4, Аж var5, long var6, BlockRenderContext var8) {
      if (var4 != null) {
         if (var8.isTransparentBlock() && SmartLeavesModelHandler.isSameLeafBlock(var1.getBlockState(var3.offset(var4)), var2)) {
            return П;
         }

         if (!var8.isFluidList(var0) && Config.isSmoke()) {
            var0 = BetterGrassRenderer.getMyceliumSideQuads(var1, var2, var3, var4, var0);
         }
      }

      List var9 = var8.getQuadList();
      var9.clear();

      for (int var10 = 0; var10 < var0.size(); var10++) {
         зЦ var11 = (зЦ)var0.get(var10);
         зЦ[] var12 = 1(var11, var1, var2, var3, var4, var6, var8);
         if (var10 == 0 && var0.size() == 1 && var12.length == 1 && var12[0] == var11 && var11.getQuadEmissive() == null) {
            return var0;
         }

         for (int var13 = 0; var13 < var12.length; var13++) {
            зЦ var14 = var12[var13];
            var9.add(var14);
            if (var14.getQuadEmissive() != null) {
               var8.getRenderTypeBuffer(1(var5)).add(var14.getQuadEmissive(), var2);
               var8.setHasOverlay(true);
            }
         }
      }

      return var9;
   }

   private static Аж _/* $VF was: 1*/(Аж var0) {
      return var0 != null && var0 != RenderLayerCache.solid ? var0 : RenderLayerCache.cutoutMipped;
   }

   private static зЦ[] _/* $VF was: 1*/(зЦ var0, В8 var1, йщ var2, цМ var3, 弟l var4, long var5, BlockRenderContext var7) {
      if (var7.isFluidBlock(var0)) {
         return var7.setQuad1(var0);
      } else {
         зЦ var8 = var0;
         if (Config.isConnectedTextures()) {
            зЦ[] var9 = ConnectedTextureManager.getCtmQuadsBlockChunk(var1, var2, var3, var0, var7);
            if (var9.length != 1 || var9[0] != var0) {
               return var9;
            }
         }

         if (Config.isNaturalTextures()) {
            var0 = NaturalTexturesManager.getVariantQuad(var3, var0);
            if (var0 != var8) {
               return var7.setQuad1(var0);
            }
         }

         return var7.setQuad1(var0);
      }
   }
}
