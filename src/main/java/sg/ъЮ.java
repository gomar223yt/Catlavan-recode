package sg;

import catlavan.render.RenderSystem;
import catlavan.util.HashUtil;

public class ъЮ extends В诶 implements Runnable {
   boolean colorMask;
   boolean depthMask;
   String name;

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         ъЮ var2 = (ъЮ)var1;
         return this.colorMask == var2.colorMask && this.depthMask == var2.depthMask;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return HashUtil.hashBooleans(this.colorMask, this.depthMask);
   }

   public ъЮ(boolean var1, boolean var2) {
      super("write_mask_state", () -> {
         if (!var2) {
            RenderSystem.setLineSmooth(var2);
         }

         if (!var1) {
            RenderSystem.colorMask(var1, var1, var1, var1);
         }
      }, () -> {
         if (!var2) {
            RenderSystem.setLineSmooth(true);
         }

         if (!var1) {
            RenderSystem.colorMask(true, true, true, true);
         }
      });
      this.colorMask = var1;
      this.depthMask = var2;
   }

   @Override
   public String toString() {
      return this.name + "[writeColor=" + this.colorMask + ", writeDepth=" + this.depthMask + "]";
   }
}
