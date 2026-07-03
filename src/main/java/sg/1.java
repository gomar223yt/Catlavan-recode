package sg;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import java.util.function.Supplier;

public class 1 extends Ьм implements Supplier {
   LongSet chunks = new LongOpenHashSet();

   @Override
   public ЛЛ write(ЛЛ var1) {
      var1.putLongArray("Forced", this.chunks.toLongArray());
      return var1;
   }

   public LongSet getChunks() {
      return this.chunks;
   }

   public _/* $VF was: 1*/() {
      super("chunks");
   }

   @Override
   public void read(ЛЛ var1) {
      this.chunks = new LongOpenHashSet(var1.getLongArray("Forced"));
   }
}
