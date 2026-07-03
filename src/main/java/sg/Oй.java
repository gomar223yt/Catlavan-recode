package sg;

import catlavan.lib.optifine.Config;
import catlavan.network.HttpClient;
import catlavan.network.HttpRequestDescriptor;
import catlavan.network.HttpRequestImpl;
import catlavan.render.RenderSystem;
import catlavan.social.CapeApplyRunnable;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.net.Proxy.Type;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Oй extends Йл implements AutoCloseable {
   boolean uploadPending;
   Runnable processTask;
   boolean textureUploaded;
   static Logger LOGGER;
   до textureLocation;
   boolean pipeline;
   String imageUrl;
   File cacheFile;
   Boolean imageFound = null;
   boolean legacySkin;
   CompletableFuture future;

   private void loadingFinished() {
      if (!this.uploadPending && this.processTask instanceof CapeApplyRunnable) {
         CapeApplyRunnable var1 = (CapeApplyRunnable)this.processTask;
         var1.clear();
      }
   }

   private void setImage(Н3 var1) {
      if (this.processTask instanceof CapeApplyRunnable) {
         CapeApplyRunnable var2 = (CapeApplyRunnable)this.processTask;
         var1 = var2.parseElytraFlag(var1);
         var2.apply();
      }

      this.setImageImpl(var1);
   }

   private static void setAreaTransparent(Н3 var0, int var1, int var2, int var3, int var4) {
      for (int var5 = var1; var5 < var3; var5++) {
         for (int var6 = var2; var6 < var4; var6++) {
            int var7 = var0.getPixelRGBA(var5, var6);
            if ((var7 >> 24 & 0xFF) < 128) {
               return;
            }
         }
      }

      for (int var8 = var1; var8 < var3; var8++) {
         for (int var9 = var2; var9 < var4; var9++) {
            var0.setPixelRGBA(var8, var9, var0.getPixelRGBA(var8, var9) & 16777215);
         }
      }
   }

   private boolean shouldPipeline() {
      if (!this.pipeline) {
         return false;
      } else {
         Proxy var1 = 西ж.getInstance().getProxy();
         return var1.type() != Type.DIRECT && var1.type() != Type.SOCKS ? false : this.imageUrl.startsWith("http://");
      }
   }

   private static Н3 processLegacySkin(Н3 var0) {
      boolean var1 = var0.getHeight() == 32;
      if (var1) {
         Н3 var2 = new Н3(64, 64, true);
         var2.copyImageData(var0);
         var0.close();
         var0 = var2;
         var2.fillAreaRGBA(0, 32, 64, 32, 0);
         var2.copyAreaRGBA(4, 16, 16, 32, 4, 4, true, false);
         var2.copyAreaRGBA(8, 16, 16, 32, 4, 4, true, false);
         var2.copyAreaRGBA(0, 20, 24, 32, 4, 12, true, false);
         var2.copyAreaRGBA(4, 20, 16, 32, 4, 12, true, false);
         var2.copyAreaRGBA(8, 20, 8, 32, 4, 12, true, false);
         var2.copyAreaRGBA(12, 20, 16, 32, 4, 12, true, false);
         var2.copyAreaRGBA(44, 16, -8, 32, 4, 4, true, false);
         var2.copyAreaRGBA(48, 16, -8, 32, 4, 4, true, false);
         var2.copyAreaRGBA(40, 20, 0, 32, 4, 12, true, false);
         var2.copyAreaRGBA(44, 20, -8, 32, 4, 12, true, false);
         var2.copyAreaRGBA(48, 20, -16, 32, 4, 12, true, false);
         var2.copyAreaRGBA(52, 20, -8, 32, 4, 12, true, false);
      }

      setAreaOpaque(var0, 0, 0, 32, 16);
      if (var1) {
         setAreaTransparent(var0, 32, 0, 64, 32);
      }

      setAreaOpaque(var0, 0, 16, 64, 32);
      setAreaOpaque(var0, 16, 48, 48, 64);
      return var0;
   }

   private void upload(Н3 var1) {
      вO.prepareImage(this.getGlTextureId(), var1.getWidth(), var1.getHeight());
      var1.uploadTextureSub(0, 0, 0, true);
      this.imageFound = var1 != null;
   }

   public Runnable getProcessTask() {
      return this.processTask;
   }

   private void loadPipelined() {
      HttpRequestImpl var1 = HttpClient.buildGetRequest(this.imageUrl, 西ж.getInstance().getProxy());
      HttpRequestDescriptor var2 = HttpClient.executeRequest(var1);
      if (var2.getVersion() / 100 != 2) {
         this.loadingFinished();
      } else {
         byte[] var3 = var2.getBody();
         ByteArrayInputStream var4 = new ByteArrayInputStream(var3);
         Н3 var5;
         if (this.cacheFile != null) {
            FileUtils.copyInputStreamToFile(var4, this.cacheFile);
            var5 = Н3.read(new FileInputStream(this.cacheFile));
         } else {
            var5 = Н3.read(var4);
         }

         this.setImage(var5);
         this.uploadPending = true;
         this.loadingFinished();
      }
   }

   private Executor getExecutor() {
      return (Executor)(this.imageUrl.startsWith("http://s.optifine.net") ? 诶У.getCapeExecutor() : 诶У.getServerExecutor());
   }

   private void setImageImpl(Н3 var1) {
      if (this.processTask != null) {
         this.processTask.run();
      }

      西ж.getInstance().execute(() -> {
         this.textureUploaded = true;
         if (!RenderSystem.isOnRenderThread()) {
            RenderSystem.glObjectLabel(() -> this.upload(var1));
         } else {
            this.upload(var1);
         }
      });
   }

   public Oй(File var1, String var2, до var3, boolean var4, Runnable var5) {
      super(var3);
      this.pipeline = false;
      this.uploadPending = false;
      this.cacheFile = var1;
      this.imageUrl = var2;
      this.legacySkin = var4;
      this.processTask = var5;
   }

   public static void т西() {
      LOGGER = LogManager.getLogger();
   }

   private Н3 loadTexture(InputStream var1) {
      Н3 var2 = null;
      var2 = Н3.read(var1);
      if (this.legacySkin) {
         var2 = processLegacySkin(var2);
      }

      return var2;
   }

   private static void setAreaOpaque(Н3 var0, int var1, int var2, int var3, int var4) {
      for (int var5 = var1; var5 < var3; var5++) {
         for (int var6 = var2; var6 < var4; var6++) {
            var0.setPixelRGBA(var5, var6, var0.getPixelRGBA(var5, var6) | 0xFF000000);
         }
      }
   }

   @Override
   public void loadTexture(Йу var1) {
      西ж.getInstance().execute(() -> {
         if (!this.textureUploaded) {
            super.loadTexture(var1);
            this.textureUploaded = true;
         }
      });
      if (this.future == null) {
         Н3 var2;
         if (this.cacheFile != null && this.cacheFile.isFile()) {
            LOGGER.debug("Loading http texture from local cache ({})", this.cacheFile);
            FileInputStream var3 = new FileInputStream(this.cacheFile);
            var2 = this.loadTexture(var3);
         } else {
            var2 = null;
         }

         if (var2 != null) {
            this.setImage(var2);
            this.loadingFinished();
         } else {
            this.future = CompletableFuture.runAsync(() -> {
               HttpURLConnection var1x = null;
               LOGGER.debug("Downloading http texture from {} to {}", this.imageUrl, this.cacheFile);
               if (this.shouldPipeline()) {
                  this.loadPipelined();
               } else {
                  var1x = (HttpURLConnection)new URL(this.imageUrl).openConnection(西ж.getInstance().getProxy());
                  var1x.setDoInput(true);
                  var1x.setDoOutput(false);
                  var1x.connect();
                  if (var1x.getResponseCode() / 100 != 2) {
                     if (var1x.getErrorStream() != null) {
                        Config.readInputStream(var1x.getErrorStream());
                     }

                     if (var1x != null) {
                        var1x.disconnect();
                     }

                     this.loadingFinished();
                     return;
                  }

                  Object var2x;
                  if (this.cacheFile != null) {
                     FileUtils.copyInputStreamToFile(var1x.getInputStream(), this.cacheFile);
                     var2x = new FileInputStream(this.cacheFile);
                  } else {
                     var2x = var1x.getInputStream();
                  }

                  西ж.getInstance().execute(() -> {
                     Н3 var2xx = this.loadTexture(var2x);
                     if (var2xx != null) {
                        this.setImage(var2xx);
                        this.loadingFinished();
                     }
                  });
                  this.uploadPending = true;
                  if (var1x != null) {
                     var1x.disconnect();
                  }

                  this.loadingFinished();
               }
            }, this.getExecutor());
         }
      }
   }
}
