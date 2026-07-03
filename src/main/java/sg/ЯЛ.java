package sg;

import java.util.Random;

public class ЯЛ extends пв implements 1р {
   йщ ROUGH_PRISMARINE;
   йщ BRICKS_PRISMARINE;
   йщ DARK_PRISMARINE;
   йщ SEA_LANTERN;

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      this.generateBoxOnFillOnly(var1, var5, 1, 8, 0, 14, 8, 14, ROUGH_PRISMARINE);
      byte var8 = 7;
      йщ var9 = BRICKS_PRISMARINE;
      this.fillWithBlocks(var1, var5, 0, 7, 0, 0, 7, 15, var9, var9, false);
      this.fillWithBlocks(var1, var5, 15, 7, 0, 15, 7, 15, var9, var9, false);
      this.fillWithBlocks(var1, var5, 1, 7, 0, 15, 7, 0, var9, var9, false);
      this.fillWithBlocks(var1, var5, 1, 7, 15, 14, 7, 15, var9, var9, false);

      for (int var10 = 1; var10 <= 6; var10++) {
         var9 = BRICKS_PRISMARINE;
         if (var10 == 2 || var10 == 6) {
            var9 = ROUGH_PRISMARINE;
         }

         for (byte var11 = 0; var11 <= 15; var11 += 15) {
            this.fillWithBlocks(var1, var5, var11, var10, 0, var11, var10, 1, var9, var9, false);
            this.fillWithBlocks(var1, var5, var11, var10, 6, var11, var10, 9, var9, var9, false);
            this.fillWithBlocks(var1, var5, var11, var10, 14, var11, var10, 15, var9, var9, false);
         }

         this.fillWithBlocks(var1, var5, 1, var10, 0, 1, var10, 0, var9, var9, false);
         this.fillWithBlocks(var1, var5, 6, var10, 0, 9, var10, 0, var9, var9, false);
         this.fillWithBlocks(var1, var5, 14, var10, 0, 14, var10, 0, var9, var9, false);
         this.fillWithBlocks(var1, var5, 1, var10, 15, 14, var10, 15, var9, var9, false);
      }

      this.fillWithBlocks(var1, var5, 6, 3, 6, 9, 6, 9, DARK_PRISMARINE, DARK_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 7, 4, 7, 8, 5, 8, Рщ.GOLD_BLOCK.getDefaultState(), Рщ.GOLD_BLOCK.getDefaultState(), false);

      for (byte var13 = 3; var13 <= 6; var13 += 3) {
         for (byte var14 = 6; var14 <= 9; var14 += 3) {
            this.setBlockState(var1, SEA_LANTERN, var14, var13, 6, var5);
            this.setBlockState(var1, SEA_LANTERN, var14, var13, 9, var5);
         }
      }

      this.fillWithBlocks(var1, var5, 5, 1, 6, 5, 2, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 5, 1, 9, 5, 2, 9, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 10, 1, 6, 10, 2, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 10, 1, 9, 10, 2, 9, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 6, 1, 5, 6, 2, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 9, 1, 5, 9, 2, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 6, 1, 10, 6, 2, 10, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 9, 1, 10, 9, 2, 10, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 5, 2, 5, 5, 6, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 5, 2, 10, 5, 6, 10, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 10, 2, 5, 10, 6, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 10, 2, 10, 10, 6, 10, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 5, 7, 1, 5, 7, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 10, 7, 1, 10, 7, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 5, 7, 9, 5, 7, 14, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 10, 7, 9, 10, 7, 14, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 1, 7, 5, 6, 7, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 1, 7, 10, 6, 7, 10, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 9, 7, 5, 14, 7, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 9, 7, 10, 14, 7, 10, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 2, 1, 2, 2, 1, 3, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 3, 1, 2, 3, 1, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 13, 1, 2, 13, 1, 3, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 12, 1, 2, 12, 1, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 2, 1, 12, 2, 1, 13, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 3, 1, 13, 3, 1, 13, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 13, 1, 12, 13, 1, 13, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 12, 1, 13, 12, 1, 13, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      return true;
   }

   public ЯЛ(弟l var1, OЛ var2) {
      super(1р.OMCR, 1, var1, var2, 2, 2, 2);
   }

   public ЯЛ(ЗД var1, ЛЛ var2) {
      super(1р.OMCR, var2);
   }
}
