package sg;

import catlavan.lib.optifine.Config;

class Ш诶 implements рД {
   мв[] vertexPositions;
   0с normal;

   public Ш诶(мв[] var1, float var2, float var3, float var4, float var5, float var6, float var7, boolean var8, 弟l var9) {
      this.vertexPositions = var1;
      float var10 = 0.0F / var6;
      float var11 = 0.0F / var7;
      if (Config.isAntiAlias()) {
         var10 = 0.05F / var6;
         var11 = 0.05F / var7;
         if (var4 < var2) {
            var10 = -var10;
         }

         if (var5 < var3) {
            var11 = -var11;
         }
      }

      var1[0] = var1[0].setTextureUV(var4 / var6 - var10, var3 / var7 + var11);
      var1[1] = var1[1].setTextureUV(var2 / var6 + var10, var3 / var7 + var11);
      var1[2] = var1[2].setTextureUV(var2 / var6 + var10, var5 / var7 - var11);
      var1[3] = var1[3].setTextureUV(var4 / var6 - var10, var5 / var7 - var11);
      if (var8) {
         int var12 = var1.length;

         for (int var13 = 0; var13 < var12 / 2; var13++) {
            мв var14 = var1[var13];
            var1[var13] = var1[var12 - 1 - var13];
            var1[var12 - 1 - var13] = var14;
         }
      }

      this.normal = var9.toVector3f();
      if (var8) {
         this.normal.mul(-1.0F, 1.0F, 1.0F);
      }
   }
}
