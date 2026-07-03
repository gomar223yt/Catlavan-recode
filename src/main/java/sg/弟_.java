package sg;

import catlavan.render.MatrixStack;
import java.util.function.Consumer;

public final class 弟_ extends З3 implements Consumer {
   ЭЩ signBoard = new ЭЩ(64, 32, 0, 0);
   ЭЩ signStick;

   public 弟_() {
      super(Аж::getEntityCutoutNoCull);
      this.signBoard.addBox(-12.0F, -14.0F, -1.0F, 24.0F, 12.0F, 2.0F, 0.0F);
      this.signStick = new ЭЩ(64, 32, 0, 14);
      this.signStick.addBox(-1.0F, -2.0F, -1.0F, 2.0F, 14.0F, 2.0F, 0.0F);
   }

   @Override
   public void render(MatrixStack var1, 5г var2, int var3, int var4, float var5, float var6, float var7, float var8) {
      this.signBoard.render(var1, var2, var3, var4, var5, var6, var7, var8);
      this.signStick.render(var1, var2, var3, var4, var5, var6, var7, var8);
   }
}
