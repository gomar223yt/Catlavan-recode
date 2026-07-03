package sg;

import catlavan.lib.optifine.Config;
import catlavan.render.CustomColors;
import catlavan.render.MatrixStack;
import java.util.function.Consumer;

public class lи extends Бн implements Consumer {
   ы弟 sheepModel = new ы弟();
   static до TEXTURE;

   public lи(8у var1) {
      super(var1);
   }

   public void render(MatrixStack var1, ЫК var2, int var3, ЬЖ var4, float var5, float var6, float var7, float var8, float var9, float var10) {
      if (!var4.getSheared() && !var4.isInvisible()) {
         float var11;
         float var12;
         float var13;
         if (var4.hasCustomName() && "jeb_".equals(var4.getName().getUnformattedComponentText())) {
            byte var22 = 25;
            int var15 = var4.ticksExisted / 25 + var4.getEntityId();
            int var16 = лЗ.values().length;
            int var17 = var15 % var16;
            int var18 = (var15 + 1) % var16;
            float var19 = ((float)(var4.ticksExisted % 25) + var7) / 25.0F;
            float[] var20 = ЬЖ.getDyeRgb(лЗ.byId(var17));
            float[] var21 = ЬЖ.getDyeRgb(лЗ.byId(var18));
            if (Config.isAnimatedSmoke()) {
               var20 = CustomColors.getFoliageColorComponents(лЗ.byId(var17), var20);
               var21 = CustomColors.getFoliageColorComponents(лЗ.byId(var18), var21);
            }

            var11 = var20[0] * (1.0F - var19) + var21[0] * var19;
            var12 = var20[1] * (1.0F - var19) + var21[1] * var19;
            var13 = var20[2] * (1.0F - var19) + var21[2] * var19;
         } else {
            float[] var14 = ЬЖ.getDyeRgb(var4.getFleeceColor());
            if (Config.isAnimatedSmoke()) {
               var14 = CustomColors.getFoliageColorComponents(var4.getFleeceColor(), var14);
            }

            var11 = var14[0];
            var12 = var14[1];
            var13 = var14[2];
         }

         renderCopyCutoutModel(
            this.getEntityModel(), this.sheepModel, TEXTURE, var1, var2, var3, var4, var5, var6, var8, var9, var10, var7, var11, var12, var13
         );
      }
   }

   public static void _Ж/* $VF was: 1Ж*/() {
      TEXTURE = new до("textures/entity/sheep/sheep_fur.png");
   }
}
