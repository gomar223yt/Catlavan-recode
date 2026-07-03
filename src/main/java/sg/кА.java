package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.function.Supplier;

public class кА implements МЖ {
   int size;
   Codec field_236533_a_;
   Supplier startPool;

   public int func_236534_a_() {
      return this.size;
   }

   public static void ъ1() {
      field_236533_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  8Й.field_244392_b_.fieldOf("start_pool").forGetter(кА::func_242810_c), Codec.intRange(0, 7).fieldOf("size").forGetter(кА::func_236534_a_)
               )
               .apply(var0, кА::new)
      );
   }

   public Supplier func_242810_c() {
      return this.startPool;
   }

   public кА(Supplier var1, int var2) {
      this.startPool = var1;
      this.size = var2;
   }
}
