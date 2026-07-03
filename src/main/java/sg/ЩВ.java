package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.function.Function;

public class ЩВ implements Function {
   int noiseToCountRatio;
   double noiseFactor;
   double noiseOffset;
   Codec field_236978_a_;

   public ЩВ(int var1, double var2, double var4) {
      this.noiseToCountRatio = var1;
      this.noiseFactor = var2;
      this.noiseOffset = var4;
   }

   public static void Се() {
      field_236978_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  Codec.INT.fieldOf("noise_to_count_ratio").forGetter(var0x -> var0x.noiseToCountRatio),
                  Codec.DOUBLE.fieldOf("noise_factor").forGetter(var0x -> var0x.noiseFactor),
                  Codec.DOUBLE.fieldOf("noise_offset").orElse(0.0).forGetter(var0x -> var0x.noiseOffset)
               )
               .apply(var0, ЩВ::new)
      );
   }
}
