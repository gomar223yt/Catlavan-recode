package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import java.util.Objects;
import java.util.Optional;
import java.util.function.BiFunction;

public abstract class Г弟 extends DataFix implements BiFunction {
   public Г弟(Schema var1, boolean var2) {
      super(var1, var2);
   }

   protected abstract String func_225501_a_(String var1);

   private Optional func_226205_b_(Dynamic var1) {
      return var1.asStreamOpt()
         .map(
            var2 -> var1.createList(
                  var2.map(
                     var1xx -> var1xx.update(
                           "type",
                           var1xxx -> (Dynamic)DataFixUtils.orElse(var1xxx.asString().map(this::func_225501_a_).map(var1xxx::createString).result(), var1xxx)
                        )
                  )
               )
         )
         .result();
   }

   protected TypeRewriteRule makeRule() {
      Type var1 = DSL.named(7з.POI_CHUNK.typeName(), DSL.remainderType());
      if (!Objects.equals(var1, this.getInputSchema().getType(7з.POI_CHUNK))) {
         throw new IllegalStateException("Poi type is not what was expected.");
      } else {
         return this.fixTypeEverywhere("POI rename", var1, var1x -> var1xx -> var1xx.mapSecond(this::func_226201_a_));
      }
   }

   private Dynamic func_226201_a_(Dynamic var1) {
      return var1.update(
         "Sections",
         var1x -> var1x.updateMapValues(
               var1xx -> var1xx.mapSecond(
                     var1xxx -> var1xxx.update("Records", var1xxxx -> (Dynamic)DataFixUtils.orElse(this.func_226205_b_(var1xxxx), var1xxxx))
                  )
            )
      );
   }
}
