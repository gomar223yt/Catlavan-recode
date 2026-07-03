package sg;

import catlavan.render.RenderSystem;
import catlavan.util.HashUtil;

public class 1Ж extends В诶 implements Runnable {
   float ref;
   String name;

   @Override
   public int hashCode() {
      return HashUtil.hashIntFloat(super.hashCode(), this.ref);
   }

   public _Ж/* $VF was: 1Ж*/(float var1) {
      super("alpha", () -> {
         if (var1 > 0.0F) {
            RenderSystem.clearBuffer();
            RenderSystem.uniform1f(516, var1);
         } else {
            RenderSystem.disableDepthTest();
         }
      }, () -> {
         RenderSystem.disableDepthTest();
         RenderSystem.finishInitialization();
      });
      this.ref = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null || this.getClass() != var1.getClass()) {
         return false;
      } else {
         return !super.equals(var1) ? false : this.ref == ((1Ж)var1).ref;
      }
   }

   @Override
   public String toString() {
      return this.name + "[" + this.ref + "]";
   }
}
