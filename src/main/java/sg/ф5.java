package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Supplier;

public class ф5 implements Supplier {
   Codec field_237168_a_;
   Codec field_244393_b_;
   Ю4 builder;
   西Т config;

   public static void _Ав/* $VF was: 0Ав*/() {
      field_237168_a_ = 2У.SURFACE_BUILDER.dispatch(var0 -> var0.builder, Ю4::func_237202_d_);
      field_244393_b_ = Ял.create(2У.CONFIGURED_SURFACE_BUILDER_KEY, field_237168_a_);
   }

   public ф5(Ю4 var1, 西Т var2) {
      this.builder = var1;
      this.config = var2;
   }

   public void buildSurface(Random var1, чы var2, 1У var3, int var4, int var5, int var6, double var7, йщ var9, йщ var10, int var11, long var12) {
      this.builder.buildSurface(var1, var2, var3, var4, var5, var6, var7, var9, var10, var11, var12, this.config);
   }

   public 西Т getConfig() {
      return this.config;
   }

   public void setSeed(long var1) {
      this.builder.setSeed(var1);
   }
}
