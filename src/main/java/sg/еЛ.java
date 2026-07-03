package sg;

import java.util.List;
import java.util.Random;

public class еЛ extends рО implements 1р {
   сЮ boundingBox;

   public еЛ(int var1, сЮ var2, 弟l var3) {
      super(1р.NESC, var1);
      this.setCoordBaseMode(var3);
      this.boundingBox = var2;
   }

   @Override
   public void buildComponent(ыц var1, List var2, Random var3) {
      this.getNextComponentNormal((Пl)var1, var2, var3, 1, 0, true);
   }

   public еЛ(ЗД var1, ЛЛ var2) {
      super(1р.NESC, var2);
   }

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      this.fillWithBlocks(var1, var5, 0, 0, 0, 4, 1, 4, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 2, 0, 4, 5, 4, Рщ.AIR.getDefaultState(), Рщ.AIR.getDefaultState(), false);
      йщ var8 = (йщ)((йщ)Рщ.NETHER_BRICK_FENCE.getDefaultState().with(ХХ.NORTH, Boolean.valueOf(true))).with(ХХ.SOUTH, Boolean.valueOf(true));
      this.fillWithBlocks(var1, var5, 0, 2, 0, 0, 5, 4, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 4, 2, 0, 4, 5, 4, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 3, 1, 0, 4, 1, var8, var8, false);
      this.fillWithBlocks(var1, var5, 0, 3, 3, 0, 4, 3, var8, var8, false);
      this.fillWithBlocks(var1, var5, 4, 3, 1, 4, 4, 1, var8, var8, false);
      this.fillWithBlocks(var1, var5, 4, 3, 3, 4, 4, 3, var8, var8, false);
      this.fillWithBlocks(var1, var5, 0, 6, 0, 4, 6, 4, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);

      for (int var9 = 0; var9 <= 4; var9++) {
         for (int var10 = 0; var10 <= 4; var10++) {
            this.replaceAirAndLiquidDownwards(var1, Рщ.NETHER_BRICKS.getDefaultState(), var9, -1, var10, var5);
         }
      }

      return true;
   }

   public static еЛ createPiece(List var0, int var1, int var2, int var3, 弟l var4, int var5) {
      сЮ var6 = сЮ.getComponentToAddBoundingBox(var1, var2, var3, -1, 0, 0, 5, 7, 5, var4);
      return isAboveGround(var6) && ыц.findIntersecting(var0, var6) == null ? new еЛ(var5, var6, var4) : null;
   }
}
