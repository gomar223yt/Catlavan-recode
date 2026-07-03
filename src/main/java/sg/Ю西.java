package sg;

import com.mojang.serialization.Codec;

public class Ю西 implements МЖ {
   Codec field_236627_a_;
   lI field_236628_b_;

   public static void Кы() {
      field_236627_a_ = lI.field_236342_h_.fieldOf("portal_type").xmap(Ю西::new, var0 -> var0.field_236628_b_).codec();
   }

   public Ю西(lI var1) {
      this.field_236628_b_ = var1;
   }
}
