package sg;

import com.mojang.serialization.Codec;
import java.util.List;
import java.util.stream.Stream;

public class уЭ implements МЖ {
   List features;
   Codec field_236642_a_;

   public уЭ(List var1) {
      this.features = var1;
   }

   public static void _ц/* $VF was: 8ц*/() {
      field_236642_a_ = ьу.field_242764_c.fieldOf("features").xmap(уЭ::new, var0 -> var0.features).codec();
   }

   @Override
   public Stream func_241856_an_() {
      return this.features.stream().flatMap(var0 -> ((ьу)var0.get()).func_242768_d());
   }
}
