package sg;

import catlavan.render.RenderSystem;
import java.util.Optional;

public class ЯФ extends В诶 implements AutoCloseable {
   Optional texture;
   boolean blur;
   String name;
   boolean mipmap;

   @Override
   public int hashCode() {
      return this.texture.hashCode();
   }

   public boolean isBlur() {
      return this.blur;
   }

   @Override
   public String toString() {
      return this.name + "[" + this.texture + "(blur=" + this.blur + ", mipmap=" + this.mipmap + ")]";
   }

   public boolean isMipmap() {
      return this.mipmap;
   }

   public ЯФ(до var1, boolean var2, boolean var3) {
      super("texture", () -> {
         RenderSystem.disableScissorTest();
         цЩ var3x = 西ж.getInstance().getTextureManager();
         var3x.bindTexture(var1);
         var3x.getBoundTexture().setBlurMipmapDirect(var2, var3);
      }, () -> {
      });
      this.texture = Optional.of(var1);
      this.blur = var2;
      this.mipmap = var3;
   }

   protected Optional texture() {
      return this.texture;
   }

   public ЯФ() {
      super("texture", () -> RenderSystem.enableTexture(), () -> RenderSystem.disableScissorTest());
      this.texture = Optional.empty();
      this.blur = false;
      this.mipmap = false;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         ЯФ var2 = (ЯФ)var1;
         return this.texture.equals(var2.texture) && this.blur == var2.blur && this.mipmap == var2.mipmap;
      } else {
         return false;
      }
   }
}
