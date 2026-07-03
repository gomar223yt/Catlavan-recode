package sg;

import java.util.function.Consumer;

public class 9г extends 衣ц implements Consumer {
   float field_217155_m;
   ЭЩ ocelotHead;
   ЭЩ ocelotFrontLeftLeg;
   ЭЩ ocelotFrontRightLeg;
   ЭЩ ocelotBackLeftLeg;
   ЭЩ ocelotBackRightLeg;
   ЭЩ ocelotTail;
   float field_217156_n;
   ЭЩ ocelotTail2;
   float field_217157_o;
   ЭЩ ocelotBody;
   int state;

   public void setRotationAngles(_Г var1, float var2, float var3, float var4, float var5, float var6) {
      super.setRotationAngles(var1, var2, var3, var4, var5, var6);
      if (this.field_217155_m > 0.0F) {
         this.ocelotHead.rotateAngleZ = 1Ш.func_228283_a_(this.ocelotHead.rotateAngleZ, -1.2707963F, this.field_217155_m);
         this.ocelotHead.rotateAngleY = 1Ш.func_228283_a_(this.ocelotHead.rotateAngleY, 1.2707963F, this.field_217155_m);
         this.ocelotFrontLeftLeg.rotateAngleX = -1.2707963F;
         this.ocelotFrontRightLeg.rotateAngleX = -0.47079635F;
         this.ocelotFrontRightLeg.rotateAngleZ = -0.2F;
         this.ocelotFrontRightLeg.rotationPointX = -0.2F;
         this.ocelotBackLeftLeg.rotateAngleX = -0.4F;
         this.ocelotBackRightLeg.rotateAngleX = 0.5F;
         this.ocelotBackRightLeg.rotateAngleZ = -0.5F;
         this.ocelotBackRightLeg.rotationPointX = -0.3F;
         this.ocelotBackRightLeg.rotationPointY = 20.0F;
         this.ocelotTail.rotateAngleX = 1Ш.func_228283_a_(this.ocelotTail.rotateAngleX, 0.8F, this.field_217156_n);
         this.ocelotTail2.rotateAngleX = 1Ш.func_228283_a_(this.ocelotTail2.rotateAngleX, -0.4F, this.field_217156_n);
      }

      if (this.field_217157_o > 0.0F) {
         this.ocelotHead.rotateAngleX = 1Ш.func_228283_a_(this.ocelotHead.rotateAngleX, -0.58177644F, this.field_217157_o);
      }
   }

   public void setLivingAnimations(_Г var1, float var2, float var3, float var4) {
      this.field_217155_m = var1.func_213408_v(var4);
      this.field_217156_n = var1.func_213421_w(var4);
      this.field_217157_o = var1.func_213424_x(var4);
      if (this.field_217155_m <= 0.0F) {
         this.ocelotHead.rotateAngleX = 0.0F;
         this.ocelotHead.rotateAngleZ = 0.0F;
         this.ocelotFrontLeftLeg.rotateAngleX = 0.0F;
         this.ocelotFrontLeftLeg.rotateAngleZ = 0.0F;
         this.ocelotFrontRightLeg.rotateAngleX = 0.0F;
         this.ocelotFrontRightLeg.rotateAngleZ = 0.0F;
         this.ocelotFrontRightLeg.rotationPointX = -1.2F;
         this.ocelotBackLeftLeg.rotateAngleX = 0.0F;
         this.ocelotBackRightLeg.rotateAngleX = 0.0F;
         this.ocelotBackRightLeg.rotateAngleZ = 0.0F;
         this.ocelotBackRightLeg.rotationPointX = -1.1F;
         this.ocelotBackRightLeg.rotationPointY = 18.0F;
      }

      super.setLivingAnimations(var1, var2, var3, var4);
      if (var1.isSleeping()) {
         this.ocelotBody.rotateAngleX = (float) (Math.PI / 4);
         this.ocelotBody.rotationPointY += -4.0F;
         this.ocelotBody.rotationPointZ += 5.0F;
         this.ocelotHead.rotationPointY += -3.3F;
         this.ocelotHead.rotationPointZ++;
         this.ocelotTail.rotationPointY += 8.0F;
         this.ocelotTail.rotationPointZ += -2.0F;
         this.ocelotTail2.rotationPointY += 2.0F;
         this.ocelotTail2.rotationPointZ += -0.8F;
         this.ocelotTail.rotateAngleX = 1.7278761F;
         this.ocelotTail2.rotateAngleX = 2.670354F;
         this.ocelotFrontLeftLeg.rotateAngleX = (float) (-Math.PI / 20);
         this.ocelotFrontLeftLeg.rotationPointY = 16.1F;
         this.ocelotFrontLeftLeg.rotationPointZ = -7.0F;
         this.ocelotFrontRightLeg.rotateAngleX = (float) (-Math.PI / 20);
         this.ocelotFrontRightLeg.rotationPointY = 16.1F;
         this.ocelotFrontRightLeg.rotationPointZ = -7.0F;
         this.ocelotBackLeftLeg.rotateAngleX = (float) (-Math.PI / 2);
         this.ocelotBackLeftLeg.rotationPointY = 21.0F;
         this.ocelotBackLeftLeg.rotationPointZ = 1.0F;
         this.ocelotBackRightLeg.rotateAngleX = (float) (-Math.PI / 2);
         this.ocelotBackRightLeg.rotationPointY = 21.0F;
         this.ocelotBackRightLeg.rotationPointZ = 1.0F;
         this.state = 3;
      }
   }

   public _г/* $VF was: 9г*/(float var1) {
      super(var1);
   }
}
