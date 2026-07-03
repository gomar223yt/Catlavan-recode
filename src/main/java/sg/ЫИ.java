package sg;

import java.util.List;
import java.util.Random;

public class ЫИ extends 弟Ъ implements 1р {
   boolean source;
   гб entryDoor;
   сЮ boundingBox;

   public ЫИ(int var1, Random var2, сЮ var3, 弟l var4) {
      super(1р.SHSD, var1);
      this.source = false;
      this.setCoordBaseMode(var4);
      this.entryDoor = this.getRandomDoor(var2);
      this.boundingBox = var3;
   }

   public ЫИ(ЗД var1, ЛЛ var2) {
      this(1р.SHSD, var2);
   }

   @Override
   public void buildComponent(ыц var1, List var2, Random var3) {
      if (this.source) {
         Ър.strongComponentType = ЫЕ.class;
      }

      this.getNextComponentNormal((эк)var1, var2, var3, 1, 1);
   }

   public static ЫИ createPiece(List var0, Random var1, int var2, int var3, int var4, 弟l var5, int var6) {
      сЮ var7 = сЮ.getComponentToAddBoundingBox(var2, var3, var4, -1, -7, 0, 5, 11, 5, var5);
      return canStrongholdGoDeeper(var7) && ыц.findIntersecting(var0, var7) == null ? new ЫИ(var6, var1, var7, var5) : null;
   }

   @Override
   protected void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      var1.putBoolean("Source", this.source);
   }

   public ЫИ(1р var1, int var2, Random var3, int var4, int var5) {
      super(var1, var2);
      this.source = true;
      this.setCoordBaseMode(弟l$Б.HORIZONTAL.random(var3));
      this.entryDoor = гб.OPENING;
      if (this.getCoordBaseMode().getAxis() == 弟l$ы.Z) {
         this.boundingBox = new сЮ(var4, 64, var5, var4 + 5 - 1, 74, var5 + 5 - 1);
      } else {
         this.boundingBox = new сЮ(var4, 64, var5, var4 + 5 - 1, 74, var5 + 5 - 1);
      }
   }

   public ЫИ(1р var1, ЛЛ var2) {
      super(var1, var2);
      this.source = var2.getBoolean("Source");
   }

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      this.fillWithRandomizedBlocks(var1, var5, 0, 0, 0, 4, 10, 4, true, var4, Ър.STRONGHOLD_STONES);
      this.func_242917_a(var1, var4, var5, this.entryDoor, 1, 7, 0);
      this.func_242917_a(var1, var4, var5, гб.OPENING, 1, 1, 4);
      this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 2, 6, 1, var5);
      this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 1, 5, 1, var5);
      this.setBlockState(var1, Рщ.SMOOTH_STONE_SLAB.getDefaultState(), 1, 6, 1, var5);
      this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 1, 5, 2, var5);
      this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 1, 4, 3, var5);
      this.setBlockState(var1, Рщ.SMOOTH_STONE_SLAB.getDefaultState(), 1, 5, 3, var5);
      this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 2, 4, 3, var5);
      this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 3, 3, 3, var5);
      this.setBlockState(var1, Рщ.SMOOTH_STONE_SLAB.getDefaultState(), 3, 4, 3, var5);
      this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 3, 3, 2, var5);
      this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 3, 2, 1, var5);
      this.setBlockState(var1, Рщ.SMOOTH_STONE_SLAB.getDefaultState(), 3, 3, 1, var5);
      this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 2, 2, 1, var5);
      this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 1, 1, 1, var5);
      this.setBlockState(var1, Рщ.SMOOTH_STONE_SLAB.getDefaultState(), 1, 2, 1, var5);
      this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 1, 1, 2, var5);
      this.setBlockState(var1, Рщ.SMOOTH_STONE_SLAB.getDefaultState(), 1, 1, 3, var5);
      return true;
   }
}
