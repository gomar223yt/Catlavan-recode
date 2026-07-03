package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Random;
import java.util.function.Function;

public class аК extends Да implements Function {
   int field_237091_f_;
   float field_237089_d_;
   int field_237090_e_;
   Codec field_237087_a_;
   float field_237088_b_;

   @Override
   protected Ма func_230384_a_() {
      return Ма.field_237104_b_;
   }

   public static void м2() {
      field_237087_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  Codec.FLOAT.fieldOf("min_chance").orElse(0.0F).forGetter(var0x -> var0x.field_237088_b_),
                  Codec.FLOAT.fieldOf("max_chance").orElse(0.0F).forGetter(var0x -> var0x.field_237089_d_),
                  Codec.INT.fieldOf("min_dist").orElse(0).forGetter(var0x -> var0x.field_237090_e_),
                  Codec.INT.fieldOf("max_dist").orElse(0).forGetter(var0x -> var0x.field_237091_f_)
               )
               .apply(var0, аК::new)
      );
   }

   public аК(float var1, float var2, int var3, int var4) {
      if (var3 >= var4) {
         throw new IllegalArgumentException("Invalid range: [" + var3 + "," + var4 + "]");
      } else {
         this.field_237088_b_ = var1;
         this.field_237089_d_ = var2;
         this.field_237090_e_ = var3;
         this.field_237091_f_ = var4;
      }
   }

   @Override
   public boolean func_230385_a_(цМ var1, цМ var2, цМ var3, Random var4) {
      int var5 = var2.manhattanDistance(var3);
      float var6 = var4.nextFloat();
      return (double)var6
         <= УХ.clampedLerp(
            (double)this.field_237088_b_,
            (double)this.field_237089_d_,
            УХ.func_233020_c_((double)var5, (double)this.field_237090_e_, (double)this.field_237091_f_)
         );
   }
}
