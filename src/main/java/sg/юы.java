package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import java.util.Objects;
import java.util.function.BiFunction;

public class юы extends DataFix implements BiFunction {
   protected TypeRewriteRule makeRule() {
      Type var1 = DSL.named(7з.POI_CHUNK.typeName(), DSL.remainderType());
      if (!Objects.equals(var1, this.getInputSchema().getType(7з.POI_CHUNK))) {
         throw new IllegalStateException("Poi type is not what was expected.");
      } else {
         return this.fixTypeEverywhere("POI rebuild", var1, var0 -> var0x -> var0x.mapSecond(юы::func_226195_a_));
      }
   }

   private static Dynamic func_226195_a_(Dynamic var0) {
      return var0.update("Sections", var0x -> var0x.updateMapValues(var0xx -> var0xx.mapSecond(var0xxx -> var0xxx.remove("Valid"))));
   }

   public юы(Schema var1, boolean var2) {
      super(var1, var2);
   }
}
