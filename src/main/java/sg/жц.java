package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import java.util.function.BiFunction;

public class жц extends И implements BiFunction {
   public жц(Schema var1, String var2) {
      super(var1, false, "Gossip for for " + var2, 7з.ENTITY, var2);
   }

   @Override
   protected Typed fix(Typed var1) {
      return var1.update(
         DSL.remainderFinder(),
         var0 -> var0.update(
               "Gossips",
               var0x -> (Dynamic)DataFixUtils.orElse(
                     var0x.asStreamOpt()
                        .result()
                        .map(var0xx -> var0xx.map(var0xxx -> (Dynamic)ДД.func_233064_c_(var0xxx, "Target", "Target").orElse(var0xxx)))
                        .map(var0x::createList),
                     var0x
                  )
            )
      );
   }
}
