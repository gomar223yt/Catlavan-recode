package sg;

import java.util.function.Predicate;
import sg._Ъ.西;

public class к0 implements Predicate, щй, _Ъ {
   float chance;

   public 2А func_230419_b_() {
      return АТ.RANDOM_CHANCE;
   }

   private к0(float var1) {
      this.chance = var1;
   }

   public static 西 builder(float var0) {
      return () -> new к0(var0);
   }

   public boolean test(9O var1) {
      return var1.getRandom().nextFloat() < this.chance;
   }
}
