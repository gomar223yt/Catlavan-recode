package sg;

import catlavan.lib.optifine.Config;
import catlavan.render.BlockRenderContext;
import catlavan.render.CustomColors;
import catlavan.render.ExtendedVertexBuilder;
import catlavan.render.ShadersRender;
import catlavan.util.Reflector;
import com.google.gson.JsonDeserializer;

public class д3 implements JsonDeserializer {
   Фн[] atlasSpritesLava = new Фн[2];
   Фн[] atlasSpritesWater = new Фн[2];
   Фн atlasSpriteWaterOverlay;

   public boolean render(В8 var1, цМ var2, 5г var3, Сй var4) {
      йщ var5 = var4.getBlockState();
      if (Config.isShaders()) {
         ExtendedVertexBuilder.injectLightmapVertex(var5, var3);
      }

      boolean var7 = var4.isTagged(оI.LAVA);
      Фн[] var8 = var7 ? this.atlasSpritesLava : this.atlasSpritesWater;
      йщ var9 = var1.getBlockState(var2);
      if (Reflector.forgeHooksClientDrawScreen.3ч()) {
         Фн[] var10 = (Фн[])Reflector.invokeStaticObject(Reflector.forgeHooksClientDrawScreen, var1, var2, var4);
         if (var10 != null) {
            var8 = var10;
         }
      }

      BlockRenderContext var70 = var3.getRenderEnv(var5, var2);
      int var11 = -1;
      float var12 = 1.0F;
      if (Reflector.iForgeBlockStateHasTileEntity.3ч()) {
         Object var13 = Reflector.invokeObject(var4.getFluid(), Reflector.iForgeBlockStateHasTileEntity);
         if (var13 != null && Reflector.iForgeEntityIsMultipartEntity.3ч()) {
            var11 = Reflector.invokeInt(var13, Reflector.iForgeEntityIsMultipartEntity, var1, var2);
            var12 = (float)(var11 >> 24 & 0xFF) / 255.0F;
         }
      }

      boolean var71 = !isAdjacentFluidSameAs(var1, var2, 弟l.UP, var4);
      boolean var14 = func_239281_a_(var1, var2, var4, var9, 弟l.DOWN) && !func_239283_a_(var1, var2, 弟l.DOWN, 0.8888889F);
      boolean var15 = func_239281_a_(var1, var2, var4, var9, 弟l.NORTH);
      boolean var16 = func_239281_a_(var1, var2, var4, var9, 弟l.SOUTH);
      boolean var17 = func_239281_a_(var1, var2, var4, var9, 弟l.WEST);
      boolean var18 = func_239281_a_(var1, var2, var4, var9, 弟l.EAST);
      if (!var71 && !var14 && !var18 && !var17 && !var15 && !var16) {
         boolean var69 = false;
         if (Config.isShaders()) {
            ExtendedVertexBuilder.clearVertexBuilder(var3);
         }

         return var69;
      } else {
         if (var11 < 0) {
            var11 = CustomColors.getWaterBlockColor(var1, var5, var2, var70);
         }

         float var19 = (float)(var11 >> 16 & 0xFF) / 255.0F;
         float var20 = (float)(var11 >> 8 & 0xFF) / 255.0F;
         float var21 = (float)(var11 & 0xFF) / 255.0F;
         boolean var6 = false;
         float var22 = var1.func_230487_a_(弟l.DOWN, true);
         float var23 = var1.func_230487_a_(弟l.UP, true);
         float var24 = var1.func_230487_a_(弟l.NORTH, true);
         float var25 = var1.func_230487_a_(弟l.WEST, true);
         float var26 = this.getFluidHeight(var1, var2, var4.getFluid());
         float var27 = this.getFluidHeight(var1, var2.south(), var4.getFluid());
         float var28 = this.getFluidHeight(var1, var2.east().south(), var4.getFluid());
         float var29 = this.getFluidHeight(var1, var2.east(), var4.getFluid());
         double var30 = (double)(var2.getX() & 15);
         double var32 = (double)(var2.getY() & 15);
         double var34 = (double)(var2.getZ() & 15);
         if (Config.isRenderRegions()) {
            int var36 = var2.getX() >> 4 << 4;
            int var37 = var2.getY() >> 4 << 4;
            int var38 = var2.getZ() >> 4 << 4;
            byte var39 = 8;
            int var40 = var36 >> var39 << var39;
            int var41 = var38 >> var39 << var39;
            int var42 = var36 - var40;
            int var43 = var38 - var41;
            var30 += (double)var42;
            var32 += (double)var37;
            var34 += (double)var43;
         }

         if (Config.isShaders() && ShadersRender.hasTangent) {
            var3.setMidBlock((float)(var30 + 0.5), (float)(var32 + 0.5), (float)(var34 + 0.5));
         }

         float var72 = 0.001F;
         float var73 = var14 ? 0.001F : 0.0F;
         if (var71 && !func_239283_a_(var1, var2, 弟l.UP, Math.min(Math.min(var26, var27), Math.min(var28, var29)))) {
            var6 = true;
            var26 -= 0.001F;
            var27 -= 0.001F;
            var28 -= 0.001F;
            var29 -= 0.001F;
            Ды var74 = var4.getFlow(var1, var2);
            float var44;
            float var45;
            float var46;
            float var77;
            float var81;
            float var85;
            float var89;
            float var92;
            if (var74.x == 0.0 && var74.z == 0.0) {
               Фн var103 = var8[0];
               var3.setSprite(var103);
               var89 = var103.getInterpolatedU(0.0);
               var77 = var103.getInterpolatedV(0.0);
               var92 = var89;
               var46 = var103.getInterpolatedV(16.0);
               var44 = var103.getInterpolatedU(16.0);
               var81 = var46;
               var45 = var44;
               var85 = var77;
            } else {
               Фн var47 = var8[1];
               var3.setSprite(var47);
               float var48 = (float)УХ.atan2(var74.z, var74.x) - (float) (Math.PI / 2);
               float var49 = УХ.sin(var48) * 0.25F;
               float var50 = УХ.cos(var48) * 0.25F;
               float var51 = 8.0F;
               var89 = var47.getInterpolatedU((double)(8.0F + (-var50 - var49) * 16.0F));
               var77 = var47.getInterpolatedV((double)(8.0F + (-var50 + var49) * 16.0F));
               var92 = var47.getInterpolatedU((double)(8.0F + (-var50 + var49) * 16.0F));
               var46 = var47.getInterpolatedV((double)(8.0F + (var50 + var49) * 16.0F));
               var44 = var47.getInterpolatedU((double)(8.0F + (var50 + var49) * 16.0F));
               var81 = var47.getInterpolatedV((double)(8.0F + (var50 - var49) * 16.0F));
               var45 = var47.getInterpolatedU((double)(8.0F + (var50 - var49) * 16.0F));
               var85 = var47.getInterpolatedV((double)(8.0F + (-var50 - var49) * 16.0F));
            }

            float var104 = (var89 + var92 + var44 + var45) / 4.0F;
            float var106 = (var77 + var46 + var81 + var85) / 4.0F;
            float var107 = (float)var8[0].getWidth() / (var8[0].getMaxU() - var8[0].getMinU());
            float var109 = (float)var8[0].getHeight() / (var8[0].getMaxV() - var8[0].getMinV());
            float var111 = 4.0F / Math.max(var109, var107);
            var89 = УХ.lerp(var111, var89, var104);
            var92 = УХ.lerp(var111, var92, var104);
            var44 = УХ.lerp(var111, var44, var104);
            var45 = УХ.lerp(var111, var45, var104);
            var77 = УХ.lerp(var111, var77, var106);
            var46 = УХ.lerp(var111, var46, var106);
            var81 = УХ.lerp(var111, var81, var106);
            var85 = УХ.lerp(var111, var85, var106);
            int var52 = this.getCombinedAverageLight(var1, var2);
            float var53 = var23 * var19;
            float var54 = var23 * var20;
            float var55 = var23 * var21;
            this.vertexVanilla(var3, var30 + 0.0, var32 + (double)var26, var34 + 0.0, var53, var54, var55, var12, var89, var77, var52);
            this.vertexVanilla(var3, var30 + 0.0, var32 + (double)var27, var34 + 1.0, var53, var54, var55, var12, var92, var46, var52);
            this.vertexVanilla(var3, var30 + 1.0, var32 + (double)var28, var34 + 1.0, var53, var54, var55, var12, var44, var81, var52);
            this.vertexVanilla(var3, var30 + 1.0, var32 + (double)var29, var34 + 0.0, var53, var54, var55, var12, var45, var85, var52);
            if (var4.shouldRenderSides(var1, var2.up())) {
               this.vertexVanilla(var3, var30 + 0.0, var32 + (double)var26, var34 + 0.0, var53, var54, var55, var12, var89, var77, var52);
               this.vertexVanilla(var3, var30 + 1.0, var32 + (double)var29, var34 + 0.0, var53, var54, var55, var12, var45, var85, var52);
               this.vertexVanilla(var3, var30 + 1.0, var32 + (double)var28, var34 + 1.0, var53, var54, var55, var12, var44, var81, var52);
               this.vertexVanilla(var3, var30 + 0.0, var32 + (double)var27, var34 + 1.0, var53, var54, var55, var12, var92, var46, var52);
            }
         }

         if (var14) {
            var3.setSprite(var8[0]);
            float var75 = var8[0].getMinU();
            float var79 = var8[0].getMaxU();
            float var83 = var8[0].getMinV();
            float var87 = var8[0].getMaxV();
            int var91 = this.getCombinedAverageLight(var1, var2.down());
            float var94 = var1.func_230487_a_(弟l.DOWN, true);
            float var97 = var94 * var19;
            float var99 = var94 * var20;
            float var102 = var94 * var21;
            this.vertexVanilla(var3, var30, var32 + (double)var73, var34 + 1.0, var97, var99, var102, var12, var75, var87, var91);
            this.vertexVanilla(var3, var30, var32 + (double)var73, var34, var97, var99, var102, var12, var75, var83, var91);
            this.vertexVanilla(var3, var30 + 1.0, var32 + (double)var73, var34, var97, var99, var102, var12, var79, var83, var91);
            this.vertexVanilla(var3, var30 + 1.0, var32 + (double)var73, var34 + 1.0, var97, var99, var102, var12, var79, var87, var91);
            var6 = true;
         }

         for (int var76 = 0; var76 < 4; var76++) {
            float var80;
            float var84;
            double var88;
            double var95;
            double var100;
            double var105;
            弟l var108;
            boolean var110;
            if (var76 == 0) {
               var80 = var26;
               var84 = var29;
               var88 = var30;
               var100 = var30 + 1.0;
               var95 = var34 + 0.001F;
               var105 = var34 + 0.001F;
               var108 = 弟l.NORTH;
               var110 = var15;
            } else if (var76 == 1) {
               var80 = var28;
               var84 = var27;
               var88 = var30 + 1.0;
               var100 = var30;
               var95 = var34 + 1.0 - 0.001F;
               var105 = var34 + 1.0 - 0.001F;
               var108 = 弟l.SOUTH;
               var110 = var16;
            } else if (var76 == 2) {
               var80 = var27;
               var84 = var26;
               var88 = var30 + 0.001F;
               var100 = var30 + 0.001F;
               var95 = var34 + 1.0;
               var105 = var34;
               var108 = 弟l.WEST;
               var110 = var17;
            } else {
               var80 = var29;
               var84 = var28;
               var88 = var30 + 1.0 - 0.001F;
               var100 = var30 + 1.0 - 0.001F;
               var95 = var34;
               var105 = var34 + 1.0;
               var108 = 弟l.EAST;
               var110 = var18;
            }

            if (var110 && !func_239283_a_(var1, var2, var108, Math.max(var80, var84))) {
               var6 = true;
               цМ var112 = var2.offset(var108);
               Фн var113 = var8[1];
               float var114 = 0.0F;
               float var116 = 0.0F;
               boolean var118 = !var7;
               if (Reflector.iForgeBlockStateGetStateAtViewpoint.3ч()) {
                  var118 = var8[2] != null;
               }

               if (var118) {
                  йщ var56 = var1.getBlockState(var112);
                  Лм var57 = var56.getBlock();
                  boolean var58 = false;
                  if (Reflector.iForgeBlockStateGetStateAtViewpoint.3ч()) {
                     var58 = Reflector.invokeBoolean(var56, Reflector.iForgeBlockStateGetStateAtViewpoint, var1, var112, var4);
                  }

                  if (var58 || var57 instanceof зъ || var57 instanceof ац || var57 == Рщ.BEACON) {
                     var113 = this.atlasSpriteWaterOverlay;
                  }

                  if (var57 == Рщ.FARMLAND || var57 == Рщ.GRASS_PATH) {
                     var114 = 0.9375F;
                     var116 = 0.9375F;
                  }

                  if (var57 instanceof ЮЧ) {
                     ЮЧ var59 = (ЮЧ)var57;
                     if (var56.get(ЮЧ.TYPE) == Юш.BOTTOM) {
                        var114 = 0.5F;
                        var116 = 0.5F;
                     }
                  }
               }

               var3.setSprite(var113);
               if (!(var80 <= var114) || !(var84 <= var116)) {
                  var114 = Math.min(var114, var80);
                  var116 = Math.min(var116, var84);
                  if (var114 > var72) {
                     var114 -= var72;
                  }

                  if (var116 > var72) {
                     var116 -= var72;
                  }

                  float var119 = var113.getInterpolatedV((double)((1.0F - var114) * 16.0F * 0.5F));
                  float var120 = var113.getInterpolatedV((double)((1.0F - var116) * 16.0F * 0.5F));
                  float var121 = var113.getInterpolatedU(0.0);
                  float var122 = var113.getInterpolatedU(8.0);
                  float var60 = var113.getInterpolatedV((double)((1.0F - var80) * 16.0F * 0.5F));
                  float var61 = var113.getInterpolatedV((double)((1.0F - var84) * 16.0F * 0.5F));
                  float var62 = var113.getInterpolatedV(8.0);
                  int var63 = this.getCombinedAverageLight(var1, var112);
                  float var64 = var76 < 2 ? var1.func_230487_a_(弟l.NORTH, true) : var1.func_230487_a_(弟l.WEST, true);
                  float var65 = 1.0F * var64 * var19;
                  float var66 = 1.0F * var64 * var20;
                  float var67 = 1.0F * var64 * var21;
                  this.vertexVanilla(var3, var88, var32 + (double)var80, var95, var65, var66, var67, var12, var121, var60, var63);
                  this.vertexVanilla(var3, var100, var32 + (double)var84, var105, var65, var66, var67, var12, var122, var61, var63);
                  this.vertexVanilla(var3, var100, var32 + (double)var73, var105, var65, var66, var67, var12, var122, var120, var63);
                  this.vertexVanilla(var3, var88, var32 + (double)var73, var95, var65, var66, var67, var12, var121, var119, var63);
                  if (var113 != this.atlasSpriteWaterOverlay) {
                     this.vertexVanilla(var3, var88, var32 + (double)var73, var95, var65, var66, var67, var12, var121, var119, var63);
                     this.vertexVanilla(var3, var100, var32 + (double)var73, var105, var65, var66, var67, var12, var122, var120, var63);
                     this.vertexVanilla(var3, var100, var32 + (double)var84, var105, var65, var66, var67, var12, var122, var61, var63);
                     this.vertexVanilla(var3, var88, var32 + (double)var80, var95, var65, var66, var67, var12, var121, var60, var63);
                  }
               }
            }
         }

         var3.setSprite((Фн)null);
         if (Config.isShaders()) {
            ExtendedVertexBuilder.clearVertexBuilder(var3);
         }

         return var6;
      }
   }

