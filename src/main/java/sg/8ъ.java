package sg;

import java.util.function.Consumer;

public class 8ъ extends 3弟 implements Consumer, Гг, зЙ {
   ЭЩ bipedBody;
   ЭЩ field_241660_y_;
   ЭЩ bipedHead;
   ЭЩ field_241661_z_;
   ЭЩ bipedLeftArm;
   ЭЩ field_241658_A_;
   ЭЩ bipedRightArm;
   ЭЩ field_241659_B_;
   ЭЩ field_239115_a_;
   ЭЩ field_239116_b_;
   float swingProgress;
   ЭЩ bipedLeftLegwear;
   ЭЩ bipedLeftLeg;
   ЭЩ bipedRightLegwear;
   ЭЩ bipedRightLeg;
   ЭЩ bipedLeftArmwear;
   ЭЩ bipedRightArmwear;
   ЭЩ bipedBodyWear;
   ЭЩ bipedHeadwear;
   int textureWidth;
   int textureHeight;

   public void setRotationAngles(0Ф var1, float var2, float var3, float var4, float var5, float var6) {
      this.bipedBody.copyModelAngles(this.field_241660_y_);
      this.bipedHead.copyModelAngles(this.field_241661_z_);
      this.bipedLeftArm.copyModelAngles(this.field_241658_A_);
      this.bipedRightArm.copyModelAngles(this.field_241659_B_);
      super.setRotationAngles((ск)var1, var2, var3, var4, var5, var6);
      float var7 = (float) (Math.PI / 6);
      float var8 = var4 * 0.1F + var2 * 0.5F;
      float var9 = 0.08F + var3 * 0.4F;
      this.field_239115_a_.rotateAngleZ = (float) (-Math.PI / 6) - УХ.cos(var8 * 1.2F) * var9;
      this.field_239116_b_.rotateAngleZ = (float) (Math.PI / 6) + УХ.cos(var8) * var9;
      if (var1 instanceof фй) {
         фй var10 = (фй)var1;
         0н var11 = var10.func_234424_eM_();
         if (var11 == 0н.DANCING) {
            float var12 = var4 / 60.0F;
            this.field_239116_b_.rotateAngleZ = (float) (Math.PI / 6) + (float) (Math.PI / 180.0) * УХ.sin(var12 * 30.0F) * 10.0F;
            this.field_239115_a_.rotateAngleZ = (float) (-Math.PI / 6) - (float) (Math.PI / 180.0) * УХ.cos(var12 * 30.0F) * 10.0F;
            this.bipedHead.rotationPointX = УХ.sin(var12 * 10.0F);
            this.bipedHead.rotationPointY = УХ.sin(var12 * 40.0F) + 0.4F;
            this.bipedRightArm.rotateAngleZ = (float) (Math.PI / 180.0) * (70.0F + УХ.cos(var12 * 40.0F) * 10.0F);
            this.bipedLeftArm.rotateAngleZ = this.bipedRightArm.rotateAngleZ * -1.0F;
            this.bipedRightArm.rotationPointY = УХ.sin(var12 * 40.0F) * 0.5F + 1.5F;
            this.bipedLeftArm.rotationPointY = УХ.sin(var12 * 40.0F) * 0.5F + 1.5F;
            this.bipedBody.rotationPointY = УХ.sin(var12 * 40.0F) * 0.35F;
         } else if (var11 == 0н.ATTACKING_WITH_MELEE_WEAPON && this.swingProgress == 0.0F) {
            this.func_239117_a_(var1);
         } else if (var11 == 0н.CROSSBOW_HOLD) {
            Цд.func_239104_a_(this.bipedRightArm, this.bipedLeftArm, this.bipedHead, !var1.isLeftHanded());
         } else if (var11 == 0н.CROSSBOW_CHARGE) {
            Цд.func_239102_a_(this.bipedRightArm, this.bipedLeftArm, var1, !var1.isLeftHanded());
         } else if (var11 == 0н.ADMIRING_ITEM) {
            this.bipedHead.rotateAngleX = 0.5F;
            this.bipedHead.rotateAngleY = 0.0F;
            if (var1.isLeftHanded()) {
               this.bipedRightArm.rotateAngleY = -0.5F;
               this.bipedRightArm.rotateAngleX = -0.9F;
            } else {
               this.bipedLeftArm.rotateAngleY = 0.5F;
               this.bipedLeftArm.rotateAngleX = -0.9F;
            }
         }
      } else if (var1.getType() == 1Х.ZOMBIFIED_PIGLIN) {
         Цд.func_239105_a_(this.bipedLeftArm, this.bipedRightArm, var1.isAggressive(), this.swingProgress, var4);
      }

      this.bipedLeftLegwear.copyModelAngles(this.bipedLeftLeg);
      this.bipedRightLegwear.copyModelAngles(this.bipedRightLeg);
      this.bipedLeftArmwear.copyModelAngles(this.bipedLeftArm);
      this.bipedRightArmwear.copyModelAngles(this.bipedRightArm);
      this.bipedBodyWear.copyModelAngles(this.bipedBody);
      this.bipedHeadwear.copyModelAngles(this.bipedHead);
   }

