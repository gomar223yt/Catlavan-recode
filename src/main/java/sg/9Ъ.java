package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.longs.Long2FloatFunction;
import it.unimi.dsi.fastutil.longs.Long2FloatMap;
import it.unimi.dsi.fastutil.longs.Long2FloatSortedMap;
import java.util.Map;
import java.util.SequencedMap;
import java.util.SortedMap;
import java.util.function.Function;
import java.util.function.LongToDoubleFunction;

public class 9Ъ
   implements Function,
   it.unimi.dsi.fastutil.Function,
   LongToDoubleFunction,
   Long2FloatFunction,
   Map,
   Long2FloatMap,
   SequencedMap,
   SortedMap,
   Long2FloatSortedMap {
   double field_236147_c_;
   double field_236148_d_;
   double field_236149_e_;
   double field_236150_f_;
   Codec field_236146_b_;
   Codec field_236145_a_;

   public _Ъ/* $VF was: 9Ъ*/(double var1, double var3, double var5, double var7) {
      this.field_236147_c_ = var1;
      this.field_236148_d_ = var3;
      this.field_236149_e_ = var5;
      this.field_236150_f_ = var7;
   }

   public double func_236154_c_() {
      return this.field_236149_e_;
   }

   public double func_236151_a_() {
      return this.field_236147_c_;
   }

   public double func_236155_d_() {
      return this.field_236150_f_;
   }

   public static void БШ() {
      field_236146_b_ = Codec.doubleRange(0.001, 1000.0);
      field_236145_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  field_236146_b_.fieldOf("xz_scale").forGetter(9Ъ::func_236151_a_),
                  field_236146_b_.fieldOf("y_scale").forGetter(9Ъ::func_236153_b_),
                  field_236146_b_.fieldOf("xz_factor").forGetter(9Ъ::func_236154_c_),
                  field_236146_b_.fieldOf("y_factor").forGetter(9Ъ::func_236155_d_)
               )
               .apply(var0, 9Ъ::new)
      );
   }

   public double func_236153_b_() {
      return this.field_236148_d_;
   }
}
