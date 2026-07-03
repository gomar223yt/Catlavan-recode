package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class ьl implements МЖ {
   Codec field_236579_a_;
   Supplier field_227285_a_;
   Supplier field_227286_b_;

   public static void ПЖ() {
      field_236579_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  ьу.field_236264_b_.fieldOf("feature_true").forGetter(var0x -> var0x.field_227285_a_),
                  ьу.field_236264_b_.fieldOf("feature_false").forGetter(var0x -> var0x.field_227286_b_)
               )
               .apply(var0, ьl::new)
      );
   }

   public ьl(Supplier var1, Supplier var2) {
      this.field_227285_a_ = var1;
      this.field_227286_b_ = var2;
   }

   @Override
   public Stream func_241856_an_() {
      return Stream.concat(((ьу)this.field_227285_a_.get()).func_242768_d(), ((ьу)this.field_227286_b_.get()).func_242768_d());
   }
}
