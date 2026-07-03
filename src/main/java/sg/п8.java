package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import java.util.function.BiFunction;

public class п8 extends И implements BiFunction {
   public п8(Schema var1, boolean var2) {
      super(var1, var2, "Remove Golem Gossip Fix", 7з.ENTITY, "minecraft:villager");
   }

   private static Dynamic func_242266_a(Dynamic var0) {
      return var0.update("Gossips", var1 -> var0.createList(var1.asStream().filter(var0xx -> !var0xx.get("Type").asString("").equals("golem"))));
   }

   @Override
   protected Typed fix(Typed var1) {
      return var1.update(DSL.remainderFinder(), п8::func_242266_a);
   }
}
