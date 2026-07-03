package sg;

import it.unimi.dsi.fastutil.longs.Long2ByteFunction;
import it.unimi.dsi.fastutil.longs.Long2ByteMap;
import it.unimi.dsi.fastutil.longs.Long2ByteSortedMap;
import java.util.Map;
import java.util.SequencedMap;
import java.util.SortedMap;
import java.util.function.Function;
import java.util.function.LongToIntFunction;

class Oь
   implements Function,
   it.unimi.dsi.fastutil.Function,
   LongToIntFunction,
   Long2ByteFunction,
   Map,
   Long2ByteMap,
   SequencedMap,
   SortedMap,
   Long2ByteSortedMap {
   Эж[] CACHE;

   public static void УП() {
      CACHE = new Эж[1153];

      for (int var0 = 0; var0 < CACHE.length; var0++) {
         CACHE[var0] = new Эж((short)(-128 + var0));
      }
   }
}
