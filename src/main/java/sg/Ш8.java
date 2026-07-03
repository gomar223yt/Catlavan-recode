package sg;

import java.util.List;
import java.util.Random;

public class Ш8 extends рО implements 1р {
   сЮ boundingBox;

   public Ш8(int var1, сЮ var2, 弟l var3) {
      super(1р.NESCSC, var1);
      this.setCoordBaseMode(var3);
      this.boundingBox = var2;
   }

   public Ш8(ЗД var1, ЛЛ var2) {
      super(1р.NESCSC, var2);
   }

   @Override
   public void buildComponent(ыц var1, List var2, Random var3) {
      this.getNextComponentNormal((Пl)var1, var2, var3, 1, 0, true);
      this.getNextComponentX((Пl)var1, var2, var3, 0, 1, true);
      this.getNextComponentZ((Пl)var1, var2, var3, 0, 1, true);
   }

   public static Ш8 createPiece(List var0, int var1, int var2, int var3, 弟l var4, int var5) {
      сЮ var6 = сЮ.getComponentToAddBoundingBox(var1, var2, var3, -1, 0, 0, 5, 7, 5, var4);
      return isAboveGround(var6) && ыц.findIntersecting(var0, var6) == null ? new Ш8(var5, var6, var4) : null;
   }

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      this.fillWithBlocks(var1, var5, 0, 0, 0, 4, 1, 4, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 2, 0, 4, 5, 4, Рщ.AIR.getDefaultState(), Рщ.AIR.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 2, 0, 0, 5, 0, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 4, 2, 0, 4, 5, 0, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 2, 4, 0, 5, 4, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 4, 2, 4, 4, 5, 4, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 6, 0, 4, 6, 4, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);

      for (int var8 = 0; var8 <= 4; var8++) {
         for (int var9 = 0; var9 <= 4; var9++) {
            this.replaceAirAndLiquidDownwards(var1, Рщ.NETHER_BRICKS.getDefaultState(), var8, -1, var9, var5);
         }
      }

      return true;
   }
}
