package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import java.util.Objects;
import java.util.function.Consumer;

public class ЩI extends DataFix implements Consumer {
   public TypeRewriteRule makeRule() {
      Type var1 = this.getInputSchema().getType(7з.BLOCK_NAME);
      Type var2 = this.getOutputSchema().getType(7з.BLOCK_NAME);
      Type var3 = DSL.named(7з.BLOCK_NAME.typeName(), DSL.or(DSL.intType(), СГ.func_233457_a_()));
      Type var4 = DSL.named(7з.BLOCK_NAME.typeName(), СГ.func_233457_a_());
      if (Objects.equals(var1, var3) && Objects.equals(var2, var4)) {
         return this.fixTypeEverywhere(
            "BlockNameFlatteningFix",
            var3,
            var4,
            var0 -> var0x -> var0x.mapSecond(var0xx -> (String)var0xx.map(бO::updateId, var0xxx -> бO.updateName(СГ.ensureNamespaced(var0xxx))))
         );
      } else {
         throw new IllegalStateException("Expected and actual types don't match.");
      }
   }

   public ЩI(Schema var1, boolean var2) {
      super(var1, var2);
   }
}
