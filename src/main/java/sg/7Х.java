package sg;

import catlavan.render.MatrixStack;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import java.util.function.Consumer;

public class 7Х extends ЧЮ implements Consumer, Гг, зЙ {
   ЭЩ standBase;
   ЭЩ bipedLeftArm;
   ЭЩ bipedRightArm;
   ЭЩ bipedLeftLeg;
   ЭЩ bipedRightLeg;
   ЭЩ standRightSide;
   ЭЩ standLeftSide;
   ЭЩ standWaist;
   ЭЩ bipedHead = new ЭЩ(this, 0, 0);
   ЭЩ bipedBody;
   ЭЩ bipedHeadwear;

   public void setLivingAnimations(诶ч var1, float var2, float var3, float var4) {
      this.standBase.rotateAngleX = 0.0F;
      this.standBase.rotateAngleY = (float) (Math.PI / 180.0) * -УХ.interpolateAngle(var4, var1.prevRotationYaw, var1.rotationYaw);
      this.standBase.rotateAngleZ = 0.0F;
   }

   @Override
   public void translateHand(аь var1, MatrixStack var2) {
      ЭЩ var3 = this.getArmForSide(var1);
      boolean var4 = var3.showModel;
      var3.showModel = true;
      super.translateHand(var1, var2);
      var3.showModel = var4;
   }

   @Override
   public void setRotationAngles(诶ч var1, float var2, float var3, float var4, float var5, float var6) {
      super.setRotationAngles(var1, var2, var3, var4, var5, var6);
      this.bipedLeftArm.showModel = var1.getShowArms();
      this.bipedRightArm.showModel = var1.getShowArms();
      this.standBase.showModel = !var1.hasNoBasePlate();
      this.bipedLeftLeg.setRotationPoint(1.9F, 12.0F, 0.0F);
      this.bipedRightLeg.setRotationPoint(-1.9F, 12.0F, 0.0F);
      this.standRightSide.rotateAngleX = (float) (Math.PI / 180.0) * var1.getBodyRotation().getX();
      this.standRightSide.rotateAngleY = (float) (Math.PI / 180.0) * var1.getBodyRotation().getY();
      this.standRightSide.rotateAngleZ = (float) (Math.PI / 180.0) * var1.getBodyRotation().getZ();
      this.standLeftSide.rotateAngleX = (float) (Math.PI / 180.0) * var1.getBodyRotation().getX();
      this.standLeftSide.rotateAngleY = (float) (Math.PI / 180.0) * var1.getBodyRotation().getY();
      this.standLeftSide.rotateAngleZ = (float) (Math.PI / 180.0) * var1.getBodyRotation().getZ();
      this.standWaist.rotateAngleX = (float) (Math.PI / 180.0) * var1.getBodyRotation().getX();
      this.standWaist.rotateAngleY = (float) (Math.PI / 180.0) * var1.getBodyRotation().getY();
      this.standWaist.rotateAngleZ = (float) (Math.PI / 180.0) * var1.getBodyRotation().getZ();
   }

   public _Х/* $VF was: 7Х*/() {
      this(0.0F);
   }

   @Override
   protected Iterable getBodyParts() {
      return Iterables.concat(super.getBodyParts(), ImmutableList.of(this.standRightSide, this.standLeftSide, this.standWaist, this.standBase));
   }

   public _Х/* $VF was: 7Х*/(float var1) {
      super(var1, 64, 64);
      this.bipedHead.addBox(-1.0F, -7.0F, -1.0F, 2.0F, 7.0F, 2.0F, var1);
      this.bipedHead.setRotationPoint(0.0F, 0.0F, 0.0F);
      this.bipedBody = new ЭЩ(this, 0, 26);
      this.bipedBody.addBox(-6.0F, 0.0F, -1.5F, 12.0F, 3.0F, 3.0F, var1);
      this.bipedBody.setRotationPoint(0.0F, 0.0F, 0.0F);
      this.bipedRightArm = new ЭЩ(this, 24, 0);
      this.bipedRightArm.addBox(-2.0F, -2.0F, -1.0F, 2.0F, 12.0F, 2.0F, var1);
      this.bipedRightArm.setRotationPoint(-5.0F, 2.0F, 0.0F);
      this.bipedLeftArm = new ЭЩ(this, 32, 16);
      this.bipedLeftArm.mirror = true;
      this.bipedLeftArm.addBox(0.0F, -2.0F, -1.0F, 2.0F, 12.0F, 2.0F, var1);
      this.bipedLeftArm.setRotationPoint(5.0F, 2.0F, 0.0F);
      this.bipedRightLeg = new ЭЩ(this, 8, 0);
      this.bipedRightLeg.addBox(-1.0F, 0.0F, -1.0F, 2.0F, 11.0F, 2.0F, var1);
      this.bipedRightLeg.setRotationPoint(-1.9F, 12.0F, 0.0F);
      this.bipedLeftLeg = new ЭЩ(this, 40, 16);
      this.bipedLeftLeg.mirror = true;
      this.bipedLeftLeg.addBox(-1.0F, 0.0F, -1.0F, 2.0F, 11.0F, 2.0F, var1);
      this.bipedLeftLeg.setRotationPoint(1.9F, 12.0F, 0.0F);
      this.standRightSide = new ЭЩ(this, 16, 0);
      this.standRightSide.addBox(-3.0F, 3.0F, -1.0F, 2.0F, 7.0F, 2.0F, var1);
      this.standRightSide.setRotationPoint(0.0F, 0.0F, 0.0F);
      this.standRightSide.showModel = true;
      this.standLeftSide = new ЭЩ(this, 48, 16);
      this.standLeftSide.addBox(1.0F, 3.0F, -1.0F, 2.0F, 7.0F, 2.0F, var1);
      this.standLeftSide.setRotationPoint(0.0F, 0.0F, 0.0F);
      this.standWaist = new ЭЩ(this, 0, 48);
      this.standWaist.addBox(-4.0F, 10.0F, -1.0F, 8.0F, 2.0F, 2.0F, var1);
      this.standWaist.setRotationPoint(0.0F, 0.0F, 0.0F);
      this.standBase = new ЭЩ(this, 0, 32);
      this.standBase.addBox(-6.0F, 11.0F, -6.0F, 12.0F, 1.0F, 12.0F, var1);
      this.standBase.setRotationPoint(0.0F, 12.0F, 0.0F);
      this.bipedHeadwear.showModel = false;
   }
}
