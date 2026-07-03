package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class 7ю implements МЖ {
   Codec field_236491_a_;
   ч9 decorator;
   Supplier feature;

   public static void е_ь() {
      field_236491_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  ьу.field_236264_b_.fieldOf("feature").forGetter(var0x -> var0x.feature),
                  ч9.field_236952_a_.fieldOf("decorator").forGetter(var0x -> var0x.decorator)
               )
               .apply(var0, 7ю::new)
      );
   }

   @Override
   public String toString() {
      return String.format("< %s [%s | %s] >", this.getClass().getSimpleName(), 2У.FEATURE.getKey(((ьу)this.feature.get()).func_242766_b()), this.decorator);
   }

   @Override
   public Stream func_241856_an_() {
      return ((ьу)this.feature.get()).func_242768_d();
   }

   public _ю/* $VF was: 7ю*/(Supplier var1, ч9 var2) {
      this.feature = var1;
      this.decorator = var2;
   }
}
