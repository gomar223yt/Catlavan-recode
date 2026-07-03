package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class ню implements МЖ {
   Codec field_236528_a_;
   я9 field_227272_a_;
   я9 field_227273_b_;
   int field_227274_c_;

   public static void Г5() {
      field_236528_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  я9.CODEC.fieldOf("cap_provider").forGetter(var0x -> var0x.field_227272_a_),
                  я9.CODEC.fieldOf("stem_provider").forGetter(var0x -> var0x.field_227273_b_),
                  Codec.INT.fieldOf("foliage_radius").orElse(2).forGetter(var0x -> var0x.field_227274_c_)
               )
               .apply(var0, ню::new)
      );
   }

   public ню(я9 var1, я9 var2, int var3) {
      this.field_227272_a_ = var1;
      this.field_227273_b_ = var2;
      this.field_227274_c_ = var3;
   }
}
