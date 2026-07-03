package sg;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;

public class Ях extends Ol implements Function {
   Codec field_236898_a_;

   public static void аЪ() {
      field_236898_a_ = RecordCodecBuilder.create(var0 -> func_236915_a_(var0).apply(var0, Ях::new));
   }

   @Override
   public List func_230382_a_(щ弟 var1, Random var2, int var3, цМ var4, Set var5, сЮ var6, 6Г var7) {
      цМ var8 = var4.down();
      func_236909_a_(var1, var8);
      func_236909_a_(var1, var8.east());
      func_236909_a_(var1, var8.south());
      func_236909_a_(var1, var8.south().east());
      цМ$Л var9 = new цМ$Л();

      for (int var10 = 0; var10 < var3; var10++) {
         func_236899_a_(var1, var2, var9, var5, var6, var7, var4, 0, var10, 0);
         if (var10 < var3 - 1) {
            func_236899_a_(var1, var2, var9, var5, var6, var7, var4, 1, var10, 0);
            func_236899_a_(var1, var2, var9, var5, var6, var7, var4, 1, var10, 1);
            func_236899_a_(var1, var2, var9, var5, var6, var7, var4, 0, var10, 1);
         }
      }

      return ImmutableList.of(new С必(var4.up(var3), 0, true));
   }

   @Override
   protected М西 func_230381_a_() {
      return М西.GIANT_TRUNK_PLACER;
   }

   public Ях(int var1, int var2, int var3) {
      super(var1, var2, var3);
   }

   private static void func_236899_a_(щ弟 var0, Random var1, цМ$Л var2, Set var3, сЮ var4, 6Г var5, цМ var6, int var7, int var8, int var9) {
      var2.setAndOffset(var6, var7, var8, var9);
      func_236910_a_(var0, var1, var2, var3, var4, var5);
   }
}
