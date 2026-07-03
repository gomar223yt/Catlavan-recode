package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class вА implements МЖ {
   йщ field_236496_b_;
   АЧ field_242800_d;
   йщ field_236497_c_;
   АЧ field_242801_e;
   Codec field_236495_a_;

   public йщ func_242804_b() {
      return this.field_236496_b_;
   }

   public АЧ func_242807_d() {
      return this.field_242800_d;
   }

   public йщ func_242806_c() {
      return this.field_236497_c_;
   }

   public АЧ func_242808_e() {
      return this.field_242801_e;
   }

   public вА(йщ var1, йщ var2, АЧ var3, АЧ var4) {
      this.field_236496_b_ = var1;
      this.field_236497_c_ = var2;
      this.field_242800_d = var3;
      this.field_242801_e = var4;
   }

   public static void ЭФ() {
      field_236495_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  йщ.CODEC.fieldOf("contents").forGetter(var0x -> var0x.field_236496_b_),
                  йщ.CODEC.fieldOf("rim").forGetter(var0x -> var0x.field_236497_c_),
                  АЧ.func_242254_a(0, 8, 8).fieldOf("size").forGetter(var0x -> var0x.field_242800_d),
                  АЧ.func_242254_a(0, 8, 8).fieldOf("rim_size").forGetter(var0x -> var0x.field_242801_e)
               )
               .apply(var0, вА::new)
      );
   }
}
