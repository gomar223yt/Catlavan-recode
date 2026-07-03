package sg;

import java.util.Random;
import java.util.function.Function;

public abstract class 4O extends 必н implements Function {
   double motionX;
   double motionY;
   double motionZ;
   double posX;
   Random rand;
   double posY;
   double posZ;
   int maxAge;
   double prevPosX;
   double prevPosY;
   double prevPosZ;
   int age;
   boolean onGround;

   protected _O/* $VF was: 4O*/(Э诶 var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(var1, var2, var4, var6, var8, var10, var12);
      this.motionX = this.motionX * 0.01F + var8;
      this.motionY = this.motionY * 0.01F + var10;
      this.motionZ = this.motionZ * 0.01F + var12;
      this.posX = this.posX + (double)((this.rand.nextFloat() - this.rand.nextFloat()) * 0.05F);
      this.posY = this.posY + (double)((this.rand.nextFloat() - this.rand.nextFloat()) * 0.05F);
      this.posZ = this.posZ + (double)((this.rand.nextFloat() - this.rand.nextFloat()) * 0.05F);
      this.maxAge = (int)(8.0 / (Math.random() * 0.8 + 0.2)) + 4;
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
         this.motionX *= 0.96F;
         this.motionY *= 0.96F;
         this.motionZ *= 0.96F;
         if (this.onGround) {
            this.motionX *= 0.7F;
            this.motionZ *= 0.7F;
         }
      }
   }
}
