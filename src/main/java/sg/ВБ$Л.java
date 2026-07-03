package sg;

import it.unimi.dsi.fastutil.longs.Long2ByteMap;
import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectSet;
import java.util.function.Consumer;

class ВБ$Л extends 衣Й implements Consumer {
   ВБ this$0;
   Long2ByteMap chunksInRange;
   int range;

   protected void chunkLevelChanged(long var1, int var3, int var4) {
   }

   protected ВБ$Л(ВБ var1, int var2) {
      this.this$0 = var1;
      super(var2 + 2, 2048, 2048);
      this.chunksInRange = new Long2ByteOpenHashMap();
      this.range = var2;
      this.chunksInRange.defaultReturnValue((byte)(var2 + 2));
   }

   @Override
   protected void setLevel(long var1, int var3) {
      byte var4;
      if (var3 > this.range) {
         var4 = this.chunksInRange.remove(var1);
      } else {
         var4 = this.chunksInRange.put(var1, (byte)var3);
      }

      this.chunkLevelChanged(var1, var4, var3);
   }

   public void processAllUpdates() {
      this.processUpdates(Integer.MAX_VALUE);
   }

   @Override
   protected int getSourceLevel(long var1) {
      return this.hasPlayerInChunk(var1) ? 0 : Integer.MAX_VALUE;
   }

   private boolean hasPlayerInChunk(long var1) {
      ObjectSet var3 = (ObjectSet)this.this$0.playersByChunkPos.get(var1);
      return var3 != null && !var3.isEmpty();
   }

   @Override
   protected int getLevel(long var1) {
      return this.chunksInRange.get(var1);
   }
}
