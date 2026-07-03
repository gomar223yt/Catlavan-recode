package sg;

import java.util.Random;
import java.util.function.Predicate;

public class ыб extends 必н implements Predicate {
   double posX;
   double prevPosX;
   double posY;
   double prevPosY;
   double posZ;
   double prevPosZ;
   int age;
   int maxAge;
   яЦ spriteWithAge;
   double motionY;
   double motionX;
   double motionZ;
   boolean onGround;
   Random rand;
   float particleRed;
   float particleGreen;
   float particleBlue;
   float particleScale;

   @Override
   public void tick() {
      this.prevPosX = this.posX;
      this.prevPosY = this.posY;
      this.prevPosZ = this.posZ;
      if (this.age++ >= this.maxAge) {
         this.setExpired();
      } else {
         this.selectSpriteWithAge(this.spriteWithAge);
         this.motionY += 0.004;
         this.move(this.motionX, this.motionY, this.motionZ);
         this.motionX *= 0.9F;
         this.motionY *= 0.9F;
         this.motionZ *= 0.9F;
         if (this.onGround) {
            this.motionX *= 0.7F;
            this.motionZ *= 0.7F;
         }
      }
   }

   @Override
   public жЬ getRenderType() {
      return жЬ.PARTICLE_SHEET_OPAQUE;
   }

   protected ыб(Э诶 var1, double var2, double var4, double var6, double var8, double var10, double var12, яЦ var14) {
      super(var1, var2, var4, var6);
      this.spriteWithAge = var14;
      this.motionX = var8 + (Math.random() * 2.0 - 1.0) * 0.05F;
      this.motionY = var10 + (Math.random() * 2.0 - 1.0) * 0.05F;
      this.motionZ = var12 + (Math.random() * 2.0 - 1.0) * 0.05F;
      float var15 = this.rand.nextFloat() * 0.3F + 0.7F;
      this.particleRed = var15;
      this.particleGreen = var15;
      this.particleBlue = var15;
      this.particleScale = 0.1F * (this.rand.nextFloat() * this.rand.nextFloat() * 6.0F + 1.0F);
      this.maxAge = (int)(16.0 / ((double)this.rand.nextFloat() * 0.8 + 0.2)) + 2;
      this.selectSpriteWithAge(var14);
   }
}
