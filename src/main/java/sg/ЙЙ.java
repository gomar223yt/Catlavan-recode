package sg;

import java.util.List;
import java.util.Random;

public class ЙЙ extends рО implements 1р {
   boolean chest;
   сЮ boundingBox;

   public ЙЙ(ЗД var1, ЛЛ var2) {
      super(1р.NESCRT, var2);
      this.chest = var2.getBoolean("Chest");
   }

   public ЙЙ(int var1, Random var2, сЮ var3, 弟l var4) {
      super(1р.NESCRT, var1);
      this.setCoordBaseMode(var4);
      this.boundingBox = var3;
      this.chest = var2.nextInt(3) == 0;
   }

   @Override
   public void buildComponent(ыц var1, List var2, Random var3) {
      this.getNextComponentZ((Пl)var1, var2, var3, 0, 1, true);
   }

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      this.fillWithBlocks(var1, var5, 0, 0, 0, 4, 1, 4, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 2, 0, 4, 5, 4, Рщ.AIR.getDefaultState(), Рщ.AIR.getDefaultState(), false);
      йщ var8 = (йщ)((йщ)Рщ.NETHER_BRICK_FENCE.getDefaultState().with(ХХ.WEST, Boolean.valueOf(true))).with(ХХ.EAST, Boolean.valueOf(true));
      йщ var9 = (йщ)((йщ)Рщ.NETHER_BRICK_FENCE.getDefaultState().with(ХХ.NORTH, Boolean.valueOf(true))).with(ХХ.SOUTH, Boolean.valueOf(true));
      this.fillWithBlocks(var1, var5, 0, 2, 0, 0, 5, 4, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 0, 3, 1, 0, 4, 1, var9, var9, false);
      this.fillWithBlocks(var1, var5, 0, 3, 3, 0, 4, 3, var9, var9, false);
      this.fillWithBlocks(var1, var5, 4, 2, 0, 4, 5, 0, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 1, 2, 4, 4, 5, 4, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);
      this.fillWithBlocks(var1, var5, 1, 3, 4, 1, 4, 4, var8, var8, false);
      this.fillWithBlocks(var1, var5, 3, 3, 4, 3, 4, 4, var8, var8, false);
      if (this.chest && var5.isVecInside(new цМ(this.getXWithOffset(1, 3), this.getYWithOffset(2), this.getZWithOffset(1, 3)))) {
         this.chest = false;
         this.generateChest(var1, var5, var4, 1, 2, 3, У2.CHESTS_NETHER_BRIDGE);
      }

      this.fillWithBlocks(var1, var5, 0, 6, 0, 4, 6, 4, Рщ.NETHER_BRICKS.getDefaultState(), Рщ.NETHER_BRICKS.getDefaultState(), false);

      for (int var10 = 0; var10 <= 4; var10++) {
         for (int var11 = 0; var11 <= 4; var11++) {
            this.replaceAirAndLiquidDownwards(var1, Рщ.NETHER_BRICKS.getDefaultState(), var10, -1, var11, var5);
         }
      }

      return true;
   }

   public static ЙЙ createPiece(List var0, Random var1, int var2, int var3, int var4, 弟l var5, int var6) {
      сЮ var7 = сЮ.getComponentToAddBoundingBox(var2, var3, var4, -1, 0, 0, 5, 7, 5, var5);
      return isAboveGround(var7) && ыц.findIntersecting(var0, var7) == null ? new ЙЙ(var6, var1, var7, var5) : null;
   }

   @Override
   protected void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      var1.putBoolean("Chest", this.chest);
   }
}
