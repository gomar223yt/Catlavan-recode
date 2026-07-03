package sg;

import catlavan.render.RenderSystem;

public final class бд extends тэ implements Runnable {
   int iteration;

   @Override
   public int hashCode() {
      return Integer.hashCode(this.iteration);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         бд var2 = (бд)var1;
         return this.iteration == var2.iteration;
      } else {
         return false;
      }
   }

   public бд(int var1) {
      super("portal_texturing", () -> {
         RenderSystem.bindFramebuffer(5890);
         RenderSystem.disableDepthMask();
         RenderSystem.enableDepthTest();
         RenderSystem.translate3f(0.5F, 0.5F, 0.0F);
         RenderSystem.scale3f(0.5F, 0.5F, 1.0F);
         RenderSystem.translate3f(17.0F / (float)var1, (2.0F + (float)var1 / 1.5F) * ((float)(诶У.milliTime() % 800000L) / 800000.0F), 0.0F);
         RenderSystem.blendFuncSeparate(((float)(var1 * var1) * 4321.0F + (float)var1 * 9.0F) * 2.0F, 0.0F, 0.0F, 1.0F);
         RenderSystem.scale3f(4.5F - (float)var1 / 4.0F, 4.5F - (float)var1 / 4.0F, 1.0F);
         RenderSystem.disableColorLogicOp();
         RenderSystem.bindFramebuffer(5888);
         RenderSystem.enableColorLogicOp();
      }, () -> {
         RenderSystem.bindFramebuffer(5890);
         RenderSystem.disablePolygonOffset();
         RenderSystem.bindFramebuffer(5888);
         RenderSystem.method3948();
      });
      this.iteration = var1;
   }
}
