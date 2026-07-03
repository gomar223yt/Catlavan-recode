package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.function.Function;

public class _т implements Function {
   double noiseLevel;
   int belowNoise;
   int aboveNoise;
   Codec field_236550_a_;

   public _т(double var1, int var3, int var4) {
      this.noiseLevel = var1;
      this.belowNoise = var3;
      this.aboveNoise = var4;
   }

   public static void ШШю() {
      field_236550_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  Codec.DOUBLE.fieldOf("noise_level").forGetter(var0x -> var0x.noiseLevel),
                  Codec.INT.fieldOf("below_noise").forGetter(var0x -> var0x.belowNoise),
                  Codec.INT.fieldOf("above_noise").forGetter(var0x -> var0x.aboveNoise)
               )
               .apply(var0, _т::new)
      );
   }
}
