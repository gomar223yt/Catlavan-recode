package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Function;

public abstract class рI implements Function {
   Codec field_237127_c_;

   public abstract boolean test(йщ var1, Random var2);

   public static void О_() {
      field_237127_c_ = 2У.RULE_TEST.dispatch("predicate_type", рI::getType, е6::codec);
   }

   protected abstract е6 getType();
}
