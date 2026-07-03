package sg;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import java.util.Random;

public class пи extends нЧ implements МЖ {
   ImmutableList field_236274_a_;
   弟l[] field_236275_ac_;

   public пи(Codec var1) {
      super(var1);
   }

   public static void _Ж/* $VF was: 4Ж*/() {
      field_236274_a_ = ImmutableList.of(Рщ.BEDROCK, Рщ.NETHER_BRICKS, Рщ.NETHER_BRICK_FENCE, Рщ.NETHER_BRICK_STAIRS, Рщ.NETHER_WART, Рщ.CHEST, Рщ.SPAWNER);
      field_236275_ac_ = 弟l.values();
   }

   public boolean func_241855_a(Яу var1, Га var2, Random var3, цМ var4, вА var5) {
      boolean var6 = false;
      boolean var7 = var3.nextDouble() < 0.9;
      int var8 = var7 ? var5.func_242808_e().func_242259_a(var3) : 0;
      int var9 = var7 ? var5.func_242808_e().func_242259_a(var3) : 0;
      boolean var10 = var7 && var8 != 0 && var9 != 0;
      int var11 = var5.func_242807_d().func_242259_a(var3);
      int var12 = var5.func_242807_d().func_242259_a(var3);
      int var13 = Math.max(var11, var12);

      for (цМ var15 : цМ.getProximitySortedBoxPositionsIterator(var4, var11, 0, var12)) {
         if (var15.manhattanDistance(var4) > var13) {
            break;
         }

         if (func_236277_a_(var1, var15, var5)) {
            if (var10) {
               var6 = true;
               this.setBlockState(var1, var15, var5.func_242806_c());
            }

            цМ var16 = var15.add(var8, 0, var9);
            if (func_236277_a_(var1, var16, var5)) {
               var6 = true;
               this.setBlockState(var1, var16, var5.func_242804_b());
            }
         }
      }

      return var6;
   }

   private static boolean func_236277_a_(西Б var0, цМ var1, вА var2) {
      йщ var3 = var0.getBlockState(var1);
      if (var3.isIn(var2.func_242804_b().getBlock())) {
         return false;
      } else if (field_236274_a_.contains(var3.getBlock())) {
         return false;
      } else {
         for (弟l var7 : field_236275_ac_) {
            boolean var8 = var0.getBlockState(var1.offset(var7)).isAir();
            if (var8 && var7 != 弟l.UP || !var8 && var7 == 弟l.UP) {
               return false;
            }
         }

         return true;
      }
   }
}
