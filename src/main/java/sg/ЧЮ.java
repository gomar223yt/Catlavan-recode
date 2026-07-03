package sg;

import java.util.function.Consumer;

public class ЧЮ extends ШС implements Consumer, Гг, зЙ {
   ЭЩ bipedHead;
   ЭЩ bipedBody;
   ЭЩ bipedLeftArm;
   ЭЩ bipedRightArm;
   ЭЩ bipedLeftLeg;
   ЭЩ bipedRightLeg;
   ЭЩ bipedHeadwear;

   protected ЧЮ(float var1, int var2, int var3) {
      super(var1, 0.0F, var2, var3);
   }

   public void setRotationAngles(诶ч var1, float var2, float var3, float var4, float var5, float var6) {
      this.bipedHead.rotateAngleX = (float) (Math.PI / 180.0) * var1.getHeadRotation().getX();
      this.bipedHead.rotateAngleY = (float) (Math.PI / 180.0) * var1.getHeadRotation().getY();
      this.bipedHead.rotateAngleZ = (float) (Math.PI / 180.0) * var1.getHeadRotation().getZ();
      this.bipedHead.setRotationPoint(0.0F, 1.0F, 0.0F);
      this.bipedBody.rotateAngleX = (float) (Math.PI / 180.0) * var1.getBodyRotation().getX();
      this.bipedBody.rotateAngleY = (float) (Math.PI / 180.0) * var1.getBodyRotation().getY();
      this.bipedBody.rotateAngleZ = (float) (Math.PI / 180.0) * var1.getBodyRotation().getZ();
      this.bipedLeftArm.rotateAngleX = (float) (Math.PI / 180.0) * var1.getLeftArmRotation().getX();
      this.bipedLeftArm.rotateAngleY = (float) (Math.PI / 180.0) * var1.getLeftArmRotation().getY();
      this.bipedLeftArm.rotateAngleZ = (float) (Math.PI / 180.0) * var1.getLeftArmRotation().getZ();
      this.bipedRightArm.rotateAngleX = (float) (Math.PI / 180.0) * var1.getRightArmRotation().getX();
      this.bipedRightArm.rotateAngleY = (float) (Math.PI / 180.0) * var1.getRightArmRotation().getY();
      this.bipedRightArm.rotateAngleZ = (float) (Math.PI / 180.0) * var1.getRightArmRotation().getZ();
      this.bipedLeftLeg.rotateAngleX = (float) (Math.PI / 180.0) * var1.getLeftLegRotation().getX();
      this.bipedLeftLeg.rotateAngleY = (float) (Math.PI / 180.0) * var1.getLeftLegRotation().getY();
      this.bipedLeftLeg.rotateAngleZ = (float) (Math.PI / 180.0) * var1.getLeftLegRotation().getZ();
      this.bipedLeftLeg.setRotationPoint(1.9F, 11.0F, 0.0F);
      this.bipedRightLeg.rotateAngleX = (float) (Math.PI / 180.0) * var1.getRightLegRotation().getX();
      this.bipedRightLeg.rotateAngleY = (float) (Math.PI / 180.0) * var1.getRightLegRotation().getY();
      this.bipedRightLeg.rotateAngleZ = (float) (Math.PI / 180.0) * var1.getRightLegRotation().getZ();
      this.bipedRightLeg.setRotationPoint(-1.9F, 11.0F, 0.0F);
      this.bipedHeadwear.copyModelAngles(this.bipedHead);
   }

   public ЧЮ(float var1) {
      this(var1, 64, 32);
   }
}
