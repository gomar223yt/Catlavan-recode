package sg;

import catlavan.render.MatrixStack;
import java.util.function.Consumer;

public class хХ extends З3 implements Consumer {
   ЭЩ plate;
   ЭЩ handle;
   int textureWidth = 64;
   int textureHeight = 64;

   public ЭЩ func_228293_a_() {
      return this.plate;
   }

   @Override
   public void render(MatrixStack var1, 5г var2, int var3, int var4, float var5, float var6, float var7, float var8) {
      this.plate.render(var1, var2, var3, var4, var5, var6, var7, var8);
      this.handle.render(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public ЭЩ func_228294_b_() {
      return this.handle;
   }

   public хХ() {
      super(Аж::getEntitySolid);
      this.plate = new ЭЩ(this, 0, 0);
      this.plate.addBox(-6.0F, -11.0F, -2.0F, 12.0F, 22.0F, 1.0F, 0.0F);
      this.handle = new ЭЩ(this, 26, 0);
      this.handle.addBox(-1.0F, -3.0F, -1.0F, 2.0F, 6.0F, 6.0F, 0.0F);
   }
}
