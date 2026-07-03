package sg;

import java.util.Collection;
import java.util.List;
import java.util.SequencedCollection;

public class _5 implements Iterable, Collection, SequencedCollection, List, 衣弟 {
   long max;
   _5 INFINITE;
   long read;

   public _5(long var1) {
      this.max = var1;
   }

   public static void би() {
      INFINITE = new Фо(0L);
   }

   public void read(long var1) {
      this.read += var1 / 8L;
      if (this.read > this.max) {
         throw new RuntimeException("Tried to read NBT tag that was too big; tried to allocate: " + this.read + "bytes where max allowed: " + this.max);
      }
   }
}
