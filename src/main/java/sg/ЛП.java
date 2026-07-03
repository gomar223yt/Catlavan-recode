package sg;

import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class ЛП extends Уы implements Consumer {
   ЭЩ body;
   ЭЩ tail;
   ЭЩ finRight;
   ЭЩ finLeft;
   ЭЩ finTop;
   ЭЩ finBottom;
   int textureWidth = 32;
   int textureHeight = 32;

   @Override
   public Iterable getParts() {
      return ImmutableList.of(this.body, this.tail, this.finRight, this.finLeft, this.finTop, this.finBottom);
   }

   public ЛП(float var1) {
      byte var2 = 19;
      this.body = new ЭЩ(this, 0, 20);
      this.body.addBox(-1.0F, -3.0F, -3.0F, 2.0F, 6.0F, 6.0F, var1);
      this.body.setRotationPoint(0.0F, 19.0F, 0.0F);
      this.tail = new ЭЩ(this, 21, 16);
      this.tail.addBox(0.0F, -3.0F, 0.0F, 0.0F, 6.0F, 5.0F, var1);
      this.tail.setRotationPoint(0.0F, 19.0F, 3.0F);
      this.finRight = new ЭЩ(this, 2, 16);
      this.finRight.addBox(-2.0F, 0.0F, 0.0F, 2.0F, 2.0F, 0.0F, var1);
      this.finRight.setRotationPoint(-1.0F, 20.0F, 0.0F);
      this.finRight.rotateAngleY = (float) (Math.PI / 4);
      this.finLeft = new ЭЩ(this, 2, 12);
      this.finLeft.addBox(0.0F, 0.0F, 0.0F, 2.0F, 2.0F, 0.0F, var1);
      this.finLeft.setRotationPoint(1.0F, 20.0F, 0.0F);
      this.finLeft.rotateAngleY = (float) (-Math.PI / 4);
      this.finTop = new ЭЩ(this, 20, 11);
      this.finTop.addBox(0.0F, -4.0F, 0.0F, 0.0F, 4.0F, 6.0F, var1);
      this.finTop.setRotationPoint(0.0F, 16.0F, -3.0F);
      this.finBottom = new ЭЩ(this, 20, 21);
      this.finBottom.addBox(0.0F, 0.0F, 0.0F, 0.0F, 4.0F, 6.0F, var1);
      this.finBottom.setRotationPoint(0.0F, 22.0F, -3.0F);
   }

   @Override
   public void setRotationAngles(ЪЮ var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = 1.0F;
      if (!var1.isInWater()) {
         var7 = 1.5F;
      }

      this.tail.rotateAngleY = -var7 * 0.45F * УХ.sin(0.6F * var4);
   }
}
