package sg;

import catlavan.render.RenderSystem;

public class ИO extends В诶 implements Runnable {
   int func;
   String field_239256_X_;
   String name;

   @Override
   public int hashCode() {
      return Integer.hashCode(this.func);
   }

   public ИO(String var1, int var2) {
      super("depth_test", () -> {
         if (var2 != 519) {
            RenderSystem.enableScissor();
            RenderSystem.genFramebuffers(var2);
         }
      }, () -> {
         if (var2 != 519) {
            RenderSystem.enableLineSmooth();
            RenderSystem.genFramebuffers(515);
         }
      });
      this.field_239256_X_ = var1;
      this.func = var2;
   }

   @Override
   public String toString() {
      return this.name + "[" + this.field_239256_X_ + "]";
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         ИO var2 = (ИO)var1;
         return this.func == var2.func;
      } else {
         return false;
      }
   }
}
