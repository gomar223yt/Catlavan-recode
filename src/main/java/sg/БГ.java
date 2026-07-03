package sg;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class БГ extends Г2 implements МЖ {
   public БГ(Codec var1) {
      super(var1);
   }

   @Override
   protected boolean func_204623_a(西Б var1, Random var2, цМ var3, йщ var4) {
      if (!this.func_204624_b(var1, var2, var3, var4)) {
         return false;
      } else {
         弟l var5 = 弟l$Б.HORIZONTAL.random(var2);
         int var6 = var2.nextInt(2) + 2;
         ArrayList var7 = Lists.newArrayList(new 弟l[]{var5, var5.rotateY(), var5.rotateYCCW()});
         Collections.shuffle(var7, var2);

         for (弟l var9 : var7.subList(0, var6)) {
            цМ$Л var10 = var3.toMutable();
            int var11 = var2.nextInt(2) + 1;
            var10.move(var9);
            int var12;
            弟l var13;
            if (var9 == var5) {
               var13 = var5;
               var12 = var2.nextInt(3) + 2;
            } else {
               var10.move(弟l.UP);
               弟l[] var14 = new 弟l[]{var9, 弟l.UP};
               var13 = (弟l)诶У.getRandomObject(var14, var2);
               var12 = var2.nextInt(3) + 3;
            }

            for (int var15 = 0; var15 < var11 && this.func_204624_b(var1, var2, var10, var4); var15++) {
               var10.move(var13);
            }

            var10.move(var13.getOpposite());
            var10.move(弟l.UP);

            for (int var16 = 0; var16 < var12; var16++) {
               var10.move(var5);
               if (!this.func_204624_b(var1, var2, var10, var4)) {
                  break;
               }

               if (var2.nextFloat() < 0.25F) {
                  var10.move(弟l.UP);
               }
            }
         }

         return true;
      }
   }
}
