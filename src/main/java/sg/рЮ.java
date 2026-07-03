package sg;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import java.util.function.Function;

public class рЮ extends рс implements Function {
   ImmutableList field_237183_d_;
   йщ field_237182_c_;
   йщ field_237180_a_;
   йщ field_237181_b_;

   public рЮ(Codec var1) {
      super(var1);
   }

   @Override
   protected ImmutableList func_230387_a_() {
      return field_237183_d_;
   }

   @Override
   protected йщ func_230389_c_() {
      return field_237182_c_;
   }

   public static void дВ() {
      field_237180_a_ = Рщ.SOUL_SAND.getDefaultState();
      field_237181_b_ = Рщ.SOUL_SOIL.getDefaultState();
      field_237182_c_ = Рщ.GRAVEL.getDefaultState();
      field_237183_d_ = ImmutableList.of(field_237180_a_, field_237181_b_);
   }

   @Override
   protected ImmutableList func_230388_b_() {
      return field_237183_d_;
   }
}
