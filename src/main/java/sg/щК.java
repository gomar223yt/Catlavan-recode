package sg;

import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.DSL.TypeReference;
import com.mojang.datafixers.schemas.Schema;
import java.util.function.BiFunction;

public class щК extends DataFix implements BiFunction {
   String name;
   TypeReference type;

   protected TypeRewriteRule makeRule() {
      return this.writeAndRead(this.name, this.getInputSchema().getType(this.type), this.getOutputSchema().getType(this.type));
   }

   public щК(Schema var1, String var2, TypeReference var3) {
      super(var1, true);
      this.name = var2;
      this.type = var3;
   }
}
