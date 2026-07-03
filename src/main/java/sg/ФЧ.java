package sg;

import com.mojang.serialization.Codec;
import java.util.function.Function;

public class ФЧ implements Function {
   Codec field_236950_a_;
   int chance;

   public static void Пl() {
      field_236950_a_ = Codec.INT.fieldOf("chance").xmap(ФЧ::new, var0 -> var0.chance).codec();
   }

   public ФЧ(int var1) {
      this.chance = var1;
   }
}
