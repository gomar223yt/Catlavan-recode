package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Function;

public class Ыl extends рI implements Function {
   йщ state;
   Codec field_237079_a_;

   @Override
   public boolean test(йщ var1, Random var2) {
      return var1 == this.state;
   }

   public Ыl(йщ var1) {
      this.state = var1;
   }

   public static void ХЫ() {
      field_237079_a_ = йщ.CODEC.fieldOf("block_state").xmap(Ыl::new, var0 -> var0.state).codec();
   }

   @Override
   protected е6 getType() {
      return е6.BLOCKSTATE_MATCH;
   }
}
