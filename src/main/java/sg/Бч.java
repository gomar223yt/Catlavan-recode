package sg;

import java.util.List;
import java.util.Random;

public class Бч extends 弟Ъ implements 1р {
   boolean isLargeRoom;
   гб entryDoor;
   сЮ boundingBox;
   йщ CAVE_AIR;

   @Override
   protected void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      var1.putBoolean("Tall", this.isLargeRoom);
   }

   public Бч(ЗД var1, ЛЛ var2) {
      super(1р.SHLI, var2);
      this.isLargeRoom = var2.getBoolean("Tall");
   }

   public Бч(int var1, Random var2, сЮ var3, 弟l var4) {
      super(1р.SHLI, var1);
      this.setCoordBaseMode(var4);
      this.entryDoor = this.getRandomDoor(var2);
      this.boundingBox = var3;
      this.isLargeRoom = var3.getYSize() > 6;
   }

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      byte var8 = 11;
      if (!this.isLargeRoom) {
         var8 = 6;
      }

      this.fillWithRandomizedBlocks(var1, var5, 0, 0, 0, 13, var8 - 1, 14, true, var4, Ър.STRONGHOLD_STONES);
      this.func_242917_a(var1, var4, var5, this.entryDoor, 4, 1, 0);
      this.generateMaybeBox(var1, var5, var4, 0.07F, 2, 1, 1, 11, 4, 13, Рщ.COBWEB.getDefaultState(), Рщ.COBWEB.getDefaultState(), false, false);
      boolean var9 = true;
      byte var10 = 12;

      for (int var11 = 1; var11 <= 13; var11++) {
         if ((var11 - 1) % 4 == 0) {
            this.fillWithBlocks(var1, var5, 1, 1, var11, 1, 4, var11, Рщ.OAK_PLANKS.getDefaultState(), Рщ.OAK_PLANKS.getDefaultState(), false);
            this.fillWithBlocks(var1, var5, 12, 1, var11, 12, 4, var11, Рщ.OAK_PLANKS.getDefaultState(), Рщ.OAK_PLANKS.getDefaultState(), false);
            this.setBlockState(var1, (йщ)Рщ.WALL_TORCH.getDefaultState().with(5В.HORIZONTAL_FACING, 弟l.EAST), 2, 3, var11, var5);
            this.setBlockState(var1, (йщ)Рщ.WALL_TORCH.getDefaultState().with(5В.HORIZONTAL_FACING, 弟l.WEST), 11, 3, var11, var5);
            if (this.isLargeRoom) {
               this.fillWithBlocks(var1, var5, 1, 6, var11, 1, 9, var11, Рщ.OAK_PLANKS.getDefaultState(), Рщ.OAK_PLANKS.getDefaultState(), false);
               this.fillWithBlocks(var1, var5, 12, 6, var11, 12, 9, var11, Рщ.OAK_PLANKS.getDefaultState(), Рщ.OAK_PLANKS.getDefaultState(), false);
            }
         } else {
            this.fillWithBlocks(var1, var5, 1, 1, var11, 1, 4, var11, Рщ.BOOKSHELF.getDefaultState(), Рщ.BOOKSHELF.getDefaultState(), false);
            this.fillWithBlocks(var1, var5, 12, 1, var11, 12, 4, var11, Рщ.BOOKSHELF.getDefaultState(), Рщ.BOOKSHELF.getDefaultState(), false);
            if (this.isLargeRoom) {
               this.fillWithBlocks(var1, var5, 1, 6, var11, 1, 9, var11, Рщ.BOOKSHELF.getDefaultState(), Рщ.BOOKSHELF.getDefaultState(), false);
               this.fillWithBlocks(var1, var5, 12, 6, var11, 12, 9, var11, Рщ.BOOKSHELF.getDefaultState(), Рщ.BOOKSHELF.getDefaultState(), false);
            }
         }
      }

      for (byte var20 = 3; var20 < 12; var20 += 2) {
         this.fillWithBlocks(var1, var5, 3, 1, var20, 4, 3, var20, Рщ.BOOKSHELF.getDefaultState(), Рщ.BOOKSHELF.getDefaultState(), false);
         this.fillWithBlocks(var1, var5, 6, 1, var20, 7, 3, var20, Рщ.BOOKSHELF.getDefaultState(), Рщ.BOOKSHELF.getDefaultState(), false);
         this.fillWithBlocks(var1, var5, 9, 1, var20, 10, 3, var20, Рщ.BOOKSHELF.getDefaultState(), Рщ.BOOKSHELF.getDefaultState(), false);
      }

      if (this.isLargeRoom) {
         this.fillWithBlocks(var1, var5, 1, 5, 1, 3, 5, 13, Рщ.OAK_PLANKS.getDefaultState(), Рщ.OAK_PLANKS.getDefaultState(), false);
         this.fillWithBlocks(var1, var5, 10, 5, 1, 12, 5, 13, Рщ.OAK_PLANKS.getDefaultState(), Рщ.OAK_PLANKS.getDefaultState(), false);
         this.fillWithBlocks(var1, var5, 4, 5, 1, 9, 5, 2, Рщ.OAK_PLANKS.getDefaultState(), Рщ.OAK_PLANKS.getDefaultState(), false);
         this.fillWithBlocks(var1, var5, 4, 5, 12, 9, 5, 13, Рщ.OAK_PLANKS.getDefaultState(), Рщ.OAK_PLANKS.getDefaultState(), false);
         this.setBlockState(var1, Рщ.OAK_PLANKS.getDefaultState(), 9, 5, 11, var5);
         this.setBlockState(var1, Рщ.OAK_PLANKS.getDefaultState(), 8, 5, 11, var5);
         this.setBlockState(var1, Рщ.OAK_PLANKS.getDefaultState(), 9, 5, 10, var5);
         йщ var21 = (йщ)((йщ)Рщ.OAK_FENCE.getDefaultState().with(ХХ.WEST, Boolean.valueOf(true))).with(ХХ.EAST, Boolean.valueOf(true));
         йщ var12 = (йщ)((йщ)Рщ.OAK_FENCE.getDefaultState().with(ХХ.NORTH, Boolean.valueOf(true))).with(ХХ.SOUTH, Boolean.valueOf(true));
         this.fillWithBlocks(var1, var5, 3, 6, 3, 3, 6, 11, var12, var12, false);
         this.fillWithBlocks(var1, var5, 10, 6, 3, 10, 6, 9, var12, var12, false);
         this.fillWithBlocks(var1, var5, 4, 6, 2, 9, 6, 2, var21, var21, false);
         this.fillWithBlocks(var1, var5, 4, 6, 12, 7, 6, 12, var21, var21, false);
         this.setBlockState(
            var1, (йщ)((йщ)Рщ.OAK_FENCE.getDefaultState().with(ХХ.NORTH, Boolean.valueOf(true))).with(ХХ.EAST, Boolean.valueOf(true)), 3, 6, 2, var5
         );
         this.setBlockState(
            var1, (йщ)((йщ)Рщ.OAK_FENCE.getDefaultState().with(ХХ.SOUTH, Boolean.valueOf(true))).with(ХХ.EAST, Boolean.valueOf(true)), 3, 6, 12, var5
         );
         this.setBlockState(
            var1, (йщ)((йщ)Рщ.OAK_FENCE.getDefaultState().with(ХХ.NORTH, Boolean.valueOf(true))).with(ХХ.WEST, Boolean.valueOf(true)), 10, 6, 2, var5
         );

         for (int var13 = 0; var13 <= 2; var13++) {
            this.setBlockState(
               var1,
               (йщ)((йщ)Рщ.OAK_FENCE.getDefaultState().with(ХХ.SOUTH, Boolean.valueOf(true))).with(ХХ.WEST, Boolean.valueOf(true)),
               8 + var13,
               6,
               12 - var13,
               var5
            );
            if (var13 != 2) {
               this.setBlockState(
                  var1,
                  (йщ)((йщ)Рщ.OAK_FENCE.getDefaultState().with(ХХ.NORTH, Boolean.valueOf(true))).with(ХХ.EAST, Boolean.valueOf(true)),
                  8 + var13,
                  6,
                  11 - var13,
                  var5
               );
            }
         }

         йщ var22 = (йщ)Рщ.LADDER.getDefaultState().with(р诶.FACING, 弟l.SOUTH);
         this.setBlockState(var1, var22, 10, 1, 13, var5);
         this.setBlockState(var1, var22, 10, 2, 13, var5);
         this.setBlockState(var1, var22, 10, 3, 13, var5);
         this.setBlockState(var1, var22, 10, 4, 13, var5);
         this.setBlockState(var1, var22, 10, 5, 13, var5);
         this.setBlockState(var1, var22, 10, 6, 13, var5);
         this.setBlockState(var1, var22, 10, 7, 13, var5);
         byte var14 = 7;
         byte var15 = 7;
         йщ var16 = (йщ)Рщ.OAK_FENCE.getDefaultState().with(ХХ.EAST, Boolean.valueOf(true));
         this.setBlockState(var1, var16, 6, 9, 7, var5);
         йщ var17 = (йщ)Рщ.OAK_FENCE.getDefaultState().with(ХХ.WEST, Boolean.valueOf(true));
         this.setBlockState(var1, var17, 7, 9, 7, var5);
         this.setBlockState(var1, var16, 6, 8, 7, var5);
         this.setBlockState(var1, var17, 7, 8, 7, var5);
         йщ var18 = (йщ)((йщ)var12.with(ХХ.WEST, Boolean.valueOf(true))).with(ХХ.EAST, Boolean.valueOf(true));
         this.setBlockState(var1, var18, 6, 7, 7, var5);
         this.setBlockState(var1, var18, 7, 7, 7, var5);
         this.setBlockState(var1, var16, 5, 7, 7, var5);
         this.setBlockState(var1, var17, 8, 7, 7, var5);
         this.setBlockState(var1, (йщ)var16.with(ХХ.NORTH, Boolean.valueOf(true)), 6, 7, 6, var5);
         this.setBlockState(var1, (йщ)var16.with(ХХ.SOUTH, Boolean.valueOf(true)), 6, 7, 8, var5);
         this.setBlockState(var1, (йщ)var17.with(ХХ.NORTH, Boolean.valueOf(true)), 7, 7, 6, var5);
         this.setBlockState(var1, (йщ)var17.with(ХХ.SOUTH, Boolean.valueOf(true)), 7, 7, 8, var5);
         йщ var19 = Рщ.TORCH.getDefaultState();
         this.setBlockState(var1, var19, 5, 8, 7, var5);
         this.setBlockState(var1, var19, 8, 8, 7, var5);
         this.setBlockState(var1, var19, 6, 8, 6, var5);
         this.setBlockState(var1, var19, 6, 8, 8, var5);
         this.setBlockState(var1, var19, 7, 8, 6, var5);
         this.setBlockState(var1, var19, 7, 8, 8, var5);
      }

      this.generateChest(var1, var5, var4, 3, 3, 5, У2.CHESTS_STRONGHOLD_LIBRARY);
      if (this.isLargeRoom) {
         this.setBlockState(var1, CAVE_AIR, 12, 9, 1, var5);
         this.generateChest(var1, var5, var4, 12, 8, 1, У2.CHESTS_STRONGHOLD_LIBRARY);
      }

      return true;
   }

   public static Бч createPiece(List var0, Random var1, int var2, int var3, int var4, 弟l var5, int var6) {
      сЮ var7 = сЮ.getComponentToAddBoundingBox(var2, var3, var4, -4, -1, 0, 14, 11, 15, var5);
      if (!canStrongholdGoDeeper(var7) || ыц.findIntersecting(var0, var7) != null) {
         var7 = сЮ.getComponentToAddBoundingBox(var2, var3, var4, -4, -1, 0, 14, 6, 15, var5);
         if (!canStrongholdGoDeeper(var7) || ыц.findIntersecting(var0, var7) != null) {
            return null;
         }
      }

      return new Бч(var6, var1, var7, var5);
   }
}
