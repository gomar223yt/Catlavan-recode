package sg;

import catlavan.render.MatrixStack;
import catlavan.render.RenderSystem;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;

public class 西ъ implements Шь {
   西ж minecraft;

   @Override
   public void render(MatrixStack var1, ЫК var2, double var3, double var5, double var7) {
      Э诶 var9 = this.minecraft.world;
      RenderSystem.disableDepthMask();
      RenderSystem.clearDepth();
      RenderSystem.setupDefaultBlendFunc();
      RenderSystem.enableTexture();
      цМ var10 = new цМ(var3, var5, var7);
      LongOpenHashSet var11 = new LongOpenHashSet();

      for (цМ var13 : цМ.getAllInBoxMutable(var10.add(-10, -10, -10), var10.add(10, 10, 10))) {
         int var14 = var9.getLightFor(ЮЦ.SKY, var13);
         float var15 = (float)(15 - var14) / 15.0F * 0.5F + 0.16F;
         int var16 = УХ.hsvToRGB(var15, 0.9F, 0.9F);
         long var17 = Гд.worldToSection(var13.toLong());
         if (var11.add(var17)) {
            9в.renderText(
               var9.getChunkProvider().getLightManager().getDebugInfo(ЮЦ.SKY, Гд.from(var17)),
               (double)(Гд.extractX(var17) * 16 + 8),
               (double)(Гд.extractY(var17) * 16 + 8),
               (double)(Гд.extractZ(var17) * 16 + 8),
               16711680,
               0.3F
            );
         }

         if (var14 != 15) {
            9в.renderText(String.valueOf(var14), (double)var13.getX() + 0.5, (double)var13.getY() + 0.25, (double)var13.getZ() + 0.5, var16);
         }
      }

      RenderSystem.disableScissorTest();
      RenderSystem.disablePolygonOffset();
   }

   public 西ъ(西ж var1) {
      this.minecraft = var1;
   }
}
