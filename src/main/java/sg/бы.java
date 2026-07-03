package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class бы implements МЖ {
   йщ field_236303_f_;
   йщ field_236304_g_;
   йщ field_236305_h_;
   йщ field_236306_i_;
   boolean field_236307_j_;
   Codec field_236298_a_;
   бы field_236299_b_;
   бы field_236301_d_;
   бы field_236300_c_;
   бы field_236302_e_;

   public бы(йщ var1, йщ var2, йщ var3, йщ var4, boolean var5) {
      this.field_236303_f_ = var1;
      this.field_236304_g_ = var2;
      this.field_236305_h_ = var3;
      this.field_236306_i_ = var4;
      this.field_236307_j_ = var5;
   }

   public static void хт() {
      field_236298_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  йщ.CODEC.fieldOf("valid_base_block").forGetter(var0x -> var0x.field_236303_f_),
                  йщ.CODEC.fieldOf("stem_state").forGetter(var0x -> var0x.field_236304_g_),
                  йщ.CODEC.fieldOf("hat_state").forGetter(var0x -> var0x.field_236305_h_),
                  йщ.CODEC.fieldOf("decor_state").forGetter(var0x -> var0x.field_236306_i_),
                  Codec.BOOL.fieldOf("planted").orElse(false).forGetter(var0x -> var0x.field_236307_j_)
               )
               .apply(var0, бы::new)
      );
      field_236299_b_ = new бы(
         Рщ.CRIMSON_NYLIUM.getDefaultState(), Рщ.CRIMSON_STEM.getDefaultState(), Рщ.NETHER_WART_BLOCK.getDefaultState(), Рщ.SHROOMLIGHT.getDefaultState(), true
      );
      field_236301_d_ = new бы(
         Рщ.WARPED_NYLIUM.getDefaultState(), Рщ.WARPED_STEM.getDefaultState(), Рщ.WARPED_WART_BLOCK.getDefaultState(), Рщ.SHROOMLIGHT.getDefaultState(), true
      );
      field_236300_c_ = new бы(
         field_236299_b_.field_236303_f_, field_236299_b_.field_236304_g_, field_236299_b_.field_236305_h_, field_236299_b_.field_236306_i_, false
      );
      field_236302_e_ = new бы(
         field_236301_d_.field_236303_f_, field_236301_d_.field_236304_g_, field_236301_d_.field_236305_h_, field_236301_d_.field_236306_i_, false
      );
   }
}
