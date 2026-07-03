package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Sets;
import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.Set;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class оЗ extends Чщ implements ют$西 {
   Supplier biome;
   Codec field_235260_e_;

   @Override
   public 1У getNoiseBiome(int var1, int var2, int var3) {
      return (1У)this.biome.get();
   }

   public оЗ(Supplier var1) {
      super(ImmutableList.of((1У)var1.get()));
      this.biome = var1;
   }

   @Override
   public Set getBiomes(int var1, int var2, int var3, int var4) {
      return Sets.newHashSet(new 1У[]{(1У)this.biome.get()});
   }

   public оЗ(1У var1) {
      this(() -> var1);
   }

   @Override
   public Чщ getBiomeProvider(long var1) {
      return this;
   }

   public static void Фм() {
      field_235260_e_ = 1У.BIOME_CODEC.fieldOf("biome").xmap(оЗ::new, var0 -> var0.biome).stable().codec();
   }

   @Override
   protected Codec getBiomeProviderCodec() {
      return field_235260_e_;
   }

   @Override
   public цМ findBiomePosition(int var1, int var2, int var3, int var4, int var5, Predicate var6, Random var7, boolean var8) {
      if (var6.test((1У)this.biome.get())) {
         return var8 ? new цМ(var1, var2, var3) : new цМ(var1 - var4 + var7.nextInt(var4 * 2 + 1), var2, var3 - var4 + var7.nextInt(var4 * 2 + 1));
      } else {
         return null;
      }
   }
}
