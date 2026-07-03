package sg;

import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class рР extends рИ implements Consumer {
   ЭЩ base = new ЭЩ(this, 0, 0);
   ЭЩ upperJaw;
   ЭЩ lowerJaw;

   @Override
   public Iterable getParts() {
      return ImmutableList.of(this.base, this.upperJaw, this.lowerJaw);
   }

   public рР() {
      this.base.setRotationPoint(-5.0F, 22.0F, -5.0F);
      this.base.addBox(0.0F, 0.0F, 0.0F, 10.0F, 12.0F, 10.0F);
      this.upperJaw = new ЭЩ(this, 40, 0);
      this.upperJaw.setRotationPoint(1.5F, 22.0F, -4.0F);
      this.upperJaw.addBox(0.0F, 0.0F, 0.0F, 4.0F, 14.0F, 8.0F);
      this.lowerJaw = new ЭЩ(this, 40, 0);
      this.lowerJaw.setRotationPoint(-1.5F, 22.0F, 4.0F);
      this.lowerJaw.addBox(0.0F, 0.0F, 0.0F, 4.0F, 14.0F, 8.0F);
   }

   @Override
   public void setRotationAngles(ЪЮ var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = var2 * 2.0F;
      if (var7 > 1.0F) {
         var7 = 1.0F;
      }

      var7 = 1.0F - var7 * var7 * var7;
      this.upperJaw.rotateAngleZ = (float) Math.PI - var7 * 0.35F * (float) Math.PI;
      this.lowerJaw.rotateAngleZ = (float) Math.PI + var7 * 0.35F * (float) Math.PI;
      this.lowerJaw.rotateAngleY = (float) Math.PI;
      float var8 = (var2 + УХ.sin(var2 * 2.7F)) * 0.6F * 12.0F;
      this.upperJaw.rotationPointY = 24.0F - var8;
      this.lowerJaw.rotationPointY = this.upperJaw.rotationPointY;
      this.base.rotationPointY = this.upperJaw.rotationPointY;
   }
}
