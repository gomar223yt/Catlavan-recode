package sg;

import java.util.Random;
import java.util.function.Consumer;

public class Лн extends 必н implements Consumer {
   float particleRed;
   float particleGreen;
   float particleBlue;
   float particleScale;
   Random rand;
   int maxAge;
   boolean canCollide;
   double posX;
   double prevPosX;
   double posY;
   double prevPosY;
   double posZ;
   double prevPosZ;
   double motionX;
   double motionY;
   double motionZ;

   private Лн(Э诶 var1, double var2, double var4, double var6) {
      super(var1, var2, var4 - 0.125, var6);
      this.particleRed = 0.4F;
      this.particleGreen = 0.4F;
      this.particleBlue = 0.7F;
      this.setSize(0.01F, 0.01F);
      this.particleScale = this.particleScale * (this.rand.nextFloat() * 0.6F + 0.2F);
      this.maxAge = (int)(16.0 / (Math.random() * 0.8 + 0.2));
      this.canCollide = false;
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
      }
   }

   @Override
   public жЬ getRenderType() {
      return жЬ.PARTICLE_SHEET_OPAQUE;
   }

   private Лн(Э诶 var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(var1, var2, var4 - 0.125, var6, var8, var10, var12);
      this.setSize(0.01F, 0.01F);
      this.particleScale = this.particleScale * (this.rand.nextFloat() * 0.6F + 0.6F);
      this.maxAge = (int)(16.0 / (Math.random() * 0.8 + 0.2));
      this.canCollide = false;
   }
}
