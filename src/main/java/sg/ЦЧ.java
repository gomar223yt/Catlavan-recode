package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import it.unimi.dsi.fastutil.longs.Long2ObjectFunction;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.LongFunction;

public class ЦЧ extends DataFix implements Function, it.unimi.dsi.fastutil.Function, LongFunction, Long2ObjectFunction {
   Map field_233378_b_;
   String field_233377_a_;

   public ЦЧ(Schema var1, boolean var2, String var3, Map var4) {
      super(var1, var2);
      this.field_233378_b_ = var4;
      this.field_233377_a_ = var3;
   }

   protected TypeRewriteRule makeRule() {
      Type var1 = DSL.named(7з.BIOME.typeName(), СГ.func_233457_a_());
      if (!Objects.equals(var1, this.getInputSchema().getType(7з.BIOME))) {
         throw new IllegalStateException("Biome type is not what was expected.");
      } else {
         return this.fixTypeEverywhere(
            this.field_233377_a_, var1, var1x -> var1xx -> var1xx.mapSecond(var1xxx -> this.field_233378_b_.getOrDefault(var1xxx, var1xxx))
         );
      }
   }
}
