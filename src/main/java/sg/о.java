package sg;

import com.mojang.serialization.Codec;
import java.util.Random;

public class о extends 诶西 implements МЖ {
   @Override
   protected int func_225563_a_(int var1, int var2, int var3, int var4) {
      int var5 = 0;
      if (var4 < var2 && var4 >= var2 - 3) {
         var5 = var3;
      } else if (var4 == var2) {
         var5 = var3;
      }

      return var5;
   }

   @Override
   protected void func_225564_a_(西Б var1, Random var2, цМ var3, int var4, цМ$Л var5, ню var6) {
      for (int var7 = var4 - 3; var7 <= var4; var7++) {
         int var8 = var7 < var4 ? var6.field_227274_c_ : var6.field_227274_c_ - 1;
         int var9 = var6.field_227274_c_ - 2;

         for (int var10 = -var8; var10 <= var8; var10++) {
            for (int var11 = -var8; var11 <= var8; var11++) {
               boolean var12 = var10 == -var8;
               boolean var13 = var10 == var8;
               boolean var14 = var11 == -var8;
               boolean var15 = var11 == var8;
               boolean var16 = var12 || var13;
               boolean var17 = var14 || var15;
               if (var7 >= var4 || var16 != var17) {
                  var5.setAndOffset(var3, var10, var7, var11);
                  if (!var1.getBlockState(var5).isOpaqueCube(var1, var5)) {
                     this.setBlockState(
                        var1,
                        var5,
                        (йщ)((йщ)((йщ)((йщ)((йщ)var6.field_227272_a_.getBlockState(var2, var3).with(щх.UP, Boolean.valueOf(var7 >= var4 - 1)))
                                    .with(щх.WEST, Boolean.valueOf(var10 < -var9)))
                                 .with(щх.EAST, Boolean.valueOf(var10 > var9)))
                              .with(щх.NORTH, Boolean.valueOf(var11 < -var9)))
                           .with(щх.SOUTH, Boolean.valueOf(var11 > var9))
                     );
                  }
               }
            }
         }
      }
   }

   public о(Codec var1) {
      super(var1);
   }
}
