package sg;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import java.util.Random;

public class Кы extends нЧ implements МЖ {
   ImmutableList field_236245_a_;

   private static цМ func_236246_a_(西Б var0, int var1, цМ$Л var2, int var3) {
      while (var2.getY() > 1 && var3 > 0) {
         var3--;
         if (func_242762_a(var0, var1, var2)) {
            return var2;
         }

         var2.move(弟l.DOWN);
      }

      return null;
   }

   private static boolean func_236247_a_(西Б var0, int var1, цМ var2) {
      йщ var3 = var0.getBlockState(var2);
      return var3.isAir() || var3.isIn(Рщ.LAVA) && var2.getY() <= var1;
   }

   public static void юЕ() {
      field_236245_a_ = ImmutableList.of(
         Рщ.LAVA,
         Рщ.BEDROCK,
         Рщ.MAGMA_BLOCK,
         Рщ.SOUL_SAND,
         Рщ.NETHER_BRICKS,
         Рщ.NETHER_BRICK_FENCE,
         Рщ.NETHER_BRICK_STAIRS,
         Рщ.NETHER_WART,
         Рщ.CHEST,
         Рщ.SPAWNER
      );
   }

   public Кы(Codec var1) {
      super(var1);
   }

   private boolean func_236248_a_(西Б var1, int var2, цМ var3, int var4, int var5) {
      boolean var6 = false;

      for (цМ var8 : цМ.getAllInBoxMutable(var3.getX() - var5, var3.getY(), var3.getZ() - var5, var3.getX() + var5, var3.getY(), var3.getZ() + var5)) {
         int var9 = var8.manhattanDistance(var3);
         цМ var10 = func_236247_a_(var1, var2, var8) ? func_236246_a_(var1, var2, var8.toMutable(), var9) : func_236249_a_(var1, var8.toMutable(), var9);
         if (var10 != null) {
            int var11 = var4 - var9 / 2;

            for (цМ$Л var12 = var10.toMutable(); var11 >= 0; var11--) {
               if (func_236247_a_(var1, var2, var12)) {
                  this.setBlockState(var1, var12, Рщ.BASALT.getDefaultState());
                  var12.move(弟l.UP);
                  var6 = true;
               } else {
                  if (!var1.getBlockState(var12).isIn(Рщ.BASALT)) {
                     break;
                  }

                  var12.move(弟l.UP);
               }
            }
         }
      }

      return var6;
   }

   private static boolean func_242762_a(西Б var0, int var1, цМ$Л var2) {
      if (!func_236247_a_(var0, var1, var2)) {
         return false;
      } else {
         йщ var3 = var0.getBlockState(var2.move(弟l.DOWN));
         var2.move(弟l.UP);
         return !var3.isAir() && !field_236245_a_.contains(var3.getBlock());
      }
   }

   private static цМ func_236249_a_(西Б var0, цМ$Л var1, int var2) {
      while (var1.getY() < var0.getHeight() && var2 > 0) {
         var2--;
         йщ var3 = var0.getBlockState(var1);
         if (field_236245_a_.contains(var3.getBlock())) {
            return null;
         }

         if (var3.isAir()) {
            return var1;
         }

         var1.move(弟l.UP);
      }

      return null;
   }

   public boolean func_241855_a(Яу var1, Га var2, Random var3, цМ var4, яп var5) {
      int var6 = var2.func_230356_f_();
      if (!func_242762_a(var1, var6, var4.toMutable())) {
         return false;
      } else {
         int var7 = var5.func_242795_b().func_242259_a(var3);
         boolean var8 = var3.nextFloat() < 0.9F;
         int var9 = Math.min(var7, var8 ? 5 : 8);
         int var10 = var8 ? 50 : 15;
         boolean var11 = false;

         for (цМ var13 : цМ.getRandomPositions(
            var3, var10, var4.getX() - var9, var4.getY(), var4.getZ() - var9, var4.getX() + var9, var4.getY(), var4.getZ() + var9
         )) {
            int var14 = var7 - var13.manhattanDistance(var4);
            if (var14 >= 0) {
               var11 |= this.func_236248_a_(var1, var6, var13, var14, var5.func_242794_am_().func_242259_a(var3));
            }
         }

         return var11;
      }
   }
}
