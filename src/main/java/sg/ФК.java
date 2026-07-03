package sg;

import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class ФК extends 西ы implements Consumer {
   ЭЩ[] field_217134_k;
   ЭЩ[] field_217135_l;
   ЭЩ body;
   ЭЩ field_228262_f_;
   ЭЩ field_228263_g_;
   ЭЩ field_228264_h_;
   ЭЩ field_228265_i_;
   ЭЩ field_228266_j_;
   ЭЩ field_228267_k_;
   ЭЩ field_228268_l_;
   ЭЩ field_228269_m_;
   ЭЩ head;
   ЭЩ field_217133_j;
   int textureWidth = 64;
   int textureHeight = 64;

   public void setRotationAngles(У6 var1, float var2, float var3, float var4, float var5, float var6) {
      boolean var7 = var1.isHorseSaddled();
      boolean var8 = var1.isBeingRidden();

      for (ЭЩ var12 : this.field_217134_k) {
         var12.showModel = var7;
      }

      for (ЭЩ var16 : this.field_217135_l) {
         var16.showModel = var8 && var7;
      }

      this.body.rotationPointY = 11.0F;
   }

   @Override
   protected Iterable getBodyParts() {
      return ImmutableList.of(
         this.body,
         this.field_228262_f_,
         this.field_228263_g_,
         this.field_228264_h_,
         this.field_228265_i_,
         this.field_228266_j_,
         this.field_228267_k_,
         this.field_228268_l_,
         this.field_228269_m_
      );
   }

   protected void func_199047_a(ЭЩ var1) {
      ЭЩ var2 = new ЭЩ(this, 19, 16);
      var2.addBox(0.55F, -13.0F, 4.0F, 2.0F, 3.0F, 1.0F, -0.001F);
      ЭЩ var3 = new ЭЩ(this, 19, 16);
      var3.addBox(-2.55F, -13.0F, 4.0F, 2.0F, 3.0F, 1.0F, -0.001F);
      var1.addChild(var2);
      var1.addChild(var3);
   }

   @Override
   public Iterable getHeadParts() {
      return ImmutableList.of(this.head);
   }

   public void setLivingAnimations(У6 var1, float var2, float var3, float var4) {
      super.setLivingAnimations(var1, var2, var3, var4);
      float var5 = УХ.rotLerp(var1.prevRenderYawOffset, var1.renderYawOffset, var4);
      float var6 = УХ.rotLerp(var1.prevRotationYawHead, var1.rotationYawHead, var4);
      float var7 = УХ.lerp(var4, var1.prevRotationPitch, var1.rotationPitch);
      float var8 = var6 - var5;
      float var9 = var7 * (float) (Math.PI / 180.0);
      if (var8 > 20.0F) {
         var8 = 20.0F;
      }

      if (var8 < -20.0F) {
         var8 = -20.0F;
      }

      if (var3 > 0.2F) {
         var9 += УХ.cos(var2 * 0.4F) * 0.15F * var3;
      }

      float var10 = var1.getGrassEatingAmount(var4);
      float var11 = var1.getRearingAmount(var4);
      float var12 = 1.0F - var11;
      float var13 = var1.getMouthOpennessAngle(var4);
      boolean var14 = var1.tailCounter != 0;
      float var15 = (float)var1.ticksExisted + var4;
      this.head.rotationPointY = 4.0F;
      this.head.rotationPointZ = -12.0F;
      this.body.rotateAngleX = 0.0F;
      this.head.rotateAngleX = (float) (Math.PI / 6) + var9;
      this.head.rotateAngleY = var8 * (float) (Math.PI / 180.0);
      float var16 = var1.isInWater() ? 0.2F : 1.0F;
      float var17 = УХ.cos(var16 * var2 * 0.6662F + (float) Math.PI);
      float var18 = var17 * 0.8F * var3;
      float var19 = (1.0F - Math.max(var11, var10)) * ((float) (Math.PI / 6) + var9 + var13 * УХ.sin(var15) * 0.05F);
      this.head.rotateAngleX = var11 * ((float) (Math.PI / 12) + var9) + var10 * (2.1816616F + УХ.sin(var15) * 0.05F) + var19;
      this.head.rotateAngleY = var11 * var8 * (float) (Math.PI / 180.0) + (1.0F - Math.max(var11, var10)) * this.head.rotateAngleY;
      this.head.rotationPointY = var11 * -4.0F + var10 * 11.0F + (1.0F - Math.max(var11, var10)) * this.head.rotationPointY;
      this.head.rotationPointZ = var11 * -4.0F + var10 * -12.0F + (1.0F - Math.max(var11, var10)) * this.head.rotationPointZ;
      this.body.rotateAngleX = var11 * (float) (-Math.PI / 4) + var12 * this.body.rotateAngleX;
      float var20 = (float) (Math.PI / 12) * var11;
      float var21 = УХ.cos(var15 * 0.6F + (float) Math.PI);
      this.field_228264_h_.rotationPointY = 2.0F * var11 + 14.0F * var12;
      this.field_228264_h_.rotationPointZ = -6.0F * var11 - 10.0F * var12;
      this.field_228265_i_.rotationPointY = this.field_228264_h_.rotationPointY;
      this.field_228265_i_.rotationPointZ = this.field_228264_h_.rotationPointZ;
      float var22 = ((float) (-Math.PI / 3) + var21) * var11 + var18 * var12;
      float var23 = ((float) (-Math.PI / 3) - var21) * var11 - var18 * var12;
      this.field_228262_f_.rotateAngleX = var20 - var17 * 0.5F * var3 * var12;
      this.field_228263_g_.rotateAngleX = var20 + var17 * 0.5F * var3 * var12;
      this.field_228264_h_.rotateAngleX = var22;
      this.field_228265_i_.rotateAngleX = var23;
      this.field_217133_j.rotateAngleX = (float) (Math.PI / 6) + var3 * 0.75F;
      this.field_217133_j.rotationPointY = -5.0F + var3;
      this.field_217133_j.rotationPointZ = 2.0F + var3 * 2.0F;
      if (var14) {
         this.field_217133_j.rotateAngleY = УХ.cos(var15 * 0.7F);
      } else {
         this.field_217133_j.rotateAngleY = 0.0F;
      }

      this.field_228266_j_.rotationPointY = this.field_228262_f_.rotationPointY;
      this.field_228266_j_.rotationPointZ = this.field_228262_f_.rotationPointZ;
      this.field_228266_j_.rotateAngleX = this.field_228262_f_.rotateAngleX;
      this.field_228267_k_.rotationPointY = this.field_228263_g_.rotationPointY;
      this.field_228267_k_.rotationPointZ = this.field_228263_g_.rotationPointZ;
      this.field_228267_k_.rotateAngleX = this.field_228263_g_.rotateAngleX;
      this.field_228268_l_.rotationPointY = this.field_228264_h_.rotationPointY;
      this.field_228268_l_.rotationPointZ = this.field_228264_h_.rotationPointZ;
      this.field_228268_l_.rotateAngleX = this.field_228264_h_.rotateAngleX;
      this.field_228269_m_.rotationPointY = this.field_228265_i_.rotationPointY;
      this.field_228269_m_.rotationPointZ = this.field_228265_i_.rotationPointZ;
      this.field_228269_m_.rotateAngleX = this.field_228265_i_.rotateAngleX;
      boolean var24 = var1.isChild();
      this.field_228262_f_.showModel = !var24;
      this.field_228263_g_.showModel = !var24;
      this.field_228264_h_.showModel = !var24;
      this.field_228265_i_.showModel = !var24;
      this.field_228266_j_.showModel = var24;
      this.field_228267_k_.showModel = var24;
      this.field_228268_l_.showModel = var24;
      this.field_228269_m_.showModel = var24;
      this.body.rotationPointY = var24 ? 10.8F : 0.0F;
   }

   public ФК(float var1) {
      super(true, 16.2F, 1.36F, 2.7272F, 2.0F, 20.0F);
      this.body = new ЭЩ(this, 0, 32);
      this.body.addBox(-5.0F, -8.0F, -17.0F, 10.0F, 10.0F, 22.0F, 0.05F);
      this.body.setRotationPoint(0.0F, 11.0F, 5.0F);
      this.head = new ЭЩ(this, 0, 35);
      this.head.addBox(-2.05F, -6.0F, -2.0F, 4.0F, 12.0F, 7.0F);
      this.head.rotateAngleX = (float) (Math.PI / 6);
      ЭЩ var2 = new ЭЩ(this, 0, 13);
      var2.addBox(-3.0F, -11.0F, -2.0F, 6.0F, 5.0F, 7.0F, var1);
      ЭЩ var3 = new ЭЩ(this, 56, 36);
      var3.addBox(-1.0F, -11.0F, 5.01F, 2.0F, 16.0F, 2.0F, var1);
      ЭЩ var4 = new ЭЩ(this, 0, 25);
      var4.addBox(-2.0F, -11.0F, -7.0F, 4.0F, 5.0F, 5.0F, var1);
      this.head.addChild(var2);
      this.head.addChild(var3);
      this.head.addChild(var4);
      this.func_199047_a(this.head);
      this.field_228262_f_ = new ЭЩ(this, 48, 21);
      this.field_228262_f_.mirror = true;
      this.field_228262_f_.addBox(-3.0F, -1.01F, -1.0F, 4.0F, 11.0F, 4.0F, var1);
      this.field_228262_f_.setRotationPoint(4.0F, 14.0F, 7.0F);
      this.field_228263_g_ = new ЭЩ(this, 48, 21);
      this.field_228263_g_.addBox(-1.0F, -1.01F, -1.0F, 4.0F, 11.0F, 4.0F, var1);
      this.field_228263_g_.setRotationPoint(-4.0F, 14.0F, 7.0F);
      this.field_228264_h_ = new ЭЩ(this, 48, 21);
      this.field_228264_h_.mirror = true;
      this.field_228264_h_.addBox(-3.0F, -1.01F, -1.9F, 4.0F, 11.0F, 4.0F, var1);
      this.field_228264_h_.setRotationPoint(4.0F, 6.0F, -12.0F);
      this.field_228265_i_ = new ЭЩ(this, 48, 21);
      this.field_228265_i_.addBox(-1.0F, -1.01F, -1.9F, 4.0F, 11.0F, 4.0F, var1);
      this.field_228265_i_.setRotationPoint(-4.0F, 6.0F, -12.0F);
      float var5 = 5.5F;
      this.field_228266_j_ = new ЭЩ(this, 48, 21);
      this.field_228266_j_.mirror = true;
      this.field_228266_j_.addBox(-3.0F, -1.01F, -1.0F, 4.0F, 11.0F, 4.0F, var1, var1 + 5.5F, var1);
      this.field_228266_j_.setRotationPoint(4.0F, 14.0F, 7.0F);
      this.field_228267_k_ = new ЭЩ(this, 48, 21);
      this.field_228267_k_.addBox(-1.0F, -1.01F, -1.0F, 4.0F, 11.0F, 4.0F, var1, var1 + 5.5F, var1);
      this.field_228267_k_.setRotationPoint(-4.0F, 14.0F, 7.0F);
      this.field_228268_l_ = new ЭЩ(this, 48, 21);
      this.field_228268_l_.mirror = true;
      this.field_228268_l_.addBox(-3.0F, -1.01F, -1.9F, 4.0F, 11.0F, 4.0F, var1, var1 + 5.5F, var1);
      this.field_228268_l_.setRotationPoint(4.0F, 6.0F, -12.0F);
      this.field_228269_m_ = new ЭЩ(this, 48, 21);
      this.field_228269_m_.addBox(-1.0F, -1.01F, -1.9F, 4.0F, 11.0F, 4.0F, var1, var1 + 5.5F, var1);
      this.field_228269_m_.setRotationPoint(-4.0F, 6.0F, -12.0F);
      this.field_217133_j = new ЭЩ(this, 42, 36);
      this.field_217133_j.addBox(-1.5F, 0.0F, 0.0F, 3.0F, 14.0F, 4.0F, var1);
      this.field_217133_j.setRotationPoint(0.0F, -5.0F, 2.0F);
      this.field_217133_j.rotateAngleX = (float) (Math.PI / 6);
      this.body.addChild(this.field_217133_j);
      ЭЩ var6 = new ЭЩ(this, 26, 0);
      var6.addBox(-5.0F, -8.0F, -9.0F, 10.0F, 9.0F, 9.0F, 0.5F);
      this.body.addChild(var6);
      ЭЩ var7 = new ЭЩ(this, 29, 5);
      var7.addBox(2.0F, -9.0F, -6.0F, 1.0F, 2.0F, 2.0F, var1);
      this.head.addChild(var7);
      ЭЩ var8 = new ЭЩ(this, 29, 5);
      var8.addBox(-3.0F, -9.0F, -6.0F, 1.0F, 2.0F, 2.0F, var1);
      this.head.addChild(var8);
      ЭЩ var9 = new ЭЩ(this, 32, 2);
      var9.addBox(3.1F, -6.0F, -8.0F, 0.0F, 3.0F, 16.0F, var1);
      var9.rotateAngleX = (float) (-Math.PI / 6);
      this.head.addChild(var9);
      ЭЩ var10 = new ЭЩ(this, 32, 2);
      var10.addBox(-3.1F, -6.0F, -8.0F, 0.0F, 3.0F, 16.0F, var1);
      var10.rotateAngleX = (float) (-Math.PI / 6);
      this.head.addChild(var10);
      ЭЩ var11 = new ЭЩ(this, 1, 1);
      var11.addBox(-3.0F, -11.0F, -1.9F, 6.0F, 5.0F, 6.0F, 0.2F);
      this.head.addChild(var11);
      ЭЩ var12 = new ЭЩ(this, 19, 0);
      var12.addBox(-2.0F, -11.0F, -4.0F, 4.0F, 5.0F, 2.0F, 0.2F);
      this.head.addChild(var12);
      this.field_217134_k = new ЭЩ[]{var6, var7, var8, var11, var12};
      this.field_217135_l = new ЭЩ[]{var9, var10};
   }
}
