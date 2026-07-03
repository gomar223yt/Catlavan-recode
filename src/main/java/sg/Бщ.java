package sg;

import catlavan.render.MatrixStack;
import catlavan.render.RenderSystem;
import com.google.common.collect.Sets;
import java.util.Set;

public class Бщ implements Шь {
   Set field_239375_a_ = Sets.newHashSet();

   private static void func_239380_c_(Гд var0) {
      float var1 = 1.0F;
      цМ var2 = var0.getCenter();
      цМ var3 = var2.add(-1.0, -1.0, -1.0);
      цМ var4 = var2.add(1.0, 1.0, 1.0);
      9в.renderBox(var3, var4, 0.2F, 1.0F, 0.2F, 0.15F);
   }

   private void func_239376_a_(double var1, double var3, double var5) {
      цМ var7 = new цМ(var1, var3, var5);
      this.field_239375_a_.forEach(var1x -> {
         if (var7.withinDistance(var1x.getCenter(), 60.0)) {
            func_239380_c_(var1x);
         }
      });
   }

   @Override
   public void render(MatrixStack var1, ЫК var2, double var3, double var5, double var7) {
      RenderSystem.disableDepthMask();
      RenderSystem.clearDepth();
      RenderSystem.setupDefaultBlendFunc();
      RenderSystem.enableTexture();
      this.func_239376_a_(var3, var5, var7);
      RenderSystem.disableScissorTest();
      RenderSystem.enableCull();
      RenderSystem.disablePolygonOffset();
   }

   Бщ() {
   }

   public void func_239379_b_(Гд var1) {
      this.field_239375_a_.remove(var1);
   }

   public void func_239378_a_(Гд var1) {
      this.field_239375_a_.add(var1);
   }

   @Override
   public void clear() {
      this.field_239375_a_.clear();
   }
}
