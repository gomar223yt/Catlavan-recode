package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.function.BiFunction;

public class 0Н extends СГ implements BiFunction {
   public _Н/* $VF was: 0Н*/(int var1, Schema var2) {
      super(var1, var2);
   }

   public Map registerEntities(Schema var1) {
      Map var2 = super.registerEntities(var1);
      var1.register(
         var2,
         "minecraft:wandering_trader",
         var1x -> DSL.optionalFields(
               "Inventory",
               DSL.list(7з.ITEM_STACK.in(var1)),
               "Offers",
               DSL.optionalFields(
                  "Recipes", DSL.list(DSL.optionalFields("buy", 7з.ITEM_STACK.in(var1), "buyB", 7з.ITEM_STACK.in(var1), "sell", 7з.ITEM_STACK.in(var1)))
               ),
               Еп.equipment(var1)
            )
      );
      var1.register(
         var2,
         "minecraft:trader_llama",
         var1x -> DSL.optionalFields(
               "Items", DSL.list(7з.ITEM_STACK.in(var1)), "SaddleItem", 7з.ITEM_STACK.in(var1), "DecorItem", 7з.ITEM_STACK.in(var1), Еп.equipment(var1)
            )
      );
      return var2;
   }
}
