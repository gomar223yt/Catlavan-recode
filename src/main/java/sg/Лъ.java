package sg;

import java.lang.constant.Constable;

public class Лъ implements Constable, Comparable {
   0Ф mob;
   boolean isLooking;
   float deltaLookYaw;
   float deltaLookPitch;
   double posX;
   double posZ;
   double posY;

   public void setLookPosition(double var1, double var3, double var5) {
      this.setLookPosition(var1, var3, var5, (float)this.mob.getFaceRotSpeed(), (float)this.mob.getVerticalFaceSpeed());
   }

   public void tick() {
      if (this.shouldResetPitch()) {
         this.mob.rotationPitch = 0.0F;
      }

      if (this.isLooking) {
         this.isLooking = false;
         this.mob.rotationYawHead = this.clampedRotate(this.mob.rotationYawHead, this.getTargetYaw(), this.deltaLookYaw);
         this.mob.rotationPitch = this.clampedRotate(this.mob.rotationPitch, this.getTargetPitch(), this.deltaLookPitch);
      } else {
         this.mob.rotationYawHead = this.clampedRotate(this.mob.rotationYawHead, this.mob.renderYawOffset, 10.0F);
      }

      if (!this.mob.getNavigator().noPath()) {
         this.mob.rotationYawHead = УХ.func_219800_b(this.mob.rotationYawHead, this.mob.renderYawOffset, (float)this.mob.getHorizontalFaceSpeed());
      }
   }

   protected float clampedRotate(float var1, float var2, float var3) {
      float var4 = УХ.wrapSubtractDegrees(var1, var2);
      float var5 = УХ.clamp(var4, -var3, var3);
      return var1 + var5;
   }

   public void setLookPositionWithEntity(ЪЮ var1, float var2, float var3) {
      this.setLookPosition(var1.getPosX(), getEyePosition(var1), var1.getPosZ(), var2, var3);
   }

   public double getLookPosX() {
      return this.posX;
   }

   protected float getTargetYaw() {
      double var1 = this.posX - this.mob.getPosX();
      double var3 = this.posZ - this.mob.getPosZ();
      return (float)(УХ.atan2(var3, var1) * 180.0F / (float)Math.PI) - 90.0F;
   }

   public Лъ(0Ф var1) {
      this.mob = var1;
   }

   public double getLookPosY() {
      return this.posY;
   }

   public void setLookPosition(double var1, double var3, double var5, float var7, float var8) {
      this.posX = var1;
      this.posY = var3;
      this.posZ = var5;
      this.deltaLookYaw = var7;
      this.deltaLookPitch = var8;
      this.isLooking = true;
   }

   protected boolean shouldResetPitch() {
      return true;
   }

   protected float getTargetPitch() {
      double var1 = this.posX - this.mob.getPosX();
      double var3 = this.posY - this.mob.getPosYEye();
      double var5 = this.posZ - this.mob.getPosZ();
      double var7 = (double)УХ.sqrt(var1 * var1 + var5 * var5);
      return (float)(-(УХ.atan2(var3, var7) * 180.0F / (float)Math.PI));
   }

   public double getLookPosZ() {
      return this.posZ;
   }

   private static double getEyePosition(ЪЮ var0) {
      return var0 instanceof ск ? var0.getPosYEye() : (var0.getBoundingBox().minY + var0.getBoundingBox().maxY) / 2.0;
   }

   public boolean getIsLooking() {
      return this.isLooking;
   }

   public void setLookPosition(Ды var1) {
      this.setLookPosition(var1.x, var1.y, var1.z);
   }
}
