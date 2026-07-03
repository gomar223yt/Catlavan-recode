package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.BiFunction;

public class I衣 extends 诶西 implements BiFunction {
   @Override
   protected void func_225564_a_(西Б var1, Random var2, цМ var3, int var4, цМ$Л var5, ню var6) {
      int var7 = var6.field_227274_c_;

      for (int var8 = -var7; var8 <= var7; var8++) {
         for (int var9 = -var7; var9 <= var7; var9++) {
            boolean var10 = var8 == -var7;
            boolean var11 = var8 == var7;
            boolean var12 = var9 == -var7;
            boolean var13 = var9 == var7;
            boolean var14 = var10 || var11;
            boolean var15 = var12 || var13;
            if (!var14 || !var15) {
               var5.setAndOffset(var3, var8, var4, var9);
               if (!var1.getBlockState(var5).isOpaqueCube(var1, var5)) {
                  boolean var16 = var10 || var15 && var8 == 1 - var7;
                  boolean var17 = var11 || var15 && var8 == var7 - 1;
                  boolean var18 = var12 || var14 && var9 == 1 - var7;
                  boolean var19 = var13 || var14 && var9 == var7 - 1;
                  this.setBlockState(
                     var1,
                     var5,
                     (йщ)((йщ)((йщ)((йщ)var6.field_227272_a_.getBlockState(var2, var3).with(щх.WEST, Boolean.valueOf(var16)))
                              .with(щх.EAST, Boolean.valueOf(var17)))
                           .with(щх.NORTH, Boolean.valueOf(var18)))
                        .with(щх.SOUTH, Boolean.valueOf(var19))
                  );
               }
            }
         }
      }
   }

   public I衣(Codec var1) {
      super(var1);
   }

   @Override
   protected int func_225563_a_(int var1, int var2, int var3, int var4) {
      return var4 <= 3 ? 0 : var3;
   }
}
