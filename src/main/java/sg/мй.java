package sg;

import catlavan.render.RenderSystem;

public class мй extends ЮМ implements Runnable {
   public мй(boolean var1) {
      super("cull", () -> {
         if (!var1) {
            RenderSystem.disableTexture();
         }
      }, () -> {
         if (!var1) {
            RenderSystem.enableLighting();
         }
      }, var1);
   }
}
