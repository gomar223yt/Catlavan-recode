package sg;

import com.mojang.serialization.Codec;

public class аO implements МЖ {
   йщ state;
   Codec field_236455_a_;

   public аO(йщ var1) {
      this.state = var1;
   }

   public static void йтЭ() {
      field_236455_a_ = йщ.CODEC.fieldOf("state").xmap(аO::new, var0 -> var0.state).codec();
   }
}
