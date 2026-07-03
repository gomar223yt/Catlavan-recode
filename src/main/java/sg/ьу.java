package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.stream.Stream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ьу implements цl {
   нЧ feature;
   МЖ config;
   Codec field_242763_a;
   Codec field_236264_b_;
   Codec field_242764_c;
   Logger LOGGER;

   public boolean func_242765_a(Яу var1, Га var2, Random var3, цМ var4) {
      return this.feature.func_241855_a(var1, var2, var3, var4, this.config);
   }

   public Stream func_242768_d() {
      return Stream.concat(Stream.of(this), this.config.func_241856_an_());
   }

   public ыТ withChance(float var1) {
      return new ыТ(this, var1);
   }

   public static void 衣о() {
      field_242763_a = 2У.FEATURE.dispatch(var0 -> var0.feature, нЧ::getCodec);
      field_236264_b_ = Ял.create(2У.CONFIGURED_FEATURE_KEY, field_242763_a);
      field_242764_c = Ял.getValueCodecs(2У.CONFIGURED_FEATURE_KEY, field_242763_a);
      LOGGER = LogManager.getLogger();
   }

   public ьу withPlacement(ч9 var1) {
      return нЧ.DECORATED.withConfiguration(new 7ю(() -> this, var1));
   }

   public МЖ func_242767_c() {
      return this.config;
   }

   public ьу(нЧ var1, МЖ var2) {
      this.feature = var1;
      this.config = var2;
   }

   public нЧ func_242766_b() {
      return this.feature;
   }
}
