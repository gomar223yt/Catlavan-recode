package sg;

import com.google.common.collect.ImmutableSet;
import java.util.Set;
import java.util.function.Predicate;

public class 1Г implements Predicate, щй, _Ъ {
   Лм block;
   衣л properties;

   private _Г/* $VF was: 1Г*/(Лм var1, 衣л var2) {
      this.block = var1;
      this.properties = var2;
   }

   @Override
   public Set getRequiredParameters() {
      return ImmutableSet.of(西т.BLOCK_STATE);
   }

   public static сЫ builder(Лм var0) {
      return new сЫ(var0);
   }

   public boolean test(9O var1) {
      йщ var2 = (йщ)var1.get(西т.BLOCK_STATE);
      return var2 != null && this.block == var2.getBlock() && this.properties.matches(var2);
   }

   public 2А func_230419_b_() {
      return АТ.BLOCK_STATE_PROPERTY;
   }
}
