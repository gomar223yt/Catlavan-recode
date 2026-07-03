package sg;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Т extends Г2 implements МЖ {
   public Т(Codec var1) {
      super(var1);
   }

   @Override
   protected boolean func_204623_a(西Б var1, Random var2, цМ var3, йщ var4) {
      цМ$Л var5 = var3.toMutable();
      int var6 = var2.nextInt(3) + 1;

      for (int var7 = 0; var7 < var6; var7++) {
         if (!this.func_204624_b(var1, var2, var5, var4)) {
            return true;
         }

         var5.move(弟l.UP);
      }

      цМ var15 = var5.toImmutable();
      int var8 = var2.nextInt(3) + 2;
      ArrayList var9 = Lists.newArrayList(弟l$Б.HORIZONTAL);
      Collections.shuffle(var9, var2);

      for (弟l var11 : var9.subList(0, var8)) {
         var5.setPos(var15);
         var5.move(var11);
         int var12 = var2.nextInt(5) + 2;
         int var13 = 0;

         for (int var14 = 0; var14 < var12 && this.func_204624_b(var1, var2, var5, var4); var14++) {
            var13++;
            var5.move(弟l.UP);
            if (var14 == 0 || var13 >= 2 && var2.nextFloat() < 0.25F) {
               var5.move(var11);
               var13 = 0;
            }
         }
      }

      return true;
   }
}
