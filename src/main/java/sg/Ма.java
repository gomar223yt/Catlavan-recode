package sg;

import com.mojang.serialization.Codec;
import java.util.function.Supplier;

public interface Ма extends Supplier {
   Ма field_237103_a_;
   Ма field_237104_b_;
   Ма field_237105_c_;

   Codec codec();

   static Ма func_237107_a_(String var0, Codec var1) {
      return (Ма)2У.register(2У.POS_RULE_TEST, var0, (Ма)() -> var1);
   }

   static void Ю0() {
      field_237103_a_ = func_237107_a_("always_true", рЭ.field_237099_a_);
      field_237104_b_ = func_237107_a_("linear_pos", аК.field_237087_a_);
      field_237105_c_ = func_237107_a_("axis_aligned_linear_pos", фш.field_237045_a_);
   }
}
