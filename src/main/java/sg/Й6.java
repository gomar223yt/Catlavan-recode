package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.function.Function;

final class Й6 implements Function {
   int field_233443_b_;
   int field_233444_c_;
   int field_233445_d_;
   Codec field_233442_a_;

   public Й6(int var1, int var2, int var3) {
      this.field_233443_b_ = var1;
      this.field_233444_c_ = var2;
      this.field_233445_d_ = var3;
   }

   public static void с弟() {
      field_233442_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  Codec.INT.fieldOf("spacing").forGetter(var0x -> var0x.field_233443_b_),
                  Codec.INT.fieldOf("separation").forGetter(var0x -> var0x.field_233444_c_),
                  Codec.INT.fieldOf("salt").forGetter(var0x -> var0x.field_233445_d_)
               )
               .apply(var0, Й6::new)
      );
   }

   public Dynamic func_233447_a_(DynamicOps var1) {
      return new Dynamic(var1, field_233442_a_.encodeStart(var1, this).result().orElse(var1.emptyMap()));
   }
}
