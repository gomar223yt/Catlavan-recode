package sg;

import catlavan.render.RenderSystem;
import catlavan.util.HashUtil;
import java.util.Objects;
import java.util.OptionalDouble;

public class оЮ extends В诶 implements Runnable {
   OptionalDouble width;
   String name;

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         return !super.equals(var1) ? false : Objects.equals(this.width, ((оЮ)var1).width);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return HashUtil.hashIntObject(super.hashCode(), this.width);
   }

   public оЮ(OptionalDouble var1) {
      super("line_width", () -> {
         if (!Objects.equals(var1, OptionalDouble.of(1.0))) {
            if (var1.isPresent()) {
               RenderSystem.shaderFogDensity((float)var1.getAsDouble());
            } else {
               RenderSystem.shaderFogDensity(Math.max(2.5F, (float)西ж.getInstance().getMainWindow().getFramebufferWidth() / 1920.0F * 2.5F));
            }
         }
      }, () -> {
         if (!Objects.equals(var1, OptionalDouble.of(1.0))) {
            RenderSystem.shaderFogDensity(1.0F);
         }
      });
      this.width = var1;
   }

   @Override
   public String toString() {
      return this.name + "[" + (this.width.isPresent() ? this.width.getAsDouble() : "window_scale") + "]";
   }
}
