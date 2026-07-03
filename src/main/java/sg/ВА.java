package sg;

import java.util.Random;

public abstract class ВА {
   public boolean attemptGrowTree(Oм var1, Га var2, цМ var3, йщ var4, Random var5) {
      ьу var6 = this.getTreeFeature(var5, this.hasNearbyFlora(var1, var3));
      if (var6 == null) {
         return false;
      } else {
         var1.setBlockState(var3, Рщ.AIR.getDefaultState(), 4);
         ((6Г)var6.config).forcePlacement();
         if (var6.func_242765_a(var1, var2, var5, var3)) {
            return true;
         } else {
            var1.setBlockState(var3, var4, 4);
            return false;
         }
      }
   }

   protected abstract ьу getTreeFeature(Random var1, boolean var2);

   private boolean hasNearbyFlora(西Б var1, цМ var2) {
      for (цМ var4 : цМ$Л.getAllInBoxMutable(var2.down().north(2).west(2), var2.up().south(2).east(2))) {
         if (var1.getBlockState(var4).isIn(Еи.FLOWERS)) {
            return true;
         }
      }

      return false;
   }
}
