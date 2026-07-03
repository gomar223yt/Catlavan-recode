package sg;

import com.google.common.collect.ImmutableSet;
import java.util.Set;
import java.util.function.Predicate;
import sg._Ъ.西;

public class 2г implements Predicate, щй, _Ъ {
   Ют predicate;

   public 2А func_230419_b_() {
      return АТ.MATCH_TOOL;
   }

   public boolean test(9O var1) {
      мЕ var2 = (мЕ)var1.get(西т.TOOL);
      return var2 != null && this.predicate.test(var2);
   }

   public static 西 builder(чН var0) {
      return () -> new 2г(var0.build());
   }

   @Override
   public Set getRequiredParameters() {
      return ImmutableSet.of(西т.TOOL);
   }

   public _г/* $VF was: 2г*/(Ют var1) {
      this.predicate = var1;
   }
}
