package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import java.util.Objects;
import java.util.Optional;
import java.util.function.BiFunction;

public class 16 extends DataFix implements BiFunction {
   public _6/* $VF was: 16*/(Schema var1, boolean var2) {
      super(var1, var2);
   }

   public static Dynamic fixTagCustomName(Dynamic var0) {
      String var1 = var0.get("CustomName").asString("");
      return var1.isEmpty() ? var0.remove("CustomName") : var0.set("CustomName", var0.createString(щЖ$西.toJson(new аЖ(var1))));
   }

   public TypeRewriteRule makeRule() {
      OpticFinder var1 = DSL.fieldFinder("id", СГ.func_233457_a_());
      return this.fixTypeEverywhereTyped(
         "EntityCustomNameToComponentFix", this.getInputSchema().getType(7з.ENTITY), var1x -> var1x.update(DSL.remainderFinder(), var2 -> {
               Optional var3 = var1x.getOptional(var1);
               return var3.isPresent() && Objects.equals(var3.get(), "minecraft:commandblock_minecart") ? var2 : fixTagCustomName(var2);
            })
      );
   }
}
