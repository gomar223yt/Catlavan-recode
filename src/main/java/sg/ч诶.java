package sg;

import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class ч诶 extends рИ implements Consumer {
   ЭЩ field_239120_f_;
   ЭЩ field_239119_b_;
   ЭЩ field_239118_a_;
   int textureWidth = 64;
   int textureHeight = 128;
   ЭЩ field_239121_g_;
   ЭЩ field_239122_h_;
   ЭЩ field_239123_i_;
   ЭЩ field_239124_j_;
   ЭЩ field_239125_k_;
   ЭЩ field_239126_l_;

   @Override
   public Iterable getParts() {
      return ImmutableList.of(this.field_239120_f_, this.field_239119_b_, this.field_239118_a_);
   }

   public ч诶() {
      this.field_239118_a_ = new ЭЩ(this, 0, 32);
      this.field_239118_a_.setRotationPoint(-4.0F, 8.0F, 0.0F);
      this.field_239118_a_.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 16.0F, 4.0F, 0.0F);
      this.field_239119_b_ = new ЭЩ(this, 0, 55);
      this.field_239119_b_.setRotationPoint(4.0F, 8.0F, 0.0F);
      this.field_239119_b_.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 16.0F, 4.0F, 0.0F);
      this.field_239120_f_ = new ЭЩ(this, 0, 0);
      this.field_239120_f_.setRotationPoint(0.0F, 1.0F, 0.0F);
      this.field_239120_f_.addBox(-8.0F, -6.0F, -8.0F, 16.0F, 14.0F, 16.0F, 0.0F);
      this.field_239121_g_ = new ЭЩ(this, 16, 65);
      this.field_239121_g_.setRotationPoint(-8.0F, 4.0F, -8.0F);
      this.field_239121_g_.addBox(-12.0F, 0.0F, 0.0F, 12.0F, 0.0F, 16.0F, 0.0F, true);
      this.func_239127_a_(this.field_239121_g_, 0.0F, 0.0F, -1.2217305F);
      this.field_239122_h_ = new ЭЩ(this, 16, 49);
      this.field_239122_h_.setRotationPoint(-8.0F, -1.0F, -8.0F);
      this.field_239122_h_.addBox(-12.0F, 0.0F, 0.0F, 12.0F, 0.0F, 16.0F, 0.0F, true);
      this.func_239127_a_(this.field_239122_h_, 0.0F, 0.0F, -1.134464F);
      this.field_239123_i_ = new ЭЩ(this, 16, 33);
      this.field_239123_i_.setRotationPoint(-8.0F, -5.0F, -8.0F);
      this.field_239123_i_.addBox(-12.0F, 0.0F, 0.0F, 12.0F, 0.0F, 16.0F, 0.0F, true);
      this.func_239127_a_(this.field_239123_i_, 0.0F, 0.0F, -0.87266463F);
      this.field_239124_j_ = new ЭЩ(this, 16, 33);
      this.field_239124_j_.setRotationPoint(8.0F, -6.0F, -8.0F);
      this.field_239124_j_.addBox(0.0F, 0.0F, 0.0F, 12.0F, 0.0F, 16.0F, 0.0F);
      this.func_239127_a_(this.field_239124_j_, 0.0F, 0.0F, 0.87266463F);
      this.field_239125_k_ = new ЭЩ(this, 16, 49);
      this.field_239125_k_.setRotationPoint(8.0F, -2.0F, -8.0F);
      this.field_239125_k_.addBox(0.0F, 0.0F, 0.0F, 12.0F, 0.0F, 16.0F, 0.0F);
      this.func_239127_a_(this.field_239125_k_, 0.0F, 0.0F, 1.134464F);
      this.field_239126_l_ = new ЭЩ(this, 16, 65);
      this.field_239126_l_.setRotationPoint(8.0F, 3.0F, -8.0F);
      this.field_239126_l_.addBox(0.0F, 0.0F, 0.0F, 12.0F, 0.0F, 16.0F, 0.0F);
      this.func_239127_a_(this.field_239126_l_, 0.0F, 0.0F, 1.2217305F);
      this.field_239120_f_.addChild(this.field_239121_g_);
      this.field_239120_f_.addChild(this.field_239122_h_);
      this.field_239120_f_.addChild(this.field_239123_i_);
      this.field_239120_f_.addChild(this.field_239124_j_);
      this.field_239120_f_.addChild(this.field_239125_k_);
      this.field_239120_f_.addChild(this.field_239126_l_);
   }

   public void func_239127_a_(ЭЩ var1, float var2, float var3, float var4) {
      var1.rotateAngleX = var2;
      var1.rotateAngleY = var3;
      var1.rotateAngleZ = var4;
   }

   public void setRotationAngles(ЬИ var1, float var2, float var3, float var4, float var5, float var6) {
      var3 = Math.min(0.25F, var3);
      if (var1.getPassengers().size() <= 0) {
         this.field_239120_f_.rotateAngleX = var6 * (float) (Math.PI / 180.0);
         this.field_239120_f_.rotateAngleY = var5 * (float) (Math.PI / 180.0);
      } else {
         this.field_239120_f_.rotateAngleX = 0.0F;
         this.field_239120_f_.rotateAngleY = 0.0F;
      }

      float var7 = 1.5F;
      this.field_239120_f_.rotateAngleZ = 0.1F * УХ.sin(var2 * 1.5F) * 4.0F * var3;
      this.field_239120_f_.rotationPointY = 2.0F;
      this.field_239120_f_.rotationPointY = this.field_239120_f_.rotationPointY - 2.0F * УХ.cos(var2 * 1.5F) * 2.0F * var3;
      this.field_239119_b_.rotateAngleX = УХ.sin(var2 * 1.5F * 0.5F) * 2.0F * var3;
      this.field_239118_a_.rotateAngleX = УХ.sin(var2 * 1.5F * 0.5F + (float) Math.PI) * 2.0F * var3;
      this.field_239119_b_.rotateAngleZ = (float) (Math.PI / 18) * УХ.cos(var2 * 1.5F * 0.5F) * var3;
      this.field_239118_a_.rotateAngleZ = (float) (Math.PI / 18) * УХ.cos(var2 * 1.5F * 0.5F + (float) Math.PI) * var3;
      this.field_239119_b_.rotationPointY = 8.0F + 2.0F * УХ.sin(var2 * 1.5F * 0.5F + (float) Math.PI) * 2.0F * var3;
      this.field_239118_a_.rotationPointY = 8.0F + 2.0F * УХ.sin(var2 * 1.5F * 0.5F) * 2.0F * var3;
      this.field_239121_g_.rotateAngleZ = -1.2217305F;
      this.field_239122_h_.rotateAngleZ = -1.134464F;
      this.field_239123_i_.rotateAngleZ = -0.87266463F;
      this.field_239124_j_.rotateAngleZ = 0.87266463F;
      this.field_239125_k_.rotateAngleZ = 1.134464F;
      this.field_239126_l_.rotateAngleZ = 1.2217305F;
      float var8 = УХ.cos(var2 * 1.5F + (float) Math.PI) * var3;
      this.field_239121_g_.rotateAngleZ += var8 * 1.3F;
      this.field_239122_h_.rotateAngleZ += var8 * 1.2F;
      this.field_239123_i_.rotateAngleZ += var8 * 0.6F;
      this.field_239124_j_.rotateAngleZ += var8 * 0.6F;
      this.field_239125_k_.rotateAngleZ += var8 * 1.2F;
      this.field_239126_l_.rotateAngleZ += var8 * 1.3F;
      float var9 = 1.0F;
      float var10 = 1.0F;
      this.field_239121_g_.rotateAngleZ = this.field_239121_g_.rotateAngleZ + 0.05F * УХ.sin(var4 * 1.0F * -0.4F);
      this.field_239122_h_.rotateAngleZ = this.field_239122_h_.rotateAngleZ + 0.1F * УХ.sin(var4 * 1.0F * 0.2F);
      this.field_239123_i_.rotateAngleZ = this.field_239123_i_.rotateAngleZ + 0.1F * УХ.sin(var4 * 1.0F * 0.4F);
      this.field_239124_j_.rotateAngleZ = this.field_239124_j_.rotateAngleZ + 0.1F * УХ.sin(var4 * 1.0F * 0.4F);
      this.field_239125_k_.rotateAngleZ = this.field_239125_k_.rotateAngleZ + 0.1F * УХ.sin(var4 * 1.0F * 0.2F);
      this.field_239126_l_.rotateAngleZ = this.field_239126_l_.rotateAngleZ + 0.05F * УХ.sin(var4 * 1.0F * -0.4F);
   }
}
