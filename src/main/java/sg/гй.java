package sg;

import java.util.Random;

public class гй extends пв implements 1р {
   int mainDesign;
   йщ BRICKS_PRISMARINE;
   йщ DARK_PRISMARINE;
   йщ SEA_LANTERN;

   public гй(弟l var1, сЮ var2, int var3) {
      super(1р.OMWR, var1, var2);
      this.mainDesign = var3 & 1;
   }

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      if (this.mainDesign == 0) {
         for (int var8 = 0; var8 < 4; var8++) {
            this.fillWithBlocks(var1, var5, 10 - var8, 3 - var8, 20 - var8, 12 + var8, 3 - var8, 20, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         }

         this.fillWithBlocks(var1, var5, 7, 0, 6, 15, 0, 16, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 6, 0, 6, 6, 3, 20, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 16, 0, 6, 16, 3, 20, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 7, 1, 7, 7, 1, 20, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 15, 1, 7, 15, 1, 20, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 7, 1, 6, 9, 3, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 13, 1, 6, 15, 3, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 8, 1, 7, 9, 1, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 13, 1, 7, 14, 1, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 9, 0, 5, 13, 0, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 10, 0, 7, 12, 0, 7, DARK_PRISMARINE, DARK_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 8, 0, 10, 8, 0, 12, DARK_PRISMARINE, DARK_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 14, 0, 10, 14, 0, 12, DARK_PRISMARINE, DARK_PRISMARINE, false);

         for (byte var12 = 18; var12 >= 7; var12 -= 3) {
            this.setBlockState(var1, SEA_LANTERN, 6, 3, var12, var5);
            this.setBlockState(var1, SEA_LANTERN, 16, 3, var12, var5);
         }

         this.setBlockState(var1, SEA_LANTERN, 10, 0, 10, var5);
         this.setBlockState(var1, SEA_LANTERN, 12, 0, 10, var5);
         this.setBlockState(var1, SEA_LANTERN, 10, 0, 12, var5);
         this.setBlockState(var1, SEA_LANTERN, 12, 0, 12, var5);
         this.setBlockState(var1, SEA_LANTERN, 8, 3, 6, var5);
         this.setBlockState(var1, SEA_LANTERN, 14, 3, 6, var5);
         this.setBlockState(var1, BRICKS_PRISMARINE, 4, 2, 4, var5);
         this.setBlockState(var1, SEA_LANTERN, 4, 1, 4, var5);
         this.setBlockState(var1, BRICKS_PRISMARINE, 4, 0, 4, var5);
         this.setBlockState(var1, BRICKS_PRISMARINE, 18, 2, 4, var5);
         this.setBlockState(var1, SEA_LANTERN, 18, 1, 4, var5);
         this.setBlockState(var1, BRICKS_PRISMARINE, 18, 0, 4, var5);
         this.setBlockState(var1, BRICKS_PRISMARINE, 4, 2, 18, var5);
         this.setBlockState(var1, SEA_LANTERN, 4, 1, 18, var5);
         this.setBlockState(var1, BRICKS_PRISMARINE, 4, 0, 18, var5);
         this.setBlockState(var1, BRICKS_PRISMARINE, 18, 2, 18, var5);
         this.setBlockState(var1, SEA_LANTERN, 18, 1, 18, var5);
         this.setBlockState(var1, BRICKS_PRISMARINE, 18, 0, 18, var5);
         this.setBlockState(var1, BRICKS_PRISMARINE, 9, 7, 20, var5);
         this.setBlockState(var1, BRICKS_PRISMARINE, 13, 7, 20, var5);
         this.fillWithBlocks(var1, var5, 6, 0, 21, 7, 4, 21, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 15, 0, 21, 16, 4, 21, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.spawnElder(var1, var5, 11, 2, 16);
      } else if (this.mainDesign == 1) {
         this.fillWithBlocks(var1, var5, 9, 3, 18, 13, 3, 20, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 9, 0, 18, 9, 2, 18, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 13, 0, 18, 13, 2, 18, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         byte var13 = 9;
         byte var9 = 20;
         byte var10 = 5;

         for (int var11 = 0; var11 < 2; var11++) {
            this.setBlockState(var1, BRICKS_PRISMARINE, var13, 6, 20, var5);
            this.setBlockState(var1, SEA_LANTERN, var13, 5, 20, var5);
            this.setBlockState(var1, BRICKS_PRISMARINE, var13, 4, 20, var5);
            var13 = 13;
         }

         this.fillWithBlocks(var1, var5, 7, 3, 7, 15, 3, 14, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         var13 = 10;

         for (int var16 = 0; var16 < 2; var16++) {
            this.fillWithBlocks(var1, var5, var13, 0, 10, var13, 6, 10, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(var1, var5, var13, 0, 12, var13, 6, 12, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.setBlockState(var1, SEA_LANTERN, var13, 0, 10, var5);
            this.setBlockState(var1, SEA_LANTERN, var13, 0, 12, var5);
            this.setBlockState(var1, SEA_LANTERN, var13, 4, 10, var5);
            this.setBlockState(var1, SEA_LANTERN, var13, 4, 12, var5);
            var13 = 12;
         }

         var13 = 8;

         for (int var17 = 0; var17 < 2; var17++) {
            this.fillWithBlocks(var1, var5, var13, 0, 7, var13, 2, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(var1, var5, var13, 0, 14, var13, 2, 14, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            var13 = 14;
         }

         this.fillWithBlocks(var1, var5, 8, 3, 8, 8, 3, 13, DARK_PRISMARINE, DARK_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 14, 3, 8, 14, 3, 13, DARK_PRISMARINE, DARK_PRISMARINE, false);
         this.spawnElder(var1, var5, 11, 5, 13);
      }

      return true;
   }

   public гй(ЗД var1, ЛЛ var2) {
      super(1р.OMWR, var2);
   }
}
