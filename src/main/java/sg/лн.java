package sg;

import java.util.function.Predicate;
import sg._Ъ.西;

public class лн implements Predicate, щй, _Ъ {
   _Ъ[] conditions;
   Predicate field_215963_b;

   public 2А func_230419_b_() {
      return АТ.ALTERNATIVE;
   }

   @Override
   public void func_225580_a_(ъЫ var1) {
      _Ъ.super.func_225580_a_(var1);

      for (int var2 = 0; var2 < this.conditions.length; var2++) {
         this.conditions[var2].func_225580_a_(var1.func_227534_b_(".term[" + var2 + "]"));
      }
   }

   public final boolean test(9O var1) {
      return this.field_215963_b.test(var1);
   }

   private лн(_Ъ[] var1) {
      this.conditions = var1;
      this.field_215963_b = АТ.or(var1);
   }

   public static 5к builder(西... var0) {
      return new 5к(var0);
   }
}
