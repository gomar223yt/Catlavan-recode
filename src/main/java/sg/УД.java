package sg;

import catlavan.render.MatrixStack;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.function.Consumer;

public class УД extends З3 implements Consumer {
   ЭЩ coverRight = new ЭЩ(64, 32, 0, 0).addBox(-6.0F, -5.0F, -0.005F, 6.0F, 10.0F, 0.005F);
   ЭЩ coverLeft = new ЭЩ(64, 32, 16, 0).addBox(0.0F, -5.0F, -0.005F, 6.0F, 10.0F, 0.005F);
   ЭЩ bookSpine = new ЭЩ(64, 32, 12, 0).addBox(-1.0F, -5.0F, 0.0F, 2.0F, 10.0F, 0.005F);
   ЭЩ pagesRight = new ЭЩ(64, 32, 0, 10).addBox(0.0F, -4.0F, -0.99F, 5.0F, 8.0F, 1.0F);
   ЭЩ pagesLeft = new ЭЩ(64, 32, 12, 10).addBox(0.0F, -4.0F, -0.01F, 5.0F, 8.0F, 1.0F);
   ЭЩ flippingPageRight = new ЭЩ(64, 32, 24, 10).addBox(0.0F, -4.0F, 0.0F, 5.0F, 8.0F, 0.005F);
   ЭЩ flippingPageLeft = new ЭЩ(64, 32, 24, 10).addBox(0.0F, -4.0F, 0.0F, 5.0F, 8.0F, 0.005F);
   List bookParts = ImmutableList.of(
      this.coverRight, this.coverLeft, this.bookSpine, this.pagesRight, this.pagesLeft, this.flippingPageRight, this.flippingPageLeft
   );

   public УД() {
      super(Аж::getEntitySolid);
      this.coverRight.setRotationPoint(0.0F, 0.0F, -1.0F);
      this.coverLeft.setRotationPoint(0.0F, 0.0F, 1.0F);
      this.bookSpine.rotateAngleY = (float) (Math.PI / 2);
   }

   public void renderAll(MatrixStack var1, 5г var2, int var3, int var4, float var5, float var6, float var7, float var8) {
      this.bookParts.forEach(var8x -> var8x.render(var1, var2, var3, var4, var5, var6, var7, var8));
   }

   @Override
   public void render(MatrixStack var1, 5г var2, int var3, int var4, float var5, float var6, float var7, float var8) {
      this.renderAll(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public void setBookState(float var1, float var2, float var3, float var4) {
      float var5 = (УХ.sin(var1 * 0.02F) * 0.1F + 1.25F) * var4;
      this.coverRight.rotateAngleY = (float) Math.PI + var5;
      this.coverLeft.rotateAngleY = -var5;
      this.pagesRight.rotateAngleY = var5;
      this.pagesLeft.rotateAngleY = -var5;
      this.flippingPageRight.rotateAngleY = var5 - var5 * 2.0F * var2;
      this.flippingPageLeft.rotateAngleY = var5 - var5 * 2.0F * var3;
      this.pagesRight.rotationPointX = УХ.sin(var5);
      this.pagesLeft.rotationPointX = УХ.sin(var5);
      this.flippingPageRight.rotationPointX = УХ.sin(var5);
      this.flippingPageLeft.rotationPointX = УХ.sin(var5);
   }
}
