package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Optional;
import java.util.function.Function;

final class мА implements Function {
   2У lookupRegistry;
   Вl preset;
   long seed;
   MapCodec CODEC;

   public 2У getLookupRegistry() {
      return this.lookupRegistry;
   }

   private мА(Вl var1, 2У var2, long var3) {
      this.preset = var1;
      this.lookupRegistry = var2;
      this.seed = var3;
   }

   public Вl getPreset() {
      return this.preset;
   }

   public ВЛ build() {
      return this.preset.build(this.lookupRegistry, this.seed);
   }

   public long getSeed() {
      return this.seed;
   }

   public static void _щ/* $VF was: 5щ*/() {
      CODEC = RecordCodecBuilder.mapCodec(
         var0 -> var0.group(
                  до.CODEC
                     .flatXmap(
                        var0x -> Optional.ofNullable((Вl)Вl.PRESETS.get(var0x))
                              .<DataResult>map(DataResult::success)
                              .orElseGet(() -> DataResult.error("Unknown preset: " + var0x)),
                        var0x -> DataResult.success(var0x.id)
                     )
                     .fieldOf("preset")
                     .stable()
                     .forGetter(мА::getPreset),
                  ьЗ.getLookUpCodec(2У.BIOME_KEY).forGetter(мА::getLookupRegistry),
                  Codec.LONG.fieldOf("seed").stable().forGetter(мА::getSeed)
               )
               .apply(var0, var0.stable(мА::new))
      );
   }
}
