package sg;

import com.mojang.serialization.Codec;
import java.util.function.Supplier;

public class бВ implements Supplier {
   до name;
   Codec CODEC;

   public до getName() {
      return this.name;
   }

   public static void ЪЪЯ() {
      CODEC = до.CODEC.xmap(бВ::new, var0 -> var0.name);
   }

   public бВ(до var1) {
      this.name = var1;
   }
}
