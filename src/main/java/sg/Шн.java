package sg;

import java.util.Random;

public class Шн extends пв implements 1р {
   OЛ roomDefinition;
   йщ ROUGH_PRISMARINE;
   йщ BRICKS_PRISMARINE;

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      if (this.roomDefinition.index / 25 > 0) {
         this.generateDefaultFloor(var1, var5, 0, 0, this.roomDefinition.hasOpening[弟l.DOWN.getIndex()]);
      }

      OЛ var8 = this.roomDefinition.connections[弟l.UP.getIndex()];
      if (var8.connections[弟l.UP.getIndex()] == null) {
         this.generateBoxOnFillOnly(var1, var5, 1, 8, 1, 6, 8, 6, ROUGH_PRISMARINE);
      }

      this.fillWithBlocks(var1, var5, 0, 4, 0, 0, 4, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 7, 4, 0, 7, 4, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 1, 4, 0, 6, 4, 0, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 1, 4, 7, 6, 4, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 2, 4, 1, 2, 4, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 1, 4, 2, 1, 4, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 5, 4, 1, 5, 4, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 6, 4, 2, 6, 4, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 2, 4, 5, 2, 4, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 1, 4, 5, 1, 4, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 5, 4, 5, 5, 4, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 6, 4, 5, 6, 4, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      OЛ var9 = this.roomDefinition;

      for (byte var10 = 1; var10 <= 5; var10 += 4) {
         byte var11 = 0;
         if (var9.hasOpening[弟l.SOUTH.getIndex()]) {
            this.fillWithBlocks(var1, var5, 2, var10, var11, 2, var10 + 2, var11, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(var1, var5, 5, var10, var11, 5, var10 + 2, var11, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(var1, var5, 3, var10 + 2, var11, 4, var10 + 2, var11, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         } else {
            this.fillWithBlocks(var1, var5, 0, var10, var11, 7, var10 + 2, var11, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(var1, var5, 0, var10 + 1, var11, 7, var10 + 1, var11, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         }

         var11 = 7;
         if (var9.hasOpening[弟l.NORTH.getIndex()]) {
            this.fillWithBlocks(var1, var5, 2, var10, var11, 2, var10 + 2, var11, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(var1, var5, 5, var10, var11, 5, var10 + 2, var11, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(var1, var5, 3, var10 + 2, var11, 4, var10 + 2, var11, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         } else {
            this.fillWithBlocks(var1, var5, 0, var10, var11, 7, var10 + 2, var11, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(var1, var5, 0, var10 + 1, var11, 7, var10 + 1, var11, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         }

         byte var12 = 0;
         if (var9.hasOpening[弟l.WEST.getIndex()]) {
            this.fillWithBlocks(var1, var5, var12, var10, 2, var12, var10 + 2, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(var1, var5, var12, var10, 5, var12, var10 + 2, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(var1, var5, var12, var10 + 2, 3, var12, var10 + 2, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         } else {
            this.fillWithBlocks(var1, var5, var12, var10, 0, var12, var10 + 2, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(var1, var5, var12, var10 + 1, 0, var12, var10 + 1, 7, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         }

         var12 = 7;
         if (var9.hasOpening[弟l.EAST.getIndex()]) {
            this.fillWithBlocks(var1, var5, var12, var10, 2, var12, var10 + 2, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(var1, var5, var12, var10, 5, var12, var10 + 2, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(var1, var5, var12, var10 + 2, 3, var12, var10 + 2, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         } else {
            this.fillWithBlocks(var1, var5, var12, var10, 0, var12, var10 + 2, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(var1, var5, var12, var10 + 1, 0, var12, var10 + 1, 7, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         }

         var9 = var8;
      }

      return true;
   }

   public Шн(ЗД var1, ЛЛ var2) {
      super(1р.OMDYR, var2);
   }

   public Шн(弟l var1, OЛ var2) {
      super(1р.OMDYR, 1, var1, var2, 1, 2, 1);
   }
}
