package sg;

import com.google.common.collect.ImmutableSet;
import java.util.Random;
import java.util.Set;
import java.util.function.Predicate;
import sg._Ъ.西;

public class Ту implements Predicate, щй, _Ъ {
   Ту INSTANCE;

   public static void в5() {
      INSTANCE = new Ту();
   }

   @Override
   public Set getRequiredParameters() {
      return ImmutableSet.of(西т.EXPLOSION_RADIUS);
   }

   public 2А func_230419_b_() {
      return АТ.SURVIVES_EXPLOSION;
   }

   private Ту() {
   }

   public static 西 builder() {
      return () -> INSTANCE;
   }

   public boolean test(9O var1) {
      Float var2 = (Float)var1.get(西т.EXPLOSION_RADIUS);
      if (var2 != null) {
         Random var3 = var1.getRandom();
         float var4 = 1.0F / var2;
         return var3.nextFloat() <= var4;
      } else {
         return true;
      }
   }
}
