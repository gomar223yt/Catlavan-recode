package sg;

import java.util.Random;

public class гБ extends пв implements 1р {
   OЛ roomDefinition;
   йщ ROUGH_PRISMARINE;
   йщ BRICKS_PRISMARINE;
   йщ DARK_PRISMARINE;
   йщ SEA_LANTERN;

   public гБ(ЗД var1, ЛЛ var2) {
      super(1р.OMDYZR, var2);
   }

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      OЛ var8 = this.roomDefinition.connections[弟l.NORTH.getIndex()];
      OЛ var9 = this.roomDefinition;
      OЛ var10 = var8.connections[弟l.UP.getIndex()];
      OЛ var11 = var9.connections[弟l.UP.getIndex()];
      if (this.roomDefinition.index / 25 > 0) {
         this.generateDefaultFloor(var1, var5, 0, 8, var8.hasOpening[弟l.DOWN.getIndex()]);
         this.generateDefaultFloor(var1, var5, 0, 0, var9.hasOpening[弟l.DOWN.getIndex()]);
      }

      if (var11.connections[弟l.UP.getIndex()] == null) {
         this.generateBoxOnFillOnly(var1, var5, 1, 8, 1, 6, 8, 7, ROUGH_PRISMARINE);
      }

      if (var10.connections[弟l.UP.getIndex()] == null) {
         this.generateBoxOnFillOnly(var1, var5, 1, 8, 8, 6, 8, 14, ROUGH_PRISMARINE);
      }

      for (int var12 = 1; var12 <= 7; var12++) {
         йщ var13 = BRICKS_PRISMARINE;
         if (var12 == 2 || var12 == 6) {
            var13 = ROUGH_PRISMARINE;
         }

         this.fillWithBlocks(var1, var5, 0, var12, 0, 0, var12, 15, var13, var13, false);
         this.fillWithBlocks(var1, var5, 7, var12, 0, 7, var12, 15, var13, var13, false);
         this.fillWithBlocks(var1, var5, 1, var12, 0, 6, var12, 0, var13, var13, false);
         this.fillWithBlocks(var1, var5, 1, var12, 15, 6, var12, 15, var13, var13, false);
      }

      for (int var14 = 1; var14 <= 7; var14++) {
         йщ var15 = DARK_PRISMARINE;
         if (var14 == 2 || var14 == 6) {
            var15 = SEA_LANTERN;
         }

         this.fillWithBlocks(var1, var5, 3, var14, 7, 4, var14, 8, var15, var15, false);
      }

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

      if (var11.hasOpening[弟l.SOUTH.getIndex()]) {
         this.makeOpening(var1, var5, 3, 5, 0, 4, 6, 0);
      }

      if (var11.hasOpening[弟l.EAST.getIndex()]) {
         this.makeOpening(var1, var5, 7, 5, 3, 7, 6, 4);
         this.fillWithBlocks(var1, var5, 5, 4, 2, 6, 4, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 6, 1, 2, 6, 3, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 6, 1, 5, 6, 3, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      }

      if (var11.hasOpening[弟l.WEST.getIndex()]) {
         this.makeOpening(var1, var5, 0, 5, 3, 0, 6, 4);
         this.fillWithBlocks(var1, var5, 1, 4, 2, 2, 4, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 1, 1, 2, 1, 3, 2, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 1, 1, 5, 1, 3, 5, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      }

      if (var10.hasOpening[弟l.NORTH.getIndex()]) {
         this.makeOpening(var1, var5, 3, 5, 15, 4, 6, 15);
      }

      if (var10.hasOpening[弟l.WEST.getIndex()]) {
         this.makeOpening(var1, var5, 0, 5, 11, 0, 6, 12);
         this.fillWithBlocks(var1, var5, 1, 4, 10, 2, 4, 13, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 1, 1, 10, 1, 3, 10, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 1, 1, 13, 1, 3, 13, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      }

      if (var10.hasOpening[弟l.EAST.getIndex()]) {
         this.makeOpening(var1, var5, 7, 5, 11, 7, 6, 12);
         this.fillWithBlocks(var1, var5, 5, 4, 10, 6, 4, 13, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 6, 1, 10, 6, 3, 10, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var5, 6, 1, 13, 6, 3, 13, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
      }

      return true;
   }

   public гБ(弟l var1, OЛ var2) {
      super(1р.OMDYZR, 1, var1, var2, 1, 2, 2);
   }
}
