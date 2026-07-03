package sg;

import java.util.List;
import java.util.Random;

public class э6 extends рО implements 1р {
   сЮ boundingBox;

   public э6(int var1, сЮ var2, 弟l var3) {
      super(1р.NECSR, var1);
      this.setCoordBaseMode(var3);
      this.boundingBox = var2;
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
      йщ var8 = (йщ)((йщ)Рщ.NETHER_BRICK_FENCE.getDefaultState().with(ХХ.WEST, Boolean.valueOf(true))).with(ХХ.EAST, Boolean.valueOf(true));
      йщ var9 = (йщ)((йщ)Рщ.NETHER_BRICK_FENCE.getDefaultState().with(ХХ.NORTH, Boolean.valueOf(true))).with(ХХ.SOUTH, Boolean.valueOf(true));
      йщ var10 = (йщ)var9.with(ХХ.WEST, Boolean.valueOf(true));
      йщ var11 = (йщ)var9.with(ХХ.EAST, Boolean.valueOf(true));

      for (byte var12 = 1; var12 <= 11; var12 += 2) {
         this.fillWithBlocks(var1, var5, var12, 10, 0, var12, 11, 0, var8, var8, false);
         this.fillWithBlocks(var1, var5, var12, 10, 12, var12, 11, 12, var8, var8, false);
         this.fillWithBlocks(var1, var5, 0, 10, var12, 0, 11, var12, var9, var9, false);
         this.fillWithBlocks(var1, var5, 12, 10, var12, 12, 11, var12, var9, var9, false);
         this.setBlockState(var1, Рщ.NETHER_BRICKS.getDefaultState(), var12, 13, 0, var5);
         this.setBlockState(var1, Рщ.NETHER_BRICKS.getDefaultState(), var12, 13, 12, var5);
         this.setBlockState(var1, Рщ.NETHER_BRICKS.getDefaultState(), 0, 13, var12, var5);
         this.setBlockState(var1, Рщ.NETHER_BRICKS.getDefaultState(), 12, 13, var12, var5);
         if (var12 != 11) {
            this.setBlockState(var1, var8, var12 + 1, 13, 0, var5);
            this.setBlockState(var1, var8, var12 + 1, 13, 12, var5);
            this.setBlockState(var1, var9, 0, 13, var12 + 1, var5);
            this.setBlockState(var1, var9, 12, 13, var12 + 1, var5);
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

      for (byte var17 = 3; var17 <= 9; var17 += 2) {
         this.fillWithBlocks(var1, var5, 1, 7, var17, 1, 8, var17, var10, var10, false);
         this.fillWithBlocks(var1, var5, 11, 7, var17, 11, 8, var17, var11, var11, false);
      }

      йщ var18 = (йщ)Рщ.NETHER_BRICK_STAIRS.getDefaultState().with(у1.FACING, 弟l.NORTH);

      for (int var13 = 0; var13 <= 6; var13++) {
         int var14 = var13 + 4;

         for (int var15 = 5; var15 <= 7; var15++) {
            this.setBlockState(var1, var18, var15, 5 + var13, var14, var5);
         }

         if (var14 >= 5 && var14 <= 8) {
            this.fillWithBlocks(var1, var5, 5, 5, var14, 7, var13 + 4, var14, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
         } else if (var14 >= 9 && var14 <= 10) {
            this.fillWithBlocks(var1, var5, 5, 8, var14, 7, var13 + 4, var14, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
         }

         if (var13 >= 1) {
            this.fillWithBlocks(var1, var5, 5, 6 + var13, var14, 7, 9 + var13, var14, Рщ.AIR.getDefaultState(), Рщ.AIR.getDefaultState(), false);
         }
      }

      for (int var19 = 5; var19 <= 7; var19++) {
         this.setBlockState(var1, var18, var19, 12, 11, var5);
      }

      this.fillWithBlocks(var1, var5, 5, 6, 7, 5, 7, 7, var11, var11, false);
      this.fillWithBlocks(var1, var5, 7, 6, 7, 7, 7, 7, var10, var10, false);
      this.fillWithBlocks(var1, var5, 5, 13, 12, 7, 13, 12, Рщ.AIR.getDefaultState(), Рщ.AIR.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 2, 5, 2, 3, 5, 3, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 2, 5, 9, 3, 5, 10, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 2, 5, 4, 2, 5, 8, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 9, 5, 2, 10, 5, 3, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 9, 5, 9, 10, 5, 10, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 10, 5, 4, 10, 5, 8, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      йщ var20 = (йщ)var18.with(у1.FACING, 弟l.EAST);
      йщ var21 = (йщ)var18.with(у1.FACING, 弟l.WEST);
      this.setBlockState(var1, var21, 4, 5, 2, var5);
      this.setBlockState(var1, var21, 4, 5, 3, var5);
      this.setBlockState(var1, var21, 4, 5, 9, var5);
      this.setBlockState(var1, var21, 4, 5, 10, var5);
      this.setBlockState(var1, var20, 8, 5, 2, var5);
      this.setBlockState(var1, var20, 8, 5, 3, var5);
      this.setBlockState(var1, var20, 8, 5, 9, var5);
      this.setBlockState(var1, var20, 8, 5, 10, var5);
      this.fillWithBlocks(var1, var5, 3, 4, 4, 4, 4, 8, Рщ.SOUL_SAND.getDefaultState(), Рщ.SOUL_SAND.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 8, 4, 4, 9, 4, 8, Рщ.SOUL_SAND.getDefaultState(), Рщ.SOUL_SAND.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 3, 5, 4, 4, 5, 8, Рщ.NETHER_WART.getDefaultState(), Рщ.NETHER_WART.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 8, 5, 4, 9, 5, 8, Рщ.NETHER_WART.getDefaultState(), Рщ.NETHER_WART.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 4, 2, 0, 8, 2, 12, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 2, 4, 12, 2, 8, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 4, 0, 0, 8, 1, 3, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 4, 0, 9, 8, 1, 12, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 0, 4, 3, 1, 8, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 9, 0, 4, 12, 1, 8, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);

      for (int var22 = 4; var22 <= 8; var22++) {
         for (int var16 = 0; var16 <= 2; var16++) {
            this.replaceAirAndLiquidDownwards(var1, Рщ.NETHER_BRICKS.getDefaultState(), var22, -1, var16, var5);
            this.replaceAirAndLiquidDownwards(var1, Рщ.NETHER_BRICKS.getDefaultState(), var22, -1, 12 - var16, var5);
         }
      }

      for (int var23 = 0; var23 <= 2; var23++) {
         for (int var24 = 4; var24 <= 8; var24++) {
            this.replaceAirAndLiquidDownwards(var1, Рщ.NETHER_BRICKS.getDefaultState(), var23, -1, var24, var5);
            this.replaceAirAndLiquidDownwards(var1, Рщ.NETHER_BRICKS.getDefaultState(), 12 - var23, -1, var24, var5);
         }
      }

      return true;
   }

   @Override
   public void buildComponent(ыц var1, List var2, Random var3) {
      this.getNextComponentNormal((Пl)var1, var2, var3, 5, 3, true);
      this.getNextComponentNormal((Пl)var1, var2, var3, 5, 11, true);
   }

   public static э6 createPiece(List var0, int var1, int var2, int var3, 弟l var4, int var5) {
      сЮ var6 = сЮ.getComponentToAddBoundingBox(var1, var2, var3, -5, -3, 0, 13, 14, 13, var4);
      return isAboveGround(var6) && ыц.findIntersecting(var0, var6) == null ? new э6(var5, var6, var4) : null;
   }

   public э6(ЗД var1, ЛЛ var2) {
      super(1р.NECSR, var2);
   }
}
