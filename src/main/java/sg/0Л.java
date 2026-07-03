package sg;

import com.mojang.serialization.Codec;
import java.util.BitSet;
import java.util.Random;
import java.util.function.Function;
import java.util.function.Supplier;

public class 0Л implements Supplier {
   ТЦ carver;
   Ъб config;
   Codec field_236235_a_;
   Codec field_244390_b_;
   Codec field_242759_c;

   public _Л/* $VF was: 0Л*/(ТЦ var1, Ъб var2) {
      this.carver = var1;
      this.config = var2;
   }

   public boolean carveRegion(чы var1, Function var2, Random var3, int var4, int var5, int var6, int var7, int var8, BitSet var9) {
      return this.carver.carveRegion(var1, var2, var3, var4, var5, var6, var7, var8, var9, this.config);
   }

   public Ъб func_242760_a() {
      return this.config;
   }

   public boolean shouldCarve(Random var1, int var2, int var3) {
      return this.carver.shouldCarve(var1, var2, var3, this.config);
   }

   public static void фз() {
      field_236235_a_ = 2У.CARVER.dispatch(var0 -> var0.carver, ТЦ::func_236244_c_);
      field_244390_b_ = Ял.create(2У.CONFIGURED_CARVER_KEY, field_236235_a_);
      field_242759_c = Ял.getValueCodecs(2У.CONFIGURED_CARVER_KEY, field_236235_a_);
   }
}
