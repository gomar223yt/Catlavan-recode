package sg;

import catlavan.render.RenderSystem;
import catlavan.render.ShadersRender;

public class Ощ implements AutoCloseable {
   х_ texture = new х_(16, 16, false);
   int NO_OVERLAY;

   public void setupOverlayColor() {
      if (!ShadersRender.isShadowActive()) {
         RenderSystem.bindTextureSupplier(this.texture::getGlTextureId, 16);
      }
   }

   public Ощ() {
      Н3 var1 = this.texture.getTextureData();

      for (int var2 = 0; var2 < 16; var2++) {
         for (int var3 = 0; var3 < 16; var3++) {
            if (var2 < 8) {
               var1.setPixelRGBA(var3, var2, -1308622593);
            } else {
               int var4 = (int)((1.0F - (float)var3 / 15.0F * 0.75F) * 255.0F);
               var1.setPixelRGBA(var3, var2, var4 << 24 | 16777215);
            }
         }
      }

      RenderSystem.bindTexture(33985);
      this.texture.bindTexture();
      RenderSystem.bindFramebuffer(5890);
      RenderSystem.enableDepthTest();
      float var5 = 0.06666667F;
      RenderSystem.scale3f(0.06666667F, 0.06666667F, 0.06666667F);
      RenderSystem.bindFramebuffer(5888);
      this.texture.bindTexture();
      var1.uploadTextureSub(0, 0, 0, 0, 0, var1.getWidth(), var1.getHeight(), false, true, false, false);
      RenderSystem.bindTexture(33984);
   }

   public static int getU(float var0) {
      return (int)(var0 * 15.0F);
   }

   public static int getV(boolean var0) {
      return var0 ? 3 : 10;
   }

   public static int getPackedUV(float var0, boolean var1) {
      return getPackedUV(getU(var0), getV(var1));
   }

   public void teardownOverlayColor() {
      if (!ShadersRender.isShadowActive()) {
         RenderSystem.method7561();
      }
   }

   @Override
   public void close() {
      this.texture.close();
   }

   public static int getPackedUV(int var0, int var1) {
      return var0 | var1 << 16;
   }

   public static void Хщ() {
      NO_OVERLAY = getPackedUV(0, 10);
   }
}
