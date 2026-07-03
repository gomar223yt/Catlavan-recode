package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;

public class лш implements МЖ {
   List targets;
   АЧ radius;
   йщ state;
   int field_242809_d;
   Codec field_236516_a_;

   public лш(йщ var1, АЧ var2, int var3, List var4) {
      this.state = var1;
      this.radius = var2;
      this.field_242809_d = var3;
      this.targets = var4;
   }

   public static void цр() {
      field_236516_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  йщ.CODEC.fieldOf("state").forGetter(var0x -> var0x.state),
                  АЧ.func_242254_a(0, 4, 4).fieldOf("radius").forGetter(var0x -> var0x.radius),
                  Codec.intRange(0, 4).fieldOf("half_height").forGetter(var0x -> var0x.field_242809_d),
                  йщ.CODEC.listOf().fieldOf("targets").forGetter(var0x -> var0x.targets)
               )
               .apply(var0, лш::new)
      );
   }
}
