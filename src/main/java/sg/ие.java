package sg;

import java.util.List;
import java.util.Random;

public class ие extends 弟Ъ implements 1р {
   int steps;
   сЮ boundingBox;

   public ие(ЗД var1, ЛЛ var2) {
      super(1р.SHFC, var2);
      this.steps = var2.getInt("Steps");
   }

   public ие(int var1, сЮ var2, 弟l var3) {
      super(1р.SHFC, var1);
      this.setCoordBaseMode(var3);
      this.boundingBox = var2;
      this.steps = var3 != 弟l.NORTH && var3 != 弟l.SOUTH ? var2.getXSize() : var2.getZSize();
   }

   @Override
   protected void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      var1.putInt("Steps", this.steps);
   }

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      for (int var8 = 0; var8 < this.steps; var8++) {
         this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 0, 0, var8, var5);
         this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 1, 0, var8, var5);
         this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 2, 0, var8, var5);
         this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 3, 0, var8, var5);
         this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 4, 0, var8, var5);

         for (int var9 = 1; var9 <= 3; var9++) {
            this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 0, var9, var8, var5);
            this.setBlockState(var1, Рщ.CAVE_AIR.getDefaultState(), 1, var9, var8, var5);
            this.setBlockState(var1, Рщ.CAVE_AIR.getDefaultState(), 2, var9, var8, var5);
            this.setBlockState(var1, Рщ.CAVE_AIR.getDefaultState(), 3, var9, var8, var5);
            this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 4, var9, var8, var5);
         }

         this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 0, 4, var8, var5);
         this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 1, 4, var8, var5);
         this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 2, 4, var8, var5);
         this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 3, 4, var8, var5);
         this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 4, 4, var8, var5);
      }

      return true;
   }

   public static сЮ findPieceBox(List var0, Random var1, int var2, int var3, int var4, 弟l var5) {
      byte var6 = 3;
      сЮ var7 = сЮ.getComponentToAddBoundingBox(var2, var3, var4, -1, -1, 0, 5, 5, 4, var5);
      ыц var8 = ыц.findIntersecting(var0, var7);
      if (var8 == null) {
         return null;
      } else {
         if (var8.getBoundingBox().minY == var7.minY) {
            for (int var9 = 3; var9 >= 1; var9--) {
               var7 = сЮ.getComponentToAddBoundingBox(var2, var3, var4, -1, -1, 0, 5, 5, var9 - 1, var5);
               if (!var8.getBoundingBox().intersectsWith(var7)) {
                  return сЮ.getComponentToAddBoundingBox(var2, var3, var4, -1, -1, 0, 5, 5, var9, var5);
               }
            }
         }

         return null;
      }
   }
}
