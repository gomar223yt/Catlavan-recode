package sg;

import java.util.List;
import java.util.Random;

public class ьВ extends рО implements 1р {
   сЮ boundingBox;

   public ьВ(ЗД var1, ЛЛ var2) {
      super(1р.NESR, var2);
   }

   public ьВ(int var1, сЮ var2, 弟l var3) {
      super(1р.NESR, var1);
      this.setCoordBaseMode(var3);
      this.boundingBox = var2;
   }

   @Override
   public void buildComponent(ыц var1, List var2, Random var3) {
      this.getNextComponentZ((Пl)var1, var2, var3, 6, 2, false);
   }

   public static ьВ createPiece(List var0, int var1, int var2, int var3, int var4, 弟l var5) {
      сЮ var6 = сЮ.getComponentToAddBoundingBox(var1, var2, var3, -2, 0, 0, 7, 11, 7, var5);
      return isAboveGround(var6) && ыц.findIntersecting(var0, var6) == null ? new ьВ(var4, var6, var5) : null;
   }

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      this.fillWithBlocks(var1, var5, 0, 0, 0, 6, 1, 6, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 2, 0, 6, 10, 6, Рщ.AIR.getDefaultState(), Рщ.AIR.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 2, 0, 1, 8, 0, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 5, 2, 0, 6, 8, 0, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 2, 1, 0, 8, 6, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 6, 2, 1, 6, 8, 6, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 1, 2, 6, 5, 8, 6, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      йщ var8 = (йщ)((йщ)Рщ.NETHER_BRICK_FENCE.getDefaultState().with(ХХ.WEST, Boolean.valueOf(true))).with(ХХ.EAST, Boolean.valueOf(true));
      йщ var9 = (йщ)((йщ)Рщ.NETHER_BRICK_FENCE.getDefaultState().with(ХХ.NORTH, Boolean.valueOf(true))).with(ХХ.SOUTH, Boolean.valueOf(true));
      this.fillWithBlocks(var1, var5, 0, 3, 2, 0, 5, 4, var9, var9, false);
      this.fillWithBlocks(var1, var5, 6, 3, 2, 6, 5, 2, var9, var9, false);
      this.fillWithBlocks(var1, var5, 6, 3, 4, 6, 5, 4, var9, var9, false);
      this.setBlockState(var1, Рщ.NETHER_BRICKS.getDefaultState(), 5, 2, 5, var5);
      this.fillWithBlocks(var1, var5, 4, 2, 5, 4, 3, 5, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 3, 2, 5, 3, 4, 5, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 2, 2, 5, 2, 5, 5, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 1, 2, 5, 1, 6, 5, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 1, 7, 1, 5, 7, 4, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 6, 8, 2, 6, 8, 4, Рщ.AIR.getDefaultState(), Рщ.AIR.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 2, 6, 0, 4, 8, 0, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 2, 5, 0, 4, 5, 0, var8, var8, false);

      for (int var10 = 0; var10 <= 6; var10++) {
         for (int var11 = 0; var11 <= 6; var11++) {
            this.replaceAirAndLiquidDownwards(var1, Рщ.NETHER_BRICKS.getDefaultState(), var10, -1, var11, var5);
         }
      }

      return true;
   }
}
