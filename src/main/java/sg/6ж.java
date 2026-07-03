package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Function;

public class 6ж extends рI implements Function {
   Лм block;
   Codec field_237075_a_;

   public _ж/* $VF was: 6ж*/(Лм var1) {
      this.block = var1;
   }

   @Override
   public boolean test(йщ var1, Random var2) {
      return var1.isIn(this.block);
   }

   public static void _Д/* $VF was: 6Д*/() {
      field_237075_a_ = 2У.BLOCK.fieldOf("block").xmap(6ж::new, var0 -> var0.block).codec();
   }

   @Override
   protected е6 getType() {
      return е6.BLOCK_MATCH;
   }
}
