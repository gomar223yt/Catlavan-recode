package sg;

import catlavan.render.MatrixStack;
import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class 诶Н extends Щ8 implements Consumer {
   boolean isChild;
   ЭЩ rabbitHead;
   ЭЩ rabbitLeftEar;
   ЭЩ rabbitRightEar;
   ЭЩ rabbitNose;
   ЭЩ rabbitLeftFoot = new ЭЩ(this, 26, 24);
   ЭЩ rabbitRightFoot;
   ЭЩ rabbitLeftThigh;
   ЭЩ rabbitRightThigh;
   ЭЩ rabbitBody;
   ЭЩ rabbitLeftArm;
   ЭЩ rabbitRightArm;
   ЭЩ rabbitTail;
   float jumpRotation;

   @Override
   public void render(MatrixStack var1, 5г var2, int var3, int var4, float var5, float var6, float var7, float var8) {
      if (this.isChild) {
         float var9 = 1.5F;
         var1.push();
         var1.scale(0.56666666F, 0.56666666F, 0.56666666F);
         var1.translate(0.0, 1.375, 0.125);
         ImmutableList.of(this.rabbitHead, this.rabbitLeftEar, this.rabbitRightEar, this.rabbitNose)
            .forEach(var8x -> var8x.render(var1, var2, var3, var4, var5, var6, var7, var8));
         var1.pop();
         var1.push();
         var1.scale(0.4F, 0.4F, 0.4F);
         var1.translate(0.0, 2.25, 0.0);
         ImmutableList.of(
               this.rabbitLeftFoot,
               this.rabbitRightFoot,
               this.rabbitLeftThigh,
               this.rabbitRightThigh,
               this.rabbitBody,
               this.rabbitLeftArm,
               this.rabbitRightArm,
               this.rabbitTail
            )
            .forEach(var8x -> var8x.render(var1, var2, var3, var4, var5, var6, var7, var8));
         var1.pop();
      } else {
         var1.push();
         var1.scale(0.6F, 0.6F, 0.6F);
         var1.translate(0.0, 1.0, 0.0);
         ImmutableList.of(
               this.rabbitLeftFoot,
               this.rabbitRightFoot,
               this.rabbitLeftThigh,
               this.rabbitRightThigh,
               this.rabbitBody,
               this.rabbitLeftArm,
               this.rabbitRightArm,
               this.rabbitHead,
               this.rabbitRightEar,
               this.rabbitLeftEar,
               this.rabbitTail,
               this.rabbitNose,
               new ЭЩ[0]
            )
            .forEach(var8x -> var8x.render(var1, var2, var3, var4, var5, var6, var7, var8));
         var1.pop();
      }
   }

   public void setRotationAngles(ох var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = var4 - (float)var1.ticksExisted;
      this.rabbitNose.rotateAngleX = var6 * (float) (Math.PI / 180.0);
      this.rabbitHead.rotateAngleX = var6 * (float) (Math.PI / 180.0);
      this.rabbitRightEar.rotateAngleX = var6 * (float) (Math.PI / 180.0);
      this.rabbitLeftEar.rotateAngleX = var6 * (float) (Math.PI / 180.0);
      this.rabbitNose.rotateAngleY = var5 * (float) (Math.PI / 180.0);
      this.rabbitHead.rotateAngleY = var5 * (float) (Math.PI / 180.0);
      this.rabbitRightEar.rotateAngleY = this.rabbitNose.rotateAngleY - (float) (Math.PI / 12);
      this.rabbitLeftEar.rotateAngleY = this.rabbitNose.rotateAngleY + (float) (Math.PI / 12);
      this.jumpRotation = УХ.sin(var1.getJumpCompletion(var7) * (float) Math.PI);
      this.rabbitLeftThigh.rotateAngleX = (this.jumpRotation * 50.0F - 21.0F) * (float) (Math.PI / 180.0);
      this.rabbitRightThigh.rotateAngleX = (this.jumpRotation * 50.0F - 21.0F) * (float) (Math.PI / 180.0);
      this.rabbitLeftFoot.rotateAngleX = this.jumpRotation * 50.0F * (float) (Math.PI / 180.0);
      this.rabbitRightFoot.rotateAngleX = this.jumpRotation * 50.0F * (float) (Math.PI / 180.0);
      this.rabbitLeftArm.rotateAngleX = (this.jumpRotation * -40.0F - 11.0F) * (float) (Math.PI / 180.0);
      this.rabbitRightArm.rotateAngleX = (this.jumpRotation * -40.0F - 11.0F) * (float) (Math.PI / 180.0);
   }

   public void setLivingAnimations(ох var1, float var2, float var3, float var4) {
      super.setLivingAnimations(var1, var2, var3, var4);
      this.jumpRotation = УХ.sin(var1.getJumpCompletion(var4) * (float) Math.PI);
   }

   public 诶Н() {
      this.rabbitLeftFoot.addBox(-1.0F, 5.5F, -3.7F, 2.0F, 1.0F, 7.0F);
      this.rabbitLeftFoot.setRotationPoint(3.0F, 17.5F, 3.7F);
      this.rabbitLeftFoot.mirror = true;
      this.setRotationOffset(this.rabbitLeftFoot, 0.0F, 0.0F, 0.0F);
      this.rabbitRightFoot = new ЭЩ(this, 8, 24);
      this.rabbitRightFoot.addBox(-1.0F, 5.5F, -3.7F, 2.0F, 1.0F, 7.0F);
      this.rabbitRightFoot.setRotationPoint(-3.0F, 17.5F, 3.7F);
      this.rabbitRightFoot.mirror = true;
      this.setRotationOffset(this.rabbitRightFoot, 0.0F, 0.0F, 0.0F);
      this.rabbitLeftThigh = new ЭЩ(this, 30, 15);
      this.rabbitLeftThigh.addBox(-1.0F, 0.0F, 0.0F, 2.0F, 4.0F, 5.0F);
      this.rabbitLeftThigh.setRotationPoint(3.0F, 17.5F, 3.7F);
      this.rabbitLeftThigh.mirror = true;
      this.setRotationOffset(this.rabbitLeftThigh, (float) (-Math.PI / 9), 0.0F, 0.0F);
      this.rabbitRightThigh = new ЭЩ(this, 16, 15);
      this.rabbitRightThigh.addBox(-1.0F, 0.0F, 0.0F, 2.0F, 4.0F, 5.0F);
      this.rabbitRightThigh.setRotationPoint(-3.0F, 17.5F, 3.7F);
      this.rabbitRightThigh.mirror = true;
      this.setRotationOffset(this.rabbitRightThigh, (float) (-Math.PI / 9), 0.0F, 0.0F);
      this.rabbitBody = new ЭЩ(this, 0, 0);
      this.rabbitBody.addBox(-3.0F, -2.0F, -10.0F, 6.0F, 5.0F, 10.0F);
      this.rabbitBody.setRotationPoint(0.0F, 19.0F, 8.0F);
      this.rabbitBody.mirror = true;
      this.setRotationOffset(this.rabbitBody, (float) (-Math.PI / 9), 0.0F, 0.0F);
      this.rabbitLeftArm = new ЭЩ(this, 8, 15);
      this.rabbitLeftArm.addBox(-1.0F, 0.0F, -1.0F, 2.0F, 7.0F, 2.0F);
      this.rabbitLeftArm.setRotationPoint(3.0F, 17.0F, -1.0F);
      this.rabbitLeftArm.mirror = true;
      this.setRotationOffset(this.rabbitLeftArm, (float) (-Math.PI / 18), 0.0F, 0.0F);
      this.rabbitRightArm = new ЭЩ(this, 0, 15);
      this.rabbitRightArm.addBox(-1.0F, 0.0F, -1.0F, 2.0F, 7.0F, 2.0F);
      this.rabbitRightArm.setRotationPoint(-3.0F, 17.0F, -1.0F);
      this.rabbitRightArm.mirror = true;
      this.setRotationOffset(this.rabbitRightArm, (float) (-Math.PI / 18), 0.0F, 0.0F);
      this.rabbitHead = new ЭЩ(this, 32, 0);
      this.rabbitHead.addBox(-2.5F, -4.0F, -5.0F, 5.0F, 4.0F, 5.0F);
      this.rabbitHead.setRotationPoint(0.0F, 16.0F, -1.0F);
      this.rabbitHead.mirror = true;
      this.setRotationOffset(this.rabbitHead, 0.0F, 0.0F, 0.0F);
      this.rabbitRightEar = new ЭЩ(this, 52, 0);
      this.rabbitRightEar.addBox(-2.5F, -9.0F, -1.0F, 2.0F, 5.0F, 1.0F);
      this.rabbitRightEar.setRotationPoint(0.0F, 16.0F, -1.0F);
      this.rabbitRightEar.mirror = true;
      this.setRotationOffset(this.rabbitRightEar, 0.0F, (float) (-Math.PI / 12), 0.0F);
      this.rabbitLeftEar = new ЭЩ(this, 58, 0);
      this.rabbitLeftEar.addBox(0.5F, -9.0F, -1.0F, 2.0F, 5.0F, 1.0F);
      this.rabbitLeftEar.setRotationPoint(0.0F, 16.0F, -1.0F);
      this.rabbitLeftEar.mirror = true;
      this.setRotationOffset(this.rabbitLeftEar, 0.0F, (float) (Math.PI / 12), 0.0F);
      this.rabbitTail = new ЭЩ(this, 52, 6);
      this.rabbitTail.addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 2.0F);
      this.rabbitTail.setRotationPoint(0.0F, 20.0F, 7.0F);
      this.rabbitTail.mirror = true;
      this.setRotationOffset(this.rabbitTail, -0.3490659F, 0.0F, 0.0F);
      this.rabbitNose = new ЭЩ(this, 32, 9);
      this.rabbitNose.addBox(-0.5F, -2.5F, -5.5F, 1.0F, 1.0F, 1.0F);
      this.rabbitNose.setRotationPoint(0.0F, 16.0F, -1.0F);
      this.rabbitNose.mirror = true;
      this.setRotationOffset(this.rabbitNose, 0.0F, 0.0F, 0.0F);
   }

   private void setRotationOffset(ЭЩ var1, float var2, float var3, float var4) {
      var1.rotateAngleX = var2;
      var1.rotateAngleY = var3;
      var1.rotateAngleZ = var4;
   }
}
