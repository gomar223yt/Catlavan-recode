package sg;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;

public class чл extends Ol implements Function {
   Codec field_236903_a_;

   public чл(int var1, int var2, int var3) {
      super(var1, var2, var3);
   }

   @Override
   protected М西 func_230381_a_() {
      return М西.STRAIGHT_TRUNK_PLACER;
   }

   public static void гК() {
      field_236903_a_ = RecordCodecBuilder.create(var0 -> func_236915_a_(var0).apply(var0, чл::new));
   }

   @Override
   public List func_230382_a_(щ弟 var1, Random var2, int var3, цМ var4, Set var5, сЮ var6, 6Г var7) {
      func_236909_a_(var1, var4.down());

      for (int var8 = 0; var8 < var3; var8++) {
         func_236911_a_(var1, var2, var4.up(var8), var5, var6, var7);
      }

      return ImmutableList.of(new С必(var4.up(var3), 0, false));
   }
}
