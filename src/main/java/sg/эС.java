package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Decoder;
import com.mojang.serialization.Encoder;
import java.util.Random;

public class эС extends я9 implements Encoder, Decoder, Codec {
   к8 weightedStates;
   Codec CODEC;

   public эС() {
      this(new к8());
   }

   private static DataResult encode(к8 var0) {
      return var0.func_234005_b_() ? DataResult.error("WeightedStateProvider with no states") : DataResult.success(new эС(var0));
   }

   public static void Ьч() {
      CODEC = к8.func_234002_a_(йщ.CODEC).comapFlatMap(эС::encode, var0 -> var0.weightedStates).fieldOf("entries").codec();
   }

   public эС addWeightedBlockstate(йщ var1, int var2) {
      this.weightedStates.func_226313_a_(var1, var2);
      return this;
   }

   private эС(к8 var1) {
      this.weightedStates = var1;
   }

   @Override
   public йщ getBlockState(Random var1, цМ var2) {
      return (йщ)this.weightedStates.func_226318_b_(var1);
   }

   @Override
   protected Б8 getProviderType() {
      return Б8.WEIGHTED_STATE_PROVIDER;
   }
}
