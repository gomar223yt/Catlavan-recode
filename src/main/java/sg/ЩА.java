package sg;

import com.mojang.datafixers.util.Function5;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Optional;
import java.util.Random;

public class ЩА implements Function5 {
   йщ outputState;
   рI inputPredicate;
   рI locationPredicate;
   Да field_237109_d_;
   ЛЛ outputNbt;
   Codec field_237108_a_;

   public йщ getOutputState() {
      return this.outputState;
   }

   public boolean func_237110_a_(йщ var1, йщ var2, цМ var3, цМ var4, цМ var5, Random var6) {
      return this.inputPredicate.test(var1, var6) && this.locationPredicate.test(var2, var6) && this.field_237109_d_.func_230385_a_(var3, var4, var5, var6);
   }

   public ЩА(рI var1, рI var2, Да var3, йщ var4, Optional var5) {
      this.inputPredicate = var1;
      this.locationPredicate = var2;
      this.field_237109_d_ = var3;
      this.outputState = var4;
      this.outputNbt = (ЛЛ)var5.orElse((ЛЛ)null);
   }

   public ЩА(рI var1, рI var2, йщ var3) {
      this(var1, var2, рЭ.field_237100_b_, var3, Optional.empty());
   }

   public ЛЛ getOutputNbt() {
      return this.outputNbt;
   }

   public ЩА(рI var1, рI var2, Да var3, йщ var4) {
      this(var1, var2, var3, var4, Optional.empty());
   }

   public static void ЦЮ() {
      field_237108_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  рI.field_237127_c_.fieldOf("input_predicate").forGetter(var0x -> var0x.inputPredicate),
                  рI.field_237127_c_.fieldOf("location_predicate").forGetter(var0x -> var0x.locationPredicate),
                  Да.field_237102_c_.optionalFieldOf("position_predicate", рЭ.field_237100_b_).forGetter(var0x -> var0x.field_237109_d_),
                  йщ.CODEC.fieldOf("output_state").forGetter(var0x -> var0x.outputState),
                  ЛЛ.CODEC.optionalFieldOf("output_nbt").forGetter(var0x -> Optional.ofNullable(var0x.outputNbt))
               )
               .apply(var0, ЩА::new)
      );
   }
}
