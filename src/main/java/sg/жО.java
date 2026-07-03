package sg;

import java.util.Random;

public class жО extends ХР implements 1р {
   boolean[] hasPlacedChest = new boolean[4];
   int width;
   int depth;

   @Override
   protected void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      var1.putBoolean("hasPlacedChest0", this.hasPlacedChest[0]);
      var1.putBoolean("hasPlacedChest1", this.hasPlacedChest[1]);
      var1.putBoolean("hasPlacedChest2", this.hasPlacedChest[2]);
      var1.putBoolean("hasPlacedChest3", this.hasPlacedChest[3]);
   }

   public жО(ЗД var1, ЛЛ var2) {
      super(1р.TEDP, var2);
      this.hasPlacedChest[0] = var2.getBoolean("hasPlacedChest0");
      this.hasPlacedChest[1] = var2.getBoolean("hasPlacedChest1");
      this.hasPlacedChest[2] = var2.getBoolean("hasPlacedChest2");
      this.hasPlacedChest[3] = var2.getBoolean("hasPlacedChest3");
   }

   public жО(Random var1, int var2, int var3) {
      super(1р.TEDP, var1, var2, 64, var3, 21, 15, 21);
   }

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      this.fillWithBlocks(var1, var5, 0, -4, 0, this.width - 1, 0, this.depth - 1, Рщ.SANDSTONE.getDefaultState(), Рщ.SANDSTONE.getDefaultState(), false);

      for (int var8 = 1; var8 <= 9; var8++) {
         this.fillWithBlocks(
            var1,
            var5,
            var8,
            var8,
            var8,
            this.width - 1 - var8,
            var8,
            this.depth - 1 - var8,
            Рщ.SANDSTONE.getDefaultState(),
            Рщ.SANDSTONE.getDefaultState(),
            false
         );
         this.fillWithBlocks(
            var1, var5, var8 + 1, var8, var8 + 1, this.width - 2 - var8, var8, this.depth - 2 - var8, Рщ.AIR.getDefaultState(), Рщ.AIR.getDefaultState(), false
         );
      }

      for (int var16 = 0; var16 < this.width; var16++) {
         for (int var9 = 0; var9 < this.depth; var9++) {
            byte var10 = -5;
            this.replaceAirAndLiquidDownwards(var1, Рщ.SANDSTONE.getDefaultState(), var16, -5, var9, var5);
         }
      }

      йщ var17 = (йщ)Рщ.SANDSTONE_STAIRS.getDefaultState().with(у1.FACING, 弟l.NORTH);
      йщ var18 = (йщ)Рщ.SANDSTONE_STAIRS.getDefaultState().with(у1.FACING, 弟l.SOUTH);
      йщ var19 = (йщ)Рщ.SANDSTONE_STAIRS.getDefaultState().with(у1.FACING, 弟l.EAST);
      йщ var11 = (йщ)Рщ.SANDSTONE_STAIRS.getDefaultState().with(у1.FACING, 弟l.WEST);
      this.fillWithBlocks(var1, var5, 0, 0, 0, 4, 9, 4, Рщ.SANDSTONE.getDefaultState(), Рщ.AIR.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 1, 10, 1, 3, 10, 3, Рщ.SANDSTONE.getDefaultState(), Рщ.SANDSTONE.getDefaultState(), false);
      this.setBlockState(var1, var17, 2, 10, 0, var5);
      this.setBlockState(var1, var18, 2, 10, 4, var5);
      this.setBlockState(var1, var19, 0, 10, 2, var5);
      this.setBlockState(var1, var11, 4, 10, 2, var5);
      this.fillWithBlocks(var1, var5, this.width - 5, 0, 0, this.width - 1, 9, 4, Рщ.SANDSTONE.getDefaultState(), Рщ.AIR.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, this.width - 4, 10, 1, this.width - 2, 10, 3, Рщ.SANDSTONE.getDefaultState(), Рщ.SANDSTONE.getDefaultState(), false);
      this.setBlockState(var1, var17, this.width - 3, 10, 0, var5);
      this.setBlockState(var1, var18, this.width - 3, 10, 4, var5);
      this.setBlockState(var1, var19, this.width - 5, 10, 2, var5);
      this.setBlockState(var1, var11, this.width - 1, 10, 2, var5);
      this.fillWithBlocks(var1, var5, 8, 0, 0, 12, 4, 4, Рщ.SANDSTONE.getDefaultState(), Рщ.AIR.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 9, 1, 0, 11, 3, 4, Рщ.AIR.getDefaultState(), Рщ.AIR.getDefaultState(), false);
      this.setBlockState(var1, Рщ.CUT_SANDSTONE.getDefaultState(), 9, 1, 1, var5);
      this.setBlockState(var1, Рщ.CUT_SANDSTONE.getDefaultState(), 9, 2, 1, var5);
      this.setBlockState(var1, Рщ.CUT_SANDSTONE.getDefaultState(), 9, 3, 1, var5);
      this.setBlockState(var1, Рщ.CUT_SANDSTONE.getDefaultState(), 10, 3, 1, var5);
      this.setBlockState(var1, Рщ.CUT_SANDSTONE.getDefaultState(), 11, 3, 1, var5);
      this.setBlockState(var1, Рщ.CUT_SANDSTONE.getDefaultState(), 11, 2, 1, var5);
      this.setBlockState(var1, Рщ.CUT_SANDSTONE.getDefaultState(), 11, 1, 1, var5);
      this.fillWithBlocks(var1, var5, 4, 1, 1, 8, 3, 3, Рщ.SANDSTONE.getDefaultState(), Рщ.AIR.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 4, 1, 2, 8, 2, 2, Рщ.AIR.getDefaultState(), Рщ.AIR.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 12, 1, 1, 16, 3, 3, Рщ.SANDSTONE.getDefaultState(), Рщ.AIR.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 12, 1, 2, 16, 2, 2, Рщ.AIR.getDefaultState(), Рщ.AIR.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 5, 4, 5, this.width - 6, 4, this.depth - 6, Рщ.SANDSTONE.getDefaultState(), Рщ.SANDSTONE.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 9, 4, 9, 11, 4, 11, Рщ.AIR.getDefaultState(), Рщ.AIR.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 8, 1, 8, 8, 3, 8, Рщ.CUT_SANDSTONE.getDefaultState(), Рщ.CUT_SANDSTONE.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 12, 1, 8, 12, 3, 8, Рщ.CUT_SANDSTONE.getDefaultState(), Рщ.CUT_SANDSTONE.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 8, 1, 12, 8, 3, 12, Рщ.CUT_SANDSTONE.getDefaultState(), Рщ.CUT_SANDSTONE.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 12, 1, 12, 12, 3, 12, Рщ.CUT_SANDSTONE.getDefaultState(), Рщ.CUT_SANDSTONE.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 1, 1, 5, 4, 4, 11, Рщ.SANDSTONE.getDefaultState(), Рщ.SANDSTONE.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, this.width - 5, 1, 5, this.width - 2, 4, 11, Рщ.SANDSTONE.getDefaultState(), Рщ.SANDSTONE.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 6, 7, 9, 6, 7, 11, Рщ.SANDSTONE.getDefaultState(), Рщ.SANDSTONE.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, this.width - 7, 7, 9, this.width - 7, 7, 11, Рщ.SANDSTONE.getDefaultState(), Рщ.SANDSTONE.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 5, 5, 9, 5, 7, 11, Рщ.CUT_SANDSTONE.getDefaultState(), Рщ.CUT_SANDSTONE.getDefaultState(), false);
      this.fillWithBlocks(
         var1, var5, this.width - 6, 5, 9, this.width - 6, 7, 11, Рщ.CUT_SANDSTONE.getDefaultState(), Рщ.CUT_SANDSTONE.getDefaultState(), false
      );
      this.setBlockState(var1, Рщ.AIR.getDefaultState(), 5, 5, 10, var5);
      this.setBlockState(var1, Рщ.AIR.getDefaultState(), 5, 6, 10, var5);
      this.setBlockState(var1, Рщ.AIR.getDefaultState(), 6, 6, 10, var5);
      this.setBlockState(var1, Рщ.AIR.getDefaultState(), this.width - 6, 5, 10, var5);
      this.setBlockState(var1, Рщ.AIR.getDefaultState(), this.width - 6, 6, 10, var5);
      this.setBlockState(var1, Рщ.AIR.getDefaultState(), this.width - 7, 6, 10, var5);
      this.fillWithBlocks(var1, var5, 2, 4, 4, 2, 6, 4, Рщ.AIR.getDefaultState(), Рщ.AIR.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, this.width - 3, 4, 4, this.width - 3, 6, 4, Рщ.AIR.getDefaultState(), Рщ.AIR.getDefaultState(), false);
      this.setBlockState(var1, var17, 2, 4, 5, var5);
      this.setBlockState(var1, var17, 2, 3, 4, var5);
      this.setBlockState(var1, var17, this.width - 3, 4, 5, var5);
      this.setBlockState(var1, var17, this.width - 3, 3, 4, var5);
      this.fillWithBlocks(var1, var5, 1, 1, 3, 2, 2, 3, Рщ.SANDSTONE.getDefaultState(), Рщ.SANDSTONE.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, this.width - 3, 1, 3, this.width - 2, 2, 3, Рщ.SANDSTONE.getDefaultState(), Рщ.SANDSTONE.getDefaultState(), false);
      this.setBlockState(var1, Рщ.SANDSTONE.getDefaultState(), 1, 1, 2, var5);
      this.setBlockState(var1, Рщ.SANDSTONE.getDefaultState(), this.width - 2, 1, 2, var5);
      this.setBlockState(var1, Рщ.SANDSTONE_SLAB.getDefaultState(), 1, 2, 2, var5);
      this.setBlockState(var1, Рщ.SANDSTONE_SLAB.getDefaultState(), this.width - 2, 2, 2, var5);
      this.setBlockState(var1, var11, 2, 1, 2, var5);
      this.setBlockState(var1, var19, this.width - 3, 1, 2, var5);
      this.fillWithBlocks(var1, var5, 4, 3, 5, 4, 3, 17, Рщ.SANDSTONE.getDefaultState(), Рщ.SANDSTONE.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, this.width - 5, 3, 5, this.width - 5, 3, 17, Рщ.SANDSTONE.getDefaultState(), Рщ.SANDSTONE.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 3, 1, 5, 4, 2, 16, Рщ.AIR.getDefaultState(), Рщ.AIR.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, this.width - 6, 1, 5, this.width - 5, 2, 16, Рщ.AIR.getDefaultState(), Рщ.AIR.getDefaultState(), false);

      for (byte var12 = 5; var12 <= 17; var12 += 2) {
         this.setBlockState(var1, Рщ.CUT_SANDSTONE.getDefaultState(), 4, 1, var12, var5);
         this.setBlockState(var1, Рщ.CHISELED_SANDSTONE.getDefaultState(), 4, 2, var12, var5);
         this.setBlockState(var1, Рщ.CUT_SANDSTONE.getDefaultState(), this.width - 5, 1, var12, var5);
         this.setBlockState(var1, Рщ.CHISELED_SANDSTONE.getDefaultState(), this.width - 5, 2, var12, var5);
      }

      this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), 10, 0, 7, var5);
      this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), 10, 0, 8, var5);
      this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), 9, 0, 9, var5);
      this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), 11, 0, 9, var5);
      this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), 8, 0, 10, var5);
      this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), 12, 0, 10, var5);
      this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), 7, 0, 10, var5);
      this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), 13, 0, 10, var5);
      this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), 9, 0, 11, var5);
      this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), 11, 0, 11, var5);
      this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), 10, 0, 12, var5);
      this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), 10, 0, 13, var5);
      this.setBlockState(var1, Рщ.BLUE_TERRACOTTA.getDefaultState(), 10, 0, 10, var5);

      for (int var20 = 0; var20 <= this.width - 1; var20 += this.width - 1) {
         this.setBlockState(var1, Рщ.CUT_SANDSTONE.getDefaultState(), var20, 2, 1, var5);
         this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), var20, 2, 2, var5);
         this.setBlockState(var1, Рщ.CUT_SANDSTONE.getDefaultState(), var20, 2, 3, var5);
         this.setBlockState(var1, Рщ.CUT_SANDSTONE.getDefaultState(), var20, 3, 1, var5);
         this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), var20, 3, 2, var5);
         this.setBlockState(var1, Рщ.CUT_SANDSTONE.getDefaultState(), var20, 3, 3, var5);
         this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), var20, 4, 1, var5);
         this.setBlockState(var1, Рщ.CHISELED_SANDSTONE.getDefaultState(), var20, 4, 2, var5);
         this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), var20, 4, 3, var5);
         this.setBlockState(var1, Рщ.CUT_SANDSTONE.getDefaultState(), var20, 5, 1, var5);
         this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), var20, 5, 2, var5);
         this.setBlockState(var1, Рщ.CUT_SANDSTONE.getDefaultState(), var20, 5, 3, var5);
         this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), var20, 6, 1, var5);
         this.setBlockState(var1, Рщ.CHISELED_SANDSTONE.getDefaultState(), var20, 6, 2, var5);
         this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), var20, 6, 3, var5);
         this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), var20, 7, 1, var5);
         this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), var20, 7, 2, var5);
         this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), var20, 7, 3, var5);
         this.setBlockState(var1, Рщ.CUT_SANDSTONE.getDefaultState(), var20, 8, 1, var5);
         this.setBlockState(var1, Рщ.CUT_SANDSTONE.getDefaultState(), var20, 8, 2, var5);
         this.setBlockState(var1, Рщ.CUT_SANDSTONE.getDefaultState(), var20, 8, 3, var5);
      }

      for (int var21 = 2; var21 <= this.width - 3; var21 += this.width - 3 - 2) {
         this.setBlockState(var1, Рщ.CUT_SANDSTONE.getDefaultState(), var21 - 1, 2, 0, var5);
         this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), var21, 2, 0, var5);
         this.setBlockState(var1, Рщ.CUT_SANDSTONE.getDefaultState(), var21 + 1, 2, 0, var5);
         this.setBlockState(var1, Рщ.CUT_SANDSTONE.getDefaultState(), var21 - 1, 3, 0, var5);
         this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), var21, 3, 0, var5);
         this.setBlockState(var1, Рщ.CUT_SANDSTONE.getDefaultState(), var21 + 1, 3, 0, var5);
         this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), var21 - 1, 4, 0, var5);
         this.setBlockState(var1, Рщ.CHISELED_SANDSTONE.getDefaultState(), var21, 4, 0, var5);
         this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), var21 + 1, 4, 0, var5);
         this.setBlockState(var1, Рщ.CUT_SANDSTONE.getDefaultState(), var21 - 1, 5, 0, var5);
         this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), var21, 5, 0, var5);
         this.setBlockState(var1, Рщ.CUT_SANDSTONE.getDefaultState(), var21 + 1, 5, 0, var5);
         this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), var21 - 1, 6, 0, var5);
         this.setBlockState(var1, Рщ.CHISELED_SANDSTONE.getDefaultState(), var21, 6, 0, var5);
         this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), var21 + 1, 6, 0, var5);
         this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), var21 - 1, 7, 0, var5);
         this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), var21, 7, 0, var5);
         this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), var21 + 1, 7, 0, var5);
         this.setBlockState(var1, Рщ.CUT_SANDSTONE.getDefaultState(), var21 - 1, 8, 0, var5);
         this.setBlockState(var1, Рщ.CUT_SANDSTONE.getDefaultState(), var21, 8, 0, var5);
         this.setBlockState(var1, Рщ.CUT_SANDSTONE.getDefaultState(), var21 + 1, 8, 0, var5);
      }

      this.fillWithBlocks(var1, var5, 8, 4, 0, 12, 6, 0, Рщ.CUT_SANDSTONE.getDefaultState(), Рщ.CUT_SANDSTONE.getDefaultState(), false);
      this.setBlockState(var1, Рщ.AIR.getDefaultState(), 8, 6, 0, var5);
      this.setBlockState(var1, Рщ.AIR.getDefaultState(), 12, 6, 0, var5);
      this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), 9, 5, 0, var5);
      this.setBlockState(var1, Рщ.CHISELED_SANDSTONE.getDefaultState(), 10, 5, 0, var5);
      this.setBlockState(var1, Рщ.ORANGE_TERRACOTTA.getDefaultState(), 11, 5, 0, var5);
      this.fillWithBlocks(var1, var5, 8, -14, 8, 12, -11, 12, Рщ.CUT_SANDSTONE.getDefaultState(), Рщ.CUT_SANDSTONE.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 8, -10, 8, 12, -10, 12, Рщ.CHISELED_SANDSTONE.getDefaultState(), Рщ.CHISELED_SANDSTONE.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 8, -9, 8, 12, -9, 12, Рщ.CUT_SANDSTONE.getDefaultState(), Рщ.CUT_SANDSTONE.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 8, -8, 8, 12, -1, 12, Рщ.SANDSTONE.getDefaultState(), Рщ.SANDSTONE.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 9, -11, 9, 11, -1, 11, Рщ.AIR.getDefaultState(), Рщ.AIR.getDefaultState(), false);
      this.setBlockState(var1, Рщ.STONE_PRESSURE_PLATE.getDefaultState(), 10, -11, 10, var5);
      this.fillWithBlocks(var1, var5, 9, -13, 9, 11, -13, 11, Рщ.TNT.getDefaultState(), Рщ.AIR.getDefaultState(), false);
      this.setBlockState(var1, Рщ.AIR.getDefaultState(), 8, -11, 10, var5);
      this.setBlockState(var1, Рщ.AIR.getDefaultState(), 8, -10, 10, var5);
      this.setBlockState(var1, Рщ.CHISELED_SANDSTONE.getDefaultState(), 7, -10, 10, var5);
      this.setBlockState(var1, Рщ.CUT_SANDSTONE.getDefaultState(), 7, -11, 10, var5);
      this.setBlockState(var1, Рщ.AIR.getDefaultState(), 12, -11, 10, var5);
      this.setBlockState(var1, Рщ.AIR.getDefaultState(), 12, -10, 10, var5);
      this.setBlockState(var1, Рщ.CHISELED_SANDSTONE.getDefaultState(), 13, -10, 10, var5);
      this.setBlockState(var1, Рщ.CUT_SANDSTONE.getDefaultState(), 13, -11, 10, var5);
      this.setBlockState(var1, Рщ.AIR.getDefaultState(), 10, -11, 8, var5);
      this.setBlockState(var1, Рщ.AIR.getDefaultState(), 10, -10, 8, var5);
      this.setBlockState(var1, Рщ.CHISELED_SANDSTONE.getDefaultState(), 10, -10, 7, var5);
      this.setBlockState(var1, Рщ.CUT_SANDSTONE.getDefaultState(), 10, -11, 7, var5);
      this.setBlockState(var1, Рщ.AIR.getDefaultState(), 10, -11, 12, var5);
      this.setBlockState(var1, Рщ.AIR.getDefaultState(), 10, -10, 12, var5);
      this.setBlockState(var1, Рщ.CHISELED_SANDSTONE.getDefaultState(), 10, -10, 13, var5);
      this.setBlockState(var1, Рщ.CUT_SANDSTONE.getDefaultState(), 10, -11, 13, var5);

      for (弟l var13 : 弟l$Б.HORIZONTAL) {
         if (!this.hasPlacedChest[var13.getHorizontalIndex()]) {
            int var14 = var13.getXOffset() * 2;
            int var15 = var13.getZOffset() * 2;
            this.hasPlacedChest[var13.getHorizontalIndex()] = this.generateChest(var1, var5, var4, 10 + var14, -11, 10 + var15, У2.CHESTS_DESERT_PYRAMID);
         }
      }

      return true;
   }
}
