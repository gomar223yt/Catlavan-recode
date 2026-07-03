package sg;

import com.mojang.serialization.Codec;
import java.util.Random;

public class ШВ extends Г2 implements МЖ {
   public ШВ(Codec var1) {
      super(var1);
   }

   @Override
   protected boolean func_204623_a(西Б var1, Random var2, цМ var3, йщ var4) {
      int var5 = var2.nextInt(3) + 3;
      int var6 = var2.nextInt(3) + 3;
      int var7 = var2.nextInt(3) + 3;
      int var8 = var2.nextInt(3) + 1;
      цМ$Л var9 = var3.toMutable();

      for (int var10 = 0; var10 <= var6; var10++) {
         for (int var11 = 0; var11 <= var5; var11++) {
            for (int var12 = 0; var12 <= var7; var12++) {
               var9.setPos(var10 + var3.getX(), var11 + var3.getY(), var12 + var3.getZ());
               var9.move(弟l.DOWN, var8);
               if ((var10 != 0 && var10 != var6 || var11 != 0 && var11 != var5)
                  && (var12 != 0 && var12 != var7 || var11 != 0 && var11 != var5)
                  && (var10 != 0 && var10 != var6 || var12 != 0 && var12 != var7)
                  && (var10 == 0 || var10 == var6 || var11 == 0 || var11 == var5 || var12 == 0 || var12 == var7)
                  && !(var2.nextFloat() < 0.1F)
                  && !this.func_204624_b(var1, var2, var9, var4)) {
               }
            }
         }
      }

      return true;
   }
}
