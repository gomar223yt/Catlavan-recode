package sg;

import java.util.Random;

public class бш extends пв implements 1р {
   int mainDesign;
   OЛ roomDefinition;
   йщ ROUGH_PRISMARINE;
   йщ BRICKS_PRISMARINE;
   йщ SEA_LANTERN;
   йщ DARK_PRISMARINE;

   public бш(ЗД var1, ЛЛ var2) {
      super(1р.OMSIMPLE, var2);
   }

   public бш(弟l var1, OЛ var2, Random var3) {
      super(1р.OMSIMPLE, 1, var1, var2, 1, 1, 1);
      this.mainDesign = var3.nextInt(3);
   }

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      if (this.roomDefinition.index / 25 > 0) {
         this.generateDefaultFloor(var1, var5, 0, 0, this.roomDefinition.hasOpening[弟l.DOWN.getIndex()]);
      }

      if (this.roomDefinition.connections[弟l.UP.getIndex()] == null) {
         this.generateBoxOnFillOnly(var1, var5, 1, 4, 1, 6, 4, 6, ROUGH_PRISMARINE);
      }

      boolean var8 = this.mainDesign != 0
         && var4.nextBoolean()
         && !this.roomDefinition.hasOpening[弟l.DOWN.getIndex()]
         && !this.roomDefinition.hasOpening[弟l.UP.getIndex()]
         && this.roomDefinition.countOpenings() > 1;
      if (this.mainDesign == 0) {
         this.fillWithBlocks(var1, var5, 0, 1, 0, 2, 1, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 0, 3, 0, 2, 3, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 0, 2, 0, 0, 2, 2, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 1, 2, 0, 2, 2, 0, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.setBlockState(var1, SEA_LANTERN, 1, 2, 1, var5);
         this.fillWithBlocks(var1, var5, 5, 1, 0, 7, 1, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 5, 3, 0, 7, 3, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 7, 2, 0, 7, 2, 2, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 5, 2, 0, 6, 2, 0, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.setBlockState(var1, SEA_LANTERN, 6, 2, 1, var5);
         this.fillWithBlocks(var1, var5, 0, 1, 5, 2, 1, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 0, 3, 5, 2, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 0, 2, 5, 0, 2, 7, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 1, 2, 7, 2, 2, 7, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.setBlockState(var1, SEA_LANTERN, 1, 2, 6, var5);
         this.fillWithBlocks(var1, var5, 5, 1, 5, 7, 1, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 5, 3, 5, 7, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 7, 2, 5, 7, 2, 7, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 5, 2, 7, 6, 2, 7, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.setBlockState(var1, SEA_LANTERN, 6, 2, 6, var5);
         if (this.roomDefinition.hasOpening[弟l.SOUTH.getIndex()]) {
            this.fillWithBlocks(var1, var5, 3, 3, 0, 4, 3, 0, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         } else {
            this.fillWithBlocks(var1, var5, 3, 3, 0, 4, 3, 1, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(var1, var5, 3, 2, 0, 4, 2, 0, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(var1, var5, 3, 1, 0, 4, 1, 1, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         }

         if (this.roomDefinition.hasOpening[弟l.NORTH.getIndex()]) {
            this.fillWithBlocks(var1, var5, 3, 3, 7, 4, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         } else {
            this.fillWithBlocks(var1, var5, 3, 3, 6, 4, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(var1, var5, 3, 2, 7, 4, 2, 7, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(var1, var5, 3, 1, 6, 4, 1, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         }

         if (this.roomDefinition.hasOpening[弟l.WEST.getIndex()]) {
            this.fillWithBlocks(var1, var5, 0, 3, 3, 0, 3, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         } else {
            this.fillWithBlocks(var1, var5, 0, 3, 3, 1, 3, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(var1, var5, 0, 2, 3, 0, 2, 4, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(var1, var5, 0, 1, 3, 1, 1, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         }

         if (this.roomDefinition.hasOpening[弟l.EAST.getIndex()]) {
            this.fillWithBlocks(var1, var5, 7, 3, 3, 7, 3, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         } else {
            this.fillWithBlocks(var1, var5, 6, 3, 3, 7, 3, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(var1, var5, 7, 2, 3, 7, 2, 4, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(var1, var5, 6, 1, 3, 7, 1, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         }
      } else if (this.mainDesign == 1) {
         this.fillWithBlocks(var1, var5, 2, 1, 2, 2, 3, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 2, 1, 5, 2, 3, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 5, 1, 5, 5, 3, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 5, 1, 2, 5, 3, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.setBlockState(var1, SEA_LANTERN, 2, 2, 2, var5);
         this.setBlockState(var1, SEA_LANTERN, 2, 2, 5, var5);
         this.setBlockState(var1, SEA_LANTERN, 5, 2, 5, var5);
         this.setBlockState(var1, SEA_LANTERN, 5, 2, 2, var5);
         this.fillWithBlocks(var1, var5, 0, 1, 0, 1, 3, 0, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 0, 1, 1, 0, 3, 1, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 0, 1, 7, 1, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 0, 1, 6, 0, 3, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 6, 1, 7, 7, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 7, 1, 6, 7, 3, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 6, 1, 0, 7, 3, 0, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 7, 1, 1, 7, 3, 1, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.setBlockState(var1, ROUGH_PRISMARINE, 1, 2, 0, var5);
         this.setBlockState(var1, ROUGH_PRISMARINE, 0, 2, 1, var5);
         this.setBlockState(var1, ROUGH_PRISMARINE, 1, 2, 7, var5);
         this.setBlockState(var1, ROUGH_PRISMARINE, 0, 2, 6, var5);
         this.setBlockState(var1, ROUGH_PRISMARINE, 6, 2, 7, var5);
         this.setBlockState(var1, ROUGH_PRISMARINE, 7, 2, 6, var5);
         this.setBlockState(var1, ROUGH_PRISMARINE, 6, 2, 0, var5);
         this.setBlockState(var1, ROUGH_PRISMARINE, 7, 2, 1, var5);
         if (!this.roomDefinition.hasOpening[弟l.SOUTH.getIndex()]) {
            this.fillWithBlocks(var1, var5, 1, 3, 0, 6, 3, 0, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(var1, var5, 1, 2, 0, 6, 2, 0, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(var1, var5, 1, 1, 0, 6, 1, 0, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         }

         if (!this.roomDefinition.hasOpening[弟l.NORTH.getIndex()]) {
            this.fillWithBlocks(var1, var5, 1, 3, 7, 6, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(var1, var5, 1, 2, 7, 6, 2, 7, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(var1, var5, 1, 1, 7, 6, 1, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         }

         if (!this.roomDefinition.hasOpening[弟l.WEST.getIndex()]) {
            this.fillWithBlocks(var1, var5, 0, 3, 1, 0, 3, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(var1, var5, 0, 2, 1, 0, 2, 6, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(var1, var5, 0, 1, 1, 0, 1, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         }

         if (!this.roomDefinition.hasOpening[弟l.EAST.getIndex()]) {
            this.fillWithBlocks(var1, var5, 7, 3, 1, 7, 3, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(var1, var5, 7, 2, 1, 7, 2, 6, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
            this.fillWithBlocks(var1, var5, 7, 1, 1, 7, 1, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         }
      } else if (this.mainDesign == 2) {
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

         if (this.roomDefinition.hasOpening[弟l.NORTH.getIndex()]) {
            this.makeOpening(var1, var5, 3, 1, 7, 4, 2, 7);
         }

         if (this.roomDefinition.hasOpening[弟l.WEST.getIndex()]) {
            this.makeOpening(var1, var5, 0, 1, 3, 0, 2, 4);
         }

         if (this.roomDefinition.hasOpening[弟l.EAST.getIndex()]) {
            this.makeOpening(var1, var5, 7, 1, 3, 7, 2, 4);
         }
      }

      if (var8) {
         this.fillWithBlocks(var1, var5, 3, 1, 3, 4, 1, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 3, 2, 3, 4, 2, 4, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 3, 3, 3, 4, 3, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      }

      return true;
   }
}
