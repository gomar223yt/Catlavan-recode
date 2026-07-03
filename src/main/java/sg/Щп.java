package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class Щп implements МЖ {
   ИИ field_204031_a;
   float largeProbability;
   float clusterProbability;
   Codec field_236561_a_;

   public Щп(ИИ var1, float var2, float var3) {
      this.field_204031_a = var1;
      this.largeProbability = var2;
      this.clusterProbability = var3;
   }

   public static void Я4() {
      field_236561_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  ИИ.field_236998_c_.fieldOf("biome_temp").forGetter(var0x -> var0x.field_204031_a),
                  Codec.floatRange(0.0F, 1.0F).fieldOf("large_probability").forGetter(var0x -> var0x.largeProbability),
                  Codec.floatRange(0.0F, 1.0F).fieldOf("cluster_probability").forGetter(var0x -> var0x.clusterProbability)
               )
               .apply(var0, Щп::new)
      );
   }
}
