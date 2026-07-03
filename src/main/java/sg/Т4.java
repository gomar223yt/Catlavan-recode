package sg;

import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Decoder;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Encoder;

class Т4 implements Encoder, Decoder, Codec {
   Codec val$p_234008_0_;

   Т4(Codec var1) {
      this.val$p_234008_0_ = var1;
      super();
   }

   public DataResult decode(DynamicOps var1, Object var2) {
      Dynamic var3 = new Dynamic(var1, var2);
      return var3.get("data")
         .flatMap(this.val$p_234008_0_::parse)
         .map(var1x -> new _В(var1x, var3.get("weight").asInt(1)))
         .map(var1x -> Pair.of(var1x, var1.empty()));
   }

   public DataResult encode(_В var1, DynamicOps var2, Object var3) {
      return var2.mapBuilder()
         .add("weight", var2.createInt(var1.field_220652_c))
         .add("data", this.val$p_234008_0_.encodeStart(var2, var1.field_220651_b))
         .build(var3);
   }
}
