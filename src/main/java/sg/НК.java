package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;

public abstract class НК extends DataFix implements Function {
   String name;

   public TypeRewriteRule makeRule() {
      Type var1 = this.getInputSchema().getType(7з.BLOCK_NAME);
      Type var2 = DSL.named(7з.BLOCK_NAME.typeName(), СГ.func_233457_a_());
      if (!Objects.equals(var1, var2)) {
         throw new IllegalStateException("block type is not what was expected.");
      } else {
         TypeRewriteRule var3 = this.fixTypeEverywhere(this.name + " for block", var2, var1x -> var1xx -> var1xx.mapSecond(this::fixBlock));
         TypeRewriteRule var4 = this.fixTypeEverywhereTyped(
            this.name + " for block_state", this.getInputSchema().getType(7з.BLOCK_STATE), var1x -> var1x.update(DSL.remainderFinder(), var1xx -> {
                  Optional var2x = var1xx.get("Name").asString().result();
                  return var2x.isPresent() ? var1xx.set("Name", var1xx.createString(this.fixBlock((String)var2x.get()))) : var1xx;
               })
         );
         return TypeRewriteRule.seq(var3, var4);
      }
   }

   protected abstract String fixBlock(String var1);

   public НК(Schema var1, String var2) {
      super(var1, false);
      this.name = var2;
   }

   public static DataFix create(Schema var0, String var1, Function var2) {
      return new 西ш(var0, var1, var2);
   }
}
