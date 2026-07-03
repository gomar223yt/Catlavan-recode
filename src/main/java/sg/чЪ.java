package sg;

import java.util.List;
import java.util.Random;

public class чЪ extends 弟Ъ implements 1р {
   гб entryDoor;
   сЮ boundingBox;

   public чЪ(ЗД var1, ЛЛ var2) {
      super(1р.SHSSD, var2);
   }

   public static чЪ createPiece(List var0, Random var1, int var2, int var3, int var4, 弟l var5, int var6) {
      сЮ var7 = сЮ.getComponentToAddBoundingBox(var2, var3, var4, -1, -7, 0, 5, 11, 8, var5);
      return canStrongholdGoDeeper(var7) && ыц.findIntersecting(var0, var7) == null ? new чЪ(var6, var1, var7, var5) : null;
   }

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      this.fillWithRandomizedBlocks(var1, var5, 0, 0, 0, 4, 10, 7, true, var4, Ър.STRONGHOLD_STONES);
      this.func_242917_a(var1, var4, var5, this.entryDoor, 1, 7, 0);
      this.func_242917_a(var1, var4, var5, гб.OPENING, 1, 1, 7);
      йщ var8 = (йщ)Рщ.COBBLESTONE_STAIRS.getDefaultState().with(у1.FACING, 弟l.SOUTH);

      for (int var9 = 0; var9 < 6; var9++) {
         this.setBlockState(var1, var8, 1, 6 - var9, 1 + var9, var5);
         this.setBlockState(var1, var8, 2, 6 - var9, 1 + var9, var5);
         this.setBlockState(var1, var8, 3, 6 - var9, 1 + var9, var5);
         if (var9 < 5) {
            this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 1, 5 - var9, 1 + var9, var5);
            this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 2, 5 - var9, 1 + var9, var5);
            this.setBlockState(var1, Рщ.STONE_BRICKS.getDefaultState(), 3, 5 - var9, 1 + var9, var5);
         }
      }

      return true;
   }

   @Override
   public void buildComponent(ыц var1, List var2, Random var3) {
      this.getNextComponentNormal((эк)var1, var2, var3, 1, 1);
   }

   public чЪ(int var1, Random var2, сЮ var3, 弟l var4) {
      super(1р.SHSSD, var1);
      this.setCoordBaseMode(var4);
      this.entryDoor = this.getRandomDoor(var2);
      this.boundingBox = var3;
   }
}
