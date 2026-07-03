package sg;

import it.unimi.dsi.fastutil.longs.Long2ByteMap;
import it.unimi.dsi.fastutil.longs.Long2IntMap;
import it.unimi.dsi.fastutil.longs.Long2IntMaps;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.longs.Long2ByteMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.function.Consumer;

class ВБ$西 extends ВБ$Л implements Consumer {
   ВБ this$0;
   Long2IntMap field_215513_f;
   Long2ByteMap chunksInRange;
   int viewDistance;
   LongSet field_215514_g;

   private void func_215504_a(long var1, int var3, boolean var4, boolean var5) {
      if (var4 != var5) {
         85 var6 = new 85(бв.PLAYER, ВБ.PLAYER_TICKET_LEVEL, new ъС(var1));
         if (var5) {
            this.this$0.field_219385_m.enqueue(6К.func_219069_a(() -> this.this$0.field_219388_p.execute(() -> {
                  if (this.func_215505_c(this.getLevel(var1))) {
                     this.this$0.register(var1, var6);
                     this.this$0.chunkPositions.add(var1);
                  } else {
                     this.this$0.field_219386_n.enqueue(6К.func_219073_a(() -> {
                     }, var1, false));
                  }
               }), var1, () -> var3));
         } else {
            this.this$0.field_219386_n.enqueue(6К.func_219073_a(() -> this.this$0.field_219388_p.execute(() -> this.this$0.release(var1, var6)), var1, true));
         }
      }
   }

   public void setViewDistance(int var1) {
      ObjectIterator var2 = this.chunksInRange.long2ByteEntrySet().iterator();

      while (var2.hasNext()) {
         Entry var3 = (Entry)var2.next();
         byte var4 = var3.getByteValue();
         long var5 = var3.getLongKey();
         this.func_215504_a(var5, var4, this.func_215505_c(var4), var4 <= var1 - 2);
      }

      this.viewDistance = var1;
   }

   protected ВБ$西(ВБ var1, int var2) {
      this.this$0 = var1;
      super(var1, var2);
      this.field_215513_f = Long2IntMaps.synchronize(new Long2IntOpenHashMap());
      this.field_215514_g = new LongOpenHashSet();
      this.viewDistance = 0;
      this.field_215513_f.defaultReturnValue(var2 + 2);
   }

   private boolean func_215505_c(int var1) {
      return var1 <= this.viewDistance - 2;
   }

   @Override
   protected void chunkLevelChanged(long var1, int var3, int var4) {
      this.field_215514_g.add(var1);
   }

   @Override
   public void processAllUpdates() {
      super.processAllUpdates();
      if (!this.field_215514_g.isEmpty()) {
         LongIterator var1 = this.field_215514_g.iterator();

         while (var1.hasNext()) {
            long var2 = var1.nextLong();
            int var4 = this.field_215513_f.get(var2);
            int var5 = this.getLevel(var2);
            if (var4 != var5) {
               this.this$0.field_219384_l.func_219066_a(new ъС(var2), () -> this.field_215513_f.get(var2), var5, var3 -> {
                  if (var3 >= this.field_215513_f.defaultReturnValue()) {
                     this.field_215513_f.remove(var2);
                  } else {
                     this.field_215513_f.put(var2, var3);
                  }
               });
               this.func_215504_a(var2, var5, this.func_215505_c(var4), this.func_215505_c(var5));
            }
         }

         this.field_215514_g.clear();
      }
   }
}
