package sg;

import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class Ъ2 extends рИ implements Consumer {
   int textureWidth = 128;
   int textureHeight = 128;
   ЭЩ neck;
   ЭЩ head;
   ЭЩ jaw;
   ЭЩ body;
   ЭЩ legBackRight;
   ЭЩ legBackLeft;
   ЭЩ legFrontRight;
   ЭЩ legFrontLeft;

   public Ъ2() {
      byte var1 = 16;
      float var2 = 0.0F;
      this.neck = new ЭЩ(this);
      this.neck.setRotationPoint(0.0F, -7.0F, -1.5F);
      this.neck.setTextureOffset(68, 73).addBox(-5.0F, -1.0F, -18.0F, 10.0F, 10.0F, 18.0F, 0.0F);
      this.head = new ЭЩ(this);
      this.head.setRotationPoint(0.0F, 16.0F, -17.0F);
      this.head.setTextureOffset(0, 0).addBox(-8.0F, -20.0F, -14.0F, 16.0F, 20.0F, 16.0F, 0.0F);
      this.head.setTextureOffset(0, 0).addBox(-2.0F, -6.0F, -18.0F, 4.0F, 8.0F, 4.0F, 0.0F);
      ЭЩ var3 = new ЭЩ(this);
      var3.setRotationPoint(-10.0F, -14.0F, -8.0F);
      var3.setTextureOffset(74, 55).addBox(0.0F, -14.0F, -2.0F, 2.0F, 14.0F, 4.0F, 0.0F);
      var3.rotateAngleX = 1.0995574F;
      this.head.addChild(var3);
      ЭЩ var4 = new ЭЩ(this);
      var4.mirror = true;
      var4.setRotationPoint(8.0F, -14.0F, -8.0F);
      var4.setTextureOffset(74, 55).addBox(0.0F, -14.0F, -2.0F, 2.0F, 14.0F, 4.0F, 0.0F);
      var4.rotateAngleX = 1.0995574F;
      this.head.addChild(var4);
      this.jaw = new ЭЩ(this);
      this.jaw.setRotationPoint(0.0F, -2.0F, 2.0F);
      this.jaw.setTextureOffset(0, 36).addBox(-8.0F, 0.0F, -16.0F, 16.0F, 3.0F, 16.0F, 0.0F);
      this.head.addChild(this.jaw);
      this.neck.addChild(this.head);
      this.body = new ЭЩ(this);
      this.body.setTextureOffset(0, 55).addBox(-7.0F, -10.0F, -7.0F, 14.0F, 16.0F, 20.0F, 0.0F);
      this.body.setTextureOffset(0, 91).addBox(-6.0F, 6.0F, -7.0F, 12.0F, 13.0F, 18.0F, 0.0F);
      this.body.setRotationPoint(0.0F, 1.0F, 2.0F);
      this.legBackRight = new ЭЩ(this, 96, 0);
      this.legBackRight.addBox(-4.0F, 0.0F, -4.0F, 8.0F, 37.0F, 8.0F, 0.0F);
      this.legBackRight.setRotationPoint(-8.0F, -13.0F, 18.0F);
      this.legBackLeft = new ЭЩ(this, 96, 0);
      this.legBackLeft.mirror = true;
      this.legBackLeft.addBox(-4.0F, 0.0F, -4.0F, 8.0F, 37.0F, 8.0F, 0.0F);
      this.legBackLeft.setRotationPoint(8.0F, -13.0F, 18.0F);
      this.legFrontRight = new ЭЩ(this, 64, 0);
      this.legFrontRight.addBox(-4.0F, 0.0F, -4.0F, 8.0F, 37.0F, 8.0F, 0.0F);
      this.legFrontRight.setRotationPoint(-8.0F, -13.0F, -5.0F);
      this.legFrontLeft = new ЭЩ(this, 64, 0);
      this.legFrontLeft.mirror = true;
      this.legFrontLeft.addBox(-4.0F, 0.0F, -4.0F, 8.0F, 37.0F, 8.0F, 0.0F);
      this.legFrontLeft.setRotationPoint(8.0F, -13.0F, -5.0F);
   }

   public void setLivingAnimations(诶у var1, float var2, float var3, float var4) {
      super.setLivingAnimations(var1, var2, var3, var4);
      int var5 = var1.func_213684_dX();
      int var6 = var1.func_213687_eg();
      byte var7 = 20;
      int var8 = var1.func_213683_l();
      byte var9 = 10;
      if (var8 > 0) {
         float var10 = УХ.func_233021_e_((float)var8 - var4, 10.0F);
         float var11 = (1.0F + var10) * 0.5F;
         float var12 = var11 * var11 * var11 * 12.0F;
         float var13 = var12 * УХ.sin(this.neck.rotateAngleX);
         this.neck.rotationPointZ = -6.5F + var12;
         this.neck.rotationPointY = -7.0F - var13;
         float var14 = УХ.sin(((float)var8 - var4) / 10.0F * (float) Math.PI * 0.25F);
         this.jaw.rotateAngleX = (float) (Math.PI / 2) * var14;
         if (var8 > 5) {
            this.jaw.rotateAngleX = УХ.sin(((float)(-4 + var8) - var4) / 4.0F) * (float) Math.PI * 0.4F;
         } else {
            this.jaw.rotateAngleX = (float) (Math.PI / 20) * УХ.sin((float) Math.PI * ((float)var8 - var4) / 10.0F);
         }
      } else {
         float var15 = -1.0F;
         float var16 = -1.0F * УХ.sin(this.neck.rotateAngleX);
         this.neck.rotationPointX = 0.0F;
         this.neck.rotationPointY = -7.0F - var16;
         this.neck.rotationPointZ = 5.5F;
         boolean var17 = var5 > 0;
         this.neck.rotateAngleX = var17 ? 0.2199115F : 0.0F;
         this.jaw.rotateAngleX = (float) Math.PI * (var17 ? 0.05F : 0.01F);
         if (var17) {
            double var18 = (double)var5 / 40.0;
            this.neck.rotationPointX = (float)Math.sin(var18 * 10.0) * 3.0F;
         } else if (var6 > 0) {
            float var19 = УХ.sin(((float)(20 - var6) - var4) / 20.0F * (float) Math.PI * 0.25F);
            this.jaw.rotateAngleX = (float) (Math.PI / 2) * var19;
         }
      }
   }

   public void setRotationAngles(诶у var1, float var2, float var3, float var4, float var5, float var6) {
      this.head.rotateAngleX = var6 * (float) (Math.PI / 180.0);
      this.head.rotateAngleY = var5 * (float) (Math.PI / 180.0);
      this.body.rotateAngleX = (float) (Math.PI / 2);
      float var7 = 0.4F * var3;
      this.legBackRight.rotateAngleX = УХ.cos(var2 * 0.6662F) * var7;
      this.legBackLeft.rotateAngleX = УХ.cos(var2 * 0.6662F + (float) Math.PI) * var7;
      this.legFrontRight.rotateAngleX = УХ.cos(var2 * 0.6662F + (float) Math.PI) * var7;
      this.legFrontLeft.rotateAngleX = УХ.cos(var2 * 0.6662F) * var7;
   }

   @Override
   public Iterable getParts() {
      return ImmutableList.of(this.neck, this.body, this.legBackRight, this.legBackLeft, this.legFrontRight, this.legFrontLeft);
   }
}
