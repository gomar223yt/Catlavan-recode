package sg;

import java.util.List;
import java.util.Random;

public class 诶Э extends lм implements 1р {
   гб entryDoor;
   сЮ boundingBox;
   йщ CAVE_AIR;

   @Override
   public void buildComponent(ыц var1, List var2, Random var3) {
      弟l var4 = this.getCoordBaseMode();
      if (var4 != 弟l.NORTH && var4 != 弟l.EAST) {
         this.getNextComponentX((эк)var1, var2, var3, 1, 1);
      } else {
         this.getNextComponentZ((эк)var1, var2, var3, 1, 1);
      }
   }

   public 诶Э(int var1, Random var2, сЮ var3, 弟l var4) {
      super(1р.SHRT, var1);
      this.setCoordBaseMode(var4);
      this.entryDoor = this.getRandomDoor(var2);
      this.boundingBox = var3;
   }

   public static 诶Э func_214824_a(List var0, Random var1, int var2, int var3, int var4, 弟l var5, int var6) {
      сЮ var7 = сЮ.getComponentToAddBoundingBox(var2, var3, var4, -1, -1, 0, 5, 5, 5, var5);
      return canStrongholdGoDeeper(var7) && ыц.findIntersecting(var0, var7) == null ? new 诶Э(var6, var1, var7, var5) : null;
   }

   public 诶Э(ЗД var1, ЛЛ var2) {
      super(1р.SHRT, var2);
   }

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      this.fillWithRandomizedBlocks(var1, var5, 0, 0, 0, 4, 4, 4, true, var4, Ър.STRONGHOLD_STONES);
      this.func_242917_a(var1, var4, var5, this.entryDoor, 1, 1, 0);
      弟l var8 = this.getCoordBaseMode();
      if (var8 != 弟l.NORTH && var8 != 弟l.EAST) {
         this.fillWithBlocks(var1, var5, 0, 1, 1, 0, 3, 3, CAVE_AIR, CAVE_AIR, false);
      } else {
         this.fillWithBlocks(var1, var5, 4, 1, 1, 4, 3, 3, CAVE_AIR, CAVE_AIR, false);
      }

      return true;
   }
}
