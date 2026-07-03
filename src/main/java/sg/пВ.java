package sg;

import java.util.function.Function;
import java.util.function.Predicate;

public interface пВ extends Function {
   пВ TRUE;
   пВ FALSE;

   Predicate getPredicate(4ч var1);

   static void 弟я() {
      TRUE = var0 -> var0x -> true;
      FALSE = var0 -> var0x -> false;
   }
}
