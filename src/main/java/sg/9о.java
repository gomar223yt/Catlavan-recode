package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.Lifecycle;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.function.Function;

public class 9о implements Function {
   А0 field_236160_e_;
   Codec field_236156_a_;
   double field_236163_h_;
   int field_236161_f_;
   А0 field_236159_d_;
   boolean field_236168_m_;
   9Ъ field_236158_c_;
   boolean field_236167_l_;
   int field_236157_b_;
   boolean field_236165_j_;
   double field_236164_i_;
   int field_236162_g_;
   boolean field_236166_k_;

   public А0 func_236173_d_() {
      return this.field_236160_e_;
   }

   public static void Бм() {
      field_236156_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  Codec.intRange(0, 256).fieldOf("height").forGetter(9о::func_236169_a_),
                  9Ъ.field_236145_a_.fieldOf("sampling").forGetter(9о::func_236171_b_),
                  А0.field_236182_a_.fieldOf("top_slide").forGetter(9о::func_236172_c_),
                  А0.field_236182_a_.fieldOf("bottom_slide").forGetter(9о::func_236173_d_),
                  Codec.intRange(1, 4).fieldOf("size_horizontal").forGetter(9о::func_236174_e_),
                  Codec.intRange(1, 4).fieldOf("size_vertical").forGetter(9о::func_236175_f_),
                  Codec.DOUBLE.fieldOf("density_factor").forGetter(9о::func_236176_g_),
                  Codec.DOUBLE.fieldOf("density_offset").forGetter(9о::func_236177_h_),
                  Codec.BOOL.fieldOf("simplex_surface_noise").forGetter(9о::func_236178_i_),
                  Codec.BOOL.optionalFieldOf("random_density_offset", false, Lifecycle.experimental()).forGetter(9о::func_236179_j_),
                  Codec.BOOL.optionalFieldOf("island_noise_override", false, Lifecycle.experimental()).forGetter(9о::func_236180_k_),
                  Codec.BOOL.optionalFieldOf("amplified", false, Lifecycle.experimental()).forGetter(9о::func_236181_l_)
               )
               .apply(var0, 9о::new)
      );
   }

   public double func_236176_g_() {
      return this.field_236163_h_;
   }

   public int func_236174_e_() {
      return this.field_236161_f_;
   }

   public А0 func_236172_c_() {
      return this.field_236159_d_;
   }

   public boolean func_236181_l_() {
      return this.field_236168_m_;
   }

   public 9Ъ func_236171_b_() {
      return this.field_236158_c_;
   }

   public boolean func_236180_k_() {
      return this.field_236167_l_;
   }

   public int func_236169_a_() {
      return this.field_236157_b_;
   }

   public boolean func_236178_i_() {
      return this.field_236165_j_;
   }

   public double func_236177_h_() {
      return this.field_236164_i_;
   }

   public _о/* $VF was: 9о*/(
      int var1, 9Ъ var2, А0 var3, А0 var4, int var5, int var6, double var7, double var9, boolean var11, boolean var12, boolean var13, boolean var14
   ) {
      this.field_236157_b_ = var1;
      this.field_236158_c_ = var2;
      this.field_236159_d_ = var3;
      this.field_236160_e_ = var4;
      this.field_236161_f_ = var5;
      this.field_236162_g_ = var6;
      this.field_236163_h_ = var7;
      this.field_236164_i_ = var9;
      this.field_236165_j_ = var11;
      this.field_236166_k_ = var12;
      this.field_236167_l_ = var13;
      this.field_236168_m_ = var14;
   }

   public boolean func_236179_j_() {
      return this.field_236166_k_;
   }

   public int func_236175_f_() {
      return this.field_236162_g_;
   }
}
