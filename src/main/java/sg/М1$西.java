package sg;

import it.unimi.dsi.fastutil.longs.Long2ByteMap;
import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import java.util.function.Supplier;

final class М1$西 extends цз implements Supplier {
   М1 this$0;
   Long2ByteMap levels;

   public void runAllUpdates() {
      super.processUpdates(Integer.MAX_VALUE);
   }

   @Override
   protected int getSourceLevel(long var1) {
      return this.this$0.isVillageCenter(var1) ? 0 : 7;
   }

   @Override
   protected void setLevel(long var1, int var3) {
      if (var3 > 6) {
         this.levels.remove(var1);
      } else {
         this.levels.put(var1, (byte)var3);
      }
   }

   @Override
   protected int getLevel(long var1) {
      return this.levels.get(var1);
   }

   protected М1$西(М1 var1) {
      this.this$0 = var1;
      super(7, 16, 256);
      this.levels = new Long2ByteOpenHashMap();
      this.levels.defaultReturnValue((byte)7);
   }
}
