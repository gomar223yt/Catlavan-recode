package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Random;
import java.util.function.Function;

public class 9Ь extends рI implements Function {
   йщ state;
   float probability;
   Codec field_237121_a_;

   @Override
   protected е6 getType() {
      return е6.RANDOM_BLOCKSTATE_MATCH;
   }

   @Override
   public boolean test(йщ var1, Random var2) {
      return var1 == this.state && var2.nextFloat() < this.probability;
   }

   public static void аг() {
      field_237121_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  йщ.CODEC.fieldOf("block_state").forGetter(var0x -> var0x.state), Codec.FLOAT.fieldOf("probability").forGetter(var0x -> var0x.probability)
               )
               .apply(var0, 9Ь::new)
      );
   }

   public _Ь/* $VF was: 9Ь*/(йщ var1, float var2) {
      this.state = var1;
      this.probability = var2;
   }
}
