package sg;

import java.util.Random;

public abstract class ХР extends ыц implements 1р {
   int hPos = -1;
   int width;
   int height;
   int depth;
   сЮ boundingBox;

   protected ХР(1р var1, Random var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      super(var1, 0);
      this.width = var6;
      this.height = var7;
      this.depth = var8;
      this.setCoordBaseMode(弟l$Б.HORIZONTAL.random(var2));
      if (this.getCoordBaseMode().getAxis() == 弟l$ы.Z) {
         this.boundingBox = new сЮ(var3, var4, var5, var3 + var6 - 1, var4 + var7 - 1, var5 + var8 - 1);
      } else {
         this.boundingBox = new сЮ(var3, var4, var5, var3 + var8 - 1, var4 + var7 - 1, var5 + var6 - 1);
      }
   }

   protected ХР(1р var1, ЛЛ var2) {
      super(var1, var2);
      this.width = var2.getInt("Width");
      this.height = var2.getInt("Height");
      this.depth = var2.getInt("Depth");
      this.hPos = var2.getInt("HPos");
   }

   @Override
   protected void readAdditional(ЛЛ var1) {
      var1.putInt("Width", this.width);
      var1.putInt("Height", this.height);
      var1.putInt("Depth", this.depth);
      var1.putInt("HPos", this.hPos);
   }

   protected boolean isInsideBounds(西Б var1, сЮ var2, int var3) {
      if (this.hPos >= 0) {
         return true;
      } else {
         int var4 = 0;
         int var5 = 0;
         цМ$Л var6 = new цМ$Л();

         for (int var7 = this.boundingBox.minZ; var7 <= this.boundingBox.maxZ; var7++) {
            for (int var8 = this.boundingBox.minX; var8 <= this.boundingBox.maxX; var8++) {
               var6.setPos(var8, 64, var7);
               if (var2.isVecInside(var6)) {
                  var4 += var1.getHeight(必Ч$西.MOTION_BLOCKING_NO_LEAVES, var6).getY();
                  var5++;
               }
            }
         }

         if (var5 == 0) {
            return false;
         } else {
            this.hPos = var4 / var5;
            this.boundingBox.offset(0, this.hPos - this.boundingBox.minY + var3, 0);
            return true;
         }
      }
   }
}
