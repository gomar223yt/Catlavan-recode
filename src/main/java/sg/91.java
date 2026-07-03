package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import java.util.function.BiFunction;

public class 91 extends DataFix implements BiFunction {
   public TypeRewriteRule makeRule() {
      return this.fixTypeEverywhereTyped(
         "BlockStateStructureTemplateFix", this.getInputSchema().getType(7з.BLOCK_STATE), var0 -> var0.update(DSL.remainderFinder(), бO::updateNBT)
      );
   }

   public _1/* $VF was: 91*/(Schema var1, boolean var2) {
      super(var1, var2);
   }
}
