package sg;

import java.util.Random;

public class ьЖ extends пв implements 1р {
   OЛ roomDefinition;
   йщ ROUGH_PRISMARINE;
   йщ BRICKS_PRISMARINE;
   йщ SEA_LANTERN;

   public ьЖ(ЗД var1, ЛЛ var2) {
      super(1р.OMDZR, var2);
   }

   public ьЖ(弟l var1, OЛ var2) {
      super(1р.OMDZR, 1, var1, var2, 1, 1, 2);
   }

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      OЛ var8 = this.roomDefinition.connections[弟l.NORTH.getIndex()];
      OЛ var9 = this.roomDefinition;
      if (this.roomDefinition.index / 25 > 0) {
         this.generateDefaultFloor(var1, var5, 0, 8, var8.hasOpening[弟l.DOWN.getIndex()]);
         this.generateDefaultFloor(var1, var5, 0, 0, var9.hasOpening[弟l.DOWN.getIndex()]);
      }

      if (var9.connections[弟l.UP.getIndex()] == null) {
         this.generateBoxOnFillOnly(var1, var5, 1, 4, 1, 6, 4, 7, ROUGH_PRISMARINE);
      }

      if (var8.connections[弟l.UP.getIndex()] == null) {
         this.generateBoxOnFillOnly(var1, var5, 1, 4, 8, 6, 4, 14, ROUGH_PRISMARINE);
      }

      this.fillWithBlocks(var1, var5, 0, 3, 0, 0, 3, 15, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 7, 3, 0, 7, 3, 15, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 1, 3, 0, 7, 3, 0, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 1, 3, 15, 6, 3, 15, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 0, 2, 0, 0, 2, 15, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 7, 2, 0, 7, 2, 15, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 1, 2, 0, 7, 2, 0, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 1, 2, 15, 6, 2, 15, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 0, 1, 0, 0, 1, 15, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 7, 1, 0, 7, 1, 15, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 1, 1, 0, 7, 1, 0, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 1, 1, 15, 6, 1, 15, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 1, 1, 1, 1, 1, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 6, 1, 1, 6, 1, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 1, 3, 1, 1, 3, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 6, 3, 1, 6, 3, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 1, 1, 13, 1, 1, 14, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 6, 1, 13, 6, 1, 14, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 1, 3, 13, 1, 3, 14, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 6, 3, 13, 6, 3, 14, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 2, 1, 6, 2, 3, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 5, 1, 6, 5, 3, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 2, 1, 9, 2, 3, 9, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 5, 1, 9, 5, 3, 9, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 3, 2, 6, 4, 2, 6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 3, 2, 9, 4, 2, 9, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 2, 2, 7, 2, 2, 8, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 5, 2, 7, 5, 2, 8, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.setBlockState(var1, SEA_LANTERN, 2, 2, 5, var5);
      this.setBlockState(var1, SEA_LANTERN, 5, 2, 5, var5);
      this.setBlockState(var1, SEA_LANTERN, 2, 2, 10, var5);
      this.setBlockState(var1, SEA_LANTERN, 5, 2, 10, var5);
      this.setBlockState(var1, BRICKS_PRISMARINE, 2, 3, 5, var5);
      this.setBlockState(var1, BRICKS_PRISMARINE, 5, 3, 5, var5);
      this.setBlockState(var1, BRICKS_PRISMARINE, 2, 3, 10, var5);
      this.setBlockState(var1, BRICKS_PRISMARINE, 5, 3, 10, var5);
      if (var9.hasOpening[弟l.SOUTH.getIndex()]) {
         this.makeOpening(var1, var5, 3, 1, 0, 4, 2, 0);
      }

      if (var9.hasOpening[弟l.EAST.getIndex()]) {
         this.makeOpening(var1, var5, 7, 1, 3, 7, 2, 4);
      }

      if (var9.hasOpening[弟l.WEST.getIndex()]) {
         this.makeOpening(var1, var5, 0, 1, 3, 0, 2, 4);
      }

      if (var8.hasOpening[弟l.NORTH.getIndex()]) {
         this.makeOpening(var1, var5, 3, 1, 15, 4, 2, 15);
      }

      if (var8.hasOpening[弟l.WEST.getIndex()]) {
         this.makeOpening(var1, var5, 0, 1, 11, 0, 2, 12);
      }

      if (var8.hasOpening[弟l.EAST.getIndex()]) {
         this.makeOpening(var1, var5, 7, 1, 11, 7, 2, 12);
      }

      return true;
   }
}
