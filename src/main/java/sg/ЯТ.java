package sg;

import catlavan.render.RenderSystem;

public class ЯТ extends В诶 implements Runnable {
   boolean smooth;
   String name;

   @Override
   public int hashCode() {
      return Boolean.hashCode(this.smooth);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         ЯТ var2 = (ЯТ)var1;
         return this.smooth == var2.smooth;
      } else {
         return false;
      }
   }

   @Override
   public String toString() {
      return this.name + "[" + (this.smooth ? "smooth" : "flat") + "]";
   }

   public ЯТ(boolean var1) {
      super("shade_model", () -> RenderSystem.framebufferTextureTarget(var1 ? 7425 : 7424), () -> RenderSystem.framebufferTextureTarget(7424));
      this.smooth = var1;
   }
}
