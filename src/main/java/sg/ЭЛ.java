package sg;

import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class ЭЛ extends 西ы implements Consumer {
   ЭЩ headModel = new ЭЩ(this, 0, 0);
   ЭЩ body;
   ЭЩ legBackRight;
   ЭЩ legBackLeft;
   ЭЩ legFrontRight;
   ЭЩ legFrontLeft;

   @Override
   public void setRotationAngles(ЪЮ var1, float var2, float var3, float var4, float var5, float var6) {
      this.headModel.rotateAngleX = var6 * (float) (Math.PI / 180.0);
      this.headModel.rotateAngleY = var5 * (float) (Math.PI / 180.0);
      this.body.rotateAngleX = (float) (Math.PI / 2);
      this.legBackRight.rotateAngleX = УХ.cos(var2 * 0.6662F) * 1.4F * var3;
      this.legBackLeft.rotateAngleX = УХ.cos(var2 * 0.6662F + (float) Math.PI) * 1.4F * var3;
      this.legFrontRight.rotateAngleX = УХ.cos(var2 * 0.6662F + (float) Math.PI) * 1.4F * var3;
      this.legFrontLeft.rotateAngleX = УХ.cos(var2 * 0.6662F) * 1.4F * var3;
   }

   public ЭЛ(int var1, float var2, boolean var3, float var4, float var5, float var6, float var7, int var8) {
      super(var3, var4, var5, var6, var7, (float)var8);
      this.headModel.addBox(-4.0F, -4.0F, -8.0F, 8.0F, 8.0F, 8.0F, var2);
      this.headModel.setRotationPoint(0.0F, (float)(18 - var1), -6.0F);
      this.body = new ЭЩ(this, 28, 8);
      this.body.addBox(-5.0F, -10.0F, -7.0F, 10.0F, 16.0F, 8.0F, var2);
      this.body.setRotationPoint(0.0F, (float)(17 - var1), 2.0F);
      this.legBackRight = new ЭЩ(this, 0, 16);
      this.legBackRight.addBox(-2.0F, 0.0F, -2.0F, 4.0F, (float)var1, 4.0F, var2);
      this.legBackRight.setRotationPoint(-3.0F, (float)(24 - var1), 7.0F);
      this.legBackLeft = new ЭЩ(this, 0, 16);
      this.legBackLeft.addBox(-2.0F, 0.0F, -2.0F, 4.0F, (float)var1, 4.0F, var2);
      this.legBackLeft.setRotationPoint(3.0F, (float)(24 - var1), 7.0F);
      this.legFrontRight = new ЭЩ(this, 0, 16);
      this.legFrontRight.addBox(-2.0F, 0.0F, -2.0F, 4.0F, (float)var1, 4.0F, var2);
      this.legFrontRight.setRotationPoint(-3.0F, (float)(24 - var1), -5.0F);
      this.legFrontLeft = new ЭЩ(this, 0, 16);
      this.legFrontLeft.addBox(-2.0F, 0.0F, -2.0F, 4.0F, (float)var1, 4.0F, var2);
      this.legFrontLeft.setRotationPoint(3.0F, (float)(24 - var1), -5.0F);
   }

   @Override
   protected Iterable getHeadParts() {
      return ImmutableList.of(this.headModel);
   }

   @Override
   protected Iterable getBodyParts() {
      return ImmutableList.of(this.body, this.legBackRight, this.legBackLeft, this.legFrontRight, this.legFrontLeft);
   }
}
