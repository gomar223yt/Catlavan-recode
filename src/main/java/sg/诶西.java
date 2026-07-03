package sg;

import com.mojang.serialization.Codec;
import java.util.Random;

public abstract class 诶西 extends нЧ implements МЖ {
   protected int func_227211_a_(Random var1) {
      int var2 = var1.nextInt(3) + 4;
      if (var1.nextInt(12) == 0) {
         var2 *= 2;
      }

      return var2;
   }

   protected abstract void func_225564_a_(西Б var1, Random var2, цМ var3, int var4, цМ$Л var5, ню var6);

   protected void func_227210_a_(西Б var1, Random var2, цМ var3, ню var4, int var5, цМ$Л var6) {
      for (int var7 = 0; var7 < var5; var7++) {
         var6.setPos(var3).move(弟l.UP, var7);
         if (!var1.getBlockState(var6).isOpaqueCube(var1, var6)) {
            this.setBlockState(var1, var6, var4.field_227273_b_.getBlockState(var2, var3));
         }
      }
   }

   protected abstract int func_225563_a_(int var1, int var2, int var3, int var4);

   public boolean func_241855_a(Яу var1, Га var2, Random var3, цМ var4, ню var5) {
      int var6 = this.func_227211_a_(var3);
      цМ$Л var7 = new цМ$Л();
      if (!this.func_227209_a_(var1, var4, var6, var7, var5)) {
         return false;
      } else {
         this.func_225564_a_(var1, var3, var4, var6, var7, var5);
         this.func_227210_a_(var1, var3, var4, var5, var6, var7);
         return true;
      }
   }

   public 诶西(Codec var1) {
      super(var1);
   }

   protected boolean func_227209_a_(西Б var1, цМ var2, int var3, цМ$Л var4, ню var5) {
      int var6 = var2.getY();
      if (var6 >= 1 && var6 + var3 + 1 < 256) {
         Лм var7 = var1.getBlockState(var2.down()).getBlock();
         if (!isDirt(var7) && !var7.isIn(Еи.MUSHROOM_GROW_BLOCK)) {
            return false;
         } else {
            for (int var8 = 0; var8 <= var3; var8++) {
               int var9 = this.func_225563_a_(-1, -1, var5.field_227274_c_, var8);

               for (int var10 = -var9; var10 <= var9; var10++) {
                  for (int var11 = -var9; var11 <= var9; var11++) {
                     йщ var12 = var1.getBlockState(var4.setAndOffset(var2, var10, var8, var11));
                     if (!var12.isAir() && !var12.isIn(Еи.LEAVES)) {
                        return false;
                     }
                  }
               }
            }

            return true;
         }
      } else {
         return false;
      }
   }
}
