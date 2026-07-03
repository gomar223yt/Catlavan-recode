package sg;

import java.util.function.Consumer;

public class ЗЧ extends ЭЛ implements Consumer {
   float field_217164_l;
   float field_217165_m;
   float field_217166_n;
   ЭЩ headModel;
   ЭЩ legFrontRight;
   ЭЩ legFrontLeft;
   ЭЩ body;
   ЭЩ legBackRight;
   ЭЩ legBackLeft;
   int textureWidth = 64;
   int textureHeight = 64;

   public void setRotationAngles(я弟 var1, float var2, float var3, float var4, float var5, float var6) {
      super.setRotationAngles(var1, var2, var3, var4, var5, var6);
      boolean var7 = var1.getUnhappyCounter() > 0;
      boolean var8 = var1.func_213539_dW();
      int var9 = var1.getSneezeCounter();
      boolean var10 = var1.func_213578_dZ();
      boolean var11 = var1.func_213566_eo();
      if (var7) {
         this.headModel.rotateAngleY = 0.35F * УХ.sin(0.6F * var4);
         this.headModel.rotateAngleZ = 0.35F * УХ.sin(0.6F * var4);
         this.legFrontRight.rotateAngleX = -0.75F * УХ.sin(0.3F * var4);
         this.legFrontLeft.rotateAngleX = 0.75F * УХ.sin(0.3F * var4);
      } else {
         this.headModel.rotateAngleZ = 0.0F;
      }

      if (var8) {
         if (var9 < 15) {
            this.headModel.rotateAngleX = (float) (-Math.PI / 4) * (float)var9 / 14.0F;
         } else if (var9 < 20) {
            float var12 = (float)((var9 - 15) / 5);
            this.headModel.rotateAngleX = (float) (-Math.PI / 4) + (float) (Math.PI / 4) * var12;
         }
      }

      if (this.field_217164_l > 0.0F) {
         this.body.rotateAngleX = 1Ш.func_228283_a_(this.body.rotateAngleX, 1.7407963F, this.field_217164_l);
         this.headModel.rotateAngleX = 1Ш.func_228283_a_(this.headModel.rotateAngleX, (float) (Math.PI / 2), this.field_217164_l);
         this.legFrontRight.rotateAngleZ = -0.27079642F;
         this.legFrontLeft.rotateAngleZ = 0.27079642F;
         this.legBackRight.rotateAngleZ = 0.5707964F;
         this.legBackLeft.rotateAngleZ = -0.5707964F;
         if (var10) {
            this.headModel.rotateAngleX = (float) (Math.PI / 2) + 0.2F * УХ.sin(var4 * 0.6F);
            this.legFrontRight.rotateAngleX = -0.4F - 0.2F * УХ.sin(var4 * 0.6F);
            this.legFrontLeft.rotateAngleX = -0.4F - 0.2F * УХ.sin(var4 * 0.6F);
         }

         if (var11) {
            this.headModel.rotateAngleX = 2.1707964F;
            this.legFrontRight.rotateAngleX = -0.9F;
            this.legFrontLeft.rotateAngleX = -0.9F;
         }
      } else {
         this.legBackRight.rotateAngleZ = 0.0F;
         this.legBackLeft.rotateAngleZ = 0.0F;
         this.legFrontRight.rotateAngleZ = 0.0F;
         this.legFrontLeft.rotateAngleZ = 0.0F;
      }

      if (this.field_217165_m > 0.0F) {
         this.legBackRight.rotateAngleX = -0.6F * УХ.sin(var4 * 0.15F);
         this.legBackLeft.rotateAngleX = 0.6F * УХ.sin(var4 * 0.15F);
         this.legFrontRight.rotateAngleX = 0.3F * УХ.sin(var4 * 0.25F);
         this.legFrontLeft.rotateAngleX = -0.3F * УХ.sin(var4 * 0.25F);
         this.headModel.rotateAngleX = 1Ш.func_228283_a_(this.headModel.rotateAngleX, (float) (Math.PI / 2), this.field_217165_m);
      }

      if (this.field_217166_n > 0.0F) {
         this.headModel.rotateAngleX = 1Ш.func_228283_a_(this.headModel.rotateAngleX, 2.0561945F, this.field_217166_n);
         this.legBackRight.rotateAngleX = -0.5F * УХ.sin(var4 * 0.5F);
         this.legBackLeft.rotateAngleX = 0.5F * УХ.sin(var4 * 0.5F);
         this.legFrontRight.rotateAngleX = 0.5F * УХ.sin(var4 * 0.5F);
         this.legFrontLeft.rotateAngleX = -0.5F * УХ.sin(var4 * 0.5F);
      }
   }

   public void setLivingAnimations(я弟 var1, float var2, float var3, float var4) {
      super.setLivingAnimations(var1, var2, var3, var4);
      this.field_217164_l = var1.func_213561_v(var4);
      this.field_217165_m = var1.func_213583_w(var4);
      this.field_217166_n = var1.isChild() ? 0.0F : var1.func_213591_x(var4);
   }

   public ЗЧ(int var1, float var2) {
      super(var1, var2, true, 23.0F, 4.8F, 2.7F, 3.0F, 49);
      this.headModel = new ЭЩ(this, 0, 6);
      this.headModel.addBox(-6.5F, -5.0F, -4.0F, 13.0F, 10.0F, 9.0F);
      this.headModel.setRotationPoint(0.0F, 11.5F, -17.0F);
      this.headModel.setTextureOffset(45, 16).addBox(-3.5F, 0.0F, -6.0F, 7.0F, 5.0F, 2.0F);
      this.headModel.setTextureOffset(52, 25).addBox(-8.5F, -8.0F, -1.0F, 5.0F, 4.0F, 1.0F);
      this.headModel.setTextureOffset(52, 25).addBox(3.5F, -8.0F, -1.0F, 5.0F, 4.0F, 1.0F);
      this.body = new ЭЩ(this, 0, 25);
      this.body.addBox(-9.5F, -13.0F, -6.5F, 19.0F, 26.0F, 13.0F);
      this.body.setRotationPoint(0.0F, 10.0F, 0.0F);
      byte var3 = 9;
      byte var4 = 6;
      this.legBackRight = new ЭЩ(this, 40, 0);
      this.legBackRight.addBox(-3.0F, 0.0F, -3.0F, 6.0F, 9.0F, 6.0F);
      this.legBackRight.setRotationPoint(-5.5F, 15.0F, 9.0F);
      this.legBackLeft = new ЭЩ(this, 40, 0);
      this.legBackLeft.addBox(-3.0F, 0.0F, -3.0F, 6.0F, 9.0F, 6.0F);
      this.legBackLeft.setRotationPoint(5.5F, 15.0F, 9.0F);
      this.legFrontRight = new ЭЩ(this, 40, 0);
      this.legFrontRight.addBox(-3.0F, 0.0F, -3.0F, 6.0F, 9.0F, 6.0F);
      this.legFrontRight.setRotationPoint(-5.5F, 15.0F, -9.0F);
      this.legFrontLeft = new ЭЩ(this, 40, 0);
      this.legFrontLeft.addBox(-3.0F, 0.0F, -3.0F, 6.0F, 9.0F, 6.0F);
      this.legFrontLeft.setRotationPoint(5.5F, 15.0F, -9.0F);
   }
}
