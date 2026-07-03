package sg;

import catlavan.render.MatrixStack;
import java.util.function.Consumer;

public class Нл extends Бн implements Consumer {
   public void render(MatrixStack var1, ЫК var2, int var3, ск var4, float var5, float var6, float var7, float var8, float var9, float var10) {
      boolean var11 = var4.getPrimaryHand() == аь.RIGHT;
      мЕ var12 = var11 ? var4.getHeldItemOffhand() : var4.getHeldItemMainhand();
      мЕ var13 = var11 ? var4.getHeldItemMainhand() : var4.getHeldItemOffhand();
      if (!var12.isEmpty() || !var13.isEmpty()) {
         var1.push();
         if (this.getEntityModel().isChild) {
            float var14 = 0.5F;
            var1.translate(0.0, 0.75, 0.0);
            var1.scale(0.5F, 0.5F, 0.5F);
         }

         this.func_229135_a_(var4, var13, В3.THIRD_PERSON_RIGHT_HAND, аь.RIGHT, var1, var2, var3);
         this.func_229135_a_(var4, var12, В3.THIRD_PERSON_LEFT_HAND, аь.LEFT, var1, var2, var3);
         var1.pop();
      }
   }

   public Нл(8у var1) {
      super(var1);
   }

   private void func_229135_a_(ск var1, мЕ var2, В3 var3, аь var4, MatrixStack var5, ЫК var6, int var7) {
      if (!var2.isEmpty()) {
         var5.push();
         ((Гг)this.getEntityModel()).translateHand(var4, var5);
         var5.multiply(0с.XP.rotationDegrees(-90.0F));
         var5.multiply(0с.YP.rotationDegrees(180.0F));
         boolean var8 = var4 == аь.LEFT;
         var5.translate((double)((float)(var8 ? -1 : 1) / 16.0F), 0.125, -0.625);
         西ж.getInstance().getFirstPersonRenderer().renderItemSide(var1, var2, var3, var8, var5, var6, var7);
         var5.pop();
      }
   }
}
