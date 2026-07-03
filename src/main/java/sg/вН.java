package sg;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;

public class вН extends Ol implements Function {
   Codec field_236882_a_;

   public static void Oэ() {
      field_236882_a_ = RecordCodecBuilder.create(var0 -> func_236915_a_(var0).apply(var0, вН::new));
   }

   @Override
   public List func_230382_a_(щ弟 var1, Random var2, int var3, цМ var4, Set var5, сЮ var6, 6Г var7) {
      ArrayList var8 = Lists.newArrayList();
      цМ var9 = var4.down();
      func_236909_a_(var1, var9);
      func_236909_a_(var1, var9.east());
      func_236909_a_(var1, var9.south());
      func_236909_a_(var1, var9.south().east());
      弟l var10 = 弟l$Б.HORIZONTAL.random(var2);
      int var11 = var3 - var2.nextInt(4);
      int var12 = 2 - var2.nextInt(3);
      int var13 = var4.getX();
      int var14 = var4.getY();
      int var15 = var4.getZ();
      int var16 = var13;
      int var17 = var15;
      int var18 = var14 + var3 - 1;

      for (int var19 = 0; var19 < var3; var19++) {
         if (var19 >= var11 && var12 > 0) {
            var16 += var10.getXOffset();
            var17 += var10.getZOffset();
            var12--;
         }

         int var20 = var14 + var19;
         цМ var21 = new цМ(var16, var20, var17);
         if (6м.isAirOrLeavesAt(var1, var21)) {
            func_236911_a_(var1, var2, var21, var5, var6, var7);
            func_236911_a_(var1, var2, var21.east(), var5, var6, var7);
            func_236911_a_(var1, var2, var21.south(), var5, var6, var7);
            func_236911_a_(var1, var2, var21.east().south(), var5, var6, var7);
         }
      }

      var8.add(new С必(new цМ(var16, var18, var17), 0, true));

      for (int var23 = -1; var23 <= 2; var23++) {
         for (int var24 = -1; var24 <= 2; var24++) {
            if ((var23 < 0 || var23 > 1 || var24 < 0 || var24 > 1) && var2.nextInt(3) <= 0) {
               int var25 = var2.nextInt(3) + 2;

               for (int var22 = 0; var22 < var25; var22++) {
                  func_236911_a_(var1, var2, new цМ(var13 + var23, var18 - var22 - 1, var15 + var24), var5, var6, var7);
               }

               var8.add(new С必(new цМ(var16 + var23, var18, var17 + var24), 0, false));
            }
         }
      }

      return var8;
   }

   @Override
   protected М西 func_230381_a_() {
      return М西.DARK_OAK_TRUNK_PLACER;
   }

   public вН(int var1, int var2, int var3) {
      super(var1, var2, var3);
   }
}
