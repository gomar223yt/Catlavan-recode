package sg;

import java.util.Random;

public class _ф extends пв implements 1р {
   OЛ roomDefinition;
   йщ ROUGH_PRISMARINE;
   йщ BRICKS_PRISMARINE;
   йщ DARK_PRISMARINE;

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      if (this.roomDefinition.index / 25 > 0) {
         this.generateDefaultFloor(var1, var5, 0, 0, this.roomDefinition.hasOpening[弟l.DOWN.getIndex()]);
      }

      if (this.roomDefinition.connections[弟l.UP.getIndex()] == null) {
         this.generateBoxOnFillOnly(var1, var5, 1, 4, 1, 6, 4, 6, ROUGH_PRISMARINE);
      }

      for (int var8 = 1; var8 <= 6; var8++) {
         for (int var9 = 1; var9 <= 6; var9++) {
            if (var4.nextInt(3) != 0) {
               int var10 = 2 + (var4.nextInt(4) == 0 ? 0 : 1);
               йщ var11 = Рщ.WET_SPONGE.getDefaultState();
               this.fillWithBlocks(var1, var5, var8, var10, var9, var8, 3, var9, var11, var11, false);
            }
         }
      }

      this.fillWithBlocks(var1, var5, 0, 1, 0, 0, 1, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 7, 1, 0, 7, 1, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 1, 1, 0, 6, 1, 0, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 1, 1, 7, 6, 1, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 0, 2, 0, 0, 2, 7, DARK_PRISMARINE, DARK_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 7, 2, 0, 7, 2, 7, DARK_PRISMARINE, DARK_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 1, 2, 0, 6, 2, 0, DARK_PRISMARINE, DARK_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 1, 2, 7, 6, 2, 7, DARK_PRISMARINE, DARK_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 0, 3, 0, 0, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 7, 3, 0, 7, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 1, 3, 0, 6, 3, 0, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 1, 3, 7, 6, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 0, 1, 3, 0, 2, 4, DARK_PRISMARINE, DARK_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 7, 1, 3, 7, 2, 4, DARK_PRISMARINE, DARK_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 3, 1, 0, 4, 2, 0, DARK_PRISMARINE, DARK_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 3, 1, 7, 4, 2, 7, DARK_PRISMARINE, DARK_PRISMARINE, false);
      if (this.roomDefinition.hasOpening[弟l.SOUTH.getIndex()]) {
         this.makeOpening(var1, var5, 3, 1, 0, 4, 2, 0);
      }

      return true;
   }

   public _ф(弟l var1, OЛ var2) {
      super(1р.OMSIMPLET, 1, var1, var2, 1, 1, 1);
   }

   public _ф(ЗД var1, ЛЛ var2) {
      super(1р.OMSIMPLET, var2);
   }
}
