package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.function.Function;

public class 6l implements Function {
   int count;
   int extraCount;
   Codec field_236973_a_;
   float extraChance;

   public static void lЬ() {
      field_236973_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  Codec.INT.fieldOf("count").forGetter(var0x -> var0x.count),
                  Codec.FLOAT.fieldOf("extra_chance").forGetter(var0x -> var0x.extraChance),
                  Codec.INT.fieldOf("extra_count").forGetter(var0x -> var0x.extraCount)
               )
               .apply(var0, 6l::new)
      );
   }

   public _l/* $VF was: 6l*/(int var1, float var2, int var3) {
      this.count = var1;
      this.extraChance = var2;
      this.extraCount = var3;
   }
}
