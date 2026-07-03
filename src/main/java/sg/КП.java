package sg;

import com.google.common.collect.ImmutableSet;
import java.util.Set;
import java.util.function.Predicate;
import sg._Ъ.西;

public class КП implements Predicate, щй, _Ъ {
   9O$西 target;
   иЩ predicate;

   public static 西 builder(9O$西 var0, ОЩ var1) {
      return () -> new КП(var1.build(), var0);
   }

   public 2А func_230419_b_() {
      return АТ.ENTITY_PROPERTIES;
   }

   public static 西 func_237477_a_(9O$西 var0, иЩ var1) {
      return () -> new КП(var1, var0);
   }

   public boolean test(9O var1) {
      ЪЮ var2 = (ЪЮ)var1.get(this.target.getParameter());
      Ды var3 = (Ды)var1.get(西т.field_237457_g_);
      return this.predicate.test(var1.getWorld(), var3, var2);
   }

   private КП(иЩ var1, 9O$西 var2) {
      this.predicate = var1;
      this.target = var2;
   }

   public static 西 builder(9O$西 var0) {
      return builder(var0, ОЩ.create());
   }

   @Override
   public Set getRequiredParameters() {
      return ImmutableSet.of(西т.field_237457_g_, this.target.getParameter());
   }
}
