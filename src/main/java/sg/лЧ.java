package sg;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class лЧ extends пв implements 1р {
   йщ ROUGH_PRISMARINE;
   йщ BRICKS_PRISMARINE;
   йщ DARK_PRISMARINE;
   йщ DOT_DECO_DATA;
   йщ SEA_LANTERN;
   int GRIDROOM_SOURCE_INDEX;
   OЛ sourceRoom;
   int GRIDROOM_TOP_CONNECT_INDEX;
   int GRIDROOM_LEFTWING_CONNECT_INDEX;
   int GRIDROOM_RIGHTWING_CONNECT_INDEX;
   OЛ coreRoom;
   List childPieces = Lists.newArrayList();
   сЮ boundingBox;

   private void generateEntranceWall(Яу var1, Random var2, сЮ var3) {
      if (this.doesChunkIntersect(var3, 15, 20, 42, 21)) {
         this.fillWithBlocks(var1, var3, 15, 0, 21, 42, 0, 21, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.makeOpening(var1, var3, 26, 1, 21, 31, 3, 21);
         this.fillWithBlocks(var1, var3, 21, 12, 21, 36, 12, 21, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(var1, var3, 17, 11, 21, 40, 11, 21, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(var1, var3, 16, 10, 21, 41, 10, 21, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(var1, var3, 15, 7, 21, 42, 9, 21, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(var1, var3, 16, 6, 21, 41, 6, 21, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(var1, var3, 17, 5, 21, 40, 5, 21, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(var1, var3, 21, 4, 21, 36, 4, 21, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(var1, var3, 22, 3, 21, 26, 3, 21, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(var1, var3, 31, 3, 21, 35, 3, 21, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(var1, var3, 23, 2, 21, 25, 2, 21, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(var1, var3, 32, 2, 21, 34, 2, 21, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(var1, var3, 28, 4, 20, 29, 4, 21, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.setBlockState(var1, BRICKS_PRISMARINE, 27, 3, 21, var3);
         this.setBlockState(var1, BRICKS_PRISMARINE, 30, 3, 21, var3);
         this.setBlockState(var1, BRICKS_PRISMARINE, 26, 2, 21, var3);
         this.setBlockState(var1, BRICKS_PRISMARINE, 31, 2, 21, var3);
         this.setBlockState(var1, BRICKS_PRISMARINE, 25, 1, 21, var3);
         this.setBlockState(var1, BRICKS_PRISMARINE, 32, 1, 21, var3);

         for (int var4 = 0; var4 < 7; var4++) {
            this.setBlockState(var1, DARK_PRISMARINE, 28 - var4, 6 + var4, 21, var3);
            this.setBlockState(var1, DARK_PRISMARINE, 29 + var4, 6 + var4, 21, var3);
         }

         for (int var5 = 0; var5 < 4; var5++) {
            this.setBlockState(var1, DARK_PRISMARINE, 28 - var5, 9 + var5, 21, var3);
            this.setBlockState(var1, DARK_PRISMARINE, 29 + var5, 9 + var5, 21, var3);
         }

         this.setBlockState(var1, DARK_PRISMARINE, 28, 12, 21, var3);
         this.setBlockState(var1, DARK_PRISMARINE, 29, 12, 21, var3);

         for (int var6 = 0; var6 < 3; var6++) {
            this.setBlockState(var1, DARK_PRISMARINE, 22 - var6 * 2, 8, 21, var3);
            this.setBlockState(var1, DARK_PRISMARINE, 22 - var6 * 2, 9, 21, var3);
            this.setBlockState(var1, DARK_PRISMARINE, 35 + var6 * 2, 8, 21, var3);
            this.setBlockState(var1, DARK_PRISMARINE, 35 + var6 * 2, 9, 21, var3);
         }

         this.makeOpening(var1, var3, 15, 13, 21, 42, 15, 21);
         this.makeOpening(var1, var3, 15, 1, 21, 15, 6, 21);
         this.makeOpening(var1, var3, 16, 1, 21, 16, 5, 21);
         this.makeOpening(var1, var3, 17, 1, 21, 20, 4, 21);
         this.makeOpening(var1, var3, 21, 1, 21, 21, 3, 21);
         this.makeOpening(var1, var3, 22, 1, 21, 22, 2, 21);
         this.makeOpening(var1, var3, 23, 1, 21, 24, 1, 21);
         this.makeOpening(var1, var3, 42, 1, 21, 42, 6, 21);
         this.makeOpening(var1, var3, 41, 1, 21, 41, 5, 21);
         this.makeOpening(var1, var3, 37, 1, 21, 40, 4, 21);
         this.makeOpening(var1, var3, 36, 1, 21, 36, 3, 21);
         this.makeOpening(var1, var3, 33, 1, 21, 34, 1, 21);
         this.makeOpening(var1, var3, 35, 1, 21, 35, 2, 21);
      }
   }

   private void generateMiddleWall(Яу var1, Random var2, сЮ var3) {
      if (this.doesChunkIntersect(var3, 7, 21, 13, 50)) {
         this.fillWithBlocks(var1, var3, 7, 0, 21, 13, 0, 50, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.makeOpening(var1, var3, 7, 1, 21, 13, 10, 50);
         this.fillWithBlocks(var1, var3, 11, 8, 21, 13, 8, 53, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);

         for (int var4 = 0; var4 < 4; var4++) {
            this.fillWithBlocks(var1, var3, var4 + 7, var4 + 5, 21, var4 + 7, var4 + 5, 54, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         }

         for (byte var5 = 21; var5 <= 45; var5 += 3) {
            this.setBlockState(var1, DOT_DECO_DATA, 12, 9, var5, var3);
         }
      }

      if (this.doesChunkIntersect(var3, 44, 21, 50, 54)) {
         this.fillWithBlocks(var1, var3, 44, 0, 21, 50, 0, 50, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.makeOpening(var1, var3, 44, 1, 21, 50, 10, 50);
         this.fillWithBlocks(var1, var3, 44, 8, 21, 46, 8, 53, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);

         for (int var6 = 0; var6 < 4; var6++) {
            this.fillWithBlocks(var1, var3, 50 - var6, var6 + 5, 21, 50 - var6, var6 + 5, 54, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         }

         for (byte var7 = 21; var7 <= 45; var7 += 3) {
            this.setBlockState(var1, DOT_DECO_DATA, 45, 9, var7, var3);
         }
      }

      if (this.doesChunkIntersect(var3, 8, 44, 49, 54)) {
         this.fillWithBlocks(var1, var3, 14, 0, 44, 43, 0, 50, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.makeOpening(var1, var3, 14, 1, 44, 43, 10, 50);

         for (byte var8 = 12; var8 <= 45; var8 += 3) {
            this.setBlockState(var1, DOT_DECO_DATA, var8, 9, 45, var3);
            this.setBlockState(var1, DOT_DECO_DATA, var8, 9, 52, var3);
            if (var8 == 12 || var8 == 18 || var8 == 24 || var8 == 33 || var8 == 39 || var8 == 45) {
               this.setBlockState(var1, DOT_DECO_DATA, var8, 9, 47, var3);
               this.setBlockState(var1, DOT_DECO_DATA, var8, 9, 50, var3);
               this.setBlockState(var1, DOT_DECO_DATA, var8, 10, 45, var3);
               this.setBlockState(var1, DOT_DECO_DATA, var8, 10, 46, var3);
               this.setBlockState(var1, DOT_DECO_DATA, var8, 10, 51, var3);
               this.setBlockState(var1, DOT_DECO_DATA, var8, 10, 52, var3);
               this.setBlockState(var1, DOT_DECO_DATA, var8, 11, 47, var3);
               this.setBlockState(var1, DOT_DECO_DATA, var8, 11, 50, var3);
               this.setBlockState(var1, DOT_DECO_DATA, var8, 12, 48, var3);
               this.setBlockState(var1, DOT_DECO_DATA, var8, 12, 49, var3);
            }
         }

         for (int var9 = 0; var9 < 3; var9++) {
            this.fillWithBlocks(var1, var3, 8 + var9, 5 + var9, 54, 49 - var9, 5 + var9, 54, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         }

         this.fillWithBlocks(var1, var3, 11, 8, 54, 46, 8, 54, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var3, 14, 8, 44, 43, 8, 53, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
      }
   }

   private void generateRoofPiece(Яу var1, Random var2, сЮ var3) {
      if (this.doesChunkIntersect(var3, 21, 21, 36, 36)) {
         this.fillWithBlocks(var1, var3, 21, 0, 22, 36, 0, 36, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.makeOpening(var1, var3, 21, 1, 22, 36, 23, 36);

         for (int var4 = 0; var4 < 4; var4++) {
            this.fillWithBlocks(var1, var3, 21 + var4, 13 + var4, 21 + var4, 36 - var4, 13 + var4, 21 + var4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(var1, var3, 21 + var4, 13 + var4, 36 - var4, 36 - var4, 13 + var4, 36 - var4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(var1, var3, 21 + var4, 13 + var4, 22 + var4, 21 + var4, 13 + var4, 35 - var4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(var1, var3, 36 - var4, 13 + var4, 22 + var4, 36 - var4, 13 + var4, 35 - var4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         }

         this.fillWithBlocks(var1, var3, 25, 16, 25, 32, 16, 32, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(var1, var3, 25, 17, 25, 25, 19, 25, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var3, 32, 17, 25, 32, 19, 25, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var3, 25, 17, 32, 25, 19, 32, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.fillWithBlocks(var1, var3, 32, 17, 32, 32, 19, 32, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         this.setBlockState(var1, BRICKS_PRISMARINE, 26, 20, 26, var3);
         this.setBlockState(var1, BRICKS_PRISMARINE, 27, 21, 27, var3);
         this.setBlockState(var1, SEA_LANTERN, 27, 20, 27, var3);
         this.setBlockState(var1, BRICKS_PRISMARINE, 26, 20, 31, var3);
         this.setBlockState(var1, BRICKS_PRISMARINE, 27, 21, 30, var3);
         this.setBlockState(var1, SEA_LANTERN, 27, 20, 30, var3);
         this.setBlockState(var1, BRICKS_PRISMARINE, 31, 20, 31, var3);
         this.setBlockState(var1, BRICKS_PRISMARINE, 30, 21, 30, var3);
         this.setBlockState(var1, SEA_LANTERN, 30, 20, 30, var3);
         this.setBlockState(var1, BRICKS_PRISMARINE, 31, 20, 26, var3);
         this.setBlockState(var1, BRICKS_PRISMARINE, 30, 21, 27, var3);
         this.setBlockState(var1, SEA_LANTERN, 30, 20, 27, var3);
         this.fillWithBlocks(var1, var3, 28, 21, 27, 29, 21, 27, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(var1, var3, 27, 21, 28, 27, 21, 29, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(var1, var3, 28, 21, 30, 29, 21, 30, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(var1, var3, 30, 21, 28, 30, 21, 29, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
      }
   }

   private List generateRoomGraph(Random var1) {
      OЛ[] var2 = new OЛ[75];

      for (int var3 = 0; var3 < 5; var3++) {
         for (int var4 = 0; var4 < 4; var4++) {
            boolean var5 = false;
            int var6 = getRoomIndex(var3, 0, var4);
            var2[var6] = new OЛ(var6);
         }
      }

      for (int var15 = 0; var15 < 5; var15++) {
         for (int var19 = 0; var19 < 4; var19++) {
            boolean var23 = true;
            int var27 = getRoomIndex(var15, 1, var19);
            var2[var27] = new OЛ(var27);
         }
      }

      for (int var16 = 1; var16 < 4; var16++) {
         for (int var20 = 0; var20 < 2; var20++) {
            byte var24 = 2;
            int var28 = getRoomIndex(var16, 2, var20);
            var2[var28] = new OЛ(var28);
         }
      }

      this.sourceRoom = var2[GRIDROOM_SOURCE_INDEX];

      for (int var17 = 0; var17 < 5; var17++) {
         for (int var21 = 0; var21 < 5; var21++) {
            for (int var25 = 0; var25 < 3; var25++) {
               int var29 = getRoomIndex(var17, var25, var21);
               if (var2[var29] != null) {
                  for (弟l var10 : 弟l.values()) {
                     int var11 = var17 + var10.getXOffset();
                     int var12 = var25 + var10.getYOffset();
                     int var13 = var21 + var10.getZOffset();
                     if (var11 >= 0 && var11 < 5 && var13 >= 0 && var13 < 5 && var12 >= 0 && var12 < 3) {
                        int var14 = getRoomIndex(var11, var12, var13);
                        if (var2[var14] != null) {
                           if (var13 == var21) {
                              var2[var29].setConnection(var10, var2[var14]);
                           } else {
                              var2[var29].setConnection(var10.getOpposite(), var2[var14]);
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      OЛ var18 = new OЛ(1003);
      OЛ var22 = new OЛ(1001);
      OЛ var26 = new OЛ(1002);
      var2[GRIDROOM_TOP_CONNECT_INDEX].setConnection(弟l.UP, var18);
      var2[GRIDROOM_LEFTWING_CONNECT_INDEX].setConnection(弟l.SOUTH, var22);
      var2[GRIDROOM_RIGHTWING_CONNECT_INDEX].setConnection(弟l.SOUTH, var26);
      var18.claimed = true;
      var22.claimed = true;
      var26.claimed = true;
      this.sourceRoom.isSource = true;
      this.coreRoom = var2[getRoomIndex(var1.nextInt(4), 0, 2)];
      this.coreRoom.claimed = true;
      this.coreRoom.connections[弟l.EAST.getIndex()].claimed = true;
      this.coreRoom.connections[弟l.NORTH.getIndex()].claimed = true;
      this.coreRoom.connections[弟l.EAST.getIndex()].connections[弟l.NORTH.getIndex()].claimed = true;
      this.coreRoom.connections[弟l.UP.getIndex()].claimed = true;
      this.coreRoom.connections[弟l.EAST.getIndex()].connections[弟l.UP.getIndex()].claimed = true;
      this.coreRoom.connections[弟l.NORTH.getIndex()].connections[弟l.UP.getIndex()].claimed = true;
      this.coreRoom.connections[弟l.EAST.getIndex()].connections[弟l.NORTH.getIndex()].connections[弟l.UP.getIndex()].claimed = true;
      ArrayList var30 = Lists.newArrayList();

      for (OЛ var37 : var2) {
         if (var37 != null) {
            var37.updateOpenings();
            var30.add(var37);
         }
      }

      var18.updateOpenings();
      Collections.shuffle(var30, var1);
      int var32 = 1;

      for (OЛ var36 : var30) {
         int var38 = 0;
         int var39 = 0;

         while (var38 < 2 && var39 < 5) {
            var39++;
            int var40 = var1.nextInt(6);
            if (var36.hasOpening[var40]) {
               int var41 = 弟l.byIndex(var40).getOpposite().getIndex();
               var36.hasOpening[var40] = false;
               var36.connections[var40].hasOpening[var41] = false;
               if (var36.findSource(var32++) && var36.connections[var40].findSource(var32++)) {
                  var38++;
               } else {
                  var36.hasOpening[var40] = true;
                  var36.connections[var40].hasOpening[var41] = true;
               }
            }
         }
      }

      var30.add(var18);
      var30.add(var22);
      var30.add(var26);
      return var30;
   }

   private void generateLowerWall(Яу var1, Random var2, сЮ var3) {
      if (this.doesChunkIntersect(var3, 0, 21, 6, 58)) {
         this.fillWithBlocks(var1, var3, 0, 0, 21, 6, 0, 57, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.makeOpening(var1, var3, 0, 1, 21, 6, 7, 57);
         this.fillWithBlocks(var1, var3, 4, 4, 21, 6, 4, 53, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);

         for (int var4 = 0; var4 < 4; var4++) {
            this.fillWithBlocks(var1, var3, var4, var4 + 1, 21, var4, var4 + 1, 57 - var4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         }

         for (byte var5 = 23; var5 < 53; var5 += 3) {
            this.setBlockState(var1, DOT_DECO_DATA, 5, 5, var5, var3);
         }

         this.setBlockState(var1, DOT_DECO_DATA, 5, 5, 52, var3);

         for (int var6 = 0; var6 < 4; var6++) {
            this.fillWithBlocks(var1, var3, var6, var6 + 1, 21, var6, var6 + 1, 57 - var6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         }

         this.fillWithBlocks(var1, var3, 4, 1, 52, 6, 3, 52, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(var1, var3, 5, 1, 51, 5, 3, 53, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
      }

      if (this.doesChunkIntersect(var3, 51, 21, 58, 58)) {
         this.fillWithBlocks(var1, var3, 51, 0, 21, 57, 0, 57, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.makeOpening(var1, var3, 51, 1, 21, 57, 7, 57);
         this.fillWithBlocks(var1, var3, 51, 4, 21, 53, 4, 53, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);

         for (int var7 = 0; var7 < 4; var7++) {
            this.fillWithBlocks(var1, var3, 57 - var7, var7 + 1, 21, 57 - var7, var7 + 1, 57 - var7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         }

         for (byte var8 = 23; var8 < 53; var8 += 3) {
            this.setBlockState(var1, DOT_DECO_DATA, 52, 5, var8, var3);
         }

         this.setBlockState(var1, DOT_DECO_DATA, 52, 5, 52, var3);
         this.fillWithBlocks(var1, var3, 51, 1, 52, 53, 3, 52, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(var1, var3, 52, 1, 51, 52, 3, 53, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
      }

      if (this.doesChunkIntersect(var3, 0, 51, 57, 57)) {
         this.fillWithBlocks(var1, var3, 7, 0, 51, 50, 0, 57, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.makeOpening(var1, var3, 7, 1, 51, 50, 10, 57);

         for (int var9 = 0; var9 < 4; var9++) {
            this.fillWithBlocks(var1, var3, var9 + 1, var9 + 1, 57 - var9, 56 - var9, var9 + 1, 57 - var9, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         }
      }
   }

   public лЧ(ЗД var1, ЛЛ var2) {
      super(1р.OMB, var2);
   }

   private void generateWing(boolean var1, int var2, Яу var3, Random var4, сЮ var5) {
      byte var6 = 24;
      if (this.doesChunkIntersect(var5, var2, 0, var2 + 23, 20)) {
         this.fillWithBlocks(var3, var5, var2 + 0, 0, 0, var2 + 24, 0, 20, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.makeOpening(var3, var5, var2 + 0, 1, 0, var2 + 24, 10, 20);

         for (int var7 = 0; var7 < 4; var7++) {
            this.fillWithBlocks(var3, var5, var2 + var7, var7 + 1, var7, var2 + var7, var7 + 1, 20, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(var3, var5, var2 + var7 + 7, var7 + 5, var7 + 7, var2 + var7 + 7, var7 + 5, 20, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(var3, var5, var2 + 17 - var7, var7 + 5, var7 + 7, var2 + 17 - var7, var7 + 5, 20, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(var3, var5, var2 + 24 - var7, var7 + 1, var7, var2 + 24 - var7, var7 + 1, 20, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(var3, var5, var2 + var7 + 1, var7 + 1, var7, var2 + 23 - var7, var7 + 1, var7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(
               var3, var5, var2 + var7 + 8, var7 + 5, var7 + 7, var2 + 16 - var7, var7 + 5, var7 + 7, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false
            );
         }

         this.fillWithBlocks(var3, var5, var2 + 4, 4, 4, var2 + 6, 4, 20, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(var3, var5, var2 + 7, 4, 4, var2 + 17, 4, 6, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(var3, var5, var2 + 18, 4, 4, var2 + 20, 4, 20, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(var3, var5, var2 + 11, 8, 11, var2 + 13, 8, 20, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.setBlockState(var3, DOT_DECO_DATA, var2 + 12, 9, 12, var5);
         this.setBlockState(var3, DOT_DECO_DATA, var2 + 12, 9, 15, var5);
         this.setBlockState(var3, DOT_DECO_DATA, var2 + 12, 9, 18, var5);
         int var11 = var2 + (var1 ? 19 : 5);
         int var8 = var2 + (var1 ? 5 : 19);

         for (byte var9 = 20; var9 >= 5; var9 -= 3) {
            this.setBlockState(var3, DOT_DECO_DATA, var11, 5, var9, var5);
         }

         for (byte var12 = 19; var12 >= 7; var12 -= 3) {
            this.setBlockState(var3, DOT_DECO_DATA, var8, 5, var12, var5);
         }

         for (int var13 = 0; var13 < 4; var13++) {
            int var10 = var1 ? var2 + 24 - (17 - var13 * 3) : var2 + 17 - var13 * 3;
            this.setBlockState(var3, DOT_DECO_DATA, var10, 5, 5, var5);
         }

         this.setBlockState(var3, DOT_DECO_DATA, var8, 5, 5, var5);
         this.fillWithBlocks(var3, var5, var2 + 11, 1, 12, var2 + 13, 7, 12, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(var3, var5, var2 + 12, 1, 11, var2 + 12, 7, 13, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
      }
   }

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      int var8 = Math.max(var1.getSeaLevel(), 64) - this.boundingBox.minY;
      this.makeOpening(var1, var5, 0, 0, 0, 58, var8, 58);
      this.generateWing(false, 0, var1, var4, var5);
      this.generateWing(true, 33, var1, var4, var5);
      this.generateEntranceArchs(var1, var4, var5);
      this.generateEntranceWall(var1, var4, var5);
      this.generateRoofPiece(var1, var4, var5);
      this.generateLowerWall(var1, var4, var5);
      this.generateMiddleWall(var1, var4, var5);
      this.generateUpperWall(var1, var4, var5);

      for (int var9 = 0; var9 < 7; var9++) {
         int var10 = 0;

         while (var10 < 7) {
            if (var10 == 0 && var9 == 3) {
               var10 = 6;
            }

            int var11 = var9 * 9;
            int var12 = var10 * 9;

            for (int var13 = 0; var13 < 4; var13++) {
               for (int var14 = 0; var14 < 4; var14++) {
                  this.setBlockState(var1, BRICKS_PRISMARINE, var11 + var13, 0, var12 + var14, var5);
                  this.replaceAirAndLiquidDownwards(var1, BRICKS_PRISMARINE, var11 + var13, -1, var12 + var14, var5);
               }
            }

            if (var9 != 0 && var9 != 6) {
               var10 += 6;
            } else {
               var10++;
            }
         }
      }

      for (int var15 = 0; var15 < 5; var15++) {
         this.makeOpening(var1, var5, -1 - var15, 0 + var15 * 2, -1 - var15, -1 - var15, 23, 58 + var15);
         this.makeOpening(var1, var5, 58 + var15, 0 + var15 * 2, -1 - var15, 58 + var15, 23, 58 + var15);
         this.makeOpening(var1, var5, 0 - var15, 0 + var15 * 2, -1 - var15, 57 + var15, 23, -1 - var15);
         this.makeOpening(var1, var5, 0 - var15, 0 + var15 * 2, 58 + var15, 57 + var15, 23, 58 + var15);
      }

      for (пв var17 : this.childPieces) {
         if (var17.getBoundingBox().intersectsWith(var5)) {
            var17.func_230383_a_(var1, var2, var3, var4, var5, var6, var7);
         }
      }

      return true;
   }

   private void generateUpperWall(Яу var1, Random var2, сЮ var3) {
      if (this.doesChunkIntersect(var3, 14, 21, 20, 43)) {
         this.fillWithBlocks(var1, var3, 14, 0, 21, 20, 0, 43, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.makeOpening(var1, var3, 14, 1, 22, 20, 14, 43);
         this.fillWithBlocks(var1, var3, 18, 12, 22, 20, 12, 39, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(var1, var3, 18, 12, 21, 20, 12, 21, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);

         for (int var4 = 0; var4 < 4; var4++) {
            this.fillWithBlocks(var1, var3, var4 + 14, var4 + 9, 21, var4 + 14, var4 + 9, 43 - var4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         }

         for (byte var5 = 23; var5 <= 39; var5 += 3) {
            this.setBlockState(var1, DOT_DECO_DATA, 19, 13, var5, var3);
         }
      }

      if (this.doesChunkIntersect(var3, 37, 21, 43, 43)) {
         this.fillWithBlocks(var1, var3, 37, 0, 21, 43, 0, 43, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.makeOpening(var1, var3, 37, 1, 22, 43, 14, 43);
         this.fillWithBlocks(var1, var3, 37, 12, 22, 39, 12, 39, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.fillWithBlocks(var1, var3, 37, 12, 21, 39, 12, 21, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);

         for (int var6 = 0; var6 < 4; var6++) {
            this.fillWithBlocks(var1, var3, 43 - var6, var6 + 9, 21, 43 - var6, var6 + 9, 43 - var6, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         }

         for (byte var7 = 23; var7 <= 39; var7 += 3) {
            this.setBlockState(var1, DOT_DECO_DATA, 38, 13, var7, var3);
         }
      }

      if (this.doesChunkIntersect(var3, 15, 37, 42, 43)) {
         this.fillWithBlocks(var1, var3, 21, 0, 37, 36, 0, 43, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         this.makeOpening(var1, var3, 21, 1, 37, 36, 14, 43);
         this.fillWithBlocks(var1, var3, 21, 12, 37, 36, 12, 39, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);

         for (int var8 = 0; var8 < 4; var8++) {
            this.fillWithBlocks(var1, var3, 15 + var8, var8 + 9, 43 - var8, 42 - var8, var8 + 9, 43 - var8, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
         }

         for (byte var9 = 21; var9 <= 36; var9 += 3) {
            this.setBlockState(var1, DOT_DECO_DATA, var9, 13, 38, var3);
         }
      }
   }

   public лЧ(Random var1, int var2, int var3, 弟l var4) {
      super(1р.OMB, 0);
      this.setCoordBaseMode(var4);
      弟l var5 = this.getCoordBaseMode();
      if (var5.getAxis() == 弟l$ы.Z) {
         this.boundingBox = new сЮ(var2, 39, var3, var2 + 58 - 1, 61, var3 + 58 - 1);
      } else {
         this.boundingBox = new сЮ(var2, 39, var3, var2 + 58 - 1, 61, var3 + 58 - 1);
      }

      List var6 = this.generateRoomGraph(var1);
      this.sourceRoom.claimed = true;
      this.childPieces.add(new яГ(var5, this.sourceRoom));
      this.childPieces.add(new ЯЛ(var5, this.coreRoom));
      ArrayList var7 = Lists.newArrayList();
      var7.add(new ГЯ());
      var7.add(new lФ());
      var7.add(new Ел());
      var7.add(new ж必());
      var7.add(new 诶б());
      var7.add(new ук());
      var7.add(new Жш());

      for (OЛ var9 : var6) {
         if (!var9.claimed && !var9.isSpecial()) {
            for (Ач var11 : var7) {
               if (var11.fits(var9)) {
                  this.childPieces.add(var11.create(var5, var9, var1));
                  break;
               }
            }
         }
      }

      int var15 = this.boundingBox.minY;
      int var16 = this.getXWithOffset(9, 22);
      int var17 = this.getZWithOffset(9, 22);

      for (пв var12 : this.childPieces) {
         var12.getBoundingBox().offset(var16, var15, var17);
      }

      сЮ var19 = сЮ.createProper(
         this.getXWithOffset(1, 1),
         this.getYWithOffset(1),
         this.getZWithOffset(1, 1),
         this.getXWithOffset(23, 21),
         this.getYWithOffset(8),
         this.getZWithOffset(23, 21)
      );
      сЮ var20 = сЮ.createProper(
         this.getXWithOffset(34, 1),
         this.getYWithOffset(1),
         this.getZWithOffset(34, 1),
         this.getXWithOffset(56, 21),
         this.getYWithOffset(8),
         this.getZWithOffset(56, 21)
      );
      сЮ var13 = сЮ.createProper(
         this.getXWithOffset(22, 22),
         this.getYWithOffset(13),
         this.getZWithOffset(22, 22),
         this.getXWithOffset(35, 35),
         this.getYWithOffset(17),
         this.getZWithOffset(35, 35)
      );
      int var14 = var1.nextInt();
      this.childPieces.add(new гй(var5, var19, var14++));
      this.childPieces.add(new гй(var5, var20, var14++));
      this.childPieces.add(new 7ы(var5, var13));
   }

   private void generateEntranceArchs(Яу var1, Random var2, сЮ var3) {
      if (this.doesChunkIntersect(var3, 22, 5, 35, 17)) {
         this.makeOpening(var1, var3, 25, 0, 0, 32, 8, 20);

         for (int var4 = 0; var4 < 4; var4++) {
            this.fillWithBlocks(var1, var3, 24, 2, 5 + var4 * 4, 24, 4, 5 + var4 * 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(var1, var3, 22, 4, 5 + var4 * 4, 23, 4, 5 + var4 * 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.setBlockState(var1, BRICKS_PRISMARINE, 25, 5, 5 + var4 * 4, var3);
            this.setBlockState(var1, BRICKS_PRISMARINE, 26, 6, 5 + var4 * 4, var3);
            this.setBlockState(var1, SEA_LANTERN, 26, 5, 5 + var4 * 4, var3);
            this.fillWithBlocks(var1, var3, 33, 2, 5 + var4 * 4, 33, 4, 5 + var4 * 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.fillWithBlocks(var1, var3, 34, 4, 5 + var4 * 4, 35, 4, 5 + var4 * 4, BRICKS_PRISMARINE, BRICKS_PRISMARINE, false);
            this.setBlockState(var1, BRICKS_PRISMARINE, 32, 5, 5 + var4 * 4, var3);
            this.setBlockState(var1, BRICKS_PRISMARINE, 31, 6, 5 + var4 * 4, var3);
            this.setBlockState(var1, SEA_LANTERN, 31, 5, 5 + var4 * 4, var3);
            this.fillWithBlocks(var1, var3, 27, 6, 5 + var4 * 4, 30, 6, 5 + var4 * 4, ROUGH_PRISMARINE, ROUGH_PRISMARINE, false);
         }
      }
   }
}
