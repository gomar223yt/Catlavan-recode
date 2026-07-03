package sg;

import java.util.Random;

public class Э0 extends пв implements 1р {
   OЛ roomDefinition;
   йщ ROUGH_PRISMARINE;
   йщ BRICKS_PRISMARINE;
   йщ SEA_LANTERN;

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      OЛ var8 = this.roomDefinition.connections[弟l.EAST.getIndex()];
      OЛ var9 = this.roomDefinition;
      if (this.roomDefinition.index / 25 > 0) {
         this.generateDefaultFloor(var1, var5, 8, 0, var8.hasOpening[弟l.DOWN.getIndex()]);
         this.generateDefaultFloor(var1, var5, 0, 0, var9.hasOpening[弟l.DOWN.getIndex()]);
      }

      if (var9.connections[弟l.UP.getIndex()] == null) {
         this.generateBoxOnFillOnly(var1, var5, 1, 4, 1, 7, 4, 6, ROUGH_PRISMARINE);
      }

      if (var8.connections[弟l.UP.getIndex()] == null) {
         this.generateBoxOnFillOnly(var1, var5, 8, 4, 1, 14, 4, 6, ROUGH_PRISMARINE);
      }

      this.fillWithBlocks(var1, var5, 0, 3, 0, 0, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 15, 3, 0, 15, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 1, 3, 0, 15, 3, 0, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 1, 3, 7, 14, 3, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 0, 2, 0, 0, 2, 7, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 15, 2, 0, 15, 2, 7, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 1, 2, 0, 15, 2, 0, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 1, 2, 7, 14, 2, 7, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 0, 1, 0, 0, 1, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 15, 1, 0, 15, 1, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 1, 1, 0, 15, 1, 0, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 1, 1, 7, 14, 1, 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 5, 1, 0, 10, 1, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 6, 2, 0, 9, 2, 3, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 5, 3, 0, 10, 3, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.setBlockState(var1, SEA_LANTERN, 6, 2, 3, var5);
      this.setBlockState(var1, SEA_LANTERN, 9, 2, 3, var5);
      if (var9.hasOpening[弟l.SOUTH.getIndex()]) {
         this.makeOpening(var1, var5, 3, 1, 0, 4, 2, 0);
      }

      if (var9.hasOpening[弟l.NORTH.getIndex()]) {
         this.makeOpening(var1, var5, 3, 1, 7, 4, 2, 7);
      }

      if (var9.hasOpening[弟l.WEST.getIndex()]) {
         this.makeOpening(var1, var5, 0, 1, 3, 0, 2, 4);
      }

      if (var8.hasOpening[弟l.SOUTH.getIndex()]) {
         this.makeOpening(var1, var5, 11, 1, 0, 12, 2, 0);
      }

      if (var8.hasOpening[弟l.NORTH.getIndex()]) {
         this.makeOpening(var1, var5, 11, 1, 7, 12, 2, 7);
      }

      if (var8.hasOpening[弟l.EAST.getIndex()]) {
         this.makeOpening(var1, var5, 15, 1, 3, 15, 2, 4);
      }

      return true;
   }

   public Э0(ЗД var1, ЛЛ var2) {
      super(1р.OMDXR, var2);
   }

   public Э0(弟l var1, OЛ var2) {
      super(1р.OMDXR, 1, var1, var2, 2, 1, 1);
   }
}
