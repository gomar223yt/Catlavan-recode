package sg;

import catlavan.render.RenderSystem;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

public class ЩЙ extends Йл implements AutoCloseable {
   до textureLocation;
   CompletableFuture textureDataFuture;

   private static Executor getExecutor(Executor var0) {
      return var1 -> var0.execute(() -> RenderSystem.glObjectLabel(var1::run));
   }

   @Override
   public void loadTexture(цЩ var1, Йу var2, до var3, Executor var4) {
      this.textureDataFuture = CompletableFuture.supplyAsync(() -> Ьн.getTextureData(var2, this.textureLocation), 诶У.getServerExecutor());
      this.textureDataFuture.thenRunAsync(() -> var1.loadTexture(this.textureLocation, this), getExecutor(var4));
   }

   public CompletableFuture getCompletableFuture() {
      return this.textureDataFuture == null ? CompletableFuture.completedFuture((Void)null) : this.textureDataFuture.thenApply(var0 -> null);
   }

   @Override
   protected Ьн getTextureData(Йу var1) {
      if (this.textureDataFuture != null) {
         Ьн var2 = (Ьн)this.textureDataFuture.join();
         this.textureDataFuture = null;
         return var2;
      } else {
         return Ьн.getTextureData(var1, this.textureLocation);
      }
   }

   public ЩЙ(Йу var1, до var2, Executor var3) {
      super(var2);
      this.textureDataFuture = CompletableFuture.supplyAsync(() -> Ьн.getTextureData(var1, var2), var3);
   }
}
