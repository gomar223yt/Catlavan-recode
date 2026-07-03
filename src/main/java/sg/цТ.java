package sg;

import java.util.List;
import java.util.Random;

public class цТ extends рО implements 1р {
   сЮ boundingBox;

   public цТ(int var1, сЮ var2, 弟l var3) {
      super(1р.NEBCR, var1);
      this.setCoordBaseMode(var3);
      this.boundingBox = var2;
   }

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      this.fillWithBlocks(var1, var5, 7, 3, 0, 11, 4, 18, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 3, 7, 18, 4, 11, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 8, 5, 0, 10, 7, 18, Рщ.AIR.getDefaultState(), Рщ.AIR.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 5, 8, 18, 7, 10, Рщ.AIR.getDefaultState(), Рщ.AIR.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 7, 5, 0, 7, 5, 7, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 7, 5, 11, 7, 5, 18, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 11, 5, 0, 11, 5, 7, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 11, 5, 11, 11, 5, 18, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 5, 7, 7, 5, 7, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 11, 5, 7, 18, 5, 7, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 5, 11, 7, 5, 11, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 11, 5, 11, 18, 5, 11, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 7, 2, 0, 11, 2, 5, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 7, 2, 13, 11, 2, 18, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 7, 0, 0, 11, 1, 3, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 7, 0, 15, 11, 1, 18, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);

      for (int var8 = 7; var8 <= 11; var8++) {
         for (int var9 = 0; var9 <= 2; var9++) {
            this.replaceAirAndLiquidDownwards(var1, Рщ.NETHER_BRICKS.getDefaultState(), var8, -1, var9, var5);
            this.replaceAirAndLiquidDownwards(var1, Рщ.NETHER_BRICKS.getDefaultState(), var8, -1, 18 - var9, var5);
         }
      }

      this.fillWithBlocks(var1, var5, 0, 2, 7, 5, 2, 11, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 13, 2, 7, 18, 2, 11, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 0, 7, 3, 1, 11, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 15, 0, 7, 18, 1, 11, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);

      for (int var10 = 0; var10 <= 2; var10++) {
         for (int var11 = 7; var11 <= 11; var11++) {
            this.replaceAirAndLiquidDownwards(var1, Рщ.NETHER_BRICKS.getDefaultState(), var10, -1, var11, var5);
            this.replaceAirAndLiquidDownwards(var1, Рщ.NETHER_BRICKS.getDefaultState(), 18 - var10, -1, var11, var5);
         }
      }

      return true;
   }

   public static цТ createPiece(List var0, int var1, int var2, int var3, 弟l var4, int var5) {
      сЮ var6 = сЮ.getComponentToAddBoundingBox(var1, var2, var3, -8, -3, 0, 19, 10, 19, var4);
      return isAboveGround(var6) && ыц.findIntersecting(var0, var6) == null ? new цТ(var5, var6, var4) : null;
   }

   protected цТ(1р var1, ЛЛ var2) {
      super(var1, var2);
   }

   @Override
   public void buildComponent(ыц var1, List var2, Random var3) {
      this.getNextComponentNormal((Пl)var1, var2, var3, 8, 3, false);
      this.getNextComponentX((Пl)var1, var2, var3, 3, 8, false);
      this.getNextComponentZ((Пl)var1, var2, var3, 3, 8, false);
   }

   protected цТ(Random var1, int var2, int var3) {
      super(1р.NEBCR, 0);
      this.setCoordBaseMode(弟l$Б.HORIZONTAL.random(var1));
      if (this.getCoordBaseMode().getAxis() == 弟l$ы.Z) {
         this.boundingBox = new сЮ(var2, 64, var3, var2 + 19 - 1, 73, var3 + 19 - 1);
      } else {
         this.boundingBox = new сЮ(var2, 64, var3, var2 + 19 - 1, 73, var3 + 19 - 1);
      }
   }

   public цТ(ЗД var1, ЛЛ var2) {
      this(1р.NEBCR, var2);
   }
}
