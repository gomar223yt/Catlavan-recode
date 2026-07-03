package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.function.Function;

public abstract class йэ implements Function {
   OptionalInt field_236705_b_;
   Codec field_236704_a_;

   protected static RecordCodecBuilder func_236706_a_() {
      return Codec.intRange(0, 80)
         .optionalFieldOf("min_clipped_height")
         .xmap(var0 -> var0.map(OptionalInt::of).orElse(OptionalInt.empty()), var0 -> var0.isPresent() ? Optional.of(var0.getAsInt()) : Optional.empty())
         .forGetter(var0 -> var0.field_236705_b_);
   }

   public abstract int func_230369_a_(int var1, int var2);

   public OptionalInt func_236710_c_() {
      return this.field_236705_b_;
   }

   public static void 衣3() {
      field_236704_a_ = 2У.FEATURE_SIZE_TYPE.dispatch(йэ::func_230370_b_, Oп::getCodec);
   }

   public йэ(OptionalInt var1) {
      this.field_236705_b_ = var1;
   }

   protected abstract Oп func_230370_b_();
}
