package sg;

import java.util.function.Predicate;
import sg._Ъ.西;

public class Ъч implements Predicate, щй, _Ъ {
   эя predicate;
   цМ field_227564_b_;

   private Ъч(эя var1, цМ var2) {
      this.predicate = var1;
      this.field_227564_b_ = var2;
   }

   public boolean test(9O var1) {
      Ды var2 = (Ды)var1.get(西т.field_237457_g_);
      return var2 != null
         && this.predicate
            .test(
               var1.getWorld(),
               var2.getX() + (double)this.field_227564_b_.getX(),
               var2.getY() + (double)this.field_227564_b_.getY(),
               var2.getZ() + (double)this.field_227564_b_.getZ()
            );
   }

   public 2А func_230419_b_() {
      return АТ.LOCATION_CHECK;
   }

   public static 西 builder(ЦН var0) {
      return () -> new Ъч(var0.build(), цМ.ZERO);
   }

   public static 西 func_241547_a_(ЦН var0, цМ var1) {
      return () -> new Ъч(var0.build(), var1);
   }
}
