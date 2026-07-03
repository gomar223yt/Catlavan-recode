package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Random;
import java.util.function.Function;

public class А弟 implements Function {
   Codec CODEC;
   float probability;
   Х5 particleOptions;

   public static void 西4() {
      CODEC = RecordCodecBuilder.create(
         var0 -> var0.group(
                  ъН.CODEC.fieldOf("options").forGetter(var0x -> var0x.particleOptions),
                  Codec.FLOAT.fieldOf("probability").forGetter(var0x -> var0x.probability)
               )
               .apply(var0, А弟::new)
      );
   }

   public Х5 getParticleOptions() {
      return this.particleOptions;
   }

   public А弟(Х5 var1, float var2) {
      this.particleOptions = var1;
      this.probability = var2;
   }

   public boolean shouldParticleSpawn(Random var1) {
      return var1.nextFloat() <= this.probability;
   }
}
