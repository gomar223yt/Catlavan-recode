package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Random;
import java.util.function.Function;
import java.util.function.Supplier;

public class ыТ implements Function {
   Supplier feature;
   Codec field_236430_a_;
   float chance;

   public boolean func_242787_a(Яу var1, Га var2, Random var3, цМ var4) {
      return ((ьу)this.feature.get()).func_242765_a(var1, var2, var3, var4);
   }

   public ыТ(ьу var1, float var2) {
      this(() -> var1, var2);
   }

   public static void П7() {
      field_236430_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  ьу.field_236264_b_.fieldOf("feature").forGetter(var0x -> var0x.feature),
                  Codec.floatRange(0.0F, 1.0F).fieldOf("chance").forGetter(var0x -> var0x.chance)
               )
               .apply(var0, ыТ::new)
      );
   }

   private ыТ(Supplier var1, float var2) {
      this.feature = var1;
      this.chance = var2;
   }
}
