package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.function.Function;

public class у7 implements Function {
   int field_236667_d_;
   Codec field_236664_a_;
   int field_236665_b_;
   int field_236666_c_;

   public int func_236673_c_() {
      return this.field_236667_d_;
   }

   public static void 衣Ч() {
      field_236664_a_ = RecordCodecBuilder.create(
            var0 -> var0.group(
                     Codec.intRange(0, 4096).fieldOf("spacing").forGetter(var0x -> var0x.field_236665_b_),
                     Codec.intRange(0, 4096).fieldOf("separation").forGetter(var0x -> var0x.field_236666_c_),
                     Codec.intRange(0, Integer.MAX_VALUE).fieldOf("salt").forGetter(var0x -> var0x.field_236667_d_)
                  )
                  .apply(var0, у7::new)
         )
         .comapFlatMap(
            var0 -> var0.field_236665_b_ <= var0.field_236666_c_ ? DataResult.error("Spacing has to be smaller than separation") : DataResult.success(var0),
            Function.identity()
         );
   }

   public у7(int var1, int var2, int var3) {
      this.field_236665_b_ = var1;
      this.field_236666_c_ = var2;
      this.field_236667_d_ = var3;
   }

   public int func_236668_a_() {
      return this.field_236665_b_;
   }

   public int func_236671_b_() {
      return this.field_236666_c_;
   }
}
