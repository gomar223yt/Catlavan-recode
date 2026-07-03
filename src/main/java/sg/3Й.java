package sg;

import java.util.Random;

public class 3Й extends пв implements 1р {
   OЛ roomDefinition;
   йщ ROUGH_PRISMARINE;
   йщ BRICKS_PRISMARINE;
   йщ SEA_LANTERN;

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      OЛ var8 = this.roomDefinition.connections[弟l.EAST.getIndex()];
      OЛ var9 = this.roomDefinition;
      OЛ var10 = var9.connections[弟l.UP.getIndex()];
      OЛ var11 = var8.connections[弟l.UP.getIndex()];
      if (this.roomDefinition.index / 25 > 0) {
         this.generateDefaultFloor(var1, var5, 8, 0, var8.hasOpening[弟l.DOWN.getIndex()]);
         this.generateDefaultFloor(var1, var5, 0, 0, var9.hasOpening[弟l.DOWN.getIndex()]);
      }

      if (var10.connections[弟l.UP.getIndex()] == null) {
         this.generateBoxOnFillOnly(var1, var5, 1, 8, 1, 7, 8, 6, ROUGH_PRISMARINE);
      }

      if (var11.connections[弟l.UP.getIndex()] == null) {
         this.generateBoxOnFillOnly(var1, var5, 8, 8, 1, 14, 8, 6, ROUGH_PRISMARINE);
      }

      for (int var12 = 1; var12 <= 7; var12++) {
         йщ var13 = BRICKS_PRISMARINE;
         if (var12 == 2 || var12 == 6) {
            var13 = ROUGH_PRISMARINE;
         }

         this.fillWithBlocks(var1, var5, 0, var12, 0, 0, var12, 7, var13, var13, false);
         this.fillWithBlocks(var1, var5, 15, var12, 0, 15, var12, 7, var13, var13, false);
         this.fillWithBlocks(var1, var5, 1, var12, 0, 15, var12, 0, var13, var13, false);
         this.fillWithBlocks(var1, var5, 1, var12, 7, 14, var12, 7, var13, var13, false);
      }

      this.fillWithBlocks(var1, var5, 2, 1, 3, 2, 7, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 3, 1, 2, 4, 7, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 3, 1, 5, 4, 7, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 13, 1, 3, 13, 7, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 11, 1, 2, 12, 7, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 11, 1, 5, 12, 7, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 5, 1, 3, 5, 3, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 10, 1, 3, 10, 3, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 5, 7, 2, 10, 7, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 5, 5, 2, 5, 7, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 10, 5, 2, 10, 7, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 5, 5, 5, 5, 7, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 10, 5, 5, 10, 7, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.setBlockState(var1, BRICKS_PRISMARINE, 6, 6, 2, var5);
      this.setBlockState(var1, BRICKS_PRISMARINE, 9, 6, 2, var5);
      this.setBlockState(var1, BRICKS_PRISMARINE, 6, 6, 5, var5);
      this.setBlockState(var1, BRICKS_PRISMARINE, 9, 6, 5, var5);
      this.fillWithBlocks(var1, var5, 5, 4, 3, 6, 4, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.fillWithBlocks(var1, var5, 9, 4, 3, 10, 4, 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      this.setBlockState(var1, SEA_LANTERN, 5, 4, 2, var5);
      this.setBlockState(var1, SEA_LANTERN, 5, 4, 5, var5);
      this.setBlockState(var1, SEA_LANTERN, 10, 4, 2, var5);
      this.setBlockState(var1, SEA_LANTERN, 10, 4, 5, var5);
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

      if (var10.hasOpening[弟l.SOUTH.getIndex()]) {
         this.makeOpening(var1, var5, 3, 5, 0, 4, 6, 0);
      }

      if (var10.hasOpening[弟l.NORTH.getIndex()]) {
         this.makeOpening(var1, var5, 3, 5, 7, 4, 6, 7);
      }

      if (var10.hasOpening[弟l.WEST.getIndex()]) {
         this.makeOpening(var1, var5, 0, 5, 3, 0, 6, 4);
      }

      if (var11.hasOpening[弟l.SOUTH.getIndex()]) {
         this.makeOpening(var1, var5, 11, 5, 0, 12, 6, 0);
      }

      if (var11.hasOpening[弟l.NORTH.getIndex()]) {
         this.makeOpening(var1, var5, 11, 5, 7, 12, 6, 7);
      }

      if (var11.hasOpening[弟l.EAST.getIndex()]) {
         this.makeOpening(var1, var5, 15, 5, 3, 15, 6, 4);
      }

      return true;
   }

   public _Й/* $VF was: 3Й*/(弟l var1, OЛ var2) {
      super(1р.OMDXYR, 1, var1, var2, 2, 2, 1);
   }

   public _Й/* $VF was: 3Й*/(ЗД var1, ЛЛ var2) {
      super(1р.OMDXYR, var2);
   }
}
