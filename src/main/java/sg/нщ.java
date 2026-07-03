package sg;

import it.unimi.dsi.fastutil.longs.Long2FloatFunction;
import it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2FloatMap;
import it.unimi.dsi.fastutil.longs.Long2FloatSortedMap;
import java.util.Map;
import java.util.SequencedMap;
import java.util.SortedMap;
import java.util.function.Function;
import java.util.function.LongToDoubleFunction;

class нщ
   extends Long2FloatLinkedOpenHashMap
   implements Function,
   it.unimi.dsi.fastutil.Function,
   LongToDoubleFunction,
   Long2FloatFunction,
   Map,
   Long2FloatMap,
   SequencedMap,
   SortedMap,
   Long2FloatSortedMap {
   цХ this$0;

   нщ(цХ var1, int var2, float var3) {
      this.this$0 = var1;
      super(var2, var3);
   }

   protected void rehash(int var1) {
   }
}
