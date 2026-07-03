package sg;

import com.mojang.serialization.Codec;
import java.util.function.Supplier;

public interface Дй extends Supplier {
   Дй SINGLE_POOL_ELEMENT;
   Дй LIST_POOL_ELEMENT;
   Дй FEATURE_POOL_ELEMENT;
   Дй EMPTY_POOL_ELEMENT;
   Дй field_236849_e_;

   static void пэ() {
      SINGLE_POOL_ELEMENT = func_236851_a_("single_pool_element", 1з.field_236838_b_);
      LIST_POOL_ELEMENT = func_236851_a_("list_pool_element", гт.field_236834_a_);
      FEATURE_POOL_ELEMENT = func_236851_a_("feature_pool_element", 诶5.field_236816_a_);
      EMPTY_POOL_ELEMENT = func_236851_a_("empty_pool_element", РЧ.field_236814_a_);
      field_236849_e_ = func_236851_a_("legacy_single_pool_element", OЬ.field_236832_a_);
   }

   static Дй func_236851_a_(String var0, Codec var1) {
      return (Дй)2У.register(2У.STRUCTURE_POOL_ELEMENT, var0, (Дй)() -> var1);
   }

   Codec codec();
}
