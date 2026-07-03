package sg;

import java.util.function.Consumer;

public class Йl extends ьП implements Consumer, Гг, зЙ {
   ЭЩ bipedRightArm;
   ЭЩ bipedRightLeg;
   лЮ leftArmPose;
   ЭЩ bipedLeftArm;
   лЮ rightArmPose;
   float swimAnimation;
   ЭЩ bipedLeftLeg;
   ЭЩ bipedHead;

   public Йl(float var1, float var2, int var3, int var4) {
      super(var1, var2, var3, var4);
      this.bipedRightArm = new ЭЩ(this, 32, 48);
      this.bipedRightArm.addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, var1);
      this.bipedRightArm.setRotationPoint(-5.0F, 2.0F + var2, 0.0F);
      this.bipedRightLeg = new ЭЩ(this, 16, 48);
      this.bipedRightLeg.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, var1);
      this.bipedRightLeg.setRotationPoint(-1.9F, 12.0F + var2, 0.0F);
   }

   public void setRotationAngles(ЭД var1, float var2, float var3, float var4, float var5, float var6) {
      super.setRotationAngles(var1, var2, var3, var4, var5, var6);
      if (this.leftArmPose == лЮ.THROW_SPEAR) {
         this.bipedLeftArm.rotateAngleX = this.bipedLeftArm.rotateAngleX * 0.5F - (float) Math.PI;
         this.bipedLeftArm.rotateAngleY = 0.0F;
      }

      if (this.rightArmPose == лЮ.THROW_SPEAR) {
         this.bipedRightArm.rotateAngleX = this.bipedRightArm.rotateAngleX * 0.5F - (float) Math.PI;
         this.bipedRightArm.rotateAngleY = 0.0F;
      }

      if (this.swimAnimation > 0.0F) {
         this.bipedRightArm.rotateAngleX = this.rotLerpRad(this.swimAnimation, this.bipedRightArm.rotateAngleX, (float) (-Math.PI * 4.0 / 5.0))
            + this.swimAnimation * 0.35F * УХ.sin(0.1F * var4);
         this.bipedLeftArm.rotateAngleX = this.rotLerpRad(this.swimAnimation, this.bipedLeftArm.rotateAngleX, (float) (-Math.PI * 4.0 / 5.0))
            - this.swimAnimation * 0.35F * УХ.sin(0.1F * var4);
         this.bipedRightArm.rotateAngleZ = this.rotLerpRad(this.swimAnimation, this.bipedRightArm.rotateAngleZ, -0.15F);
         this.bipedLeftArm.rotateAngleZ = this.rotLerpRad(this.swimAnimation, this.bipedLeftArm.rotateAngleZ, 0.15F);
         this.bipedLeftLeg.rotateAngleX = this.bipedLeftLeg.rotateAngleX - this.swimAnimation * 0.55F * УХ.sin(0.1F * var4);
         this.bipedRightLeg.rotateAngleX = this.bipedRightLeg.rotateAngleX + this.swimAnimation * 0.55F * УХ.sin(0.1F * var4);
         this.bipedHead.rotateAngleX = 0.0F;
      }
   }

   public Йl(float var1, boolean var2) {
      super(var1, 0.0F, 64, var2 ? 32 : 64);
   }

   public void setLivingAnimations(ЭД var1, float var2, float var3, float var4) {
      this.rightArmPose = лЮ.EMPTY;
      this.leftArmPose = лЮ.EMPTY;
      мЕ var5 = var1.getHeldItem(ф.MAIN_HAND);
      if (var5.getItem() == оТ.TRIDENT && var1.isAggressive()) {
         if (var1.getPrimaryHand() == аь.RIGHT) {
            this.rightArmPose = лЮ.THROW_SPEAR;
         } else {
            this.leftArmPose = лЮ.THROW_SPEAR;
         }
      }

      super.setLivingAnimations(var1, var2, var3, var4);
   }
}
