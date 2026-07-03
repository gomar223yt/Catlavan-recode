package sg;

import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class 8Ф extends рИ implements Consumer {
   ЭЩ knotRenderer;
   int textureWidth = 32;
   int textureHeight = 32;

   @Override
   public Iterable getParts() {
      return ImmutableList.of(this.knotRenderer);
   }

   public _Ф/* $VF was: 8Ф*/() {
      this.knotRenderer = new ЭЩ(this, 0, 0);
      this.knotRenderer.addBox(-3.0F, -6.0F, -3.0F, 6.0F, 8.0F, 6.0F, 0.0F);
      this.knotRenderer.setRotationPoint(0.0F, 0.0F, 0.0F);
   }

   @Override
   public void setRotationAngles(ЪЮ var1, float var2, float var3, float var4, float var5, float var6) {
      this.knotRenderer.rotateAngleY = var5 * (float) (Math.PI / 180.0);
      this.knotRenderer.rotateAngleX = var6 * (float) (Math.PI / 180.0);
   }
}
