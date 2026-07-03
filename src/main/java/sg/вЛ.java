package sg;

import com.google.common.collect.ImmutableSet;
import com.mojang.serialization.Codec;
import java.util.BitSet;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class вЛ extends Дl implements Function {
   Set carvableBlocks = ImmutableSet.of(
      Рщ.STONE,
      Рщ.GRANITE,
      Рщ.DIORITE,
      Рщ.ANDESITE,
      Рщ.DIRT,
      Рщ.COARSE_DIRT,
      new Лм[]{
         Рщ.PODZOL,
         Рщ.GRASS_BLOCK,
         Рщ.NETHERRACK,
         Рщ.SOUL_SAND,
         Рщ.SOUL_SOIL,
         Рщ.CRIMSON_NYLIUM,
         Рщ.WARPED_NYLIUM,
         Рщ.NETHER_WART_BLOCK,
         Рщ.WARPED_WART_BLOCK,
         Рщ.BASALT,
         Рщ.BLACKSTONE
      }
   );
   Set carvableFluids = ImmutableSet.of(яЙ.LAVA, яЙ.WATER);
   Сй LAVA;
   йщ CAVE_AIR;
   int maxHeight;

   @Override
   protected float func_230359_a_(Random var1) {
      return (var1.nextFloat() * 2.0F + var1.nextFloat()) * 2.0F;
   }

   @Override
   protected int func_230357_a_() {
      return 10;
   }

   public вЛ(Codec var1) {
      super(var1, 128);
   }

   @Override
   protected boolean func_230358_a_(
      чы var1,
      Function var2,
      BitSet var3,
      Random var4,
      цМ$Л var5,
      цМ$Л var6,
      цМ$Л var7,
      int var8,
      int var9,
      int var10,
      int var11,
      int var12,
      int var13,
      int var14,
      int var15,
      MutableBoolean var16
   ) {
      int var17 = var13 | var15 << 4 | var14 << 8;
      if (var3.get(var17)) {
         return false;
      } else {
         var3.set(var17);
         var5.setPos(var11, var14, var12);
         if (this.isCarvable(var1.getBlockState(var5))) {
            йщ var18;
            if (var14 <= 31) {
               var18 = LAVA.getBlockState();
            } else {
               var18 = CAVE_AIR;
            }

            var1.setBlockState(var5, var18, false);
            return true;
         } else {
            return false;
         }
      }
   }

   @Override
   protected int func_230361_b_(Random var1) {
      return var1.nextInt(this.maxHeight);
   }

   @Override
   protected double func_230360_b_() {
      return 5.0;
   }
}
