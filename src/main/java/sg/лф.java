package sg;

import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicBoolean;

class лф extends бО implements Comparable {
   Х8 this$1;
   фп sortCompiledChunk;
   AtomicBoolean finished;

   public лф(Х8 var1, ъС var2, double var3, фп var5) {
      this.this$1 = var1;
      super(var1, var2, var3);
      this.sortCompiledChunk = var5;
   }

   @Override
   public CompletableFuture execute(фч var1) {
      if (this.finished.get()) {
         return CompletableFuture.completedFuture(еб.CANCELLED);
      } else if (!this.this$1.shouldStayLoaded()) {
         this.finished.set(true);
         return CompletableFuture.completedFuture(еб.CANCELLED);
      } else if (this.finished.get()) {
         return CompletableFuture.completedFuture(еб.CANCELLED);
      } else {
         Ды var2 = this.this$1.this$0.getRenderPosition();
         float var3 = (float)var2.x;
         float var4 = (float)var2.y;
         float var5 = (float)var2.z;
         6Д var6 = this.sortCompiledChunk.state;
         if (var6 != null && this.sortCompiledChunk.layersUsed.а(Аж.getTranslucent())) {
            ЖБ var7 = var1.getBuilder(Аж.getTranslucent());
            var7.setBlockLayer(Аж.getTranslucent());
            this.this$1.beginLayer(var7);
            var7.setVertexState(var6);
            var7.sortVertexData(
               (float)this.this$1.regionDX + var3 - (float)this.this$1.position.getX(),
               (float)this.this$1.regionDY + var4 - (float)this.this$1.position.getY(),
               (float)this.this$1.regionDZ + var5 - (float)this.this$1.position.getZ()
            );
            this.sortCompiledChunk.state = var7.getVertexState();
            var7.finishDrawing();
            if (this.finished.get()) {
               return CompletableFuture.completedFuture(еб.CANCELLED);
            } else {
               CompletableFuture var8 = this.this$1
                  .this$0
                  .uploadChunkLayer(var1.getBuilder(Аж.getTranslucent()), this.this$1.getVertexBuffer(Аж.getTranslucent()))
                  .thenApply(var0 -> еб.CANCELLED);
               return var8.handle((var1x, var2x) -> {
                  if (var2x != null && !(var2x instanceof CancellationException) && !(var2x instanceof InterruptedException)) {
                     西ж.getInstance().crashed(НЙ.makeCrashReport(var2x, "Rendering chunk"));
                  }

                  return this.finished.get() ? еб.CANCELLED : еб.SUCCESSFUL;
               });
            }
         } else {
            return CompletableFuture.completedFuture(еб.CANCELLED);
         }
      }
   }

   @Override
   public void cancel() {
      this.finished.set(true);
   }

   public лф(Х8 var1, double var2, фп var4) {
      this(var1, (ъС)null, var2, var4);
   }
}
