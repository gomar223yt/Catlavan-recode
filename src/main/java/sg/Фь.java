package sg;

import catlavan.render.GlStateManager;
import catlavan.render.RenderSystem;
import com.mojang.datafixers.util.Pair;
import java.nio.ByteBuffer;
import java.util.concurrent.CompletableFuture;

public class Фь implements AutoCloseable {
   int drawModeCustom;
   Iх vboRegion;
   йГ vboRange;
   3С multiTextureData;
   int glBufferId;
   К衣 vertexFormat;
   int count;

   public static void unbindBuffer() {
      GlStateManager.method1865(34962, 0);
   }

   private void uploadRaw(ЖБ var1) {
      Pair var2 = var1.getNextBuffer();
      this.drawModeCustom = 0;
      гМ var3 = (гМ)var2.getFirst();
      if (var3.getDrawMode() != 7) {
         this.drawModeCustom = var3.getDrawMode();
      }

      if (this.vboRegion != null) {
         ByteBuffer var4 = (ByteBuffer)var2.getSecond();
         this.vboRegion.В(var4, this.vboRange);
      } else {
         this.multiTextureData = var3.getMultiTextureData();
         if (this.glBufferId != -1) {
            ByteBuffer var5 = (ByteBuffer)var2.getSecond();
            this.count = var5.remaining() / this.vertexFormat.getSize();
            this.bindBuffer();
            RenderSystem.bufferData(34962, var5, 35044);
            unbindBuffer();
         }
      }
   }

   public void bindBuffer() {
      GlStateManager.method1865(34962, this.glBufferId);
   }

   public void draw(Ф8 var1, int var2) {
      RenderSystem.disableDepthMask();
      RenderSystem.enableDepthTest();
      RenderSystem.uniformSampler(var1);
      if (this.drawModeCustom > 0) {
         var2 = this.drawModeCustom;
      }

      if (this.vboRegion != null) {
         this.vboRegion.В(var2, this.vboRange);
      } else if (this.multiTextureData != null) {
         ми.O(var2, this.multiTextureData);
      } else {
         RenderSystem.texSubImage2D3(var2, 0, this.count);
      }

      RenderSystem.disablePolygonOffset();
   }

   public Iх getVboRegion() {
      return this.vboRegion;
   }

   public Фь(К衣 var1) {
      this.vertexFormat = var1;
      RenderSystem.getShaderTexture(var1x -> this.glBufferId = var1x);
   }

   public void upload(ЖБ var1) {
      if (!RenderSystem.isOnRenderThread()) {
         RenderSystem.glObjectLabel(() -> this.uploadRaw(var1));
      } else {
         this.uploadRaw(var1);
      }
   }

   public void draw(int var1) {
      if (this.drawModeCustom > 0) {
         var1 = this.drawModeCustom;
      }

      if (this.vboRegion != null) {
         this.vboRegion.В(var1, this.vboRange);
      } else if (this.multiTextureData != null) {
         ми.O(var1, this.multiTextureData);
      } else {
         RenderSystem.texSubImage2D3(var1, 0, this.count);
      }
   }

   public void setVboRegion(Iх var1) {
      if (var1 != null) {
         this.close();
         this.vboRegion = var1;
         this.vboRange = new йГ();
      }
   }

   public CompletableFuture uploadLater(ЖБ var1) {
      if (!RenderSystem.isOnRenderThread()) {
         return CompletableFuture.runAsync(() -> this.uploadRaw(var1), var0 -> RenderSystem.glObjectLabel(var0::run));
      } else {
         this.uploadRaw(var1);
         return CompletableFuture.completedFuture((Void)null);
      }
   }

   @Override
   public void close() {
      if (this.glBufferId >= 0) {
         RenderSystem.bindBuffer(this.glBufferId);
         this.glBufferId = -1;
      }
   }
}
