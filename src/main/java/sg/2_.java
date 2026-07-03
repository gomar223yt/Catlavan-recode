package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.types.templates.TaggedChoice.TaggedChoiceType;
import java.util.Objects;
import java.util.function.BiFunction;

public abstract class 2_ extends DataFix implements BiFunction {
   String name;

   public __/* $VF was: 2_*/(String var1, Schema var2, boolean var3) {
      super(var2, var3);
      this.name = var1;
   }

   protected abstract String rename(String var1);

   public TypeRewriteRule makeRule() {
      TaggedChoiceType var1 = this.getInputSchema().findChoiceType(7з.ENTITY);
      TaggedChoiceType var2 = this.getOutputSchema().findChoiceType(7з.ENTITY);
      Type var3 = DSL.named(7з.ENTITY_NAME.typeName(), СГ.func_233457_a_());
      if (!Objects.equals(this.getOutputSchema().getType(7з.ENTITY_NAME), var3)) {
         throw new IllegalStateException("Entity name type is not what was expected.");
      } else {
         return TypeRewriteRule.seq(this.fixTypeEverywhere(this.name, var1, var2, var3x -> var3xx -> var3xx.mapFirst(var3xxx -> {
                  String var4 = this.rename(var3xxx);
                  Type var5 = (Type)var1.types().get(var3xxx);
                  Type var6 = (Type)var2.types().get(var4);
                  if (!var6.equals(var5, true, true)) {
                     throw new IllegalStateException(String.format("Dynamic type check failed: %s not equal to %s", var6, var5));
                  } else {
                     return var4;
                  }
               })), this.fixTypeEverywhere(this.name + " for entity name", var3, var1x -> var1xx -> var1xx.mapSecond(this::rename)));
      }
   }
}
