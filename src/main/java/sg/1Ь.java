package sg;

import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class 1Ь extends рИ implements Consumer {
   ЭЩ renderer;
   int textureWidth = 64;
   int textureHeight = 32;

   @Override
   public void setRotationAngles(ЪЮ var1, float var2, float var3, float var4, float var5, float var6) {
      this.renderer.rotateAngleY = var5 * (float) (Math.PI / 180.0);
      this.renderer.rotateAngleX = var6 * (float) (Math.PI / 180.0);
   }

   public _Ь/* $VF was: 1Ь*/() {
      this.renderer = new ЭЩ(this);
      this.renderer.setTextureOffset(0, 0).addBox(-4.0F, -4.0F, -1.0F, 8.0F, 8.0F, 2.0F, 0.0F);
      this.renderer.setTextureOffset(0, 10).addBox(-1.0F, -4.0F, -4.0F, 2.0F, 8.0F, 8.0F, 0.0F);
      this.renderer.setTextureOffset(20, 0).addBox(-4.0F, -1.0F, -4.0F, 8.0F, 2.0F, 8.0F, 0.0F);
      this.renderer.setRotationPoint(0.0F, 0.0F, 0.0F);
   }

   @Override
   public Iterable getParts() {
      return ImmutableList.of(this.renderer);
   }
}
