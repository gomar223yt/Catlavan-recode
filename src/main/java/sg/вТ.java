package sg;

import catlavan.render.BlockLightmapHelper;
import catlavan.util.MutableBlockPos;
import java.util.BitSet;

public class вТ implements Comparable {
   float[] vertexColorMultiplier = new float[4];
   int[] vertexBrightness = new int[4];
   MutableBlockPos blockPos = new MutableBlockPos();

   private int getVertexBrightness(int var1, int var2, int var3, int var4, float var5, float var6, float var7, float var8) {
      int var9 = (int)(
            (float)(var1 >> 16 & 0xFF) * var5 + (float)(var2 >> 16 & 0xFF) * var6 + (float)(var3 >> 16 & 0xFF) * var7 + (float)(var4 >> 16 & 0xFF) * var8
         )
         & 0xFF;
      int var10 = (int)((float)(var1 & 0xFF) * var5 + (float)(var2 & 0xFF) * var6 + (float)(var3 & 0xFF) * var7 + (float)(var4 & 0xFF) * var8) & 0xFF;
      return var9 << 16 | var10;
   }

   public вТ(Чн var1) {
   }

   public void renderBlockModel(В8 var1, йщ var2, цМ var3, 弟l var4, float[] var5, BitSet var6, boolean var7) {
      цМ var8 = var6.get(0) ? var3.offset(var4) : var3;
      дъ var9 = дъ.getNeighbourInfo(var4);
      MutableBlockPos var10 = this.blockPos;
      BlockLightmapHelper var11 = Чн.LIGHT_CACHE_OF;
      var10.setOffset(var8, var9.corners[0]);
      йщ var12 = var1.getBlockState(var10);
      int var13 = BlockLightmapHelper.getPackedLight(var12, var1, var10);
      float var14 = BlockLightmapHelper.getAoLight(var12, var1, var10);
      var10.setOffset(var8, var9.corners[1]);
      йщ var15 = var1.getBlockState(var10);
      int var16 = BlockLightmapHelper.getPackedLight(var15, var1, var10);
      float var17 = BlockLightmapHelper.getAoLight(var15, var1, var10);
      var10.setOffset(var8, var9.corners[2]);
      йщ var18 = var1.getBlockState(var10);
      int var19 = BlockLightmapHelper.getPackedLight(var18, var1, var10);
      float var20 = BlockLightmapHelper.getAoLight(var18, var1, var10);
      var10.setOffset(var8, var9.corners[3]);
      йщ var21 = var1.getBlockState(var10);
      int var22 = BlockLightmapHelper.getPackedLight(var21, var1, var10);
      float var23 = BlockLightmapHelper.getAoLight(var21, var1, var10);
      var10.setDoubleOffset(var8, var9.corners[0], var4);
      boolean var24 = var1.getBlockState(var10).getOpacity(var1, var10) == 0;
      var10.setDoubleOffset(var8, var9.corners[1], var4);
      boolean var25 = var1.getBlockState(var10).getOpacity(var1, var10) == 0;
      var10.setDoubleOffset(var8, var9.corners[2], var4);
      boolean var26 = var1.getBlockState(var10).getOpacity(var1, var10) == 0;
      var10.setDoubleOffset(var8, var9.corners[3], var4);
      boolean var27 = var1.getBlockState(var10).getOpacity(var1, var10) == 0;
      float var28;
      int var29;
      if (!var26 && !var24) {
         var28 = var14;
         var29 = var13;
      } else {
         var10.setDoubleOffset(var8, var9.corners[0], var9.corners[2]);
         йщ var30 = var1.getBlockState(var10);
         var28 = BlockLightmapHelper.getAoLight(var30, var1, var10);
         var29 = BlockLightmapHelper.getPackedLight(var30, var1, var10);
      }

      float var31;
      int var64;
      if (!var27 && !var24) {
         var31 = var14;
         var64 = var13;
      } else {
         var10.setDoubleOffset(var8, var9.corners[0], var9.corners[3]);
         йщ var32 = var1.getBlockState(var10);
         var31 = BlockLightmapHelper.getAoLight(var32, var1, var10);
         var64 = BlockLightmapHelper.getPackedLight(var32, var1, var10);
      }

      float var33;
      int var65;
      if (!var26 && !var25) {
         var33 = var14;
         var65 = var13;
      } else {
         var10.setDoubleOffset(var8, var9.corners[1], var9.corners[2]);
         йщ var34 = var1.getBlockState(var10);
         var33 = BlockLightmapHelper.getAoLight(var34, var1, var10);
         var65 = BlockLightmapHelper.getPackedLight(var34, var1, var10);
      }

      float var35;
      int var66;
      if (!var27 && !var25) {
         var35 = var14;
         var66 = var13;
      } else {
         var10.setDoubleOffset(var8, var9.corners[1], var9.corners[3]);
         йщ var36 = var1.getBlockState(var10);
         var35 = BlockLightmapHelper.getAoLight(var36, var1, var10);
         var66 = BlockLightmapHelper.getPackedLight(var36, var1, var10);
      }

      int var67 = BlockLightmapHelper.getPackedLight(var2, var1, var3);
      var10.setOffset(var3, var4);
      йщ var37 = var1.getBlockState(var10);
      if (var6.get(0) || !var37.isOpaqueCube(var1, var10)) {
         var67 = BlockLightmapHelper.getPackedLight(var37, var1, var10);
      }

      float var38 = var6.get(0)
         ? BlockLightmapHelper.getAoLight(var1.getBlockState(var8), var1, var8)
         : BlockLightmapHelper.getAoLight(var1.getBlockState(var3), var1, var3);
      ХТ var39 = ХТ.getVertexTranslations(var4);
      if (var6.get(1) && var9.doNonCubicWeight) {
         float var68 = (var23 + var14 + var31 + var38) * 0.25F;
         float var70 = (var20 + var14 + var28 + var38) * 0.25F;
         float var72 = (var20 + var17 + var33 + var38) * 0.25F;
         float var73 = (var23 + var17 + var35 + var38) * 0.25F;
         float var44 = var5[var9.vert0Weights[0].shape] * var5[var9.vert0Weights[1].shape];
         float var45 = var5[var9.vert0Weights[2].shape] * var5[var9.vert0Weights[3].shape];
         float var46 = var5[var9.vert0Weights[4].shape] * var5[var9.vert0Weights[5].shape];
         float var47 = var5[var9.vert0Weights[6].shape] * var5[var9.vert0Weights[7].shape];
         float var48 = var5[var9.vert1Weights[0].shape] * var5[var9.vert1Weights[1].shape];
         float var49 = var5[var9.vert1Weights[2].shape] * var5[var9.vert1Weights[3].shape];
         float var50 = var5[var9.vert1Weights[4].shape] * var5[var9.vert1Weights[5].shape];
         float var51 = var5[var9.vert1Weights[6].shape] * var5[var9.vert1Weights[7].shape];
         float var52 = var5[var9.vert2Weights[0].shape] * var5[var9.vert2Weights[1].shape];
         float var53 = var5[var9.vert2Weights[2].shape] * var5[var9.vert2Weights[3].shape];
         float var54 = var5[var9.vert2Weights[4].shape] * var5[var9.vert2Weights[5].shape];
         float var55 = var5[var9.vert2Weights[6].shape] * var5[var9.vert2Weights[7].shape];
         float var56 = var5[var9.vert3Weights[0].shape] * var5[var9.vert3Weights[1].shape];
         float var57 = var5[var9.vert3Weights[2].shape] * var5[var9.vert3Weights[3].shape];
         float var58 = var5[var9.vert3Weights[4].shape] * var5[var9.vert3Weights[5].shape];
         float var59 = var5[var9.vert3Weights[6].shape] * var5[var9.vert3Weights[7].shape];
         this.vertexColorMultiplier[var39.vert0] = var68 * var44 + var70 * var45 + var72 * var46 + var73 * var47;
         this.vertexColorMultiplier[var39.vert1] = var68 * var48 + var70 * var49 + var72 * var50 + var73 * var51;
         this.vertexColorMultiplier[var39.vert2] = var68 * var52 + var70 * var53 + var72 * var54 + var73 * var55;
         this.vertexColorMultiplier[var39.vert3] = var68 * var56 + var70 * var57 + var72 * var58 + var73 * var59;
         int var60 = this.getAoBrightness(var22, var13, var64, var67);
         int var61 = this.getAoBrightness(var19, var13, var29, var67);
         int var62 = this.getAoBrightness(var19, var16, var65, var67);
         int var63 = this.getAoBrightness(var22, var16, var66, var67);
         this.vertexBrightness[var39.vert0] = this.getVertexBrightness(var60, var61, var62, var63, var44, var45, var46, var47);
         this.vertexBrightness[var39.vert1] = this.getVertexBrightness(var60, var61, var62, var63, var48, var49, var50, var51);
         this.vertexBrightness[var39.vert2] = this.getVertexBrightness(var60, var61, var62, var63, var52, var53, var54, var55);
         this.vertexBrightness[var39.vert3] = this.getVertexBrightness(var60, var61, var62, var63, var56, var57, var58, var59);
      } else {
         float var40 = (var23 + var14 + var31 + var38) * 0.25F;
         float var41 = (var20 + var14 + var28 + var38) * 0.25F;
         float var42 = (var20 + var17 + var33 + var38) * 0.25F;
         float var43 = (var23 + var17 + var35 + var38) * 0.25F;
         this.vertexBrightness[var39.vert0] = this.getAoBrightness(var22, var13, var64, var67);
         this.vertexBrightness[var39.vert1] = this.getAoBrightness(var19, var13, var29, var67);
         this.vertexBrightness[var39.vert2] = this.getAoBrightness(var19, var16, var65, var67);
         this.vertexBrightness[var39.vert3] = this.getAoBrightness(var22, var16, var66, var67);
         this.vertexColorMultiplier[var39.vert0] = var40;
         this.vertexColorMultiplier[var39.vert1] = var41;
         this.vertexColorMultiplier[var39.vert2] = var42;
         this.vertexColorMultiplier[var39.vert3] = var43;
      }

      float var69 = var1.func_230487_a_(var4, var7);

      for (int var71 = 0; var71 < this.vertexColorMultiplier.length; var71++) {
         this.vertexColorMultiplier[var71] = this.vertexColorMultiplier[var71] * var69;
      }
   }

   private int getAoBrightness(int var1, int var2, int var3, int var4) {
      if (var1 == 0) {
         var1 = var4;
      }

      if (var2 == 0) {
         var2 = var4;
      }

      if (var3 == 0) {
         var3 = var4;
      }

      return var1 + var2 + var3 + var4 >> 2 & 16711935;
   }

   public вТ() {
      this((Чн)null);
   }

   public void setMaxBlockLight() {
      int var1 = 4Щ.MAX_BRIGHTNESS;
      this.vertexBrightness[0] = var1;
      this.vertexBrightness[1] = var1;
      this.vertexBrightness[2] = var1;
      this.vertexBrightness[3] = var1;
      this.vertexColorMultiplier[0] = 1.0F;
      this.vertexColorMultiplier[1] = 1.0F;
      this.vertexColorMultiplier[2] = 1.0F;
      this.vertexColorMultiplier[3] = 1.0F;
   }
}
