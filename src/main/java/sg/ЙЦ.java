package sg;

import com.mojang.serialization.Codec;
import java.util.Random;

public class ЙЦ extends нЧ implements МЖ {
   private static boolean func_236421_a_(西Б var0, цМ var1) {
      if (!var0.isAirBlock(var1)) {
         return true;
      } else {
         йщ var2 = var0.getBlockState(var1.down());
         return !var2.isIn(Рщ.NETHERRACK) && !var2.isIn(Рщ.WARPED_NYLIUM) && !var2.isIn(Рщ.WARPED_WART_BLOCK);
      }
   }

   public ЙЦ(Codec var1) {
      super(var1);
   }

   public static boolean func_236423_a_(西Б var0, Random var1, цМ var2, int var3, int var4, int var5) {
      if (func_236421_a_(var0, var2)) {
         return false;
      } else {
         func_236424_b_(var0, var1, var2, var3, var4, var5);
         return true;
      }
   }

   private static void func_236424_b_(西Б var0, Random var1, цМ var2, int var3, int var4, int var5) {
      цМ$Л var6 = new цМ$Л();

      for (int var7 = 0; var7 < var3 * var3; var7++) {
         var6.setPos(var2).move(УХ.nextInt(var1, -var3, var3), УХ.nextInt(var1, -var4, var4), УХ.nextInt(var1, -var3, var3));
         if (func_236420_a_(var0, var6) && !func_236421_a_(var0, var6)) {
            int var8 = УХ.nextInt(var1, 1, var5);
            if (var1.nextInt(6) == 0) {
               var8 *= 2;
            }

            if (var1.nextInt(5) == 0) {
               var8 = 1;
            }

            byte var9 = 17;
            byte var10 = 25;
            func_236422_a_(var0, var1, var6, var8, 17, 25);
         }
      }
   }

   public boolean func_241855_a(Яу var1, Га var2, Random var3, цМ var4, ЧП var5) {
      return func_236423_a_(var1, var3, var4, 8, 4, 8);
   }

   private static boolean func_236420_a_(西Б var0, цМ$Л var1) {
      do {
         var1.move(0, -1, 0);
         if (Вг.isOutsideBuildHeight(var1)) {
            return false;
         }
      } while (var0.getBlockState(var1).isAir());

      var1.move(0, 1, 0);
      return true;
   }

   public static void func_236422_a_(西Б var0, Random var1, цМ$Л var2, int var3, int var4, int var5) {
      for (int var6 = 1; var6 <= var3; var6++) {
         if (var0.isAirBlock(var2)) {
            if (var6 == var3 || !var0.isAirBlock(var2.up())) {
               var0.setBlockState(var2, (йщ)Рщ.TWISTING_VINES.getDefaultState().with(必х.AGE, Integer.valueOf(УХ.nextInt(var1, var4, var5))), 2);
               break;
            }

            var0.setBlockState(var2, Рщ.TWISTING_VINES_PLANT.getDefaultState(), 2);
         }

         var2.move(弟l.UP);
      }
   }
}
