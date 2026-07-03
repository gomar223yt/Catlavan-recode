package sg;

import java.util.Random;

public abstract class Ьу extends ВА implements щя$ж {
   public boolean growBigTree(Oм var1, Га var2, цМ var3, йщ var4, Random var5, int var6, int var7) {
      ьу var8 = this.getHugeTreeFeature(var5);
      if (var8 == null) {
         return false;
      } else {
         ((6Г)var8.config).forcePlacement();
         йщ var9 = Рщ.AIR.getDefaultState();
         var1.setBlockState(var3.add(var6, 0, var7), var9, 4);
         var1.setBlockState(var3.add(var6 + 1, 0, var7), var9, 4);
         var1.setBlockState(var3.add(var6, 0, var7 + 1), var9, 4);
         var1.setBlockState(var3.add(var6 + 1, 0, var7 + 1), var9, 4);
         if (var8.func_242765_a(var1, var2, var5, var3.add(var6, 0, var7))) {
            return true;
         } else {
            var1.setBlockState(var3.add(var6, 0, var7), var4, 4);
            var1.setBlockState(var3.add(var6 + 1, 0, var7), var4, 4);
            var1.setBlockState(var3.add(var6, 0, var7 + 1), var4, 4);
            var1.setBlockState(var3.add(var6 + 1, 0, var7 + 1), var4, 4);
            return false;
         }
      }
   }

   protected abstract ьу getHugeTreeFeature(Random var1);

   public static boolean canBigTreeSpawnAt(йщ var0, O0 var1, цМ var2, int var3, int var4) {
      Лм var5 = var0.getBlock();
      return var5 == var1.getBlockState(var2.add(var3, 0, var4)).getBlock()
         && var5 == var1.getBlockState(var2.add(var3 + 1, 0, var4)).getBlock()
         && var5 == var1.getBlockState(var2.add(var3, 0, var4 + 1)).getBlock()
         && var5 == var1.getBlockState(var2.add(var3 + 1, 0, var4 + 1)).getBlock();
   }

   @Override
   public boolean attemptGrowTree(Oм var1, Га var2, цМ var3, йщ var4, Random var5) {
      for (int var6 = 0; var6 >= -1; var6--) {
         for (int var7 = 0; var7 >= -1; var7--) {
            if (canBigTreeSpawnAt(var4, var1, var3, var6, var7)) {
               return this.growBigTree(var1, var2, var3, var4, var5, var6, var7);
            }
         }
      }

      return super.attemptGrowTree(var1, var2, var3, var4, var5);
   }
}
