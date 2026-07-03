package sg;

import java.util.List;
import java.util.Random;

public class ып extends рО implements 1р {
   сЮ boundingBox;

   public static ып createPiece(List var0, int var1, int var2, int var3, 弟l var4, int var5) {
      сЮ var6 = сЮ.getComponentToAddBoundingBox(var1, var2, var3, -1, -7, 0, 5, 14, 10, var4);
      return isAboveGround(var6) && ыц.findIntersecting(var0, var6) == null ? new ып(var5, var6, var4) : null;
   }

   public ып(ЗД var1, ЛЛ var2) {
      super(1р.NECCS, var2);
   }

   @Override
   public void buildComponent(ыц var1, List var2, Random var3) {
      this.getNextComponentNormal((Пl)var1, var2, var3, 1, 0, true);
   }

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      йщ var8 = (йщ)Рщ.NETHER_BRICK_STAIRS.getDefaultState().with(у1.FACING, 弟l.SOUTH);
      йщ var9 = (йщ)((йщ)Рщ.NETHER_BRICK_FENCE.getDefaultState().with(ХХ.NORTH, Boolean.valueOf(true))).with(ХХ.SOUTH, Boolean.valueOf(true));

      for (int var10 = 0; var10 <= 9; var10++) {
         int var11 = Math.max(1, 7 - var10);
         int var12 = Math.min(Math.max(var11 + 5, 14 - var10), 13);
         int var13 = var10;
         this.fillWithBlocks(var1, var5, 0, 0, var10, 4, var11, var10, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
         this.fillWithBlocks(var1, var5, 1, var11 + 1, var10, 3, var12 - 1, var10, Рщ.AIR.getDefaultState(), Рщ.AIR.getDefaultState(), false);
         if (var10 <= 6) {
            this.setBlockState(var1, var8, 1, var11 + 1, var10, var5);
            this.setBlockState(var1, var8, 2, var11 + 1, var10, var5);
            this.setBlockState(var1, var8, 3, var11 + 1, var10, var5);
         }

         this.fillWithBlocks(var1, var5, 0, var12, var10, 4, var12, var10, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
         this.fillWithBlocks(
            var1, var5, 0, var11 + 1, var10, 0, var12 - 1, var10, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false
         );
         this.fillWithBlocks(
            var1, var5, 4, var11 + 1, var10, 4, var12 - 1, var10, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false
         );
         if ((var10 & 1) == 0) {
            this.fillWithBlocks(var1, var5, 0, var11 + 2, var10, 0, var11 + 3, var10, var9, var9, false);
            this.fillWithBlocks(var1, var5, 4, var11 + 2, var10, 4, var11 + 3, var10, var9, var9, false);
         }

         for (int var14 = 0; var14 <= 4; var14++) {
            this.replaceAirAndLiquidDownwards(var1, Рщ.NETHER_BRICKS.getDefaultState(), var14, -1, var13, var5);
         }
      }

      return true;
   }

   public ып(int var1, сЮ var2, 弟l var3) {
      super(1р.NECCS, var1);
      this.setCoordBaseMode(var3);
      this.boundingBox = var2;
   }
}
