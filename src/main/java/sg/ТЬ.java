package sg;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

public class ТЬ implements Function {
   Map field_236193_d_;
   4я field_236194_e_;
   static ImmutableMap field_236191_b_;
   static 4я field_236192_c_;
   Codec field_236190_a_;

   public Map func_236195_a_() {
      return this.field_236193_d_;
   }

   public 4я func_236199_b_() {
      return this.field_236194_e_;
   }

   public ТЬ(Optional var1, Map var2) {
      this.field_236194_e_ = (4я)var1.orElse((4я)null);
      this.field_236193_d_ = var2;
   }

   public у7 func_236197_a_(Гь var1) {
      return (у7)this.field_236193_d_.get(var1);
   }

   public ТЬ(boolean var1) {
      this.field_236193_d_ = Maps.newHashMap(field_236191_b_);
      this.field_236194_e_ = var1 ? field_236192_c_ : null;
   }

   public static void дЖ() {
      field_236190_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  4я.field_236656_a_.optionalFieldOf("stronghold").forGetter(var0x -> Optional.ofNullable(var0x.field_236194_e_)),
                  Codec.simpleMap(2У.STRUCTURE_FEATURE, у7.field_236664_a_, 2У.STRUCTURE_FEATURE)
                     .fieldOf("structures")
                     .forGetter(var0x -> var0x.field_236193_d_)
               )
               .apply(var0, ТЬ::new)
      );
      field_236191_b_ = ImmutableMap.builder()
         .put(Гь.field_236381_q_, new у7(32, 8, 10387312))
         .put(Гь.field_236370_f_, new у7(32, 8, 14357617))
         .put(Гь.field_236371_g_, new у7(32, 8, 14357618))
         .put(Гь.field_236369_e_, new у7(32, 8, 14357619))
         .put(Гь.field_236374_j_, new у7(32, 8, 14357620))
         .put(Гь.field_236366_b_, new у7(32, 8, 165745296))
         .put(Гь.field_236375_k_, new у7(1, 0, 0))
         .put(Гь.field_236376_l_, new у7(32, 5, 10387313))
         .put(Гь.field_236379_o_, new у7(20, 11, 10387313))
         .put(Гь.field_236368_d_, new у7(80, 20, 10387319))
         .put(Гь.field_236380_p_, new у7(1, 0, 0))
         .put(Гь.field_236367_c_, new у7(1, 0, 0))
         .put(Гь.field_236372_h_, new у7(40, 15, 34222645))
         .put(Гь.field_236373_i_, new у7(24, 4, 165745295))
         .put(Гь.field_236377_m_, new у7(20, 8, 14357621))
         .put(Гь.field_236383_s_, new у7(27, 4, 30084232))
         .put(Гь.field_236378_n_, new у7(27, 4, 30084232))
         .put(Гь.field_236382_r_, new у7(2, 1, 14357921))
         .build();

      for (Гь var1 : 2У.STRUCTURE_FEATURE) {
         if (!field_236191_b_.containsKey(var1)) {
            throw new IllegalStateException("Structure feature without default settings: " + 2У.STRUCTURE_FEATURE.getKey(var1));
         }
      }

      field_236192_c_ = new 4я(32, 3, 128);
   }
}
