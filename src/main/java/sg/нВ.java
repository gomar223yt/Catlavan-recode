package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import java.util.function.Function;

public class нВ extends DataFix implements Function {
   String field_230066_a_;
   Function field_230067_b_;

   public нВ(Schema var1, boolean var2, String var3, Function var4) {
      super(var1, var2);
      this.field_230066_a_ = var3;
      this.field_230067_b_ = var4;
   }

   protected TypeRewriteRule makeRule() {
      return this.fixTypeEverywhereTyped(
         this.field_230066_a_,
         this.getInputSchema().getType(7з.ADVANCEMENTS),
         var1 -> var1.update(DSL.remainderFinder(), var1x -> var1x.updateMapValues(var2 -> {
                  String var3 = ((Dynamic)var2.getFirst()).asString("");
                  return var2.mapFirst(var3x -> var1x.createString((String)this.field_230067_b_.apply(var3)));
               }))
      );
   }
}
