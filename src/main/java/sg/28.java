package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import java.util.Objects;
import java.util.Optional;
import java.util.function.BiFunction;

public class 28 extends DataFix implements BiFunction {
   public _8/* $VF was: 28*/(Schema var1, boolean var2) {
      super(var1, var2);
   }

   public TypeRewriteRule makeRule() {
      OpticFinder var1 = DSL.fieldFinder("id", СГ.func_233457_a_());
      return this.fixTypeEverywhereTyped(
         "BlockEntityCustomNameToComponentFix", this.getInputSchema().getType(7з.BLOCK_ENTITY), var1x -> var1x.update(DSL.remainderFinder(), var2 -> {
               Optional var3 = var1x.getOptional(var1);
               return var3.isPresent() && Objects.equals(var3.get(), "minecraft:command_block") ? var2 : 16.fixTagCustomName(var2);
            })
      );
   }
}
