package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class ЭЫ implements МЖ {
   йщ target;
   Codec field_236604_a_;
   йщ state;

   public static void _е/* $VF was: 2е*/() {
      field_236604_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(йщ.CODEC.fieldOf("target").forGetter(var0x -> var0x.target), йщ.CODEC.fieldOf("state").forGetter(var0x -> var0x.state))
               .apply(var0, ЭЫ::new)
      );
   }

   public ЭЫ(йщ var1, йщ var2) {
      this.target = var1;
      this.state = var2;
   }
}
