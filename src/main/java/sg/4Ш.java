package sg;

import catlavan.render.MatrixStack;
import catlavan.render.RenderSystem;
import com.google.common.collect.Lists;
import java.util.List;

public class 4Ш implements Шь {
   List locations = Lists.newArrayList();
   List sizes = Lists.newArrayList();
   List alphas = Lists.newArrayList();
   List reds = Lists.newArrayList();
   List greens = Lists.newArrayList();
   List blues = Lists.newArrayList();

   public void addAttempt(цМ var1, float var2, float var3, float var4, float var5, float var6) {
      this.locations.add(var1);
      this.sizes.add(var2);
      this.alphas.add(var6);
      this.reds.add(var3);
      this.greens.add(var4);
      this.blues.add(var5);
   }

   @Override
   public void render(MatrixStack var1, ЫК var2, double var3, double var5, double var7) {
      RenderSystem.disableDepthMask();
      RenderSystem.clearDepth();
      RenderSystem.setupDefaultBlendFunc();
      RenderSystem.enableTexture();
      Я3 var9 = Я3.getInstance();
      ЖБ var10 = var9.getBuffer();
      var10.begin(5, лМ.POSITION_COLOR);

      for (int var11 = 0; var11 < this.locations.size(); var11++) {
         цМ var12 = (цМ)this.locations.get(var11);
         Float var13 = (Float)this.sizes.get(var11);
         float var14 = var13 / 2.0F;
         Б弟.addChainedFilledBoxVertices(
            var10,
            (double)((float)var12.getX() + 0.5F - var14) - var3,
            (double)((float)var12.getY() + 0.5F - var14) - var5,
            (double)((float)var12.getZ() + 0.5F - var14) - var7,
            (double)((float)var12.getX() + 0.5F + var14) - var3,
            (double)((float)var12.getY() + 0.5F + var14) - var5,
            (double)((float)var12.getZ() + 0.5F + var14) - var7,
            (Float)this.reds.get(var11),
            (Float)this.greens.get(var11),
            (Float)this.blues.get(var11),
            (Float)this.alphas.get(var11)
         );
      }

      var9.draw();
      RenderSystem.disableScissorTest();
      RenderSystem.disablePolygonOffset();
   }
}