   private static boolean isAdjacentFluidSameAs(O0 var0, цМ var1, 弟l var2, Сй var3) {
      цМ var4 = var1.offset(var2);
      Сй var5 = var0.getFluidState(var4);
      return var5.getFluid().isEquivalentTo(var3.getFluid());
   }

   private int getCombinedAverageLight(В8 var1, цМ var2) {
      int var3 = Б弟.getCombinedLight(var1, var2);
      int var4 = Б弟.getCombinedLight(var1, var2.up());
      int var5 = var3 & 0xFF;
      int var6 = var4 & 0xFF;
      int var7 = var3 >> 16 & 0xFF;
      int var8 = var4 >> 16 & 0xFF;
      return (var5 > var6 ? var5 : var6) | (var7 > var8 ? var7 : var8) << 16;
   }

   private static boolean func_239282_a_(O0 var0, цМ var1, йщ var2, 弟l var3) {
      return func_239284_a_(var0, var3.getOpposite(), 1.0F, var1, var2);
   }

   private static boolean func_239284_a_(O0 var0, 弟l var1, float var2, цМ var3, йщ var4) {
      if (var4.isSolid()) {
         9Ы var5 = OЯ.create(0.0, 0.0, 0.0, 1.0, (double)var2, 1.0);
         9Ы var6 = var4.getRenderShapeTrue(var0, var3);
         return OЯ.isCubeSideCovered(var5, var6, var1);
      } else {
         return false;
      }
   }

