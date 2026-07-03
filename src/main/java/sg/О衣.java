package sg;

import it.unimi.dsi.fastutil.objects.Object2ByteFunction;
import it.unimi.dsi.fastutil.objects.Object2ByteLinkedOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2ByteMap;
import it.unimi.dsi.fastutil.objects.Object2ByteSortedMap;
import java.util.Map;
import java.util.SequencedMap;
import java.util.SortedMap;
import java.util.function.Function;
import java.util.function.ToIntFunction;

class О衣
   extends Object2ByteLinkedOpenHashMap
   implements Function,
   it.unimi.dsi.fastutil.Function,
   ToIntFunction,
   Object2ByteFunction,
   Map,
   Object2ByteMap,
   SequencedMap,
   SortedMap,
   Object2ByteSortedMap {
   О衣(int var1) {
      super(var1);
   }

   protected void rehash(int var1) {
   }
}
