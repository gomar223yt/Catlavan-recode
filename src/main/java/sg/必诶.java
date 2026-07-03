package sg;

import catlavan.render.MatrixStack;
import java.util.function.Function;

public class 必诶 extends Бн implements Function {
   до field_204836_a;
   ЭЩ field_229143_b_ = new ЭЩ(64, 64, 0, 0);

   public void render(MatrixStack var1, ЫК var2, int var3, ск var4, float var5, float var6, float var7, float var8, float var9, float var10) {
      if (var4.isSpinAttacking()) {
         5г var11 = var2.getBuffer(Аж.getEntityCutoutNoCull(field_204836_a));

         for (int var12 = 0; var12 < 3; var12++) {
            var1.push();
            float var13 = var8 * (float)(-(45 + var12 * 5));
            var1.multiply(0с.YP.rotationDegrees(var13));
            float var14 = 0.75F * (float)var12;
            var1.scale(var14, var14, var14);
            var1.translate(0.0, (double)(-0.2F + 0.6F * (float)var12), 0.0);
            this.field_229143_b_.render(var1, var11, var3, Ощ.NO_OVERLAY);
            var1.pop();
         }
      }
   }

   public static void _е/* $VF was: 3е*/() {
      field_204836_a = new до("textures/entity/trident_riptide.png");
   }

   public 必诶(8у var1) {
      super(var1);
      this.field_229143_b_.addBox(-8.0F, -16.0F, -8.0F, 16.0F, 32.0F, 16.0F);
   }
}
