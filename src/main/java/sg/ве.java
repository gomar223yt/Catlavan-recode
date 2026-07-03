package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.constant.Constable;

public class ве implements Constable, Comparable, НO {
   int spread;
   Codec field_236955_a_;
   int baseline;

   public static void иЫ() {
      field_236955_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(Codec.INT.fieldOf("baseline").forGetter(var0x -> var0x.baseline), Codec.INT.fieldOf("spread").forGetter(var0x -> var0x.spread))
               .apply(var0, ве::new)
      );
   }

   public ве(int var1, int var2) {
      this.baseline = var1;
      this.spread = var2;
   }
}
