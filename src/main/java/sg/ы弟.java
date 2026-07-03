package sg;

import java.util.function.Consumer;

public class ы弟 extends ЭЛ implements Consumer {
   ЭЩ headModel = new ЭЩ(this, 0, 0);
   float headRotationAngleX;
   ЭЩ body;
   ЭЩ legBackRight;
   ЭЩ legBackLeft;
   ЭЩ legFrontRight;
   ЭЩ legFrontLeft;

   public void setLivingAnimations(ЬЖ var1, float var2, float var3, float var4) {
      super.setLivingAnimations(var1, var2, var3, var4);
      this.headModel.rotationPointY = 6.0F + var1.getHeadRotationPointY(var4) * 9.0F;
      this.headRotationAngleX = var1.getHeadRotationAngleX(var4);
   }

   public ы弟() {
      super(12, 0.0F, false, 8.0F, 4.0F, 2.0F, 2.0F, 24);
      this.headModel.addBox(-3.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, 0.6F);
      this.headModel.setRotationPoint(0.0F, 6.0F, -8.0F);
      this.body = new ЭЩ(this, 28, 8);
      this.body.addBox(-4.0F, -10.0F, -7.0F, 8.0F, 16.0F, 6.0F, 1.75F);
      this.body.setRotationPoint(0.0F, 5.0F, 2.0F);
      float var1 = 0.5F;
      this.legBackRight = new ЭЩ(this, 0, 16);
      this.legBackRight.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F, 0.5F);
      this.legBackRight.setRotationPoint(-3.0F, 12.0F, 7.0F);
      this.legBackLeft = new ЭЩ(this, 0, 16);
      this.legBackLeft.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F, 0.5F);
      this.legBackLeft.setRotationPoint(3.0F, 12.0F, 7.0F);
      this.legFrontRight = new ЭЩ(this, 0, 16);
      this.legFrontRight.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F, 0.5F);
      this.legFrontRight.setRotationPoint(-3.0F, 12.0F, -5.0F);
      this.legFrontLeft = new ЭЩ(this, 0, 16);
      this.legFrontLeft.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F, 0.5F);
      this.legFrontLeft.setRotationPoint(3.0F, 12.0F, -5.0F);
   }

   public void setRotationAngles(ЬЖ var1, float var2, float var3, float var4, float var5, float var6) {
      super.setRotationAngles(var1, var2, var3, var4, var5, var6);
      this.headModel.rotateAngleX = this.headRotationAngleX;
   }
}
