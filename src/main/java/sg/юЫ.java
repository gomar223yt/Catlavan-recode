package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class юЫ implements МЖ {
   рI target;
   йщ state;
   Codec field_236566_a_;
   int size;

   public static void ММЧ() {
      field_236566_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  рI.field_237127_c_.fieldOf("target").forGetter(var0x -> var0x.target),
                  йщ.CODEC.fieldOf("state").forGetter(var0x -> var0x.state),
                  Codec.intRange(0, 64).fieldOf("size").forGetter(var0x -> var0x.size)
               )
               .apply(var0, юЫ::new)
      );
   }

   public юЫ(рI var1, йщ var2, int var3) {
      this.size = var3;
      this.state = var2;
      this.target = var1;
   }
}