   private static boolean func_239283_a_(O0 var0, цМ var1, 弟l var2, float var3) {
      цМ var4 = var1.offset(var2);
      йщ var5 = var0.getBlockState(var4);
      return func_239284_a_(var0, var2, var3, var4, var5);
   }

   private void vertexVanilla(5г var1, double var2, double var4, double var6, float var8, float var9, float var10, float var11, float var12, int var13) {
      var1.pos(var2, var4, var6).Х(var8, var9, var10, 1.0F).tex(var11, var12).О(var13).normal(0.0F, 1.0F, 0.0F).endVertex();
   }

   protected void initAtlasSprites() {
      this.atlasSpritesLava[0] = 西ж.getInstance().getModelManager().getBlockModelShapes().getModel(Рщ.LAVA.getDefaultState()).getParticleTexture();
      this.atlasSpritesLava[1] = 必Т.LOCATION_LAVA_FLOW.getSprite();
      this.atlasSpritesWater[0] = 西ж.getInstance().getModelManager().getBlockModelShapes().getModel(Рщ.WATER.getDefaultState()).getParticleTexture();
      this.atlasSpritesWater[1] = 必Т.LOCATION_WATER_FLOW.getSprite();
      this.atlasSpriteWaterOverlay = 必Т.LOCATION_WATER_OVERLAY.getSprite();
   }

