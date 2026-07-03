package sg;

import com.mojang.serialization.Codec;

public class ЧП implements МЖ {
   static ЧП field_236559_b_;
   Codec field_236558_a_;

   public static void Эт() {
      field_236559_b_ = new ЧП();
      field_236558_a_ = Codec.unit(() -> field_236559_b_);
   }
}
