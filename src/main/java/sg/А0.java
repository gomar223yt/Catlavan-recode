package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.function.Function;

public class А0 implements Function {
   int field_236185_d_;
   int field_236183_b_;
   int field_236184_c_;
   Codec field_236182_a_;

   public int func_236189_c_() {
      return this.field_236185_d_;
   }

   public А0(int var1, int var2, int var3) {
      this.field_236183_b_ = var1;
      this.field_236184_c_ = var2;
      this.field_236185_d_ = var3;
   }

   public int func_236186_a_() {
      return this.field_236183_b_;
   }

   public int func_236188_b_() {
      return this.field_236184_c_;
   }

   public static void _к/* $VF was: 5к*/() {
      field_236182_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  Codec.INT.fieldOf("target").forGetter(А0::func_236186_a_),
                  Codec.intRange(0, 256).fieldOf("size").forGetter(А0::func_236188_b_),
                  Codec.INT.fieldOf("offset").forGetter(А0::func_236189_c_)
               )
               .apply(var0, А0::new)
      );
   }
}
