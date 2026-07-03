package sg;

import catlavan.render.MatrixStack;
import catlavan.render.RenderSystem;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class Йя implements Шь {
   Map subCaves = Maps.newHashMap();
   Map sizes = Maps.newHashMap();
   List caves = Lists.newArrayList();

   public void addCave(цМ var1, List var2, List var3) {
      for (int var4 = 0; var4 < var2.size(); var4++) {
         this.subCaves.put((цМ)var2.get(var4), var1);
         this.sizes.put((цМ)var2.get(var4), (Float)var3.get(var4));
      }

      this.caves.add(var1);
   }

   @Override
   public void render(MatrixStack var1, ЫК var2, double var3, double var5, double var7) {
      RenderSystem.disableDepthMask();
      RenderSystem.clearDepth();
      RenderSystem.setupDefaultBlendFunc();
      RenderSystem.enableTexture();
      цМ var9 = new цМ(var3, 0.0, var7);
      Я3 var10 = Я3.getInstance();
      ЖБ var11 = var10.getBuffer();
      var11.begin(5, лМ.POSITION_COLOR);

      for (Entry var13 : this.subCaves.entrySet()) {
         цМ var14 = (цМ)var13.getKey();
         цМ var15 = (цМ)var13.getValue();
         float var16 = (float)(var15.getX() * 128 % 256) / 256.0F;
         float var17 = (float)(var15.getY() * 128 % 256) / 256.0F;
         float var18 = (float)(var15.getZ() * 128 % 256) / 256.0F;
         float var19 = (Float)this.sizes.get(var14);
         if (var9.withinDistance(var14, 160.0)) {
            Б弟.addChainedFilledBoxVertices(
               var11,
               (double)((float)var14.getX() + 0.5F) - var3 - (double)var19,
               (double)((float)var14.getY() + 0.5F) - var5 - (double)var19,
               (double)((float)var14.getZ() + 0.5F) - var7 - (double)var19,
               (double)((float)var14.getX() + 0.5F) - var3 + (double)var19,
               (double)((float)var14.getY() + 0.5F) - var5 + (double)var19,
               (double)((float)var14.getZ() + 0.5F) - var7 + (double)var19,
               var16,
               var17,
               var18,
               0.5F
            );
         }
      }

      for (цМ var21 : this.caves) {
         if (var9.withinDistance(var21, 160.0)) {
            Б弟.addChainedFilledBoxVertices(
               var11,
               (double)var21.getX() - var3,
               (double)var21.getY() - var5,
               (double)var21.getZ() - var7,
               (double)((float)var21.getX() + 1.0F) - var3,
               (double)((float)var21.getY() + 1.0F) - var5,
               (double)((float)var21.getZ() + 1.0F) - var7,
               1.0F,
               1.0F,
               1.0F,
               1.0F
            );
         }
      }

      var10.draw();
      RenderSystem.enableScissor();
      RenderSystem.disableScissorTest();
      RenderSystem.disablePolygonOffset();
   }
}
