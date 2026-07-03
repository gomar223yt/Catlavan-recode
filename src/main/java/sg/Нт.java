package sg;

import catlavan.render.MatrixStack;
import catlavan.render.RenderSystem;
import com.google.common.collect.Maps;
import java.util.Map;

public class Нт implements Шь {
   Map field_229020_a_ = Maps.newHashMap();

   public void func_229022_a_(цМ var1, int var2, String var3, int var4) {
      this.field_229020_a_.put(var1, new ЕН(var2, var3, 诶У.milliTime() + (long)var4));
   }

   @Override
   public void render(MatrixStack var1, ЫК var2, double var3, double var5, double var7) {
      long var9 = 诶У.milliTime();
      this.field_229020_a_.entrySet().removeIf(var2x -> var9 > ((ЕН)var2x.getValue()).field_229026_c_);
      this.field_229020_a_.forEach(this::func_229023_a_);
   }

   private void func_229023_a_(цМ var1, ЕН var2) {
      RenderSystem.disableDepthMask();
      RenderSystem.clearDepth();
      RenderSystem.blendFuncSeparateEnum4(2э.SRC_ALPHA, йУ.ONE_MINUS_SRC_ALPHA, 2э.ONE, йУ.ZERO);
      RenderSystem.clearColor(0.0F, 1.0F, 0.0F, 0.75F);
      RenderSystem.enableTexture();
      9в.renderBox(var1, 0.02F, var2.func_229027_a_(), var2.func_229028_b_(), var2.func_229029_c_(), var2.func_229030_d_());
      if (!var2.field_229025_b_.isEmpty()) {
         double var3 = (double)var1.getX() + 0.5;
         double var5 = (double)var1.getY() + 1.2;
         double var7 = (double)var1.getZ() + 0.5;
         9в.renderText(var2.field_229025_b_, var3, var5, var7, -1, 0.01F, true, 0.0F, true);
      }

      RenderSystem.disableScissorTest();
      RenderSystem.enableCull();
      RenderSystem.disablePolygonOffset();
   }

   @Override
   public void clear() {
      this.field_229020_a_.clear();
   }
}
