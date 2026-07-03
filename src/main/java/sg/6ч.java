package sg;

import it.unimi.dsi.fastutil.longs.Long2IntFunction;
import it.unimi.dsi.fastutil.longs.Long2IntLinkedOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2IntMap;
import it.unimi.dsi.fastutil.longs.Long2IntSortedMap;
import java.util.Map;
import java.util.SequencedMap;
import java.util.SortedMap;
import java.util.function.Function;
import java.util.function.LongToIntFunction;

class 6ч
   extends Long2IntLinkedOpenHashMap
   implements Function,
   it.unimi.dsi.fastutil.Function,
   LongToIntFunction,
   Long2IntFunction,
   Map,
   Long2IntMap,
   SequencedMap,
   SortedMap,
   Long2IntSortedMap {
   цХ this$0;

   protected void rehash(int var1) {
   }

   _ч/* $VF was: 6ч*/(цХ var1, int var2, float var3) {
      this.this$0 = var1;
      super(var2, var3);
   }
}
