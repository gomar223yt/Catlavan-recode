package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.OptionalInt;
import java.util.function.Function;

public class Ь诶 extends йэ implements Function {
   int field_236729_d_;
   int field_236730_e_;
   int field_236731_f_;
   Codec field_236728_c_;

   @Override
   public int func_230369_a_(int var1, int var2) {
      return var2 < this.field_236729_d_ ? this.field_236730_e_ : this.field_236731_f_;
   }

   public static void ЯЧ() {
      field_236728_c_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  Codec.intRange(0, 81).fieldOf("limit").orElse(1).forGetter(var0x -> var0x.field_236729_d_),
                  Codec.intRange(0, 16).fieldOf("lower_size").orElse(0).forGetter(var0x -> var0x.field_236730_e_),
                  Codec.intRange(0, 16).fieldOf("upper_size").orElse(1).forGetter(var0x -> var0x.field_236731_f_),
                  func_236706_a_()
               )
               .apply(var0, Ь诶::new)
      );
   }

   @Override
   protected Oп func_230370_b_() {
      return Oп.TWO_LAYERS_FEATURE_SIZE;
   }

   public Ь诶(int var1, int var2, int var3) {
      this(var1, var2, var3, OptionalInt.empty());
   }

   public Ь诶(int var1, int var2, int var3, OptionalInt var4) {
      super(var4);
      this.field_236729_d_ = var1;
      this.field_236730_e_ = var2;
      this.field_236731_f_ = var3;
   }
}
