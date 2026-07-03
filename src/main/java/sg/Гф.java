package sg;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.function.BiFunction;

public class Гф extends Schema implements BiFunction {
   public Map registerEntities(Schema var1) {
      Map var2 = super.registerEntities(var1);
      var2.remove("EntityHorse");
      var1.register(var2, "Horse", () -> DSL.optionalFields("ArmorItem", 7з.ITEM_STACK.in(var1), "SaddleItem", 7з.ITEM_STACK.in(var1), Еп.equipment(var1)));
      var1.register(
         var2, "Donkey", () -> DSL.optionalFields("Items", DSL.list(7з.ITEM_STACK.in(var1)), "SaddleItem", 7з.ITEM_STACK.in(var1), Еп.equipment(var1))
      );
      var1.register(var2, "Mule", () -> DSL.optionalFields("Items", DSL.list(7з.ITEM_STACK.in(var1)), "SaddleItem", 7з.ITEM_STACK.in(var1), Еп.equipment(var1)));
      var1.register(var2, "ZombieHorse", () -> DSL.optionalFields("SaddleItem", 7з.ITEM_STACK.in(var1), Еп.equipment(var1)));
      var1.register(var2, "SkeletonHorse", () -> DSL.optionalFields("SaddleItem", 7з.ITEM_STACK.in(var1), Еп.equipment(var1)));
      return var2;
   }

   public Гф(int var1, Schema var2) {
      super(var1, var2);
   }
}
