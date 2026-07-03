package sg;

import it.unimi.dsi.fastutil.longs.Long2ByteFunction;
import it.unimi.dsi.fastutil.longs.Long2ByteMap;
import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.function.LongToIntFunction;

class 2Г$ф extends Long2ByteOpenHashMap implements Function, it.unimi.dsi.fastutil.Function, LongToIntFunction, Long2ByteFunction, Map, Long2ByteMap {
   2Г this$0;
   int val$p_i51298_3_;

   _Г$ф/* $VF was: 2Г$ф*/(2Г var1, int var2, float var3, int var4) {
      this.this$0 = var1;
      this.val$p_i51298_3_ = var4;
      super(var2, var3);
   }

   protected void rehash(int var1) {
      if (var1 > this.val$p_i51298_3_) {
         super.rehash(var1);
      }
   }
}
