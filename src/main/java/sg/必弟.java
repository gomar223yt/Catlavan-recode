package sg;

import java.util.Random;

public class 必弟 extends Лм implements Ж弟, Ж0 {
   protected 必弟(щя$ф var1) {
      super(var1);
   }

   @Override
   public boolean canGrow(O0 var1, цМ var2, йщ var3, boolean var4) {
      return var1.getBlockState(var2.up()).isAir();
   }

   private static boolean isDarkEnough(йщ var0, да var1, цМ var2) {
      цМ var3 = var2.up();
      йщ var4 = var1.getBlockState(var3);
      int var5 = АЩ.func_215613_a(var1, var0, var2, var4, var3, 弟l.UP, var4.getOpacity(var1, var3));
      return var5 < var1.getMaxLightLevel();
   }

   @Override
   public void grow(Oм var1, Random var2, цМ var3, йщ var4) {
      йщ var5 = var1.getBlockState(var3);
      цМ var6 = var3.up();
      if (var5.isIn(Рщ.CRIMSON_NYLIUM)) {
         ЬЭ.func_236325_a_(var1, var2, var6, ез.CRIMSON_FOREST_VEGETATION_CONFIG, 3, 1);
      } else if (var5.isIn(Рщ.WARPED_NYLIUM)) {
         ЬЭ.func_236325_a_(var1, var2, var6, ез.WARPED_FOREST_VEGETATION_CONFIG, 3, 1);
         ЬЭ.func_236325_a_(var1, var2, var6, ез.NETHER_SPROUTS_CONFIG, 3, 1);
         if (var2.nextInt(8) == 0) {
            ЙЦ.func_236423_a_(var1, var2, var6, 3, 1, 2);
         }
      }
   }

   @Override
   public boolean canUseBonemeal(Вг var1, Random var2, цМ var3, йщ var4) {
      return true;
   }

   @Override
   public void randomTick(йщ var1, Oм var2, цМ var3, Random var4) {
      if (!isDarkEnough(var1, var2, var3)) {
         var2.setBlockState(var3, Рщ.NETHERRACK.getDefaultState());
      }
   }
}
