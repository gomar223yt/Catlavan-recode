package sg;

import catlavan.render.MatrixStack;
import java.util.function.Consumer;

public class ЪЛ extends ШС implements Consumer, Гг, зЙ {
   ЭЩ bipedRightArm;
   ЭЩ bipedLeftArm;
   ЭЩ bipedRightLeg;
   ЭЩ bipedLeftLeg;
   лЮ rightArmPose;
   лЮ leftArmPose;
   float swingProgress;

   public ЪЛ(float var1, boolean var2) {
      super(var1);
      if (!var2) {
         this.bipedRightArm = new ЭЩ(this, 40, 16);
         this.bipedRightArm.addBox(-1.0F, -2.0F, -1.0F, 2.0F, 12.0F, 2.0F, var1);
         this.bipedRightArm.setRotationPoint(-5.0F, 2.0F, 0.0F);
         this.bipedLeftArm = new ЭЩ(this, 40, 16);
         this.bipedLeftArm.mirror = true;
         this.bipedLeftArm.addBox(-1.0F, -2.0F, -1.0F, 2.0F, 12.0F, 2.0F, var1);
         this.bipedLeftArm.setRotationPoint(5.0F, 2.0F, 0.0F);
         this.bipedRightLeg = new ЭЩ(this, 0, 16);
         this.bipedRightLeg.addBox(-1.0F, 0.0F, -1.0F, 2.0F, 12.0F, 2.0F, var1);
         this.bipedRightLeg.setRotationPoint(-2.0F, 12.0F, 0.0F);
         this.bipedLeftLeg = new ЭЩ(this, 0, 16);
         this.bipedLeftLeg.mirror = true;
         this.bipedLeftLeg.addBox(-1.0F, 0.0F, -1.0F, 2.0F, 12.0F, 2.0F, var1);
         this.bipedLeftLeg.setRotationPoint(2.0F, 12.0F, 0.0F);
      }
   }

   @Override
   public void translateHand(аь var1, MatrixStack var2) {
      float var3 = var1 == аь.RIGHT ? 1.0F : -1.0F;
      ЭЩ var4 = this.getArmForSide(var1);
      var4.rotationPointX += var3;
      var4.translateRotate(var2);
      var4.rotationPointX -= var3;
   }

   public void setLivingAnimations(0Ф var1, float var2, float var3, float var4) {
      this.rightArmPose = лЮ.EMPTY;
      this.leftArmPose = лЮ.EMPTY;
      мЕ var5 = var1.getHeldItem(ф.MAIN_HAND);
      if (var5.getItem() == оТ.BOW && var1.isAggressive()) {
         if (var1.getPrimaryHand() == аь.RIGHT) {
            this.rightArmPose = лЮ.BOW_AND_ARROW;
         } else {
            this.leftArmPose = лЮ.BOW_AND_ARROW;
         }
      }

      super.setLivingAnimations((ск)var1, var2, var3, var4);
   }

   public ЪЛ() {
      this(0.0F, false);
   }

   public void setRotationAngles(0Ф var1, float var2, float var3, float var4, float var5, float var6) {
      super.setRotationAngles((ск)var1, var2, var3, var4, var5, var6);
      мЕ var7 = var1.getHeldItemMainhand();
      if (var1.isAggressive() && (var7.isEmpty() || var7.getItem() != оТ.BOW)) {
         float var8 = УХ.sin(this.swingProgress * (float) Math.PI);
         float var9 = УХ.sin((1.0F - (1.0F - this.swingProgress) * (1.0F - this.swingProgress)) * (float) Math.PI);
         this.bipedRightArm.rotateAngleZ = 0.0F;
         this.bipedLeftArm.rotateAngleZ = 0.0F;
         this.bipedRightArm.rotateAngleY = -(0.1F - var8 * 0.6F);
         this.bipedLeftArm.rotateAngleY = 0.1F - var8 * 0.6F;
         this.bipedRightArm.rotateAngleX = (float) (-Math.PI / 2);
         this.bipedLeftArm.rotateAngleX = (float) (-Math.PI / 2);
         this.bipedRightArm.rotateAngleX -= var8 * 1.2F - var9 * 0.4F;
         this.bipedLeftArm.rotateAngleX -= var8 * 1.2F - var9 * 0.4F;
         Цд.func_239101_a_(this.bipedRightArm, this.bipedLeftArm, var4);
      }
   }
}
