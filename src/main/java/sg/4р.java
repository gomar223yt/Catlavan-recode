package sg;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;

public class 4р extends Ях implements Function {
   Codec field_236901_b_;

   public _р/* $VF was: 4р*/(int var1, int var2, int var3) {
      super(var1, var2, var3);
   }

   @Override
   protected М西 func_230381_a_() {
      return М西.MEGA_TRUNK_PLACER;
   }

   @Override
   public List func_230382_a_(щ弟 var1, Random var2, int var3, цМ var4, Set var5, сЮ var6, 6Г var7) {
      ArrayList var8 = Lists.newArrayList();
      var8.addAll(super.func_230382_a_(var1, var2, var3, var4, var5, var6, var7));

      for (int var9 = var3 - 2 - var2.nextInt(4); var9 > var3 / 2; var9 -= 2 + var2.nextInt(4)) {
         float var10 = var2.nextFloat() * (float) (Math.PI * 2);
         int var11 = 0;
         int var12 = 0;

         for (int var13 = 0; var13 < 5; var13++) {
            var11 = (int)(1.5F + УХ.cos(var10) * (float)var13);
            var12 = (int)(1.5F + УХ.sin(var10) * (float)var13);
            цМ var14 = var4.add(var11, var9 - 3 + var13 / 2, var12);
            func_236911_a_(var1, var2, var14, var5, var6, var7);
         }

         var8.add(new С必(var4.add(var11, var9, var12), -2, false));
      }

      return var8;
   }

   public static void Фl() {
      field_236901_b_ = RecordCodecBuilder.create(var0 -> func_236915_a_(var0).apply(var0, 4р::new));
   }
}
