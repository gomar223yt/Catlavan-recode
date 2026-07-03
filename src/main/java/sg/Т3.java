package sg;

import catlavan.lib.optifine.Config;
import catlavan.render.GlStateManager;
import catlavan.render.RenderSystem;
import catlavan.render.TextureDataUtil;
import java.util.concurrent.Executor;

public abstract class Т3 implements AutoCloseable {
   int glTextureId = -1;
   boolean blurMipmapSet;
   boolean blur;
   boolean mipmap;
   boolean lastBlur;
   boolean lastMipmap;

   public void bindTexture() {
      if (!RenderSystem.isOnRenderOrGameThread()) {
         RenderSystem.glObjectLabel(() -> GlStateManager.setActiveTexture(this.getGlTextureId()));
      } else {
         GlStateManager.setActiveTexture(this.getGlTextureId());
      }
   }

   public void deleteGlTexture() {
      if (!RenderSystem.isOnRenderThread()) {
         RenderSystem.glObjectLabel(() -> {
            TextureDataUtil.releaseMultiTexById(this, this.glTextureId);
            this.blurMipmapSet = false;
            if (this.glTextureId != -1) {
               вO.releaseTextureId(this.glTextureId);
               this.glTextureId = -1;
            }
         });
      } else if (this.glTextureId != -1) {
         TextureDataUtil.releaseMultiTexById(this, this.glTextureId);
         this.blurMipmapSet = false;
         вO.releaseTextureId(this.glTextureId);
         this.glTextureId = -1;
      }
   }

   public void loadTexture(цЩ var1, Йу var2, до var3, Executor var4) {
      var1.loadTexture(var3, this);
   }

   public void setBlurMipmapDirect(boolean var1, boolean var2) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      if (!this.blurMipmapSet || this.blur != var1 || this.mipmap != var2) {
         this.blurMipmapSet = true;
         this.blur = var1;
         this.mipmap = var2;
         int var3;
         short var4;
         if (var1) {
            var3 = var2 ? 9987 : 9729;
            var4 = 9729;
         } else {
            int var5 = Config.getMipmapFilter();
            var3 = var2 ? var5 : 9728;
            var4 = 9728;
         }

         GlStateManager.setActiveTexture(this.getGlTextureId());
         GlStateManager.texParameteri(3553, 10241, var3);
         GlStateManager.texParameteri(3553, 10240, var4);
      }
   }

   @Override
   public void close() {
   }

   public int getGlTextureId() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      if (this.glTextureId == -1) {
         this.glTextureId = вO.generateTextureId();
      }

      return this.glTextureId;
   }

   public abstract void loadTexture(Йу var1);

   public void restoreLastBlurMipmap() {
      this.setBlurMipmapDirect(this.lastBlur, this.lastMipmap);
   }

   public А4 getMultiTexID() {
      return TextureDataUtil.getOrCreateMultiTexEntry(this);
   }

   public void setBlurMipmap(boolean var1, boolean var2) {
      this.lastBlur = this.blur;
      this.lastMipmap = this.mipmap;
      this.setBlurMipmapDirect(var1, var2);
   }
}
