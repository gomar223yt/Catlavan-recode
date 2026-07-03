package sg;

import catlavan.render.MatrixStack;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import java.util.function.Consumer;

public class аД extends ЭЛ implements Consumer {
   int textureWidth = 128;
   int textureHeight = 64;
   ЭЩ headModel = new ЭЩ(this, 3, 0);
   ЭЩ body;
   ЭЩ pregnant;
   ЭЩ legBackRight;
   ЭЩ legBackLeft;
   ЭЩ legFrontRight;
   ЭЩ legFrontLeft;
   boolean isChild;

   public аД(float var1) {
      super(12, var1, true, 120.0F, 0.0F, 9.0F, 6.0F, 120);
      this.headModel.addBox(-3.0F, -1.0F, -3.0F, 6.0F, 5.0F, 6.0F, 0.0F);
      this.headModel.setRotationPoint(0.0F, 19.0F, -10.0F);
      this.body = new ЭЩ(this);
      this.body.setTextureOffset(7, 37).addBox(-9.5F, 3.0F, -10.0F, 19.0F, 20.0F, 6.0F, 0.0F);
      this.body.setTextureOffset(31, 1).addBox(-5.5F, 3.0F, -13.0F, 11.0F, 18.0F, 3.0F, 0.0F);
      this.body.setRotationPoint(0.0F, 11.0F, -10.0F);
      this.pregnant = new ЭЩ(this);
      this.pregnant.setTextureOffset(70, 33).addBox(-4.5F, 3.0F, -14.0F, 9.0F, 18.0F, 1.0F, 0.0F);
      this.pregnant.setRotationPoint(0.0F, 11.0F, -10.0F);
      boolean var2 = true;
      this.legBackRight = new ЭЩ(this, 1, 23);
      this.legBackRight.addBox(-2.0F, 0.0F, 0.0F, 4.0F, 1.0F, 10.0F, 0.0F);
      this.legBackRight.setRotationPoint(-3.5F, 22.0F, 11.0F);
      this.legBackLeft = new ЭЩ(this, 1, 12);
      this.legBackLeft.addBox(-2.0F, 0.0F, 0.0F, 4.0F, 1.0F, 10.0F, 0.0F);
      this.legBackLeft.setRotationPoint(3.5F, 22.0F, 11.0F);
      this.legFrontRight = new ЭЩ(this, 27, 30);
      this.legFrontRight.addBox(-13.0F, 0.0F, -2.0F, 13.0F, 1.0F, 5.0F, 0.0F);
      this.legFrontRight.setRotationPoint(-5.0F, 21.0F, -4.0F);
      this.legFrontLeft = new ЭЩ(this, 27, 24);
      this.legFrontLeft.addBox(0.0F, 0.0F, -2.0F, 13.0F, 1.0F, 5.0F, 0.0F);
      this.legFrontLeft.setRotationPoint(5.0F, 21.0F, -4.0F);
   }

   @Override
   protected Iterable getBodyParts() {
      return Iterables.concat(super.getBodyParts(), ImmutableList.of(this.pregnant));
   }

   @Override
   public void render(MatrixStack var1, 5г var2, int var3, int var4, float var5, float var6, float var7, float var8) {
      boolean var9 = this.pregnant.showModel;
      if (var9) {
         var1.push();
         var1.translate(0.0, -0.08F, 0.0);
      }

      super.render(var1, var2, var3, var4, var5, var6, var7, var8);
      if (var9) {
         var1.pop();
      }
   }

   public void setRotationAngles(ФИ var1, float var2, float var3, float var4, float var5, float var6) {
      super.setRotationAngles(var1, var2, var3, var4, var5, var6);
      this.legBackRight.rotateAngleX = УХ.cos(var2 * 0.6662F * 0.6F) * 0.5F * var3;
      this.legBackLeft.rotateAngleX = УХ.cos(var2 * 0.6662F * 0.6F + (float) Math.PI) * 0.5F * var3;
      this.legFrontRight.rotateAngleZ = УХ.cos(var2 * 0.6662F * 0.6F + (float) Math.PI) * 0.5F * var3;
      this.legFrontLeft.rotateAngleZ = УХ.cos(var2 * 0.6662F * 0.6F) * 0.5F * var3;
      this.legFrontRight.rotateAngleX = 0.0F;
      this.legFrontLeft.rotateAngleX = 0.0F;
      this.legFrontRight.rotateAngleY = 0.0F;
      this.legFrontLeft.rotateAngleY = 0.0F;
      this.legBackRight.rotateAngleY = 0.0F;
      this.legBackLeft.rotateAngleY = 0.0F;
      this.pregnant.rotateAngleX = (float) (Math.PI / 2);
      if (!var1.isInWater() && var1.isOnGround()) {
         float var7 = var1.isDigging() ? 4.0F : 1.0F;
         float var8 = var1.isDigging() ? 2.0F : 1.0F;
         float var9 = 5.0F;
         this.legFrontRight.rotateAngleY = УХ.cos(var7 * var2 * 5.0F + (float) Math.PI) * 8.0F * var3 * var8;
         this.legFrontRight.rotateAngleZ = 0.0F;
         this.legFrontLeft.rotateAngleY = УХ.cos(var7 * var2 * 5.0F) * 8.0F * var3 * var8;
         this.legFrontLeft.rotateAngleZ = 0.0F;
         this.legBackRight.rotateAngleY = УХ.cos(var2 * 5.0F + (float) Math.PI) * 3.0F * var3;
         this.legBackRight.rotateAngleX = 0.0F;
         this.legBackLeft.rotateAngleY = УХ.cos(var2 * 5.0F) * 3.0F * var3;
         this.legBackLeft.rotateAngleX = 0.0F;
      }

      this.pregnant.showModel = !this.isChild && var1.hasEgg();
   }
}
