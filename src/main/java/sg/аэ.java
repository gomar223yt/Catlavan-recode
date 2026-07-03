package sg;

import com.mojang.serialization.Codec;

public class аэ implements МЖ {
   АЧ field_242798_c;
   Codec field_242797_a;

   public аэ(int var1) {
      this.field_242798_c = АЧ.func_242252_a(var1);
   }

   public аэ(АЧ var1) {
      this.field_242798_c = var1;
   }

   public static void 西西必() {
      field_242797_a = АЧ.func_242254_a(-10, 128, 128).fieldOf("count").xmap(аэ::new, аэ::func_242799_a).codec();
   }

   public АЧ func_242799_a() {
      return this.field_242798_c;
   }
}
