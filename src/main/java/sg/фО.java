package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class фО implements МЖ {
   Codec field_236576_b_;
   float probability;

   public static void ЗМ() {
      field_236576_b_ = RecordCodecBuilder.create(
         var0 -> var0.group(Codec.floatRange(0.0F, 1.0F).fieldOf("probability").forGetter(var0x -> var0x.probability)).apply(var0, фО::new)
      );
   }

   public фО(float var1) {
      this.probability = var1;
   }
}
