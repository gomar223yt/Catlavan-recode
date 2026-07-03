package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;

public abstract class ас extends DataFix implements BiFunction {
   String name;

   public ас(Schema var1, String var2) {
      super(var1, false);
      this.name = var2;
   }

   public static DataFix create(Schema var0, String var1, Function var2) {
      return new 17(var0, var1, var2);
   }

   protected abstract String fixItem(String var1);

   public TypeRewriteRule makeRule() {
      Type var1 = DSL.named(7з.ITEM_NAME.typeName(), СГ.func_233457_a_());
      if (!Objects.equals(this.getInputSchema().getType(7з.ITEM_NAME), var1)) {
         throw new IllegalStateException("item name type is not what was expected.");
      } else {
         return this.fixTypeEverywhere(this.name, var1, var1x -> var1xx -> var1xx.mapSecond(this::fixItem));
      }
   }
}
