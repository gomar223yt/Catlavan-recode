package sg;

import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.function.Consumer;

final class уц implements Consumer {
   AtomicReferenceArray chunks;
   int loaded;
   10 this$0;
   int centerX;
   int viewDistance;
   int centerZ;
   int sideLength;

   protected void replace(int var1, Пх var2) {
      Пх var3 = this.chunks.getAndSet(var1, var2);
      if (var3 != null) {
         this.loaded--;
         this.this$0.world.onChunkUnloaded(var3);
      }

      if (var2 != null) {
         this.loaded++;
      }
   }

   protected Пх get(int var1) {
      return (Пх)this.chunks.get(var1);
   }

   private boolean inView(int var1, int var2) {
      return Math.abs(var1 - this.centerX) <= this.viewDistance && Math.abs(var2 - this.centerZ) <= this.viewDistance;
   }

   private уц(10 var1, int var2) {
      this.this$0 = var1;
      super();
      this.viewDistance = var2;
      this.sideLength = var2 * 2 + 1;
      this.chunks = new AtomicReferenceArray(this.sideLength * this.sideLength);
   }

   protected Пх unload(int var1, Пх var2, Пх var3) {
      if (this.chunks.compareAndSet(var1, var2, var3) && var3 == null) {
         this.loaded--;
      }

      this.this$0.world.onChunkUnloaded(var2);
      return var2;
   }

   private int getIndex(int var1, int var2) {
      return Math.floorMod(var2, this.sideLength) * this.sideLength + Math.floorMod(var1, this.sideLength);
   }
}
