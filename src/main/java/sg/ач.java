package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.function.Function;

public class ач implements Function {
   int field_242813_c;
   int field_242815_e;
   int field_242814_d;
   Codec field_236985_a_;

   public ач(int var1, int var2, int var3) {
      this.field_242813_c = var1;
      this.field_242814_d = var2;
      this.field_242815_e = var3;
   }

   public static void Ь必() {
      field_236985_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  Codec.INT.fieldOf("bottom_offset").orElse(0).forGetter(var0x -> var0x.field_242813_c),
                  Codec.INT.fieldOf("top_offset").orElse(0).forGetter(var0x -> var0x.field_242814_d),
                  Codec.INT.fieldOf("maximum").orElse(0).forGetter(var0x -> var0x.field_242815_e)
               )
               .apply(var0, ач::new)
      );
   }
}
