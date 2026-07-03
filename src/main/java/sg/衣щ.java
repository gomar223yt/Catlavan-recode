package sg;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;

public class 衣щ extends Ol implements Function {
   Codec field_236896_a_;

   public static void _б/* $VF was: 6б*/() {
      field_236896_a_ = RecordCodecBuilder.create(var0 -> func_236915_a_(var0).apply(var0, 衣щ::new));
   }

   public 衣щ(int var1, int var2, int var3) {
      super(var1, var2, var3);
   }

   @Override
   public List func_230382_a_(щ弟 var1, Random var2, int var3, цМ var4, Set var5, сЮ var6, 6Г var7) {
      func_236909_a_(var1, var4.down());
      ArrayList var8 = Lists.newArrayList();
      弟l var9 = 弟l$Б.HORIZONTAL.random(var2);
      int var10 = var3 - var2.nextInt(4) - 1;
      int var11 = 3 - var2.nextInt(3);
      цМ$Л var12 = new цМ$Л();
      int var13 = var4.getX();
      int var14 = var4.getZ();
      int var15 = 0;

      for (int var16 = 0; var16 < var3; var16++) {
         int var17 = var4.getY() + var16;
         if (var16 >= var10 && var11 > 0) {
            var13 += var9.getXOffset();
            var14 += var9.getZOffset();
            var11--;
         }

         if (func_236911_a_(var1, var2, var12.setPos(var13, var17, var14), var5, var6, var7)) {
            var15 = var17 + 1;
         }
      }

      var8.add(new С必(new цМ(var13, var15, var14), 1, false));
      var13 = var4.getX();
      var14 = var4.getZ();
      弟l var24 = 弟l$Б.HORIZONTAL.random(var2);
      if (var24 != var9) {
         int var25 = var10 - var2.nextInt(2) - 1;
         int var18 = 1 + var2.nextInt(3);
         var15 = 0;

         for (int var19 = var25; var19 < var3 && var18 > 0; var18--) {
            if (var19 >= 1) {
               int var20 = var4.getY() + var19;
               var13 += var24.getXOffset();
               var14 += var24.getZOffset();
               if (func_236911_a_(var1, var2, var12.setPos(var13, var20, var14), var5, var6, var7)) {
                  var15 = var20 + 1;
               }
            }

            var19++;
         }

         if (var15 > 1) {
            var8.add(new С必(new цМ(var13, var15, var14), 0, false));
         }
      }

      return var8;
   }

   @Override
   protected М西 func_230381_a_() {
      return М西.FORKING_TRUNK_PLACER;
   }
}
