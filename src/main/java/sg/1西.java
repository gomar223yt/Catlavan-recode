package sg;

import catlavan.render.MatrixStack;
import catlavan.render.RenderSystem;
import java.util.Map;
import java.util.Map.Entry;

public class 1西 implements Шь {
   double field_217679_b = Double.MIN_VALUE;
   西ж client;
   бЛ field_217681_d;
   int field_217680_c = 12;

   @Override
   public void render(MatrixStack var1, ЫК var2, double var3, double var5, double var7) {
      double var9 = (double)诶У.nanoTime();
      if (var9 - this.field_217679_b > 3.0E9) {
         this.field_217679_b = var9;
         4г var11 = this.client.getIntegratedServer();
         if (var11 != null) {
            this.field_217681_d = new бЛ(this, var11, var3, var7);
         } else {
            this.field_217681_d = null;
         }
      }

      if (this.field_217681_d != null) {
         RenderSystem.clearDepth();
         RenderSystem.setupDefaultBlendFunc();
         RenderSystem.shaderFogDensity(2.0F);
         RenderSystem.enableTexture();
         RenderSystem.setLineSmooth(false);
         Map var24 = (Map)this.field_217681_d.field_217722_c.getNow((Map)null);
         double var12 = this.client.gameRenderer.getActiveRenderInfo().getProjectedView().y * 0.85;

         for (Entry var15 : this.field_217681_d.field_217721_b.entrySet()) {
            ъС var16 = (ъС)var15.getKey();
            String var17 = (String)var15.getValue();
            if (var24 != null) {
               var17 = var17 + (String)var24.get(var16);
            }

            String[] var18 = var17.split("\n");
            byte var19 = 0;

            for (String var23 : var18) {
               9в.renderText(var23, (double)((var16.x << 4) + 8), var12 + (double)var19, (double)((var16.z << 4) + 8), -1, 0.15F);
               var19 -= 2;
            }
         }

         RenderSystem.setLineSmooth(true);
         RenderSystem.disableScissorTest();
         RenderSystem.enableCull();
      }
   }

   public _西/* $VF was: 1西*/(西ж var1) {
      this.client = var1;
   }
}
