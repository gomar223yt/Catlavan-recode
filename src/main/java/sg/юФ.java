package sg;

import com.google.common.collect.ImmutableSet;
import java.util.Set;
import java.util.function.Predicate;
import sg._Ъ.西;

public class юФ implements Predicate, щй, _Ъ {
   СЕ predicate;

   @Override
   public Set getRequiredParameters() {
      return ImmutableSet.of(西т.field_237457_g_, 西т.DAMAGE_SOURCE);
   }

   public 2А func_230419_b_() {
      return АТ.DAMAGE_SOURCE_PROPERTIES;
   }

   public static 西 builder(ОЬ var0) {
      return () -> new юФ(var0.build());
   }

   public boolean test(9O var1) {
      ЪЭ var2 = (ЪЭ)var1.get(西т.DAMAGE_SOURCE);
      Ды var3 = (Ды)var1.get(西т.field_237457_g_);
      return var3 != null && var2 != null && this.predicate.test(var1.getWorld(), var3, var2);
   }

   private юФ(СЕ var1) {
      this.predicate = var1;
   }
}
