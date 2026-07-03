package sg;

import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class OБ extends 西ы implements Consumer {
   ЭЩ body;
   ЭЩ legBackRight;
   ЭЩ legBackLeft;
   ЭЩ legFrontRight;
   ЭЩ legFrontLeft;
   ЭЩ head;
   float field_217125_n;
   ЭЩ tail;
   boolean isChild;
   int textureWidth = 48;
   int textureHeight = 32;
   ЭЩ rightEar;
   ЭЩ leftEar;
   ЭЩ snout;

   @Override
   protected Iterable getBodyParts() {
      return ImmutableList.of(this.body, this.legBackRight, this.legBackLeft, this.legFrontRight, this.legFrontLeft);
   }

   public void setRotationAngles(ди var1, float var2, float var3, float var4, float var5, float var6) {
      if (!var1.isSleeping() && !var1.isStuck() && !var1.isCrouching()) {
         this.head.rotateAngleX = var6 * (float) (Math.PI / 180.0);
         this.head.rotateAngleY = var5 * (float) (Math.PI / 180.0);
      }

      if (var1.isSleeping()) {
         this.head.rotateAngleX = 0.0F;
         this.head.rotateAngleY = (float) (-Math.PI * 2.0 / 3.0);
         this.head.rotateAngleZ = УХ.cos(var4 * 0.027F) / 22.0F;
      }

      if (var1.isCrouching()) {
         float var7 = УХ.cos(var4) * 0.01F;
         this.body.rotateAngleY = var7;
         this.legBackRight.rotateAngleZ = var7;
         this.legBackLeft.rotateAngleZ = var7;
         this.legFrontRight.rotateAngleZ = var7 / 2.0F;
         this.legFrontLeft.rotateAngleZ = var7 / 2.0F;
      }

      if (var1.isStuck()) {
         float var8 = 0.1F;
         this.field_217125_n += 0.67F;
         this.legBackRight.rotateAngleX = УХ.cos(this.field_217125_n * 0.4662F) * 0.1F;
         this.legBackLeft.rotateAngleX = УХ.cos(this.field_217125_n * 0.4662F + (float) Math.PI) * 0.1F;
         this.legFrontRight.rotateAngleX = УХ.cos(this.field_217125_n * 0.4662F + (float) Math.PI) * 0.1F;
         this.legFrontLeft.rotateAngleX = УХ.cos(this.field_217125_n * 0.4662F) * 0.1F;
      }
   }

   public void setLivingAnimations(ди var1, float var2, float var3, float var4) {
      this.body.rotateAngleX = (float) (Math.PI / 2);
      this.tail.rotateAngleX = -0.05235988F;
      this.legBackRight.rotateAngleX = УХ.cos(var2 * 0.6662F) * 1.4F * var3;
      this.legBackLeft.rotateAngleX = УХ.cos(var2 * 0.6662F + (float) Math.PI) * 1.4F * var3;
      this.legFrontRight.rotateAngleX = УХ.cos(var2 * 0.6662F + (float) Math.PI) * 1.4F * var3;
      this.legFrontLeft.rotateAngleX = УХ.cos(var2 * 0.6662F) * 1.4F * var3;
      this.head.setRotationPoint(-1.0F, 16.5F, -3.0F);
      this.head.rotateAngleY = 0.0F;
      this.head.rotateAngleZ = var1.func_213475_v(var4);
      this.legBackRight.showModel = true;
      this.legBackLeft.showModel = true;
      this.legFrontRight.showModel = true;
      this.legFrontLeft.showModel = true;
      this.body.setRotationPoint(0.0F, 16.0F, -6.0F);
      this.body.rotateAngleZ = 0.0F;
      this.legBackRight.setRotationPoint(-5.0F, 17.5F, 7.0F);
      this.legBackLeft.setRotationPoint(-1.0F, 17.5F, 7.0F);
      if (var1.isCrouching()) {
         this.body.rotateAngleX = 1.6755161F;
         float var5 = var1.func_213503_w(var4);
         this.body.setRotationPoint(0.0F, 16.0F + var1.func_213503_w(var4), -6.0F);
         this.head.setRotationPoint(-1.0F, 16.5F + var5, -3.0F);
         this.head.rotateAngleY = 0.0F;
      } else if (var1.isSleeping()) {
         this.body.rotateAngleZ = (float) (-Math.PI / 2);
         this.body.setRotationPoint(0.0F, 21.0F, -6.0F);
         this.tail.rotateAngleX = (float) (-Math.PI * 5.0 / 6.0);
         if (this.isChild) {
            this.tail.rotateAngleX = -2.1816616F;
            this.body.setRotationPoint(0.0F, 21.0F, -2.0F);
         }

         this.head.setRotationPoint(1.0F, 19.49F, -3.0F);
         this.head.rotateAngleX = 0.0F;
         this.head.rotateAngleY = (float) (-Math.PI * 2.0 / 3.0);
         this.head.rotateAngleZ = 0.0F;
         this.legBackRight.showModel = false;
         this.legBackLeft.showModel = false;
         this.legFrontRight.showModel = false;
         this.legFrontLeft.showModel = false;
      } else if (var1.isSitting()) {
         this.body.rotateAngleX = (float) (Math.PI / 6);
         this.body.setRotationPoint(0.0F, 9.0F, -3.0F);
         this.tail.rotateAngleX = (float) (Math.PI / 4);
         this.tail.setRotationPoint(-4.0F, 15.0F, -2.0F);
         this.head.setRotationPoint(-1.0F, 10.0F, -0.25F);
         this.head.rotateAngleX = 0.0F;
         this.head.rotateAngleY = 0.0F;
         if (this.isChild) {
            this.head.setRotationPoint(-1.0F, 13.0F, -3.75F);
         }

         this.legBackRight.rotateAngleX = (float) (-Math.PI * 5.0 / 12.0);
         this.legBackRight.setRotationPoint(-5.0F, 21.5F, 6.75F);
         this.legBackLeft.rotateAngleX = (float) (-Math.PI * 5.0 / 12.0);
         this.legBackLeft.setRotationPoint(-1.0F, 21.5F, 6.75F);
         this.legFrontRight.rotateAngleX = (float) (-Math.PI / 12);
         this.legFrontLeft.rotateAngleX = (float) (-Math.PI / 12);
      }
   }

   @Override
   protected Iterable getHeadParts() {
      return ImmutableList.of(this.head);
   }

   public OБ() {
      super(true, 8.0F, 3.35F);
      this.head = new ЭЩ(this, 1, 5);
      this.head.addBox(-3.0F, -2.0F, -5.0F, 8.0F, 6.0F, 6.0F);
      this.head.setRotationPoint(-1.0F, 16.5F, -3.0F);
      this.rightEar = new ЭЩ(this, 8, 1);
      this.rightEar.addBox(-3.0F, -4.0F, -4.0F, 2.0F, 2.0F, 1.0F);
      this.leftEar = new ЭЩ(this, 15, 1);
      this.leftEar.addBox(3.0F, -4.0F, -4.0F, 2.0F, 2.0F, 1.0F);
      this.snout = new ЭЩ(this, 6, 18);
      this.snout.addBox(-1.0F, 2.01F, -8.0F, 4.0F, 2.0F, 3.0F);
      this.head.addChild(this.rightEar);
      this.head.addChild(this.leftEar);
      this.head.addChild(this.snout);
      this.body = new ЭЩ(this, 24, 15);
      this.body.addBox(-3.0F, 3.999F, -3.5F, 6.0F, 11.0F, 6.0F);
      this.body.setRotationPoint(0.0F, 16.0F, -6.0F);
      float var1 = 0.001F;
      this.legBackRight = new ЭЩ(this, 13, 24);
      this.legBackRight.addBox(2.0F, 0.5F, -1.0F, 2.0F, 6.0F, 2.0F, 0.001F);
      this.legBackRight.setRotationPoint(-5.0F, 17.5F, 7.0F);
      this.legBackLeft = new ЭЩ(this, 4, 24);
      this.legBackLeft.addBox(2.0F, 0.5F, -1.0F, 2.0F, 6.0F, 2.0F, 0.001F);
      this.legBackLeft.setRotationPoint(-1.0F, 17.5F, 7.0F);
      this.legFrontRight = new ЭЩ(this, 13, 24);
      this.legFrontRight.addBox(2.0F, 0.5F, -1.0F, 2.0F, 6.0F, 2.0F, 0.001F);
      this.legFrontRight.setRotationPoint(-5.0F, 17.5F, 0.0F);
      this.legFrontLeft = new ЭЩ(this, 4, 24);
      this.legFrontLeft.addBox(2.0F, 0.5F, -1.0F, 2.0F, 6.0F, 2.0F, 0.001F);
      this.legFrontLeft.setRotationPoint(-1.0F, 17.5F, 0.0F);
      this.tail = new ЭЩ(this, 30, 0);
      this.tail.addBox(2.0F, 0.0F, -1.0F, 4.0F, 9.0F, 5.0F);
      this.tail.setRotationPoint(-4.0F, 15.0F, -1.0F);
      this.body.addChild(this.tail);
   }
}
