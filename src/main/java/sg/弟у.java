package sg;

import catlavan.render.MatrixStack;
import com.google.common.collect.Lists;
import java.util.Collection;

public class 弟у implements Шь {
   西ж client;
   Collection field_222909_b = Lists.newArrayList();

   private П诶 func_222904_c() {
      return this.client.gameRenderer.getActiveRenderInfo();
   }

   private static void func_222903_a(цМ var0) {
      9в.renderBox(var0.add(-0.5, -0.5, -0.5), var0.add(1.5, 1.5, 1.5), 1.0F, 0.0F, 0.0F, 0.15F);
      int var1 = -65536;
      func_222905_a("Raid center", var0, -65536);
   }

   @Override
   public void render(MatrixStack var1, ЫК var2, double var3, double var5, double var7) {
      цМ var9 = this.func_222904_c().getBlockPos();

      for (цМ var11 : this.field_222909_b) {
         if (var9.withinDistance(var11, 160.0)) {
            func_222903_a(var11);
         }
      }
   }

   public 弟у(西ж var1) {
      this.client = var1;
   }

   private static void func_222905_a(String var0, цМ var1, int var2) {
      double var3 = (double)var1.getX() + 0.5;
      double var5 = (double)var1.getY() + 1.3;
      double var7 = (double)var1.getZ() + 0.5;
      9в.renderText(var0, var3, var5, var7, var2, 0.04F, true, 0.0F, true);
   }

   public void func_222906_a(Collection var1) {
      this.field_222909_b = var1;
   }
}
