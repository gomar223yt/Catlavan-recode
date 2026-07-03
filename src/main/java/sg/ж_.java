package sg;

import java.util.List;
import java.util.Random;

public class ж_ extends 弟Ъ implements 1р {
   гб entryDoor;
   сЮ boundingBox;
   boolean hasMadeChest;

   public ж_(int var1, Random var2, сЮ var3, 弟l var4) {
      super(1р.SHCC, var1);
      this.setCoordBaseMode(var4);
      this.entryDoor = this.getRandomDoor(var2);
      this.boundingBox = var3;
   }

   public static ж_ createPiece(List var0, Random var1, int var2, int var3, int var4, 弟l var5, int var6) {
      сЮ var7 = сЮ.getComponentToAddBoundingBox(var2, var3, var4, -1, -1, 0, 5, 5, 7, var5);
      return canStrongholdGoDeeper(var7) && ыц.findIntersecting(var0, var7) == null ? new ж_(var6, var1, var7, var5) : null;
   }

   @Override
   protected void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      var1.putBoolean("Chest", this.hasMadeChest);
   }

   public ж_(ЗД var1, ЛЛ var2) {
      super(1р.SHCC, var2);
      this.hasMadeChest = var2.getBoolean("Chest");
   }

   @Override
   public void buildComponent(ыц var1, List var2, Random var3) {
      this.getNextComponentNormal((эк)var1, var2, var3, 1, 1);
   }

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      this.fillWithRandomizedBlocks(var1, var5, 0, 0, 0, 4, 4, 6, true, var4, Ър.STRONGHOLD_STONES);
      this.func_242917_a(var1, var4, var5, this.entryDoor, 1, 1, 0);
      this.func_242917_a(var1, var4, var5, гб.OPENING, 1, 1, 6);
      this.fillWithBlocks(var1, var5, 3, 1, 2, 3, 1, 4, Рщ.STONE_BRICKS.getDefaultState(), Рщ.STONE_BRICKS.getDefaultState(), false);
      this.setBlockState(var1, Рщ.STONE_BRICK_SLAB.getDefaultState(), 3, 1, 1, var5);
      this.setBlockState(var1, Рщ.STONE_BRICK_SLAB.getDefaultState(), 3, 1, 5, var5);
      this.setBlockState(var1, Рщ.STONE_BRICK_SLAB.getDefaultState(), 3, 2, 2, var5);
      this.setBlockState(var1, Рщ.STONE_BRICK_SLAB.getDefaultState(), 3, 2, 4, var5);

      for (int var8 = 2; var8 <= 4; var8++) {
         this.setBlockState(var1, Рщ.STONE_BRICK_SLAB.getDefaultState(), 2, 1, var8, var5);
      }

      if (!this.hasMadeChest && var5.isVecInside(new цМ(this.getXWithOffset(3, 3), this.getYWithOffset(2), this.getZWithOffset(3, 3)))) {
         this.hasMadeChest = true;
         this.generateChest(var1, var5, var4, 3, 2, 3, У2.CHESTS_STRONGHOLD_CORRIDOR);
      }

      return true;
   }
}
