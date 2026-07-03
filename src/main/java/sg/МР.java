package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.OptionalInt;
import java.util.function.Function;

public class МР extends йэ implements Function {
   int field_236717_d_;
   int field_236719_f_;
   int field_236718_e_;
   int field_236721_h_;
   int field_236720_g_;
   Codec field_236716_c_;

   @Override
   protected Oп func_230370_b_() {
      return Oп.THREE_LAYERS_FEATURE_SIZE;
   }

   @Override
   public int func_230369_a_(int var1, int var2) {
      if (var2 < this.field_236717_d_) {
         return this.field_236719_f_;
      } else {
         return var2 >= var1 - this.field_236718_e_ ? this.field_236721_h_ : this.field_236720_g_;
      }
   }

   public static void ОА() {
      field_236716_c_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  Codec.intRange(0, 80).fieldOf("limit").orElse(1).forGetter(var0x -> var0x.field_236717_d_),
                  Codec.intRange(0, 80).fieldOf("upper_limit").orElse(1).forGetter(var0x -> var0x.field_236718_e_),
                  Codec.intRange(0, 16).fieldOf("lower_size").orElse(0).forGetter(var0x -> var0x.field_236719_f_),
                  Codec.intRange(0, 16).fieldOf("middle_size").orElse(1).forGetter(var0x -> var0x.field_236720_g_),
                  Codec.intRange(0, 16).fieldOf("upper_size").orElse(1).forGetter(var0x -> var0x.field_236721_h_),
                  func_236706_a_()
               )
               .apply(var0, МР::new)
      );
   }

   public МР(int var1, int var2, int var3, int var4, int var5, OptionalInt var6) {
      super(var6);
      this.field_236717_d_ = var1;
      this.field_236718_e_ = var2;
      this.field_236719_f_ = var3;
      this.field_236720_g_ = var4;
      this.field_236721_h_ = var5;
   }
}
