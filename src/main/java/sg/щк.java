package sg;

import catlavan.util.MutableBlockPos;
import java.util.Random;
import java.util.function.Supplier;
import java.util.stream.Stream;

public abstract class щк implements Supplier {
   double posX;
   double posY;
   double posZ;
   float width;
   float height;
   int maxAge;
   static эл EMPTY_AABB;
   эл boundingBox;
   boolean canCollide;
   Random rand;
   float particleRed;
   float particleGreen;
   float particleBlue;
   float particleAlpha;
   MutableBlockPos blockPosM;
   Э诶 world;
   double prevPosX;
   double prevPosY;
   double prevPosZ;
   boolean isExpired;
   double motionX;
   double motionY;
   double motionZ;
   boolean collidedY;
   boolean onGround;
   int age;
   float particleGravity;

   public void setPosition(double var1, double var3, double var5) {
      this.posX = var1;
      this.posY = var3;
      this.posZ = var5;
      float var7 = this.width / 2.0F;
      float var8 = this.height;
      this.setBoundingBox(new эл(var1 - (double)var7, var3, var5 - (double)var7, var1 + (double)var7, var3 + (double)var8, var5 + (double)var7));
   }

   public int getMaxAge() {
      return this.maxAge;
   }

   protected void setSize(float var1, float var2) {
      if (var1 != this.width || var2 != this.height) {
         this.width = var1;
         this.height = var2;
         эл var3 = this.getBoundingBox();
         double var4 = (var3.minX + var3.maxX - (double)var1) / 2.0;
         double var6 = (var3.minZ + var3.maxZ - (double)var1) / 2.0;
         this.setBoundingBox(new эл(var4, var3.minY, var6, var4 + (double)this.width, var3.minY + (double)this.height, var6 + (double)this.width));
      }
   }

   public abstract void renderParticle(5г var1, П诶 var2, float var3);

   protected щк(Э诶 var1, double var2, double var4, double var6) {
      this.boundingBox = EMPTY_AABB;
      this.canCollide = true;
      this.width = 0.6F;
      this.height = 1.8F;
      this.rand = new Random();
      this.particleRed = 1.0F;
      this.particleGreen = 1.0F;
      this.particleBlue = 1.0F;
      this.particleAlpha = 1.0F;
      this.blockPosM = new MutableBlockPos();
      this.world = var1;
      this.setSize(0.2F, 0.2F);
      this.setPosition(var2, var4, var6);
      this.prevPosX = var2;
      this.prevPosY = var4;
      this.prevPosZ = var6;
      this.maxAge = (int)(4.0F / (this.rand.nextFloat() * 0.9F + 0.1F));
   }

   public boolean isAlive() {
      return !this.isExpired;
   }

   protected int getBrightnessForRender(float var1) {
      цМ var2 = new цМ(this.posX, this.posY, this.posZ);
      return this.world.isBlockLoaded(var2) ? Б弟.getCombinedLight(this.world, var2) : 0;
   }

   public void setBoundingBox(эл var1) {
      this.boundingBox = var1;
   }

   public void setExpired() {
      this.isExpired = true;
   }

   public void setMaxAge(int var1) {
      this.maxAge = var1;
   }

   public щк multiplyParticleScaleBy(float var1) {
      this.setSize(0.2F * var1, 0.2F * var1);
      return this;
   }

   public щк multiplyVelocity(float var1) {
      this.motionX *= (double)var1;
      this.motionY = (this.motionY - 0.1F) * (double)var1 + 0.1F;
      this.motionZ *= (double)var1;
      return this;
   }

   public abstract жЬ getRenderType();

   public void move(double var1, double var3, double var5) {
      if (!this.collidedY) {
         double var7 = var1;
         double var9 = var3;
         double var11 = var5;
         if (this.canCollide && (var1 != 0.0 || var3 != 0.0 || var5 != 0.0) && this.hasNearBlocks(var1, var3, var5)) {
            Ды var13 = ЪЮ.collideBoundingBoxHeuristically(
               null, new Ды(var1, var3, var5), this.getBoundingBox(), this.world, 弟н.dummy(), new l(Stream.empty()), false, false
            );
            var1 = var13.x;
            var3 = var13.y;
            var5 = var13.z;
         }

         if (var1 != 0.0 || var3 != 0.0 || var5 != 0.0) {
            this.setBoundingBox(this.getBoundingBox().offset(var1, var3, var5));
            this.resetPositionToBB();
         }

         if (Math.abs(var9) >= 1.0E-5F && Math.abs(var3) < 1.0E-5F) {
            this.collidedY = true;
         }

         this.onGround = var9 != var3 && var9 < 0.0;
         if (var7 != var1) {
            this.motionX = 0.0;
         }

         if (var11 != var5) {
            this.motionZ = 0.0;
         }
      }
   }

