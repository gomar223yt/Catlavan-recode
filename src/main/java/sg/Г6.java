package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;

public class Г6 extends DataFix {
   public Г6(Schema var1, boolean var2) {
      super(var1, var2);
   }

   private double func_219856_a(String var1) {
      double var2 = 0.9 * Double.parseDouble(var1) + 0.1;
      return var2 / 2.0;
   }

   public TypeRewriteRule makeRule() {
      return this.fixTypeEverywhereTyped(
         "OptionsAddTextBackgroundFix",
         this.getInputSchema().getType(7з.OPTIONS),
         var1 -> var1.update(
               DSL.remainderFinder(),
               var1x -> (Dynamic)DataFixUtils.orElse(
                     var1x.get("chatOpacity").asString().map(var2 -> var1x.set("textBackgroundOpacity", var1x.createDouble(this.func_219856_a(var2)))).result(),
                     var1x
                  )
            )
      );
   }
}
