package sg;

import catlavan.util.McContextHolder;
import java.util.Random;

public class Цы extends 必н implements McContextHolder {
   Фн sprite;
   float v;
   float u;
   float particleGravity;
   float particleScale;
   Random rand;
   double motionX;
   double motionY;
   double motionZ;

   @Override
   protected float getMinV() {
      return this.sprite.getInterpolatedV((double)(this.v / 4.0F * 16.0F));
   }

   @Override
   protected float getMinU() {
      return this.sprite.getInterpolatedU((double)((this.u + 1.0F) / 4.0F * 16.0F));
   }

   protected Цы(Э诶 var1, double var2, double var4, double var6, мЕ var8) {
      super(var1, var2, var4, var6, 0.0, 0.0, 0.0);
      this.setSprite(西ж.getInstance().getItemRenderer().getItemModelWithOverrides(var8, var1, (ск)null).getParticleTexture());
      this.particleGravity = 1.0F;
      this.particleScale /= 2.0F;
      this.u = this.rand.nextFloat() * 3.0F;
      this.v = this.rand.nextFloat() * 3.0F;
   }

   private Цы(Э诶 var1, double var2, double var4, double var6, double var8, double var10, double var12, мЕ var14) {
      this(var1, var2, var4, var6, var14);
      this.motionX *= 0.1F;
      this.motionY *= 0.1F;
      this.motionZ *= 0.1F;
      this.motionX += var8;
      this.motionY += var10;
      this.motionZ += var12;
   }

   @Override
   public жЬ getRenderType() {
      return жЬ.TERRAIN_SHEET;
   }

   @Override
   protected float getMaxV() {
      return this.sprite.getInterpolatedV((double)((this.v + 1.0F) / 4.0F * 16.0F));
   }

   @Override
   protected float getMaxU() {
      return this.sprite.getInterpolatedU((double)(this.u / 4.0F * 16.0F));
   }
}
