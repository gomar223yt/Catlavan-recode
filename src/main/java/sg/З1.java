package sg;

import java.util.List;
import java.util.Random;

public class З1 extends 弟Ъ implements 1р {
   гб entryDoor;
   йщ CAVE_AIR;
   сЮ boundingBox;

   public З1(ЗД var1, ЛЛ var2) {
      super(1р.SHPH, var2);
   }

   public static З1 createPiece(List var0, Random var1, int var2, int var3, int var4, 弟l var5, int var6) {
      сЮ var7 = сЮ.getComponentToAddBoundingBox(var2, var3, var4, -1, -1, 0, 9, 5, 11, var5);
      return canStrongholdGoDeeper(var7) && ыц.findIntersecting(var0, var7) == null ? new З1(var6, var1, var7, var5) : null;
   }

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      this.fillWithRandomizedBlocks(var1, var5, 0, 0, 0, 8, 4, 10, true, var4, Ър.STRONGHOLD_STONES);
      this.func_242917_a(var1, var4, var5, this.entryDoor, 1, 1, 0);
      this.fillWithBlocks(var1, var5, 1, 1, 10, 3, 3, 10, CAVE_AIR, CAVE_AIR, false);
      this.fillWithRandomizedBlocks(var1, var5, 4, 1, 1, 4, 3, 1, false, var4, Ър.STRONGHOLD_STONES);
      this.fillWithRandomizedBlocks(var1, var5, 4, 1, 3, 4, 3, 3, false, var4, Ър.STRONGHOLD_STONES);
      this.fillWithRandomizedBlocks(var1, var5, 4, 1, 7, 4, 3, 7, false, var4, Ър.STRONGHOLD_STONES);
      this.fillWithRandomizedBlocks(var1, var5, 4, 1, 9, 4, 3, 9, false, var4, Ър.STRONGHOLD_STONES);

      for (int var8 = 1; var8 <= 3; var8++) {
         this.setBlockState(
            var1, (йщ)((йщ)Рщ.IRON_BARS.getDefaultState().with(А5.NORTH, Boolean.valueOf(true))).with(А5.SOUTH, Boolean.valueOf(true)), 4, var8, 4, var5
         );
         this.setBlockState(
            var1,
            (йщ)((йщ)((йщ)Рщ.IRON_BARS.getDefaultState().with(А5.NORTH, Boolean.valueOf(true))).with(А5.SOUTH, Boolean.valueOf(true)))
               .with(А5.EAST, Boolean.valueOf(true)),
            4,
            var8,
            5,
            var5
         );
         this.setBlockState(
            var1, (йщ)((йщ)Рщ.IRON_BARS.getDefaultState().with(А5.NORTH, Boolean.valueOf(true))).with(А5.SOUTH, Boolean.valueOf(true)), 4, var8, 6, var5
         );
         this.setBlockState(
            var1, (йщ)((йщ)Рщ.IRON_BARS.getDefaultState().with(А5.WEST, Boolean.valueOf(true))).with(А5.EAST, Boolean.valueOf(true)), 5, var8, 5, var5
         );
         this.setBlockState(
            var1, (йщ)((йщ)Рщ.IRON_BARS.getDefaultState().with(А5.WEST, Boolean.valueOf(true))).with(А5.EAST, Boolean.valueOf(true)), 6, var8, 5, var5
         );
         this.setBlockState(
            var1, (йщ)((йщ)Рщ.IRON_BARS.getDefaultState().with(А5.WEST, Boolean.valueOf(true))).with(А5.EAST, Boolean.valueOf(true)), 7, var8, 5, var5
         );
      }

      this.setBlockState(
         var1, (йщ)((йщ)Рщ.IRON_BARS.getDefaultState().with(А5.NORTH, Boolean.valueOf(true))).with(А5.SOUTH, Boolean.valueOf(true)), 4, 3, 2, var5
      );
      this.setBlockState(
         var1, (йщ)((йщ)Рщ.IRON_BARS.getDefaultState().with(А5.NORTH, Boolean.valueOf(true))).with(А5.SOUTH, Boolean.valueOf(true)), 4, 3, 8, var5
      );
      йщ var10 = (йщ)Рщ.IRON_DOOR.getDefaultState().with(Г必.FACING, 弟l.WEST);
      йщ var9 = (йщ)((йщ)Рщ.IRON_DOOR.getDefaultState().with(Г必.FACING, 弟l.WEST)).with(Г必.HALF, Ч_.UPPER);
      this.setBlockState(var1, var10, 4, 1, 2, var5);
      this.setBlockState(var1, var9, 4, 2, 2, var5);
      this.setBlockState(var1, var10, 4, 1, 8, var5);
      this.setBlockState(var1, var9, 4, 2, 8, var5);
      return true;
   }

   @Override
   public void buildComponent(ыц var1, List var2, Random var3) {
      this.getNextComponentNormal((эк)var1, var2, var3, 1, 1);
   }

   public З1(int var1, Random var2, сЮ var3, 弟l var4) {
      super(1р.SHPH, var1);
      this.setCoordBaseMode(var4);
      this.entryDoor = this.getRandomDoor(var2);
      this.boundingBox = var3;
   }
}
