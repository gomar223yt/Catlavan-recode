package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import java.util.function.Function;

public class Мв extends И implements Function {
   private static Dynamic func_233409_a_(Dynamic var0) {
      return var0.update(
         "Attributes",
         var1 -> var0.createList(
               var1.asStream()
                  .map(
                     var0xx -> var0xx.get("Name").asString("").equals("generic.follow_range") && var0xx.get("Base").asDouble(0.0) == 16.0
                           ? var0xx.set("Base", var0xx.createDouble(48.0))
                           : var0xx
                  )
            )
      );
   }

   public Мв(Schema var1) {
      super(var1, false, "Villager Follow Range Fix", 7з.ENTITY, "minecraft:villager");
   }

   @Override
   protected Typed fix(Typed var1) {
      return var1.update(DSL.remainderFinder(), Мв::func_233409_a_);
   }
}
