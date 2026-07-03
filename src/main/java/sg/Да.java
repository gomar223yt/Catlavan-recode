package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Function;

public abstract class Да implements Function {
   Codec field_237102_c_;

   public abstract boolean func_230385_a_(цМ var1, цМ var2, цМ var3, Random var4);

   public static void жнч() {
      field_237102_c_ = 2У.POS_RULE_TEST.dispatch("predicate_type", Да::func_230384_a_, Ма::codec);
   }

   protected abstract Ма func_230384_a_();
}
