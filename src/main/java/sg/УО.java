package sg;

import com.mojang.serialization.Codec;
import java.util.Random;

public class УО extends нЧ implements МЖ {
   private void func_227225_a_(西Б var1, цМ var2, Random var3, ьх var4) {
      if (var1.isAirBlock(var2) && this.canPlaceOn(var1, var2, var3)) {
         var1.setBlockState(var2, var4.field_227268_a_.getBlockState(var3, var2), 4);
      }
   }

   public boolean func_241855_a(Яу var1, Га var2, Random var3, цМ var4, ьх var5) {
      if (var4.getY() < 5) {
         return false;
      } else {
         int var6 = 2 + var3.nextInt(2);
         int var7 = 2 + var3.nextInt(2);

         for (цМ var9 : цМ.getAllInBoxMutable(var4.add(-var6, 0, -var7), var4.add(var6, 1, var7))) {
            int var10 = var4.getX() - var9.getX();
            int var11 = var4.getZ() - var9.getZ();
            if ((float)(var10 * var10 + var11 * var11) <= var3.nextFloat() * 10.0F - var3.nextFloat() * 6.0F) {
               this.func_227225_a_(var1, var9, var3, var5);
            } else if ((double)var3.nextFloat() < 0.031) {
               this.func_227225_a_(var1, var9, var3, var5);
            }
         }

         return true;
      }
   }

   public УО(Codec var1) {
      super(var1);
   }

   private boolean canPlaceOn(西Б var1, цМ var2, Random var3) {
      цМ var4 = var2.down();
      йщ var5 = var1.getBlockState(var4);
      return var5.isIn(Рщ.GRASS_PATH) ? var3.nextBoolean() : var5.isSolidSide(var1, var4, 弟l.UP);
   }
}
