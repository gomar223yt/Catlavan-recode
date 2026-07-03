package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import com.mojang.datafixers.util.Function3;
import com.mojang.datafixers.util.Pair;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Supplier;

public class Вl implements Function {
   Function3 netherProviderFunction;
   Map PRESETS;
   Вl DEFAULT_NETHER_PROVIDER_PRESET;
   до id;

   public ВЛ build(2У var1, long var2) {
      return (ВЛ)this.netherProviderFunction.apply(this, var1, var2);
   }

   public static void дЗ() {
      PRESETS = Maps.newHashMap();
      DEFAULT_NETHER_PROVIDER_PRESET = new Вl(
         new до("nether"),
         (var0, var1, var2) -> new ВЛ(
               var2,
               ImmutableList.of(
                  Pair.of(new 1У$м(0.0F, 0.0F, 0.0F, 0.0F, 0.0F), (Supplier<1У>)() -> (1У)var1.getOrThrow(Бк.NETHER_WASTES)),
                  Pair.of(new 1У$м(0.0F, -0.5F, 0.0F, 0.0F, 0.0F), (Supplier<1У>)() -> (1У)var1.getOrThrow(Бк.SOUL_SAND_VALLEY)),
                  Pair.of(new 1У$м(0.4F, 0.0F, 0.0F, 0.0F, 0.0F), (Supplier<1У>)() -> (1У)var1.getOrThrow(Бк.CRIMSON_FOREST)),
                  Pair.of(new 1У$м(0.0F, 0.5F, 0.0F, 0.0F, 0.375F), (Supplier<1У>)() -> (1У)var1.getOrThrow(Бк.WARPED_FOREST)),
                  Pair.of(new 1У$м(-0.5F, 0.0F, 0.0F, 0.0F, 0.175F), (Supplier<1У>)() -> (1У)var1.getOrThrow(Бк.BASALT_DELTAS))
               ),
               Optional.of(Pair.of(var1, var0))
            )
      );
   }

   public Вl(до var1, Function3 var2) {
      this.id = var1;
      this.netherProviderFunction = var2;
      PRESETS.put(var1, this);
   }
}
