package sg;

import java.util.List;
import java.util.Random;

public class 2Щ extends 弟Ъ implements 1р {
   гб entryDoor;
   йщ CAVE_AIR;
   int roomType;
   сЮ boundingBox;

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      this.fillWithRandomizedBlocks(var1, var5, 0, 0, 0, 10, 6, 10, true, var4, Ър.STRONGHOLD_STONES);
      this.func_242917_a(var1, var4, var5, this.entryDoor, 4, 1, 0);
      this.fillWithBlocks(var1, var5, 4, 1, 10, 6, 3, 10, CAVE_AIR, CAVE_AIR, false);
      this.fillWithBlocks(var1, var5, 0, 1, 4, 0, 3, 6, CAVE_AIR, CAVE_AIR, false);
      this.fillWithBlocks(var1, var5, 10, 1, 4, 10, 3, 6, CAVE_AIR, CAVE_AIR, false);
      switch (this.roomType) {
         case 0:
            this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 5, 1, 5, var5);
            this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 5, 2, 5, var5);
            this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 5, 3, 5, var5);
            this.setBlockState(var1, (йщ)Рщ.WALL_TORCH.getDefaultState().with(5В.HORIZONTAL_FACING, 弟l.WEST), 4, 3, 5, var5);
            this.setBlockState(var1, (йщ)Рщ.WALL_TORCH.getDefaultState().with(5В.HORIZONTAL_FACING, 弟l.EAST), 6, 3, 5, var5);
            this.setBlockState(var1, (йщ)Рщ.WALL_TORCH.getDefaultState().with(5В.HORIZONTAL_FACING, 弟l.SOUTH), 5, 3, 4, var5);
            this.setBlockState(var1, (йщ)Рщ.WALL_TORCH.getDefaultState().with(5В.HORIZONTAL_FACING, 弟l.NORTH), 5, 3, 6, var5);
            this.setBlockState(var1, Рщ.SMOOTH_STONE_SLAB.getDefaultState(), 4, 1, 4, var5);
            this.setBlockState(var1, Рщ.SMOOTH_STONE_SLAB.getDefaultState(), 4, 1, 5, var5);
            this.setBlockState(var1, Рщ.SMOOTH_STONE_SLAB.getDefaultState(), 4, 1, 6, var5);
            this.setBlockState(var1, Рщ.SMOOTH_STONE_SLAB.getDefaultState(), 6, 1, 4, var5);
            this.setBlockState(var1, Рщ.SMOOTH_STONE_SLAB.getDefaultState(), 6, 1, 5, var5);
            this.setBlockState(var1, Рщ.SMOOTH_STONE_SLAB.getDefaultState(), 6, 1, 6, var5);
            this.setBlockState(var1, Рщ.SMOOTH_STONE_SLAB.getDefaultState(), 5, 1, 4, var5);
            this.setBlockState(var1, Рщ.SMOOTH_STONE_SLAB.getDefaultState(), 5, 1, 6, var5);
            break;
         case 1:
            for (int var13 = 0; var13 < 5; var13++) {
               this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 3, 1, 3 + var13, var5);
               this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 7, 1, 3 + var13, var5);
               this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 3 + var13, 1, 3, var5);
               this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 3 + var13, 1, 7, var5);
            }

            this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 5, 1, 5, var5);
            this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 5, 2, 5, var5);
            this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 5, 3, 5, var5);
            this.setBlockState(var1, Рщ.WATER.getDefaultState(), 5, 4, 5, var5);
            break;
         case 2:
            for (int var8 = 1; var8 <= 9; var8++) {
               this.setBlockState(var1, Рщ.COBBLESTONE.getDefaultState(), 1, 3, var8, var5);
               this.setBlockState(var1, Рщ.COBBLESTONE.getDefaultState(), 9, 3, var8, var5);
            }

            for (int var9 = 1; var9 <= 9; var9++) {
               this.setBlockState(var1, Рщ.COBBLESTONE.getDefaultState(), var9, 3, 1, var5);
               this.setBlockState(var1, Рщ.COBBLESTONE.getDefaultState(), var9, 3, 9, var5);
            }

            this.setBlockState(var1, Рщ.COBBLESTONE.getDefaultState(), 5, 1, 4, var5);
            this.setBlockState(var1, Рщ.COBBLESTONE.getDefaultState(), 5, 1, 6, var5);
            this.setBlockState(var1, Рщ.COBBLESTONE.getDefaultState(), 5, 3, 4, var5);
            this.setBlockState(var1, Рщ.COBBLESTONE.getDefaultState(), 5, 3, 6, var5);
            this.setBlockState(var1, Рщ.COBBLESTONE.getDefaultState(), 4, 1, 5, var5);
            this.setBlockState(var1, Рщ.COBBLESTONE.getDefaultState(), 6, 1, 5, var5);
            this.setBlockState(var1, Рщ.COBBLESTONE.getDefaultState(), 4, 3, 5, var5);
            this.setBlockState(var1, Рщ.COBBLESTONE.getDefaultState(), 6, 3, 5, var5);

            for (int var10 = 1; var10 <= 3; var10++) {
               this.setBlockState(var1, Рщ.COBBLESTONE.getDefaultState(), 4, var10, 4, var5);
               this.setBlockState(var1, Рщ.COBBLESTONE.getDefaultState(), 6, var10, 4, var5);
               this.setBlockState(var1, Рщ.COBBLESTONE.getDefaultState(), 4, var10, 6, var5);
               this.setBlockState(var1, Рщ.COBBLESTONE.getDefaultState(), 6, var10, 6, var5);
            }

            this.setBlockState(var1, Рщ.TORCH.getDefaultState(), 5, 3, 5, var5);

            for (int var11 = 2; var11 <= 8; var11++) {
               this.setBlockState(var1, Рщ.OAK_PLANKS.getDefaultState(), 2, 3, var11, var5);
               this.setBlockState(var1, Рщ.OAK_PLANKS.getDefaultState(), 3, 3, var11, var5);
               if (var11 <= 3 || var11 >= 7) {
                  this.setBlockState(var1, Рщ.OAK_PLANKS.getDefaultState(), 4, 3, var11, var5);
                  this.setBlockState(var1, Рщ.OAK_PLANKS.getDefaultState(), 5, 3, var11, var5);
                  this.setBlockState(var1, Рщ.OAK_PLANKS.getDefaultState(), 6, 3, var11, var5);
               }

               this.setBlockState(var1, Рщ.OAK_PLANKS.getDefaultState(), 7, 3, var11, var5);
               this.setBlockState(var1, Рщ.OAK_PLANKS.getDefaultState(), 8, 3, var11, var5);
            }

            йщ var12 = (йщ)Рщ.LADDER.getDefaultState().with(р诶.FACING, 弟l.WEST);
            this.setBlockState(var1, var12, 9, 1, 3, var5);
            this.setBlockState(var1, var12, 9, 2, 3, var5);
            this.setBlockState(var1, var12, 9, 3, 3, var5);
            this.generateChest(var1, var5, var4, 3, 4, 8, У2.CHESTS_STRONGHOLD_CROSSING);
      }

      return true;
   }

   @Override
   protected void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      var1.putInt("Type", this.roomType);
   }

   public _Щ/* $VF was: 2Щ*/(ЗД var1, ЛЛ var2) {
      super(1р.SHRC, var2);
      this.roomType = var2.getInt("Type");
   }

   public static 2Щ createPiece(List var0, Random var1, int var2, int var3, int var4, 弟l var5, int var6) {
      сЮ var7 = сЮ.getComponentToAddBoundingBox(var2, var3, var4, -4, -1, 0, 11, 7, 11, var5);
      return canStrongholdGoDeeper(var7) && ыц.findIntersecting(var0, var7) == null ? new 2Щ(var6, var1, var7, var5) : null;
   }

   @Override
   public void buildComponent(ыц var1, List var2, Random var3) {
      this.getNextComponentNormal((эк)var1, var2, var3, 4, 1);
      this.getNextComponentX((эк)var1, var2, var3, 1, 4);
      this.getNextComponentZ((эк)var1, var2, var3, 1, 4);
   }

   public _Щ/* $VF was: 2Щ*/(int var1, Random var2, сЮ var3, 弟l var4) {
      super(1р.SHRC, var1);
      this.setCoordBaseMode(var4);
      this.entryDoor = this.getRandomDoor(var2);
      this.boundingBox = var3;
      this.roomType = var2.nextInt(5);
   }
}
