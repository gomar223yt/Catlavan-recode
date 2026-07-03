package sg;

import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class Лэ extends 西ы implements Consumer {
   ЭЩ leftWing = new ЭЩ(this, 22, 0);
   ЭЩ rightWing;

   public void setRotationAngles(ск var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = (float) (Math.PI / 12);
      float var8 = (float) (-Math.PI / 12);
      float var9 = 0.0F;
      float var10 = 0.0F;
      if (var1.isElytraFlying()) {
         float var11 = 1.0F;
         Ды var12 = var1.getMotion();
         if (var12.y < 0.0) {
            Ды var13 = var12.normalize();
            var11 = 1.0F - (float)Math.pow(-var13.y, 1.5);
         }

         var7 = var11 * (float) (Math.PI / 9) + (1.0F - var11) * var7;
         var8 = var11 * (float) (-Math.PI / 2) + (1.0F - var11) * var8;
      } else if (var1.isCrouching()) {
         var7 = (float) Math.PI * 2.0F / 9.0F;
         var8 = (float) (-Math.PI / 4);
         var9 = 3.0F;
         var10 = 0.08726646F;
      }

      this.leftWing.rotationPointX = 5.0F;
      this.leftWing.rotationPointY = var9;
      if (var1 instanceof Иц) {
         Иц var14 = (Иц)var1;
         var14.rotateElytraX = (float)((double)var14.rotateElytraX + (double)(var7 - var14.rotateElytraX) * 0.1);
         var14.rotateElytraY = (float)((double)var14.rotateElytraY + (double)(var10 - var14.rotateElytraY) * 0.1);
         var14.rotateElytraZ = (float)((double)var14.rotateElytraZ + (double)(var8 - var14.rotateElytraZ) * 0.1);
         this.leftWing.rotateAngleX = var14.rotateElytraX;
         this.leftWing.rotateAngleY = var14.rotateElytraY;
         this.leftWing.rotateAngleZ = var14.rotateElytraZ;
      } else {
         this.leftWing.rotateAngleX = var7;
         this.leftWing.rotateAngleZ = var8;
         this.leftWing.rotateAngleY = var10;
      }

      this.rightWing.rotationPointX = -this.leftWing.rotationPointX;
      this.rightWing.rotateAngleY = -this.leftWing.rotateAngleY;
      this.rightWing.rotationPointY = this.leftWing.rotationPointY;
      this.rightWing.rotateAngleX = this.leftWing.rotateAngleX;
      this.rightWing.rotateAngleZ = -this.leftWing.rotateAngleZ;
   }

   public Лэ() {
      this.leftWing.addBox(-10.0F, 0.0F, 0.0F, 10.0F, 20.0F, 2.0F, 1.0F);
      this.rightWing = new ЭЩ(this, 22, 0);
      this.rightWing.mirror = true;
      this.rightWing.addBox(0.0F, 0.0F, 0.0F, 10.0F, 20.0F, 2.0F, 1.0F);
   }

   @Override
   protected Iterable getBodyParts() {
      return ImmutableList.of(this.leftWing, this.rightWing);
   }

   @Override
   protected Iterable getHeadParts() {
      return ImmutableList.of();
   }
}
