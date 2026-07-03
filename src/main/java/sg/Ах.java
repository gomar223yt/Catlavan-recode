package sg;

import de.maxhenkel.voicechat.voice.common.Packet;

class Ах extends Че implements Packet {
   @Override
   public void tick() {
      super.tick();
      if (this.trail && this.age < this.maxAge / 2 && (this.age + this.maxAge) % 2 == 0) {
         Ах var1 = new Ах(this.world, this.posX, this.posY, this.posZ, 0.0, 0.0, 0.0, this.effectRenderer, this.spriteWithAge);
         var1.setAlphaF(0.99F);
         var1.setColor(this.particleRed, this.particleGreen, this.particleBlue);
         var1.age = var1.maxAge / 2;
         if (this.hasFadeColour) {
            var1.hasFadeColour = true;
            var1.fadeColourRed = this.fadeColourRed;
            var1.fadeColourGreen = this.fadeColourGreen;
            var1.fadeColourBlue = this.fadeColourBlue;
         }

         var1.twinkle = this.twinkle;
         this.effectRenderer.addEffect(var1);
      }
   }

   @Override
   public void renderParticle(5г var1, П诶 var2, float var3) {
      if (!this.twinkle || this.age < this.maxAge / 3 || (this.age + this.maxAge) / 3 % 2 == 0) {
         super.renderParticle(var1, var2, var3);
      }
   }

   public void setTrail(boolean var1) {
      this.trail = var1;
   }

   public void setTwinkle(boolean var1) {
      this.twinkle = var1;
   }

   private Ах(Э诶 var1, double var2, double var4, double var6, double var8, double var10, double var12, НИ var14, яЦ var15) {
      super(var1, var2, var4, var6, var15, -0.004F);
      this.motionX = var8;
      this.motionY = var10;
      this.motionZ = var12;
      this.effectRenderer = var14;
      this.particleScale *= 0.75F;
      this.maxAge = 48 + this.rand.nextInt(12);
      this.selectSpriteWithAge(var15);
   }
}
