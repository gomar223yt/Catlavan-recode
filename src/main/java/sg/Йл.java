package sg;

import catlavan.lib.optifine.Config;
import catlavan.render.EmissiveTextureManager;
import catlavan.render.RenderSystem;
import catlavan.render.TextureDataUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Йл extends Т3 implements AutoCloseable {
   до textureLocation;
   Йу resourceManager;
   Logger LOGGER;

   protected Ьн getTextureData(Йу var1) {
      return Ьн.getTextureData(var1, this.textureLocation);
   }

   @Override
   public void loadTexture(Йу var1) {
      this.resourceManager = var1;
      Ьн var2 = this.getTextureData(var1);
      var2.checkException();
      Зж var3 = var2.getMetadata();
      boolean var4;
      boolean var5;
      if (var3 != null) {
         var4 = var3.getTextureBlur();
         var5 = var3.getTextureClamp();
      } else {
         var4 = false;
         var5 = false;
      }

      Н3 var6 = var2.getNativeImage();
      if (!RenderSystem.isOnRenderOrGameThread()) {
         RenderSystem.glObjectLabel(() -> this.loadImage(var6, var4, var5));
      } else {
         this.loadImage(var6, var4, var5);
      }
   }

   public static void аЦI() {
      LOGGER = LogManager.getLogger();
   }

   public Йл(до var1) {
      this.textureLocation = var1;
   }

   private void loadImage(Н3 var1, boolean var2, boolean var3) {
      вO.prepareImage(this.getGlTextureId(), 0, var1.getWidth(), var1.getHeight());
      var1.uploadTextureSub(0, 0, 0, 0, 0, var1.getWidth(), var1.getHeight(), var2, var3, false, true);
      if (Config.isShaders()) {
         TextureDataUtil.uploadNormalSpecularTextures(this.getGlTextureId(), var1, var2, var3, this.resourceManager, this.textureLocation, this.getMultiTexID());
      }

      if (EmissiveTextureManager.isEmissiveEnabled()) {
         EmissiveTextureManager.checkEmissiveLocation(this.textureLocation, this);
      }
   }
}
