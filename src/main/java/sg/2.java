package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class 2 implements МЖ {
   Codec field_236541_a_;
   float probability;
   Жы type;

   public static void ИЯН() {
      field_236541_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  Codec.floatRange(0.0F, 1.0F).fieldOf("probability").forGetter(var0x -> var0x.probability),
                  Жы.field_236324_c_.fieldOf("type").forGetter(var0x -> var0x.type)
               )
               .apply(var0, 2::new)
      );
   }

   public _/* $VF was: 2*/(float var1, Жы var2) {
      this.probability = var1;
      this.type = var2;
   }
}
