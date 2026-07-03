package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import java.util.Objects;
import java.util.Optional;
import java.util.function.BiFunction;

public class а3 extends DataFix implements BiFunction {
   protected TypeRewriteRule makeRule() {
      Type var1 = DSL.named(7з.OBJECTIVE.typeName(), DSL.remainderType());
      if (!Objects.equals(var1, this.getInputSchema().getType(7з.OBJECTIVE))) {
         throw new IllegalStateException("Objective type is not what was expected.");
      } else {
         return this.fixTypeEverywhere("ObjectiveRenderTypeFix", var1, var0 -> var0x -> var0x.mapSecond(var0xx -> {
                  Optional var1x = var0xx.get("RenderType").asString().result();
                  if (!var1x.isPresent()) {
                     String var2 = var0xx.get("CriteriaName").asString("");
                     弟т$西 var3 = getRenderType(var2);
                     return var0xx.set("RenderType", var0xx.createString(var3.getId()));
                  } else {
                     return var0xx;
                  }
               }));
      }
   }

   public а3(Schema var1, boolean var2) {
      super(var1, var2);
   }

   private static 弟т$西 getRenderType(String var0) {
      return var0.equals("health") ? 弟т$西.HEARTS : 弟т$西.INTEGER;
   }
}
