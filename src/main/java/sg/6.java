package sg;

import java.util.List;
import java.util.Random;

public class 6 extends ЙЭ implements 1р {
   йщ CAVE_AIR;
   сЮ boundingBox;

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static сЮ findStairs(List var0, Random var1, int var2, int var3, int var4, 弟l var5) {
      сЮ var6 = new сЮ(var2, var3 - 5, var4, var2, var3 + 3 - 1, var4);
      switch (цЛ.$SwitchMap$net$minecraft$util$Direction[var5.ordinal()]) {
         case 1:
         default:
            var6.maxX = var2 + 3 - 1;
            var6.minZ = var4 - 8;
            break;
         case 2:
            var6.maxX = var2 + 3 - 1;
            var6.maxZ = var4 + 8;
            break;
         case 3:
            var6.minX = var2 - 8;
            var6.maxZ = var4 + 3 - 1;
            break;
         case 4:
            var6.maxX = var2 + 8;
            var6.maxZ = var4 + 3 - 1;
      }

      return ыц.findIntersecting(var0, var6) != null ? null : var6;
   }

   @Override
   public boolean func_230383_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6, цМ var7) {
      if (this.isLiquidInStructureBoundingBox(var1, var5)) {
         return false;
      } else {
         this.fillWithBlocks(var1, var5, 0, 5, 0, 2, 7, 1, CAVE_AIR, CAVE_AIR, false);
         this.fillWithBlocks(var1, var5, 0, 0, 7, 2, 2, 8, CAVE_AIR, CAVE_AIR, false);

         for (int var8 = 0; var8 < 5; var8++) {
            this.fillWithBlocks(var1, var5, 0, 5 - var8 - (var8 < 4 ? 1 : 0), 2 + var8, 2, 7 - var8, 2 + var8, CAVE_AIR, CAVE_AIR, false);
         }

         return true;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void buildComponent(ыц var1, List var2, Random var3) {
      int var4 = this.getComponentType();
      弟l var5 = this.getCoordBaseMode();
      if (var5 != null) {
         switch (цЛ.$SwitchMap$net$minecraft$util$Direction[var5.ordinal()]) {
            case 1:
            default:
               Зч.generateAndAddPiece(var1, var2, var3, this.boundingBox.minX, this.boundingBox.minY, this.boundingBox.minZ - 1, 弟l.NORTH, var4);
               break;
            case 2:
               Зч.generateAndAddPiece(var1, var2, var3, this.boundingBox.minX, this.boundingBox.minY, this.boundingBox.maxZ + 1, 弟l.SOUTH, var4);
               break;
            case 3:
               Зч.generateAndAddPiece(var1, var2, var3, this.boundingBox.minX - 1, this.boundingBox.minY, this.boundingBox.minZ, 弟l.WEST, var4);
               break;
            case 4:
               Зч.generateAndAddPiece(var1, var2, var3, this.boundingBox.maxX + 1, this.boundingBox.minY, this.boundingBox.minZ, 弟l.EAST, var4);
         }
      }
   }

   public _/* $VF was: 6*/(int var1, сЮ var2, 弟l var3, Жы var4) {
      super(1р.MSSTAIRS, var1, var4);
      this.setCoordBaseMode(var3);
      this.boundingBox = var2;
   }

   public _/* $VF was: 6*/(ЗД var1, ЛЛ var2) {
      super(1р.MSSTAIRS, var2);
   }
}
