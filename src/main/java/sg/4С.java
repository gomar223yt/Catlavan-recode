package sg;

import catlavan.render.MatrixStack;
import catlavan.render.RenderSystem;

public class 4С implements Шь {
   西ж minecraft;

   public _С/* $VF was: 4С*/(西ж var1) {
      this.minecraft = var1;
   }

   @Override
   public void render(MatrixStack var1, ЫК var2, double var3, double var5, double var7) {
      цМ var9 = this.minecraft.player.getPosition();
      Вг var10 = this.minecraft.player.world;
      RenderSystem.clearDepth();
      RenderSystem.setupDefaultBlendFunc();
      RenderSystem.clearColor(0.0F, 1.0F, 0.0F, 0.75F);
      RenderSystem.enableTexture();
      RenderSystem.shaderFogDensity(6.0F);

      for (цМ var12 : цМ.getAllInBoxMutable(var9.add(-10, -10, -10), var9.add(10, 10, 10))) {
         Сй var13 = var10.getFluidState(var12);
         if (var13.isTagged(оI.WATER)) {
            double var14 = (double)((float)var12.getY() + var13.getActualHeight(var10, var12));
            9в.renderBox(
               new эл(
                     (double)((float)var12.getX() + 0.01F),
                     (double)((float)var12.getY() + 0.01F),
                     (double)((float)var12.getZ() + 0.01F),
                     (double)((float)var12.getX() + 0.99F),
                     var14,
                     (double)((float)var12.getZ() + 0.99F)
                  )
                  .offset(-var3, -var5, -var7),
               1.0F,
               1.0F,
               1.0F,
               0.2F
            );
         }
      }

      for (цМ var17 : цМ.getAllInBoxMutable(var9.add(-10, -10, -10), var9.add(10, 10, 10))) {
         Сй var18 = var10.getFluidState(var17);
         if (var18.isTagged(оI.WATER)) {
            9в.renderText(
               String.valueOf(var18.getLevel()),
               (double)var17.getX() + 0.5,
               (double)((float)var17.getY() + var18.getActualHeight(var10, var17)),
               (double)var17.getZ() + 0.5,
               -16777216
            );
         }
      }

      RenderSystem.disableScissorTest();
      RenderSystem.enableCull();
   }
}
