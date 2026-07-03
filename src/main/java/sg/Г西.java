package sg;

import java.util.List;
import java.util.Random;

public class Г西 extends рО implements 1р {
   int fillSeed;
   сЮ boundingBox;

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      Random var8 = new Random((long)this.fillSeed);

      for (int var9 = 0; var9 <= 4; var9++) {
         for (int var10 = 3; var10 <= 4; var10++) {
            int var11 = var8.nextInt(8);
            this.fillWithBlocks(var1, var5, var9, var10, 0, var9, var10, var11, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
         }
      }

      int var13 = var8.nextInt(8);
      this.fillWithBlocks(var1, var5, 0, 5, 0, 0, 5, var13, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      var13 = var8.nextInt(8);
      this.fillWithBlocks(var1, var5, 4, 5, 0, 4, 5, var13, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);

      for (int var15 = 0; var15 <= 4; var15++) {
         int var17 = var8.nextInt(5);
         this.fillWithBlocks(var1, var5, var15, 2, 0, var15, 2, var17, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      }

      for (int var16 = 0; var16 <= 4; var16++) {
         for (int var18 = 0; var18 <= 1; var18++) {
            int var12 = var8.nextInt(3);
            this.fillWithBlocks(var1, var5, var16, var18, 0, var16, var18, var12, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
         }
      }

      return true;
   }

   @Override
   protected void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      var1.putInt("Seed", this.fillSeed);
   }

   public static Г西 createPiece(List var0, Random var1, int var2, int var3, int var4, 弟l var5, int var6) {
      сЮ var7 = сЮ.getComponentToAddBoundingBox(var2, var3, var4, -1, -3, 0, 5, 10, 8, var5);
      return isAboveGround(var7) && ыц.findIntersecting(var0, var7) == null ? new Г西(var6, var1, var7, var5) : null;
   }

   public Г西(int var1, Random var2, сЮ var3, 弟l var4) {
      super(1р.NEBEF, var1);
      this.setCoordBaseMode(var4);
      this.boundingBox = var3;
      this.fillSeed = var2.nextInt();
   }

   public Г西(ЗД var1, ЛЛ var2) {
      super(1р.NEBEF, var2);
      this.fillSeed = var2.getInt("Seed");
   }
}
