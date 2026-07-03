package sg;

import catlavan.lib.optifine.Config;
import catlavan.render.MatrixStack;
import catlavan.render.RenderSystem;
import catlavan.render.ShadersRender;

public class ТТ implements Шь {
   西ж minecraft;

   public ТТ(西ж var1) {
      this.minecraft = var1;
   }

   @Override
   public void render(MatrixStack var1, ЫК var2, double var3, double var5, double var7) {
      if (!ShadersRender.isGbuffersPass) {
         if (Config.isShaders()) {
            ShadersRender.method7636();
         }

         RenderSystem.enableScissor();
         RenderSystem.framebufferTextureTarget(7425);
         RenderSystem.clearBuffer();
         RenderSystem.finishInitialization();
         ЪЮ var9 = this.minecraft.gameRenderer.getActiveRenderInfo().getRenderViewEntity();
         Я3 var10 = Я3.getInstance();
         ЖБ var11 = var10.getBuffer();
         double var12 = 0.0 - var5;
         double var14 = 256.0 - var5;
         RenderSystem.enableTexture();
         RenderSystem.enableCull();
         double var16 = (double)(var9.chunkCoordX << 4) - var3;
         double var18 = (double)(var9.chunkCoordZ << 4) - var7;
         RenderSystem.shaderFogDensity(1.0F);
         var11.begin(3, лМ.POSITION_COLOR);

         for (byte var20 = -16; var20 <= 32; var20 += 16) {
            for (byte var21 = -16; var21 <= 32; var21 += 16) {
               var11.pos(var16 + (double)var20, var12, var18 + (double)var21).Х(1.0F, 0.0F, 0.0F, 0.0F).endVertex();
               var11.pos(var16 + (double)var20, var12, var18 + (double)var21).Х(1.0F, 0.0F, 0.0F, 0.5F).endVertex();
               var11.pos(var16 + (double)var20, var14, var18 + (double)var21).Х(1.0F, 0.0F, 0.0F, 0.5F).endVertex();
               var11.pos(var16 + (double)var20, var14, var18 + (double)var21).Х(1.0F, 0.0F, 0.0F, 0.0F).endVertex();
            }
         }

         for (byte var23 = 2; var23 < 16; var23 += 2) {
            var11.pos(var16 + (double)var23, var12, var18).Х(1.0F, 1.0F, 0.0F, 0.0F).endVertex();
            var11.pos(var16 + (double)var23, var12, var18).Х(1.0F, 1.0F, 0.0F, 1.0F).endVertex();
            var11.pos(var16 + (double)var23, var14, var18).Х(1.0F, 1.0F, 0.0F, 1.0F).endVertex();
            var11.pos(var16 + (double)var23, var14, var18).Х(1.0F, 1.0F, 0.0F, 0.0F).endVertex();
            var11.pos(var16 + (double)var23, var12, var18 + 16.0).Х(1.0F, 1.0F, 0.0F, 0.0F).endVertex();
            var11.pos(var16 + (double)var23, var12, var18 + 16.0).Х(1.0F, 1.0F, 0.0F, 1.0F).endVertex();
            var11.pos(var16 + (double)var23, var14, var18 + 16.0).Х(1.0F, 1.0F, 0.0F, 1.0F).endVertex();
            var11.pos(var16 + (double)var23, var14, var18 + 16.0).Х(1.0F, 1.0F, 0.0F, 0.0F).endVertex();
         }

         for (byte var24 = 2; var24 < 16; var24 += 2) {
            var11.pos(var16, var12, var18 + (double)var24).Х(1.0F, 1.0F, 0.0F, 0.0F).endVertex();
            var11.pos(var16, var12, var18 + (double)var24).Х(1.0F, 1.0F, 0.0F, 1.0F).endVertex();
            var11.pos(var16, var14, var18 + (double)var24).Х(1.0F, 1.0F, 0.0F, 1.0F).endVertex();
            var11.pos(var16, var14, var18 + (double)var24).Х(1.0F, 1.0F, 0.0F, 0.0F).endVertex();
            var11.pos(var16 + 16.0, var12, var18 + (double)var24).Х(1.0F, 1.0F, 0.0F, 0.0F).endVertex();
            var11.pos(var16 + 16.0, var12, var18 + (double)var24).Х(1.0F, 1.0F, 0.0F, 1.0F).endVertex();
            var11.pos(var16 + 16.0, var14, var18 + (double)var24).Х(1.0F, 1.0F, 0.0F, 1.0F).endVertex();
            var11.pos(var16 + 16.0, var14, var18 + (double)var24).Х(1.0F, 1.0F, 0.0F, 0.0F).endVertex();
         }

         for (byte var25 = 0; var25 <= 256; var25 += 2) {
            double var28 = (double)var25 - var5;
            var11.pos(var16, var28, var18).Х(1.0F, 1.0F, 0.0F, 0.0F).endVertex();
            var11.pos(var16, var28, var18).Х(1.0F, 1.0F, 0.0F, 1.0F).endVertex();
            var11.pos(var16, var28, var18 + 16.0).Х(1.0F, 1.0F, 0.0F, 1.0F).endVertex();
            var11.pos(var16 + 16.0, var28, var18 + 16.0).Х(1.0F, 1.0F, 0.0F, 1.0F).endVertex();
            var11.pos(var16 + 16.0, var28, var18).Х(1.0F, 1.0F, 0.0F, 1.0F).endVertex();
            var11.pos(var16, var28, var18).Х(1.0F, 1.0F, 0.0F, 1.0F).endVertex();
            var11.pos(var16, var28, var18).Х(1.0F, 1.0F, 0.0F, 0.0F).endVertex();
         }

         var10.draw();
         RenderSystem.shaderFogDensity(2.0F);
         var11.begin(3, лМ.POSITION_COLOR);

         for (byte var26 = 0; var26 <= 16; var26 += 16) {
            for (byte var29 = 0; var29 <= 16; var29 += 16) {
               var11.pos(var16 + (double)var26, var12, var18 + (double)var29).Х(0.25F, 0.25F, 1.0F, 0.0F).endVertex();
               var11.pos(var16 + (double)var26, var12, var18 + (double)var29).Х(0.25F, 0.25F, 1.0F, 1.0F).endVertex();
               var11.pos(var16 + (double)var26, var14, var18 + (double)var29).Х(0.25F, 0.25F, 1.0F, 1.0F).endVertex();
               var11.pos(var16 + (double)var26, var14, var18 + (double)var29).Х(0.25F, 0.25F, 1.0F, 0.0F).endVertex();
            }
         }

         for (byte var27 = 0; var27 <= 256; var27 += 16) {
            double var30 = (double)var27 - var5;
            var11.pos(var16, var30, var18).Х(0.25F, 0.25F, 1.0F, 0.0F).endVertex();
            var11.pos(var16, var30, var18).Х(0.25F, 0.25F, 1.0F, 1.0F).endVertex();
            var11.pos(var16, var30, var18 + 16.0).Х(0.25F, 0.25F, 1.0F, 1.0F).endVertex();
            var11.pos(var16 + 16.0, var30, var18 + 16.0).Х(0.25F, 0.25F, 1.0F, 1.0F).endVertex();
            var11.pos(var16 + 16.0, var30, var18).Х(0.25F, 0.25F, 1.0F, 1.0F).endVertex();
            var11.pos(var16, var30, var18).Х(0.25F, 0.25F, 1.0F, 1.0F).endVertex();
            var11.pos(var16, var30, var18).Х(0.25F, 0.25F, 1.0F, 0.0F).endVertex();
         }

         var10.draw();
         RenderSystem.shaderFogDensity(1.0F);
         RenderSystem.clearDepth();
         RenderSystem.disableScissorTest();
         RenderSystem.framebufferTextureTarget(7424);
         if (Config.isShaders()) {
            ShadersRender.beginEntities();
         }
      }
   }
}
