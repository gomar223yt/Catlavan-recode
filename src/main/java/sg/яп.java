package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class яп implements МЖ {
   АЧ field_242791_c;
   АЧ field_242790_b;
   Codec CODEC;

   public АЧ func_242795_b() {
      return this.field_242791_c;
   }

   public АЧ func_242794_am_() {
      return this.field_242790_b;
   }

   public яп(АЧ var1, АЧ var2) {
      this.field_242790_b = var1;
      this.field_242791_c = var2;
   }

   public static void оа() {
      CODEC = RecordCodecBuilder.create(
         var0 -> var0.group(
                  АЧ.func_242254_a(0, 2, 1).fieldOf("reach").forGetter(var0x -> var0x.field_242790_b),
                  АЧ.func_242254_a(1, 5, 5).fieldOf("height").forGetter(var0x -> var0x.field_242791_c)
               )
               .apply(var0, яп::new)
      );
   }
}
