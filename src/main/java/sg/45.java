package sg;

import com.mojang.serialization.Codec;
import java.util.function.Supplier;

public class 45 implements Supplier {
   static 45 field_236556_b_;
   Codec field_236555_a_;

   public static void зП() {
      field_236556_b_ = new 45();
      field_236555_a_ = Codec.unit(() -> field_236556_b_);
   }
}
