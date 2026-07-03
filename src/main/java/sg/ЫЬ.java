package sg;

import java.util.Random;

public class ЫЬ extends 必н implements Comparable {
   Random rand;
   float particleRed;
   float particleGreen;
   float particleBlue;
   float particleScale;
   double motionX;
   double motionY;
   double motionZ;
   int maxAge;
   double posX;
   double prevPosX;
   double posY;
   double prevPosY;
   double posZ;
   double prevPosZ;

   private ЫЬ(Э诶 var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(var1, var2, var4, var6, var8, var10, var12);
      float var14 = this.rand.nextFloat() * 0.1F + 0.2F;
      this.particleRed = var14;
      this.particleGreen = var14;
      this.particleBlue = var14;
      this.setSize(0.02F, 0.02F);
      this.particleScale = this.particleScale * (this.rand.nextFloat() * 0.6F + 0.5F);
      this.motionX *= 0.02F;
      this.motionY *= 0.02F;
      this.motionZ *= 0.02F;
      this.maxAge = (int)(20.0 / (Math.random() * 0.8 + 0.2));
   }

   @Override
   public жЬ getRenderType() {
      return жЬ.PARTICLE_SHEET_OPAQUE;
   }

   @Override
   public void tick() {
      this.prevPosX = this.posX;
      this.prevPosY = this.posY;
      this.prevPosZ = this.posZ;
      if (this.maxAge-- <= 0) {
         this.setExpired();
      } else {
         this.move(this.motionX, this.motionY, this.motionZ);
         this.motionX *= 0.99;
         this.motionY *= 0.99;
         this.motionZ *= 0.99;
      }
   }

   @Override
   public void move(double var1, double var3, double var5) {
      this.setBoundingBox(this.getBoundingBox().offset(var1, var3, var5));
      this.resetPositionToBB();
   }
}
