package sg;

import com.mojang.serialization.Codec;

public class ьх implements МЖ {
   Codec field_236453_a_;
   я9 field_227268_a_;

   public static void Ьтц() {
      field_236453_a_ = я9.CODEC.fieldOf("state_provider").xmap(ьх::new, var0 -> var0.field_227268_a_).codec();
   }

   public ьх(я9 var1) {
      this.field_227268_a_ = var1;
   }
}
