package sg;

import catlavan.render.MatrixStack;
import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;
import java.util.function.Function;

public class ШС extends 西ы implements Consumer, Гг, зЙ {
   float swimAnimation;
   ЭЩ bipedHead;
   ЭЩ bipedHeadwear;
   ЭЩ bipedBody;
   ЭЩ bipedRightArm;
   ЭЩ bipedLeftArm;
   ЭЩ bipedRightLeg;
   ЭЩ bipedLeftLeg;
   float swingProgress;
   лЮ leftArmPose = лЮ.EMPTY;
   лЮ rightArmPose = лЮ.EMPTY;
   int textureWidth;
   int textureHeight;
   boolean isSitting;
   boolean isSneak;

   public ШС(float var1) {
      this(Аж::getEntityCutoutNoCull, var1, 0.0F, 64, 32);
   }

   public void setLivingAnimations(ск var1, float var2, float var3, float var4) {
      this.swimAnimation = var1.getSwimAnimation(var4);
      super.setLivingAnimations(var1, var2, var3, var4);
   }

   private float getArmAngleSq(float var1) {
      return -65.0F * var1 + var1 * var1;
   }

   public void setVisible(boolean var1) {
      this.bipedHead.showModel = var1;
      this.bipedHeadwear.showModel = var1;
      this.bipedBody.showModel = var1;
      this.bipedRightArm.showModel = var1;
      this.bipedLeftArm.showModel = var1;
      this.bipedRightLeg.showModel = var1;
      this.bipedLeftLeg.showModel = var1;
   }

   protected void func_230486_a_(ск var1, float var2) {
      if (!(this.swingProgress <= 0.0F)) {
         аь var3 = this.getMainHand(var1);
         ЭЩ var4 = this.getArmForSide(var3);
         float var5 = this.swingProgress;
         this.bipedBody.rotateAngleY = УХ.sin(УХ.sqrt(var5) * (float) (Math.PI * 2)) * 0.2F;
         if (var3 == аь.LEFT) {
            this.bipedBody.rotateAngleY *= -1.0F;
         }

         this.bipedRightArm.rotationPointZ = УХ.sin(this.bipedBody.rotateAngleY) * 5.0F;
         this.bipedRightArm.rotationPointX = -УХ.cos(this.bipedBody.rotateAngleY) * 5.0F;
         this.bipedLeftArm.rotationPointZ = -УХ.sin(this.bipedBody.rotateAngleY) * 5.0F;
         this.bipedLeftArm.rotationPointX = УХ.cos(this.bipedBody.rotateAngleY) * 5.0F;
         this.bipedRightArm.rotateAngleY = this.bipedRightArm.rotateAngleY + this.bipedBody.rotateAngleY;
         this.bipedLeftArm.rotateAngleY = this.bipedLeftArm.rotateAngleY + this.bipedBody.rotateAngleY;
         this.bipedLeftArm.rotateAngleX = this.bipedLeftArm.rotateAngleX + this.bipedBody.rotateAngleY;
         var5 = 1.0F - this.swingProgress;
         var5 *= var5;
         var5 *= var5;
         var5 = 1.0F - var5;
         float var6 = УХ.sin(var5 * (float) Math.PI);
         float var7 = УХ.sin(this.swingProgress * (float) Math.PI) * -(this.bipedHead.rotateAngleX - 0.7F) * 0.75F;
         var4.rotateAngleX = (float)((double)var4.rotateAngleX - ((double)var6 * 1.2 + (double)var7));
         var4.rotateAngleY = var4.rotateAngleY + this.bipedBody.rotateAngleY * 2.0F;
         var4.rotateAngleZ = var4.rotateAngleZ + УХ.sin(this.swingProgress * (float) Math.PI) * -0.4F;
      }
   }

