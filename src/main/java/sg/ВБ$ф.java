package sg;

import java.util.function.Consumer;

class ВБ$ф extends 衣Й implements Consumer {
   ВБ this$0;

   public ВБ$ф(ВБ var1) {
      this.this$0 = var1;
      super(тЫ.MAX_LOADED_LEVEL + 2, 256, 256);
   }

   @Override
   protected void setLevel(long var1, int var3) {
      Тц var4 = this.this$0.getChunkHolder(var1);
      int var5 = var4 == null ? тЫ.MAX_LOADED_LEVEL + 1 : var4.getChunkLevel();
      if (var5 != var3) {
         var4 = this.this$0.setChunkLevel(var1, var3, var4, var5);
         if (var4 != null) {
            this.this$0.chunkHolders.add(var4);
         }
      }
   }

   @Override
   protected int getLevel(long var1) {
      if (!this.this$0.contains(var1)) {
         Тц var3 = this.this$0.getChunkHolder(var1);
         if (var3 != null) {
            return var3.getChunkLevel();
         }
      }

      return тЫ.MAX_LOADED_LEVEL + 1;
   }

   @Override
   protected int getSourceLevel(long var1) {
      4ц var3 = (4ц)this.this$0.tickets.get(var1);
      if (var3 == null) {
         return Integer.MAX_VALUE;
      } else {
         return var3.isEmpty() ? Integer.MAX_VALUE : ((85)var3.getSmallest()).getLevel();
      }
   }

   public int func_215493_a(int var1) {
      return this.processUpdates(var1);
   }
}
