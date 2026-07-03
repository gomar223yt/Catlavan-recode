package sg;

import catlavan.render.MatrixStack;
import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class гь extends Щ8 implements Consumer {
   ЭЩ head;
   ЭЩ body;
   ЭЩ legBackRight;
   ЭЩ legBackLeft;
   ЭЩ legFrontRight;
   ЭЩ legFrontLeft;
   ЭЩ chest1;
   ЭЩ chest2;
   int textureWidth = 128;
   int textureHeight = 64;
   boolean isChild;

   public void setRotationAngles(衣0 var1, float var2, float var3, float var4, float var5, float var6) {
      this.head.rotateAngleX = var6 * (float) (Math.PI / 180.0);
      this.head.rotateAngleY = var5 * (float) (Math.PI / 180.0);
      this.body.rotateAngleX = (float) (Math.PI / 2);
      this.legBackRight.rotateAngleX = УХ.cos(var2 * 0.6662F) * 1.4F * var3;
      this.legBackLeft.rotateAngleX = УХ.cos(var2 * 0.6662F + (float) Math.PI) * 1.4F * var3;
      this.legFrontRight.rotateAngleX = УХ.cos(var2 * 0.6662F + (float) Math.PI) * 1.4F * var3;
      this.legFrontLeft.rotateAngleX = УХ.cos(var2 * 0.6662F) * 1.4F * var3;
      boolean var7 = !var1.isChild() && var1.hasChest();
      this.chest1.showModel = var7;
      this.chest2.showModel = var7;
   }

   public гь(float var1) {
      this.head = new ЭЩ(this, 0, 0);
      this.head.addBox(-2.0F, -14.0F, -10.0F, 4.0F, 4.0F, 9.0F, var1);
      this.head.setRotationPoint(0.0F, 7.0F, -6.0F);
      this.head.setTextureOffset(0, 14).addBox(-4.0F, -16.0F, -6.0F, 8.0F, 18.0F, 6.0F, var1);
      this.head.setTextureOffset(17, 0).addBox(-4.0F, -19.0F, -4.0F, 3.0F, 3.0F, 2.0F, var1);
      this.head.setTextureOffset(17, 0).addBox(1.0F, -19.0F, -4.0F, 3.0F, 3.0F, 2.0F, var1);
      this.body = new ЭЩ(this, 29, 0);
      this.body.addBox(-6.0F, -10.0F, -7.0F, 12.0F, 18.0F, 10.0F, var1);
      this.body.setRotationPoint(0.0F, 5.0F, 2.0F);
      this.chest1 = new ЭЩ(this, 45, 28);
      this.chest1.addBox(-3.0F, 0.0F, 0.0F, 8.0F, 8.0F, 3.0F, var1);
      this.chest1.setRotationPoint(-8.5F, 3.0F, 3.0F);
      this.chest1.rotateAngleY = (float) (Math.PI / 2);
      this.chest2 = new ЭЩ(this, 45, 41);
      this.chest2.addBox(-3.0F, 0.0F, 0.0F, 8.0F, 8.0F, 3.0F, var1);
      this.chest2.setRotationPoint(5.5F, 3.0F, 3.0F);
      this.chest2.rotateAngleY = (float) (Math.PI / 2);
      byte var2 = 4;
      byte var3 = 14;
      this.legBackRight = new ЭЩ(this, 29, 29);
      this.legBackRight.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 14.0F, 4.0F, var1);
      this.legBackRight.setRotationPoint(-2.5F, 10.0F, 6.0F);
      this.legBackLeft = new ЭЩ(this, 29, 29);
      this.legBackLeft.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 14.0F, 4.0F, var1);
      this.legBackLeft.setRotationPoint(2.5F, 10.0F, 6.0F);
      this.legFrontRight = new ЭЩ(this, 29, 29);
      this.legFrontRight.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 14.0F, 4.0F, var1);
      this.legFrontRight.setRotationPoint(-2.5F, 10.0F, -4.0F);
      this.legFrontLeft = new ЭЩ(this, 29, 29);
      this.legFrontLeft.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 14.0F, 4.0F, var1);
      this.legFrontLeft.setRotationPoint(2.5F, 10.0F, -4.0F);
      this.legBackRight.rotationPointX--;
      this.legBackLeft.rotationPointX++;
      this.legBackRight.rotationPointZ += 0.0F;
      this.legBackLeft.rotationPointZ += 0.0F;
      this.legFrontRight.rotationPointX--;
      this.legFrontLeft.rotationPointX++;
      this.legFrontRight.rotationPointZ--;
      this.legFrontLeft.rotationPointZ--;
   }

   @Override
   public void render(MatrixStack var1, 5г var2, int var3, int var4, float var5, float var6, float var7, float var8) {
      if (this.isChild) {
         float var9 = 2.0F;
         var1.push();
         float var10 = 0.7F;
         var1.scale(0.71428573F, 0.64935064F, 0.7936508F);
         var1.translate(0.0, 1.3125, 0.22F);
         this.head.render(var1, var2, var3, var4, var5, var6, var7, var8);
         var1.pop();
         var1.push();
         float var11 = 1.1F;
         var1.scale(0.625F, 0.45454544F, 0.45454544F);
         var1.translate(0.0, 2.0625, 0.0);
         this.body.render(var1, var2, var3, var4, var5, var6, var7, var8);
         var1.pop();
         var1.push();
         var1.scale(0.45454544F, 0.41322312F, 0.45454544F);
         var1.translate(0.0, 2.0625, 0.0);
         ImmutableList.of(this.legBackRight, this.legBackLeft, this.legFrontRight, this.legFrontLeft, this.chest1, this.chest2)
            .forEach(var8x -> var8x.render(var1, var2, var3, var4, var5, var6, var7, var8));
         var1.pop();
      } else {
         ImmutableList.of(this.head, this.body, this.legBackRight, this.legBackLeft, this.legFrontRight, this.legFrontLeft, this.chest1, this.chest2)
            .forEach(var8x -> var8x.render(var1, var2, var3, var4, var5, var6, var7, var8));
      }
   }
}
