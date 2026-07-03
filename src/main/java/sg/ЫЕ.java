package sg;

import java.util.List;
import java.util.Random;

public class ЫЕ extends 弟Ъ implements 1р {
   гб entryDoor;
   boolean leftLow;
   йщ CAVE_AIR;
   boolean rightLow;
   boolean leftHigh;
   boolean rightHigh;
   сЮ boundingBox;

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      this.fillWithRandomizedBlocks(var1, var5, 0, 0, 0, 9, 8, 10, true, var4, Ър.STRONGHOLD_STONES);
      this.func_242917_a(var1, var4, var5, this.entryDoor, 4, 3, 0);
      if (this.leftLow) {
         this.fillWithBlocks(var1, var5, 0, 3, 1, 0, 5, 3, CAVE_AIR, CAVE_AIR, false);
      }

      if (this.rightLow) {
         this.fillWithBlocks(var1, var5, 9, 3, 1, 9, 5, 3, CAVE_AIR, CAVE_AIR, false);
      }

      if (this.leftHigh) {
         this.fillWithBlocks(var1, var5, 0, 5, 7, 0, 7, 9, CAVE_AIR, CAVE_AIR, false);
      }

      if (this.rightHigh) {
         this.fillWithBlocks(var1, var5, 9, 5, 7, 9, 7, 9, CAVE_AIR, CAVE_AIR, false);
      }

      this.fillWithBlocks(var1, var5, 5, 1, 10, 7, 3, 10, CAVE_AIR, CAVE_AIR, false);
      this.fillWithRandomizedBlocks(var1, var5, 1, 2, 1, 8, 2, 6, false, var4, Ър.STRONGHOLD_STONES);
      this.fillWithRandomizedBlocks(var1, var5, 4, 1, 5, 4, 4, 9, false, var4, Ър.STRONGHOLD_STONES);
      this.fillWithRandomizedBlocks(var1, var5, 8, 1, 5, 8, 4, 9, false, var4, Ър.STRONGHOLD_STONES);
      this.fillWithRandomizedBlocks(var1, var5, 1, 4, 7, 3, 4, 9, false, var4, Ър.STRONGHOLD_STONES);
      this.fillWithRandomizedBlocks(var1, var5, 1, 3, 5, 3, 3, 6, false, var4, Ър.STRONGHOLD_STONES);
      this.fillWithBlocks(var1, var5, 1, 3, 4, 3, 3, 4, Рщ.SMOOTH_STONE_SLAB.getDefaultState(), Рщ.SMOOTH_STONE_SLAB.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 1, 4, 6, 3, 4, 6, Рщ.SMOOTH_STONE_SLAB.getDefaultState(), Рщ.SMOOTH_STONE_SLAB.getDefaultState(), false);
      this.fillWithRandomizedBlocks(var1, var5, 5, 1, 7, 7, 1, 8, false, var4, Ър.STRONGHOLD_STONES);
      this.fillWithBlocks(var1, var5, 5, 1, 9, 7, 1, 9, Рщ.SMOOTH_STONE_SLAB.getDefaultState(), Рщ.SMOOTH_STONE_SLAB.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 5, 2, 7, 7, 2, 7, Рщ.SMOOTH_STONE_SLAB.getDefaultState(), Рщ.SMOOTH_STONE_SLAB.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 4, 5, 7, 4, 5, 9, Рщ.SMOOTH_STONE_SLAB.getDefaultState(), Рщ.SMOOTH_STONE_SLAB.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 8, 5, 7, 8, 5, 9, Рщ.SMOOTH_STONE_SLAB.getDefaultState(), Рщ.SMOOTH_STONE_SLAB.getDefaultState(), false);
      this.fillWithBlocks(
         var1,
         var5,
         5,
         5,
         7,
         7,
         5,
         9,
         (йщ)Рщ.SMOOTH_STONE_SLAB.getDefaultState().with(ЮЧ.TYPE, Юш.DOUBLE),
         (йщ)Рщ.SMOOTH_STONE_SLAB.getDefaultState().with(ЮЧ.TYPE, Юш.DOUBLE),
         false
      );
      this.setBlockState(var1, (йщ)Рщ.WALL_TORCH.getDefaultState().with(5В.HORIZONTAL_FACING, 弟l.SOUTH), 6, 5, 6, var5);
      return true;
   }

   public ЫЕ(ЗД var1, ЛЛ var2) {
      super(1р.SH5C, var2);
      this.leftLow = var2.getBoolean("leftLow");
      this.leftHigh = var2.getBoolean("leftHigh");
      this.rightLow = var2.getBoolean("rightLow");
      this.rightHigh = var2.getBoolean("rightHigh");
   }

   @Override
   protected void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      var1.putBoolean("leftLow", this.leftLow);
      var1.putBoolean("leftHigh", this.leftHigh);
      var1.putBoolean("rightLow", this.rightLow);
      var1.putBoolean("rightHigh", this.rightHigh);
   }

   public static ЫЕ createPiece(List var0, Random var1, int var2, int var3, int var4, 弟l var5, int var6) {
      сЮ var7 = сЮ.getComponentToAddBoundingBox(var2, var3, var4, -4, -3, 0, 10, 9, 11, var5);
      return canStrongholdGoDeeper(var7) && ыц.findIntersecting(var0, var7) == null ? new ЫЕ(var6, var1, var7, var5) : null;
   }

   public ЫЕ(int var1, Random var2, сЮ var3, 弟l var4) {
      super(1р.SH5C, var1);
      this.setCoordBaseMode(var4);
      this.entryDoor = this.getRandomDoor(var2);
      this.boundingBox = var3;
      this.leftLow = var2.nextBoolean();
      this.leftHigh = var2.nextBoolean();
      this.rightLow = var2.nextBoolean();
      this.rightHigh = var2.nextInt(3) > 0;
   }

   @Override
   public void buildComponent(ыц var1, List var2, Random var3) {
      int var4 = 3;
      int var5 = 5;
      弟l var6 = this.getCoordBaseMode();
      if (var6 == 弟l.WEST || var6 == 弟l.NORTH) {
         var4 = 8 - var4;
         var5 = 8 - var5;
      }

      this.getNextComponentNormal((эк)var1, var2, var3, 5, 1);
      if (this.leftLow) {
         this.getNextComponentX((эк)var1, var2, var3, var4, 1);
      }

      if (this.leftHigh) {
         this.getNextComponentX((эк)var1, var2, var3, var5, 7);
      }

      if (this.rightLow) {
         this.getNextComponentZ((эк)var1, var2, var3, var4, 1);
      }

      if (this.rightHigh) {
         this.getNextComponentZ((эк)var1, var2, var3, var5, 7);
      }
   }
}
