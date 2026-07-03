package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import java.util.Objects;
import java.util.function.Function;

public class нз extends DataFix implements Function {
   Function field_230074_b_;
   String field_230073_a_;

   protected TypeRewriteRule makeRule() {
      Type var1 = DSL.named(7з.RECIPE.typeName(), СГ.func_233457_a_());
      if (!Objects.equals(var1, this.getInputSchema().getType(7з.RECIPE))) {
         throw new IllegalStateException("Recipe type is not what was expected.");
      } else {
         return this.fixTypeEverywhere(this.field_230073_a_, var1, var1x -> var1xx -> var1xx.mapSecond(this.field_230074_b_));
      }
   }

   public нз(Schema var1, boolean var2, String var3, Function var4) {
      super(var1, var2);
      this.field_230073_a_ = var3;
      this.field_230074_b_ = var4;
   }
}
