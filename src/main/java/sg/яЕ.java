package sg;

import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class яЕ extends рИ implements Consumer {
   ЭЩ bodyRear;
   ЭЩ bodyFront;
   ЭЩ head;
   ЭЩ finRight;
   ЭЩ finLeft;
   int textureWidth = 32;
   int textureHeight = 32;

   @Override
   public void setRotationAngles(ЪЮ var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = 1.0F;
      float var8 = 1.0F;
      if (!var1.isInWater()) {
         var7 = 1.3F;
         var8 = 1.7F;
      }

      this.bodyRear.rotateAngleY = -var7 * 0.25F * УХ.sin(var8 * 0.6F * var4);
   }

   @Override
   public Iterable getParts() {
      return ImmutableList.of(this.bodyFront, this.bodyRear, this.head, this.finRight, this.finLeft);
   }

   public яЕ() {
      byte var1 = 20;
      this.bodyFront = new ЭЩ(this, 0, 0);
      this.bodyFront.addBox(-1.5F, -2.5F, 0.0F, 3.0F, 5.0F, 8.0F);
      this.bodyFront.setRotationPoint(0.0F, 20.0F, 0.0F);
      this.bodyRear = new ЭЩ(this, 0, 13);
      this.bodyRear.addBox(-1.5F, -2.5F, 0.0F, 3.0F, 5.0F, 8.0F);
      this.bodyRear.setRotationPoint(0.0F, 20.0F, 8.0F);
      this.head = new ЭЩ(this, 22, 0);
      this.head.addBox(-1.0F, -2.0F, -3.0F, 2.0F, 4.0F, 3.0F);
      this.head.setRotationPoint(0.0F, 20.0F, 0.0F);
      ЭЩ var2 = new ЭЩ(this, 20, 10);
      var2.addBox(0.0F, -2.5F, 0.0F, 0.0F, 5.0F, 6.0F);
      var2.setRotationPoint(0.0F, 0.0F, 8.0F);
      this.bodyRear.addChild(var2);
      ЭЩ var3 = new ЭЩ(this, 2, 1);
      var3.addBox(0.0F, 0.0F, 0.0F, 0.0F, 2.0F, 3.0F);
      var3.setRotationPoint(0.0F, -4.5F, 5.0F);
      this.bodyFront.addChild(var3);
      ЭЩ var4 = new ЭЩ(this, 0, 2);
      var4.addBox(0.0F, 0.0F, 0.0F, 0.0F, 2.0F, 4.0F);
      var4.setRotationPoint(0.0F, -4.5F, -1.0F);
      this.bodyRear.addChild(var4);
      this.finRight = new ЭЩ(this, -4, 0);
      this.finRight.addBox(-2.0F, 0.0F, 0.0F, 2.0F, 0.0F, 2.0F);
      this.finRight.setRotationPoint(-1.5F, 21.5F, 0.0F);
      this.finRight.rotateAngleZ = (float) (-Math.PI / 4);
      this.finLeft = new ЭЩ(this, 0, 0);
      this.finLeft.addBox(0.0F, 0.0F, 0.0F, 2.0F, 0.0F, 2.0F);
      this.finLeft.setRotationPoint(1.5F, 21.5F, 0.0F);
      this.finLeft.rotateAngleZ = (float) (Math.PI / 4);
   }
}
