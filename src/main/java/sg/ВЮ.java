package sg;

import java.util.function.Consumer;

public class ВЮ extends ЭЛ implements Consumer {
   int textureWidth = 128;
   int textureHeight = 64;
   ЭЩ headModel = new ЭЩ(this, 0, 0);
   ЭЩ body;
   ЭЩ legBackRight;
   ЭЩ legBackLeft;
   ЭЩ legFrontRight;
   ЭЩ legFrontLeft;
   boolean isChild;

   public ВЮ() {
      super(12, 0.0F, true, 16.0F, 4.0F, 2.25F, 2.0F, 24);
      this.headModel.addBox(-3.5F, -3.0F, -3.0F, 7.0F, 7.0F, 7.0F, 0.0F);
      this.headModel.setRotationPoint(0.0F, 10.0F, -16.0F);
      this.headModel.setTextureOffset(0, 44).addBox(-2.5F, 1.0F, -6.0F, 5.0F, 3.0F, 3.0F, 0.0F);
      this.headModel.setTextureOffset(26, 0).addBox(-4.5F, -4.0F, -1.0F, 2.0F, 2.0F, 1.0F, 0.0F);
      ЭЩ var1 = this.headModel.setTextureOffset(26, 0);
      var1.mirror = true;
      var1.addBox(2.5F, -4.0F, -1.0F, 2.0F, 2.0F, 1.0F, 0.0F);
      this.body = new ЭЩ(this);
      this.body.setTextureOffset(0, 19).addBox(-5.0F, -13.0F, -7.0F, 14.0F, 14.0F, 11.0F, 0.0F);
      this.body.setTextureOffset(39, 0).addBox(-4.0F, -25.0F, -7.0F, 12.0F, 12.0F, 10.0F, 0.0F);
      this.body.setRotationPoint(-2.0F, 9.0F, 12.0F);
      byte var2 = 10;
      this.legBackRight = new ЭЩ(this, 50, 22);
      this.legBackRight.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 10.0F, 8.0F, 0.0F);
      this.legBackRight.setRotationPoint(-3.5F, 14.0F, 6.0F);
      this.legBackLeft = new ЭЩ(this, 50, 22);
      this.legBackLeft.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 10.0F, 8.0F, 0.0F);
      this.legBackLeft.setRotationPoint(3.5F, 14.0F, 6.0F);
      this.legFrontRight = new ЭЩ(this, 50, 40);
      this.legFrontRight.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 10.0F, 6.0F, 0.0F);
      this.legFrontRight.setRotationPoint(-2.5F, 14.0F, -7.0F);
      this.legFrontLeft = new ЭЩ(this, 50, 40);
      this.legFrontLeft.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 10.0F, 6.0F, 0.0F);
      this.legFrontLeft.setRotationPoint(2.5F, 14.0F, -7.0F);
      this.legBackRight.rotationPointX--;
      this.legBackLeft.rotationPointX++;
      this.legBackRight.rotationPointZ += 0.0F;
      this.legBackLeft.rotationPointZ += 0.0F;
      this.legFrontRight.rotationPointX--;
      this.legFrontLeft.rotationPointX++;
      this.legFrontRight.rotationPointZ--;
      this.legFrontLeft.rotationPointZ--;
   }

   public void setRotationAngles(lх var1, float var2, float var3, float var4, float var5, float var6) {
      super.setRotationAngles(var1, var2, var3, var4, var5, var6);
      float var7 = var4 - (float)var1.ticksExisted;
      float var8 = var1.getStandingAnimationScale(var7);
      var8 *= var8;
      float var9 = 1.0F - var8;
      this.body.rotateAngleX = (float) (Math.PI / 2) - var8 * (float) Math.PI * 0.35F;
      this.body.rotationPointY = 9.0F * var9 + 11.0F * var8;
      this.legFrontRight.rotationPointY = 14.0F * var9 - 6.0F * var8;
      this.legFrontRight.rotationPointZ = -8.0F * var9 - 4.0F * var8;
      this.legFrontRight.rotateAngleX -= var8 * (float) Math.PI * 0.45F;
      this.legFrontLeft.rotationPointY = this.legFrontRight.rotationPointY;
      this.legFrontLeft.rotationPointZ = this.legFrontRight.rotationPointZ;
      this.legFrontLeft.rotateAngleX -= var8 * (float) Math.PI * 0.45F;
      if (this.isChild) {
         this.headModel.rotationPointY = 10.0F * var9 - 9.0F * var8;
         this.headModel.rotationPointZ = -16.0F * var9 - 7.0F * var8;
      } else {
         this.headModel.rotationPointY = 10.0F * var9 - 14.0F * var8;
         this.headModel.rotationPointZ = -16.0F * var9 - 3.0F * var8;
      }

      this.headModel.rotateAngleX += var8 * (float) Math.PI * 0.15F;
   }
}
