package sg;

import catlavan.render.MatrixStack;
import java.util.function.Consumer;

public abstract class Уы extends рИ implements Consumer {
   float field_228254_a_ = 1.0F;
   float field_228255_b_ = 1.0F;
   float field_228256_f_ = 1.0F;

   @Override
   public void render(MatrixStack var1, 5г var2, int var3, int var4, float var5, float var6, float var7, float var8) {
      super.render(var1, var2, var3, var4, this.field_228254_a_ * var5, this.field_228255_b_ * var6, this.field_228256_f_ * var7, var8);
   }

   public void func_228257_a_(float var1, float var2, float var3) {
      this.field_228254_a_ = var1;
      this.field_228255_b_ = var2;
      this.field_228256_f_ = var3;
   }
}
