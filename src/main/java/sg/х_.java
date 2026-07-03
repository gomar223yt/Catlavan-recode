package sg;

import catlavan.lib.optifine.Config;
import catlavan.render.RenderSystem;
import catlavan.render.TextureDataUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class х_ extends Т3 implements AutoCloseable {
   Н3 dynamicTextureData;
   Logger field_243504_d;

   public х_(Н3 var1) {
      this.dynamicTextureData = var1;
      if (!RenderSystem.isOnRenderThread()) {
         RenderSystem.glObjectLabel(() -> {
            вO.prepareImage(this.getGlTextureId(), this.dynamicTextureData.getWidth(), this.dynamicTextureData.getHeight());
            this.updateDynamicTexture();
            if (Config.isShaders()) {
               TextureDataUtil.allocateMultiTexForDynamicTexture(this);
            }
         });
      } else {
         вO.prepareImage(this.getGlTextureId(), this.dynamicTextureData.getWidth(), this.dynamicTextureData.getHeight());
         this.updateDynamicTexture();
         if (Config.isShaders()) {
            TextureDataUtil.allocateMultiTexForDynamicTexture(this);
         }
      }
   }

   public х_(int var1, int var2, boolean var3) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnGameThreadOrInit);
      this.dynamicTextureData = new Н3(var1, var2, var3);
      вO.prepareImage(this.getGlTextureId(), this.dynamicTextureData.getWidth(), this.dynamicTextureData.getHeight());
      if (Config.isShaders()) {
         TextureDataUtil.allocateMultiTexForDynamicTexture(this);
      }
   }

   public void setTextureData(Н3 var1) {
      if (this.dynamicTextureData != null) {
         this.dynamicTextureData.close();
      }

      this.dynamicTextureData = var1;
   }

   public void updateDynamicTexture() {
      if (this.dynamicTextureData != null) {
         this.bindTexture();
         this.dynamicTextureData.uploadTextureSub(0, 0, 0, false);
      } else {
         field_243504_d.warn("Trying to upload disposed texture {}", this.getGlTextureId());
      }
   }

   @Override
   public void close() {
      if (this.dynamicTextureData != null) {
         this.dynamicTextureData.close();
         this.deleteGlTexture();
         this.dynamicTextureData = null;
      }
   }

   public Н3 getTextureData() {
      return this.dynamicTextureData;
   }

   public static void хЦ() {
      field_243504_d = LogManager.getLogger();
   }

   @Override
   public void loadTexture(Йу var1) {
   }
}
