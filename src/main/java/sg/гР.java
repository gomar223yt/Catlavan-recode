package sg;

import java.util.List;
import java.util.Random;

public class гР extends рО implements 1р {
   сЮ boundingBox;

   @Override
   public void buildComponent(ыц var1, List var2, Random var3) {
      byte var4 = 1;
      弟l var5 = this.getCoordBaseMode();
      if (var5 == 弟l.WEST || var5 == 弟l.NORTH) {
         var4 = 5;
      }

      this.getNextComponentX((Пl)var1, var2, var3, 0, var4, var3.nextInt(8) > 0);
      this.getNextComponentZ((Пl)var1, var2, var3, 0, var4, var3.nextInt(8) > 0);
   }

   public гР(int var1, сЮ var2, 弟l var3) {
      super(1р.NECTB, var1);
      this.setCoordBaseMode(var3);
      this.boundingBox = var2;
   }

   public static гР func_214814_a(List var0, int var1, int var2, int var3, 弟l var4, int var5) {
      сЮ var6 = сЮ.getComponentToAddBoundingBox(var1, var2, var3, -3, 0, 0, 9, 7, 9, var4);
      return isAboveGround(var6) && ыц.findIntersecting(var0, var6) == null ? new гР(var5, var6, var4) : null;
   }

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      йщ var8 = (йщ)((йщ)Рщ.NETHER_BRICK_FENCE.getDefaultState().with(ХХ.NORTH, Boolean.valueOf(true))).with(ХХ.SOUTH, Boolean.valueOf(true));
      йщ var9 = (йщ)((йщ)Рщ.NETHER_BRICK_FENCE.getDefaultState().with(ХХ.WEST, Boolean.valueOf(true))).with(ХХ.EAST, Boolean.valueOf(true));
      this.fillWithBlocks(var1, var5, 0, 0, 0, 8, 1, 8, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 2, 0, 8, 5, 8, Рщ.AIR.getDefaultState(), Рщ.AIR.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 6, 0, 8, 6, 5, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 2, 0, 2, 5, 0, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 6, 2, 0, 8, 5, 0, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 1, 3, 0, 1, 4, 0, var9, var9, false);
      this.fillWithBlocks(var1, var5, 7, 3, 0, 7, 4, 0, var9, var9, false);
      this.fillWithBlocks(var1, var5, 0, 2, 4, 8, 2, 8, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 1, 1, 4, 2, 2, 4, Рщ.AIR.getDefaultState(), Рщ.AIR.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 6, 1, 4, 7, 2, 4, Рщ.AIR.getDefaultState(), Рщ.AIR.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 1, 3, 8, 7, 3, 8, var9, var9, false);
      this.setBlockState(
         var1, (йщ)((йщ)Рщ.NETHER_BRICK_FENCE.getDefaultState().with(ХХ.EAST, Boolean.valueOf(true))).with(ХХ.SOUTH, Boolean.valueOf(true)), 0, 3, 8, var5
      );
      this.setBlockState(
         var1, (йщ)((йщ)Рщ.NETHER_BRICK_FENCE.getDefaultState().with(ХХ.WEST, Boolean.valueOf(true))).with(ХХ.SOUTH, Boolean.valueOf(true)), 8, 3, 8, var5
      );
      this.fillWithBlocks(var1, var5, 0, 3, 6, 0, 3, 7, var8, var8, false);
      this.fillWithBlocks(var1, var5, 8, 3, 6, 8, 3, 7, var8, var8, false);
      this.fillWithBlocks(var1, var5, 0, 3, 4, 0, 5, 5, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 8, 3, 4, 8, 5, 5, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 1, 3, 5, 2, 5, 5, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 6, 3, 5, 7, 5, 5, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 1, 4, 5, 1, 5, 5, var9, var9, false);
      this.fillWithBlocks(var1, var5, 7, 4, 5, 7, 5, 5, var9, var9, false);

      for (int var10 = 0; var10 <= 5; var10++) {
         for (int var11 = 0; var11 <= 8; var11++) {
            this.replaceAirAndLiquidDownwards(var1, Рщ.NETHER_BRICKS.getDefaultState(), var11, -1, var10, var5);
         }
      }

      return true;
   }

   public гР(ЗД var1, ЛЛ var2) {
      super(1р.NECTB, var2);
   }
}
