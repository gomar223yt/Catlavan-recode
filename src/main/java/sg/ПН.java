package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.function.BiFunction;

public class ПН extends СГ implements BiFunction {
   public Map registerEntities(Schema var1) {
      Map var2 = super.registerEntities(var1);
      func_226217_a_(var1, var2, "minecraft:bee");
      func_226217_a_(var1, var2, "minecraft:bee_stinger");
      return var2;
   }

   public Map registerBlockEntities(Schema var1) {
      Map var2 = super.registerBlockEntities(var1);
      var1.register(
         var2,
         "minecraft:beehive",
         () -> DSL.optionalFields("Items", DSL.list(7з.ITEM_STACK.in(var1)), "Bees", DSL.list(DSL.optionalFields("EntityData", 7з.ENTITY_TYPE.in(var1))))
      );
      return var2;
   }

   public ПН(int var1, Schema var2) {
      super(var1, var2);
   }

   protected static void func_226217_a_(Schema var0, Map var1, String var2) {
      var0.register(var1, var2, () -> Еп.equipment(var0));
   }
}
