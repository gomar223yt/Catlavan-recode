package sg;

import java.util.List;
import java.util.Random;

public class lо extends рО implements 1р {
   сЮ boundingBox;

   public lо(int var1, Random var2, сЮ var3, 弟l var4) {
      super(1р.NECE, var1);
      this.setCoordBaseMode(var4);
      this.boundingBox = var3;
   }

   @Override
   public void buildComponent(ыц var1, List var2, Random var3) {
      this.getNextComponentNormal((Пl)var1, var2, var3, 5, 3, true);
   }

   public static lо createPiece(List var0, Random var1, int var2, int var3, int var4, 弟l var5, int var6) {
      сЮ var7 = сЮ.getComponentToAddBoundingBox(var2, var3, var4, -5, -3, 0, 13, 14, 13, var5);
      return isAboveGround(var7) && ыц.findIntersecting(var0, var7) == null ? new lо(var6, var1, var7, var5) : null;
   }

   public lо(ЗД var1, ЛЛ var2) {
      super(1р.NECE, var2);
   }

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      this.fillWithBlocks(var1, var5, 0, 3, 0, 12, 4, 12, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 5, 0, 12, 13, 12, Рщ.AIR.getDefaultState(), Рщ.AIR.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 5, 0, 1, 12, 12, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 11, 5, 0, 12, 12, 12, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 2, 5, 11, 4, 12, 12, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 8, 5, 11, 10, 12, 12, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 5, 9, 11, 7, 12, 12, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 2, 5, 0, 4, 12, 1, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 8, 5, 0, 10, 12, 1, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 5, 9, 0, 7, 12, 1, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 2, 11, 2, 10, 12, 10, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 5, 8, 0, 7, 8, 0, Рщ.NETHER_BRICK_FENCE.getDefaultState(), Рщ.NETHER_BRICK_FENCE.getDefaultState(), false);
      йщ var8 = (йщ)((йщ)Рщ.NETHER_BRICK_FENCE.getDefaultState().with(ХХ.WEST, Boolean.valueOf(true))).with(ХХ.EAST, Boolean.valueOf(true));
      йщ var9 = (йщ)((йщ)Рщ.NETHER_BRICK_FENCE.getDefaultState().with(ХХ.NORTH, Boolean.valueOf(true))).with(ХХ.SOUTH, Boolean.valueOf(true));

      for (byte var10 = 1; var10 <= 11; var10 += 2) {
         this.fillWithBlocks(var1, var5, var10, 10, 0, var10, 11, 0, var8, var8, false);
         this.fillWithBlocks(var1, var5, var10, 10, 12, var10, 11, 12, var8, var8, false);
         this.fillWithBlocks(var1, var5, 0, 10, var10, 0, 11, var10, var9, var9, false);
         this.fillWithBlocks(var1, var5, 12, 10, var10, 12, 11, var10, var9, var9, false);
         this.setBlockState(var1, Рщ.NETHER_BRICKS.getDefaultState(), var10, 13, 0, var5);
         this.setBlockState(var1, Рщ.NETHER_BRICKS.getDefaultState(), var10, 13, 12, var5);
         this.setBlockState(var1, Рщ.NETHER_BRICKS.getDefaultState(), 0, 13, var10, var5);
         this.setBlockState(var1, Рщ.NETHER_BRICKS.getDefaultState(), 12, 13, var10, var5);
         if (var10 != 11) {
            this.setBlockState(var1, var8, var10 + 1, 13, 0, var5);
            this.setBlockState(var1, var8, var10 + 1, 13, 12, var5);
            this.setBlockState(var1, var9, 0, 13, var10 + 1, var5);
            this.setBlockState(var1, var9, 12, 13, var10 + 1, var5);
         }
      }

      this.setBlockState(
         var1, (йщ)((йщ)Рщ.NETHER_BRICK_FENCE.getDefaultState().with(ХХ.NORTH, Boolean.valueOf(true))).with(ХХ.EAST, Boolean.valueOf(true)), 0, 13, 0, var5
      );
      this.setBlockState(
         var1, (йщ)((йщ)Рщ.NETHER_BRICK_FENCE.getDefaultState().with(ХХ.SOUTH, Boolean.valueOf(true))).with(ХХ.EAST, Boolean.valueOf(true)), 0, 13, 12, var5
      );
      this.setBlockState(
         var1, (йщ)((йщ)Рщ.NETHER_BRICK_FENCE.getDefaultState().with(ХХ.SOUTH, Boolean.valueOf(true))).with(ХХ.WEST, Boolean.valueOf(true)), 12, 13, 12, var5
      );
      this.setBlockState(
         var1, (йщ)((йщ)Рщ.NETHER_BRICK_FENCE.getDefaultState().with(ХХ.NORTH, Boolean.valueOf(true))).with(ХХ.WEST, Boolean.valueOf(true)), 12, 13, 0, var5
      );

      for (byte var12 = 3; var12 <= 9; var12 += 2) {
         this.fillWithBlocks(
            var1, var5, 1, 7, var12, 1, 8, var12, (йщ)var9.with(ХХ.WEST, Boolean.valueOf(true)), (йщ)var9.with(ХХ.WEST, Boolean.valueOf(true)), false
         );
         this.fillWithBlocks(
            var1, var5, 11, 7, var12, 11, 8, var12, (йщ)var9.with(ХХ.EAST, Boolean.valueOf(true)), (йщ)var9.with(ХХ.EAST, Boolean.valueOf(true)), false
         );
      }

      this.fillWithBlocks(var1, var5, 4, 2, 0, 8, 2, 12, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 2, 4, 12, 2, 8, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 4, 0, 0, 8, 1, 3, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 4, 0, 9, 8, 1, 12, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 0, 4, 3, 1, 8, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 9, 0, 4, 12, 1, 8, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);

      for (int var13 = 4; var13 <= 8; var13++) {
         for (int var11 = 0; var11 <= 2; var11++) {
            this.replaceAirAndLiquidDownwards(var1, Рщ.NETHER_BRICKS.getDefaultState(), var13, -1, var11, var5);
            this.replaceAirAndLiquidDownwards(var1, Рщ.NETHER_BRICKS.getDefaultState(), var13, -1, 12 - var11, var5);
         }
      }

      for (int var14 = 0; var14 <= 2; var14++) {
         for (int var16 = 4; var16 <= 8; var16++) {
            this.replaceAirAndLiquidDownwards(var1, Рщ.NETHER_BRICKS.getDefaultState(), var14, -1, var16, var5);
            this.replaceAirAndLiquidDownwards(var1, Рщ.NETHER_BRICKS.getDefaultState(), 12 - var14, -1, var16, var5);
         }
      }

      this.fillWithBlocks(var1, var5, 5, 5, 5, 7, 5, 7, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 6, 1, 6, 6, 4, 6, Рщ.AIR.getDefaultState(), Рщ.AIR.getDefaultState(), false);
      this.setBlockState(var1, Рщ.NETHER_BRICKS.getDefaultState(), 6, 0, 6, var5);
      this.setBlockState(var1, Рщ.LAVA.getDefaultState(), 6, 5, 6, var5);
      цМ var15 = new цМ(this.getXWithOffset(6, 6), this.getYWithOffset(5), this.getZWithOffset(6, 6));
      if (var5.isVecInside(var15)) {
         var1.getPendingFluidTicks().scheduleTick(var15, яЙ.LAVA, 0);
      }

      return true;
   }
}