   public ШС(Function var1, float var2, float var3, int var4, int var5) {
      super(var1, true, 16.0F, 0.0F, 2.0F, 2.0F, 24.0F);
      this.textureWidth = var4;
      this.textureHeight = var5;
      this.bipedHead = new ЭЩ(this, 0, 0);
      this.bipedHead.addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, var2);
      this.bipedHead.setRotationPoint(0.0F, 0.0F + var3, 0.0F);
      this.bipedHeadwear = new ЭЩ(this, 32, 0);
      this.bipedHeadwear.addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, var2 + 0.5F);
      this.bipedHeadwear.setRotationPoint(0.0F, 0.0F + var3, 0.0F);
      this.bipedBody = new ЭЩ(this, 16, 16);
      this.bipedBody.addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, var2);
      this.bipedBody.setRotationPoint(0.0F, 0.0F + var3, 0.0F);
      this.bipedRightArm = new ЭЩ(this, 40, 16);
      this.bipedRightArm.addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, var2);
      this.bipedRightArm.setRotationPoint(-5.0F, 2.0F + var3, 0.0F);
      this.bipedLeftArm = new ЭЩ(this, 40, 16);
      this.bipedLeftArm.mirror = true;
      this.bipedLeftArm.addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, var2);
      this.bipedLeftArm.setRotationPoint(5.0F, 2.0F + var3, 0.0F);
      this.bipedRightLeg = new ЭЩ(this, 0, 16);
      this.bipedRightLeg.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, var2);
      this.bipedRightLeg.setRotationPoint(-1.9F, 12.0F + var3, 0.0F);
      this.bipedLeftLeg = new ЭЩ(this, 0, 16);
      this.bipedLeftLeg.mirror = true;
      this.bipedLeftLeg.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, var2);
      this.bipedLeftLeg.setRotationPoint(1.9F, 12.0F + var3, 0.0F);
   }

   @Override
   public void translateHand(аь var1, MatrixStack var2) {
      this.getArmForSide(var1).translateRotate(var2);
   }

   private void func_241655_c_(ск var1) {
      switch (гс.$SwitchMap$net$minecraft$client$renderer$entity$model$BipedModel$ArmPose[this.leftArmPose.ordinal()]) {
         case 1:
            this.bipedLeftArm.rotateAngleY = 0.0F;
            break;
         case 2:
            this.bipedLeftArm.rotateAngleX = this.bipedLeftArm.rotateAngleX * 0.5F - 0.9424779F;
            this.bipedLeftArm.rotateAngleY = (float) (Math.PI / 6);
            break;
         case 3:
            this.bipedLeftArm.rotateAngleX = this.bipedLeftArm.rotateAngleX * 0.5F - (float) (Math.PI / 10);
            this.bipedLeftArm.rotateAngleY = 0.0F;
            break;
         case 4:
            this.bipedLeftArm.rotateAngleX = this.bipedLeftArm.rotateAngleX * 0.5F - (float) Math.PI;
            this.bipedLeftArm.rotateAngleY = 0.0F;
            break;
         case 5:
            this.bipedRightArm.rotateAngleY = -0.1F + this.bipedHead.rotateAngleY - 0.4F;
            this.bipedLeftArm.rotateAngleY = 0.1F + this.bipedHead.rotateAngleY;
            this.bipedRightArm.rotateAngleX = (float) (-Math.PI / 2) + this.bipedHead.rotateAngleX;
            this.bipedLeftArm.rotateAngleX = (float) (-Math.PI / 2) + this.bipedHead.rotateAngleX;
            break;
         case 6:
            Цд.func_239102_a_(this.bipedRightArm, this.bipedLeftArm, var1, false);
            break;
         case 7:
            Цд.func_239104_a_(this.bipedRightArm, this.bipedLeftArm, this.bipedHead, false);
      }
   }

   public void setRotationAngles(ск var1, float var2, float var3, float var4, float var5, float var6) {
      boolean var7 = var1.getTicksElytraFlying() > 4;
      boolean var8 = var1.isActualySwimming();
      this.bipedHead.rotateAngleY = var5 * (float) (Math.PI / 180.0);
      if (var7) {
         this.bipedHead.rotateAngleX = (float) (-Math.PI / 4);
      } else if (this.swimAnimation > 0.0F) {
         if (var8) {
            this.bipedHead.rotateAngleX = this.rotLerpRad(this.swimAnimation, this.bipedHead.rotateAngleX, (float) (-Math.PI / 4));
         } else {
            this.bipedHead.rotateAngleX = this.rotLerpRad(this.swimAnimation, this.bipedHead.rotateAngleX, var6 * (float) (Math.PI / 180.0));
         }
      } else {
         this.bipedHead.rotateAngleX = var6 * (float) (Math.PI / 180.0);
      }

      this.bipedBody.rotateAngleY = 0.0F;
      this.bipedRightArm.rotationPointZ = 0.0F;
      this.bipedRightArm.rotationPointX = -5.0F;
      this.bipedLeftArm.rotationPointZ = 0.0F;
      this.bipedLeftArm.rotationPointX = 5.0F;
      float var9 = 1.0F;
      if (var7) {
         var9 = (float)var1.getMotion().lengthSquared();
         var9 /= 0.2F;
         var9 = var9 * var9 * var9;
      }

      if (var9 < 1.0F) {
         var9 = 1.0F;
      }

      this.bipedRightArm.rotateAngleX = УХ.cos(var2 * 0.6662F + (float) Math.PI) * 2.0F * var3 * 0.5F / var9;
      this.bipedLeftArm.rotateAngleX = УХ.cos(var2 * 0.6662F) * 2.0F * var3 * 0.5F / var9;
      this.bipedRightArm.rotateAngleZ = 0.0F;
      this.bipedLeftArm.rotateAngleZ = 0.0F;
      this.bipedRightLeg.rotateAngleX = УХ.cos(var2 * 0.6662F) * 1.4F * var3 / var9;
      this.bipedLeftLeg.rotateAngleX = УХ.cos(var2 * 0.6662F + (float) Math.PI) * 1.4F * var3 / var9;
      this.bipedRightLeg.rotateAngleY = 0.0F;
      this.bipedLeftLeg.rotateAngleY = 0.0F;
      this.bipedRightLeg.rotateAngleZ = 0.0F;
      this.bipedLeftLeg.rotateAngleZ = 0.0F;
      if (this.isSitting) {
         this.bipedRightArm.rotateAngleX += (float) (-Math.PI / 5);
         this.bipedLeftArm.rotateAngleX += (float) (-Math.PI / 5);
         this.bipedRightLeg.rotateAngleX = -1.4137167F;
         this.bipedRightLeg.rotateAngleY = (float) (Math.PI / 10);
         this.bipedRightLeg.rotateAngleZ = 0.07853982F;
         this.bipedLeftLeg.rotateAngleX = -1.4137167F;
         this.bipedLeftLeg.rotateAngleY = (float) (-Math.PI / 10);
         this.bipedLeftLeg.rotateAngleZ = -0.07853982F;
      }

      this.bipedRightArm.rotateAngleY = 0.0F;
      this.bipedLeftArm.rotateAngleY = 0.0F;
      boolean var10 = var1.getPrimaryHand() == аь.RIGHT;
      boolean var11 = var10 ? this.leftArmPose.func_241657_a_() : this.rightArmPose.func_241657_a_();
      if (var10 != var11) {
         this.func_241655_c_(var1);
         this.func_241654_b_(var1);
      } else {
         this.func_241654_b_(var1);
         this.func_241655_c_(var1);
      }

      this.func_230486_a_(var1, var4);
      if (this.isSneak) {
         this.bipedBody.rotateAngleX = 0.5F;
         this.bipedRightArm.rotateAngleX += 0.4F;
         this.bipedLeftArm.rotateAngleX += 0.4F;
         this.bipedRightLeg.rotationPointZ = 4.0F;
         this.bipedLeftLeg.rotationPointZ = 4.0F;
         this.bipedRightLeg.rotationPointY = 12.2F;
         this.bipedLeftLeg.rotationPointY = 12.2F;
         this.bipedHead.rotationPointY = 4.2F;
         this.bipedBody.rotationPointY = 3.2F;
         this.bipedLeftArm.rotationPointY = 5.2F;
         this.bipedRightArm.rotationPointY = 5.2F;
      } else {
         this.bipedBody.rotateAngleX = 0.0F;
         this.bipedRightLeg.rotationPointZ = 0.1F;
         this.bipedLeftLeg.rotationPointZ = 0.1F;
         this.bipedRightLeg.rotationPointY = 12.0F;
         this.bipedLeftLeg.rotationPointY = 12.0F;
         this.bipedHead.rotationPointY = 0.0F;
         this.bipedBody.rotationPointY = 0.0F;
         this.bipedLeftArm.rotationPointY = 2.0F;
         this.bipedRightArm.rotationPointY = 2.0F;
      }

      Цд.func_239101_a_(this.bipedRightArm, this.bipedLeftArm, var4);
      if (this.swimAnimation > 0.0F) {
         float var12 = var2 % 26.0F;
         аь var13 = this.getMainHand(var1);
         float var14 = var13 == аь.RIGHT && this.swingProgress > 0.0F ? 0.0F : this.swimAnimation;
         float var15 = var13 == аь.LEFT && this.swingProgress > 0.0F ? 0.0F : this.swimAnimation;
         if (var12 < 14.0F) {
            this.bipedLeftArm.rotateAngleX = this.rotLerpRad(var15, this.bipedLeftArm.rotateAngleX, 0.0F);
            this.bipedRightArm.rotateAngleX = УХ.lerp(var14, this.bipedRightArm.rotateAngleX, 0.0F);
            this.bipedLeftArm.rotateAngleY = this.rotLerpRad(var15, this.bipedLeftArm.rotateAngleY, (float) Math.PI);
            this.bipedRightArm.rotateAngleY = УХ.lerp(var14, this.bipedRightArm.rotateAngleY, (float) Math.PI);
            this.bipedLeftArm.rotateAngleZ = this.rotLerpRad(
               var15, this.bipedLeftArm.rotateAngleZ, (float) Math.PI + 1.8707964F * this.getArmAngleSq(var12) / this.getArmAngleSq(14.0F)
            );
            this.bipedRightArm.rotateAngleZ = УХ.lerp(
               var14, this.bipedRightArm.rotateAngleZ, (float) Math.PI - 1.8707964F * this.getArmAngleSq(var12) / this.getArmAngleSq(14.0F)
            );
         } else if (var12 >= 14.0F && var12 < 22.0F) {
            float var20 = (var12 - 14.0F) / 8.0F;
            this.bipedLeftArm.rotateAngleX = this.rotLerpRad(var15, this.bipedLeftArm.rotateAngleX, (float) (Math.PI / 2) * var20);
            this.bipedRightArm.rotateAngleX = УХ.lerp(var14, this.bipedRightArm.rotateAngleX, (float) (Math.PI / 2) * var20);
            this.bipedLeftArm.rotateAngleY = this.rotLerpRad(var15, this.bipedLeftArm.rotateAngleY, (float) Math.PI);
            this.bipedRightArm.rotateAngleY = УХ.lerp(var14, this.bipedRightArm.rotateAngleY, (float) Math.PI);
            this.bipedLeftArm.rotateAngleZ = this.rotLerpRad(var15, this.bipedLeftArm.rotateAngleZ, 5.012389F - 1.8707964F * var20);
            this.bipedRightArm.rotateAngleZ = УХ.lerp(var14, this.bipedRightArm.rotateAngleZ, 1.2707963F + 1.8707964F * var20);
         } else if (var12 >= 22.0F && var12 < 26.0F) {
            float var16 = (var12 - 22.0F) / 4.0F;
            this.bipedLeftArm.rotateAngleX = this.rotLerpRad(var15, this.bipedLeftArm.rotateAngleX, (float) (Math.PI / 2) - (float) (Math.PI / 2) * var16);
            this.bipedRightArm.rotateAngleX = УХ.lerp(var14, this.bipedRightArm.rotateAngleX, (float) (Math.PI / 2) - (float) (Math.PI / 2) * var16);
            this.bipedLeftArm.rotateAngleY = this.rotLerpRad(var15, this.bipedLeftArm.rotateAngleY, (float) Math.PI);
            this.bipedRightArm.rotateAngleY = УХ.lerp(var14, this.bipedRightArm.rotateAngleY, (float) Math.PI);
            this.bipedLeftArm.rotateAngleZ = this.rotLerpRad(var15, this.bipedLeftArm.rotateAngleZ, (float) Math.PI);
            this.bipedRightArm.rotateAngleZ = УХ.lerp(var14, this.bipedRightArm.rotateAngleZ, (float) Math.PI);
         }

         float var21 = 0.3F;
         float var17 = 0.33333334F;
         this.bipedLeftLeg.rotateAngleX = УХ.lerp(this.swimAnimation, this.bipedLeftLeg.rotateAngleX, 0.3F * УХ.cos(var2 * 0.33333334F + (float) Math.PI));
         this.bipedRightLeg.rotateAngleX = УХ.lerp(this.swimAnimation, this.bipedRightLeg.rotateAngleX, 0.3F * УХ.cos(var2 * 0.33333334F));
      }

      this.bipedHeadwear.copyModelAngles(this.bipedHead);
   }

   protected ШС(float var1, float var2, int var3, int var4) {
      this(Аж::getEntityCutoutNoCull, var1, var2, var3, var4);
   }

   protected float rotLerpRad(float var1, float var2, float var3) {
      float var4 = (var3 - var2) % (float) (Math.PI * 2);
      if (var4 < (float) -Math.PI) {
         var4 += (float) (Math.PI * 2);
      }

      if (var4 >= (float) Math.PI) {
         var4 -= (float) (Math.PI * 2);
      }

      return var2 + var1 * var4;
   }

   @Override
   protected Iterable getBodyParts() {
      return ImmutableList.of(this.bipedBody, this.bipedRightArm, this.bipedLeftArm, this.bipedRightLeg, this.bipedLeftLeg, this.bipedHeadwear);
   }

   private void func_241654_b_(ск var1) {
      switch (гс.$SwitchMap$net$minecraft$client$renderer$entity$model$BipedModel$ArmPose[this.rightArmPose.ordinal()]) {
         case 1:
            this.bipedRightArm.rotateAngleY = 0.0F;
            break;
         case 2:
            this.bipedRightArm.rotateAngleX = this.bipedRightArm.rotateAngleX * 0.5F - 0.9424779F;
            this.bipedRightArm.rotateAngleY = (float) (-Math.PI / 6);
            break;
         case 3:
            this.bipedRightArm.rotateAngleX = this.bipedRightArm.rotateAngleX * 0.5F - (float) (Math.PI / 10);
            this.bipedRightArm.rotateAngleY = 0.0F;
            break;
         case 4:
            this.bipedRightArm.rotateAngleX = this.bipedRightArm.rotateAngleX * 0.5F - (float) Math.PI;
            this.bipedRightArm.rotateAngleY = 0.0F;
            break;
         case 5:
            this.bipedRightArm.rotateAngleY = -0.1F + this.bipedHead.rotateAngleY;
            this.bipedLeftArm.rotateAngleY = 0.1F + this.bipedHead.rotateAngleY + 0.4F;
            this.bipedRightArm.rotateAngleX = (float) (-Math.PI / 2) + this.bipedHead.rotateAngleX;
            this.bipedLeftArm.rotateAngleX = (float) (-Math.PI / 2) + this.bipedHead.rotateAngleX;
            break;
         case 6:
            Цд.func_239102_a_(this.bipedRightArm, this.bipedLeftArm, var1, true);
            break;
         case 7:
            Цд.func_239104_a_(this.bipedRightArm, this.bipedLeftArm, this.bipedHead, true);
      }
   }

   protected аь getMainHand(ск var1) {
      аь var2 = var1.getPrimaryHand();
      return var1.swingingHand == ф.MAIN_HAND ? var2 : var2.opposite();
   }

   public void setModelAttributes(ШС var1) {
      super.copyModelAttributesTo(var1);
      var1.leftArmPose = this.leftArmPose;
      var1.rightArmPose = this.rightArmPose;
      var1.isSneak = this.isSneak;
      var1.bipedHead.copyModelAngles(this.bipedHead);
      var1.bipedHeadwear.copyModelAngles(this.bipedHeadwear);
      var1.bipedBody.copyModelAngles(this.bipedBody);
      var1.bipedRightArm.copyModelAngles(this.bipedRightArm);
      var1.bipedLeftArm.copyModelAngles(this.bipedLeftArm);
      var1.bipedRightLeg.copyModelAngles(this.bipedRightLeg);
      var1.bipedLeftLeg.copyModelAngles(this.bipedLeftLeg);
   }

   protected ЭЩ getArmForSide(аь var1) {
      return var1 == аь.LEFT ? this.bipedLeftArm : this.bipedRightArm;
   }

   @Override
   protected Iterable getHeadParts() {
      return ImmutableList.of(this.bipedHead);
   }

   @Override
   public ЭЩ getModelHead() {
      return this.bipedHead;
   }
}
