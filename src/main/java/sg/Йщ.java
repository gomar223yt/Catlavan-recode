package sg;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import java.util.function.Function;

public class Йщ extends рс implements Function {
   ImmutableList field_237167_e_;
   йщ field_237165_c_;
   йщ field_237163_a_;
   йщ field_237164_b_;
   ImmutableList field_237166_d_;

   @Override
   protected ImmutableList func_230388_b_() {
      return field_237167_e_;
   }

   @Override
   protected йщ func_230389_c_() {
      return field_237165_c_;
   }

   public static void ъН() {
      field_237163_a_ = Рщ.BASALT.getDefaultState();
      field_237164_b_ = Рщ.BLACKSTONE.getDefaultState();
      field_237165_c_ = Рщ.GRAVEL.getDefaultState();
      field_237166_d_ = ImmutableList.of(field_237163_a_, field_237164_b_);
      field_237167_e_ = ImmutableList.of(field_237163_a_);
   }

   public Йщ(Codec var1) {
      super(var1);
   }

   @Override
   protected ImmutableList func_230387_a_() {
      return field_237166_d_;
   }
}
