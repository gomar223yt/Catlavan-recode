package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import java.util.Locale;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.UnaryOperator;

public class ТИ extends DataFix implements Function, UnaryOperator {
   public ТИ(Schema var1, boolean var2) {
      super(var1, var2);
   }

   public TypeRewriteRule makeRule() {
      return this.fixTypeEverywhereTyped(
         "OptionsLowerCaseLanguageFix", this.getInputSchema().getType(7з.OPTIONS), var0 -> var0.update(DSL.remainderFinder(), var0x -> {
               Optional var1 = var0x.get("lang").asString().result();
               return var1.isPresent() ? var0x.set("lang", var0x.createString(((String)var1.get()).toLowerCase(Locale.ROOT))) : var0x;
            })
      );
   }
}
