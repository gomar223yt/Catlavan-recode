package sg;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import com.mojang.serialization.Decoder;
import com.mojang.serialization.Encoder;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.stream.Stream;

public class к8 implements Encoder, Decoder, Codec {
   List field_220658_a;
   Random random = new Random();

   @Override
   public String toString() {
      return "WeightedList[" + this.field_220658_a + "]";
   }

   private к8(List var1) {
      this.field_220658_a = Lists.newArrayList(var1);
   }

   public Object func_226318_b_(Random var1) {
      return this.func_226314_a_(var1).func_220655_b().findFirst().orElseThrow(RuntimeException::new);
   }

   public static Codec func_234002_a_(Codec var0) {
      return _В.func_234008_a_(var0).listOf().xmap(к8::new, var0x -> var0x.field_220658_a);
   }

   public к8() {
      this(Lists.newArrayList());
   }

   public boolean func_234005_b_() {
      return this.field_220658_a.isEmpty();
   }

   public к8 func_226313_a_(Object var1, int var2) {
      this.field_220658_a.add(new _В(var1, var2));
      return this;
   }

   public к8 func_226314_a_(Random var1) {
      this.field_220658_a.forEach(var1x -> var1x.func_220648_a(var1.nextFloat()));
      this.field_220658_a.sort(Comparator.comparingDouble(var0 -> var0.func_220649_a()));
      return this;
   }

   public к8 func_226309_a_() {
      return this.func_226314_a_(this.random);
   }

   public Stream func_220655_b() {
      return this.field_220658_a.stream().map(_В::func_220647_b);
   }
}
