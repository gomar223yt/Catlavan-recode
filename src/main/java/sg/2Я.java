package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import java.util.function.BiFunction;

public class 2Я extends DataFix implements BiFunction {
   private static Dynamic func_226212_a_(Dynamic var0) {
      return var0.update("references", var0x -> var0x.createInt(var0x.asNumber().map(Number::intValue).result().filter(var0xx -> var0xx > 0).orElse(1)));
   }

   protected TypeRewriteRule makeRule() {
      Type var1 = this.getInputSchema().getType(7з.STRUCTURE_FEATURE);
      return this.fixTypeEverywhereTyped("Structure Reference Fix", var1, var0 -> var0.update(DSL.remainderFinder(), 2Я::func_226212_a_));
   }

   public _Я/* $VF was: 2Я*/(Schema var1, boolean var2) {
      super(var1, var2);
   }
}
