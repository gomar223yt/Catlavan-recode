package sg;

import catlavan.render.MatrixStack;
import java.util.function.Consumer;

public abstract class Я1 extends 西ы implements Consumer {
   float redTint = 1.0F;
   float greenTint = 1.0F;
   float blueTint = 1.0F;

   @Override
   public void render(MatrixStack var1, 5г var2, int var3, int var4, float var5, float var6, float var7, float var8) {
      super.render(var1, var2, var3, var4, this.redTint * var5, this.greenTint * var6, this.blueTint * var7, var8);
   }

   public void setTint(float var1, float var2, float var3) {
      this.redTint = var1;
      this.greenTint = var2;
      this.blueTint = var3;
   }
}
