package sg;

import catlavan.render.MatrixStack;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class бl implements Шь {
   double lastUpdate = Double.MIN_VALUE;
   西ж minecraft;
   List collisionData = Collections.emptyList();

   @Override
   public void render(MatrixStack var1, ЫК var2, double var3, double var5, double var7) {
      double var9 = (double)诶У.nanoTime();
      if (var9 - this.lastUpdate > 1.0E8) {
         this.lastUpdate = var9;
         ЪЮ var11 = this.minecraft.gameRenderer.getActiveRenderInfo().getRenderViewEntity();
         this.collisionData = var11.world.func_234867_d_(var11, var11.getBoundingBox().grow(6.0), var0 -> true).collect(Collectors.toList());
      }

      5г var14 = var2.getBuffer(Аж.getLines());

      for (9Ы var13 : this.collisionData) {
         Б弟.drawVoxelShapeParts(var1, var14, var13, -var3, -var5, -var7, 1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   public бl(西ж var1) {
      this.minecraft = var1;
   }
}
