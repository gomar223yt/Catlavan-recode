package sg;

import catlavan.render.MatrixStack;
import java.util.Random;

public abstract class пА extends Бн {
   public пА(ци var1) {
      super(var1);
   }

   protected abstract void func_225632_a_(MatrixStack var1, ЫК var2, int var3, ЪЮ var4, float var5, float var6, float var7, float var8);

   public void render(MatrixStack var1, ЫК var2, int var3, ск var4, float var5, float var6, float var7, float var8, float var9, float var10) {
      int var11 = this.func_225631_a_(var4);
      Random var12 = new Random((long)var4.getEntityId());
      if (var11 > 0) {
         for (int var13 = 0; var13 < var11; var13++) {
            var1.push();
            ЭЩ var14 = ((3弟)this.getEntityModel()).getRandomModelRenderer(var12);
            э7 var15 = var14.getRandomCube(var12);
            if (var15 == null) {
               var1.pop();
            } else {
               var14.translateRotate(var1);
               float var16 = var12.nextFloat();
               float var17 = var12.nextFloat();
               float var18 = var12.nextFloat();
               float var19 = УХ.lerp(var16, var15.posX1, var15.posX2) / 16.0F;
               float var20 = УХ.lerp(var17, var15.posY1, var15.posY2) / 16.0F;
               float var21 = УХ.lerp(var18, var15.posZ1, var15.posZ2) / 16.0F;
               var1.translate((double)var19, (double)var20, (double)var21);
               var16 = -1.0F * (var16 * 2.0F - 1.0F);
               var17 = -1.0F * (var17 * 2.0F - 1.0F);
               var18 = -1.0F * (var18 * 2.0F - 1.0F);
               this.func_225632_a_(var1, var2, var3, var4, var16, var17, var18, var7);
               var1.pop();
            }
         }
      }
   }

   protected abstract int func_225631_a_(ск var1);
}
