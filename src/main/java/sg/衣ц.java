package sg;

import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class 衣ц extends 西ы implements Consumer {
   ЭЩ ocelotHead;
   int state = 1;
   ЭЩ ocelotBody;
   ЭЩ ocelotBackLeftLeg;
   ЭЩ ocelotBackRightLeg;
   ЭЩ ocelotFrontLeftLeg;
   ЭЩ ocelotFrontRightLeg;
   ЭЩ ocelotTail2;
   ЭЩ ocelotTail;

   @Override
   public void setRotationAngles(ЪЮ var1, float var2, float var3, float var4, float var5, float var6) {
      this.ocelotHead.rotateAngleX = var6 * (float) (Math.PI / 180.0);
      this.ocelotHead.rotateAngleY = var5 * (float) (Math.PI / 180.0);
      if (this.state != 3) {
         this.ocelotBody.rotateAngleX = (float) (Math.PI / 2);
         if (this.state == 2) {
            this.ocelotBackLeftLeg.rotateAngleX = УХ.cos(var2 * 0.6662F) * var3;
            this.ocelotBackRightLeg.rotateAngleX = УХ.cos(var2 * 0.6662F + 0.3F) * var3;
            this.ocelotFrontLeftLeg.rotateAngleX = УХ.cos(var2 * 0.6662F + (float) Math.PI + 0.3F) * var3;
            this.ocelotFrontRightLeg.rotateAngleX = УХ.cos(var2 * 0.6662F + (float) Math.PI) * var3;
            this.ocelotTail2.rotateAngleX = 1.7278761F + (float) (Math.PI / 10) * УХ.cos(var2) * var3;
         } else {
            this.ocelotBackLeftLeg.rotateAngleX = УХ.cos(var2 * 0.6662F) * var3;
            this.ocelotBackRightLeg.rotateAngleX = УХ.cos(var2 * 0.6662F + (float) Math.PI) * var3;
            this.ocelotFrontLeftLeg.rotateAngleX = УХ.cos(var2 * 0.6662F + (float) Math.PI) * var3;
            this.ocelotFrontRightLeg.rotateAngleX = УХ.cos(var2 * 0.6662F) * var3;
            if (this.state == 1) {
               this.ocelotTail2.rotateAngleX = 1.7278761F + (float) (Math.PI / 4) * УХ.cos(var2) * var3;
            } else {
               this.ocelotTail2.rotateAngleX = 1.7278761F + 0.47123894F * УХ.cos(var2) * var3;
            }
         }
      }
   }

   public 衣ц(float var1) {
      super(true, 10.0F, 4.0F);
      this.ocelotHead = new ЭЩ(this);
      this.ocelotHead.addBox("main", -2.5F, -2.0F, -3.0F, 5, 4, 5, var1, 0, 0);
      this.ocelotHead.addBox("nose", -1.5F, 0.0F, -4.0F, 3, 2, 2, var1, 0, 24);
      this.ocelotHead.addBox("ear1", -2.0F, -3.0F, 0.0F, 1, 1, 2, var1, 0, 10);
      this.ocelotHead.addBox("ear2", 1.0F, -3.0F, 0.0F, 1, 1, 2, var1, 6, 10);
      this.ocelotHead.setRotationPoint(0.0F, 15.0F, -9.0F);
      this.ocelotBody = new ЭЩ(this, 20, 0);
      this.ocelotBody.addBox(-2.0F, 3.0F, -8.0F, 4.0F, 16.0F, 6.0F, var1);
      this.ocelotBody.setRotationPoint(0.0F, 12.0F, -10.0F);
      this.ocelotTail = new ЭЩ(this, 0, 15);
      this.ocelotTail.addBox(-0.5F, 0.0F, 0.0F, 1.0F, 8.0F, 1.0F, var1);
      this.ocelotTail.rotateAngleX = 0.9F;
      this.ocelotTail.setRotationPoint(0.0F, 15.0F, 8.0F);
      this.ocelotTail2 = new ЭЩ(this, 4, 15);
      this.ocelotTail2.addBox(-0.5F, 0.0F, 0.0F, 1.0F, 8.0F, 1.0F, var1);
      this.ocelotTail2.setRotationPoint(0.0F, 20.0F, 14.0F);
      this.ocelotBackLeftLeg = new ЭЩ(this, 8, 13);
      this.ocelotBackLeftLeg.addBox(-1.0F, 0.0F, 1.0F, 2.0F, 6.0F, 2.0F, var1);
      this.ocelotBackLeftLeg.setRotationPoint(1.1F, 18.0F, 5.0F);
      this.ocelotBackRightLeg = new ЭЩ(this, 8, 13);
      this.ocelotBackRightLeg.addBox(-1.0F, 0.0F, 1.0F, 2.0F, 6.0F, 2.0F, var1);
      this.ocelotBackRightLeg.setRotationPoint(-1.1F, 18.0F, 5.0F);
      this.ocelotFrontLeftLeg = new ЭЩ(this, 40, 0);
      this.ocelotFrontLeftLeg.addBox(-1.0F, 0.0F, 0.0F, 2.0F, 10.0F, 2.0F, var1);
      this.ocelotFrontLeftLeg.setRotationPoint(1.2F, 14.1F, -5.0F);
      this.ocelotFrontRightLeg = new ЭЩ(this, 40, 0);
      this.ocelotFrontRightLeg.addBox(-1.0F, 0.0F, 0.0F, 2.0F, 10.0F, 2.0F, var1);
      this.ocelotFrontRightLeg.setRotationPoint(-1.2F, 14.1F, -5.0F);
   }

   @Override
   public void setLivingAnimations(ЪЮ var1, float var2, float var3, float var4) {
      this.ocelotBody.rotationPointY = 12.0F;
      this.ocelotBody.rotationPointZ = -10.0F;
      this.ocelotHead.rotationPointY = 15.0F;
      this.ocelotHead.rotationPointZ = -9.0F;
      this.ocelotTail.rotationPointY = 15.0F;
      this.ocelotTail.rotationPointZ = 8.0F;
      this.ocelotTail2.rotationPointY = 20.0F;
      this.ocelotTail2.rotationPointZ = 14.0F;
      this.ocelotFrontLeftLeg.rotationPointY = 14.1F;
      this.ocelotFrontLeftLeg.rotationPointZ = -5.0F;
      this.ocelotFrontRightLeg.rotationPointY = 14.1F;
      this.ocelotFrontRightLeg.rotationPointZ = -5.0F;
      this.ocelotBackLeftLeg.rotationPointY = 18.0F;
      this.ocelotBackLeftLeg.rotationPointZ = 5.0F;
      this.ocelotBackRightLeg.rotationPointY = 18.0F;
      this.ocelotBackRightLeg.rotationPointZ = 5.0F;
      this.ocelotTail.rotateAngleX = 0.9F;
      if (var1.isCrouching()) {
         this.ocelotBody.rotationPointY++;
         this.ocelotHead.rotationPointY += 2.0F;
         this.ocelotTail.rotationPointY++;
         this.ocelotTail2.rotationPointY += -4.0F;
         this.ocelotTail2.rotationPointZ += 2.0F;
         this.ocelotTail.rotateAngleX = (float) (Math.PI / 2);
         this.ocelotTail2.rotateAngleX = (float) (Math.PI / 2);
         this.state = 0;
      } else if (var1.isSprinting()) {
         this.ocelotTail2.rotationPointY = this.ocelotTail.rotationPointY;
         this.ocelotTail2.rotationPointZ += 2.0F;
         this.ocelotTail.rotateAngleX = (float) (Math.PI / 2);
         this.ocelotTail2.rotateAngleX = (float) (Math.PI / 2);
         this.state = 2;
      } else {
         this.state = 1;
      }
   }

   @Override
   protected Iterable getBodyParts() {
      return ImmutableList.of(
         this.ocelotBody, this.ocelotBackLeftLeg, this.ocelotBackRightLeg, this.ocelotFrontLeftLeg, this.ocelotFrontRightLeg, this.ocelotTail, this.ocelotTail2
      );
   }

   @Override
   protected Iterable getHeadParts() {
      return ImmutableList.of(this.ocelotHead);
   }
}
