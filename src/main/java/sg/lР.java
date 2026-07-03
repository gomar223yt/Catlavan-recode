package sg;

import de.maxhenkel.voicechat.voice.common.Packet;

public class lР extends 必н implements Packet {
   float particleScale;
   int age;
   int maxAge;
   double posX;
   double prevPosX;
   double posY;
   double prevPosY;
   double posZ;
   double prevPosZ;
   яЦ spriteWithAge;
   double motionY;
   double yAccel;
   double motionX;
   double motionZ;
   boolean onGround;
   float particleRed;
   float particleGreen;
   float particleBlue;
   boolean canCollide;

   @Override
   public жЬ getRenderType() {
      return жЬ.PARTICLE_SHEET_OPAQUE;
   }

   @Override
   public float getScale(float var1) {
      return this.particleScale * УХ.clamp(((float)this.age + var1) / (float)this.maxAge * 32.0F, 0.0F, 1.0F);
   }

   @Override
   public void tick() {
      this.prevPosX = this.posX;
      this.prevPosY = this.posY;
      this.prevPosZ = this.posZ;
      if (this.age++ >= this.maxAge) {
         this.setExpired();
      } else {
         this.selectSpriteWithAge(this.spriteWithAge);
         this.motionY = this.motionY + this.yAccel;
         this.move(this.motionX, this.motionY, this.motionZ);
         if (this.posY == this.prevPosY) {
            this.motionX *= 1.1;
            this.motionZ *= 1.1;
         }

         this.motionX *= 0.96F;
         this.motionY *= 0.96F;
         this.motionZ *= 0.96F;
         if (this.onGround) {
            this.motionX *= 0.7F;
            this.motionZ *= 0.7F;
         }
      }
   }

   protected lР(
      Э诶 var1,
      double var2,
      double var4,
      double var6,
      float var8,
      float var9,
      float var10,
      double var11,
      double var13,
      double var15,
      float var17,
      яЦ var18,
      float var19,
      int var20,
      double var21,
      boolean var23
   ) {
      super(var1, var2, var4, var6, 0.0, 0.0, 0.0);
      this.yAccel = var21;
      this.spriteWithAge = var18;
      this.motionX *= (double)var8;
      this.motionY *= (double)var9;
      this.motionZ *= (double)var10;
      this.motionX += var11;
      this.motionY += var13;
      this.motionZ += var15;
      float var24 = var1.rand.nextFloat() * var19;
      this.particleRed = var24;
      this.particleGreen = var24;
      this.particleBlue = var24;
      this.particleScale *= 0.75F * var17;
      this.maxAge = (int)((double)var20 / ((double)var1.rand.nextFloat() * 0.8 + 0.2));
      this.maxAge = (int)((float)this.maxAge * var17);
      this.maxAge = Math.max(this.maxAge, 1);
      this.selectSpriteWithAge(var18);
      this.canCollide = var23;
   }
}
