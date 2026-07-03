package sg;

import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class 3Н extends Я1 implements Consumer {
   ЭЩ body;
   ЭЩ legBackRight;
   ЭЩ legBackLeft;
   ЭЩ legFrontRight;
   ЭЩ legFrontLeft;
   ЭЩ tail;
   ЭЩ mane;
   ЭЩ head;
   ЭЩ headChild;
   ЭЩ tailChild;

   @Override
   protected Iterable getBodyParts() {
      return ImmutableList.of(this.body, this.legBackRight, this.legBackLeft, this.legFrontRight, this.legFrontLeft, this.tail, this.mane);
   }

   @Override
   protected Iterable getHeadParts() {
      return ImmutableList.of(this.head);
   }

   public void setRotationAngles(Уж var1, float var2, float var3, float var4, float var5, float var6) {
      this.head.rotateAngleX = var6 * (float) (Math.PI / 180.0);
      this.head.rotateAngleY = var5 * (float) (Math.PI / 180.0);
      this.tail.rotateAngleX = var4;
   }

   public void setLivingAnimations(Уж var1, float var2, float var3, float var4) {
      if (var1.func_233678_J__()) {
         this.tail.rotateAngleY = 0.0F;
      } else {
         this.tail.rotateAngleY = УХ.cos(var2 * 0.6662F) * 1.4F * var3;
      }

      if (var1.isSleeping()) {
         this.mane.setRotationPoint(-1.0F, 16.0F, -3.0F);
         this.mane.rotateAngleX = (float) (Math.PI * 2.0 / 5.0);
         this.mane.rotateAngleY = 0.0F;
         this.body.setRotationPoint(0.0F, 18.0F, 0.0F);
         this.body.rotateAngleX = (float) (Math.PI / 4);
         this.tail.setRotationPoint(-1.0F, 21.0F, 6.0F);
         this.legBackRight.setRotationPoint(-2.5F, 22.7F, 2.0F);
         this.legBackRight.rotateAngleX = (float) (Math.PI * 3.0 / 2.0);
         this.legBackLeft.setRotationPoint(0.5F, 22.7F, 2.0F);
         this.legBackLeft.rotateAngleX = (float) (Math.PI * 3.0 / 2.0);
         this.legFrontRight.rotateAngleX = 5.811947F;
         this.legFrontRight.setRotationPoint(-2.49F, 17.0F, -4.0F);
         this.legFrontLeft.rotateAngleX = 5.811947F;
         this.legFrontLeft.setRotationPoint(0.51F, 17.0F, -4.0F);
      } else {
         this.body.setRotationPoint(0.0F, 14.0F, 2.0F);
         this.body.rotateAngleX = (float) (Math.PI / 2);
         this.mane.setRotationPoint(-1.0F, 14.0F, -3.0F);
         this.mane.rotateAngleX = this.body.rotateAngleX;
         this.tail.setRotationPoint(-1.0F, 12.0F, 8.0F);
         this.legBackRight.setRotationPoint(-2.5F, 16.0F, 7.0F);
         this.legBackLeft.setRotationPoint(0.5F, 16.0F, 7.0F);
         this.legFrontRight.setRotationPoint(-2.5F, 16.0F, -4.0F);
         this.legFrontLeft.setRotationPoint(0.5F, 16.0F, -4.0F);
         this.legBackRight.rotateAngleX = УХ.cos(var2 * 0.6662F) * 1.4F * var3;
         this.legBackLeft.rotateAngleX = УХ.cos(var2 * 0.6662F + (float) Math.PI) * 1.4F * var3;
         this.legFrontRight.rotateAngleX = УХ.cos(var2 * 0.6662F + (float) Math.PI) * 1.4F * var3;
         this.legFrontLeft.rotateAngleX = УХ.cos(var2 * 0.6662F) * 1.4F * var3;
      }

      this.headChild.rotateAngleZ = var1.getInterestedAngle(var4) + var1.getShakeAngle(var4, 0.0F);
      this.mane.rotateAngleZ = var1.getShakeAngle(var4, -0.08F);
      this.body.rotateAngleZ = var1.getShakeAngle(var4, -0.16F);
      this.tailChild.rotateAngleZ = var1.getShakeAngle(var4, -0.2F);
   }

   public _Н/* $VF was: 3Н*/() {
      float var1 = 0.0F;
      float var2 = 13.5F;
      this.head = new ЭЩ(this, 0, 0);
      this.head.setRotationPoint(-1.0F, 13.5F, -7.0F);
      this.headChild = new ЭЩ(this, 0, 0);
      this.headChild.addBox(-2.0F, -3.0F, -2.0F, 6.0F, 6.0F, 4.0F, 0.0F);
      this.head.addChild(this.headChild);
      this.body = new ЭЩ(this, 18, 14);
      this.body.addBox(-3.0F, -2.0F, -3.0F, 6.0F, 9.0F, 6.0F, 0.0F);
      this.body.setRotationPoint(0.0F, 14.0F, 2.0F);
      this.mane = new ЭЩ(this, 21, 0);
      this.mane.addBox(-3.0F, -3.0F, -3.0F, 8.0F, 6.0F, 7.0F, 0.0F);
      this.mane.setRotationPoint(-1.0F, 14.0F, 2.0F);
      this.legBackRight = new ЭЩ(this, 0, 18);
      this.legBackRight.addBox(0.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F, 0.0F);
      this.legBackRight.setRotationPoint(-2.5F, 16.0F, 7.0F);
      this.legBackLeft = new ЭЩ(this, 0, 18);
      this.legBackLeft.addBox(0.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F, 0.0F);
      this.legBackLeft.setRotationPoint(0.5F, 16.0F, 7.0F);
      this.legFrontRight = new ЭЩ(this, 0, 18);
      this.legFrontRight.addBox(0.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F, 0.0F);
      this.legFrontRight.setRotationPoint(-2.5F, 16.0F, -4.0F);
      this.legFrontLeft = new ЭЩ(this, 0, 18);
      this.legFrontLeft.addBox(0.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F, 0.0F);
      this.legFrontLeft.setRotationPoint(0.5F, 16.0F, -4.0F);
      this.tail = new ЭЩ(this, 9, 18);
      this.tail.setRotationPoint(-1.0F, 12.0F, 8.0F);
      this.tailChild = new ЭЩ(this, 9, 18);
      this.tailChild.addBox(0.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F, 0.0F);
      this.tail.addChild(this.tailChild);
      this.headChild.setTextureOffset(16, 14).addBox(-2.0F, -5.0F, 0.0F, 2.0F, 2.0F, 1.0F, 0.0F);
      this.headChild.setTextureOffset(16, 14).addBox(2.0F, -5.0F, 0.0F, 2.0F, 2.0F, 1.0F, 0.0F);
      this.headChild.setTextureOffset(0, 10).addBox(-0.5F, 0.0F, -5.0F, 3.0F, 3.0F, 4.0F, 0.0F);
   }
}
