package sg;

import java.util.List;
import java.util.Random;

public class КЛ extends рО implements 1р {
   сЮ boundingBox;

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      this.fillWithBlocks(var1, var5, 0, 0, 0, 6, 1, 6, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 2, 0, 6, 7, 6, Рщ.AIR.getDefaultState(), Рщ.AIR.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 2, 0, 1, 6, 0, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 2, 6, 1, 6, 6, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 5, 2, 0, 6, 6, 0, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 5, 2, 6, 6, 6, 6, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 2, 0, 0, 6, 1, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 2, 5, 0, 6, 6, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 6, 2, 0, 6, 6, 1, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 6, 2, 5, 6, 6, 6, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      йщ var8 = (йщ)((йщ)Рщ.NETHER_BRICK_FENCE.getDefaultState().with(ХХ.WEST, Boolean.valueOf(true))).with(ХХ.EAST, Boolean.valueOf(true));
      йщ var9 = (йщ)((йщ)Рщ.NETHER_BRICK_FENCE.getDefaultState().with(ХХ.NORTH, Boolean.valueOf(true))).with(ХХ.SOUTH, Boolean.valueOf(true));
      this.fillWithBlocks(var1, var5, 2, 6, 0, 4, 6, 0, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 2, 5, 0, 4, 5, 0, var8, var8, false);
      this.fillWithBlocks(var1, var5, 2, 6, 6, 4, 6, 6, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 2, 5, 6, 4, 5, 6, var8, var8, false);
      this.fillWithBlocks(var1, var5, 0, 6, 2, 0, 6, 4, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 5, 2, 0, 5, 4, var9, var9, false);
      this.fillWithBlocks(var1, var5, 6, 6, 2, 6, 6, 4, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 6, 5, 2, 6, 5, 4, var9, var9, false);

      for (int var10 = 0; var10 <= 6; var10++) {
         for (int var11 = 0; var11 <= 6; var11++) {
            this.replaceAirAndLiquidDownwards(var1, Рщ.NETHER_BRICKS.getDefaultState(), var10, -1, var11, var5);
         }
      }

      return true;
   }

   @Override
   public void buildComponent(ыц var1, List var2, Random var3) {
      this.getNextComponentNormal((Пl)var1, var2, var3, 2, 0, false);
      this.getNextComponentX((Пl)var1, var2, var3, 0, 2, false);
      this.getNextComponentZ((Пl)var1, var2, var3, 0, 2, false);
   }

   public static КЛ createPiece(List var0, int var1, int var2, int var3, 弟l var4, int var5) {
      сЮ var6 = сЮ.getComponentToAddBoundingBox(var1, var2, var3, -2, 0, 0, 7, 9, 7, var4);
      return isAboveGround(var6) && ыц.findIntersecting(var0, var6) == null ? new КЛ(var5, var6, var4) : null;
   }

   public КЛ(ЗД var1, ЛЛ var2) {
      super(1р.NERC, var2);
   }

   public КЛ(int var1, сЮ var2, 弟l var3) {
      super(1р.NERC, var1);
      this.setCoordBaseMode(var3);
      this.boundingBox = var2;
   }
}
