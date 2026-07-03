package sg;

import java.util.List;
import java.util.Random;

public class Жц extends рО implements 1р {
   сЮ boundingBox;

   @Override
   public void buildComponent(ыц var1, List var2, Random var3) {
      this.getNextComponentNormal((Пl)var1, var2, var3, 1, 3, false);
   }

   public static Жц createPiece(List var0, Random var1, int var2, int var3, int var4, 弟l var5, int var6) {
      сЮ var7 = сЮ.getComponentToAddBoundingBox(var2, var3, var4, -1, -3, 0, 5, 10, 19, var5);
      return isAboveGround(var7) && ыц.findIntersecting(var0, var7) == null ? new Жц(var6, var1, var7, var5) : null;
   }

   public Жц(int var1, Random var2, сЮ var3, 弟l var4) {
      super(1р.NEBS, var1);
      this.setCoordBaseMode(var4);
      this.boundingBox = var3;
   }

   public Жц(ЗД var1, ЛЛ var2) {
      super(1р.NEBS, var2);
   }

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      this.fillWithBlocks(var1, var5, 0, 3, 0, 4, 4, 18, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 1, 5, 0, 3, 7, 18, Рщ.AIR.getDefaultState(), Рщ.AIR.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 5, 0, 0, 5, 18, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 4, 5, 0, 4, 5, 18, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 2, 0, 4, 2, 5, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 2, 13, 4, 2, 18, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 0, 0, 4, 1, 3, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 0, 15, 4, 1, 18, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);

      for (int var8 = 0; var8 <= 4; var8++) {
         for (int var9 = 0; var9 <= 2; var9++) {
            this.replaceAirAndLiquidDownwards(var1, Рщ.NETHER_BRICKS.getDefaultState(), var8, -1, var9, var5);
            this.replaceAirAndLiquidDownwards(var1, Рщ.NETHER_BRICKS.getDefaultState(), var8, -1, 18 - var9, var5);
         }
      }

      йщ var11 = (йщ)((йщ)Рщ.NETHER_BRICK_FENCE.getDefaultState().with(ХХ.NORTH, Boolean.valueOf(true))).with(ХХ.SOUTH, Boolean.valueOf(true));
      йщ var12 = (йщ)var11.with(ХХ.EAST, Boolean.valueOf(true));
      йщ var10 = (йщ)var11.with(ХХ.WEST, Boolean.valueOf(true));
      this.fillWithBlocks(var1, var5, 0, 1, 1, 0, 4, 1, var12, var12, false);
      this.fillWithBlocks(var1, var5, 0, 3, 4, 0, 4, 4, var12, var12, false);
      this.fillWithBlocks(var1, var5, 0, 3, 14, 0, 4, 14, var12, var12, false);
      this.fillWithBlocks(var1, var5, 0, 1, 17, 0, 4, 17, var12, var12, false);
      this.fillWithBlocks(var1, var5, 4, 1, 1, 4, 4, 1, var10, var10, false);
      this.fillWithBlocks(var1, var5, 4, 3, 4, 4, 4, 4, var10, var10, false);
      this.fillWithBlocks(var1, var5, 4, 3, 14, 4, 4, 14, var10, var10, false);
      this.fillWithBlocks(var1, var5, 4, 1, 17, 4, 4, 17, var10, var10, false);
      return true;
   }
}
