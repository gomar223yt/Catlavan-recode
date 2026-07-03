package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.function.Supplier;

public class КЖ extends Чщ implements ют$西 {
   int biomeScale;
   Codec CODEC;
   List biomes;
   int biomeScaleShift;

   @Override
   protected Codec getBiomeProviderCodec() {
      return CODEC;
   }

   public КЖ(List var1, int var2) {
      super(var1.stream());
      this.biomes = var1;
      this.biomeScaleShift = var2 + 2;
      this.biomeScale = var2;
   }

   public static void Бl() {
      CODEC = RecordCodecBuilder.create(
         var0 -> var0.group(
                  1У.BIOMES_CODEC.fieldOf("biomes").forGetter(var0x -> var0x.biomes),
                  Codec.intRange(0, 62).fieldOf("scale").orElse(2).forGetter(var0x -> var0x.biomeScale)
               )
               .apply(var0, КЖ::new)
      );
   }

   @Override
   public Чщ getBiomeProvider(long var1) {
      return this;
   }

   @Override
   public 1У getNoiseBiome(int var1, int var2, int var3) {
      return (1У)((Supplier)this.biomes.get(Math.floorMod((var1 >> this.biomeScaleShift) + (var3 >> this.biomeScaleShift), this.biomes.size()))).get();
   }
}
