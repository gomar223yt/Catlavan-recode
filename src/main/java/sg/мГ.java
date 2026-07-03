package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class мГ {
   float probability;
   Ъ5$西 step;
   Codec field_236946_a_;

   public static void 必Ы() {
      field_236946_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  Ъ5$西.field_236074_c_.fieldOf("step").forGetter(var0x -> var0x.step), Codec.FLOAT.fieldOf("probability").forGetter(var0x -> var0x.probability)
               )
               .apply(var0, мГ::new)
      );
   }

   public мГ(Ъ5$西 var1, float var2) {
      this.step = var1;
      this.probability = var2;
   }
}
