package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class ЩХ implements МЖ {
   Codec field_236537_a_;
   йщ state;
   int height;

   public static void ЬЪ() {
      field_236537_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  Codec.intRange(0, 255).fieldOf("height").forGetter(var0x -> var0x.height), йщ.CODEC.fieldOf("state").forGetter(var0x -> var0x.state)
               )
               .apply(var0, ЩХ::new)
      );
   }

   public ЩХ(int var1, йщ var2) {
      this.height = var1;
      this.state = var2;
   }
}
