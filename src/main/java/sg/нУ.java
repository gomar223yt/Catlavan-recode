package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import it.unimi.dsi.fastutil.longs.Long2ObjectFunction;
import java.util.function.Function;
import java.util.function.LongFunction;

public class нУ extends DataFix implements Function, it.unimi.dsi.fastutil.Function, LongFunction, Long2ObjectFunction {
   String field_241315_a_;
   String field_241316_b_;
   String field_241317_c_;

   public нУ(Schema var1, boolean var2, String var3, String var4, String var5) {
      super(var1, var2);
      this.field_241315_a_ = var3;
      this.field_241316_b_ = var4;
      this.field_241317_c_ = var5;
   }

   public TypeRewriteRule makeRule() {
      return this.fixTypeEverywhereTyped(
         this.field_241315_a_,
         this.getInputSchema().getType(7з.OPTIONS),
         var1 -> var1.update(
               DSL.remainderFinder(),
               var1x -> (Dynamic)DataFixUtils.orElse(
                     var1x.get(this.field_241316_b_).result().map(var2 -> var1x.set(this.field_241317_c_, var2).remove(this.field_241316_b_)), var1x
                  )
            )
      );
   }
}
