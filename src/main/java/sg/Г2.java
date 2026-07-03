package sg;

import com.mojang.serialization.Codec;
import java.util.Random;

public abstract class Г2 extends нЧ implements МЖ {
   protected boolean func_204624_b(西Б var1, Random var2, цМ var3, йщ var4) {
      цМ var5 = var3.up();
      йщ var6 = var1.getBlockState(var3);
      if ((var6.isIn(Рщ.WATER) || var6.isIn(Еи.CORALS)) && var1.getBlockState(var5).isIn(Рщ.WATER)) {
         var1.setBlockState(var3, var4, 3);
         if (var2.nextFloat() < 0.25F) {
            var1.setBlockState(var5, ((Лм)Еи.CORALS.getRandomElement(var2)).getDefaultState(), 2);
         } else if (var2.nextFloat() < 0.05F) {
            var1.setBlockState(var5, (йщ)Рщ.SEA_PICKLE.getDefaultState().with(г6.PICKLES, Integer.valueOf(var2.nextInt(4) + 1)), 2);
         }

         for (弟l var8 : 弟l$Б.HORIZONTAL) {
            if (var2.nextFloat() < 0.2F) {
               цМ var9 = var3.offset(var8);
               if (var1.getBlockState(var9).isIn(Рщ.WATER)) {
                  йщ var10 = (йщ)((Лм)Еи.WALL_CORALS.getRandomElement(var2)).getDefaultState().with(еЭ.FACING, var8);
                  var1.setBlockState(var9, var10, 2);
               }
            }
         }

         return true;
      } else {
         return false;
      }
   }

   protected abstract boolean func_204623_a(西Б var1, Random var2, цМ var3, йщ var4);

   public Г2(Codec var1) {
      super(var1);
   }

   public boolean func_241855_a(Яу var1, Га var2, Random var3, цМ var4, ЧП var5) {
      йщ var6 = ((Лм)Еи.CORAL_BLOCKS.getRandomElement(var3)).getDefaultState();
      return this.func_204623_a(var1, var3, var4, var6);
   }
}
