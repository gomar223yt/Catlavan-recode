package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class ит implements МЖ {
   Codec field_236583_a_;
   List features;
   Supplier defaultFeature;

   public static void оЗ() {
      field_236583_a_ = RecordCodecBuilder.create(
         var0 -> var0.apply2(
               ит::new,
               ыТ.field_236430_a_.listOf().fieldOf("features").forGetter(var0x -> var0x.features),
               ьу.field_236264_b_.fieldOf("default").forGetter(var0x -> var0x.defaultFeature)
            )
      );
   }

   public ит(List var1, ьу var2) {
      this(var1, () -> var2);
   }

   @Override
   public Stream func_241856_an_() {
      return Stream.concat(this.features.stream().flatMap(var0 -> ((ьу)var0.feature.get()).func_242768_d()), ((ьу)this.defaultFeature.get()).func_242768_d());
   }

   private ит(List var1, Supplier var2) {
      this.features = var1;
      this.defaultFeature = var2;
   }
}
