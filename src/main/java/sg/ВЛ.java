package sg;

import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.util.Either;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Supplier;

public class ВЛ extends Чщ implements ют$西 {
   Optional netherProviderPreset;
   long seed;
   т1 temperatureNoise;
   т1 humidityNoise;
   т1 altitudeNoise;
   т1 weirdnessNoise;
   53 temperatureNoiseMixer;
   53 humidityNoiseMixer;
   53 altitudeNoiseMixer;
   53 weirdnessNoiseMixer;
   List biomeAttributes;
   boolean useHeightForNoise;
   static т1 DEFAULT_NOISE;
   MapCodec PACKET_CODEC;
   static Codec CODEC;

   private Optional getDefaultBuilder() {
      return this.netherProviderPreset.map(var1 -> new мА((Вl)var1.getSecond(), (2У)var1.getFirst(), this.seed));
   }

   private ВЛ(long var1, List var3, т1 var4, т1 var5, т1 var6, т1 var7, Optional var8) {
      super(var3.stream().map(Pair::getSecond));
      this.seed = var1;
      this.netherProviderPreset = var8;
      this.temperatureNoise = var4;
      this.humidityNoise = var5;
      this.altitudeNoise = var6;
      this.weirdnessNoise = var7;
      this.temperatureNoiseMixer = 53.func_242930_a(new Ъ9(var1), var4.getNumberOfOctaves(), var4.getAmplitudes());
      this.humidityNoiseMixer = 53.func_242930_a(new Ъ9(var1 + 1L), var5.getNumberOfOctaves(), var5.getAmplitudes());
      this.altitudeNoiseMixer = 53.func_242930_a(new Ъ9(var1 + 2L), var6.getNumberOfOctaves(), var6.getAmplitudes());
      this.weirdnessNoiseMixer = 53.func_242930_a(new Ъ9(var1 + 3L), var7.getNumberOfOctaves(), var7.getAmplitudes());
      this.biomeAttributes = var3;
      this.useHeightForNoise = false;
   }

   @Override
   public 1У getNoiseBiome(int var1, int var2, int var3) {
      int var4 = this.useHeightForNoise ? var2 : 0;
      1У$м var5 = new 1У$м(
         (float)this.temperatureNoiseMixer.func_237211_a_((double)var1, (double)var4, (double)var3),
         (float)this.humidityNoiseMixer.func_237211_a_((double)var1, (double)var4, (double)var3),
         (float)this.altitudeNoiseMixer.func_237211_a_((double)var1, (double)var4, (double)var3),
         (float)this.weirdnessNoiseMixer.func_237211_a_((double)var1, (double)var4, (double)var3),
         0.0F
      );
      return this.biomeAttributes
         .stream()
         .min(Comparator.comparing(var1x -> ((1У$м)var1x.getFirst()).getAttributeDifference(var5)))
         .map(Pair::getSecond)
         .map(Supplier::get)
         .orElse(б8.THE_VOID);
   }

   public static void ыу() {
      DEFAULT_NOISE = new т1(-7, ImmutableList.of(1.0, 1.0));
      PACKET_CODEC = RecordCodecBuilder.mapCodec(
         var0 -> var0.group(
                  Codec.LONG.fieldOf("seed").forGetter(var0x -> var0x.seed),
                  RecordCodecBuilder.create(
                        var0x -> var0x.group(
                                 1У$м.CODEC.fieldOf("parameters").forGetter(Pair::getFirst), 1У.BIOME_CODEC.fieldOf("biome").forGetter(Pair::getSecond)
                              )
                              .apply(var0x, Pair::of)
                     )
                     .listOf()
                     .fieldOf("biomes")
                     .forGetter(var0x -> var0x.biomeAttributes),
                  т1.CODEC.fieldOf("temperature_noise").forGetter(var0x -> var0x.temperatureNoise),
                  т1.CODEC.fieldOf("humidity_noise").forGetter(var0x -> var0x.humidityNoise),
                  т1.CODEC.fieldOf("altitude_noise").forGetter(var0x -> var0x.altitudeNoise),
                  т1.CODEC.fieldOf("weirdness_noise").forGetter(var0x -> var0x.weirdnessNoise)
               )
               .apply(var0, ВЛ::new)
      );
      CODEC = Codec.mapEither(мА.CODEC, PACKET_CODEC)
         .xmap(
            var0 -> (ВЛ)var0.map(мА::build, Function.identity()),
            var0 -> var0.getDefaultBuilder().<Either>map(Either::left).orElseGet(() -> Either.right(var0))
         )
         .codec();
   }

   @Override
   protected Codec getBiomeProviderCodec() {
      return CODEC;
   }

   public boolean isDefaultPreset(long var1) {
      return this.seed == var1
         && this.netherProviderPreset.isPresent()
         && Objects.equals(((Pair)this.netherProviderPreset.get()).getSecond(), Вl.DEFAULT_NETHER_PROVIDER_PRESET);
   }

   private ВЛ(long var1, List var3, т1 var4, т1 var5, т1 var6, т1 var7) {
      this(var1, var3, var4, var5, var6, var7, Optional.empty());
   }

   @Override
   public Чщ getBiomeProvider(long var1) {
      return new ВЛ(var1, this.biomeAttributes, this.temperatureNoise, this.humidityNoise, this.altitudeNoise, this.weirdnessNoise, this.netherProviderPreset);
   }

   private ВЛ(long var1, List var3, Optional var4) {
      this(var1, var3, DEFAULT_NOISE, DEFAULT_NOISE, DEFAULT_NOISE, DEFAULT_NOISE, var4);
   }
}