   public щк(Э诶 var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      this(var1, var2, var4, var6);
      this.motionX = var8 + (Math.random() * 2.0 - 1.0) * 0.4F;
      this.motionY = var10 + (Math.random() * 2.0 - 1.0) * 0.4F;
      this.motionZ = var12 + (Math.random() * 2.0 - 1.0) * 0.4F;
      float var14 = (float)(Math.random() + Math.random() + 1.0) * 0.15F;
      float var15 = УХ.sqrt(this.motionX * this.motionX + this.motionY * this.motionY + this.motionZ * this.motionZ);
      this.motionX = this.motionX / (double)var15 * (double)var14 * 0.4F;
      this.motionY = this.motionY / (double)var15 * (double)var14 * 0.4F + 0.1F;
      this.motionZ = this.motionZ / (double)var15 * (double)var14 * 0.4F;
   }

   private boolean hasNearBlocks(double var1, double var3, double var5) {
      if (!(this.width > 1.0F) && !(this.height > 1.0F)) {
         int var7 = УХ.floor(this.posX);
         int var8 = УХ.floor(this.posY);
         int var9 = УХ.floor(this.posZ);
         this.blockPosM.method1687(var7, var8, var9);
         йщ var10 = this.world.getBlockState(this.blockPosM);
         if (!var10.isAir()) {
            return true;
         } else {
            double var11 = var1 > 0.0 ? this.boundingBox.maxX : (var1 < 0.0 ? this.boundingBox.minX : this.posX);
            double var13 = var3 > 0.0 ? this.boundingBox.maxY : (var3 < 0.0 ? this.boundingBox.minY : this.posY);
            double var15 = var5 > 0.0 ? this.boundingBox.maxZ : (var5 < 0.0 ? this.boundingBox.minZ : this.posZ);
            int var17 = УХ.floor(var11 + var1);
            int var18 = УХ.floor(var13 + var3);
            int var19 = УХ.floor(var15 + var5);
            if (var17 != var7 || var18 != var8 || var19 != var9) {
               this.blockPosM.method1687(var17, var18, var19);
               йщ var20 = this.world.getBlockState(this.blockPosM);
               if (!var20.isAir()) {
                  return true;
               }
            }

            return false;
         }
      } else {
         return true;
      }
   }

   public эл getBoundingBox() {
      return this.boundingBox;
   }

   protected void setAlphaF(float var1) {
      this.particleAlpha = var1;
   }

   public static void СЬ() {
      EMPTY_AABB = new эл(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
   }

   public void tick() {
      this.prevPosX = this.posX;
      this.prevPosY = this.posY;
      this.prevPosZ = this.posZ;
      if (this.age++ >= this.maxAge) {
         this.setExpired();
      } else {
         this.motionY = this.motionY - 0.04 * (double)this.particleGravity;
         this.move(this.motionX, this.motionY, this.motionZ);
         this.motionX *= 0.98F;
         this.motionY *= 0.98F;
         this.motionZ *= 0.98F;
         if (this.onGround) {
            this.motionX *= 0.7F;
            this.motionZ *= 0.7F;
         }
      }
   }

   public void setColor(float var1, float var2, float var3) {
      this.particleRed = var1;
      this.particleGreen = var2;
      this.particleBlue = var3;
   }

   protected void resetPositionToBB() {
      эл var1 = this.getBoundingBox();
      this.posX = (var1.minX + var1.maxX) / 2.0;
      this.posY = var1.minY;
      this.posZ = (var1.minZ + var1.maxZ) / 2.0;
   }

   @Override
   public String toString() {
      return this.getClass().getSimpleName()
         + ", Pos ("
         + this.posX
         + ","
         + this.posY
         + ","
         + this.posZ
         + "), RGBA ("
         + this.particleRed
         + ","
         + this.particleGreen
         + ","
         + this.particleBlue
         + ","
         + this.particleAlpha
         + "), Age "
         + this.age;
   }

   public boolean shouldCull() {
      return !(this instanceof 必4);
   }
}
