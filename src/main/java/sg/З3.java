package sg;

import catlavan.render.EmissiveTextureManager;
import catlavan.render.MatrixStack;
import java.util.function.Consumer;
import java.util.function.Function;

public abstract class З3 implements Consumer {
   Function renderType;
   int textureWidth = 64;
   int textureHeight = 32;

   public abstract void render(MatrixStack var1, 5г var2, int var3, int var4, float var5, float var6, float var7, float var8);

   public final Аж getRenderType(до var1) {
      Аж var2 = (Аж)this.renderType.apply(var1);
      if (EmissiveTextureManager.isRenderingEmissivePass() && var2.isEntitySolid()) {
         var2 = Аж.getEntityCutout(var1);
      }

      return var2;
   }

   public void accept(ЭЩ var1) {
   }

   public З3(Function var1) {
      this.renderType = var1;
   }
}
