package sg;

import catlavan.render.RenderSystem;
import catlavan.util.HashUtil;

public final class Ок extends тэ implements Runnable {
   float offsetU;
   float offsetV;

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         Ок var2 = (Ок)var1;
         return Float.compare(var2.offsetU, this.offsetU) == 0 && Float.compare(var2.offsetV, this.offsetV) == 0;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return HashUtil.hashFloats(this.offsetU, this.offsetV);
   }

   public Ок(float var1, float var2) {
      super("offset_texturing", () -> {
         RenderSystem.bindFramebuffer(5890);
         RenderSystem.disableDepthMask();
         RenderSystem.enableDepthTest();
         RenderSystem.translate3f(var1, var2, 0.0F);
         RenderSystem.bindFramebuffer(5888);
      }, () -> {
         RenderSystem.bindFramebuffer(5890);
         RenderSystem.disablePolygonOffset();
         RenderSystem.bindFramebuffer(5888);
      });
      this.offsetU = var1;
      this.offsetV = var2;
   }
}
