package sg;

import java.util.function.Consumer;

public class IР extends 必н implements Consumer {
   double motionX = 0.1F;
   double motionY = 0.1F;
   double motionZ = 0.1F;
   float particleRed;
   float particleGreen;
   float particleBlue;
   float particleScale;
   int maxAge;
   boolean canCollide;
   int age;
   double posX;
   double prevPosX;
   double posY;
   double prevPosY;
   double posZ;
   double prevPosZ;
   boolean onGround;

   private IР(Э诶 var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(var1, var2, var4, var6, 0.0, 0.0, 0.0);
      this.motionX += var8 * 0.4;
      this.motionY += var10 * 0.4;
      this.motionZ += var12 * 0.4;
      float var14 = (float)(Math.random() * 0.3F + 0.6F);
      this.particleRed = var14;
      this.particleGreen = var14;
      this.particleBlue = var14;
      this.particleScale *= 0.75F;
      this.maxAge = Math.max((int)(6.0 / (Math.random() * 0.8 + 0.6)), 1);
      this.canCollide = false;
      this.tick();
   }

   @Override
   public float getScale(float var1) {
      return this.particleScale * УХ.clamp(((float)this.age + var1) / (float)this.maxAge * 32.0F, 0.0F, 1.0F);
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
      if (this.age++ >= this.maxAge) {
         this.setExpired();
      } else {
         this.move(this.motionX, this.motionY, this.motionZ);
         this.particleGreen = (float)((double)this.particleGreen * 0.96);
         this.particleBlue = (float)((double)this.particleBlue * 0.9);
         this.motionX *= 0.7F;
         this.motionY *= 0.7F;
         this.motionZ *= 0.7F;
         this.motionY -= 0.02F;
         if (this.onGround) {
            this.motionX *= 0.7F;
            this.motionZ *= 0.7F;
         }
      }
   }
}
