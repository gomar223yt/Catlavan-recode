package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class чв implements МЖ {
   йщ field_242818_b;
   йщ field_242819_c;
   АЧ field_242820_d;
   Codec field_242817_a;

   public чв(йщ var1, йщ var2, АЧ var3) {
      this.field_242818_b = var1;
      this.field_242819_c = var2;
      this.field_242820_d = var3;
   }

   public static void 西Е() {
      field_242817_a = RecordCodecBuilder.create(
         var0 -> var0.group(
                  йщ.CODEC.fieldOf("target").forGetter(var0x -> var0x.field_242818_b),
                  йщ.CODEC.fieldOf("state").forGetter(var0x -> var0x.field_242819_c),
                  АЧ.field_242249_a.fieldOf("radius").forGetter(var0x -> var0x.field_242820_d)
               )
               .apply(var0, чв::new)
      );
   }

   public АЧ func_242823_b() {
      return this.field_242820_d;
   }
}
