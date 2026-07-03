package sg;

import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class Тю extends рИ implements Consumer {
   ЭЩ tail;
   ЭЩ body;
   ЭЩ head;
   ЭЩ headFront;
   ЭЩ finRight;
   ЭЩ finLeft;
   ЭЩ finTop;
   int textureWidth = 32;
   int textureHeight = 32;

   @Override
   public void setRotationAngles(ЪЮ var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = 1.0F;
      if (!var1.isInWater()) {
         var7 = 1.5F;
      }

      this.tail.rotateAngleY = -var7 * 0.45F * УХ.sin(0.6F * var4);
   }

   @Override
   public Iterable getParts() {
      return ImmutableList.of(this.body, this.head, this.headFront, this.finRight, this.finLeft, this.tail, this.finTop);
   }

   public Тю() {
      byte var1 = 22;
      this.body = new ЭЩ(this, 0, 0);
      this.body.addBox(-1.0F, -2.0F, 0.0F, 2.0F, 4.0F, 7.0F);
      this.body.setRotationPoint(0.0F, 22.0F, 0.0F);
      this.head = new ЭЩ(this, 11, 0);
      this.head.addBox(-1.0F, -2.0F, -3.0F, 2.0F, 4.0F, 3.0F);
      this.head.setRotationPoint(0.0F, 22.0F, 0.0F);
      this.headFront = new ЭЩ(this, 0, 0);
      this.headFront.addBox(-1.0F, -2.0F, -1.0F, 2.0F, 3.0F, 1.0F);
      this.headFront.setRotationPoint(0.0F, 22.0F, -3.0F);
      this.finRight = new ЭЩ(this, 22, 1);
      this.finRight.addBox(-2.0F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F);
      this.finRight.setRotationPoint(-1.0F, 23.0F, 0.0F);
      this.finRight.rotateAngleZ = (float) (-Math.PI / 4);
      this.finLeft = new ЭЩ(this, 22, 4);
      this.finLeft.addBox(0.0F, 0.0F, -1.0F, 2.0F, 0.0F, 2.0F);
      this.finLeft.setRotationPoint(1.0F, 23.0F, 0.0F);
      this.finLeft.rotateAngleZ = (float) (Math.PI / 4);
      this.tail = new ЭЩ(this, 22, 3);
      this.tail.addBox(0.0F, -2.0F, 0.0F, 0.0F, 4.0F, 4.0F);
      this.tail.setRotationPoint(0.0F, 22.0F, 7.0F);
      this.finTop = new ЭЩ(this, 20, -6);
      this.finTop.addBox(0.0F, -1.0F, -1.0F, 0.0F, 1.0F, 6.0F);
      this.finTop.setRotationPoint(0.0F, 20.0F, 0.0F);
   }
}
