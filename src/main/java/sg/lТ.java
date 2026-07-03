package sg;

import java.util.Random;

public class lТ extends Лм implements Ж弟, Ж0 {
   public lТ(щя$ф var1) {
      super(var1);
   }

   @Override
   public void grow(Oм var1, Random var2, цМ var3, йщ var4) {
      boolean var5 = false;
      boolean var6 = false;

      for (цМ var8 : цМ.getAllInBoxMutable(var3.add(-1, -1, -1), var3.add(1, 1, 1))) {
         йщ var9 = var1.getBlockState(var8);
         if (var9.isIn(Рщ.WARPED_NYLIUM)) {
            var6 = true;
         }

         if (var9.isIn(Рщ.CRIMSON_NYLIUM)) {
            var5 = true;
         }

         if (var6 && var5) {
            break;
         }
      }

      if (var6 && var5) {
         var1.setBlockState(var3, var2.nextBoolean() ? Рщ.WARPED_NYLIUM.getDefaultState() : Рщ.CRIMSON_NYLIUM.getDefaultState(), 3);
      } else if (var6) {
         var1.setBlockState(var3, Рщ.WARPED_NYLIUM.getDefaultState(), 3);
      } else if (var5) {
         var1.setBlockState(var3, Рщ.CRIMSON_NYLIUM.getDefaultState(), 3);
      }
   }

   @Override
   public boolean canGrow(O0 var1, цМ var2, йщ var3, boolean var4) {
      if (!var1.getBlockState(var2.up()).propagatesSkylightDown(var1, var2)) {
         return false;
      } else {
         for (цМ var6 : цМ.getAllInBoxMutable(var2.add(-1, -1, -1), var2.add(1, 1, 1))) {
            if (var1.getBlockState(var6).isIn(Еи.NYLIUM)) {
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public boolean canUseBonemeal(Вг var1, Random var2, цМ var3, йщ var4) {
      return true;
   }
}
