package sg;

import it.unimi.dsi.fastutil.longs.LongBidirectionalIterable;
import it.unimi.dsi.fastutil.longs.LongCollection;
import it.unimi.dsi.fastutil.longs.LongIterable;
import it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.longs.LongSortedSet;
import java.util.Collection;
import java.util.SequencedCollection;
import java.util.SequencedSet;
import java.util.Set;
import java.util.SortedSet;

class 2Г$西
   extends LongLinkedOpenHashSet
   implements Iterable,
   Collection,
   LongIterable,
   LongCollection,
   Set,
   LongSet,
   SequencedCollection,
   SequencedSet,
   SortedSet,
   LongBidirectionalIterable,
   LongSortedSet {
   2Г this$0;
   int val$p_i51298_2_;

   _Г$西/* $VF was: 2Г$西*/(2Г var1, int var2, float var3, int var4) {
      this.this$0 = var1;
      this.val$p_i51298_2_ = var4;
      super(var2, var3);
   }

   protected void rehash(int var1) {
      if (var1 > this.val$p_i51298_2_) {
         super.rehash(var1);
      }
   }
}