   private float getFluidHeight(O0 var1, цМ var2, Хц var3) {
      int var4 = 0;
      float var5 = 0.0F;

      for (int var6 = 0; var6 < 4; var6++) {
         цМ var7 = var2.add(-(var6 & 1), 0, -(var6 >> 1 & 1));
         if (var1.getFluidState(var7.up()).getFluid().isEquivalentTo(var3)) {
            return 1.0F;
         }

         Сй var8 = var1.getFluidState(var7);
         if (var8.getFluid().isEquivalentTo(var3)) {
            float var9 = var8.getActualHeight(var1, var7);
            if (var9 >= 0.8F) {
               var5 += var9 * 10.0F;
               var4 += 10;
            } else {
               var5 += var9;
               var4++;
            }
         } else if (!var1.getBlockState(var7).getMaterial().isSolid()) {
            var4++;
         }
      }

      return var5 / (float)var4;
   }

   public static boolean func_239281_a_(В8 var0, цМ var1, Сй var2, йщ var3, 弟l var4) {
      return !func_239282_a_(var0, var1, var3, var4) && !isAdjacentFluidSameAs(var0, var1, var4, var2);
   }

   private void vertexVanilla(
      5г var1, double var2, double var4, double var6, float var8, float var9, float var10, float var11, float var12, float var13, int var14
   ) {
      var1.pos(var2, var4, var6).Х(var8, var9, var10, var11).tex(var12, var13).О(var14).normal(0.0F, 1.0F, 0.0F).endVertex();
   }
}
