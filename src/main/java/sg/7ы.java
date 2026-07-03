package sg;

import java.util.Random;

public class 7ы extends пв implements 1р {
   йщ BRICKS_PRISMARINE;
   йщ ROUGH_PRISMARINE;
   йщ SEA_LANTERN;
   йщ DARK_PRISMARINE;

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      this.fillWithBlocks(var1, var5, 2, -1, 2, 11, -1, 11, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 0, -1, 0, 1, -1, 11, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 12, -1, 0, 13, -1, 11, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 2, -1, 0, 11, -1, 1, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 2, -1, 12, 11, -1, 13, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 0, 0, 0, 0, 0, 13, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 13, 0, 0, 13, 0, 13, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 1, 0, 0, 12, 0, 0, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 1, 0, 13, 12, 0, 13, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);

      for (byte var8 = 2; var8 <= 11; var8 += 3) {
         this.setBlockState(var1, SEA_LANTERN, 0, 0, var8, var5);
         this.setBlockState(var1, SEA_LANTERN, 13, 0, var8, var5);
         this.setBlockState(var1, SEA_LANTERN, var8, 0, 0, var5);
      }

      this.fillWithBlocks(var1, var5, 2, 0, 3, 4, 0, 9, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 9, 0, 3, 11, 0, 9, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 4, 0, 9, 9, 0, 11, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.setBlockState(var1, BRICKS_PRISMARINE, 5, 0, 8, var5);
      this.setBlockState(var1, BRICKS_PRISMARINE, 8, 0, 8, var5);
      this.setBlockState(var1, BRICKS_PRISMARINE, 10, 0, 10, var5);
      this.setBlockState(var1, BRICKS_PRISMARINE, 3, 0, 10, var5);
      this.fillWithBlocks(var1, var5, 3, 0, 3, 3, 0, 7, DARK_PRISMARINE, DARK_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 10, 0, 3, 10, 0, 7, DARK_PRISMARINE, DARK_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 6, 0, 10, 7, 0, 10, DARK_PRISMARINE, DARK_PRISMARINE, false);
      byte var11 = 3;

      for (int var9 = 0; var9 < 2; var9++) {
         for (byte var10 = 2; var10 <= 8; var10 += 3) {
            this.fillWithBlocks(var1, var5, var11, 0, var10, var11, 2, var10, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         }

         var11 = 10;
      }

      this.fillWithBlocks(var1, var5, 5, 0, 10, 5, 2, 10, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 8, 0, 10, 8, 2, 10, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 6, -1, 7, 7, -1, 8, DARK_PRISMARINE, DARK_PRISMARINE, false);
      this.makeOpening(var1, var5, 6, -1, 3, 7, -1, 4);
      this.spawnElder(var1, var5, 6, 1, 6);
      return true;
   }

   public _ы/* $VF was: 7ы*/(ЗД var1, ЛЛ var2) {
      super(1р.OMPENTHOUSE, var2);
   }

   public _ы/* $VF was: 7ы*/(弟l var1, сЮ var2) {
      super(1р.OMPENTHOUSE, var1, var2);
   }
}
