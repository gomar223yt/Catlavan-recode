package catlavan.render;

import java.util.function.Supplier;

final class AnimKeyframe implements Supplier {
   String name;
   int index;
   float value;

   private AnimKeyframe(String var1, int var2, float var3) {
      this.name = var1;
      this.index = var2;
      this.value = var3;
   }
}
