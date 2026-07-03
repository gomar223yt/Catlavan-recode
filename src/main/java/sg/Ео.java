package sg;

import java.util.Random;
import java.util.function.Supplier;

public abstract class Ео extends щк implements Supplier {
   double prevPosX;
   double posX;
   double prevPosY;
   double posY;
   double prevPosZ;
   double posZ;
   float particleAngle;
   float prevParticleAngle;
   float particleRed;
   float particleGreen;
   float particleBlue;
   float particleAlpha;
   float particleScale;
   Random rand;

   protected abstract float getMaxU();

   protected abstract float getMaxV();

   @Override
   public void renderParticle(5г var1, П诶 var2, float var3) {
      Ды var4 = var2.getProjectedView();
      float var5 = (float)(УХ.lerp((double)var3, this.prevPosX, this.posX) - var4.getX());
      float var6 = (float)(УХ.lerp((double)var3, this.prevPosY, this.posY) - var4.getY());
      float var7 = (float)(УХ.lerp((double)var3, this.prevPosZ, this.posZ) - var4.getZ());
      ъO var8;
      if (this.particleAngle == 0.0F) {
         var8 = var2.getRotation();
      } else {
         var8 = new ъO(var2.getRotation());
         float var9 = УХ.lerp(var3, this.prevParticleAngle, this.particleAngle);
         var8.multiply(0с.ZP.rotation(var9));
      }

      0с var17 = new 0с(-1.0F, -1.0F, 0.0F);
      var17.transform(var8);
      0с[] var10 = new 0с[]{new 0с(-1.0F, -1.0F, 0.0F), new 0с(-1.0F, 1.0F, 0.0F), new 0с(1.0F, 1.0F, 0.0F), new 0с(1.0F, -1.0F, 0.0F)};
      float var11 = this.getScale(var3);

      for (int var12 = 0; var12 < 4; var12++) {
         0с var13 = var10[var12];
         var13.transform(var8);
         var13.mul(var11);
         var13.add(var5, var6, var7);
      }

      float var18 = this.getMinU();
      float var19 = this.getMaxU();
      float var14 = this.getMinV();
      float var15 = this.getMaxV();
      int var16 = this.getBrightnessForRender(var3);
      var1.pos((double)var10[0].getX(), (double)var10[0].getY(), (double)var10[0].getZ())
         .tex(var19, var15)
         .Х(this.particleRed, this.particleGreen, this.particleBlue, this.particleAlpha)
         .О(var16)
         .endVertex();
      var1.pos((double)var10[1].getX(), (double)var10[1].getY(), (double)var10[1].getZ())
         .tex(var19, var14)
         .Х(this.particleRed, this.particleGreen, this.particleBlue, this.particleAlpha)
         .О(var16)
         .endVertex();
      var1.pos((double)var10[2].getX(), (double)var10[2].getY(), (double)var10[2].getZ())
         .tex(var18, var14)
         .Х(this.particleRed, this.particleGreen, this.particleBlue, this.particleAlpha)
         .О(var16)
         .endVertex();
      var1.pos((double)var10[3].getX(), (double)var10[3].getY(), (double)var10[3].getZ())
         .tex(var18, var15)
         .Х(this.particleRed, this.particleGreen, this.particleBlue, this.particleAlpha)
         .О(var16)
         .endVertex();
   }

   public float getScale(float var1) {
      return this.particleScale;
   }

   @Override
   public щк multiplyParticleScaleBy(float var1) {
      this.particleScale *= var1;
      return super.multiplyParticleScaleBy(var1);
   }

   protected Ео(Э诶 var1, double var2, double var4, double var6) {
      super(var1, var2, var4, var6);
      this.particleScale = 0.1F * (this.rand.nextFloat() * 0.5F + 0.5F) * 2.0F;
   }

   protected abstract float getMinV();

   protected Ео(Э诶 var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(var1, var2, var4, var6, var8, var10, var12);
      this.particleScale = 0.1F * (this.rand.nextFloat() * 0.5F + 0.5F) * 2.0F;
   }

   protected abstract float getMinU();
}
