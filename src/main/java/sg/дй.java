package sg;

import catlavan.render.MatrixStack;

public class дй extends пА {
   西_ field_215336_a;
   ЮБ field_229130_b_;

   public дй(ци var1) {
      super(var1);
      this.field_215336_a = var1.getRenderManager();
   }

   @Override
   protected void func_225632_a_(MatrixStack var1, ЫК var2, int var3, ЪЮ var4, float var5, float var6, float var7, float var8) {
      float var9 = УХ.sqrt(var5 * var5 + var7 * var7);
      this.field_229130_b_ = new ЮБ(var4.world, var4.getPosX(), var4.getPosY(), var4.getPosZ());
      this.field_229130_b_.rotationYaw = (float)(Math.atan2((double)var5, (double)var7) * 180.0F / (float)Math.PI);
      this.field_229130_b_.rotationPitch = (float)(Math.atan2((double)var6, (double)var9) * 180.0F / (float)Math.PI);
      this.field_229130_b_.prevRotationYaw = this.field_229130_b_.rotationYaw;
      this.field_229130_b_.prevRotationPitch = this.field_229130_b_.rotationPitch;
      this.field_215336_a.renderEntityStatic(this.field_229130_b_, 0.0, 0.0, 0.0, 0.0F, var8, var1, var2, var3);
   }

   @Override
   protected int func_225631_a_(ск var1) {
      return var1.getArrowCountInEntity();
   }
}
