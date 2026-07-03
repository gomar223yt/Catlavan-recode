package sg;

import com.mojang.serialization.Codec;
import java.util.function.Supplier;

public class сI implements Supplier {
   Codec field_236267_a_;
   Codec field_244391_b_;
   Codec field_242770_c;
   Гь field_236268_b_;
   МЖ field_236269_c_;

   public static void Б1з() {
      field_236267_a_ = 2У.STRUCTURE_FEATURE.dispatch(var0 -> var0.field_236268_b_, Гь::func_236398_h_);
      field_244391_b_ = Ял.create(2У.CONFIGURED_STRUCTURE_FEATURE_KEY, field_236267_a_);
      field_242770_c = Ял.getValueCodecs(2У.CONFIGURED_STRUCTURE_FEATURE_KEY, field_236267_a_);
   }

   public 衣д func_242771_a(п1 var1, Га var2, Чщ var3, ЗД var4, long var5, ъС var7, 1У var8, int var9, у7 var10) {
      return this.field_236268_b_.func_242785_a(var1, var2, var3, var4, var5, var7, var8, var9, new Ъ9(), var10, this.field_236269_c_);
   }

   public сI(Гь var1, МЖ var2) {
      this.field_236268_b_ = var1;
      this.field_236269_c_ = var2;
   }
}
