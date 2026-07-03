package sg;

import com.google.common.collect.ImmutableSet;
import java.util.Set;
import java.util.function.Predicate;
import sg._Ъ.西;

public class сЪ implements Predicate, щй, _Ъ {
   сЪ INSTANCE;

   public boolean test(9O var1) {
      return var1.has(西т.LAST_DAMAGE_PLAYER);
   }

   private сЪ() {
   }

   public 2А func_230419_b_() {
      return АТ.KILLED_BY_PLAYER;
   }

   public static 西 builder() {
      return () -> INSTANCE;
   }

   @Override
   public Set getRequiredParameters() {
      return ImmutableSet.of(西т.LAST_DAMAGE_PLAYER);
   }

   public static void кр() {
      INSTANCE = new сЪ();
   }
}
