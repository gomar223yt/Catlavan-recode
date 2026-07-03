package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Random;
import java.util.function.Function;

public class 6у extends рI implements Function {
   float probability;
   Лм block;
   Codec field_237117_a_;

   public static void _М/* $VF was: 3М*/() {
      field_237117_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(2У.BLOCK.fieldOf("block").forGetter(var0x -> var0x.block), Codec.FLOAT.fieldOf("probability").forGetter(var0x -> var0x.probability))
               .apply(var0, 6у::new)
      );
   }

   @Override
   protected е6 getType() {
      return е6.RANDOM_BLOCK_MATCH;
   }

   @Override
   public boolean test(йщ var1, Random var2) {
      return var1.isIn(this.block) && var2.nextFloat() < this.probability;
   }

   public _у/* $VF was: 6у*/(Лм var1, float var2) {
      this.block = var1;
      this.probability = var2;
   }
}
