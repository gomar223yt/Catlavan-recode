package sg;

import catlavan.render.MatrixStack;

public class ЭO extends Бн {
   public void render(MatrixStack var1, ЫК var2, int var3, Иц var4, float var5, float var6, float var7, float var8, float var9, float var10) {
      if ("deadmau5".equals(var4.getName().getString()) && var4.hasSkin() && !var4.isInvisible()) {
         5г var11 = var2.getBuffer(Аж.getEntitySolid(var4.getLocationSkin()));
         int var12 = ци.getPackedOverlay(var4, 0.0F);

         for (int var13 = 0; var13 < 2; var13++) {
            float var14 = УХ.lerp(var7, var4.prevRotationYaw, var4.rotationYaw) - УХ.lerp(var7, var4.prevRenderYawOffset, var4.renderYawOffset);
            float var15 = УХ.lerp(var7, var4.prevRotationPitch, var4.rotationPitch);
            var1.push();
            var1.multiply(0с.YP.rotationDegrees(var14));
            var1.multiply(0с.XP.rotationDegrees(var15));
            var1.translate((double)(0.375F * (float)(var13 * 2 - 1)), 0.0, 0.0);
            var1.translate(0.0, -0.375, 0.0);
            var1.multiply(0с.XP.rotationDegrees(-var15));
            var1.multiply(0с.YP.rotationDegrees(-var14));
            float var16 = 1.3333334F;
            var1.scale(1.3333334F, 1.3333334F, 1.3333334F);
            ((3弟)this.getEntityModel()).renderEars(var1, var11, var3, var12);
            var1.pop();
         }
      }
   }

   public ЭO(8у var1) {
      super(var1);
   }
}
