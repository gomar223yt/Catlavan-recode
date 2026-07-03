package sg;

import catlavan.render.MatrixStack;
import catlavan.render.RenderSystem;
import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;

public class OЦ implements Шь {
   西ж client;
   Map field_217685_b = Maps.newHashMap();

   @Override
   public void render(MatrixStack var1, ЫК var2, double var3, double var5, double var7) {
      П诶 var9 = this.client.gameRenderer.getActiveRenderInfo();
      RenderSystem.disableDepthMask();
      RenderSystem.clearDepth();
      RenderSystem.setupDefaultBlendFunc();
      RenderSystem.enableTexture();
      цМ var10 = new цМ(var9.getProjectedView().x, 0.0, var9.getProjectedView().z);
      this.field_217685_b.forEach((var1x, var2x) -> {
         for (int var3x = 0; var3x < var2x.size(); var3x++) {
            ШЮ var4 = (ШЮ)var2x.get(var3x);
            if (var10.withinDistance(var4.field_217723_a, 160.0)) {
               double var5x = (double)var4.field_217723_a.getX() + 0.5;
               double var7x = (double)var4.field_217723_a.getY() + 2.0 + (double)var3x * 0.25;
               double var9x = (double)var4.field_217723_a.getZ() + 0.5;
               int var11 = var4.field_217726_d ? -16711936 : -3355444;
               9в.renderText(var4.field_217725_c, var5x, var7x, var9x, var11);
            }
         }
      });
      RenderSystem.enableScissor();
      RenderSystem.disableScissorTest();
      RenderSystem.disablePolygonOffset();
   }

   public OЦ(西ж var1) {
      this.client = var1;
   }

   public void func_217682_a(int var1, List var2) {
      this.field_217685_b.put(var1, var2);
   }

   @Override
   public void clear() {
      this.field_217685_b.clear();
   }
}
