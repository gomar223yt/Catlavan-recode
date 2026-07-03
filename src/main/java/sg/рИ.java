package sg;

import catlavan.render.MatrixStack;
import java.util.function.Consumer;
import java.util.function.Function;

public abstract class рИ extends Щ8 implements Consumer {
   public рИ() {
      this(Аж::getEntityCutoutNoCull);
   }

   public abstract Iterable getParts();

   @Override
   public void render(MatrixStack var1, 5г var2, int var3, int var4, float var5, float var6, float var7, float var8) {
      this.getParts().forEach(var8x -> var8x.render(var1, var2, var3, var4, var5, var6, var7, var8));
   }

   public рИ(Function var1) {
      super(var1);
   }
}
