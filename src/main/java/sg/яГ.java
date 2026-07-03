package sg;

import java.util.Random;

public class яГ extends пв implements 1р {
   йщ BRICKS_PRISMARINE;
   OЛ roomDefinition;

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      this.fillWithBlocks(var1, var5, 0, 3, 0, 2, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 5, 3, 0, 7, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 0, 2, 0, 1, 2, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 6, 2, 0, 7, 2, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 0, 1, 0, 0, 1, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 7, 1, 0, 7, 1, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 0, 1, 7, 7, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 1, 1, 0, 2, 3, 0, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 5, 1, 0, 6, 3, 0, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      if (this.roomDefinition.hasOpening[弟l.NORTH.getIndex()]) {
         this.makeOpening(var1, var5, 3, 1, 7, 4, 2, 7);
      }

      if (this.roomDefinition.hasOpening[弟l.WEST.getIndex()]) {
         this.makeOpening(var1, var5, 0, 1, 3, 1, 2, 4);
      }

      if (this.roomDefinition.hasOpening[弟l.EAST.getIndex()]) {
         this.makeOpening(var1, var5, 6, 1, 3, 7, 2, 4);
      }

      return true;
   }

   public яГ(ЗД var1, ЛЛ var2) {
      super(1р.OMENTRY, var2);
   }

   public яГ(弟l var1, OЛ var2) {
      super(1р.OMENTRY, 1, var1, var2, 1, 1, 1);
   }
}
