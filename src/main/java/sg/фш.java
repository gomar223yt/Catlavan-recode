package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Random;
import java.util.function.Function;

public class фш extends Да implements Function {
   float field_237046_b_;
   int field_237048_e_;
   弟l$ы field_237050_g_;
   int field_237049_f_;
   float field_237047_d_;
   Codec field_237045_a_;

   @Override
   protected Ма func_230384_a_() {
      return Ма.field_237105_c_;
   }

   public фш(float var1, float var2, int var3, int var4, 弟l$ы var5) {
      if (var3 >= var4) {
         throw new IllegalArgumentException("Invalid range: [" + var3 + "," + var4 + "]");
      } else {
         this.field_237046_b_ = var1;
         this.field_237047_d_ = var2;
         this.field_237048_e_ = var3;
         this.field_237049_f_ = var4;
         this.field_237050_g_ = var5;
      }
   }

   public static void Мд() {
      field_237045_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  Codec.FLOAT.fieldOf("min_chance").orElse(0.0F).forGetter(var0x -> var0x.field_237046_b_),
                  Codec.FLOAT.fieldOf("max_chance").orElse(0.0F).forGetter(var0x -> var0x.field_237047_d_),
                  Codec.INT.fieldOf("min_dist").orElse(0).forGetter(var0x -> var0x.field_237048_e_),
                  Codec.INT.fieldOf("max_dist").orElse(0).forGetter(var0x -> var0x.field_237049_f_),
                  弟l$ы.CODEC.fieldOf("axis").orElse(弟l$ы.Y).forGetter(var0x -> var0x.field_237050_g_)
               )
               .apply(var0, фш::new)
      );
   }

   @Override
   public boolean func_230385_a_(цМ var1, цМ var2, цМ var3, Random var4) {
      弟l var5 = 弟l.getFacingFromAxis(弟l$ж.POSITIVE, this.field_237050_g_);
      float var6 = (float)Math.abs((var2.getX() - var3.getX()) * var5.getXOffset());
      float var7 = (float)Math.abs((var2.getY() - var3.getY()) * var5.getYOffset());
      float var8 = (float)Math.abs((var2.getZ() - var3.getZ()) * var5.getZOffset());
      int var9 = (int)(var6 + var7 + var8);
      float var10 = var4.nextFloat();
      return (double)var10
         <= УХ.clampedLerp(
            (double)this.field_237046_b_,
            (double)this.field_237047_d_,
            УХ.func_233020_c_((double)var9, (double)this.field_237048_e_, (double)this.field_237049_f_)
         );
   }
}