   protected void func_230486_a_(0Ф var1, float var2) {
      if (this.swingProgress > 0.0F && var1 instanceof пф && ((пф)var1).func_234424_eM_() == 0н.ATTACKING_WITH_MELEE_WEAPON) {
         Цд.func_239103_a_(this.bipedRightArm, this.bipedLeftArm, var1, this.swingProgress, var2);
      } else {
         super.func_230486_a_(var1, var2);
      }
   }

   private void func_239117_a_(0Ф var1) {
      if (var1.isLeftHanded()) {
         this.bipedLeftArm.rotateAngleX = -1.8F;
      } else {
         this.bipedRightArm.rotateAngleX = -1.8F;
      }
   }

   public _ъ/* $VF was: 8ъ*/(float var1, int var2, int var3) {
      super(var1, false);
      this.textureWidth = var2;
      this.textureHeight = var3;
      this.bipedBody = new ЭЩ(this, 16, 16);
      this.bipedBody.addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, var1);
      this.bipedHead = new ЭЩ(this);
      this.bipedHead.setTextureOffset(0, 0).addBox(-5.0F, -8.0F, -4.0F, 10.0F, 8.0F, 8.0F, var1);
      this.bipedHead.setTextureOffset(31, 1).addBox(-2.0F, -4.0F, -5.0F, 4.0F, 4.0F, 1.0F, var1);
      this.bipedHead.setTextureOffset(2, 4).addBox(2.0F, -2.0F, -5.0F, 1.0F, 2.0F, 1.0F, var1);
      this.bipedHead.setTextureOffset(2, 0).addBox(-3.0F, -2.0F, -5.0F, 1.0F, 2.0F, 1.0F, var1);
      this.field_239115_a_ = new ЭЩ(this);
      this.field_239115_a_.setRotationPoint(4.5F, -6.0F, 0.0F);
      this.field_239115_a_.setTextureOffset(51, 6).addBox(0.0F, 0.0F, -2.0F, 1.0F, 5.0F, 4.0F, var1);
      this.bipedHead.addChild(this.field_239115_a_);
      this.field_239116_b_ = new ЭЩ(this);
      this.field_239116_b_.setRotationPoint(-4.5F, -6.0F, 0.0F);
      this.field_239116_b_.setTextureOffset(39, 6).addBox(-1.0F, 0.0F, -2.0F, 1.0F, 5.0F, 4.0F, var1);
      this.bipedHead.addChild(this.field_239116_b_);
      this.bipedHeadwear = new ЭЩ(this);
      this.field_241660_y_ = this.bipedBody.getModelAngleCopy();
      this.field_241661_z_ = this.bipedHead.getModelAngleCopy();
      this.field_241658_A_ = this.bipedLeftArm.getModelAngleCopy();
      this.field_241659_B_ = this.bipedLeftArm.getModelAngleCopy();
   }
}
