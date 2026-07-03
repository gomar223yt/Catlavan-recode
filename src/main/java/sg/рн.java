package sg;

import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class рн extends 西ы implements Consumer {
   ЭЩ field_239107_b_;
   ЭЩ field_239108_f_;
   ЭЩ field_239106_a_;
   ЭЩ field_239114_l_;
   ЭЩ field_239110_h_;
   ЭЩ field_239111_i_;
   ЭЩ field_239112_j_;
   ЭЩ field_239113_k_;
   ЭЩ field_239109_g_;
   int textureWidth = 128;
   int textureHeight = 64;

   public void setRotationAngles(0Ф var1, float var2, float var3, float var4, float var5, float var6) {
      this.field_239107_b_.rotateAngleZ = ((float) -Math.PI * 2.0F / 9.0F) - var3 * УХ.sin(var2);
      this.field_239108_f_.rotateAngleZ = ((float) Math.PI * 2.0F / 9.0F) + var3 * УХ.sin(var2);
      this.field_239106_a_.rotateAngleY = var5 * (float) (Math.PI / 180.0);
      int var7 = ((чВ)var1).func_230290_eL_();
      float var8 = 1.0F - (float)УХ.abs(10 - 2 * var7) / 10.0F;
      this.field_239106_a_.rotateAngleX = УХ.lerp(var8, 0.87266463F, (float) (-Math.PI / 9));
      if (var1.isChild()) {
         this.field_239106_a_.rotationPointY = УХ.lerp(var8, 2.0F, 5.0F);
         this.field_239114_l_.rotationPointZ = -3.0F;
      } else {
         this.field_239106_a_.rotationPointY = 2.0F;
         this.field_239114_l_.rotationPointZ = -7.0F;
      }

      float var9 = 1.2F;
      this.field_239110_h_.rotateAngleX = УХ.cos(var2) * 1.2F * var3;
      this.field_239111_i_.rotateAngleX = УХ.cos(var2 + (float) Math.PI) * 1.2F * var3;
      this.field_239112_j_.rotateAngleX = this.field_239111_i_.rotateAngleX;
      this.field_239113_k_.rotateAngleX = this.field_239110_h_.rotateAngleX;
   }

   @Override
   protected Iterable getBodyParts() {
      return ImmutableList.of(this.field_239109_g_, this.field_239110_h_, this.field_239111_i_, this.field_239112_j_, this.field_239113_k_);
   }

   public рн() {
      super(true, 8.0F, 6.0F, 1.9F, 2.0F, 24.0F);
      this.field_239109_g_ = new ЭЩ(this);
      this.field_239109_g_.setRotationPoint(0.0F, 7.0F, 0.0F);
      this.field_239109_g_.setTextureOffset(1, 1).addBox(-8.0F, -7.0F, -13.0F, 16.0F, 14.0F, 26.0F);
      this.field_239114_l_ = new ЭЩ(this);
      this.field_239114_l_.setRotationPoint(0.0F, -14.0F, -5.0F);
      this.field_239114_l_.setTextureOffset(90, 33).addBox(0.0F, 0.0F, -9.0F, 0.0F, 10.0F, 19.0F, 0.001F);
      this.field_239109_g_.addChild(this.field_239114_l_);
      this.field_239106_a_ = new ЭЩ(this);
      this.field_239106_a_.setRotationPoint(0.0F, 2.0F, -12.0F);
      this.field_239106_a_.setTextureOffset(61, 1).addBox(-7.0F, -3.0F, -19.0F, 14.0F, 6.0F, 19.0F);
      this.field_239107_b_ = new ЭЩ(this);
      this.field_239107_b_.setRotationPoint(-6.0F, -2.0F, -3.0F);
      this.field_239107_b_.setTextureOffset(1, 1).addBox(-6.0F, -1.0F, -2.0F, 6.0F, 1.0F, 4.0F);
      this.field_239107_b_.rotateAngleZ = (float) -Math.PI * 2.0F / 9.0F;
      this.field_239106_a_.addChild(this.field_239107_b_);
      this.field_239108_f_ = new ЭЩ(this);
      this.field_239108_f_.setRotationPoint(6.0F, -2.0F, -3.0F);
      this.field_239108_f_.setTextureOffset(1, 6).addBox(0.0F, -1.0F, -2.0F, 6.0F, 1.0F, 4.0F);
      this.field_239108_f_.rotateAngleZ = (float) Math.PI * 2.0F / 9.0F;
      this.field_239106_a_.addChild(this.field_239108_f_);
      ЭЩ var1 = new ЭЩ(this);
      var1.setRotationPoint(-7.0F, 2.0F, -12.0F);
      var1.setTextureOffset(10, 13).addBox(-1.0F, -11.0F, -1.0F, 2.0F, 11.0F, 2.0F);
      this.field_239106_a_.addChild(var1);
      ЭЩ var2 = new ЭЩ(this);
      var2.setRotationPoint(7.0F, 2.0F, -12.0F);
      var2.setTextureOffset(1, 13).addBox(-1.0F, -11.0F, -1.0F, 2.0F, 11.0F, 2.0F);
      this.field_239106_a_.addChild(var2);
      this.field_239106_a_.rotateAngleX = 0.87266463F;
      byte var3 = 14;
      byte var4 = 11;
      this.field_239110_h_ = new ЭЩ(this);
      this.field_239110_h_.setRotationPoint(-4.0F, 10.0F, -8.5F);
      this.field_239110_h_.setTextureOffset(66, 42).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 14.0F, 6.0F);
      this.field_239111_i_ = new ЭЩ(this);
      this.field_239111_i_.setRotationPoint(4.0F, 10.0F, -8.5F);
      this.field_239111_i_.setTextureOffset(41, 42).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 14.0F, 6.0F);
      this.field_239112_j_ = new ЭЩ(this);
      this.field_239112_j_.setRotationPoint(-5.0F, 13.0F, 10.0F);
      this.field_239112_j_.setTextureOffset(21, 45).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 11.0F, 5.0F);
      this.field_239113_k_ = new ЭЩ(this);
      this.field_239113_k_.setRotationPoint(5.0F, 13.0F, 10.0F);
      this.field_239113_k_.setTextureOffset(0, 45).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 11.0F, 5.0F);
   }

   @Override
   protected Iterable getHeadParts() {
      return ImmutableList.of(this.field_239106_a_);
   }
}
