package sg;

import de.maxhenkel.voicechat.voice.common.Packet;

public class Че extends 必н implements Packet {
   @Override
   public жЬ getRenderType() {
      return жЬ.PARTICLE_SHEET_TRANSLUCENT;
   }

   public void setColor(int var1) {
      float var2 = (float)((var1 & 0xFF0000) >> 16) / 255.0F;
      float var3 = (float)((var1 & 0xFF00) >> 8) / 255.0F;
      float var4 = (float)((var1 & 0xFF) >> 0) / 255.0F;
      float var5 = 1.0F;
      this.setColor(var2 * 1.0F, var3 * 1.0F, var4 * 1.0F);
   }

   public void setColorFade(int var1) {
      this.fadeTargetRed = (float)((var1 & 0xFF0000) >> 16) / 255.0F;
      this.fadeTargetGreen = (float)((var1 & 0xFF00) >> 8) / 255.0F;
      this.fadeTargetBlue = (float)((var1 & 0xFF) >> 0) / 255.0F;
      this.fadingColor = true;
   }

   protected Че(Э诶 var1, double var2, double var4, double var6, яЦ var8, float var9) {
      super(var1, var2, var4, var6);
      this.baseAirFriction = 0.91F;
      this.spriteWithAge = var8;
      this.yAccel = var9;
   }

   protected void setBaseAirFriction(float var1) {
      this.baseAirFriction = var1;
   }

   @Override
   public int getBrightnessForRender(float var1) {
      return 15728880;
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
         if (this.age > this.maxAge / 2) {
            this.setAlphaF(1.0F - ((float)this.age - (float)(this.maxAge / 2)) / (float)this.maxAge);
            if (this.fadingColor) {
               this.particleRed = this.particleRed + (this.fadeTargetRed - this.particleRed) * 0.2F;
               this.particleGreen = this.particleGreen + (this.fadeTargetGreen - this.particleGreen) * 0.2F;
               this.particleBlue = this.particleBlue + (this.fadeTargetBlue - this.particleBlue) * 0.2F;
            }
         }

         this.motionY = this.motionY + (double)this.yAccel;
         this.move(this.motionX, this.motionY, this.motionZ);
         this.motionX = this.motionX * (double)this.baseAirFriction;
         this.motionY = this.motionY * (double)this.baseAirFriction;
         this.motionZ = this.motionZ * (double)this.baseAirFriction;
         if (this.onGround) {
            this.motionX *= 0.7F;
            this.motionZ *= 0.7F;
         }
      }
   }
}
